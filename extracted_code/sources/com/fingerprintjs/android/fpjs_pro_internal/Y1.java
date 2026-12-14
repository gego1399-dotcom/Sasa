package com.fingerprintjs.android.fpjs_pro_internal;

import android.location.Location;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.tasks.Task;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import tc.AbstractC4875k;
import tc.C4881q;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/fingerprintjs/android/fpjs_pro_internal/a1;", "Landroid/location/Location;", "", "a", "(Lcom/fingerprintjs/android/fpjs_pro_internal/a1;)V"}, k = 3, mv = {1, 9, 0})
/* loaded from: classes3.dex */
final class Y1 extends Lambda implements Function1<InterfaceC1915a1, Unit> {

    /* renamed from: d, reason: collision with root package name */
    public static int f27857d = 0;

    /* renamed from: e, reason: collision with root package name */
    public static int f27858e = 1;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ FusedLocationProviderClient f27859c;

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\n\u0010\u0001\u001a\u0006*\u00020\u00000\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroid/location/Location;", "p0", "", "a", "(Landroid/location/Location;)V"}, k = 3, mv = {1, 9, 0})
    public static final class a extends Lambda implements Function1<Location, Unit> {

        /* renamed from: d, reason: collision with root package name */
        public static final int f27860d;

        /* renamed from: c, reason: collision with root package name */
        public final /* synthetic */ InterfaceC1915a1 f27861c;

        static {
            d();
            b();
            f27860d = 1;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC1915a1 interfaceC1915a1) {
            super(1);
            this.f27861c = interfaceC1915a1;
        }

        public static void b() {
        }

        public static void d() {
        }

        public final void a(Location location) {
            ((C1930d1) this.f27861c).a(location);
        }

        @Override // kotlin.jvm.functions.Function1
        public final /* synthetic */ Unit invoke(Location location) {
            int i10 = (f27860d + 13) % 2;
            a(location);
            Unit unit = Unit.INSTANCE;
            if (i10 == 0) {
                return unit;
            }
            throw null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Y1(FusedLocationProviderClient fusedLocationProviderClient) {
        super(1);
        this.f27859c = fusedLocationProviderClient;
    }

    public static /* synthetic */ Unit b(Object[] objArr, int i10, int i11, int i12, int i13, int i14, int i15) {
        int i16 = i15 | i10 | i11;
        int i17 = (~((~i11) | i10)) | i15;
        int i18 = ~((~i15) | i10);
        int i19 = (830210048 * i12) + (1823473664 * i14) + ((-2079064064) * i13) + (565098208 * i18) + (i17 * 565098208) + ((-565098208) * i16) + ((-1513965855) * i10) + ((1650805025 * i15) - 289800192);
        int j10 = Re.j.j(i12, -2047965933, (1132004924 * i14) + i15 + i10 + i13);
        if (Re.j.k(j10, -2108293120, (i12 * (-1468578859)) + (i14 * 1544553956) + (i13 * (-767559561)) + (i18 * 544) + (i17 * 544) + (i16 * (-544)) + (i10 * (-767559017)) + ((i15 * (-767560105)) - 1188649921), -2075787264, ((-1143341056) * j10) + i19) != 1) {
            Y1 y12 = (Y1) objArr[0];
            Object obj = objArr[1];
            f27857d = (f27858e + 89) % 128;
            y12.a((InterfaceC1915a1) obj);
            Unit unit = Unit.INSTANCE;
            int i20 = f27857d;
            f27858e = ((i20 & 67) + (i20 | 67)) % 128;
            return unit;
        }
        Function1 function1 = (Function1) objArr[0];
        Object obj2 = objArr[1];
        int i21 = f27858e + 19;
        f27857d = i21 % 128;
        int i22 = i21 % 2;
        function1.invoke(obj2);
        if (i22 != 0) {
            int i23 = 45 / 0;
        }
        int i24 = f27858e + 45;
        f27857d = i24 % 128;
        if (i24 % 2 == 0) {
            return null;
        }
        int i25 = 12 / 0;
        return null;
    }

    public final void a(InterfaceC1915a1 interfaceC1915a1) {
        FusedLocationProviderClient fusedLocationProviderClient = this.f27859c;
        Intrinsics.checkNotNull(fusedLocationProviderClient);
        Task lastLocation = fusedLocationProviderClient.getLastLocation();
        Intrinsics.checkNotNull(lastLocation);
        C1921b2 c1921b2 = new C1921b2(2, new a(interfaceC1915a1));
        C4881q c4881q = (C4881q) lastLocation;
        c4881q.getClass();
        c4881q.f(AbstractC4875k.f55148a, c1921b2);
        c4881q.d(new X1(interfaceC1915a1, 0));
        int i10 = f27858e + 31;
        f27857d = i10 % 128;
        if (i10 % 2 != 0) {
            int i11 = 37 / 0;
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(InterfaceC1915a1 interfaceC1915a1) {
        return b(new Object[]{this, interfaceC1915a1}, -1333316322, C1965k1.D8871(), C1965k1.D8871(), C1965k1.D8871(), C1965k1.D8871(), 1333316322);
    }
}
