package e0;

import A.AbstractC0032a;
import B.C0124a;
import I.AbstractC0471n;
import S0.C0872i;
import S0.C0874j;
import S0.C0876k;
import S0.InterfaceC0877l;
import T0.AbstractC0931u0;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import g0.AbstractC3344s;
import h0.C3474b;
import h0.C3497m0;
import h0.C3498n;
import h0.C3507s;
import h0.InterfaceC3489i0;
import h0.InterfaceC3500o;
import i1.InterfaceC3644G;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import oi.C4529e;
import org.chromium.net.impl.JavaUploadDataSinkBase;
import p0.C4557b;
import q1.C4631c;
import q1.InterfaceC4633e;
import t0.AbstractC4820a;
import t0.C4822c;
import t0.C4829j;
import t0.C4834o;
import t0.InterfaceC4837r;

/* loaded from: classes3.dex */
public abstract class T0 {

    /* renamed from: a, reason: collision with root package name */
    public static final float f43457a = 4;

    /* renamed from: b, reason: collision with root package name */
    public static final long f43458b;

    static {
        long j10 = AbstractC3344s.f45034l;
        q1.x[] xVarArr = q1.v.f54263b;
        long j11 = 1095216660480L & j10;
        if (j11 == 0) {
            q1.m.a("Cannot perform operation for Unspecified type.");
        }
        f43458b = q1.w.l(q1.v.c(j10) / 2, j11);
    }

