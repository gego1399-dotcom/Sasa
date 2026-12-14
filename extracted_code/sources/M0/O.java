package M0;

import A.P;
import B.C0133e0;
import S0.AbstractC0880o;
import S0.z0;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import dl.C3056n;
import dl.E0;
import java.util.ArrayList;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import q1.InterfaceC4633e;
import t0.AbstractC4836q;

/* loaded from: classes3.dex */
public final class O extends AbstractC4836q implements A, InterfaceC4633e, z0 {

    /* renamed from: o, reason: collision with root package name */
    public Object f9964o;

    /* renamed from: p, reason: collision with root package name */
    public Object f9965p;

    /* renamed from: q, reason: collision with root package name */
    public PointerInputEventHandler f9966q;

    /* renamed from: r, reason: collision with root package name */
    public E0 f9967r;

    /* renamed from: s, reason: collision with root package name */
    public C0596o f9968s = J.f9948a;

    /* renamed from: t, reason: collision with root package name */
    public final j0.e f9969t;
    public final j0.e u;

    /* renamed from: v, reason: collision with root package name */
    public final j0.e f9970v;

    /* renamed from: w, reason: collision with root package name */
    public C0596o f9971w;

    /* renamed from: x, reason: collision with root package name */
    public long f9972x;

    public O(Object obj, Object obj2, PointerInputEventHandler pointerInputEventHandler) {
        this.f9964o = obj;
        this.f9965p = obj2;
        this.f9966q = pointerInputEventHandler;
        j0.e eVar = new j0.e(new N[16]);
        this.f9969t = eVar;
        this.u = eVar;
        this.f9970v = new j0.e(new N[16]);
        this.f9972x = 0L;
    }

    @Override // t0.AbstractC4836q
    public final void D0() {
        M0();
    }

    public final Object K0(Function2 function2, Continuation continuation) {
        C3056n c3056n = new C3056n(1, Bj.g.intercepted(continuation));
        c3056n.s();
        N n = new N(this, c3056n);
        synchronized (this.u) {
            this.f9969t.b(n);
            Aj.m mVar = new Aj.m(Bj.h.getCOROUTINE_SUSPENDED(), Bj.g.intercepted(Bj.g.createCoroutineUnintercepted(function2, n, n)));
            Result.Companion companion = Result.INSTANCE;
            mVar.resumeWith(Result.m66constructorimpl(Unit.INSTANCE));
        }
        c3056n.u(new P(9, n));
        Object r5 = c3056n.r();
        if (r5 == Bj.h.getCOROUTINE_SUSPENDED()) {
            A2.k.Q(continuation);
        }
        return r5;
    }

    public final void L0(C0596o c0596o, p pVar) {
        C3056n c3056n;
        C3056n c3056n2;
        synchronized (this.u) {
            j0.e eVar = this.f9970v;
            eVar.c(eVar.f49737c, this.f9969t);
        }
        try {
            int ordinal = pVar.ordinal();
            if (ordinal != 0) {
                if (ordinal == 1) {
                    j0.e eVar2 = this.f9970v;
                    int i10 = eVar2.f49737c - 1;
                    Object[] objArr = eVar2.f49735a;
                    if (i10 < objArr.length) {
                        while (i10 >= 0) {
                            N n = (N) objArr[i10];
                            if (pVar == n.f9961d && (c3056n2 = n.f9960c) != null) {
                                n.f9960c = null;
                                c3056n2.resumeWith(Result.m66constructorimpl(c0596o));
                            }
                            i10--;
                        }
                    }
                    this.f9970v.g();
                }
                if (ordinal != 2) {
                    throw new NoWhenBranchMatchedException();
                }
            }
            j0.e eVar3 = this.f9970v;
            Object[] objArr2 = eVar3.f49735a;
            int i11 = eVar3.f49737c;
            for (int i12 = 0; i12 < i11; i12++) {
                N n3 = (N) objArr2[i12];
                if (pVar == n3.f9961d && (c3056n = n3.f9960c) != null) {
                    n3.f9960c = null;
                    c3056n.resumeWith(Result.m66constructorimpl(c0596o));
                }
            }
            this.f9970v.g();
        } catch (Throwable th2) {
            this.f9970v.g();
            throw th2;
        }
    }

    public final void M0() {
        E0 e02 = this.f9967r;
        if (e02 != null) {
            e02.C(new z());
            this.f9967r = null;
        }
    }

    @Override // S0.z0
    public final void X() {
        C0596o c0596o = this.f9971w;
        if (c0596o == null) {
            return;
        }
        List list = c0596o.f10011a;
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (((w) list.get(i10)).f10029d) {
                ArrayList arrayList = new ArrayList(list.size());
                int size2 = list.size();
                for (int i11 = 0; i11 < size2; i11++) {
                    w wVar = (w) list.get(i11);
                    long j10 = wVar.f10026a;
                    long j11 = wVar.f10028c;
                    long j12 = wVar.f10027b;
                    float f6 = wVar.f10030e;
                    boolean z5 = wVar.f10029d;
                    arrayList.add(new w(j10, j12, j11, false, f6, j12, j11, z5, z5, wVar.f10034i, 0L));
                }
                C0596o c0596o2 = new C0596o(arrayList, null);
                this.f9968s = c0596o2;
                L0(c0596o2, p.f10016a);
                L0(c0596o2, p.f10017b);
                L0(c0596o2, p.f10018c);
                this.f9971w = null;
                return;
            }
        }
    }

    @Override // S0.InterfaceC0879n, S0.z0
    public final void b() {
        M0();
    }

    @Override // S0.z0
    public final void f(C0596o c0596o, p pVar, long j10) {
        this.f9972x = j10;
        if (pVar == p.f10016a) {
            this.f9968s = c0596o;
        }
        Continuation continuation = null;
        if (this.f9967r == null) {
            this.f9967r = dl.J.x(y0(), null, dl.H.f42935d, new C0133e0(this, continuation, 6), 1);
        }
        L0(c0596o, pVar);
        List list = c0596o.f10011a;
        int size = list.size();
        int i10 = 0;
        while (true) {
            if (i10 >= size) {
                c0596o = null;
                break;
            } else if (!v.c((w) list.get(i10))) {
                break;
            } else {
                i10++;
            }
        }
        this.f9971w = c0596o;
    }

    @Override // q1.InterfaceC4633e
    public final float f0() {
        return AbstractC0880o.g(this).f20970x.f0();
    }

    @Override // q1.InterfaceC4633e
    public final float getDensity() {
        return AbstractC0880o.g(this).f20970x.getDensity();
    }

    @Override // S0.z0
    public final void s0() {
        M0();
    }
}
