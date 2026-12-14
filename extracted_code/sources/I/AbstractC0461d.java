package I;

import A.AbstractC0032a;
import S0.C0872i;
import S0.C0874j;
import S0.C0876k;
import S0.InterfaceC0877l;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import h0.C3474b;
import h0.C3507s;
import h0.InterfaceC3489i0;
import h0.InterfaceC3500o;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import q1.AbstractC4632d;
import q1.C4631c;
import t0.AbstractC4820a;
import t0.InterfaceC4837r;

/* renamed from: I.d, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC0461d {

    /* renamed from: a, reason: collision with root package name */
    public static final C0460c f6798a = new C0460c(0);

    /* renamed from: b, reason: collision with root package name */
    public static final C0460c f6799b = new C0460c(1);

    /* renamed from: c, reason: collision with root package name */
    public static final R0.g f6800c = new R0.g(new H5.b(4));

    /* renamed from: d, reason: collision with root package name */
    public static final int f6801d = 9;

    /* renamed from: e, reason: collision with root package name */
    public static final int f6802e = 6;

    /* renamed from: f, reason: collision with root package name */
    public static final int f6803f = 10;

    /* renamed from: g, reason: collision with root package name */
    public static final int f6804g = 5;

    /* renamed from: h, reason: collision with root package name */
    public static final int f6805h = 15;

    public static final void a(InterfaceC3500o interfaceC3500o, InterfaceC4837r interfaceC4837r) {
        C0470m c0470m = C0470m.f6842c;
        C3507s c3507s = (C3507s) interfaceC3500o;
        int hashCode = Long.hashCode(c3507s.f45926T);
        InterfaceC4837r c2 = AbstractC4820a.c(interfaceC3500o, interfaceC4837r);
        InterfaceC3489i0 l10 = c3507s.l();
        InterfaceC0877l.f14859d0.getClass();
        C0874j c0874j = C0876k.f14845b;
        com.google.android.gms.auth.api.signin.internal.i iVar = c3507s.f45928a;
        c3507s.Z();
        if (c3507s.f45925S) {
            c3507s.k(c0874j);
        } else {
            c3507s.j0();
        }
        C3474b.q(interfaceC3500o, c0470m, C0876k.f14849f);
        C3474b.q(interfaceC3500o, l10, C0876k.f14848e);
        C3474b.q(interfaceC3500o, c2, C0876k.f14847d);
        C0872i c0872i = C0876k.f14850g;
        if (c3507s.f45925S || !Intrinsics.areEqual(c3507s.K(), Integer.valueOf(hashCode))) {
            AbstractC0032a.k(hashCode, c3507s, hashCode, c0872i);
        }
        c3507s.p(true);
    }

    public static long c(long j10, X x10) {
        X x11 = X.f6776a;
        return AbstractC4632d.a(x10 == x11 ? C4631c.j(j10) : C4631c.i(j10), x10 == x11 ? C4631c.h(j10) : C4631c.g(j10), x10 == x11 ? C4631c.i(j10) : C4631c.j(j10), x10 == x11 ? C4631c.g(j10) : C4631c.h(j10));
    }

    public static long d(int i10, long j10) {
        return AbstractC4632d.a(0, C4631c.h(j10), (i10 & 4) != 0 ? C4631c.i(j10) : 0, C4631c.g(j10));
    }

    public static final f0 e(Q0.L l10) {
        Object j10 = l10.j();
        if (j10 instanceof f0) {
            return (f0) j10;
        }
        return null;
    }

    public static final float f(f0 f0Var) {
        return f0Var != null ? f0Var.f6810a : BitmapDescriptorFactory.HUE_RED;
    }

    public static final Q0.N g(e0 e0Var, int i10, int i11, int i12, int i13, int i14, Q0.O o3, List list, Q0.b0[] b0VarArr, int i15, int i16, int[] iArr, int i17) {
        int i18;
        float f6;
        long j10;
        int i19;
        int i20;
        int i21;
        List list2 = list;
        long j11 = i14;
        int i22 = i16 - i15;
        int[] iArr2 = new int[i22];
        int i23 = i15;
        int i24 = 0;
        int i25 = 0;
        int i26 = 0;
        int i27 = 0;
        float f10 = BitmapDescriptorFactory.HUE_RED;
        while (i23 < i16) {
            Q0.L l10 = (Q0.L) list2.get(i23);
            float f11 = f(e(l10));
            if (f11 > BitmapDescriptorFactory.HUE_RED) {
                f10 += f11;
                i25++;
                j10 = j11;
                i19 = i23;
            } else {
                int i28 = i12 - i26;
                Q0.b0 b0Var = b0VarArr[i23];
                j10 = j11;
                if (b0Var == null) {
                    if (i12 == Integer.MAX_VALUE) {
                        i19 = i23;
                        i20 = i25;
                        i21 = Integer.MAX_VALUE;
                    } else {
                        i19 = i23;
                        i20 = i25;
                        i21 = i28 < 0 ? 0 : i28;
                    }
                    b0Var = l10.L(e0Var.g(0, i21, i13, false));
                } else {
                    i19 = i23;
                    i20 = i25;
                }
                Q0.b0 b0Var2 = b0Var;
                int h6 = e0Var.h(b0Var2);
                int b7 = e0Var.b(b0Var2);
                iArr2[i19 - i15] = h6;
                int i29 = i28 - h6;
                if (i29 < 0) {
                    i29 = 0;
                }
                i27 = Math.min(i14, i29);
                i26 += h6 + i27;
                i24 = Math.max(i24, b7);
                b0VarArr[i19] = b0Var2;
                i25 = i20;
            }
            i23 = i19 + 1;
            j11 = j10;
        }
        long j12 = j11;
        if (i25 == 0) {
            i26 -= i27;
            i18 = 0;
        } else {
            long j13 = (r22 - 1) * j12;
            long j14 = ((i12 != Integer.MAX_VALUE ? i12 : i10) - i26) - j13;
            if (j14 < 0) {
                j14 = 0;
            }
            float f12 = j14 / f10;
            for (int i30 = i15; i30 < i16; i30++) {
                j14 -= Math.round(f(e((Q0.L) list2.get(i30))) * f12);
            }
            int i31 = i15;
            int i32 = i24;
            int i33 = 0;
            while (i31 < i16) {
                if (b0VarArr[i31] == null) {
                    Q0.L l11 = (Q0.L) list2.get(i31);
                    f6 = f12;
                    f0 e10 = e(l11);
                    float f13 = f(e10);
                    if (f13 <= BitmapDescriptorFactory.HUE_RED) {
                        J.a.b("All weights <= 0 should have placeables");
                    }
                    int signum = Long.signum(j14);
                    long j15 = j14 - signum;
                    int max = Math.max(0, Math.round(f13 * f6) + signum);
                    Q0.b0 L10 = l11.L(e0Var.g((!(e10 != null ? e10.f6811b : true) || max == Integer.MAX_VALUE) ? 0 : max, max, i13, true));
                    int h10 = e0Var.h(L10);
                    int b8 = e0Var.b(L10);
                    iArr2[i31 - i15] = h10;
                    i33 += h10;
                    int max2 = Math.max(i32, b8);
                    b0VarArr[i31] = L10;
                    i32 = max2;
                    j14 = j15;
                } else {
                    f6 = f12;
                }
                i31++;
                list2 = list;
                f12 = f6;
            }
            i18 = (int) (i33 + j13);
            int i34 = i12 - i26;
            if (i18 < 0) {
                i18 = 0;
            }
            if (i18 > i34) {
                i18 = i34;
            }
            i24 = i32;
        }
        int i35 = i18 + i26;
        if (i35 < 0) {
            i35 = 0;
        }
        int max3 = Math.max(i35, i10);
        int max4 = Math.max(i24, Math.max(i11, 0));
        int[] iArr3 = new int[i22];
        e0Var.a(max3, o3, iArr2, iArr3);
        return e0Var.i(b0VarArr, o3, iArr3, max3, max4, iArr, i17, i15, i16);
    }

    public static final long h(long j10) {
        X x10 = X.f6776a;
        return AbstractC4632d.a(C4631c.j(j10), C4631c.h(j10), C4631c.i(j10), C4631c.g(j10));
    }

    public static final U i(I1.b bVar) {
        return new U(bVar.f6917a, bVar.f6918b, bVar.f6919c, bVar.f6920d);
    }

    public static final void j(StringBuilder sb2, String str) {
        if (sb2.length() > 0) {
            sb2.append('+');
        }
        sb2.append(str);
    }

    public abstract int b(int i10, q1.t tVar);
}
