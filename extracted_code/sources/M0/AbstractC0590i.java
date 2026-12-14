package M0;

import S0.AbstractC0880o;
import S0.AbstractC0882q;
import S0.C0864e;
import S0.G0;
import S0.I0;
import S0.InterfaceC0878m;
import S0.z0;
import java.util.List;
import kotlin.jvm.internal.Ref;
import q1.InterfaceC4633e;
import t0.AbstractC4836q;

/* renamed from: M0.i, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC0590i extends AbstractC4836q implements I0, z0, InterfaceC0878m {

    /* renamed from: o, reason: collision with root package name */
    public S0.r f9992o;

    /* renamed from: p, reason: collision with root package name */
    public C0582a f9993p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f9994q;

    public AbstractC0590i(C0582a c0582a, S0.r rVar) {
        this.f9992o = rVar;
        this.f9993p = c0582a;
    }

    @Override // t0.AbstractC4836q
    public final void D0() {
        O0();
    }

    public final void K0() {
        C0582a c0582a;
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        AbstractC0882q.s(this, new C0589h(1));
        AbstractC0590i abstractC0590i = (AbstractC0590i) objectRef.f50892a;
        if (abstractC0590i == null || (c0582a = abstractC0590i.f9993p) == null) {
            c0582a = this.f9993p;
        }
        L0(c0582a);
    }

    public abstract void L0(t tVar);

    public final void M0() {
        kotlin.jvm.internal.s sVar = new kotlin.jvm.internal.s();
        sVar.f50898a = true;
        AbstractC0882q.t(this, new C0588g(sVar));
        if (sVar.f50898a) {
            K0();
        }
    }

    @Override // S0.z0
    public final long N() {
        S0.r rVar = this.f9992o;
        if (rVar == null) {
            return G0.f14650a;
        }
        InterfaceC4633e interfaceC4633e = AbstractC0880o.g(this).f20970x;
        int i10 = G0.f14651b;
        return C0864e.d(interfaceC4633e.F(rVar.f14874a), interfaceC4633e.F(rVar.f14875b), interfaceC4633e.F(rVar.f14876c), interfaceC4633e.F(rVar.f14877d));
    }

    public abstract boolean N0(int i10);

    public final void O0() {
        if (this.f9994q) {
            this.f9994q = false;
            if (this.n) {
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                AbstractC0882q.s(this, new C0587f(objectRef));
                AbstractC0590i abstractC0590i = (AbstractC0590i) objectRef.f50892a;
                if (abstractC0590i != null) {
                    abstractC0590i.K0();
                } else {
                    L0(null);
                }
            }
        }
    }

    @Override // S0.z0
    public final void X() {
        O0();
    }

    @Override // S0.z0
    public final void f(C0596o c0596o, p pVar, long j10) {
        if (pVar == p.f10017b) {
            List list = c0596o.f10011a;
            int size = list.size();
            for (int i10 = 0; i10 < size; i10++) {
                if (N0(((w) list.get(i10)).f10034i)) {
                    int i11 = c0596o.f10015e;
                    if (i11 == 4) {
                        this.f9994q = true;
                        M0();
                        return;
                    } else {
                        if (i11 == 5) {
                            O0();
                            return;
                        }
                        return;
                    }
                }
            }
        }
    }
}
