package e0;

import A.AbstractC0032a;
import A0.C0076u;
import B.AbstractC0173z;
import B.C0163u;
import F.C0339j;
import F.EnumC0338i0;
import Gl.C0409f;
import I.AbstractC0461d;
import I.AbstractC0467j;
import I.AbstractC0471n;
import I.C0460c;
import I.InterfaceC0466i;
import S0.C0872i;
import S0.C0874j;
import S0.C0876k;
import S0.InterfaceC0877l;
import T0.AbstractC0931u0;
import a1.AbstractC1115o;
import androidx.compose.ui.semantics.ClearAndSetSemanticsElement;
import com.google.android.gms.internal.measurement.AbstractC2205j0;
import com.google.android.recaptcha.internal.I7;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import g0.AbstractC3342q;
import g0.AbstractC3343r;
import h0.C3474b;
import h0.C3497m0;
import h0.C3498n;
import h0.C3507s;
import h0.InterfaceC3475b0;
import h0.InterfaceC3489i0;
import h0.InterfaceC3500o;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.chromium.net.impl.JavaUploadDataSinkBase;
import p0.C4557b;
import q0.AbstractC4628k;
import q1.InterfaceC4633e;
import t0.AbstractC4820a;
import t0.C4822c;
import t0.C4829j;
import t0.C4834o;
import t0.InterfaceC4837r;

/* loaded from: classes3.dex */
public abstract class r {

    /* renamed from: a, reason: collision with root package name */
    public static final C0163u f43731a = new C0163u(0.8f, BitmapDescriptorFactory.HUE_RED, 0.8f, 0.15f);

    /* renamed from: b, reason: collision with root package name */
    public static final float f43732b = 24;

    /* renamed from: c, reason: collision with root package name */
    public static final float f43733c;

    /* renamed from: d, reason: collision with root package name */
    public static final float f43734d;

    static {
        float f6 = 4;
        f43733c = f6;
        f43734d = 16 - f6;
    }

