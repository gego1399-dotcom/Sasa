package com.fingerprintjs.android.fpjs_pro_internal;

import android.location.Criteria;
import android.location.LocationManager;
import android.os.Looper;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/fingerprintjs/android/fpjs_pro_internal/a1;", "Landroid/location/Location;", "", "a", "(Lcom/fingerprintjs/android/fpjs_pro_internal/a1;)V"}, k = 3, mv = {1, 9, 0})
/* renamed from: com.fingerprintjs.android.fpjs_pro_internal.a2, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
final class C1916a2 extends Lambda implements Function1<InterfaceC1915a1, Unit> {

    /* renamed from: d, reason: collision with root package name */
    public static int f27877d = 0;

    /* renamed from: e, reason: collision with root package name */
    public static int f27878e = 1;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ getAutofillType f27879c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1916a2(getAutofillType getautofilltype) {
        super(1);
        this.f27879c = getautofilltype;
    }

    public final void a(InterfaceC1915a1 interfaceC1915a1) {
        Criteria criteria = new Criteria();
        criteria.setAccuracy(1);
        criteria.setPowerRequirement(3);
        criteria.setCostAllowed(true);
        criteria.setAltitudeRequired(true);
        criteria.setBearingRequired(false);
        criteria.setSpeedRequired(false);
        criteria.setHorizontalAccuracy(3);
        criteria.setVerticalAccuracy(3);
        Z1 z12 = new Z1();
        z12.f27869a = interfaceC1915a1;
        getAutofillType getautofilltype = this.f27879c;
        z12.f27870b = getautofilltype;
        int b7 = H.b();
        LocationManager locationManager = (LocationManager) getAutofillType.d(new Object[]{getautofilltype}, H.b(), -2017728549, H.b(), 2017728552, b7, H.b());
        Intrinsics.checkNotNull(locationManager);
        locationManager.requestSingleUpdate(criteria, z12, Looper.getMainLooper());
        int i10 = f27878e;
        f27877d = (((i10 | 47) << 1) - (i10 ^ 47)) % 128;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(InterfaceC1915a1 interfaceC1915a1) {
        int i10 = f27877d + 5;
        f27878e = i10 % 128;
        int i11 = i10 % 2;
        a(interfaceC1915a1);
        Unit unit = Unit.INSTANCE;
        if (i11 == 0) {
            throw null;
        }
        int i12 = f27878e;
        int i13 = (i12 & 33) + (i12 | 33);
        f27877d = i13 % 128;
        if (i13 % 2 == 0) {
            return unit;
        }
        throw null;
    }
}
