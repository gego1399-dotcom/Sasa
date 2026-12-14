package com.fingerprintjs.android.fpjs_pro_internal;

import android.content.Context;
import android.location.Location;
import com.fingerprintjs.android.fpjs_pro.tools.threading.SafeWithTimeoutProContext;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.tasks.Task;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import tc.AbstractC4875k;
import tc.C4881q;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u000b¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lcom/fingerprintjs/android/fpjs_pro/tools/threading/SafeWithTimeoutProContext;", "Landroid/location/Location;", "a", "(Lcom/fingerprintjs/android/fpjs_pro/tools/threading/SafeWithTimeoutProContext;)Landroid/location/Location;"}, k = 3, mv = {1, 9, 0})
/* renamed from: com.fingerprintjs.android.fpjs_pro_internal.n2, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
final class C1981n2 extends Lambda implements Function1<SafeWithTimeoutProContext, Location> {

    /* renamed from: d, reason: collision with root package name */
    public static int f28311d = 0;

    /* renamed from: e, reason: collision with root package name */
    public static int f28312e = 1;

    /* renamed from: f, reason: collision with root package name */
    public static int f28313f;

    /* renamed from: g, reason: collision with root package name */
    public static int f28314g;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C1996r2 f28315c;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/fingerprintjs/android/fpjs_pro_internal/a1;", "Landroid/location/Location;", "", "a", "(Lcom/fingerprintjs/android/fpjs_pro_internal/a1;)V"}, k = 3, mv = {1, 9, 0})
    /* renamed from: com.fingerprintjs.android.fpjs_pro_internal.n2$a */
    public static final class a extends Lambda implements Function1<InterfaceC1915a1, Unit> {

        /* renamed from: d, reason: collision with root package name */
        public static int f28316d = 0;

        /* renamed from: e, reason: collision with root package name */
        public static int f28317e = 1;

        /* renamed from: c, reason: collision with root package name */
        public final /* synthetic */ FusedLocationProviderClient f28318c;

        @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\n\u0010\u0001\u001a\u0006*\u00020\u00000\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroid/location/Location;", "p0", "", "a", "(Landroid/location/Location;)V"}, k = 3, mv = {1, 9, 0})
        /* renamed from: com.fingerprintjs.android.fpjs_pro_internal.n2$a$a, reason: collision with other inner class name */
        public static final class C0002a extends Lambda implements Function1<Location, Unit> {

            /* renamed from: d, reason: collision with root package name */
            public static int f28319d = 0;

            /* renamed from: e, reason: collision with root package name */
            public static int f28320e = 1;

            /* renamed from: c, reason: collision with root package name */
            public final /* synthetic */ InterfaceC1915a1 f28321c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0002a(InterfaceC1915a1 interfaceC1915a1) {
                super(1);
                this.f28321c = interfaceC1915a1;
            }

            public final void a(Location location) {
                f28320e = (f28319d + 53) % 128;
                ((C1930d1) this.f28321c).a(location);
                int i10 = f28320e;
                int i11 = ((i10 | 33) << 1) - (i10 ^ 33);
                f28319d = i11 % 128;
                if (i11 % 2 != 0) {
                    throw null;
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Unit invoke(Location location) {
                int i10 = f28319d + 81;
                f28320e = i10 % 128;
                int i11 = i10 % 2;
                a(location);
                Unit unit = Unit.INSTANCE;
                if (i11 == 0) {
                    int i12 = 60 / 0;
                }
                int i13 = f28319d;
                int i14 = (i13 ^ 75) + ((i13 & 75) << 1);
                f28320e = i14 % 128;
                if (i14 % 2 != 0) {
                    return unit;
                }
                throw null;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(FusedLocationProviderClient fusedLocationProviderClient) {
            super(1);
            this.f28318c = fusedLocationProviderClient;
        }

        public static /* synthetic */ Unit b(Object[] objArr, int i10, int i11, int i12, int i13, int i14, int i15) {
            int i16 = ~i14;
            int i17 = (~(i16 | i11)) | i12;
            int i18 = ~i12;
            int i19 = ~(i18 | i11 | i14);
            int i20 = (~(i14 | i18)) | i11 | (~(i16 | i12));
            int i21 = 1303248896 * i13;
            int i22 = (808452096 * i10) + (1454768128 * i15) + i21 + ((-14360446) * i20) + (14360446 * i19) + (i17 * 14360446) + (1288888451 * i12) + (1317609343 * i11) + 1063714816;
            int j10 = Re.j.j(i10, -2062754392, ((-381402339) * i15) + i11 + i12 + i13);
            if (Re.j.k(j10, -427491328, (i10 * 1682205048) + (i15 * (-1583251481)) + (i13 * (-1355236397)) + (i20 * 294) + (i19 * (-294)) + (i17 * (-294)) + (i12 * (-1355236103)) + ((i11 * (-1355236691)) - 921838429), 844169216, ((-1790509056) * j10) + i22) != 1) {
                a aVar = (a) objArr[0];
                Object obj = objArr[1];
                int i23 = f28317e + 17;
                f28316d = i23 % 128;
                int i24 = i23 % 2;
                aVar.a((InterfaceC1915a1) obj);
                Unit unit = Unit.INSTANCE;
                if (i24 != 0) {
                    throw null;
                }
                int i25 = f28317e;
                f28316d = ((i25 & 1) + (i25 | 1)) % 128;
                return unit;
            }
            InterfaceC1915a1 interfaceC1915a1 = (InterfaceC1915a1) objArr[0];
            int i26 = f28317e;
            int i27 = (i26 & 93) + (i26 | 93);
            f28316d = i27 % 128;
            int i28 = i27 % 2;
            ((C1930d1) interfaceC1915a1).a(null);
            if (i28 != 0) {
                throw null;
            }
            int i29 = f28317e + 87;
            f28316d = i29 % 128;
            if (i29 % 2 == 0) {
                return null;
            }
            throw null;
        }

        public final void a(InterfaceC1915a1 interfaceC1915a1) {
            FusedLocationProviderClient fusedLocationProviderClient = this.f28318c;
            Intrinsics.checkNotNull(fusedLocationProviderClient);
            Task lastLocation = fusedLocationProviderClient.getLastLocation();
            Intrinsics.checkNotNull(lastLocation);
            C1921b2 c1921b2 = new C1921b2(1, new C0002a(interfaceC1915a1));
            C4881q c4881q = (C4881q) lastLocation;
            c4881q.getClass();
            c4881q.f(AbstractC4875k.f55148a, c1921b2);
            c4881q.d(new X1(interfaceC1915a1, 2));
            int i10 = f28317e + 63;
            f28316d = i10 % 128;
            if (i10 % 2 != 0) {
                int i11 = 0 / 0;
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public final /* synthetic */ Unit invoke(InterfaceC1915a1 interfaceC1915a1) {
            int vD14832N6715 = C2.vD14832N6715();
            return b(new Object[]{this, interfaceC1915a1}, C2.vD14832N6715(), -798470760, 798470760, C2.vD14832N6715(), vD14832N6715, C2.vD14832N6715());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1981n2(C1996r2 c1996r2) {
        super(1);
        this.f28315c = c1996r2;
    }

    public final Location a(SafeWithTimeoutProContext safeWithTimeoutProContext) {
        FusedLocationProviderClient fusedLocationProviderClient = LocationServices.getFusedLocationProviderClient((Context) C1996r2.b(new Object[]{this.f28315c}, C1935e1.vD14832N6715(), C1935e1.vD14832N6715(), 1233890339, C1935e1.vD14832N6715(), C1935e1.vD14832N6715(), -1233890337));
        Intrinsics.checkNotNull(fusedLocationProviderClient);
        a aVar = new a(fusedLocationProviderClient);
        C1930d1 c1930d1 = new C1930d1();
        aVar.invoke(c1930d1);
        Location location = (Location) c1930d1.b();
        f28312e = (f28311d + 77) % 128;
        return location;
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Location invoke(SafeWithTimeoutProContext safeWithTimeoutProContext) {
        int i10 = f28311d;
        f28312e = (((i10 | 119) << 1) - (i10 ^ 119)) % 128;
        Location a2 = a(safeWithTimeoutProContext);
        int i11 = f28312e;
        int i12 = ((i11 | 17) << 1) - (i11 ^ 17);
        f28311d = i12 % 128;
        if (i12 % 2 == 0) {
            return a2;
        }
        throw null;
    }
}
