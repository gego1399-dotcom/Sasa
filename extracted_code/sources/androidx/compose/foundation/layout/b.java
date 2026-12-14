package androidx.compose.foundation.layout;

import F.Z;
import I.V;
import I.b0;
import I.c0;
import T0.G0;
import q1.t;
import t0.InterfaceC4837r;

/* loaded from: classes3.dex */
public abstract class b {
    public static final c0 a(float f6, float f10, float f11, float f12) {
        return new c0(f6, f10, f11, f12);
    }

    public static final float b(b0 b0Var, t tVar) {
        return tVar == t.f54259a ? b0Var.b(tVar) : b0Var.c(tVar);
    }

    public static final float c(b0 b0Var, t tVar) {
        return tVar == t.f54259a ? b0Var.c(tVar) : b0Var.b(tVar);
    }

    public static final InterfaceC4837r d(InterfaceC4837r interfaceC4837r, b0 b0Var) {
        return interfaceC4837r.d(new PaddingValuesElement(b0Var, new Z(13)));
    }

    public static final InterfaceC4837r e(InterfaceC4837r interfaceC4837r, float f6) {
        return interfaceC4837r.d(new PaddingElement(f6, f6, f6, f6, new Z(15)));
    }

    public static final InterfaceC4837r f(InterfaceC4837r interfaceC4837r, float f6, float f10) {
        return interfaceC4837r.d(new PaddingElement(f6, f10, f6, f10, new Z(14)));
    }

    public static InterfaceC4837r g(InterfaceC4837r interfaceC4837r, float f6, float f10, int i10) {
        if ((i10 & 1) != 0) {
            f6 = 0;
        }
        if ((i10 & 2) != 0) {
            f10 = 0;
        }
        return f(interfaceC4837r, f6, f10);
    }

    public static final InterfaceC4837r h(InterfaceC4837r interfaceC4837r, float f6, float f10, float f11, float f12) {
        return interfaceC4837r.d(new PaddingElement(f6, f10, f11, f12, new Z(12)));
    }

    public static InterfaceC4837r i(InterfaceC4837r interfaceC4837r, float f6, float f10, float f11, float f12, int i10) {
        if ((i10 & 1) != 0) {
            f6 = 0;
        }
        if ((i10 & 2) != 0) {
            f10 = 0;
        }
        if ((i10 & 4) != 0) {
            f11 = 0;
        }
        if ((i10 & 8) != 0) {
            f12 = 0;
        }
        return h(interfaceC4837r, f6, f10, f11, f12);
    }

    public static final InterfaceC4837r j(InterfaceC4837r interfaceC4837r) {
        V v10 = V.f6771a;
        return interfaceC4837r.d(new IntrinsicWidthElement(G0.f15252a));
    }
}
