package pj;

import A.AbstractC0032a;
import Q0.M;
import Qk.C0723d;
import S0.C0872i;
import S0.C0874j;
import S0.C0876k;
import S0.InterfaceC0877l;
import T0.AbstractC0931u0;
import T0.P;
import W3.q;
import android.view.View;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import e0.C3095c;
import h0.C3474b;
import h0.C3497m0;
import h0.C3498n;
import h0.C3507s;
import h0.H0;
import h0.InterfaceC3475b0;
import h0.InterfaceC3489i0;
import h0.InterfaceC3500o;
import h0.W;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.UUID;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import oi.C4528d;
import p0.C4557b;
import q0.AbstractC4628k;
import q1.InterfaceC4633e;
import q1.t;
import r9.C4713k;
import t0.AbstractC4820a;
import t0.InterfaceC4837r;
import u1.C4895a;
import u1.C4897c;
import u1.C4898d;
import u1.n;
import u1.o;
import u1.p;
import ug.A0;

/* loaded from: classes4.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    public static C4713k f54024a;

    /* renamed from: b, reason: collision with root package name */
    public static C4528d f54025b;

    /* renamed from: c, reason: collision with root package name */
    public static Class f54026c;

    public static final void a(Function0 function0, o oVar, C4557b c4557b, InterfaceC3500o interfaceC3500o, int i10) {
        C4557b c4557b2;
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(826668973);
        int i11 = i10 | (c3507s.h(function0) ? 4 : 2) | (c3507s.f(oVar) ? 32 : 16);
        if (c3507s.N(i11 & 1, (i11 & 147) != 146)) {
            View view = (View) c3507s.j(AndroidCompositionLocals_androidKt.f21103f);
            InterfaceC4633e interfaceC4633e = (InterfaceC4633e) c3507s.j(AbstractC0931u0.f15469h);
            t tVar = (t) c3507s.j(AbstractC0931u0.n);
            androidx.compose.runtime.a p10 = C3474b.p(c3507s);
            c4557b2 = c4557b;
            InterfaceC3475b0 l10 = androidx.compose.runtime.d.l(c4557b2, c3507s);
            Object[] objArr = new Object[0];
            Object K5 = c3507s.K();
            W w6 = C3498n.f45850a;
            if (K5 == w6) {
                K5 = C4897c.f55311d;
                c3507s.g0(K5);
            }
            UUID uuid = (UUID) AbstractC4628k.c(objArr, (Function0) K5, c3507s);
            boolean f6 = c3507s.f(view) | c3507s.f(interfaceC4633e);
            Object K9 = c3507s.K();
            if (f6 || K9 == w6) {
                p pVar = new p(function0, oVar, view, tVar, interfaceC4633e, uuid);
                C4557b c4557b3 = new C4557b(true, 346960332, new C3095c(l10, 2));
                n nVar = pVar.f55347h;
                nVar.setParentCompositionContext(p10);
                ((H0) nVar.f55335j).setValue(c4557b3);
                nVar.n = true;
                nVar.c();
                c3507s.g0(pVar);
                K9 = pVar;
            }
            p pVar2 = (p) K9;
            Unit unit = Unit.INSTANCE;
            boolean h6 = c3507s.h(pVar2);
            Object K10 = c3507s.K();
            if (h6 || K10 == w6) {
                K10 = new S7.f(pVar2, null, 17);
                c3507s.g0(K10);
            }
            C3474b.f(c3507s, unit, (Function2) K10);
            boolean h10 = c3507s.h(pVar2);
            Object K11 = c3507s.K();
            if (h10 || K11 == w6) {
                K11 = new C4895a(pVar2, 0);
                c3507s.g0(K11);
            }
            C3474b.d(pVar2, (Function1) K11, c3507s);
            boolean h11 = c3507s.h(pVar2) | ((i11 & 14) == 4) | ((i11 & 112) == 32) | c3507s.d(tVar.ordinal());
            Object K12 = c3507s.K();
            if (h11 || K12 == w6) {
                K12 = new C0723d(pVar2, function0, oVar, tVar, 3);
                c3507s.g0(K12);
            }
            C3474b.h((Function0) K12, c3507s);
        } else {
            c4557b2 = c4557b;
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new P(function0, oVar, c4557b2, i10, 6);
        }
    }

    public static final void b(InterfaceC4837r interfaceC4837r, Function2 function2, InterfaceC3500o interfaceC3500o, int i10) {
        int i11;
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(1090521195);
        if ((i10 & 6) == 0) {
            i11 = (c3507s.f(interfaceC4837r) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c3507s.h(function2) ? 32 : 16;
        }
        if (c3507s.N(i11 & 1, (i11 & 19) != 18)) {
            Object K5 = c3507s.K();
            if (K5 == C3498n.f45850a) {
                K5 = C4898d.f55315b;
                c3507s.g0(K5);
            }
            M m = (M) K5;
            int hashCode = Long.hashCode(c3507s.f45926T);
            InterfaceC3489i0 l10 = c3507s.l();
            InterfaceC4837r c2 = AbstractC4820a.c(c3507s, interfaceC4837r);
            InterfaceC0877l.f14859d0.getClass();
            C0874j c0874j = C0876k.f14845b;
            int i12 = (((((i11 << 3) & 112) | (((i11 >> 3) & 14) | 384)) << 6) & 896) | 6;
            c3507s.Z();
            if (c3507s.f45925S) {
                c3507s.k(c0874j);
            } else {
                c3507s.j0();
            }
            C3474b.q(c3507s, m, C0876k.f14849f);
            C3474b.q(c3507s, l10, C0876k.f14848e);
            C0872i c0872i = C0876k.f14850g;
            if (c3507s.f45925S || !Intrinsics.areEqual(c3507s.K(), Integer.valueOf(hashCode))) {
                AbstractC0032a.k(hashCode, c3507s, hashCode, c0872i);
            }
            C3474b.q(c3507s, c2, C0876k.f14847d);
            function2.invoke(c3507s, Integer.valueOf((i12 >> 6) & 14));
            c3507s.p(true);
        } else {
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new q(interfaceC4837r, function2, i10, 1);
        }
    }

    public static final InterfaceC4837r c(InterfaceC4837r interfaceC4837r, float f6) {
        return f6 == 1.0f ? interfaceC4837r : androidx.compose.ui.graphics.a.c(interfaceC4837r, BitmapDescriptorFactory.HUE_RED, f6, null, 520187);
    }

    public static byte[] d(byte[] bArr) {
        int length = bArr.length;
        byte[] bArr2 = b.f54023b;
        int i10 = (length / 3) * 4;
        if (length % 3 > 0) {
            i10 += 4;
        }
        if (length > 0) {
            i10 += ((length - 1) / 57) + 1;
        }
        byte[] bArr3 = new byte[i10];
        int i11 = 0;
        int i12 = 0;
        int i13 = 19;
        while (true) {
            int i14 = i11 + 3;
            if (i14 > length) {
                break;
            }
            int i15 = (bArr[i11 + 2] & 255) | ((bArr[i11] & 255) << 16) | ((bArr[i11 + 1] & 255) << 8);
            bArr3[i12] = bArr2[(i15 >> 18) & 63];
            bArr3[i12 + 1] = bArr2[(i15 >> 12) & 63];
            bArr3[i12 + 2] = bArr2[(i15 >> 6) & 63];
            bArr3[i12 + 3] = bArr2[i15 & 63];
            int i16 = i12 + 4;
            i13--;
            if (i13 == 0) {
                i12 += 5;
                bArr3[i16] = 10;
                i13 = 19;
            } else {
                i12 = i16;
            }
            i11 = i14;
        }
        if (i11 == length - 1) {
            int i17 = (bArr[i11] & 255) << 4;
            bArr3[i12] = bArr2[(i17 >> 6) & 63];
            bArr3[i12 + 1] = bArr2[i17 & 63];
            bArr3[i12 + 2] = 61;
            bArr3[i12 + 3] = 61;
            bArr3[i12 + 4] = 10;
            return bArr3;
        }
        if (i11 != length - 2) {
            if (i12 > 0 && i13 != 19) {
                bArr3[i12] = 10;
            }
            return bArr3;
        }
        int i18 = ((bArr[i11 + 1] & 255) << 2) | ((bArr[i11] & 255) << 10);
        bArr3[i12] = bArr2[(i18 >> 12) & 63];
        bArr3[i12 + 1] = bArr2[(i18 >> 6) & 63];
        bArr3[i12 + 2] = bArr2[i18 & 63];
        bArr3[i12 + 3] = 61;
        bArr3[i12 + 4] = 10;
        return bArr3;
    }

    public static A0 e(List list) {
        Object obj = list.get(0);
        Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
        Object obj2 = list.get(1);
        Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
        Object obj3 = list.get(2);
        Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.collections.List<com.navideck.universal_ble.ManufacturerDataFilter>");
        return new A0((List) obj, (List) obj2, (List) obj3);
    }

    public static final void f(String message) {
        Intrinsics.d(message, "message");
        throw new IllegalArgumentException(message);
    }

    public static final void g(String message) {
        Intrinsics.d(message, "message");
        throw new IllegalStateException(message);
    }

    public static final void h(String message) {
        Intrinsics.d(message, "message");
        throw new IndexOutOfBoundsException(message);
    }

    public static final void i(String message) {
        Intrinsics.d(message, "message");
        throw new NoSuchElementException(message);
    }
}
