package com.shakebugs.shake.internal;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* loaded from: classes4.dex */
public final class A2 extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public int f40037j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ u4 f40038k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ String f40039l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public A2(u4 u4Var, String str, Continuation continuation) {
        super(2, continuation);
        this.f40038k = u4Var;
        this.f40039l = str;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new A2(this.f40038k, this.f40039l, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((A2) create((dl.G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x005f, code lost:
    
        if (dl.J.C(r1, r5, r8) == r0) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0073, code lost:
    
        if (dl.J.C(r9, r1, r8) != r0) goto L27;
     */
    @Override // Cj.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.Object r0 = Bj.h.getCOROUTINE_SUSPENDED()
            int r1 = r8.f40037j
            r2 = 0
            r3 = 3
            r4 = 2
            r5 = 1
            com.shakebugs.shake.internal.u4 r6 = r8.f40038k
            if (r1 == 0) goto L28
            if (r1 == r5) goto L24
            if (r1 == r4) goto L20
            if (r1 != r3) goto L18
            kotlin.ResultKt.a(r9)
            goto L76
        L18:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L20:
            kotlin.ResultKt.a(r9)     // Catch: java.lang.Exception -> L62
            goto L76
        L24:
            kotlin.ResultKt.a(r9)     // Catch: java.lang.Exception -> L62
            goto L4c
        L28:
            kotlin.ResultKt.a(r9)
            com.shakebugs.shake.internal.s8 r9 = com.shakebugs.shake.internal.u4.e(r6)     // Catch: java.lang.Exception -> L62
            if (r9 != 0) goto L34
            kotlin.Unit r9 = kotlin.Unit.INSTANCE     // Catch: java.lang.Exception -> L62
            return r9
        L34:
            com.shakebugs.shake.internal.s8$a r9 = new com.shakebugs.shake.internal.s8$a     // Catch: java.lang.Exception -> L62
            com.shakebugs.shake.internal.domain.models.ShakeReport r1 = com.shakebugs.shake.internal.u4.d(r6)     // Catch: java.lang.Exception -> L62
            java.lang.String r7 = r8.f40039l     // Catch: java.lang.Exception -> L62
            r9.<init>(r1, r7)     // Catch: java.lang.Exception -> L62
            com.shakebugs.shake.internal.s8 r1 = com.shakebugs.shake.internal.u4.e(r6)     // Catch: java.lang.Exception -> L62
            r8.f40037j = r5     // Catch: java.lang.Exception -> L62
            java.lang.Object r9 = r1.a(r9, r8)     // Catch: java.lang.Exception -> L62
            if (r9 != r0) goto L4c
            goto L75
        L4c:
            java.lang.String r9 = (java.lang.String) r9     // Catch: java.lang.Exception -> L62
            kl.e r1 = dl.W.f42970a     // Catch: java.lang.Exception -> L62
            el.c r1 = il.o.f47249a     // Catch: java.lang.Exception -> L62
            Qg.g r5 = new Qg.g     // Catch: java.lang.Exception -> L62
            r7 = 15
            r5.<init>(r6, r9, r2, r7)     // Catch: java.lang.Exception -> L62
            r8.f40037j = r4     // Catch: java.lang.Exception -> L62
            java.lang.Object r9 = dl.J.C(r1, r5, r8)     // Catch: java.lang.Exception -> L62
            if (r9 != r0) goto L76
            goto L75
        L62:
            kl.e r9 = dl.W.f42970a
            el.c r9 = il.o.f47249a
            S7.f r1 = new S7.f
            r4 = 10
            r1.<init>(r6, r2, r4)
            r8.f40037j = r3
            java.lang.Object r9 = dl.J.C(r9, r1, r8)
            if (r9 != r0) goto L76
        L75:
            return r0
        L76:
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.shakebugs.shake.internal.A2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
