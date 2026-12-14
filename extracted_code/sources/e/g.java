package E;

import A.AbstractC0032a;
import A0.B;
import A0.C0076u;
import A0.M;
import B.L0;
import B5.b0;
import D.C0249w;
import I.AbstractC0467j;
import I.AbstractC0471n;
import I.C0460c;
import I.C0465h;
import I.C0475s;
import I.C0476t;
import I.V;
import I.g0;
import I.i0;
import I.r;
import Kj.n;
import P.W;
import S0.C0872i;
import S0.C0874j;
import S0.C0876k;
import S0.InterfaceC0877l;
import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.ui.draw.ShadowGraphicsLayerElement;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import h0.C;
import h0.C3474b;
import h0.C3497m0;
import h0.C3498n;
import h0.C3507s;
import h0.InterfaceC3489i0;
import h0.InterfaceC3500o;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.chromium.net.impl.JavaUploadDataSinkBase;
import p0.C4557b;
import t0.AbstractC4820a;
import t0.C4822c;
import t0.C4828i;
import t0.C4834o;
import t0.InterfaceC4837r;
import u1.h;
import u1.w;

/* loaded from: classes3.dex */
public abstract class g {

    /* renamed from: a, reason: collision with root package name */
    public static final c f3623a;

    static {
        w wVar = w.f55376a;
        C c2 = h.f55326a;
        w wVar2 = w.f55376a;
        w wVar3 = w.f55376a;
        long j10 = C0076u.f322d;
        long j11 = C0076u.f320b;
        f3623a = new c(j10, j11, j11, C0076u.b(0.38f, j11), C0076u.b(0.38f, j11));
    }

    public static final void a(c cVar, InterfaceC4837r interfaceC4837r, C4557b c4557b, InterfaceC3500o interfaceC3500o, int i10) {
        int i11;
        boolean z5;
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(621449936);
        if ((i10 & 6) == 0) {
            i11 = (c3507s.f(cVar) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c3507s.f(interfaceC4837r) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i11 |= c3507s.h(c4557b) ? 256 : 128;
        }
        if (c3507s.N(i11 & 1, (i11 & 147) != 146)) {
            float f6 = f.f3612d;
            O.f a2 = O.g.a(f.f3613e);
            if ((4 & 28) != 0) {
                z5 = Float.compare(f6, (float) 0) > 0;
            } else {
                z5 = false;
            }
            long j10 = B.f225a;
            InterfaceC4837r a10 = androidx.compose.foundation.a.a((Float.compare(f6, (float) 0) > 0 || z5) ? interfaceC4837r.d(new ShadowGraphicsLayerElement(f6, a2, z5, j10, j10)) : interfaceC4837r, cVar.f3600a, M.f243a);
            V v10 = V.f6771a;
            InterfaceC4837r Y10 = Mj.a.Y(androidx.compose.foundation.layout.b.g(androidx.compose.foundation.layout.b.j(a10), BitmapDescriptorFactory.HUE_RED, f.f3617i, 1), Mj.a.P(c3507s));
            int i12 = (i11 << 3) & 7168;
            C0475s a11 = r.a(AbstractC0467j.f6827c, C4822c.m, c3507s, 0);
            int hashCode = Long.hashCode(c3507s.f45926T);
            InterfaceC3489i0 l10 = c3507s.l();
            InterfaceC4837r c2 = AbstractC4820a.c(c3507s, Y10);
            InterfaceC0877l.f14859d0.getClass();
            C0874j c0874j = C0876k.f14845b;
            c3507s.Z();
            if (c3507s.f45925S) {
                c3507s.k(c0874j);
            } else {
                c3507s.j0();
            }
            C3474b.q(c3507s, a11, C0876k.f14849f);
            C3474b.q(c3507s, l10, C0876k.f14848e);
            C0872i c0872i = C0876k.f14850g;
            if (c3507s.f45925S || !Intrinsics.areEqual(c3507s.K(), Integer.valueOf(hashCode))) {
                AbstractC0032a.k(hashCode, c3507s, hashCode, c0872i);
            }
            C3474b.q(c3507s, c2, C0876k.f14847d);
            c4557b.invoke(C0476t.f6893a, c3507s, Integer.valueOf(((i12 >> 6) & 112) | 6));
            c3507s.p(true);
        } else {
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new D9.h(cVar, interfaceC4837r, c4557b, i10, 2);
        }
    }

    public static final void b(InterfaceC4837r interfaceC4837r, c cVar, Function1 function1, InterfaceC3500o interfaceC3500o, int i10, int i11) {
        int i12;
        int i13;
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(-1430784946);
        int i14 = i11 & 1;
        if (i14 != 0) {
            i12 = i10 | 6;
        } else {
            i12 = (c3507s.f(interfaceC4837r) ? 4 : 2) | i10;
        }
        int i15 = i11 & 2;
        if (i15 != 0) {
            i13 = i12 | 48;
        } else {
            i13 = i12 | (c3507s.f(cVar) ? 32 : 16);
        }
        int i16 = i13 | (c3507s.h(function1) ? 256 : 128);
        if (c3507s.N(i16 & 1, (i16 & 147) != 146)) {
            if (i14 != 0) {
                interfaceC4837r = C4834o.f54997a;
            }
            if (i15 != 0) {
                cVar = f3623a;
            }
            a(cVar, interfaceC4837r, p0.h.d(860259975, new C0249w(2, function1, cVar), c3507s), c3507s, ((i16 << 3) & 112) | ((i16 >> 3) & 14) | 384);
        } else {
            c3507s.Q();
        }
        InterfaceC4837r interfaceC4837r2 = interfaceC4837r;
        c cVar2 = cVar;
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new D9.h(interfaceC4837r2, cVar2, function1, i10, i11);
        }
    }

