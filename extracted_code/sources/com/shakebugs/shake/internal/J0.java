package com.shakebugs.shake.internal;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* loaded from: classes4.dex */
public final class J0 extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public int f40115j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ C2749i0 f40116k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public J0(C2749i0 c2749i0, Continuation continuation) {
        super(2, continuation);
        this.f40116k = c2749i0;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new J0(this.f40116k, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((J0) create((dl.G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x004b, code lost:
    
        if (r6.collect(r1, r5) == r0) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x004d, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0038, code lost:
    
        if (r6 == r0) goto L19;
     */
    @Override // Cj.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            java.lang.Object r0 = Bj.h.getCOROUTINE_SUSPENDED()
            int r1 = r5.f40115j
            r2 = 2
            r3 = 1
            com.shakebugs.shake.internal.i0 r4 = r5.f40116k
            if (r1 == 0) goto L20
            if (r1 == r3) goto L1c
            if (r1 != r2) goto L14
            kotlin.ResultKt.a(r6)
            goto L4e
        L14:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L1c:
            kotlin.ResultKt.a(r6)
            goto L3b
        L20:
            kotlin.ResultKt.a(r6)
            com.shakebugs.shake.internal.i5$a r6 = new com.shakebugs.shake.internal.i5$a
            java.lang.String r1 = com.shakebugs.shake.internal.C2749i0.k(r4)
            r6.<init>(r1)
            com.shakebugs.shake.internal.i5 r1 = com.shakebugs.shake.internal.C2749i0.g(r4)
            if (r1 == 0) goto L4e
            r5.f40115j = r3
            java.lang.Object r6 = r1.a(r6, r5)
            if (r6 != r0) goto L3b
            goto L4d
        L3b:
            gl.i r6 = (gl.InterfaceC3447i) r6
            if (r6 == 0) goto L4e
            com.shakebugs.shake.internal.H0 r1 = new com.shakebugs.shake.internal.H0
            r3 = 2
            r1.<init>(r4, r3)
            r5.f40115j = r2
            java.lang.Object r6 = r6.collect(r1, r5)
            if (r6 != r0) goto L4e
        L4d:
            return r0
        L4e:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.shakebugs.shake.internal.J0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
