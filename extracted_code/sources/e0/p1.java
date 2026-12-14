package e0;

import g0.AbstractC3328c;
import h0.C3507s;
import h0.InterfaceC3500o;
import kotlin.NoWhenBranchMatchedException;

/* loaded from: classes3.dex */
public abstract class p1 {

    /* renamed from: a, reason: collision with root package name */
    public static final h0.P0 f43722a = new h0.P0(O.f43377l);

    public static final A0.Q a(InterfaceC3500o interfaceC3500o, int i10) {
        o1 o1Var = (o1) ((C3507s) interfaceC3500o).j(f43722a);
        switch (AbstractC3328c.d(i10)) {
            case 0:
                return o1Var.f43718e;
            case 1:
                return b(o1Var.f43718e);
            case 2:
                return o1Var.f43714a;
            case 3:
                return b(o1Var.f43714a);
            case 4:
                return O.g.f11000a;
            case 5:
                return o1Var.f43717d;
            case 6:
                float f6 = (float) 0.0d;
                return O.a.c(o1Var.f43717d, new O.d(f6), null, new O.d(f6), 6);
            case 7:
                return b(o1Var.f43717d);
            case 8:
                return o1Var.f43716c;
            case 9:
                return A0.M.f243a;
            case 10:
                return o1Var.f43715b;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public static final O.a b(O.a aVar) {
        float f6 = (float) 0.0d;
        return O.a.c(aVar, null, new O.d(f6), new O.d(f6), 3);
    }
}
