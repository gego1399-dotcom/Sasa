package io.sentry;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.HashMap;

/* loaded from: classes4.dex */
public final class i1 implements P {

    /* renamed from: a, reason: collision with root package name */
    public String f49143a;

    /* renamed from: b, reason: collision with root package name */
    public Object f49144b;

    /* renamed from: c, reason: collision with root package name */
    public HashMap f49145c;

    @Override // io.sentry.P
    public final void serialize(ObjectWriter objectWriter, ILogger iLogger) {
        objectWriter.D();
        objectWriter.q("type").I(iLogger, this.f49143a);
        objectWriter.q(AppMeasurementSdk.ConditionalUserProperty.VALUE).I(iLogger, this.f49144b);
        HashMap hashMap = this.f49145c;
        if (hashMap != null) {
            for (String str : hashMap.keySet()) {
                objectWriter.q(str).I(iLogger, this.f49145c.get(str));
            }
        }
        objectWriter.F();
    }
}
