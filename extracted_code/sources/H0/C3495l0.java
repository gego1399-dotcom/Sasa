package h0;

/* renamed from: h0.l0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3495l0 implements InterfaceC3475b0, dl.G {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC3475b0 f45840a;

    /* renamed from: b, reason: collision with root package name */
    public final Aj.k f45841b;

    public C3495l0(InterfaceC3475b0 interfaceC3475b0, Aj.k kVar) {
        this.f45840a = interfaceC3475b0;
        this.f45841b = kVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(U.l r5, Cj.c r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof h0.C3493k0
            if (r0 == 0) goto L13
            r0 = r6
            h0.k0 r0 = (h0.C3493k0) r0
            int r1 = r0.m
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.m = r1
            goto L18
        L13:
            h0.k0 r0 = new h0.k0
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.f45834k
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.m
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 == r3) goto L2d
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L2d:
            U.l r5 = r0.f45833j
            kotlin.ResultKt.a(r6)     // Catch: java.lang.Throwable -> L33
            goto L52
        L33:
            r6 = move-exception
            goto L58
        L35:
            kotlin.ResultKt.a(r6)
            r0.f45833j = r5     // Catch: java.lang.Throwable -> L33
            r0.m = r3     // Catch: java.lang.Throwable -> L33
            dl.n r6 = new dl.n     // Catch: java.lang.Throwable -> L33
            kotlin.coroutines.Continuation r0 = Bj.g.intercepted(r0)     // Catch: java.lang.Throwable -> L33
            r6.<init>(r3, r0)     // Catch: java.lang.Throwable -> L33
            r6.s()     // Catch: java.lang.Throwable -> L33
            java.lang.Object r6 = r6.r()     // Catch: java.lang.Throwable -> L33
            Bj.h.getCOROUTINE_SUSPENDED()     // Catch: java.lang.Throwable -> L33
            if (r6 != r1) goto L52
            return r1
        L52:
            kotlin.g r6 = new kotlin.g     // Catch: java.lang.Throwable -> L33
            r6.<init>()     // Catch: java.lang.Throwable -> L33
            throw r6     // Catch: java.lang.Throwable -> L33
        L58:
            r5.invoke()
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: h0.C3495l0.c(U.l, Cj.c):java.lang.Object");
    }

    @Override // dl.G
    public final Aj.k getCoroutineContext() {
        return this.f45841b;
    }

    @Override // h0.O0
    public final Object getValue() {
        return this.f45840a.getValue();
    }

    @Override // h0.InterfaceC3475b0
    public final void setValue(Object obj) {
        this.f45840a.setValue(obj);
    }
}
