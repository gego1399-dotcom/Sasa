package io.sentry.protocol;

import Rh.C;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import io.sentry.ILogger;
import io.sentry.ObjectWriter;
import io.sentry.P;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public final class j implements P {

    /* renamed from: a, reason: collision with root package name */
    public final Number f49358a;

    /* renamed from: b, reason: collision with root package name */
    public final String f49359b;

    /* renamed from: c, reason: collision with root package name */
    public ConcurrentHashMap f49360c;

    public j(String str, Number number) {
        this.f49358a = number;
        this.f49359b = str;
    }

    @Override // io.sentry.P
    public final void serialize(ObjectWriter objectWriter, ILogger iLogger) {
        objectWriter.D();
        objectWriter.q(AppMeasurementSdk.ConditionalUserProperty.VALUE).C(this.f49358a);
        String str = this.f49359b;
        if (str != null) {
            objectWriter.q("unit").u(str);
        }
        ConcurrentHashMap concurrentHashMap = this.f49360c;
        if (concurrentHashMap != null) {
            for (String str2 : concurrentHashMap.keySet()) {
                C.z(this.f49360c, str2, objectWriter, str2, iLogger);
            }
        }
        objectWriter.F();
    }
}
