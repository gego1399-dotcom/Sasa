package com.fingerprintjs.android.fpjs_pro_internal;

import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.os.Bundle;
import com.fingerprintjs.android.fpjs_pro.C1706d;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class Z1 implements LocationListener {

    /* renamed from: c, reason: collision with root package name */
    public static int f27867c = 0;

    /* renamed from: d, reason: collision with root package name */
    public static int f27868d = 1;

    /* renamed from: a, reason: collision with root package name */
    public /* synthetic */ InterfaceC1915a1 f27869a;

    /* renamed from: b, reason: collision with root package name */
    public /* synthetic */ getAutofillType f27870b;

    public static /* synthetic */ void a(Object[] objArr, int i10, int i11, int i12, int i13, int i14, int i15) {
        int i16 = ~i14;
        int i17 = ~i13;
        int i18 = (~i12) | i17;
        int i19 = ~(i12 | i17);
        int i20 = (-1674575872) * i11;
        int i21 = ((-1355808768) * i10) + ((-1891631104) * i15) + i20 + ((-1483702105) * i19) + (1483702105 * i18) + (i16 * (-1483702105)) + (1136689320 * i14) + (((-190873766) * i13) - 1983905792);
        int j10 = Re.j.j(i10, 1142003473, ((-714989572) * i15) + i13 + i14 + i11);
        if (Re.j.k(j10, -451215360, (i10 * 1202573125) + (i15 * 1387703340) + (i11 * (-1158906635)) + (i19 * 979) + (i18 * (-979)) + (i16 * 979) + (i14 * (-1158905656)) + (i13 * (-1158907614)) + 1427560840, -310837248, ((-1882259456) * j10) + i21) == 1) {
            int i22 = f27868d;
            f27867c = (((i22 | 109) << 1) - (i22 ^ 109)) % 128;
            return;
        }
        int i23 = f27867c;
        int i24 = (i23 & 101) + (i23 | 101);
        f27868d = i24 % 128;
        if (i24 % 2 == 0) {
            throw null;
        }
    }

    @Override // android.location.LocationListener
    public final void onLocationChanged(Location location) {
        int i10 = f27867c;
        f27868d = ((i10 & 57) + (i10 | 57)) % 128;
        ((C1930d1) this.f27869a).a(location);
        Object[] objArr = {this.f27870b};
        int b7 = H.b();
        LocationManager locationManager = (LocationManager) getAutofillType.d(objArr, H.b(), -2017728549, H.b(), 2017728552, b7, H.b());
        Intrinsics.checkNotNull(locationManager);
        locationManager.removeUpdates(this);
        int i11 = f27867c;
        f27868d = ((i11 & 85) + (i11 | 85)) % 128;
    }

    @Override // android.location.LocationListener
    public final void onProviderDisabled(String str) {
        int b7 = C1706d.b();
        a(new Object[]{this, str}, C1706d.b(), C1706d.b(), b7, 166709094, -166709094, C1706d.b());
    }

    @Override // android.location.LocationListener
    public final void onProviderEnabled(String str) {
        int b7 = C1706d.b();
        a(new Object[]{this, str}, C1706d.b(), C1706d.b(), b7, 893666714, -893666713, C1706d.b());
    }

    @Override // android.location.LocationListener
    public final void onStatusChanged(String str, int i10, Bundle bundle) {
        int i11 = f27867c + 1;
        f27868d = i11 % 128;
        if (i11 % 2 == 0) {
            throw null;
        }
    }
}
