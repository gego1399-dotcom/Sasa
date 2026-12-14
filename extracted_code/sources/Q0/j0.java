package Q0;

import A.AbstractC0032a;
import S0.C0872i;
import S0.C0874j;
import S0.C0876k;
import S0.InterfaceC0877l;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.NodeCoordinator;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import h0.C3474b;
import h0.C3497m0;
import h0.C3498n;
import h0.C3507s;
import h0.InterfaceC3489i0;
import h0.InterfaceC3500o;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import t0.AbstractC4820a;
import t0.C4834o;
import t0.InterfaceC4837r;
import z0.C5365c;

/* loaded from: classes3.dex */
public abstract class j0 {

    /* renamed from: a, reason: collision with root package name */
    public static final U f12628a = new U(3);

    public static final void a(n0 n0Var, InterfaceC4837r interfaceC4837r, Function2 function2, InterfaceC3500o interfaceC3500o, int i10) {
        int i11;
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(-511989831);
        if ((i10 & 6) == 0) {
            i11 = (c3507s.h(n0Var) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c3507s.f(interfaceC4837r) ? 32 : 16;
        }
        if ((i10 & 384) == 0) {
            i11 |= c3507s.h(function2) ? 256 : 128;
        }
        if (c3507s.N(i11 & 1, (i11 & 147) != 146)) {
            int hashCode = Long.hashCode(c3507s.f45926T);
            androidx.compose.runtime.a p10 = C3474b.p(c3507s);
            InterfaceC4837r c2 = AbstractC4820a.c(c3507s, interfaceC4837r);
            InterfaceC3489i0 l10 = c3507s.l();
            C0874j c0874j = LayoutNode.f20931R;
            c3507s.Z();
            if (c3507s.f45925S) {
                c3507s.k(c0874j);
            } else {
                c3507s.j0();
            }
            C3474b.q(c3507s, n0Var, n0Var.f12641c);
            C3474b.q(c3507s, p10, n0Var.f12642d);
            C3474b.q(c3507s, function2, n0Var.f12643e);
            InterfaceC0877l.f14859d0.getClass();
            C3474b.q(c3507s, l10, C0876k.f14848e);
            C3474b.q(c3507s, c2, C0876k.f14847d);
            C0872i c0872i = C0876k.f14850g;
            if (c3507s.f45925S || !Intrinsics.areEqual(c3507s.K(), Integer.valueOf(hashCode))) {
                AbstractC0032a.k(hashCode, c3507s, hashCode, c0872i);
            }
            c3507s.p(true);
            if (c3507s.z()) {
                c3507s.W(-1259216055);
                c3507s.p(false);
            } else {
                c3507s.W(-1259274676);
                boolean h6 = c3507s.h(n0Var);
                Object K5 = c3507s.K();
                if (h6 || K5 == C3498n.f45850a) {
                    K5 = new A.D(15, n0Var);
                    c3507s.g0(K5);
                }
                C3474b.h((Function0) K5, c3507s);
                c3507s.p(false);
            }
        } else {
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new i0(n0Var, interfaceC4837r, function2, i10);
        }
    }

    public static final void b(InterfaceC4837r interfaceC4837r, Function2 function2, InterfaceC3500o interfaceC3500o, int i10, int i11) {
        int i12;
        C3507s c3507s = (C3507s) interfaceC3500o;
        c3507s.X(-1298353104);
        int i13 = i11 & 1;
        if (i13 != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (c3507s.f(interfaceC4837r) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= c3507s.h(function2) ? 32 : 16;
        }
        if (c3507s.N(i12 & 1, (i12 & 19) != 18)) {
            if (i13 != 0) {
                interfaceC4837r = C4834o.f54997a;
            }
            Object K5 = c3507s.K();
            if (K5 == C3498n.f45850a) {
                K5 = new n0(U.f12588b);
                c3507s.g0(K5);
            }
            a((n0) K5, interfaceC4837r, function2, c3507s, (i12 << 3) & 1008);
        } else {
            c3507s.Q();
        }
        C3497m0 r5 = c3507s.r();
        if (r5 != null) {
            r5.f45846d = new h0(interfaceC4837r, function2, i10, i11);
        }
    }

    public static final float c(long j10, long j11) {
        return Math.min(Float.intBitsToFloat((int) (j11 >> 32)) / Float.intBitsToFloat((int) (j10 >> 32)), Float.intBitsToFloat((int) (j11 & 4294967295L)) / Float.intBitsToFloat((int) (j10 & 4294967295L)));
    }

    public static final float d(a0 a0Var, boolean z5, C0709o[] c0709oArr, float f6) {
        float f10 = Float.NaN;
        for (C0709o c0709o : c0709oArr) {
            float b7 = a0Var.b(c0709o);
            if (!Float.isNaN(f10)) {
                int i10 = z5 != (b7 > f10) ? i10 + 1 : 0;
            }
            f10 = b7;
        }
        return Float.isNaN(f10) ? f6 : f10;
    }

    public static final C5365c e(InterfaceC0716w interfaceC0716w) {
        InterfaceC0716w M8 = interfaceC0716w.M();
        return M8 != null ? M8.v(interfaceC0716w, true) : new C5365c(BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED, (int) (interfaceC0716w.g() >> 32), (int) (interfaceC0716w.g() & 4294967295L));
    }

    public static final C5365c f(InterfaceC0716w interfaceC0716w) {
        InterfaceC0716w h6 = h(interfaceC0716w);
        float g8 = (int) (h6.g() >> 32);
        float g9 = (int) (h6.g() & 4294967295L);
        C5365c v10 = h6.v(interfaceC0716w, true);
        float f6 = v10.f58660a;
        float f10 = BitmapDescriptorFactory.HUE_RED;
        if (f6 < BitmapDescriptorFactory.HUE_RED) {
            f6 = 0.0f;
        }
        if (f6 > g8) {
            f6 = g8;
        }
        float f11 = v10.f58661b;
        if (f11 < BitmapDescriptorFactory.HUE_RED) {
            f11 = 0.0f;
        }
        if (f11 > g9) {
            f11 = g9;
        }
        float f12 = v10.f58662c;
        if (f12 < BitmapDescriptorFactory.HUE_RED) {
            f12 = 0.0f;
        }
        if (f12 <= g8) {
            g8 = f12;
        }
        float f13 = v10.f58663d;
        if (f13 >= BitmapDescriptorFactory.HUE_RED) {
            f10 = f13;
        }
        if (f10 <= g9) {
            g9 = f10;
        }
        if (f6 == g8 || f11 == g9) {
            return C5365c.f58659e;
        }
        long z5 = h6.z((Float.floatToRawIntBits(f6) << 32) | (Float.floatToRawIntBits(f11) & 4294967295L));
        long z6 = h6.z((Float.floatToRawIntBits(f11) & 4294967295L) | (Float.floatToRawIntBits(g8) << 32));
        long z10 = h6.z((Float.floatToRawIntBits(g8) << 32) | (Float.floatToRawIntBits(g9) & 4294967295L));
        long z11 = h6.z((Float.floatToRawIntBits(g9) & 4294967295L) | (Float.floatToRawIntBits(f6) << 32));
        float intBitsToFloat = Float.intBitsToFloat((int) (z5 >> 32));
        float intBitsToFloat2 = Float.intBitsToFloat((int) (z6 >> 32));
        float intBitsToFloat3 = Float.intBitsToFloat((int) (z11 >> 32));
        float intBitsToFloat4 = Float.intBitsToFloat((int) (z10 >> 32));
        float min = Math.min(intBitsToFloat, Math.min(intBitsToFloat2, Math.min(intBitsToFloat3, intBitsToFloat4)));
        float max = Math.max(intBitsToFloat, Math.max(intBitsToFloat2, Math.max(intBitsToFloat3, intBitsToFloat4)));
        float intBitsToFloat5 = Float.intBitsToFloat((int) (z5 & 4294967295L));
        float intBitsToFloat6 = Float.intBitsToFloat((int) (z6 & 4294967295L));
        float intBitsToFloat7 = Float.intBitsToFloat((int) (z11 & 4294967295L));
        float intBitsToFloat8 = Float.intBitsToFloat((int) (z10 & 4294967295L));
        return new C5365c(min, Math.min(intBitsToFloat5, Math.min(intBitsToFloat6, Math.min(intBitsToFloat7, intBitsToFloat8))), max, Math.max(intBitsToFloat5, Math.max(intBitsToFloat6, Math.max(intBitsToFloat7, intBitsToFloat8))));
    }

    public static final boolean g(long j10, long j11) {
        return j10 == j11;
    }

    public static final InterfaceC0716w h(InterfaceC0716w interfaceC0716w) {
        InterfaceC0716w interfaceC0716w2;
        InterfaceC0716w M8 = interfaceC0716w.M();
        while (true) {
            InterfaceC0716w interfaceC0716w3 = M8;
            interfaceC0716w2 = interfaceC0716w;
            interfaceC0716w = interfaceC0716w3;
            if (interfaceC0716w == null) {
                break;
            }
            M8 = interfaceC0716w.M();
        }
        NodeCoordinator nodeCoordinator = interfaceC0716w2 instanceof NodeCoordinator ? (NodeCoordinator) interfaceC0716w2 : null;
        if (nodeCoordinator == null) {
            return interfaceC0716w2;
        }
        NodeCoordinator nodeCoordinator2 = nodeCoordinator.f20992r;
        while (true) {
            NodeCoordinator nodeCoordinator3 = nodeCoordinator2;
            NodeCoordinator nodeCoordinator4 = nodeCoordinator;
            nodeCoordinator = nodeCoordinator3;
            if (nodeCoordinator == null) {
                return nodeCoordinator4;
            }
            nodeCoordinator2 = nodeCoordinator.f20992r;
        }
    }

    public static final S0.T i(S0.T t9) {
        LayoutNode layoutNode = t9.f14706p.f20990p;
        while (true) {
            LayoutNode v10 = layoutNode.v();
            LayoutNode layoutNode2 = null;
            if ((v10 != null ? v10.f20956g : null) == null) {
                S0.T N02 = layoutNode.getOuterCoordinator$ui_release().N0();
                Intrinsics.checkNotNull(N02);
                return N02;
            }
            LayoutNode v11 = layoutNode.v();
            if (v11 != null) {
                layoutNode2 = v11.f20956g;
            }
            Intrinsics.checkNotNull(layoutNode2);
            layoutNode2.getClass();
            LayoutNode v12 = layoutNode.v();
            Intrinsics.checkNotNull(v12);
            layoutNode = v12.f20956g;
            Intrinsics.checkNotNull(layoutNode);
        }
    }

    public static final long j(long j10, long j11) {
        float intBitsToFloat = Float.intBitsToFloat((int) (j11 >> 32)) * Float.intBitsToFloat((int) (j10 >> 32));
        float intBitsToFloat2 = Float.intBitsToFloat((int) (j11 & 4294967295L)) * Float.intBitsToFloat((int) (j10 & 4294967295L));
        return (Float.floatToRawIntBits(intBitsToFloat2) & 4294967295L) | (Float.floatToRawIntBits(intBitsToFloat) << 32);
    }
}
