package e0;

import A0.C0076u;
import g0.AbstractC3329d;
import g0.AbstractC3333h;
import g0.AbstractC3334i;
import h0.C3507s;
import h0.InterfaceC3500o;

/* renamed from: e0.h0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC3111h0 {

    /* renamed from: a, reason: collision with root package name */
    public static final float f43611a = AbstractC3329d.f44902a;

    static {
        float f6 = AbstractC3334i.f44933a;
        float f10 = AbstractC3120k0.f43662c;
        float f11 = 0;
        new I.c0(f10, f11, f10, f11);
    }

    public static C3114i0 a(InterfaceC3500o interfaceC3500o) {
        N n = (N) ((C3507s) interfaceC3500o).j(P.f43390a);
        C3114i0 c3114i0 = n.f43338P;
        if (c3114i0 != null) {
            return c3114i0;
        }
        C3114i0 c3114i02 = new C3114i0(P.c(n, AbstractC3333h.f44930g), P.c(n, AbstractC3333h.f44931h), P.c(n, AbstractC3333h.f44932i), C0076u.b(AbstractC3333h.f44924a, P.c(n, AbstractC3333h.f44927d)), C0076u.b(AbstractC3333h.f44925b, P.c(n, AbstractC3333h.f44928e)), C0076u.b(AbstractC3333h.f44926c, P.c(n, AbstractC3333h.f44929f)));
        n.f43338P = c3114i02;
        return c3114i02;
    }
}
