package i0;

import h0.A0;
import h0.C3472a;
import h0.C3497m0;
import h0.InterfaceC3476c;
import h0.t0;
import kotlin.jvm.functions.Function0;

/* loaded from: classes3.dex */
public final class r extends J {

    /* renamed from: e, reason: collision with root package name */
    public static final r f46557e;

    /* renamed from: f, reason: collision with root package name */
    public static final r f46558f;

    /* renamed from: g, reason: collision with root package name */
    public static final r f46559g;

    /* renamed from: h, reason: collision with root package name */
    public static final r f46560h;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f46561d;

    static {
        int i10 = 1;
        f46557e = new r(i10, 2, 0);
        int i11 = 1;
        f46558f = new r(i11, i11, 1);
        f46559g = new r(i10, 2, 2);
        int i12 = 1;
        f46560h = new r(i12, i12, 3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ r(int i10, int i11, int i12) {
        super(i10, i11, 0, (byte) 0);
        this.f46561d = i12;
    }

    @Override // i0.J
    public final void c(Ac.h hVar, InterfaceC3476c interfaceC3476c, A0 a02, p0.i iVar, K k10) {
        switch (this.f46561d) {
            case 0:
                Object invoke = ((Function0) hVar.i(0)).invoke();
                C3472a c3472a = (C3472a) hVar.i(1);
                int h6 = hVar.h(0);
                c3472a.getClass();
                a02.T(a02.c(c3472a), invoke);
                interfaceC3476c.f(h6, invoke);
                interfaceC3476c.m(invoke);
                break;
            case 1:
                C3472a c3472a2 = (C3472a) hVar.i(0);
                int h10 = hVar.h(0);
                interfaceC3476c.q();
                c3472a2.getClass();
                interfaceC3476c.k(h10, a02.C(a02.c(c3472a2)));
                break;
            case 2:
                Object i10 = hVar.i(0);
                C3472a c3472a3 = (C3472a) hVar.i(1);
                int h11 = hVar.h(0);
                if (i10 instanceof t0) {
                    t0 t0Var = (t0) i10;
                    iVar.f53798e.b(t0Var);
                    iVar.f53797d.a(t0Var);
                }
                Object J10 = a02.J(a02.c(c3472a3), h11, i10);
                if (!(J10 instanceof t0)) {
                    if (J10 instanceof C3497m0) {
                        ((C3497m0) J10).d();
                        break;
                    }
                } else {
                    iVar.e((t0) J10);
                    break;
                }
                break;
            default:
                Object i11 = hVar.i(0);
                int h12 = hVar.h(0);
                if (i11 instanceof t0) {
                    t0 t0Var2 = (t0) i11;
                    iVar.f53798e.b(t0Var2);
                    iVar.f53797d.a(t0Var2);
                }
                Object J11 = a02.J(a02.f45701t, h12, i11);
                if (!(J11 instanceof t0)) {
                    if (J11 instanceof C3497m0) {
                        ((C3497m0) J11).d();
                        break;
                    }
                } else {
                    iVar.e((t0) J11);
                    break;
                }
                break;
        }
    }

    @Override // i0.J
    public C3472a d(Ac.h hVar) {
        switch (this.f46561d) {
            case 0:
                return (C3472a) hVar.i(1);
            case 1:
                return (C3472a) hVar.i(0);
            default:
                return super.d(hVar);
        }
    }
}
