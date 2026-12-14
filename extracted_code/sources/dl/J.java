package dl;

import com.shakebugs.shake.internal.O2;
import java.util.Iterator;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import jl.AbstractC3995a;
import kl.C4061e;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public abstract class J {

    /* renamed from: a, reason: collision with root package name */
    public static final Od.w f42938a;

    /* renamed from: b, reason: collision with root package name */
    public static final Od.w f42939b;

    /* renamed from: c, reason: collision with root package name */
    public static final Od.w f42940c;

    /* renamed from: d, reason: collision with root package name */
    public static final Od.w f42941d;

    /* renamed from: e, reason: collision with root package name */
    public static final Od.w f42942e;

    /* renamed from: f, reason: collision with root package name */
    public static final Od.w f42943f;

    /* renamed from: g, reason: collision with root package name */
    public static final Od.w f42944g;

    /* renamed from: h, reason: collision with root package name */
    public static final Od.w f42945h;

    /* renamed from: i, reason: collision with root package name */
    public static final C3031a0 f42946i = new C3031a0(false);

    /* renamed from: j, reason: collision with root package name */
    public static final C3031a0 f42947j = new C3031a0(true);

    static {
        int i10 = 3;
        f42938a = new Od.w("RESUME_TOKEN", i10);
        f42939b = new Od.w("REMOVED_TASK", i10);
        f42940c = new Od.w("CLOSED_EMPTY", i10);
        f42941d = new Od.w("COMPLETING_ALREADY", i10);
        f42942e = new Od.w("COMPLETING_WAITING_CHILDREN", i10);
        f42943f = new Od.w("COMPLETING_RETRY", i10);
        f42944g = new Od.w("TOO_LATE_TO_CANCEL", i10);
        f42945h = new Od.w("SEALED", i10);
    }

    public static final String A(Continuation continuation) {
        Object m66constructorimpl;
        if (continuation instanceof il.g) {
            return ((il.g) continuation).toString();
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            m66constructorimpl = Result.m66constructorimpl(continuation + '@' + p(continuation));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            m66constructorimpl = Result.m66constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m69exceptionOrNullimpl(m66constructorimpl) != null) {
            m66constructorimpl = continuation.getClass().getName() + '@' + p(continuation);
        }
        return (String) m66constructorimpl;
    }

    public static final Object B(Object obj) {
        InterfaceC3053l0 interfaceC3053l0;
        C3055m0 c3055m0 = obj instanceof C3055m0 ? (C3055m0) obj : null;
        return (c3055m0 == null || (interfaceC3053l0 = c3055m0.f43012a) == null) ? obj : interfaceC3053l0;
    }

    public static final Object C(Aj.k kVar, Function2 function2, Continuation continuation) {
        Object B10;
        Aj.k context = continuation.getContext();
        Aj.k plus = !((Boolean) kVar.fold(Boolean.FALSE, new Aj.h(1))).booleanValue() ? context.plus(kVar) : AbstractC3024A.a(context, kVar, false);
        m(plus);
        if (plus == context) {
            il.r rVar = new il.r(plus, continuation);
            B10 = androidx.room.I.L1(rVar, true, rVar, function2);
        } else {
            Aj.f fVar = Aj.f.f839a;
            if (Intrinsics.areEqual(plus.get(fVar), context.get(fVar))) {
                P0 p02 = new P0(plus, continuation);
                Aj.k kVar2 = p02.f42974c;
                Object l10 = il.h.l(kVar2, null);
                try {
                    Object L12 = androidx.room.I.L1(p02, true, p02, function2);
                    il.h.e(kVar2, l10);
                    B10 = L12;
                } catch (Throwable th2) {
                    il.h.e(kVar2, l10);
                    throw th2;
                }
            } else {
                S s6 = new S(plus, continuation);
                AbstractC3995a.c(function2, s6, s6);
                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = S.f42965e;
                while (true) {
                    int i10 = atomicIntegerFieldUpdater.get(s6);
                    if (i10 != 0) {
                        if (i10 != 2) {
                            throw new IllegalStateException("Already suspended");
                        }
                        B10 = B(w0.f43044a.get(s6));
                        if (B10 instanceof C3070w) {
                            throw ((C3070w) B10).f43043a;
                        }
                    } else if (atomicIntegerFieldUpdater.compareAndSet(s6, 0, 1)) {
                        B10 = Bj.h.getCOROUTINE_SUSPENDED();
                        break;
                    }
                }
            }
        }
        Bj.h.getCOROUTINE_SUSPENDED();
        return B10;
    }

    public static final Object D(Cj.c cVar) {
        Object obj;
        Aj.k context = cVar.getContext();
        m(context);
        Continuation intercepted = Bj.g.intercepted(cVar);
        il.g gVar = intercepted instanceof il.g ? (il.g) intercepted : null;
        if (gVar == null) {
            obj = Unit.INSTANCE;
        } else {
            AbstractC3026C abstractC3026C = gVar.f47220d;
            if (il.h.h(abstractC3026C, context)) {
                gVar.f47222f = Unit.INSTANCE;
                gVar.f42968c = 1;
                abstractC3026C.q(context, gVar);
            } else {
                S0 s02 = new S0();
                Aj.k plus = context.plus(s02);
                Unit unit = Unit.INSTANCE;
                gVar.f47222f = unit;
                gVar.f42968c = 1;
                abstractC3026C.q(plus, gVar);
                if (s02.f42967a) {
                    AbstractC3043g0 a2 = I0.a();
                    kotlin.collections.m mVar = a2.f43002d;
                    if (!(mVar != null ? mVar.isEmpty() : true)) {
                        if (a2.f43000b >= 4294967296L) {
                            gVar.f47222f = unit;
                            gVar.f42968c = 1;
                            a2.X(gVar);
                            obj = Bj.h.getCOROUTINE_SUSPENDED();
                        } else {
                            a2.e0(true);
                            try {
                                gVar.run();
                                do {
                                } while (a2.i0());
                            } finally {
                                try {
                                } finally {
                                }
                            }
                        }
                    }
                    obj = Unit.INSTANCE;
                }
            }
            obj = Bj.h.getCOROUTINE_SUSPENDED();
        }
        Bj.h.getCOROUTINE_SUSPENDED();
        return obj == Bj.h.getCOROUTINE_SUSPENDED() ? obj : Unit.INSTANCE;
    }

    public static C3067t a() {
        C3067t c3067t = new C3067t(true);
        c3067t.Q(null);
        return c3067t;
    }

    public static final il.d b(Aj.k kVar) {
        if (kVar.get(C3059o0.f43021a) == null) {
            kVar = kVar.plus(c());
        }
        return new il.d(kVar);
    }

    public static C3064r0 c() {
        return new C3064r0(null);
    }

    public static G0 d() {
        return new G0(null);
    }

    public static N e(G g8, Aj.k kVar, Function2 function2, int i10) {
        H h6 = H.f42933b;
        if ((i10 & 1) != 0) {
            kVar = Aj.l.f841a;
        }
        H h10 = (i10 & 2) != 0 ? H.f42932a : h6;
        Aj.k b7 = AbstractC3024A.b(g8, kVar);
        N x0Var = h10 == h6 ? new x0(b7, function2) : new N(b7, true, true);
        x0Var.j0(h10, x0Var, function2);
        return x0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object f(Cj.c r4) {
        /*
            boolean r0 = r4 instanceof dl.P
            if (r0 == 0) goto L13
            r0 = r4
            dl.P r0 = (dl.P) r0
            int r1 = r0.f42961k
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f42961k = r1
            goto L18
        L13:
            dl.P r0 = new dl.P
            r0.<init>(r4)
        L18:
            java.lang.Object r4 = r0.f42960j
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.f42961k
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 == r3) goto L2d
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r0)
            throw r4
        L2d:
            kotlin.ResultKt.a(r4)
            goto L4c
        L31:
            kotlin.ResultKt.a(r4)
            r0.f42961k = r3
            dl.n r4 = new dl.n
            kotlin.coroutines.Continuation r0 = Bj.g.intercepted(r0)
            r4.<init>(r3, r0)
            r4.s()
            java.lang.Object r4 = r4.r()
            Bj.h.getCOROUTINE_SUSPENDED()
            if (r4 != r1) goto L4c
            return r1
        L4c:
            kotlin.g r4 = new kotlin.g
            r4.<init>()
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: dl.J.f(Cj.c):java.lang.Object");
    }

    public static final void g(Aj.k kVar, CancellationException cancellationException) {
        InterfaceC3061p0 interfaceC3061p0 = (InterfaceC3061p0) kVar.get(C3059o0.f43021a);
        if (interfaceC3061p0 != null) {
            interfaceC3061p0.b(cancellationException);
        }
    }

    public static final void h(G g8, CancellationException cancellationException) {
        InterfaceC3061p0 interfaceC3061p0 = (InterfaceC3061p0) g8.getCoroutineContext().get(C3059o0.f43021a);
        if (interfaceC3061p0 != null) {
            interfaceC3061p0.b(cancellationException);
        } else {
            throw new IllegalStateException(("Scope cannot be cancelled because it does not have a job: " + g8).toString());
        }
    }

    public static final Object i(InterfaceC3061p0 interfaceC3061p0, Cj.c cVar) {
        interfaceC3061p0.b(null);
        Object p10 = interfaceC3061p0.p(cVar);
        return p10 == Bj.h.getCOROUTINE_SUSPENDED() ? p10 : Unit.INSTANCE;
    }

    public static void j(Aj.k kVar) {
        InterfaceC3061p0 interfaceC3061p0 = (InterfaceC3061p0) kVar.get(C3059o0.f43021a);
        if (interfaceC3061p0 != null) {
            Iterator it = interfaceC3061p0.d().iterator();
            while (it.hasNext()) {
                ((InterfaceC3061p0) it.next()).b(null);
            }
        }
    }

    public static final Object k(Function2 function2, Continuation continuation) {
        il.r rVar = new il.r(continuation.getContext(), continuation);
        Object L12 = androidx.room.I.L1(rVar, true, rVar, function2);
        Bj.h.getCOROUTINE_SUSPENDED();
        return L12;
    }

    public static final Object l(long j10, Continuation continuation) {
        if (j10 <= 0) {
            return Unit.INSTANCE;
        }
        C3056n c3056n = new C3056n(1, Bj.g.intercepted(continuation));
        c3056n.s();
        if (j10 < Long.MAX_VALUE) {
            o(c3056n.f43017e).j(j10, c3056n);
        }
        Object r5 = c3056n.r();
        if (r5 == Bj.h.getCOROUTINE_SUSPENDED()) {
            A2.k.Q(continuation);
        }
        return r5 == Bj.h.getCOROUTINE_SUSPENDED() ? r5 : Unit.INSTANCE;
    }

    public static final void m(Aj.k kVar) {
        InterfaceC3061p0 interfaceC3061p0 = (InterfaceC3061p0) kVar.get(C3059o0.f43021a);
        if (interfaceC3061p0 != null && !interfaceC3061p0.i()) {
            throw interfaceC3061p0.f();
        }
    }

    public static final AbstractC3026C n(Executor executor) {
        AbstractC3026C abstractC3026C;
        V v10 = executor instanceof V ? (V) executor : null;
        return (v10 == null || (abstractC3026C = v10.f42969a) == null) ? new C3047i0(executor) : abstractC3026C;
    }

    public static final O o(Aj.k kVar) {
        Aj.i iVar = kVar.get(Aj.f.f839a);
        O o3 = iVar instanceof O ? (O) iVar : null;
        return o3 == null ? L.f42954a : o3;
    }

    public static final String p(Object obj) {
        return Integer.toHexString(System.identityHashCode(obj));
    }

    public static final InterfaceC3061p0 q(Aj.k kVar) {
        InterfaceC3061p0 interfaceC3061p0 = (InterfaceC3061p0) kVar.get(C3059o0.f43021a);
        if (interfaceC3061p0 != null) {
            return interfaceC3061p0;
        }
        throw new IllegalStateException(("Current context doesn't contain Job in it: " + kVar).toString());
    }

    public static final C3056n r(Continuation continuation) {
        C3056n c3056n;
        C3056n c3056n2;
        if (!(continuation instanceof il.g)) {
            return new C3056n(1, continuation);
        }
        il.g gVar = (il.g) continuation;
        Od.w wVar = il.h.f47225b;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = il.g.f47219h;
        loop0: while (true) {
            Object obj = atomicReferenceFieldUpdater.get(gVar);
            c3056n = null;
            if (obj == null) {
                atomicReferenceFieldUpdater.set(gVar, wVar);
                c3056n2 = null;
                break;
            }
            if (obj instanceof C3056n) {
                while (!atomicReferenceFieldUpdater.compareAndSet(gVar, obj, wVar)) {
                    if (atomicReferenceFieldUpdater.get(gVar) != obj) {
                        break;
                    }
                }
                c3056n2 = (C3056n) obj;
                break loop0;
            }
            if (obj != wVar && !(obj instanceof Throwable)) {
                throw new IllegalStateException(("Inconsistent state " + obj).toString());
            }
        }
        if (c3056n2 != null) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = C3056n.f43014g;
            Object obj2 = atomicReferenceFieldUpdater2.get(c3056n2);
            if (!(obj2 instanceof C3069v) || ((C3069v) obj2).f43036d == null) {
                C3056n.f43013f.set(c3056n2, 536870911);
                atomicReferenceFieldUpdater2.set(c3056n2, C3032b.f42976a);
                c3056n = c3056n2;
            } else {
                c3056n2.n();
            }
            if (c3056n != null) {
                return c3056n;
            }
        }
        return new C3056n(2, continuation);
    }

    public static final void s(Aj.k kVar, Throwable th2) {
        if (th2 instanceof Q) {
            th2 = ((Q) th2).f42963a;
        }
        try {
            InterfaceC3028E interfaceC3028E = (InterfaceC3028E) kVar.get(C3027D.f42929a);
            if (interfaceC3028E != null) {
                interfaceC3028E.handleException(kVar, th2);
            } else {
                Cm.l.B(kVar, th2);
            }
        } catch (Throwable th3) {
            if (th2 != th3) {
                RuntimeException runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th3);
                kotlin.jvm.internal.k.i(runtimeException, th2);
                th2 = runtimeException;
            }
            Cm.l.B(kVar, th2);
        }
    }

    public static Y t(InterfaceC3061p0 interfaceC3061p0, AbstractC3066s0 abstractC3066s0) {
        return interfaceC3061p0 instanceof w0 ? ((w0) interfaceC3061p0).R(true, abstractC3066s0) : interfaceC3061p0.e(abstractC3066s0.j(), true, new O2(abstractC3066s0));
    }

    public static final boolean u(Aj.k kVar) {
        InterfaceC3061p0 interfaceC3061p0 = (InterfaceC3061p0) kVar.get(C3059o0.f43021a);
        if (interfaceC3061p0 != null) {
            return interfaceC3061p0.i();
        }
        return true;
    }

    public static final boolean v(G g8) {
        InterfaceC3061p0 interfaceC3061p0 = (InterfaceC3061p0) g8.getCoroutineContext().get(C3059o0.f43021a);
        if (interfaceC3061p0 != null) {
            return interfaceC3061p0.i();
        }
        return true;
    }

    public static final E0 w(G g8, Aj.k kVar, H h6, Function2 function2) {
        Aj.k b7 = AbstractC3024A.b(g8, kVar);
        h6.getClass();
        E0 y0Var = h6 == H.f42933b ? new y0(b7, function2) : new E0(b7, true, true);
        y0Var.j0(h6, y0Var, function2);
        return y0Var;
    }

    public static /* synthetic */ E0 x(G g8, Aj.k kVar, H h6, Function2 function2, int i10) {
        if ((i10 & 1) != 0) {
            kVar = Aj.l.f841a;
        }
        if ((i10 & 2) != 0) {
            h6 = H.f42932a;
        }
        return w(g8, kVar, h6, function2);
    }

    public static final Object y(Aj.k kVar, Function2 function2) {
        AbstractC3043g0 abstractC3043g0;
        Aj.k a2;
        long g02;
        Thread currentThread = Thread.currentThread();
        Aj.j jVar = Aj.f.f839a;
        Aj.g gVar = (Aj.g) kVar.get(jVar);
        Aj.l lVar = Aj.l.f841a;
        if (gVar == null) {
            abstractC3043g0 = I0.a();
            a2 = AbstractC3024A.a(lVar, kVar.plus(abstractC3043g0), true);
            C4061e c4061e = W.f42970a;
            if (a2 != c4061e && a2.get(jVar) == null) {
                a2 = a2.plus(c4061e);
            }
        } else {
            if (gVar instanceof AbstractC3043g0) {
            }
            abstractC3043g0 = (AbstractC3043g0) I0.f42937a.get();
            a2 = AbstractC3024A.a(lVar, kVar, true);
            C4061e c4061e2 = W.f42970a;
            if (a2 != c4061e2 && a2.get(jVar) == null) {
                a2 = a2.plus(c4061e2);
            }
        }
        C3044h c3044h = new C3044h(a2, currentThread, abstractC3043g0);
        c3044h.j0(H.f42932a, c3044h, function2);
        AbstractC3043g0 abstractC3043g02 = c3044h.f43004e;
        if (abstractC3043g02 != null) {
            int i10 = AbstractC3043g0.f42999e;
            abstractC3043g02.e0(false);
        }
        while (true) {
            if (abstractC3043g02 != null) {
                try {
                    g02 = abstractC3043g02.g0();
                } catch (Throwable th2) {
                    if (abstractC3043g02 != null) {
                        int i11 = AbstractC3043g0.f42999e;
                        abstractC3043g02.T(false);
                    }
                    throw th2;
                }
            } else {
                g02 = Long.MAX_VALUE;
            }
            if (c3044h.S()) {
                break;
            }
            LockSupport.parkNanos(c3044h, g02);
            if (Thread.interrupted()) {
                c3044h.B(new InterruptedException());
            }
        }
        if (abstractC3043g02 != null) {
            int i12 = AbstractC3043g0.f42999e;
            abstractC3043g02.T(false);
        }
        Object B10 = B(w0.f43044a.get(c3044h));
        C3070w c3070w = B10 instanceof C3070w ? (C3070w) B10 : null;
        if (c3070w == null) {
            return B10;
        }
        throw c3070w.f43043a;
    }
}
