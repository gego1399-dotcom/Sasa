package io.sentry;

import io.sentry.SentryBaseEvent;
import io.sentry.protocol.SdkVersion;
import io.sentry.protocol.SentryId;
import java.util.Date;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class P0 implements P {

    /* renamed from: a, reason: collision with root package name */
    public final SentryId f47865a;

    /* renamed from: b, reason: collision with root package name */
    public final SdkVersion f47866b;

    /* renamed from: c, reason: collision with root package name */
    public final TraceContext f47867c;

    /* renamed from: d, reason: collision with root package name */
    public Date f47868d;

    /* renamed from: e, reason: collision with root package name */
    public HashMap f47869e;

    public P0(SentryId sentryId, SdkVersion sdkVersion, TraceContext traceContext) {
        this.f47865a = sentryId;
        this.f47866b = sdkVersion;
        this.f47867c = traceContext;
    }

    @Override // io.sentry.P
    public final void serialize(ObjectWriter objectWriter, ILogger iLogger) {
        objectWriter.D();
        SentryId sentryId = this.f47865a;
        if (sentryId != null) {
            objectWriter.q(SentryBaseEvent.JsonKeys.EVENT_ID).I(iLogger, sentryId);
        }
        SdkVersion sdkVersion = this.f47866b;
        if (sdkVersion != null) {
            objectWriter.q(SentryBaseEvent.JsonKeys.SDK).I(iLogger, sdkVersion);
        }
        TraceContext traceContext = this.f47867c;
        if (traceContext != null) {
            objectWriter.q("trace").I(iLogger, traceContext);
        }
        if (this.f47868d != null) {
            objectWriter.q("sent_at").I(iLogger, Vb.c.E(this.f47868d));
        }
        HashMap hashMap = this.f47869e;
        if (hashMap != null) {
            for (String str : hashMap.keySet()) {
                Object obj = this.f47869e.get(str);
                objectWriter.q(str);
                objectWriter.I(iLogger, obj);
            }
        }
        objectWriter.F();
    }
}
