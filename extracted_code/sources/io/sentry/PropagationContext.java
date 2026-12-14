package io.sentry;

import io.sentry.protocol.SentryId;
import java.util.List;

/* loaded from: classes.dex */
public final class PropagationContext {

    /* renamed from: a, reason: collision with root package name */
    public final SentryId f47909a;

    /* renamed from: b, reason: collision with root package name */
    public final SpanId f47910b;

    /* renamed from: c, reason: collision with root package name */
    public final SpanId f47911c;

    /* renamed from: d, reason: collision with root package name */
    public final Boolean f47912d;

    /* renamed from: e, reason: collision with root package name */
    public final C3842b f47913e;

    public PropagationContext() {
        this(new SentryId(), new SpanId(), null, null, null);
    }

    public static PropagationContext a(ILogger iLogger, String str, List list, SentryOptions sentryOptions) {
        C3842b a2;
        if (str == null) {
            return new PropagationContext();
        }
        try {
            SentryTraceHeader sentryTraceHeader = new SentryTraceHeader(str);
            if (list != null) {
                Bd.r rVar = C3842b.f48988i;
                a2 = C3842b.a(iLogger, io.sentry.util.p.b(list), false);
            } else {
                a2 = C3842b.a(iLogger, null, false);
            }
            return b(sentryTraceHeader, a2, sentryOptions);
        } catch (io.sentry.exception.b e10) {
            iLogger.h(SentryLevel.DEBUG, e10, "Failed to parse Sentry trace header: %s", e10.getMessage());
            return new PropagationContext();
        }
    }

    public static PropagationContext b(SentryTraceHeader sentryTraceHeader, C3842b c3842b, SentryOptions sentryOptions) {
        if (sentryOptions != null) {
            String effectiveOrgId = sentryOptions.getEffectiveOrgId();
            String b7 = c3842b.b("sentry-org_id");
            String trim = (b7 == null || b7.trim().isEmpty()) ? null : b7.trim();
            if ((effectiveOrgId != null && trim != null && !effectiveOrgId.equals(trim)) || (sentryOptions.isStrictTraceContinuation() && ((effectiveOrgId != null || trim != null) && (effectiveOrgId == null || !effectiveOrgId.equals(trim))))) {
                sentryOptions.getLogger().n(SentryLevel.DEBUG, "Not continuing trace due to strict org ID validation failure.", new Object[0]);
                return new PropagationContext();
            }
        }
        return new PropagationContext(sentryTraceHeader.getTraceId(), new SpanId(), sentryTraceHeader.getSpanId(), c3842b, sentryTraceHeader.isSampled());
    }

    public PropagationContext(SentryId sentryId, SpanId spanId, SpanId spanId2, C3842b c3842b, Boolean bool) {
        this.f47909a = sentryId;
        this.f47910b = spanId;
        this.f47911c = spanId2;
        this.f47913e = io.sentry.util.q.a(c3842b, bool, null, null);
        this.f47912d = bool;
    }

    public PropagationContext(PropagationContext propagationContext) {
        this(propagationContext.f47909a, propagationContext.f47910b, propagationContext.f47911c, propagationContext.f47913e, propagationContext.f47912d);
    }
}