    public static final void a(C4557b c4557b, InterfaceC4837r interfaceC4837r, C4557b c4557b2, C4557b c4557b3, float f6, float f10, I.p0 p0Var, F1 f12, Km.f fVar, InterfaceC3500o interfaceC3500o, int i10) {
        int i11;
        float f11;
        float f13;
        int i12;
        InterfaceC4837r interfaceC4837r2;
        I.p0 p0Var2;
        C3507s c3507s;
        float f14;
        InterfaceC4837r interfaceC4837r3;
        I.p0 p0Var3;
        C3507s c3507s2 = (C3507s) interfaceC3500o;
        c3507s2.X(1879191686);
        if ((i10 & 6) == 0) {
            i11 = (c3507s2.h(c4557b) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        int i13 = i11 | 48;
        if ((i10 & 384) == 0) {
            i13 |= c3507s2.h(c4557b2) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i13 |= c3507s2.h(c4557b3) ? 2048 : 1024;
        }
        int i14 = 221184 | i13;
        if ((1572864 & i10) == 0) {
            i14 = 745472 | i13;
        }
        if ((12582912 & i10) == 0) {
            i14 |= c3507s2.f(f12) ? 8388608 : 4194304;
        }
        if ((100663296 & i10) == 0) {
            i14 |= c3507s2.f(fVar) ? 67108864 : 33554432;
        }
        if ((38347923 & i14) == 38347922 && c3507s2.z()) {
            c3507s2.Q();
            interfaceC4837r3 = interfaceC4837r;
            f14 = f6;
            f13 = f10;
            p0Var3 = p0Var;
            c3507s = c3507s2;
        } else {
            c3507s2.S();
            if ((i10 & 1) == 0 || c3507s2.x()) {
                f11 = I1.f43247a;
                f13 = I1.f43248b;
                WeakHashMap weakHashMap = I.q0.f6868v;
                I.Z z5 = new I.Z(C0460c.e(c3507s2).f6875g, AbstractC0461d.f6805h | 16);
                i12 = i14 & (-3670017);
                interfaceC4837r2 = C4834o.f54997a;
                p0Var2 = z5;
            } else {
                c3507s2.Q();
                interfaceC4837r2 = interfaceC4837r;
                f13 = f10;
                p0Var2 = p0Var;
                i12 = i14 & (-3670017);
                f11 = f6;
            }
            c3507s2.q();
            d1.M a2 = L1.a(c3507s2, AbstractC3342q.f44981b);
            d1.M a10 = L1.a(c3507s2, AbstractC3343r.f44984c);
            float f15 = (q1.i.a(f11, Float.NaN) || q1.i.a(f11, Float.POSITIVE_INFINITY)) ? I1.f43247a : f11;
            float f16 = (q1.i.a(f13, Float.NaN) || q1.i.a(f13, Float.POSITIVE_INFINITY)) ? I1.f43248b : f13;
            int i15 = i12 << 12;
            c3507s = c3507s2;
            b(interfaceC4837r2, c4557b, a2, f43732b, c4557b, a10, c4557b2, c4557b3, f15, f16, p0Var2, f12, fVar, c3507s, ((i12 >> 3) & 14) | 3072 | ((i12 << 3) & 112) | (57344 & i15) | (3670016 & i15) | (i15 & 29360128), (i12 >> 18) & 1022);
            f14 = f11;
            interfaceC4837r3 = interfaceC4837r2;
            p0Var3 = p0Var2;
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new C3104f(c4557b, interfaceC4837r3, c4557b2, c4557b3, f14, f13, p0Var3, f12, fVar, i10);
        }
    }

    public static final void b(InterfaceC4837r interfaceC4837r, C4557b c4557b, d1.M m, float f6, C4557b c4557b2, d1.M m6, C4557b c4557b3, C4557b c4557b4, float f10, float f11, I.p0 p0Var, F1 f12, Km.f fVar, InterfaceC3500o interfaceC3500o, int i10, int i11) {
        int i12;
        C4557b c4557b5;
        int i13;
        C3507s c3507s;
        J1 G5;
        C3507s c3507s2 = (C3507s) interfaceC3500o;
        c3507s2.X(1169193376);
        if ((i10 & 6) == 0) {
            i12 = (c3507s2.f(interfaceC4837r) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= c3507s2.h(c4557b) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i12 |= c3507s2.f(m) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i12 |= c3507s2.c(f6) ? 2048 : 1024;
        }
        if ((i10 & 24576) == 0) {
            c4557b5 = c4557b2;
            i12 |= c3507s2.h(c4557b5) ? 16384 : JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE;
        } else {
            c4557b5 = c4557b2;
        }
        if ((i10 & 196608) == 0) {
            i12 |= c3507s2.f(m6) ? 131072 : 65536;
        }
        if ((i10 & 1572864) == 0) {
            i12 |= c3507s2.h(c4557b3) ? 1048576 : 524288;
        }
        if ((i10 & 12582912) == 0) {
            i12 |= c3507s2.h(c4557b4) ? 8388608 : 4194304;
        }
        if ((i10 & 100663296) == 0) {
            i12 |= c3507s2.c(f10) ? 67108864 : 33554432;
        }
        if ((i10 & 805306368) == 0) {
            i12 |= c3507s2.c(f11) ? 536870912 : 268435456;
        }
        if ((i11 & 6) == 0) {
            i13 = i11 | (c3507s2.f(p0Var) ? 4 : 2);
        } else {
            i13 = i11;
        }
        if ((i11 & 48) == 0) {
            i13 |= c3507s2.f(f12) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i13 |= c3507s2.f(fVar) ? 256 : 128;
        }
        int i14 = i13;
        if ((i12 & 306783379) == 306783378 && (i14 & 147) == 146 && c3507s2.z()) {
            c3507s2.Q();
            c3507s = c3507s2;
        } else {
            if (Float.isNaN(f10) || f10 == Float.POSITIVE_INFINITY) {
                throw new IllegalArgumentException("The collapsedHeight is expected to be specified and finite");
            }
            if (Float.isNaN(f11) || f11 == Float.POSITIVE_INFINITY) {
                throw new IllegalArgumentException("The expandedHeight is expected to be specified and finite");
            }
            if (Float.compare(f11, f10) < 0) {
                throw new IllegalArgumentException("The expandedHeight is expected to be greater or equal to the collapsedHeight");
            }
            kotlin.jvm.internal.t tVar = new kotlin.jvm.internal.t();
            kotlin.jvm.internal.t tVar2 = new kotlin.jvm.internal.t();
            kotlin.jvm.internal.u uVar = new kotlin.jvm.internal.u();
            InterfaceC4633e interfaceC4633e = (InterfaceC4633e) c3507s2.j(AbstractC0931u0.f15469h);
            tVar.f50899a = interfaceC4633e.i0(f11);
            tVar2.f50899a = interfaceC4633e.i0(f10);
            uVar.f50900a = interfaceC4633e.F(f6);
            Unit unit = Unit.INSTANCE;
            int i15 = i14 & 896;
            boolean c2 = c3507s2.c(tVar2.f50899a) | (i15 == 256) | c3507s2.c(tVar.f50899a);
            Object K5 = c3507s2.K();
            h0.W w6 = C3498n.f45850a;
            if (c2 || K5 == w6) {
                K5 = new C0409f(fVar, tVar2, tVar, 4);
                c3507s2.g0(K5);
            }
            C3474b.h((Function0) K5, c3507s2);
            float a2 = (fVar == null || (G5 = fVar.G()) == null) ? BitmapDescriptorFactory.HUE_RED : G5.a();
            long p10 = A0.M.p(f12.f43217a, f12.f43218b, AbstractC0173z.f1321c.a(a2));
            C4557b d7 = p0.h.d(-89435287, new C3129o(c4557b4, 0), c3507s2);
            float a10 = f43731a.a(a2);
            float f13 = 1.0f - a2;
            boolean z5 = a2 < 0.5f;
            boolean z6 = !z5;
            c3507s2.W(1641266888);
            InterfaceC4837r interfaceC4837r2 = C4834o.f54997a;
            if (fVar != null) {
                EnumC0338i0 enumC0338i0 = EnumC0338i0.f4684a;
                boolean z10 = i15 == 256;
                Object K9 = c3507s2.K();
                if (z10 || K9 == w6) {
                    K9 = new com.shakebugs.shake.internal.D(18, fVar);
                    c3507s2.g0(K9);
                }
                F.K k10 = F.L.f4557a;
                InterfaceC3475b0 l10 = androidx.compose.runtime.d.l((Function1) K9, c3507s2);
                Object K10 = c3507s2.K();
                if (K10 == w6) {
                    C0339j c0339j = new C0339j(new F.J(l10, 0));
                    c3507s2.g0(c0339j);
                    K10 = c0339j;
                }
                F.O o3 = (F.O) K10;
                boolean z11 = i15 == 256;
                Object K11 = c3507s2.K();
                if (z11 || K11 == w6) {
                    K11 = new C3131p(fVar, null);
                    c3507s2.g0(K11);
                }
                interfaceC4837r2 = F.L.a(interfaceC4837r2, o3, enumC0338i0, false, false, (Kj.n) K11, false, 188);
            }
            c3507s2.p(false);
            c3507s = c3507s2;
            x1.a(interfaceC4837r.d(interfaceC4837r2), null, p10, 0L, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, null, p0.h.d(-1350062619, new C3125m(p0Var, f10, f12, c4557b5, m6, a10, z5, c4557b3, d7, f11, fVar, c4557b, m, f13, uVar, z6), c3507s2), c3507s, 12582912, 122);
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new C3127n(interfaceC4837r, c4557b, m, f6, c4557b2, m6, c4557b3, c4557b4, f10, f11, p0Var, f12, fVar, i10, i11);
        }
    }

    public static final void c(InterfaceC4837r interfaceC4837r, m1 m1Var, long j10, long j11, long j12, C4557b c4557b, d1.M m, float f6, InterfaceC0466i interfaceC0466i, int i10, boolean z5, C4557b c4557b2, C4557b c4557b3, InterfaceC3500o interfaceC3500o, int i11, int i12) {
        int i13;
        int i14;
        InterfaceC4837r interfaceC4837r2;
        C3507s c3507s;
        long j13;
        C0460c c0460c = AbstractC0467j.f6825a;
        C3507s c3507s2 = (C3507s) interfaceC3500o;
        c3507s2.X(-742442296);
        if ((i11 & 6) == 0) {
            i13 = i11 | (c3507s2.f(interfaceC4837r) ? 4 : 2);
        } else {
            i13 = i11;
        }
        if ((i11 & 48) == 0) {
            i13 |= (i11 & 64) == 0 ? c3507s2.f(m1Var) : c3507s2.h(m1Var) ? 32 : 16;
        }
        if ((i11 & 384) == 0) {
            i13 |= c3507s2.e(j10) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i13 |= c3507s2.e(j11) ? 2048 : 1024;
        }
        if ((i11 & 24576) == 0) {
            i13 |= c3507s2.e(j12) ? 16384 : JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE;
        }
        if ((196608 & i11) == 0) {
            i13 |= c3507s2.h(c4557b) ? 131072 : 65536;
        }
        if ((i11 & 1572864) == 0) {
            i13 |= c3507s2.f(m) ? 1048576 : 524288;
        }
        if ((12582912 & i11) == 0) {
            i13 |= c3507s2.c(f6) ? 8388608 : 4194304;
        }
        if ((i11 & 100663296) == 0) {
            i13 |= c3507s2.f(interfaceC0466i) ? 67108864 : 33554432;
        }
        if ((i11 & 805306368) == 0) {
            i13 |= c3507s2.f(c0460c) ? 536870912 : 268435456;
        }
        if ((i12 & 6) == 0) {
            i14 = (c3507s2.d(i10) ? 4 : 2) | i12;
        } else {
            i14 = i12;
        }
        if ((i12 & 48) == 0) {
            i14 |= c3507s2.g(z5) ? 32 : 16;
        }
        if ((i12 & 384) == 0) {
            i14 |= c3507s2.h(c4557b2) ? 256 : 128;
        }
        if ((i12 & 3072) == 0) {
            i14 |= c3507s2.h(c4557b3) ? 2048 : 1024;
        }
        if ((i13 & 306783379) == 306783378 && (i14 & 1171) == 1170 && c3507s2.z()) {
            c3507s2.Q();
            j13 = j12;
            c3507s = c3507s2;
        } else {
            boolean z6 = ((i13 & 112) == 32 || ((i13 & 64) != 0 && c3507s2.h(m1Var))) | ((i13 & 1879048192) == 536870912) | ((i13 & 234881024) == 67108864) | ((i14 & 14) == 4);
            Object K5 = c3507s2.K();
            if (z6 || K5 == C3498n.f45850a) {
                K5 = new C3113i(m1Var, interfaceC0466i, i10);
                c3507s2.g0(K5);
            }
            Q0.M m6 = (Q0.M) K5;
            int hashCode = Long.hashCode(c3507s2.f45926T);
            InterfaceC3489i0 l10 = c3507s2.l();
            InterfaceC4837r c2 = AbstractC4820a.c(c3507s2, interfaceC4837r);
            InterfaceC0877l.f14859d0.getClass();
            C0874j c0874j = C0876k.f14845b;
            c3507s2.Z();
            if (c3507s2.f45925S) {
                c3507s2.k(c0874j);
            } else {
                c3507s2.j0();
            }
            C0872i c0872i = C0876k.f14849f;
            C3474b.q(c3507s2, m6, c0872i);
            C0872i c0872i2 = C0876k.f14848e;
            C3474b.q(c3507s2, l10, c0872i2);
            C0872i c0872i3 = C0876k.f14850g;
            int i15 = i14;
            if (c3507s2.f45925S || !Intrinsics.areEqual(c3507s2.K(), Integer.valueOf(hashCode))) {
                AbstractC0032a.k(hashCode, c3507s2, hashCode, c0872i3);
            }
            C0872i c0872i4 = C0876k.f14847d;
            C3474b.q(c3507s2, c2, c0872i4);
            C4834o c4834o = C4834o.f54997a;
            InterfaceC4837r c4 = androidx.compose.ui.layout.a.c(c4834o, "navigationIcon");
            float f10 = f43733c;
            InterfaceC4837r i16 = androidx.compose.foundation.layout.b.i(c4, f10, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, 14);
            C4829j c4829j = C4822c.f54971a;
            Q0.M d7 = AbstractC0471n.d(c4829j, false);
            int hashCode2 = Long.hashCode(c3507s2.f45926T);
            InterfaceC3489i0 l11 = c3507s2.l();
            InterfaceC4837r c10 = AbstractC4820a.c(c3507s2, i16);
            c3507s2.Z();
            if (c3507s2.f45925S) {
                c3507s2.k(c0874j);
            } else {
                c3507s2.j0();
            }
            C3474b.q(c3507s2, d7, c0872i);
            C3474b.q(c3507s2, l11, c0872i2);
            if (c3507s2.f45925S || !Intrinsics.areEqual(c3507s2.K(), Integer.valueOf(hashCode2))) {
                AbstractC0032a.k(hashCode2, c3507s2, hashCode2, c0872i3);
            }
            C3474b.q(c3507s2, c10, c0872i4);
            h0.C c11 = W.f43478a;
            C3474b.a(c11.a(new C0076u(j10)), c4557b2, c3507s2, 8 | ((i15 >> 3) & 112));
            c3507s2.p(true);
            InterfaceC4837r g8 = androidx.compose.foundation.layout.b.g(androidx.compose.ui.layout.a.c(c4834o, "title"), f10, BitmapDescriptorFactory.HUE_RED, 2);
            if (z5) {
                C3107g c3107g = C3107g.f43587d;
                AtomicInteger atomicInteger = AbstractC1115o.f19664a;
                interfaceC4837r2 = new ClearAndSetSemanticsElement(c3107g);
            } else {
                interfaceC4837r2 = c4834o;
            }
            InterfaceC4837r b7 = androidx.compose.ui.graphics.a.b(g8.d(interfaceC4837r2), BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, f6, BitmapDescriptorFactory.HUE_RED, null, 131067);
            Q0.M d8 = AbstractC0471n.d(c4829j, false);
            int hashCode3 = Long.hashCode(c3507s2.f45926T);
            InterfaceC3489i0 l12 = c3507s2.l();
            InterfaceC4837r c12 = AbstractC4820a.c(c3507s2, b7);
            c3507s2.Z();
            if (c3507s2.f45925S) {
                c3507s2.k(c0874j);
            } else {
                c3507s2.j0();
            }
            C3474b.q(c3507s2, d8, c0872i);
            C3474b.q(c3507s2, l12, c0872i2);
            if (c3507s2.f45925S || !Intrinsics.areEqual(c3507s2.K(), Integer.valueOf(hashCode3))) {
                AbstractC0032a.k(hashCode3, c3507s2, hashCode3, c0872i3);
            }
            C3474b.q(c3507s2, c12, c0872i4);
            int i17 = i13 >> 9;
            AbstractC2205j0.d(j11, m, c4557b, c3507s2, (i17 & 14) | ((i13 >> 15) & 112) | (i17 & 896));
            c3507s = c3507s2;
            c3507s.p(true);
            InterfaceC4837r i18 = androidx.compose.foundation.layout.b.i(androidx.compose.ui.layout.a.c(c4834o, "actionIcons"), BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, f10, BitmapDescriptorFactory.HUE_RED, 11);
            Q0.M d10 = AbstractC0471n.d(c4829j, false);
            int hashCode4 = Long.hashCode(c3507s.f45926T);
            InterfaceC3489i0 l13 = c3507s.l();
            InterfaceC4837r c13 = AbstractC4820a.c(c3507s, i18);
            c3507s.Z();
            if (c3507s.f45925S) {
                c3507s.k(c0874j);
            } else {
                c3507s.j0();
            }
            C3474b.q(c3507s, d10, c0872i);
            C3474b.q(c3507s, l13, c0872i2);
            if (c3507s.f45925S || !Intrinsics.areEqual(c3507s.K(), Integer.valueOf(hashCode4))) {
                AbstractC0032a.k(hashCode4, c3507s, hashCode4, c0872i3);
            }
            C3474b.q(c3507s, c13, c0872i4);
            j13 = j12;
            C3474b.a(c11.a(new C0076u(j13)), c4557b3, c3507s, 8 | ((i15 >> 6) & 112));
            c3507s.p(true);
            c3507s.p(true);
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new C3116j(interfaceC4837r, m1Var, j10, j11, j13, c4557b, m, f6, interfaceC0466i, i10, z5, c4557b2, c4557b3, i11, i12);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x0092, code lost:
    
        if (B.AbstractC0168w0.c(r9, r10, r4, r5) == r0) goto L42;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object d(e0.J1 r8, float r9, B.C0167w r10, B.InterfaceC0148m r11, Cj.c r12) {
        /*
            Method dump skipped, instructions count: 251
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: e0.r.d(e0.J1, float, B.w, B.m, Cj.c):java.lang.Object");
    }

    public static final J1 e(InterfaceC3500o interfaceC3500o) {
        Object[] objArr = new Object[0];
        I7 i72 = J1.f43256d;
        boolean c2 = ((C3507s) interfaceC3500o).c(-3.4028235E38f) | ((C3507s) interfaceC3500o).c(BitmapDescriptorFactory.HUE_RED) | ((C3507s) interfaceC3500o).c(BitmapDescriptorFactory.HUE_RED);
        C3507s c3507s = (C3507s) interfaceC3500o;
        Object K5 = c3507s.K();
        if (c2 || K5 == C3498n.f45850a) {
            K5 = new O(0, 12);
            c3507s.g0(K5);
        }
        return (J1) AbstractC4628k.e(objArr, i72, (Function0) K5, c3507s, 0, 4);
    }
}
