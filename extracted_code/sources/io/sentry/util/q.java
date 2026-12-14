package io.sentry.util;

import com.google.android.recaptcha.internal.I7;
import io.flutter.plugin.platform.y;
import io.sentry.BaggageHeader;
import io.sentry.C3842b;
import io.sentry.C3846c0;
import io.sentry.D0;
import io.sentry.IScope;
import io.sentry.ISpan;
import io.sentry.PropagationContext;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.SentryTraceHeader;
import io.sentry.SpanId;
import io.sentry.android.core.w0;
import io.sentry.protocol.SentryId;

/* loaded from: classes.dex */
public abstract class q {
    public static C3842b a(C3842b c3842b, Boolean bool, Double d7, Double d8) {
        if (c3842b == null) {
            c3842b = new C3842b(C3846c0.f49006a);
        }
        if (c3842b.f48992d == null) {
            Double d10 = c3842b.f48991c;
            if (d10 != null) {
                d7 = d10;
            }
            Double c2 = a.c(bool, d8, d7);
            if (c3842b.f48994f) {
                c3842b.f48992d = c2;
            }
        }
        if (c3842b.f48994f && c3842b.f48995g) {
            c3842b.f48994f = false;
        }
        return c3842b;
    }

    public static I7 b(D0 d02, ISpan iSpan) {
        SentryOptions options = d02.getOptions();
        if (iSpan != null && !iSpan.isNoOp()) {
            SentryTraceHeader a2 = iSpan.a();
            BaggageHeader m = iSpan.m();
            if (options.isPropagateTraceparent()) {
                SentryId sentryId = iSpan.r().f49704a;
                a2.isSampled();
            }
            return new I7(a2, m);
        }
        y yVar = new y(6);
        if (d02.isEnabled()) {
            try {
                IScope b7 = d02.f47761f.b(null);
                yVar.f47495b = b7.withPropagationContext(new w0(2, b7, options));
            } catch (Throwable th2) {
                d02.getOptions().getLogger().j(SentryLevel.ERROR, "Error in the 'configureScope' callback.", th2);
            }
        } else {
            d02.getOptions().getLogger().n(SentryLevel.WARNING, "Instance is disabled and this 'configureScope' call is a no-op.", new Object[0]);
        }
        if (y.d(yVar) == null) {
            return null;
        }
        PropagationContext d7 = y.d(yVar);
        C3842b c3842b = d7.f47913e;
        Boolean bool = d7.f47912d;
        SpanId spanId = d7.f47910b;
        SentryId sentryId2 = d7.f47909a;
        BaggageHeader a10 = BaggageHeader.a(c3842b);
        SentryTraceHeader sentryTraceHeader = new SentryTraceHeader(sentryId2, spanId, bool);
        options.isPropagateTraceparent();
        return new I7(sentryTraceHeader, a10);
    }
}
