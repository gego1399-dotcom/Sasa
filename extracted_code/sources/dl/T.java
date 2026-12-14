package dl;

import java.util.concurrent.CancellationException;
import kl.AbstractRunnableC4065i;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public abstract class T extends AbstractRunnableC4065i {

    /* renamed from: c, reason: collision with root package name */
    public int f42968c;

    public T(int i10) {
        super(0L, false);
        this.f42968c = i10;
    }

    public void c(CancellationException cancellationException) {
    }

    public abstract Continuation d();

    public Throwable e(Object obj) {
        C3070w c3070w = obj instanceof C3070w ? (C3070w) obj : null;
        if (c3070w != null) {
            return c3070w.f43043a;
        }
        return null;
    }

    public Object f(Object obj) {
        return obj;
    }

    public final void g(Throwable th2) {
        J.s(d().getContext(), new I("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", th2));
    }

    public abstract Object h();

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0042, code lost:
    
        r4 = (dl.InterfaceC3061p0) r5.get(dl.C3059o0.f43021a);
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() {
        /*
            r11 = this;
            kotlin.coroutines.Continuation r0 = r11.d()     // Catch: java.lang.Throwable -> L21 dl.Q -> L24
            java.lang.String r1 = "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTask>"
            kotlin.jvm.internal.Intrinsics.b(r0, r1)     // Catch: java.lang.Throwable -> L21 dl.Q -> L24
            il.g r0 = (il.g) r0     // Catch: java.lang.Throwable -> L21 dl.Q -> L24
            Cj.c r1 = r0.f47221e     // Catch: java.lang.Throwable -> L21 dl.Q -> L24
            java.lang.Object r0 = r0.f47223g     // Catch: java.lang.Throwable -> L21 dl.Q -> L24
            Aj.k r2 = r1.getContext()     // Catch: java.lang.Throwable -> L21 dl.Q -> L24
            java.lang.Object r0 = il.h.l(r2, r0)     // Catch: java.lang.Throwable -> L21 dl.Q -> L24
            Od.w r3 = il.h.f47226c     // Catch: java.lang.Throwable -> L21 dl.Q -> L24
            r4 = 0
            if (r0 == r3) goto L27
            dl.P0 r3 = dl.AbstractC3024A.c(r1, r2, r0)     // Catch: java.lang.Throwable -> L21 dl.Q -> L24
            goto L28
        L21:
            r0 = move-exception
            goto La1
        L24:
            r0 = move-exception
            goto La5
        L27:
            r3 = r4
        L28:
            Aj.k r5 = r1.getContext()     // Catch: java.lang.Throwable -> L4b
            java.lang.Object r6 = r11.h()     // Catch: java.lang.Throwable -> L4b
            java.lang.Throwable r7 = r11.e(r6)     // Catch: java.lang.Throwable -> L4b
            if (r7 != 0) goto L4d
            int r8 = r11.f42968c     // Catch: java.lang.Throwable -> L4b
            r9 = 1
            if (r8 == r9) goto L40
            r10 = 2
            if (r8 != r10) goto L3f
            goto L40
        L3f:
            r9 = 0
        L40:
            if (r9 == 0) goto L4d
            dl.o0 r4 = dl.C3059o0.f43021a     // Catch: java.lang.Throwable -> L4b
            Aj.i r4 = r5.get(r4)     // Catch: java.lang.Throwable -> L4b
            dl.p0 r4 = (dl.InterfaceC3061p0) r4     // Catch: java.lang.Throwable -> L4b
            goto L4d
        L4b:
            r1 = move-exception
            goto L95
        L4d:
            if (r4 == 0) goto L6a
            boolean r5 = r4.i()     // Catch: java.lang.Throwable -> L4b
            if (r5 != 0) goto L6a
            java.util.concurrent.CancellationException r4 = r4.f()     // Catch: java.lang.Throwable -> L4b
            r11.c(r4)     // Catch: java.lang.Throwable -> L4b
            kotlin.Result$Companion r5 = kotlin.Result.INSTANCE     // Catch: java.lang.Throwable -> L4b
            java.lang.Object r4 = kotlin.ResultKt.createFailure(r4)     // Catch: java.lang.Throwable -> L4b
            java.lang.Object r4 = kotlin.Result.m66constructorimpl(r4)     // Catch: java.lang.Throwable -> L4b
            r1.resumeWith(r4)     // Catch: java.lang.Throwable -> L4b
            goto L87
        L6a:
            if (r7 == 0) goto L7a
            kotlin.Result$Companion r4 = kotlin.Result.INSTANCE     // Catch: java.lang.Throwable -> L4b
            java.lang.Object r4 = kotlin.ResultKt.createFailure(r7)     // Catch: java.lang.Throwable -> L4b
            java.lang.Object r4 = kotlin.Result.m66constructorimpl(r4)     // Catch: java.lang.Throwable -> L4b
            r1.resumeWith(r4)     // Catch: java.lang.Throwable -> L4b
            goto L87
        L7a:
            kotlin.Result$Companion r4 = kotlin.Result.INSTANCE     // Catch: java.lang.Throwable -> L4b
            java.lang.Object r4 = r11.f(r6)     // Catch: java.lang.Throwable -> L4b
            java.lang.Object r4 = kotlin.Result.m66constructorimpl(r4)     // Catch: java.lang.Throwable -> L4b
            r1.resumeWith(r4)     // Catch: java.lang.Throwable -> L4b
        L87:
            kotlin.Unit r1 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L4b
            if (r3 == 0) goto L91
            boolean r1 = r3.l0()     // Catch: java.lang.Throwable -> L21 dl.Q -> L24
            if (r1 == 0) goto Lb2
        L91:
            il.h.e(r2, r0)     // Catch: java.lang.Throwable -> L21 dl.Q -> L24
            return
        L95:
            if (r3 == 0) goto L9d
            boolean r3 = r3.l0()     // Catch: java.lang.Throwable -> L21 dl.Q -> L24
            if (r3 == 0) goto La0
        L9d:
            il.h.e(r2, r0)     // Catch: java.lang.Throwable -> L21 dl.Q -> L24
        La0:
            throw r1     // Catch: java.lang.Throwable -> L21 dl.Q -> L24
        La1:
            r11.g(r0)
            goto Lb2
        La5:
            kotlin.coroutines.Continuation r1 = r11.d()
            Aj.k r1 = r1.getContext()
            java.lang.Throwable r0 = r0.f42963a
            dl.J.s(r1, r0)
        Lb2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: dl.T.run():void");
    }
}
