package dl;

import com.fingerprintjs.android.fpjs_pro.AbstractC1704b;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes.dex */
public class w0 implements InterfaceC3061p0, D0 {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f43044a = AtomicReferenceFieldUpdater.newUpdater(w0.class, Object.class, "_state$volatile");

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f43045b = AtomicReferenceFieldUpdater.newUpdater(w0.class, Object.class, "_parentHandle$volatile");
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;

    public w0(boolean z5) {
        this._state$volatile = z5 ? J.f42947j : J.f42946i;
    }

    public static r X(il.k kVar) {
        while (kVar.g()) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = il.k.f47238b;
            il.k d7 = kVar.d();
            if (d7 == null) {
                Object obj = atomicReferenceFieldUpdater.get(kVar);
                while (true) {
                    kVar = (il.k) obj;
                    if (!kVar.g()) {
                        break;
                    }
                    obj = atomicReferenceFieldUpdater.get(kVar);
                }
            } else {
                kVar = d7;
            }
        }
        while (true) {
            kVar = kVar.f();
            if (!kVar.g()) {
                if (kVar instanceof r) {
                    return (r) kVar;
                }
                if (kVar instanceof z0) {
                    return null;
                }
            }
        }
    }

    public static String e0(Object obj) {
        if (!(obj instanceof v0)) {
            return obj instanceof InterfaceC3053l0 ? ((InterfaceC3053l0) obj).i() ? "Active" : "New" : obj instanceof C3070w ? "Cancelled" : "Completed";
        }
        v0 v0Var = (v0) obj;
        return v0Var.d() ? "Cancelling" : v0.f43038b.get(v0Var) == 1 ? "Completing" : "Active";
    }

    public final Object A(Continuation continuation) {
        Object obj;
        do {
            obj = f43044a.get(this);
            if (!(obj instanceof InterfaceC3053l0)) {
                if (obj instanceof C3070w) {
                    throw ((C3070w) obj).f43043a;
                }
                return J.B(obj);
            }
        } while (d0(obj) < 0);
        t0 t0Var = new t0(Bj.g.intercepted(continuation), this);
        t0Var.s();
        t0Var.v(new C3050k(1, J.t(this, new Z(2, t0Var))));
        Object r5 = t0Var.r();
        if (r5 == Bj.h.getCOROUTINE_SUSPENDED()) {
            A2.k.Q(continuation);
        }
        return r5;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x003a, code lost:
    
        if (r0 == dl.J.f42942e) goto L75;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean B(java.lang.Object r10) {
        /*
            Method dump skipped, instructions count: 266
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: dl.w0.B(java.lang.Object):boolean");
    }

    public void C(CancellationException cancellationException) {
        B(cancellationException);
    }

    public final boolean D(Throwable th2) {
        if (T()) {
            return true;
        }
        boolean z5 = th2 instanceof CancellationException;
        InterfaceC3062q interfaceC3062q = (InterfaceC3062q) f43045b.get(this);
        return (interfaceC3062q == null || interfaceC3062q == B0.f42927a) ? z5 : interfaceC3062q.a(th2) || z5;
    }

    public String E() {
        return "Job was cancelled";
    }

    public boolean F(Throwable th2) {
        if (th2 instanceof CancellationException) {
            return true;
        }
        return B(th2) && L();
    }

    public final void G(InterfaceC3053l0 interfaceC3053l0, Object obj) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f43045b;
        InterfaceC3062q interfaceC3062q = (InterfaceC3062q) atomicReferenceFieldUpdater.get(this);
        if (interfaceC3062q != null) {
            interfaceC3062q.dispose();
            atomicReferenceFieldUpdater.set(this, B0.f42927a);
        }
        C3071x c3071x = null;
        C3070w c3070w = obj instanceof C3070w ? (C3070w) obj : null;
        Throwable th2 = c3070w != null ? c3070w.f43043a : null;
        if (interfaceC3053l0 instanceof AbstractC3066s0) {
            try {
                ((AbstractC3066s0) interfaceC3053l0).k(th2);
                return;
            } catch (Throwable th3) {
                P(new C3071x("Exception in completion handler " + interfaceC3053l0 + " for " + this, th3));
                return;
            }
        }
        z0 b7 = interfaceC3053l0.b();
        if (b7 != null) {
            b7.c(new il.j(1), 1);
            Object obj2 = il.k.f47237a.get(b7);
            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
            for (il.k kVar = (il.k) obj2; !Intrinsics.areEqual(kVar, b7); kVar = kVar.f()) {
                if (kVar instanceof AbstractC3066s0) {
                    try {
                        ((AbstractC3066s0) kVar).k(th2);
                    } catch (Throwable th4) {
                        if (c3071x != null) {
                            kotlin.jvm.internal.k.i(c3071x, th4);
                        } else {
                            c3071x = new C3071x("Exception in completion handler " + kVar + " for " + this, th4);
                            Unit unit = Unit.INSTANCE;
                        }
                    }
                }
            }
            if (c3071x != null) {
                P(c3071x);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v11, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.lang.Throwable] */
    public final Throwable H(Object obj) {
        CancellationException cancellationException;
        if (obj instanceof Throwable) {
            return (Throwable) obj;
        }
        w0 w0Var = (w0) ((D0) obj);
        Object obj2 = f43044a.get(w0Var);
        if (obj2 instanceof v0) {
            cancellationException = ((v0) obj2).c();
        } else if (obj2 instanceof C3070w) {
            cancellationException = ((C3070w) obj2).f43043a;
        } else {
            if (obj2 instanceof InterfaceC3053l0) {
                throw new IllegalStateException(("Cannot be cancelling child in this state: " + obj2).toString());
            }
            cancellationException = null;
        }
        CancellationException cancellationException2 = cancellationException instanceof CancellationException ? cancellationException : null;
        return cancellationException2 == null ? new C3063q0("Parent job is ".concat(e0(obj2)), cancellationException, w0Var) : cancellationException2;
    }

    public final Object I(v0 v0Var, Object obj) {
        Throwable K5;
        C3070w c3070w = obj instanceof C3070w ? (C3070w) obj : null;
        Throwable th2 = c3070w != null ? c3070w.f43043a : null;
        synchronized (v0Var) {
            v0Var.d();
            ArrayList<Throwable> e10 = v0Var.e(th2);
            K5 = K(v0Var, e10);
            if (K5 != null && e10.size() > 1) {
                Set newSetFromMap = Collections.newSetFromMap(new IdentityHashMap(e10.size()));
                for (Throwable th3 : e10) {
                    if (th3 != K5 && th3 != K5 && !(th3 instanceof CancellationException) && newSetFromMap.add(th3)) {
                        kotlin.jvm.internal.k.i(K5, th3);
                    }
                }
            }
        }
        if (K5 != null && K5 != th2) {
            obj = new C3070w(K5, false);
        }
        if (K5 != null && (D(K5) || O(K5))) {
            Intrinsics.b(obj, "null cannot be cast to non-null type kotlinx.coroutines.CompletedExceptionally");
            C3070w.f43042b.compareAndSet((C3070w) obj, 0, 1);
        }
        a0(obj);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f43044a;
        Object c3055m0 = obj instanceof InterfaceC3053l0 ? new C3055m0((InterfaceC3053l0) obj) : obj;
        while (!atomicReferenceFieldUpdater.compareAndSet(this, v0Var, c3055m0) && atomicReferenceFieldUpdater.get(this) == v0Var) {
        }
        G(v0Var, obj);
        return obj;
    }

    public final Object J() {
        Object obj = f43044a.get(this);
        if (obj instanceof InterfaceC3053l0) {
            throw new IllegalStateException("This job has not completed yet");
        }
        if (obj instanceof C3070w) {
            throw ((C3070w) obj).f43043a;
        }
        return J.B(obj);
    }

    public final Throwable K(v0 v0Var, ArrayList arrayList) {
        Object obj;
        Object obj2 = null;
        if (arrayList.isEmpty()) {
            if (v0Var.d()) {
                return new C3063q0(E(), null, this);
            }
            return null;
        }
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            if (!(((Throwable) obj) instanceof CancellationException)) {
                break;
            }
        }
        Throwable th2 = (Throwable) obj;
        if (th2 != null) {
            return th2;
        }
        Throwable th3 = (Throwable) arrayList.get(0);
        if (th3 instanceof K0) {
            Iterator it2 = arrayList.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Object next = it2.next();
                Throwable th4 = (Throwable) next;
                if (th4 != th3 && (th4 instanceof K0)) {
                    obj2 = next;
                    break;
                }
            }
            Throwable th5 = (Throwable) obj2;
            if (th5 != null) {
                return th5;
            }
        }
        return th3;
    }

    public boolean L() {
        return true;
    }

    public boolean M() {
        return this instanceof C3067t;
    }

    public final z0 N(InterfaceC3053l0 interfaceC3053l0) {
        z0 b7 = interfaceC3053l0.b();
        if (b7 != null) {
            return b7;
        }
        if (interfaceC3053l0 instanceof C3031a0) {
            return new z0();
        }
        if (interfaceC3053l0 instanceof AbstractC3066s0) {
            c0((AbstractC3066s0) interfaceC3053l0);
            return null;
        }
        throw new IllegalStateException(("State should have list: " + interfaceC3053l0).toString());
    }

    public boolean O(Throwable th2) {
        return false;
    }

    public void P(C3071x c3071x) {
        throw c3071x;
    }

    public final void Q(InterfaceC3061p0 interfaceC3061p0) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f43045b;
        B0 b0 = B0.f42927a;
        if (interfaceC3061p0 == null) {
            atomicReferenceFieldUpdater.set(this, b0);
            return;
        }
        interfaceC3061p0.start();
        InterfaceC3062q u = interfaceC3061p0.u(this);
        atomicReferenceFieldUpdater.set(this, u);
        if (S()) {
            u.dispose();
            atomicReferenceFieldUpdater.set(this, b0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [dl.k0] */
    public final Y R(boolean z5, AbstractC3066s0 abstractC3066s0) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        B0 b0;
        boolean z6;
        boolean c2;
        abstractC3066s0.f43027d = this;
        loop0: while (true) {
            atomicReferenceFieldUpdater = f43044a;
            Object obj = atomicReferenceFieldUpdater.get(this);
            boolean z10 = obj instanceof C3031a0;
            b0 = B0.f42927a;
            z6 = true;
            if (!z10) {
                if (!(obj instanceof InterfaceC3053l0)) {
                    z6 = false;
                    break;
                }
                InterfaceC3053l0 interfaceC3053l0 = (InterfaceC3053l0) obj;
                z0 b7 = interfaceC3053l0.b();
                if (b7 == null) {
                    c0((AbstractC3066s0) obj);
                } else {
                    if (abstractC3066s0.j()) {
                        v0 v0Var = interfaceC3053l0 instanceof v0 ? (v0) interfaceC3053l0 : null;
                        Throwable c4 = v0Var != null ? v0Var.c() : null;
                        if (c4 == null) {
                            c2 = b7.c(abstractC3066s0, 5);
                        } else if (z5) {
                            abstractC3066s0.k(c4);
                            return b0;
                        }
                    } else {
                        c2 = b7.c(abstractC3066s0, 1);
                    }
                    if (c2) {
                        break;
                    }
                }
            } else {
                C3031a0 c3031a0 = (C3031a0) obj;
                boolean z11 = c3031a0.f42975a;
                if (z11) {
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, abstractC3066s0)) {
                        if (atomicReferenceFieldUpdater.get(this) != obj) {
                            break;
                        }
                    }
                    break loop0;
                }
                z0 z0Var = new z0();
                if (!z11) {
                    z0Var = new C3051k0(z0Var);
                }
                AbstractC1704b.m(atomicReferenceFieldUpdater, this, c3031a0, z0Var);
            }
        }
        if (z6) {
            return abstractC3066s0;
        }
        if (z5) {
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            C3070w c3070w = obj2 instanceof C3070w ? (C3070w) obj2 : null;
            abstractC3066s0.k(c3070w != null ? c3070w.f43043a : null);
        }
        return b0;
    }

    public final boolean S() {
        return !(f43044a.get(this) instanceof InterfaceC3053l0);
    }

    public boolean T() {
        return this instanceof C3044h;
    }

    public final boolean U(Object obj) {
        Object f02;
        do {
            f02 = f0(f43044a.get(this), obj);
            if (f02 == J.f42941d) {
                return false;
            }
            if (f02 == J.f42942e) {
                return true;
            }
        } while (f02 == J.f42943f);
        y(f02);
        return true;
    }

    public final Object V(Object obj) {
        Object f02;
        do {
            f02 = f0(f43044a.get(this), obj);
            if (f02 == J.f42941d) {
                String str = "Job " + this + " is already complete or completing, but is being completed with " + obj;
                C3070w c3070w = obj instanceof C3070w ? (C3070w) obj : null;
                throw new IllegalStateException(str, c3070w != null ? c3070w.f43043a : null);
            }
        } while (f02 == J.f42943f);
        return f02;
    }

    public String W() {
        return getClass().getSimpleName();
    }

    public final void Y(z0 z0Var, Throwable th2) {
        z0Var.c(new il.j(4), 4);
        Object obj = il.k.f47237a.get(z0Var);
        Intrinsics.b(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
        C3071x c3071x = null;
        for (il.k kVar = (il.k) obj; !Intrinsics.areEqual(kVar, z0Var); kVar = kVar.f()) {
            if ((kVar instanceof AbstractC3066s0) && ((AbstractC3066s0) kVar).j()) {
                try {
                    ((AbstractC3066s0) kVar).k(th2);
                } catch (Throwable th3) {
                    if (c3071x != null) {
                        kotlin.jvm.internal.k.i(c3071x, th3);
                    } else {
                        c3071x = new C3071x("Exception in completion handler " + kVar + " for " + this, th3);
                        Unit unit = Unit.INSTANCE;
                    }
                }
            }
        }
        if (c3071x != null) {
            P(c3071x);
        }
        D(th2);
    }

    public void Z(Throwable th2) {
    }

    public void a0(Object obj) {
    }

    @Override // dl.InterfaceC3061p0
    public void b(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new C3063q0(E(), null, this);
        }
        C(cancellationException);
    }

    public void b0() {
    }

    public Object c() {
        return J();
    }

    public final void c0(AbstractC3066s0 abstractC3066s0) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        z0 z0Var = new z0();
        abstractC3066s0.getClass();
        il.k.f47238b.set(z0Var, abstractC3066s0);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = il.k.f47237a;
        atomicReferenceFieldUpdater2.set(z0Var, abstractC3066s0);
        loop0: while (true) {
            if (atomicReferenceFieldUpdater2.get(abstractC3066s0) == abstractC3066s0) {
                while (!atomicReferenceFieldUpdater2.compareAndSet(abstractC3066s0, abstractC3066s0, z0Var)) {
                    if (atomicReferenceFieldUpdater2.get(abstractC3066s0) != abstractC3066s0) {
                        break;
                    }
                }
                z0Var.e(abstractC3066s0);
                break loop0;
            }
            break;
        }
        il.k f6 = abstractC3066s0.f();
        do {
            atomicReferenceFieldUpdater = f43044a;
            if (atomicReferenceFieldUpdater.compareAndSet(this, abstractC3066s0, f6)) {
                return;
            }
        } while (atomicReferenceFieldUpdater.get(this) == abstractC3066s0);
    }

    @Override // dl.InterfaceC3061p0
    public final al.k d() {
        return new al.n(new X.a(this, null, 2));
    }

    public final int d0(Object obj) {
        boolean z5 = obj instanceof C3031a0;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f43044a;
        if (z5) {
            if (((C3031a0) obj).f42975a) {
                return 0;
            }
            C3031a0 c3031a0 = J.f42947j;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, c3031a0)) {
                if (atomicReferenceFieldUpdater.get(this) != obj) {
                    return -1;
                }
            }
            b0();
            return 1;
        }
        if (!(obj instanceof C3051k0)) {
            return 0;
        }
        z0 z0Var = ((C3051k0) obj).f43011a;
        while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, z0Var)) {
            if (atomicReferenceFieldUpdater.get(this) != obj) {
                return -1;
            }
        }
        b0();
        return 1;
    }

    @Override // dl.InterfaceC3061p0
    public final Y e(boolean z5, boolean z6, Function1 function1) {
        return R(z6, z5 ? new C3057n0(function1) : new Z(1, function1));
    }

    @Override // dl.InterfaceC3061p0
    public final CancellationException f() {
        CancellationException cancellationException;
        Object obj = f43044a.get(this);
        if (!(obj instanceof v0)) {
            if (obj instanceof InterfaceC3053l0) {
                throw new IllegalStateException(("Job is still new or active: " + this).toString());
            }
            if (!(obj instanceof C3070w)) {
                return new C3063q0(getClass().getSimpleName().concat(" has completed normally"), null, this);
            }
            Throwable th2 = ((C3070w) obj).f43043a;
            cancellationException = th2 instanceof CancellationException ? (CancellationException) th2 : null;
            return cancellationException == null ? new C3063q0(E(), th2, this) : cancellationException;
        }
        Throwable c2 = ((v0) obj).c();
        if (c2 == null) {
            throw new IllegalStateException(("Job is still new or active: " + this).toString());
        }
        String concat = getClass().getSimpleName().concat(" is cancelling");
        cancellationException = c2 instanceof CancellationException ? (CancellationException) c2 : null;
        if (cancellationException != null) {
            return cancellationException;
        }
        if (concat == null) {
            concat = E();
        }
        return new C3063q0(concat, c2, this);
    }

    public final Object f0(Object obj, Object obj2) {
        if (!(obj instanceof InterfaceC3053l0)) {
            return J.f42941d;
        }
        if (((obj instanceof C3031a0) || (obj instanceof AbstractC3066s0)) && !(obj instanceof r) && !(obj2 instanceof C3070w)) {
            InterfaceC3053l0 interfaceC3053l0 = (InterfaceC3053l0) obj;
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f43044a;
            Object c3055m0 = obj2 instanceof InterfaceC3053l0 ? new C3055m0((InterfaceC3053l0) obj2) : obj2;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, interfaceC3053l0, c3055m0)) {
                if (atomicReferenceFieldUpdater.get(this) != interfaceC3053l0) {
                    return J.f42943f;
                }
            }
            a0(obj2);
            G(interfaceC3053l0, obj2);
            return obj2;
        }
        InterfaceC3053l0 interfaceC3053l02 = (InterfaceC3053l0) obj;
        z0 N4 = N(interfaceC3053l02);
        if (N4 == null) {
            return J.f42943f;
        }
        v0 v0Var = interfaceC3053l02 instanceof v0 ? (v0) interfaceC3053l02 : null;
        if (v0Var == null) {
            v0Var = new v0(N4, null);
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        synchronized (v0Var) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = v0.f43038b;
            if (atomicIntegerFieldUpdater.get(v0Var) == 1) {
                return J.f42941d;
            }
            atomicIntegerFieldUpdater.set(v0Var, 1);
            if (v0Var != interfaceC3053l02) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f43044a;
                while (!atomicReferenceFieldUpdater2.compareAndSet(this, interfaceC3053l02, v0Var)) {
                    if (atomicReferenceFieldUpdater2.get(this) != interfaceC3053l02) {
                        return J.f42943f;
                    }
                }
            }
            boolean d7 = v0Var.d();
            C3070w c3070w = obj2 instanceof C3070w ? (C3070w) obj2 : null;
            if (c3070w != null) {
                v0Var.a(c3070w.f43043a);
            }
            Throwable c2 = d7 ? null : v0Var.c();
            objectRef.f50892a = c2;
            Unit unit = Unit.INSTANCE;
            if (c2 != null) {
                Y(N4, c2);
            }
            r X10 = X(N4);
            if (X10 != null && g0(v0Var, X10, obj2)) {
                return J.f42942e;
            }
            N4.c(new il.j(2), 2);
            r X11 = X(N4);
            return (X11 == null || !g0(v0Var, X11, obj2)) ? I(v0Var, obj2) : J.f42942e;
        }
    }

    @Override // Aj.k
    public final Object fold(Object obj, Function2 function2) {
        return function2.invoke(obj, this);
    }

    public final boolean g0(v0 v0Var, r rVar, Object obj) {
        while (rVar.f43025e.R(false, new u0(this, v0Var, rVar, obj)) == B0.f42927a) {
            rVar = X(rVar);
            if (rVar == null) {
                return false;
            }
        }
        return true;
    }

    @Override // Aj.k
    public final Aj.i get(Aj.j jVar) {
        return Rd.A0.u(this, jVar);
    }

    @Override // Aj.i
    public final Aj.j getKey() {
        return C3059o0.f43021a;
    }

    @Override // dl.InterfaceC3061p0
    public boolean i() {
        Object obj = f43044a.get(this);
        return (obj instanceof InterfaceC3053l0) && ((InterfaceC3053l0) obj).i();
    }

    @Override // dl.InterfaceC3061p0
    public final boolean isCancelled() {
        Object obj = f43044a.get(this);
        if (obj instanceof C3070w) {
            return true;
        }
        return (obj instanceof v0) && ((v0) obj).d();
    }

    @Override // dl.InterfaceC3061p0
    public final Y l(Function1 function1) {
        return R(true, new Z(1, function1));
    }

    @Override // Aj.k
    public final Aj.k minusKey(Aj.j jVar) {
        return Rd.A0.G(this, jVar);
    }

    @Override // dl.InterfaceC3061p0
    public final Object p(Continuation continuation) {
        Object obj;
        do {
            obj = f43044a.get(this);
            if (!(obj instanceof InterfaceC3053l0)) {
                J.m(continuation.getContext());
                return Unit.INSTANCE;
            }
        } while (d0(obj) < 0);
        C3056n c3056n = new C3056n(1, Bj.g.intercepted(continuation));
        c3056n.s();
        c3056n.v(new C3050k(1, J.t(this, new C3060p(c3056n, 1))));
        Object r5 = c3056n.r();
        if (r5 == Bj.h.getCOROUTINE_SUSPENDED()) {
            A2.k.Q(continuation);
        }
        if (r5 != Bj.h.getCOROUTINE_SUSPENDED()) {
            r5 = Unit.INSTANCE;
        }
        return r5 == Bj.h.getCOROUTINE_SUSPENDED() ? r5 : Unit.INSTANCE;
    }

    @Override // Aj.k
    public final Aj.k plus(Aj.k kVar) {
        return Rd.A0.L(this, kVar);
    }

    @Override // dl.InterfaceC3061p0
    public final boolean start() {
        int d02;
        do {
            d02 = d0(f43044a.get(this));
            if (d02 == 0) {
                return false;
            }
        } while (d02 != 1);
        return true;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(W() + '{' + e0(f43044a.get(this)) + '}');
        sb2.append('@');
        sb2.append(J.p(this));
        return sb2.toString();
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x007b, code lost:
    
        return r0;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v1, types: [dl.k0] */
    @Override // dl.InterfaceC3061p0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final dl.InterfaceC3062q u(dl.w0 r6) {
        /*
            r5 = this;
            dl.r r0 = new dl.r
            r0.<init>(r6)
            r0.f43027d = r5
        L7:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r6 = dl.w0.f43044a
            java.lang.Object r1 = r6.get(r5)
            boolean r2 = r1 instanceof dl.C3031a0
            if (r2 == 0) goto L38
            r2 = r1
            dl.a0 r2 = (dl.C3031a0) r2
            boolean r3 = r2.f42975a
            if (r3 == 0) goto L26
        L18:
            boolean r2 = r6.compareAndSet(r5, r1, r0)
            if (r2 == 0) goto L1f
            goto L7b
        L1f:
            java.lang.Object r2 = r6.get(r5)
            if (r2 == r1) goto L18
            goto L7
        L26:
            dl.z0 r1 = new dl.z0
            r1.<init>()
            if (r3 == 0) goto L2e
            goto L34
        L2e:
            dl.k0 r3 = new dl.k0
            r3.<init>(r1)
            r1 = r3
        L34:
            com.fingerprintjs.android.fpjs_pro.AbstractC1704b.m(r6, r5, r2, r1)
            goto L7
        L38:
            boolean r2 = r1 instanceof dl.InterfaceC3053l0
            dl.B0 r3 = dl.B0.f42927a
            r4 = 0
            if (r2 == 0) goto L7d
            r2 = r1
            dl.l0 r2 = (dl.InterfaceC3053l0) r2
            dl.z0 r2 = r2.b()
            if (r2 != 0) goto L4e
            dl.s0 r1 = (dl.AbstractC3066s0) r1
            r5.c0(r1)
            goto L7
        L4e:
            r1 = 7
            boolean r1 = r2.c(r0, r1)
            if (r1 == 0) goto L56
            goto L7b
        L56:
            r1 = 3
            boolean r1 = r2.c(r0, r1)
            java.lang.Object r6 = r6.get(r5)
            boolean r2 = r6 instanceof dl.v0
            if (r2 == 0) goto L6a
            dl.v0 r6 = (dl.v0) r6
            java.lang.Throwable r4 = r6.c()
            goto L76
        L6a:
            boolean r2 = r6 instanceof dl.C3070w
            if (r2 == 0) goto L71
            dl.w r6 = (dl.C3070w) r6
            goto L72
        L71:
            r6 = r4
        L72:
            if (r6 == 0) goto L76
            java.lang.Throwable r4 = r6.f43043a
        L76:
            r0.k(r4)
            if (r1 == 0) goto L7c
        L7b:
            return r0
        L7c:
            return r3
        L7d:
            java.lang.Object r6 = r6.get(r5)
            boolean r1 = r6 instanceof dl.C3070w
            if (r1 == 0) goto L88
            dl.w r6 = (dl.C3070w) r6
            goto L89
        L88:
            r6 = r4
        L89:
            if (r6 == 0) goto L8d
            java.lang.Throwable r4 = r6.f43043a
        L8d:
            r0.k(r4)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: dl.w0.u(dl.w0):dl.q");
    }

    public void y(Object obj) {
    }

    public void z(Object obj) {
        y(obj);
    }
}
