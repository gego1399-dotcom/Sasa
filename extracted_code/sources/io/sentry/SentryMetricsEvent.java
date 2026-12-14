package io.sentry;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import io.sentry.protocol.SentryId;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes4.dex */
public final class SentryMetricsEvent implements P {

    /* renamed from: a, reason: collision with root package name */
    public SentryId f47969a;

    /* renamed from: b, reason: collision with root package name */
    public SpanId f47970b;

    /* renamed from: c, reason: collision with root package name */
    public Double f47971c;

    /* renamed from: d, reason: collision with root package name */
    public String f47972d;

    /* renamed from: e, reason: collision with root package name */
    public String f47973e;

    /* renamed from: f, reason: collision with root package name */
    public String f47974f;

    /* renamed from: g, reason: collision with root package name */
    public Double f47975g;

    /* renamed from: h, reason: collision with root package name */
    public Map f47976h;

    /* renamed from: i, reason: collision with root package name */
    public HashMap f47977i;

    @Override // io.sentry.P
    public final void serialize(ObjectWriter objectWriter, ILogger iLogger) {
        objectWriter.D();
        objectWriter.q("timestamp").I(iLogger, Vb.c.s(this.f47971c.doubleValue()));
        objectWriter.q("type").u(this.f47974f);
        objectWriter.q("name").u(this.f47972d);
        objectWriter.q(AppMeasurementSdk.ConditionalUserProperty.VALUE).C(this.f47975g);
        objectWriter.q("trace_id").I(iLogger, this.f47969a);
        if (this.f47970b != null) {
            objectWriter.q("span_id").I(iLogger, this.f47970b);
        }
        if (this.f47973e != null) {
            objectWriter.q("unit").I(iLogger, this.f47973e);
        }
        if (this.f47976h != null) {
            objectWriter.q("attributes").I(iLogger, this.f47976h);
        }
        HashMap hashMap = this.f47977i;
        if (hashMap != null) {
            for (String str : hashMap.keySet()) {
                objectWriter.q(str).I(iLogger, this.f47977i.get(str));
            }
        }
        objectWriter.F();
    }
}
