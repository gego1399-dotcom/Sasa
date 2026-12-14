package com.fingerprintjs.android.fpjs_pro_internal;

import android.location.Location;
import com.google.android.gms.location.CurrentLocationRequest;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.tasks.Task;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import tc.AbstractC4865a;
import tc.AbstractC4875k;
import tc.C4881q;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/fingerprintjs/android/fpjs_pro_internal/a1;", "Landroid/location/Location;", "", "b", "(Lcom/fingerprintjs/android/fpjs_pro_internal/a1;)V"}, k = 3, mv = {1, 9, 0})
/* renamed from: com.fingerprintjs.android.fpjs_pro_internal.c2, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
final class C1926c2 extends Lambda implements Function1<InterfaceC1915a1, Unit> {

    /* renamed from: e, reason: collision with root package name */
    public static int f27978e = 0;

    /* renamed from: f, reason: collision with root package name */
    public static int f27979f = 1;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ FusedLocationProviderClient f27980c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CurrentLocationRequest f27981d;

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\n\u0010\u0001\u001a\u0006*\u00020\u00000\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroid/location/Location;", "p0", "", "a", "(Landroid/location/Location;)V"}, k = 3, mv = {1, 9, 0})
    /* renamed from: com.fingerprintjs.android.fpjs_pro_internal.c2$a */
    public static final class a extends Lambda implements Function1<Location, Unit> {

        /* renamed from: d, reason: collision with root package name */
        public static int f27982d = 0;

        /* renamed from: e, reason: collision with root package name */
        public static int f27983e = 1;

        /* renamed from: c, reason: collision with root package name */
        public final /* synthetic */ InterfaceC1915a1 f27984c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC1915a1 interfaceC1915a1) {
            super(1);
            this.f27984c = interfaceC1915a1;
        }

        public final void a(Location location) {
            int i10 = f27982d;
            int i11 = ((i10 | 77) << 1) - (i10 ^ 77);
            f27983e = i11 % 128;
            int i12 = i11 % 2;
            ((C1930d1) this.f27984c).a(location);
            if (i12 == 0) {
                int i13 = 65 / 0;
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public final /* synthetic */ Unit invoke(Location location) {
            int i10 = f27983e;
            int i11 = (i10 & 31) + (i10 | 31);
            f27982d = i11 % 128;
            int i12 = i11 % 2;
            a(location);
            Unit unit = Unit.INSTANCE;
            if (i12 != 0) {
                throw null;
            }
            int i13 = f27982d;
            f27983e = ((i13 ^ 125) + ((i13 & 125) << 1)) % 128;
            return unit;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1926c2(FusedLocationProviderClient fusedLocationProviderClient, CurrentLocationRequest currentLocationRequest) {
        super(1);
        this.f27980c = fusedLocationProviderClient;
        this.f27981d = currentLocationRequest;
    }

    public static /* synthetic */ Unit a(Object[] objArr, int i10, int i11, int i12, int i13, int i14, int i15) {
        int i16 = ~i10;
        int i17 = ~i14;
        int i18 = ~(i16 | i17 | i12);
        int i19 = ~i12;
        int i20 = i18 | (~(i16 | i19 | i14));
        int i21 = (~(i12 | i17)) | i16 | (~(i19 | i14));
        int i22 = 1305971684 * i21;
        int i23 = (892338176 * i15) + ((-1446510592) * i13) + ((-89653248) * i11) + i22 + ((-1305971684) * i17) + (i20 * (-1305971684)) + ((-1395624931) * i14) + ((1216318437 * i10) - 781189120);
        int j10 = Re.j.j(i15, -1897213938, (1112421973 * i13) + i10 + i14 + i11);
        if (Re.j.k(j10, 563281920, (i15 * 856652822) + (i13 * (-1378896031)) + (i11 * 2010091741) + (i21 * 980) + (i17 * (-980)) + (i20 * (-980)) + (i14 * 2010090761) + (i10 * 2010092721) + 1217064380, -1077346304, ((-1657864192) * j10) + i23) != 1) {
            InterfaceC1915a1 interfaceC1915a1 = (InterfaceC1915a1) objArr[0];
            int i24 = f27978e;
            f27979f = ((i24 & 113) + (i24 | 113)) % 128;
            ((C1930d1) interfaceC1915a1).a(null);
            int i25 = f27978e;
            int i26 = (i25 ^ 23) + ((i25 & 23) << 1);
            f27979f = i26 % 128;
            if (i26 % 2 != 0) {
                return null;
            }
            throw null;
        }
        C1926c2 c1926c2 = (C1926c2) objArr[0];
        Object obj = objArr[1];
        f27979f = (f27978e + 49) % 128;
        c1926c2.b((InterfaceC1915a1) obj);
        Unit unit = Unit.INSTANCE;
        int i27 = f27979f;
        int i28 = (i27 ^ 5) + ((i27 & 5) << 1);
        f27978e = i28 % 128;
        if (i28 % 2 == 0) {
            return unit;
        }
        throw null;
    }

    public final void b(InterfaceC1915a1 interfaceC1915a1) {
        FusedLocationProviderClient fusedLocationProviderClient = this.f27980c;
        Intrinsics.checkNotNull(fusedLocationProviderClient);
        Task currentLocation = fusedLocationProviderClient.getCurrentLocation(this.f27981d, (AbstractC4865a) null);
        Intrinsics.checkNotNull(currentLocation);
        C1921b2 c1921b2 = new C1921b2(0, new a(interfaceC1915a1));
        C4881q c4881q = (C4881q) currentLocation;
        c4881q.getClass();
        c4881q.f(AbstractC4875k.f55148a, c1921b2);
        c4881q.d(new X1(interfaceC1915a1, 1));
        int i10 = f27978e;
        int i11 = (i10 & 57) + (i10 | 57);
        f27979f = i11 % 128;
        if (i11 % 2 == 0) {
            int i12 = 90 / 0;
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(InterfaceC1915a1 interfaceC1915a1) {
        return a(new Object[]{this, interfaceC1915a1}, 781907880, C1935e1.vD14832N6715(), C1935e1.vD14832N6715(), C1935e1.vD14832N6715(), -781907879, C1935e1.vD14832N6715());
    }
}
