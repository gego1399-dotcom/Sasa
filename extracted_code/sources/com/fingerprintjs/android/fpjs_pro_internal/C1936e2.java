package com.fingerprintjs.android.fpjs_pro_internal;

import android.content.Context;
import android.location.Location;
import android.location.LocationManager;
import android.os.CancellationSignal;
import java.util.concurrent.Executor;
import java.util.function.Consumer;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/fingerprintjs/android/fpjs_pro_internal/a1;", "Landroid/location/Location;", "", "a", "(Lcom/fingerprintjs/android/fpjs_pro_internal/a1;)V"}, k = 3, mv = {1, 9, 0})
/* renamed from: com.fingerprintjs.android.fpjs_pro_internal.e2, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
final class C1936e2 extends Lambda implements Function1<InterfaceC1915a1, Unit> {

    /* renamed from: e, reason: collision with root package name */
    public static int f28044e = 0;

    /* renamed from: f, reason: collision with root package name */
    public static int f28045f = 1;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ getAutofillType f28046c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f28047d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1936e2(getAutofillType getautofilltype, String str) {
        super(1);
        this.f28046c = getautofilltype;
        this.f28047d = str;
    }

    public final void a(final InterfaceC1915a1 interfaceC1915a1) {
        final CancellationSignal cancellationSignal = new CancellationSignal();
        getAutofillType getautofilltype = this.f28046c;
        int b7 = H.b();
        LocationManager locationManager = (LocationManager) getAutofillType.d(new Object[]{getautofilltype}, H.b(), -2017728549, H.b(), 2017728552, b7, H.b());
        Intrinsics.checkNotNull(locationManager);
        int i10 = getAutofillType.f28104g;
        getAutofillType.f28103f = ((i10 & 95) + (i10 | 95)) % 128;
        Context context = getautofilltype.f28105a;
        getAutofillType.f28103f = ((i10 & 51) + (i10 | 51)) % 128;
        Executor f6 = F1.b.f(context);
        Intrinsics.checkNotNull(f6);
        locationManager.getCurrentLocation(this.f28047d, cancellationSignal, f6, new Consumer() { // from class: com.fingerprintjs.android.fpjs_pro_internal.d2
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                Location location = (Location) obj;
                int i11 = C1936e2.f28045f + 61;
                int i12 = i11 % 128;
                C1936e2.f28044e = i12;
                if (i11 % 2 != 0) {
                    throw null;
                }
                if (location != null) {
                    C1936e2.f28045f = (((i12 | 9) << 1) - (i12 ^ 9)) % 128;
                    ((C1930d1) InterfaceC1915a1.this).a(location);
                    cancellationSignal.cancel();
                    C1936e2.f28045f = (C1936e2.f28044e + 35) % 128;
                }
                int i13 = C1936e2.f28045f;
                int i14 = ((i13 | 27) << 1) - (i13 ^ 27);
                C1936e2.f28044e = i14 % 128;
                if (i14 % 2 != 0) {
                    throw null;
                }
            }
        });
        int i11 = f28045f;
        f28044e = ((i11 ^ 109) + ((i11 & 109) << 1)) % 128;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(InterfaceC1915a1 interfaceC1915a1) {
        int i10 = f28045f;
        int i11 = (i10 & 81) + (i10 | 81);
        f28044e = i11 % 128;
        int i12 = i11 % 2;
        a(interfaceC1915a1);
        Unit unit = Unit.INSTANCE;
        if (i12 == 0) {
            return unit;
        }
        throw null;
    }
}