    public static final void a(String str, C0124a c0124a, InterfaceC4837r interfaceC4837r, boolean z5, d1.M m, Function2 function2, Function2 function22, Function2 function23, Function2 function24, boolean z6, InterfaceC3644G interfaceC3644G, P.Y y6, P.X x10, boolean z10, int i10, int i11, A0.Q q5, y1 y1Var, InterfaceC3500o interfaceC3500o, int i12) {
        C3507s c3507s;
        C3507s c3507s2 = (C3507s) interfaceC3500o;
        c3507s2.X(-1922450045);
        int i13 = i12 | (c3507s2.f(str) ? 4 : 2) | (c3507s2.h(c0124a) ? 32 : 16) | (c3507s2.f(interfaceC4837r) ? 256 : 128) | (c3507s2.g(z5) ? 2048 : 1024) | 24576 | (c3507s2.f(m) ? 131072 : 65536) | (c3507s2.h(function2) ? 1048576 : 524288) | (c3507s2.h(function22) ? 8388608 : 4194304) | (c3507s2.h(function23) ? 67108864 : 33554432) | (c3507s2.h(function24) ? 536870912 : 268435456);
        int i14 = (c3507s2.g(z6) ? (char) 2048 : (char) 1024) | 438 | (c3507s2.f(interfaceC3644G) ? 16384 : JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE) | (c3507s2.f(y6) ? (char) 0 : (char) 0) | (c3507s2.f(x10) ? (char) 0 : (char) 0) | (c3507s2.g(z10) ? (char) 0 : (char) 0) | (c3507s2.d(i10) ? (char) 0 : (char) 0) | (c3507s2.d(i11) ? (char) 0 : (char) 0);
        int i15 = 6 | (c3507s2.f(q5) ? ' ' : (char) 16) | (c3507s2.f(y1Var) ? 256 : 128);
        if ((i13 & 306783379) == 306783378 && (i14 & 306783379) == 306783378 && (i15 & 147) == 146 && c3507s2.z()) {
            c3507s2.Q();
            c3507s = c3507s2;
        } else {
            c3507s2.S();
            if ((i12 & 1) != 0 && !c3507s2.x()) {
                c3507s2.Q();
            }
            c3507s2.q();
            c3507s2.W(30062948);
            Object K5 = c3507s2.K();
            if (K5 == C3498n.f45850a) {
                K5 = new G.j();
                c3507s2.g0(K5);
            }
            G.j jVar = (G.j) K5;
            boolean z11 = false;
            c3507s2.p(false);
            c3507s2.W(30069058);
            long b7 = m.b();
            if (b7 == 16) {
                b7 = !z5 ? y1Var.f43830c : z6 ? y1Var.f43831d : ((Boolean) za.i.k(jVar, c3507s2, 0).getValue()).booleanValue() ? y1Var.f43828a : y1Var.f43829b;
                z11 = false;
            }
            long j10 = b7;
            c3507s2.p(z11);
            d1.M d7 = m.d(new d1.M(j10, 0L, null, null, null, 0L, 0, 0L, 0, 16777214));
            InterfaceC4633e interfaceC4633e = (InterfaceC4633e) c3507s2.j(AbstractC0931u0.f15469h);
            C4529e a2 = a0.d0.f19535a.a(y1Var.f43838k);
            P0 p02 = new P0(interfaceC4837r, function2, interfaceC4633e, z6, y1Var, str, c0124a, z5, d7, y6, x10, z10, i10, i11, interfaceC3644G, jVar, function22, function23, function24, q5);
            c3507s = c3507s2;
            C3474b.a(a2, p0.h.d(-1886965181, p02, c3507s), c3507s, 56);
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new Q0(str, c0124a, interfaceC4837r, z5, m, function2, function22, function23, function24, z6, interfaceC3644G, y6, x10, z10, i10, i11, q5, y1Var, i12);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r10v30 */
    public static final void b(Function2 function2, Kj.n nVar, Function2 function22, Function2 function23, Function2 function24, Function2 function25, Function2 function26, boolean z5, float f6, Function1 function1, C4557b c4557b, Function2 function27, I.b0 b0Var, InterfaceC3500o interfaceC3500o, int i10, int i11) {
        int i12;
        int i13;
        I.b0 b0Var2;
        C4829j c4829j;
        Function2 function28;
        Function2 function29;
        C4829j c4829j2;
        Function2 function210;
        float f10;
        Function2 function211;
        float f11;
        Function2 function212;
        boolean z6;
        Function2 function213;
        Function2 function214;
        Function2 function215;
        C4829j c4829j3 = C4822c.f54975e;
        C4829j c4829j4 = C4822c.f54971a;
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(1408290209);
        int i14 = i10 & 6;
        C4834o c4834o = C4834o.f54997a;
        if (i14 == 0) {
            i12 = i10 | (c3507s.f(c4834o) ? 4 : 2);
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= c3507s.h(function2) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i12 |= c3507s.h(nVar) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i12 |= c3507s.h(function22) ? 2048 : 1024;
        }
        if ((i10 & 24576) == 0) {
            i12 |= c3507s.h(function23) ? 16384 : JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE;
        }
        if ((196608 & i10) == 0) {
            i12 |= c3507s.h(function24) ? 131072 : 65536;
        }
        if ((1572864 & i10) == 0) {
            i12 |= c3507s.h(function25) ? 1048576 : 524288;
        }
        if ((12582912 & i10) == 0) {
            i12 |= c3507s.h(function26) ? 8388608 : 4194304;
        }
        if ((100663296 & i10) == 0) {
            i12 |= c3507s.g(z5) ? 67108864 : 33554432;
        }
        if ((i10 & 805306368) == 0) {
            i12 |= c3507s.c(f6) ? 536870912 : 268435456;
        }
        if ((i11 & 6) == 0) {
            i13 = i11 | (c3507s.h(function1) ? 4 : 2);
        } else {
            i13 = i11;
        }
        if ((i11 & 48) == 0) {
            i13 |= c3507s.h(c4557b) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i13 |= c3507s.h(function27) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            b0Var2 = b0Var;
            i13 |= c3507s.f(b0Var2) ? 2048 : 1024;
        } else {
            b0Var2 = b0Var;
        }
        int i15 = i13;
        if ((i12 & 306783379) == 306783378 && (i15 & 1171) == 1170 && c3507s.z()) {
            c3507s.Q();
            function215 = function22;
            function213 = function27;
            function214 = function2;
            f11 = f6;
        } else {
            boolean z10 = ((i15 & 14) == 4) | ((i12 & 234881024) == 67108864) | ((i12 & 1879048192) == 536870912) | ((i15 & 7168) == 2048);
            Object K5 = c3507s.K();
            if (z10 || K5 == C3498n.f45850a) {
                K5 = new V0(function1, z5, f6, b0Var2);
                c3507s.g0(K5);
            }
            V0 v02 = (V0) K5;
            q1.t tVar = (q1.t) c3507s.j(AbstractC0931u0.n);
            int hashCode = Long.hashCode(c3507s.f45926T);
            InterfaceC3489i0 l10 = c3507s.l();
            InterfaceC4837r c2 = AbstractC4820a.c(c3507s, c4834o);
            InterfaceC0877l.f14859d0.getClass();
            C0874j c0874j = C0876k.f14845b;
            c3507s.Z();
            if (c3507s.f45925S) {
                c3507s.k(c0874j);
            } else {
                c3507s.j0();
            }
            C0872i c0872i = C0876k.f14849f;
            C3474b.q(c3507s, v02, c0872i);
            C0872i c0872i2 = C0876k.f14848e;
            C3474b.q(c3507s, l10, c0872i2);
            C0872i c0872i3 = C0876k.f14850g;
            if (c3507s.f45925S || !Intrinsics.areEqual(c3507s.K(), Integer.valueOf(hashCode))) {
                AbstractC0032a.k(hashCode, c3507s, hashCode, c0872i3);
            }
            C0872i c0872i4 = C0876k.f14847d;
            C3474b.q(c3507s, c2, c0872i4);
            c4557b.invoke(c3507s, Integer.valueOf((i15 >> 3) & 14));
            c3507s.W(250370369);
            if (function23 != null) {
                InterfaceC4837r d7 = androidx.compose.ui.layout.a.c(c4834o, "Leading").d(f0.K.f44320i);
                c4829j = c4829j3;
                Q0.M d8 = AbstractC0471n.d(c4829j, false);
                int hashCode2 = Long.hashCode(c3507s.f45926T);
                InterfaceC3489i0 l11 = c3507s.l();
                InterfaceC4837r c4 = AbstractC4820a.c(c3507s, d7);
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
                function23.invoke(c3507s, Integer.valueOf((i12 >> 12) & 14));
                c3507s.p(true);
            } else {
                c4829j = c4829j3;
            }
            ?? r10 = 0;
            c3507s.p(false);
            c3507s.W(250379492);
            if (function24 != null) {
                InterfaceC4837r d10 = androidx.compose.ui.layout.a.c(c4834o, "Trailing").d(f0.K.f44320i);
                Q0.M d11 = AbstractC0471n.d(c4829j, false);
                int hashCode3 = Long.hashCode(c3507s.f45926T);
                InterfaceC3489i0 l12 = c3507s.l();
                InterfaceC4837r c10 = AbstractC4820a.c(c3507s, d10);
                c3507s.Z();
                if (c3507s.f45925S) {
                    c3507s.k(c0874j);
                } else {
                    c3507s.j0();
                }
                C3474b.q(c3507s, d11, c0872i);
                C3474b.q(c3507s, l12, c0872i2);
                if (c3507s.f45925S || !Intrinsics.areEqual(c3507s.K(), Integer.valueOf(hashCode3))) {
                    AbstractC0032a.k(hashCode3, c3507s, hashCode3, c0872i3);
                }
                C3474b.q(c3507s, c10, c0872i4);
                Function2 function216 = function24;
                function216.invoke(c3507s, Integer.valueOf((i12 >> 15) & 14));
                c3507s.p(true);
                r10 = 0;
                function28 = function216;
            } else {
                function28 = function24;
            }
            c3507s.p(r10);
            float c11 = androidx.compose.foundation.layout.b.c(b0Var2, tVar);
            float b7 = androidx.compose.foundation.layout.b.b(b0Var2, tVar);
            if (function23 != null) {
                c11 -= f0.K.f44314c;
                float f12 = (float) r10;
                if (c11 < f12) {
                    c11 = f12;
                }
            }
            float f13 = c11;
            if (function28 != null) {
                b7 -= f0.K.f44314c;
                float f14 = (float) r10;
                if (b7 < f14) {
                    b7 = f14;
                }
            }
            c3507s.W(250410106);
            if (function25 != null) {
                InterfaceC4837r i16 = androidx.compose.foundation.layout.b.i(androidx.compose.foundation.layout.c.n(androidx.compose.foundation.layout.c.d(androidx.compose.ui.layout.a.c(c4834o, "Prefix"), f0.K.f44317f, BitmapDescriptorFactory.HUE_RED, 2)), f13, BitmapDescriptorFactory.HUE_RED, f0.K.f44316e, BitmapDescriptorFactory.HUE_RED, 10);
                c4829j2 = c4829j4;
                Q0.M d12 = AbstractC0471n.d(c4829j2, false);
                int hashCode4 = Long.hashCode(c3507s.f45926T);
                InterfaceC3489i0 l13 = c3507s.l();
                InterfaceC4837r c12 = AbstractC4820a.c(c3507s, i16);
                c3507s.Z();
                if (c3507s.f45925S) {
                    c3507s.k(c0874j);
                } else {
                    c3507s.j0();
                }
                C3474b.q(c3507s, d12, c0872i);
                C3474b.q(c3507s, l13, c0872i2);
                if (c3507s.f45925S || !Intrinsics.areEqual(c3507s.K(), Integer.valueOf(hashCode4))) {
                    AbstractC0032a.k(hashCode4, c3507s, hashCode4, c0872i3);
                }
                C3474b.q(c3507s, c12, c0872i4);
                Function2 function217 = function25;
                function217.invoke(c3507s, Integer.valueOf((i12 >> 18) & 14));
                c3507s.p(true);
                function29 = function217;
            } else {
                function29 = function25;
                c4829j2 = c4829j4;
            }
            c3507s.p(false);
            c3507s.W(250422072);
            if (function26 != null) {
                f10 = b7;
                InterfaceC4837r i17 = androidx.compose.foundation.layout.b.i(androidx.compose.foundation.layout.c.n(androidx.compose.foundation.layout.c.d(androidx.compose.ui.layout.a.c(c4834o, "Suffix"), f0.K.f44317f, BitmapDescriptorFactory.HUE_RED, 2)), f0.K.f44316e, BitmapDescriptorFactory.HUE_RED, f10, BitmapDescriptorFactory.HUE_RED, 10);
                Q0.M d13 = AbstractC0471n.d(c4829j2, false);
                int hashCode5 = Long.hashCode(c3507s.f45926T);
                InterfaceC3489i0 l14 = c3507s.l();
                InterfaceC4837r c13 = AbstractC4820a.c(c3507s, i17);
                c3507s.Z();
                if (c3507s.f45925S) {
                    c3507s.k(c0874j);
                } else {
                    c3507s.j0();
                }
                C3474b.q(c3507s, d13, c0872i);
                C3474b.q(c3507s, l14, c0872i2);
                if (c3507s.f45925S || !Intrinsics.areEqual(c3507s.K(), Integer.valueOf(hashCode5))) {
                    AbstractC0032a.k(hashCode5, c3507s, hashCode5, c0872i3);
                }
                C3474b.q(c3507s, c13, c0872i4);
                Function2 function218 = function26;
                function218.invoke(c3507s, Integer.valueOf((i12 >> 21) & 14));
                c3507s.p(true);
                function210 = function218;
            } else {
                function210 = function26;
                f10 = b7;
            }
            c3507s.p(false);
            float f15 = f0.K.f44317f;
            InterfaceC4837r i18 = androidx.compose.foundation.layout.b.i(androidx.compose.foundation.layout.c.n(androidx.compose.foundation.layout.c.d(c4834o, f15, BitmapDescriptorFactory.HUE_RED, 2)), function29 == null ? f13 : 0, BitmapDescriptorFactory.HUE_RED, function210 == null ? f10 : 0, BitmapDescriptorFactory.HUE_RED, 10);
            c3507s.W(250444361);
            if (nVar != null) {
                nVar.invoke(androidx.compose.ui.layout.a.c(c4834o, "Hint").d(i18), c3507s, Integer.valueOf((i12 >> 3) & 112));
            }
            c3507s.p(false);
            InterfaceC4837r d14 = androidx.compose.ui.layout.a.c(c4834o, "TextField").d(i18);
            Q0.M d15 = AbstractC0471n.d(c4829j2, true);
            int hashCode6 = Long.hashCode(c3507s.f45926T);
            InterfaceC3489i0 l15 = c3507s.l();
            InterfaceC4837r c14 = AbstractC4820a.c(c3507s, d14);
            c3507s.Z();
            if (c3507s.f45925S) {
                c3507s.k(c0874j);
            } else {
                c3507s.j0();
            }
            C3474b.q(c3507s, d15, c0872i);
            C3474b.q(c3507s, l15, c0872i2);
            if (c3507s.f45925S || !Intrinsics.areEqual(c3507s.K(), Integer.valueOf(hashCode6))) {
                AbstractC0032a.k(hashCode6, c3507s, hashCode6, c0872i3);
            }
            C3474b.q(c3507s, c14, c0872i4);
            Function2 function219 = function2;
            function219.invoke(c3507s, Integer.valueOf((i12 >> 3) & 14));
            c3507s.p(true);
            c3507s.W(250455481);
            if (function22 != null) {
                f11 = f6;
                InterfaceC4837r c15 = androidx.compose.ui.layout.a.c(androidx.compose.foundation.layout.c.n(androidx.compose.foundation.layout.c.d(c4834o, q1.s.g(f15, f0.K.f44318g, f11), BitmapDescriptorFactory.HUE_RED, 2)), "Label");
                Q0.M d16 = AbstractC0471n.d(c4829j2, false);
                int hashCode7 = Long.hashCode(c3507s.f45926T);
                InterfaceC3489i0 l16 = c3507s.l();
                InterfaceC4837r c16 = AbstractC4820a.c(c3507s, c15);
                c3507s.Z();
                if (c3507s.f45925S) {
                    c3507s.k(c0874j);
                } else {
                    c3507s.j0();
                }
                C3474b.q(c3507s, d16, c0872i);
                C3474b.q(c3507s, l16, c0872i2);
                if (c3507s.f45925S || !Intrinsics.areEqual(c3507s.K(), Integer.valueOf(hashCode7))) {
                    AbstractC0032a.k(hashCode7, c3507s, hashCode7, c0872i3);
                }
                C3474b.q(c3507s, c16, c0872i4);
                Function2 function220 = function22;
                function220.invoke(c3507s, Integer.valueOf((i12 >> 9) & 14));
                c3507s.p(true);
                function211 = function220;
            } else {
                function211 = function22;
                f11 = f6;
            }
            boolean z11 = false;
            c3507s.p(false);
            c3507s.W(250473414);
            if (function27 != null) {
                InterfaceC4837r d17 = androidx.compose.foundation.layout.b.d(androidx.compose.foundation.layout.c.n(androidx.compose.foundation.layout.c.d(androidx.compose.ui.layout.a.c(c4834o, "Supporting"), f0.K.f44319h, BitmapDescriptorFactory.HUE_RED, 2)), A1.a());
                Q0.M d18 = AbstractC0471n.d(c4829j2, false);
                int hashCode8 = Long.hashCode(c3507s.f45926T);
                InterfaceC3489i0 l17 = c3507s.l();
                InterfaceC4837r c17 = AbstractC4820a.c(c3507s, d17);
                c3507s.Z();
                if (c3507s.f45925S) {
                    c3507s.k(c0874j);
                } else {
                    c3507s.j0();
                }
                C3474b.q(c3507s, d18, c0872i);
                C3474b.q(c3507s, l17, c0872i2);
                if (c3507s.f45925S || !Intrinsics.areEqual(c3507s.K(), Integer.valueOf(hashCode8))) {
                    AbstractC0032a.k(hashCode8, c3507s, hashCode8, c0872i3);
                }
                C3474b.q(c3507s, c17, c0872i4);
                Function2 function221 = function27;
                function221.invoke(c3507s, Integer.valueOf((i15 >> 6) & 14));
                z6 = true;
                c3507s.p(true);
                z11 = false;
                function212 = function221;
            } else {
                function212 = function27;
                z6 = true;
            }
            c3507s.p(z11);
            c3507s.p(z6);
            function215 = function211;
            function214 = function219;
            function213 = function212;
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new R0(function214, nVar, function215, function23, function24, function25, function26, z5, f11, function1, c4557b, function213, b0Var2, i10, i11);
        }
    }

    public static final int c(int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, float f6, long j10, float f10, I.b0 b0Var) {
        int[] iArr = {i16, i12, i13, q1.s.h(f6, i15, 0)};
        for (int i18 = 0; i18 < 4; i18++) {
            i14 = Math.max(i14, iArr[i18]);
        }
        float d7 = b0Var.d() * f10;
        return Math.max(C4631c.i(j10), Math.max(i10, Math.max(i11, Mj.a.R(q1.s.g(d7, Math.max(d7, i15 / 2.0f), f6) + i14 + (b0Var.a() * f10)))) + i17);
    }

    public static final int d(int i10, int i11, int i12, int i13, int i14, int i15, int i16, float f6, long j10, float f10, I.b0 b0Var) {
        int i17 = i12 + i13;
        int max = Math.max(i14 + i17, Math.max(i16 + i17, q1.s.h(f6, i15, 0))) + i10 + i11;
        q1.t tVar = q1.t.f54259a;
        return Math.max(max, Math.max(Mj.a.R((i15 + ((b0Var.b(tVar) + b0Var.c(tVar)) * f10)) * f6), C4631c.j(j10)));
    }

    public static final int e(boolean z5, int i10, int i11, Q0.b0 b0Var, Q0.b0 b0Var2) {
        if (z5) {
            i11 = Math.round((1 + BitmapDescriptorFactory.HUE_RED) * ((i10 - b0Var2.f12598b) / 2.0f));
        }
        float f6 = f0.K.f44313b;
        return Math.max(i11, (b0Var != null ? b0Var.f12598b : 0) / 2);
    }
}
