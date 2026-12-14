package com.incognia.internal;

import android.location.Location;
import kotlin.Pair;

/* loaded from: classes.dex */
public final class mg {

    /* renamed from: b, reason: collision with root package name */
    public final Oqz f37704b;

    public mg(Oqz oqz) {
        this.f37704b = oqz;
    }

    public final BGx b(Pair pair) {
        Location location = (Location) pair.f50799a;
        a1 a1Var = (a1) pair.f50800b;
        double latitude = location.getLatitude();
        double longitude = location.getLongitude();
        float accuracy = location.getAccuracy();
        long time = location.getTime();
        CnH cnH = CnH.f35271b;
        return new BGx(latitude, longitude, accuracy, time, CnH.b(cnH, 31, 0, 2) ? location.isMock() : location.isFromMockProvider(), location.hasAltitude() ? Double.valueOf(location.getAltitude()) : null, location.hasBearing() ? Float.valueOf(location.getBearing()) : null, location.hasSpeed() ? Float.valueOf(location.getSpeed()) : null, (CnH.b(cnH, 26, 0, 2) && location.hasVerticalAccuracy()) ? Float.valueOf(location.getVerticalAccuracyMeters()) : null, (CnH.b(cnH, 26, 0, 2) && location.hasBearingAccuracy()) ? Float.valueOf(location.getBearingAccuracyDegrees()) : null, (CnH.b(cnH, 26, 0, 2) && location.hasSpeedAccuracy()) ? Float.valueOf(location.getSpeedAccuracyMetersPerSecond()) : null, location.getProvider(), Boolean.valueOf(this.f37704b.W()), a1Var != null ? a1Var.f36875b : null, a1Var != null ? a1Var.f36874W : null);
    }
}
