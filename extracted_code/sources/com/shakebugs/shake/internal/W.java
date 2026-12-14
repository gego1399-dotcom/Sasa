package com.shakebugs.shake.internal;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* loaded from: classes4.dex */
public final class W extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public int f40248j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ g8 f40249k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ boolean f40250l;
    public final /* synthetic */ boolean m;
    public final /* synthetic */ boolean n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public W(g8 g8Var, boolean z5, boolean z6, boolean z10, Continuation continuation) {
        super(2, continuation);
        this.f40249k = g8Var;
        this.f40250l = z5;
        this.m = z6;
        this.n = z10;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new W(this.f40249k, this.f40250l, this.m, this.n, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((W) create((dl.G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0097, code lost:
    
        if (dl.J.C(r0, r1, r13) == r9) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0099, code lost:
    
        return r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0069, code lost:
    
        if (r0 == r9) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0050, code lost:
    
        if (dl.J.C(r0, r3, r13) == r9) goto L24;
     */
    @Override // Cj.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            r13 = this;
            java.lang.Object r9 = Bj.h.getCOROUTINE_SUSPENDED()
            int r0 = r13.f40248j
            r10 = 3
            r1 = 2
            r2 = 1
            r11 = 0
            com.shakebugs.shake.internal.g8 r12 = r13.f40249k
            if (r0 == 0) goto L2a
            if (r0 == r2) goto L26
            if (r0 == r1) goto L21
            if (r0 != r10) goto L19
            kotlin.ResultKt.a(r14)
            goto L9a
        L19:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L21:
            kotlin.ResultKt.a(r14)
            r0 = r14
            goto L6c
        L26:
            kotlin.ResultKt.a(r14)
            goto L53
        L2a:
            kotlin.ResultKt.a(r14)
            com.shakebugs.shake.internal.e6 r0 = com.shakebugs.shake.internal.g8.c(r12)
            com.shakebugs.shake.internal.AbstractC2797u1.a(r0, r11, r2, r11)
            com.shakebugs.shake.internal.w1 r0 = com.shakebugs.shake.internal.g8.a(r12)
            boolean r0 = r0.r()
            if (r0 != 0) goto L41
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L41:
            kl.e r0 = dl.W.f42970a
            el.c r0 = il.o.f47249a
            com.shakebugs.shake.internal.U r3 = new com.shakebugs.shake.internal.U
            r3.<init>(r12, r11, r10)
            r13.f40248j = r2
            java.lang.Object r0 = dl.J.C(r0, r3, r13)
            if (r0 != r9) goto L53
            goto L99
        L53:
            com.shakebugs.shake.internal.f8 r0 = com.shakebugs.shake.internal.g8.d(r12)
            r13.f40248j = r1
            r7 = 24
            r8 = 0
            boolean r1 = r13.f40250l
            boolean r2 = r13.m
            boolean r3 = r13.n
            r4 = 0
            r5 = 0
            r6 = r13
            java.lang.Object r0 = com.shakebugs.shake.internal.f8.a(r0, r1, r2, r3, r4, r5, r6, r7, r8)
            if (r0 != r9) goto L6c
            goto L99
        L6c:
            com.shakebugs.shake.internal.z7 r0 = (com.shakebugs.shake.internal.z7) r0
            com.shakebugs.shake.internal.z7 r1 = com.shakebugs.shake.internal.g8.b(r12)
            java.lang.String r2 = r0.d()
            r1.b(r2)
            java.lang.String r2 = r0.b()
            r1.a(r2)
            com.shakebugs.shake.internal.domain.models.ShakeReport r0 = r0.c()
            r1.a(r0)
            kl.e r0 = dl.W.f42970a
            el.c r0 = il.o.f47249a
            com.shakebugs.shake.internal.U r1 = new com.shakebugs.shake.internal.U
            r2 = 4
            r1.<init>(r12, r11, r2)
            r13.f40248j = r10
            java.lang.Object r0 = dl.J.C(r0, r1, r13)
            if (r0 != r9) goto L9a
        L99:
            return r9
        L9a:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.shakebugs.shake.internal.W.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
