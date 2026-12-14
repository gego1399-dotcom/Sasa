package dl;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: dl.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C3056n extends T implements InterfaceC3054m, Cj.d, R0 {

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f43013f = AtomicIntegerFieldUpdater.newUpdater(C3056n.class, "_decisionAndIndex$volatile");

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f43014g = AtomicReferenceFieldUpdater.newUpdater(C3056n.class, Object.class, "_state$volatile");

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f43015h = AtomicReferenceFieldUpdater.newUpdater(C3056n.class, Object.class, "_parentHandle$volatile");
    private volatile /* synthetic */ int _decisionAndIndex$volatile;
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;

    /* renamed from: d, reason: collision with root package name */
    public final Continuation f43016d;

    /* renamed from: e, reason: collision with root package name */
    public final Aj.k f43017e;

    public C3056n(int i10, Continuation continuation) {
        super(i10);
        this.f43016d = continuation;
        this.f43017e = continuation.getContext();
        this._decisionAndIndex$volatile = 536870911;
        this._state$volatile = C3032b.f42976a;
    }

    public static Object D(C0 c0, Object obj, int i10, Kj.n nVar) {
        if (obj instanceof C3070w) {
            return obj;
        }
        if (i10 != 1 && i10 != 2) {
            return obj;
        }
        if (nVar != null || (c0 instanceof InterfaceC3052l)) {
            return new C3069v(obj, c0 instanceof InterfaceC3052l ? (InterfaceC3052l) c0 : null, nVar, (Throwable) null, 16);
        }
        return obj;
    }

    public static void y(Object obj, Object obj2) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + obj + ", already has " + obj2).toString());
    }

    public final void A() {
        Continuation continuation = this.f43016d;
        Throwable th2 = null;
        il.g gVar = continuation instanceof il.g ? (il.g) continuation : null;
        if (gVar != null) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = il.g.f47219h;
            loop0: while (true) {
                Object obj = atomicReferenceFieldUpdater.get(gVar);
                Od.w wVar = il.h.f47225b;
                if (obj == wVar) {
                    while (!atomicReferenceFieldUpdater.compareAndSet(gVar, wVar, this)) {
                        if (atomicReferenceFieldUpdater.get(gVar) != wVar) {
                            break;
                        }
                    }
                    break loop0;
                } else {
                    if (!(obj instanceof Throwable)) {
                        throw new IllegalStateException(("Inconsistent state " + obj).toString());
                    }
                    while (!atomicReferenceFieldUpdater.compareAndSet(gVar, obj, null)) {
                        if (atomicReferenceFieldUpdater.get(gVar) != obj) {
                            throw new IllegalArgumentException("Failed requirement.");
                        }
                    }
                    th2 = (Throwable) obj;
                }
            }
            if (th2 == null) {
                return;
            }
            n();
            a(th2);
        }
    }

    public final void B(Object obj, int i10, Kj.n nVar) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f43014g;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (obj2 instanceof C0) {
                Object D10 = D((C0) obj2, obj, i10, nVar);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj2, D10)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj2) {
                        break;
                    }
                }
                if (!w()) {
                    n();
                }
                p(i10);
                return;
            }
            if (obj2 instanceof C3058o) {
                C3058o c3058o = (C3058o) obj2;
                if (C3058o.f43020c.compareAndSet(c3058o, 0, 1)) {
                    if (nVar != null) {
                        l(nVar, c3058o.f43043a, obj);
                        return;
                    }
                    return;
                }
            }
            throw new IllegalStateException(("Already resumed, but proposed with update " + obj).toString());
        }
    }

    public final void C(AbstractC3026C abstractC3026C, Unit unit) {
        Continuation continuation = this.f43016d;
        il.g gVar = continuation instanceof il.g ? (il.g) continuation : null;
        B(unit, (gVar != null ? gVar.f47220d : null) == abstractC3026C ? 4 : this.f42968c, null);
    }

    public final Od.w E(Object obj, Kj.n nVar) {
        Od.w wVar = J.f42938a;
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f43014g;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (!(obj2 instanceof C0)) {
                return null;
            }
            Object D10 = D((C0) obj2, obj, this.f42968c, nVar);
            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj2, D10)) {
                if (atomicReferenceFieldUpdater.get(this) != obj2) {
                    break;
                }
            }
            if (!w()) {
                n();
            }
            return wVar;
        }
    }

    @Override // dl.InterfaceC3054m
    public final boolean a(Throwable th2) {
        Throwable th3;
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f43014g;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (!(obj instanceof C0)) {
                return false;
            }
            boolean z5 = (obj instanceof InterfaceC3052l) || (obj instanceof il.s);
            if (th2 == null) {
                th3 = new CancellationException("Continuation " + this + " was cancelled normally");
            } else {
                th3 = th2;
            }
            C3058o c3058o = new C3058o(th3, z5);
            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, c3058o)) {
                if (atomicReferenceFieldUpdater.get(this) != obj) {
                    break;
                }
            }
            C0 c0 = (C0) obj;
            if (c0 instanceof InterfaceC3052l) {
                k((InterfaceC3052l) obj, th2);
            } else if (c0 instanceof il.s) {
                m((il.s) obj, th2);
            }
            if (!w()) {
                n();
            }
            p(this.f42968c);
            return true;
        }
    }

    @Override // dl.R0
    public final void b(il.s sVar, int i10) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i11;
        do {
            atomicIntegerFieldUpdater = f43013f;
            i11 = atomicIntegerFieldUpdater.get(this);
            if ((i11 & 536870911) != 536870911) {
                throw new IllegalStateException("invokeOnCancellation should be called at most once");
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i11, ((i11 >> 29) << 29) + i10));
        v(sVar);
    }

    @Override // dl.T
    public final void c(CancellationException cancellationException) {
        CancellationException cancellationException2;
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f43014g;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj instanceof C0) {
                throw new IllegalStateException("Not completed");
            }
            if (obj instanceof C3070w) {
                return;
            }
            if (!(obj instanceof C3069v)) {
                cancellationException2 = cancellationException;
                C3069v c3069v = new C3069v(obj, (InterfaceC3052l) null, (Kj.n) null, cancellationException2, 14);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, c3069v)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj) {
                        break;
                    }
                }
                return;
            }
            C3069v c3069v2 = (C3069v) obj;
            if (c3069v2.f43037e != null) {
                throw new IllegalStateException("Must be called at most once");
            }
            C3069v a2 = C3069v.a(c3069v2, null, cancellationException, 15);
            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, a2)) {
                if (atomicReferenceFieldUpdater.get(this) != obj) {
                    cancellationException2 = cancellationException;
                }
            }
            InterfaceC3052l interfaceC3052l = c3069v2.f43034b;
            if (interfaceC3052l != null) {
                k(interfaceC3052l, cancellationException);
            }
            Kj.n nVar = c3069v2.f43035c;
            if (nVar != null) {
                l(nVar, cancellationException, c3069v2.f43033a);
                return;
            }
            return;
            cancellationException = cancellationException2;
        }
    }

    @Override // dl.T
    public final Continuation d() {
        return this.f43016d;
    }

    @Override // dl.T
    public final Throwable e(Object obj) {
        Throwable e10 = super.e(obj);
        if (e10 != null) {
            return e10;
        }
        return null;
    }

    @Override // dl.T
    public final Object f(Object obj) {
        return obj instanceof C3069v ? ((C3069v) obj).f43033a : obj;
    }

    @Override // Cj.d
    public final Cj.d getCallerFrame() {
        Continuation continuation = this.f43016d;
        if (continuation instanceof Cj.d) {
            return (Cj.d) continuation;
        }
        return null;
    }

    @Override // kotlin.coroutines.Continuation
    public final Aj.k getContext() {
        return this.f43017e;
    }

    @Override // dl.T
    public final Object h() {
        return f43014g.get(this);
    }

    @Override // dl.InterfaceC3054m
    public final boolean i() {
        return f43014g.get(this) instanceof C0;
    }

    @Override // dl.InterfaceC3054m
    public final void j(Object obj, Kj.n nVar) {
        B(obj, this.f42968c, nVar);
    }

    public final void k(InterfaceC3052l interfaceC3052l, Throwable th2) {
        try {
            interfaceC3052l.a(th2);
        } catch (Throwable th3) {
            J.s(this.f43017e, new C3071x("Exception in invokeOnCancellation handler for " + this, th3));
        }
    }

    public final void l(Kj.n nVar, Throwable th2, Object obj) {
        Aj.k kVar = this.f43017e;
        try {
            nVar.invoke(th2, obj, kVar);
        } catch (Throwable th3) {
            J.s(kVar, new C3071x("Exception in resume onCancellation handler for " + this, th3));
        }
    }

    public final void m(il.s sVar, Throwable th2) {
        Aj.k kVar = this.f43017e;
        int i10 = f43013f.get(this) & 536870911;
        if (i10 == 536870911) {
            throw new IllegalStateException("The index for Segment.onCancellation(..) is broken");
        }
        try {
            sVar.h(i10, kVar);
        } catch (Throwable th3) {
            J.s(kVar, new C3071x("Exception in invokeOnCancellation handler for " + this, th3));
        }
    }

    public final void n() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f43015h;
        Y y6 = (Y) atomicReferenceFieldUpdater.get(this);
        if (y6 == null) {
            return;
        }
        y6.dispose();
        atomicReferenceFieldUpdater.set(this, B0.f42927a);
    }

    @Override // dl.InterfaceC3054m
    public final Od.w o(Object obj, Kj.n nVar) {
        return E(obj, nVar);
    }

    public final void p(int i10) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i11;
        do {
            atomicIntegerFieldUpdater = f43013f;
            i11 = atomicIntegerFieldUpdater.get(this);
            int i12 = i11 >> 29;
            if (i12 != 0) {
                if (i12 != 1) {
                    throw new IllegalStateException("Already resumed");
                }
                boolean z5 = i10 == 4;
                Continuation continuation = this.f43016d;
                if (!z5 && (continuation instanceof il.g)) {
                    boolean z6 = i10 == 1 || i10 == 2;
                    int i13 = this.f42968c;
                    if (z6 == (i13 == 1 || i13 == 2)) {
                        il.g gVar = (il.g) continuation;
                        AbstractC3026C abstractC3026C = gVar.f47220d;
                        Aj.k context = gVar.f47221e.getContext();
                        if (il.h.h(abstractC3026C, context)) {
                            il.h.g(abstractC3026C, context, this);
                            return;
                        }
                        AbstractC3043g0 a2 = I0.a();
                        if (a2.f43000b >= 4294967296L) {
                            a2.X(this);
                            return;
                        }
                        a2.e0(true);
                        try {
                            U.a(this, continuation, true);
                            do {
                            } while (a2.i0());
                        } finally {
                            try {
                                return;
                            } finally {
                            }
                        }
                        return;
                    }
                }
                U.a(this, continuation, z5);
                return;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i11, 1073741824 + (536870911 & i11)));
    }

    public Throwable q(w0 w0Var) {
        return w0Var.f();
    }

    public final Object r() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i10;
        InterfaceC3061p0 interfaceC3061p0;
        boolean w6 = w();
        do {
            atomicIntegerFieldUpdater = f43013f;
            i10 = atomicIntegerFieldUpdater.get(this);
            int i11 = i10 >> 29;
            if (i11 != 0) {
                if (i11 != 2) {
                    throw new IllegalStateException("Already suspended");
                }
                if (w6) {
                    A();
                }
                Object obj = f43014g.get(this);
                if (obj instanceof C3070w) {
                    throw ((C3070w) obj).f43043a;
                }
                int i12 = this.f42968c;
                if ((i12 != 1 && i12 != 2) || (interfaceC3061p0 = (InterfaceC3061p0) this.f43017e.get(C3059o0.f43021a)) == null || interfaceC3061p0.i()) {
                    return f(obj);
                }
                CancellationException f6 = interfaceC3061p0.f();
                c(f6);
                throw f6;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i10, 536870912 + (536870911 & i10)));
        if (((Y) f43015h.get(this)) == null) {
            t();
        }
        if (w6) {
            A();
        }
        return Bj.h.getCOROUTINE_SUSPENDED();
    }

    @Override // kotlin.coroutines.Continuation
    public final void resumeWith(Object obj) {
        Throwable m69exceptionOrNullimpl = Result.m69exceptionOrNullimpl(obj);
        if (m69exceptionOrNullimpl != null) {
            obj = new C3070w(m69exceptionOrNullimpl, false);
        }
        B(obj, this.f42968c, null);
    }

    public final void s() {
        Y t9 = t();
        if (t9 == null || (f43014g.get(this) instanceof C0)) {
            return;
        }
        t9.dispose();
        f43015h.set(this, B0.f42927a);
    }

    public final Y t() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        InterfaceC3061p0 interfaceC3061p0 = (InterfaceC3061p0) this.f43017e.get(C3059o0.f43021a);
        if (interfaceC3061p0 == null) {
            return null;
        }
        Y t9 = J.t(interfaceC3061p0, new C3060p(this, 0));
        do {
            atomicReferenceFieldUpdater = f43015h;
            if (atomicReferenceFieldUpdater.compareAndSet(this, null, t9)) {
                break;
            }
        } while (atomicReferenceFieldUpdater.get(this) == null);
        return t9;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(z());
        sb2.append('(');
        sb2.append(J.A(this.f43016d));
        sb2.append("){");
        Object obj = f43014g.get(this);
        sb2.append(obj instanceof C0 ? "Active" : obj instanceof C3058o ? "Cancelled" : "Completed");
        sb2.append("}@");
        sb2.append(J.p(this));
        return sb2.toString();
    }

    public final void u(Function1 function1) {
        v(new C3050k(0, function1));
    }

    /* JADX WARN: Code restructure failed: missing block: B:67:0x00ae, code lost:
    
        y(r8, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x00b1, code lost:
    
        throw null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void v(dl.C0 r8) {
        /*
            r7 = this;
        L0:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = dl.C3056n.f43014g
            java.lang.Object r2 = r0.get(r7)
            boolean r1 = r2 instanceof dl.C3032b
            if (r1 == 0) goto L19
        La:
            boolean r1 = r0.compareAndSet(r7, r2, r8)
            if (r1 == 0) goto L12
            goto La5
        L12:
            java.lang.Object r1 = r0.get(r7)
            if (r1 == r2) goto La
            goto L0
        L19:
            boolean r1 = r2 instanceof dl.InterfaceC3052l
            r3 = 0
            if (r1 != 0) goto Lae
            boolean r1 = r2 instanceof il.s
            if (r1 != 0) goto Lae
            boolean r1 = r2 instanceof dl.C3070w
            if (r1 == 0) goto L52
            r0 = r2
            dl.w r0 = (dl.C3070w) r0
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r1 = dl.C3070w.f43042b
            r4 = 0
            r5 = 1
            boolean r1 = r1.compareAndSet(r0, r4, r5)
            if (r1 == 0) goto L4e
            boolean r1 = r2 instanceof dl.C3058o
            if (r1 == 0) goto La5
            java.lang.Throwable r0 = r0.f43043a
            boolean r1 = r8 instanceof dl.InterfaceC3052l
            if (r1 == 0) goto L43
            dl.l r8 = (dl.InterfaceC3052l) r8
            r7.k(r8, r0)
            return
        L43:
            java.lang.String r1 = "null cannot be cast to non-null type kotlinx.coroutines.internal.Segment<*>"
            kotlin.jvm.internal.Intrinsics.b(r8, r1)
            il.s r8 = (il.s) r8
            r7.m(r8, r0)
            return
        L4e:
            y(r8, r2)
            throw r3
        L52:
            boolean r1 = r2 instanceof dl.C3069v
            java.lang.String r4 = "null cannot be cast to non-null type kotlinx.coroutines.CancelHandler"
            if (r1 == 0) goto L8b
            r1 = r2
            dl.v r1 = (dl.C3069v) r1
            dl.l r5 = r1.f43034b
            if (r5 != 0) goto L87
            boolean r5 = r8 instanceof il.s
            if (r5 == 0) goto L64
            return
        L64:
            kotlin.jvm.internal.Intrinsics.b(r8, r4)
            r4 = r8
            dl.l r4 = (dl.InterfaceC3052l) r4
            java.lang.Throwable r5 = r1.f43037e
            if (r5 == 0) goto L72
            r7.k(r4, r5)
            return
        L72:
            r5 = 29
            dl.v r1 = dl.C3069v.a(r1, r4, r3, r5)
        L78:
            boolean r3 = r0.compareAndSet(r7, r2, r1)
            if (r3 == 0) goto L7f
            goto La5
        L7f:
            java.lang.Object r3 = r0.get(r7)
            if (r3 == r2) goto L78
            goto L0
        L87:
            y(r8, r2)
            throw r3
        L8b:
            boolean r1 = r8 instanceof il.s
            if (r1 == 0) goto L90
            return
        L90:
            kotlin.jvm.internal.Intrinsics.b(r8, r4)
            r3 = r8
            dl.l r3 = (dl.InterfaceC3052l) r3
            dl.v r1 = new dl.v
            r5 = 0
            r6 = 28
            r4 = 0
            r1.<init>(r2, r3, r4, r5, r6)
        L9f:
            boolean r3 = r0.compareAndSet(r7, r2, r1)
            if (r3 == 0) goto La6
        La5:
            return
        La6:
            java.lang.Object r3 = r0.get(r7)
            if (r3 == r2) goto L9f
            goto L0
        Lae:
            y(r8, r2)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: dl.C3056n.v(dl.C0):void");
    }

    public final boolean w() {
        if (this.f42968c != 2) {
            return false;
        }
        Continuation continuation = this.f43016d;
        Intrinsics.b(continuation, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
        return il.g.f47219h.get((il.g) continuation) != null;
    }

    @Override // dl.InterfaceC3054m
    public final void x(Object obj) {
        p(this.f42968c);
    }

    public String z() {
        return "CancellableContinuation";
    }
}
