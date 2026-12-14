package hl;

import dl.J;
import gl.InterfaceC3448j;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class w extends Cj.c implements InterfaceC3448j {

    /* renamed from: j, reason: collision with root package name */
    public final InterfaceC3448j f46480j;

    /* renamed from: k, reason: collision with root package name */
    public final Aj.k f46481k;

    /* renamed from: l, reason: collision with root package name */
    public final int f46482l;
    public Aj.k m;
    public Continuation n;

    public w(InterfaceC3448j interfaceC3448j, Aj.k kVar) {
        super(Aj.l.f841a, u.f46478a);
        this.f46480j = interfaceC3448j;
        this.f46481k = kVar;
        this.f46482l = ((Number) kVar.fold(0, new Aj.h(4))).intValue();
    }

    public final Object d(Continuation continuation, Object obj) {
        Aj.k context = continuation.getContext();
        J.m(context);
        Aj.k kVar = this.m;
        if (kVar != context) {
            if (kVar instanceof r) {
                throw new IllegalStateException(kotlin.text.l.Y0("\n            Flow exception transparency is violated:\n                Previous 'emit' call has thrown exception " + ((r) kVar).f46477b + ", but then emission attempt of value '" + obj + "' has been detected.\n                Emissions from 'catch' blocks are prohibited in order to avoid unspecified behaviour, 'Flow.catch' operator can be used instead.\n                For a more detailed explanation, please refer to Flow documentation.\n            ").toString());
            }
            if (((Number) context.fold(0, new Function2() { // from class: hl.z
                /* JADX WARN: Code restructure failed: missing block: B:26:0x0032, code lost:
                
                    if (r1 == null) goto L17;
                 */
                @Override // kotlin.jvm.functions.Function2
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object invoke(java.lang.Object r4, java.lang.Object r5) {
                    /*
                        r3 = this;
                        java.lang.Integer r4 = (java.lang.Integer) r4
                        int r4 = r4.intValue()
                        Aj.i r5 = (Aj.i) r5
                        Aj.j r0 = r5.getKey()
                        hl.w r1 = hl.w.this
                        Aj.k r1 = r1.f46481k
                        Aj.i r1 = r1.get(r0)
                        dl.o0 r2 = dl.C3059o0.f43021a
                        if (r0 == r2) goto L20
                        if (r5 == r1) goto L1d
                        r4 = -2147483648(0xffffffff80000000, float:-0.0)
                        goto L34
                    L1d:
                        int r4 = r4 + 1
                        goto L34
                    L20:
                        dl.p0 r1 = (dl.InterfaceC3061p0) r1
                        dl.p0 r5 = (dl.InterfaceC3061p0) r5
                    L24:
                        r0 = 0
                        if (r5 != 0) goto L29
                        r5 = r0
                        goto L30
                    L29:
                        if (r5 != r1) goto L2c
                        goto L30
                    L2c:
                        boolean r2 = r5 instanceof il.r
                        if (r2 != 0) goto L5e
                    L30:
                        if (r5 != r1) goto L39
                        if (r1 != 0) goto L1d
                    L34:
                        java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
                        return r4
                    L39:
                        java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                        java.lang.StringBuilder r0 = new java.lang.StringBuilder
                        java.lang.String r2 = "Flow invariant is violated:\n\t\tEmission from another coroutine is detected.\n\t\tChild of "
                        r0.<init>(r2)
                        r0.append(r5)
                        java.lang.String r5 = ", expected child of "
                        r0.append(r5)
                        r0.append(r1)
                        java.lang.String r5 = ".\n\t\tFlowCollector is not thread-safe and concurrent emissions are prohibited.\n\t\tTo mitigate this restriction please use 'channelFlow' builder instead of 'flow'"
                        r0.append(r5)
                        java.lang.String r5 = r0.toString()
                        java.lang.String r5 = r5.toString()
                        r4.<init>(r5)
                        throw r4
                    L5e:
                        il.r r5 = (il.r) r5
                        java.util.concurrent.atomic.AtomicReferenceFieldUpdater r2 = dl.w0.f43045b
                        java.lang.Object r5 = r2.get(r5)
                        dl.q r5 = (dl.InterfaceC3062q) r5
                        if (r5 == 0) goto L6f
                        dl.p0 r5 = r5.getParent()
                        goto L24
                    L6f:
                        r5 = r0
                        goto L24
                    */
                    throw new UnsupportedOperationException("Method not decompiled: hl.z.invoke(java.lang.Object, java.lang.Object):java.lang.Object");
                }
            })).intValue() != this.f46482l) {
                throw new IllegalStateException(("Flow invariant is violated:\n\t\tFlow was collected in " + this.f46481k + ",\n\t\tbut emission happened in " + context + ".\n\t\tPlease refer to 'flow' documentation or use 'flowOn' instead").toString());
            }
            this.m = context;
        }
        this.n = continuation;
        Kj.n nVar = y.f46484a;
        InterfaceC3448j interfaceC3448j = this.f46480j;
        Intrinsics.b(interfaceC3448j, "null cannot be cast to non-null type kotlinx.coroutines.flow.FlowCollector<kotlin.Any?>");
        Object invoke = nVar.invoke(interfaceC3448j, obj, this);
        if (!Intrinsics.areEqual(invoke, Bj.h.getCOROUTINE_SUSPENDED())) {
            this.n = null;
        }
        return invoke;
    }

    @Override // gl.InterfaceC3448j
    public final Object emit(Object obj, Continuation continuation) {
        try {
            Object d7 = d(continuation, obj);
            Bj.h.getCOROUTINE_SUSPENDED();
            return d7 == Bj.h.getCOROUTINE_SUSPENDED() ? d7 : Unit.INSTANCE;
        } catch (Throwable th2) {
            this.m = new r(continuation.getContext(), th2);
            throw th2;
        }
    }

    @Override // Cj.a, Cj.d
    public final Cj.d getCallerFrame() {
        Continuation continuation = this.n;
        if (continuation instanceof Cj.d) {
            return (Cj.d) continuation;
        }
        return null;
    }

    @Override // Cj.c, kotlin.coroutines.Continuation
    public final Aj.k getContext() {
        Aj.k kVar = this.m;
        return kVar == null ? Aj.l.f841a : kVar;
    }

    @Override // Cj.a
    public final StackTraceElement getStackTraceElement() {
        return null;
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Throwable m69exceptionOrNullimpl = Result.m69exceptionOrNullimpl(obj);
        if (m69exceptionOrNullimpl != null) {
            this.m = new r(getContext(), m69exceptionOrNullimpl);
        }
        Continuation continuation = this.n;
        if (continuation != null) {
            continuation.resumeWith(obj);
        }
        return Bj.h.getCOROUTINE_SUSPENDED();
    }
}