    public static final void c(String str, c cVar, InterfaceC4837r interfaceC4837r, n nVar, Function0 function0, InterfaceC3500o interfaceC3500o, int i10) {
        int i11;
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(-1027365588);
        if ((i10 & 6) == 0) {
            i11 = (c3507s.f(str) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c3507s.g(true) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i11 |= c3507s.f(cVar) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c3507s.f(interfaceC4837r) ? 2048 : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c3507s.h(nVar) ? 16384 : JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE;
        }
        if ((196608 & i10) == 0) {
            i11 |= c3507s.h(function0) ? 131072 : 65536;
        }
        if (c3507s.N(i11 & 1, (74899 & i11) != 74898)) {
            C4828i c4828i = f.f3614f;
            C0460c c0460c = AbstractC0467j.f6825a;
            float f6 = f.f3616h;
            C0465h g8 = AbstractC0467j.g(f6);
            boolean z5 = ((i11 & 112) == 32) | ((458752 & i11) == 131072);
            Object K5 = c3507s.K();
            if (z5 || K5 == C3498n.f45850a) {
                K5 = new b0(1, function0);
                c3507s.g0(K5);
            }
            InterfaceC4837r d7 = androidx.compose.foundation.a.e(interfaceC4837r, str, null, (Function0) K5, 12).d(androidx.compose.foundation.layout.c.f20740a);
            float f10 = f.f3609a;
            float f11 = f.f3610b;
            float f12 = f.f3611c;
            InterfaceC4837r g9 = androidx.compose.foundation.layout.b.g(androidx.compose.foundation.layout.c.i(d7, f10, f12, f11, f12), f6, BitmapDescriptorFactory.HUE_RED, 2);
            i0 a2 = g0.a(g8, c4828i, c3507s, 54);
            int hashCode = Long.hashCode(c3507s.f45926T);
            InterfaceC3489i0 l10 = c3507s.l();
            InterfaceC4837r c2 = AbstractC4820a.c(c3507s, g9);
            InterfaceC0877l.f14859d0.getClass();
            C0874j c0874j = C0876k.f14845b;
            c3507s.Z();
            if (c3507s.f45925S) {
                c3507s.k(c0874j);
            } else {
                c3507s.j0();
            }
            C0872i c0872i = C0876k.f14849f;
            C3474b.q(c3507s, a2, c0872i);
            C0872i c0872i2 = C0876k.f14848e;
            C3474b.q(c3507s, l10, c0872i2);
            C0872i c0872i3 = C0876k.f14850g;
            if (c3507s.f45925S || !Intrinsics.areEqual(c3507s.K(), Integer.valueOf(hashCode))) {
                AbstractC0032a.k(hashCode, c3507s, hashCode, c0872i3);
            }
            C0872i c0872i4 = C0876k.f14847d;
            C3474b.q(c3507s, c2, c0872i4);
            if (nVar == null) {
                c3507s.W(-1483499797);
                c3507s.p(false);
            } else {
                c3507s.W(-1483499796);
                float f13 = f.f3618j;
                InterfaceC4837r f14 = androidx.compose.foundation.layout.c.f(C4834o.f54997a, f13, BitmapDescriptorFactory.HUE_RED, f13, f13, 2);
                Q0.M d8 = AbstractC0471n.d(C4822c.f54971a, false);
                int hashCode2 = Long.hashCode(c3507s.f45926T);
                InterfaceC3489i0 l11 = c3507s.l();
                InterfaceC4837r c4 = AbstractC4820a.c(c3507s, f14);
                c3507s.Z();
                if (c3507s.f45925S) {
                    c3507s.k(c0874j);
                } else {
                    c3507s.j0();
                }
                C3474b.q(c3507s, d8, c0872i);
                C3474b.q(c3507s, l11, c0872i2);
                if (c3507s.f45925S || !Intrinsics.areEqual(c3507s.K(), Integer.valueOf(hashCode2))) {
                    AbstractC0032a.k(hashCode2, c3507s, hashCode2, c0872i3);
                }
                C3474b.q(c3507s, c4, c0872i4);
                nVar.invoke(new C0076u(cVar.f3602c), c3507s, 0);
                c3507s.p(true);
                Unit unit = Unit.INSTANCE;
                c3507s.p(false);
            }
            d1.M m = new d1.M(cVar.f3601b, f.m, f.n, null, null, f.f3622p, f.f3615g, f.f3621o, 0, 16613240);
            if (1.0f <= 0.0d) {
                J.a.a("invalid weight; must be greater than zero");
            }
            W.c(str, new LayoutWeightElement(1.0f, true), m, null, 0, false, 1, 0, null, c3507s, (i11 & 14) | 1572864, 952);
            c3507s.p(true);
        } else {
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new L0(str, cVar, interfaceC4837r, nVar, function0, i10, 1);
        }
    }
}
