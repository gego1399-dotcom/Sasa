package io.sentry.profilemeasurements;

import Rh.C;
import Vb.c;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import io.sentry.ILogger;
import io.sentry.ObjectWriter;
import io.sentry.P;
import java.util.Arrays;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public final class b implements P {

    /* renamed from: a, reason: collision with root package name */
    public ConcurrentHashMap f49221a;

    /* renamed from: b, reason: collision with root package name */
    public double f49222b;

    /* renamed from: c, reason: collision with root package name */
    public String f49223c;

    /* renamed from: d, reason: collision with root package name */
    public double f49224d;

    public b(Long l10, Number number, long j10) {
        this.f49223c = l10.toString();
        this.f49224d = number.doubleValue();
        this.f49222b = j10 / 1.0E9d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || b.class != obj.getClass()) {
            return false;
        }
        b bVar = (b) obj;
        return io.sentry.util.a.g(this.f49221a, bVar.f49221a) && this.f49223c.equals(bVar.f49223c) && this.f49224d == bVar.f49224d && this.f49222b == bVar.f49222b;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f49221a, this.f49223c, Double.valueOf(this.f49224d)});
    }

    @Override // io.sentry.P
    public final void serialize(ObjectWriter objectWriter, ILogger iLogger) {
        objectWriter.D();
        objectWriter.q(AppMeasurementSdk.ConditionalUserProperty.VALUE).I(iLogger, Double.valueOf(this.f49224d));
        objectWriter.q("elapsed_since_start_ns").I(iLogger, this.f49223c);
        objectWriter.q("timestamp").I(iLogger, c.s(this.f49222b));
        ConcurrentHashMap concurrentHashMap = this.f49221a;
        if (concurrentHashMap != null) {
            for (String str : concurrentHashMap.keySet()) {
                C.z(this.f49221a, str, objectWriter, str, iLogger);
            }
        }
        objectWriter.F();
    }
}
