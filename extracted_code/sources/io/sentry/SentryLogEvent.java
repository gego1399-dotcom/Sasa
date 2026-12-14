package io.sentry;

import io.sentry.protocol.SentryId;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes4.dex */
public final class SentryLogEvent implements P {

    /* renamed from: a, reason: collision with root package name */
    public SentryId f47961a;

    /* renamed from: b, reason: collision with root package name */
    public SpanId f47962b;

    /* renamed from: c, reason: collision with root package name */
    public Double f47963c;

    /* renamed from: d, reason: collision with root package name */
    public String f47964d;

    /* renamed from: e, reason: collision with root package name */
    public k1 f47965e;

    /* renamed from: f, reason: collision with root package name */
    public Integer f47966f;

    /* renamed from: g, reason: collision with root package name */
    public Map f47967g;

    /* renamed from: h, reason: collision with root package name */
    public HashMap f47968h;

    @Override // io.sentry.P
    public final void serialize(ObjectWriter objectWriter, ILogger iLogger) {
        objectWriter.D();
        objectWriter.q("timestamp").I(iLogger, Vb.c.s(this.f47963c.doubleValue()));
        objectWriter.q("trace_id").I(iLogger, this.f47961a);
        if (this.f47962b != null) {
            objectWriter.q("span_id").I(iLogger, this.f47962b);
        }
        objectWriter.q("body").u(this.f47964d);
        objectWriter.q("level").I(iLogger, this.f47965e);
        if (this.f47966f != null) {
            objectWriter.q("severity_number").I(iLogger, this.f47966f);
        }
        if (this.f47967g != null) {
            objectWriter.q("attributes").I(iLogger, this.f47967g);
        }
        HashMap hashMap = this.f47968h;
        if (hashMap != null) {
            for (String str : hashMap.keySet()) {
                objectWriter.q(str).I(iLogger, this.f47968h.get(str));
            }
        }
        objectWriter.F();
    }
}
