package dl;

import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class P0 extends il.r {

    /* renamed from: e, reason: collision with root package name */
    public final ThreadLocal f42962e;
    private volatile boolean threadLocalIsSet;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public P0(Aj.k r3, kotlin.coroutines.Continuation r4) {
        /*
            r2 = this;
            dl.Q0 r0 = dl.Q0.f42964a
            Aj.i r1 = r3.get(r0)
            if (r1 != 0) goto Ld
            Aj.k r0 = r3.plus(r0)
            goto Le
        Ld:
            r0 = r3
        Le:
            r2.<init>(r0, r4)
            java.lang.ThreadLocal r0 = new java.lang.ThreadLocal
            r0.<init>()
            r2.f42962e = r0
            Aj.k r4 = r4.getContext()
            Aj.f r0 = Aj.f.f839a
            Aj.i r4 = r4.get(r0)
            boolean r4 = r4 instanceof dl.AbstractC3026C
            if (r4 != 0) goto L31
            r4 = 0
            java.lang.Object r4 = il.h.l(r3, r4)
            il.h.e(r3, r4)
            r2.n0(r3, r4)
        L31:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: dl.P0.<init>(Aj.k, kotlin.coroutines.Continuation):void");
    }

    @Override // il.r
    public final void k0() {
        m0();
    }

    public final boolean l0() {
        boolean z5 = this.threadLocalIsSet && this.f42962e.get() == null;
        this.f42962e.remove();
        return !z5;
    }

    public final void m0() {
        if (this.threadLocalIsSet) {
            Pair pair = (Pair) this.f42962e.get();
            if (pair != null) {
                il.h.e((Aj.k) pair.f50799a, pair.f50800b);
            }
            this.f42962e.remove();
        }
    }

    public final void n0(Aj.k kVar, Object obj) {
        this.threadLocalIsSet = true;
        this.f42962e.set(new Pair(kVar, obj));
    }

    @Override // il.r, dl.w0
    public final void z(Object obj) {
        m0();
        Object a2 = AbstractC3072y.a(obj);
        Continuation continuation = this.f47251d;
        Aj.k context = continuation.getContext();
        Object l10 = il.h.l(context, null);
        P0 c2 = l10 != il.h.f47226c ? AbstractC3024A.c(continuation, context, l10) : null;
        try {
            continuation.resumeWith(a2);
            Unit unit = Unit.INSTANCE;
            if (c2 == null || c2.l0()) {
                il.h.e(context, l10);
            }
        } catch (Throwable th2) {
            if (c2 == null || c2.l0()) {
                il.h.e(context, l10);
            }
            throw th2;
        }
    }
}
