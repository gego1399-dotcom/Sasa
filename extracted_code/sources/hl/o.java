package hl;

import gl.InterfaceC3448j;

/* loaded from: classes.dex */
public final class o implements InterfaceC3448j {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ fl.i f46463a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f46464b;

    public o(fl.i iVar, int i10) {
        this.f46463a = iVar;
        this.f46464b = i10;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0053, code lost:
    
        if (dl.J.D(r0) != r1) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0055, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x004a, code lost:
    
        if (r5.f46463a.t(r7, r0) == r1) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    @Override // gl.InterfaceC3448j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object emit(java.lang.Object r6, kotlin.coroutines.Continuation r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof hl.n
            if (r0 == 0) goto L13
            r0 = r7
            hl.n r0 = (hl.n) r0
            int r1 = r0.f46462l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f46462l = r1
            goto L18
        L13:
            hl.n r0 = new hl.n
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.f46460j
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.f46462l
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L38
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            kotlin.ResultKt.a(r7)
            goto L56
        L2c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L34:
            kotlin.ResultKt.a(r7)
            goto L4d
        L38:
            kotlin.ResultKt.a(r7)
            kotlin.collections.v r7 = new kotlin.collections.v
            int r2 = r5.f46464b
            r7.<init>(r2, r6)
            r0.f46462l = r4
            fl.i r6 = r5.f46463a
            java.lang.Object r6 = r6.t(r7, r0)
            if (r6 != r1) goto L4d
            goto L55
        L4d:
            r0.f46462l = r3
            java.lang.Object r6 = dl.J.D(r0)
            if (r6 != r1) goto L56
        L55:
            return r1
        L56:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: hl.o.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
