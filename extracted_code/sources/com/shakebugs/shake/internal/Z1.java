package com.shakebugs.shake.internal;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* loaded from: classes4.dex */
public final class Z1 extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f40269j;

    /* renamed from: k, reason: collision with root package name */
    public int f40270k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ u4 f40271l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ Z1(u4 u4Var, Continuation continuation, int i10) {
        super(2, continuation);
        this.f40269j = i10;
        this.f40271l = u4Var;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f40269j) {
            case 0:
                return new Z1(this.f40271l, continuation, 0);
            default:
                return new Z1(this.f40271l, continuation, 1);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        dl.G g8 = (dl.G) obj;
        Continuation continuation = (Continuation) obj2;
        switch (this.f40269j) {
        }
        return ((Z1) create(g8, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0079  */
    @Override // Cj.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            int r0 = r5.f40269j
            switch(r0) {
                case 0: goto L42;
                default: goto L5;
            }
        L5:
            java.lang.Object r0 = Bj.h.getCOROUTINE_SUSPENDED()
            int r1 = r5.f40270k
            r2 = 1
            if (r1 == 0) goto L1c
            if (r1 != r2) goto L14
            kotlin.ResultKt.a(r6)
            goto L3f
        L14:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L1c:
            kotlin.ResultKt.a(r6)
            com.shakebugs.shake.internal.u4 r6 = r5.f40271l
            com.shakebugs.shake.internal.k5 r1 = com.shakebugs.shake.internal.u4.c(r6)
            if (r1 == 0) goto L3f
            r3 = 0
            java.lang.Object r1 = com.shakebugs.shake.internal.AbstractC2797u1.a(r1, r3, r2, r3)
            gl.i r1 = (gl.InterfaceC3447i) r1
            if (r1 == 0) goto L3f
            com.shakebugs.shake.internal.Y1 r3 = new com.shakebugs.shake.internal.Y1
            r4 = 1
            r3.<init>(r6, r4)
            r5.f40270k = r2
            java.lang.Object r6 = r1.collect(r3, r5)
            if (r6 != r0) goto L3f
            goto L41
        L3f:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
        L41:
            return r0
        L42:
            java.lang.Object r0 = Bj.h.getCOROUTINE_SUSPENDED()
            int r1 = r5.f40270k
            com.shakebugs.shake.internal.u4 r2 = r5.f40271l
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L62
            if (r1 == r4) goto L5e
            if (r1 != r3) goto L56
            kotlin.ResultKt.a(r6)
            goto L88
        L56:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L5e:
            kotlin.ResultKt.a(r6)
            goto L75
        L62:
            kotlin.ResultKt.a(r6)
            com.shakebugs.shake.internal.u2 r6 = com.shakebugs.shake.internal.u4.b(r2)
            if (r6 == 0) goto L88
            r5.f40270k = r4
            r1 = 0
            java.lang.Object r6 = com.shakebugs.shake.internal.v8.a(r6, r1, r5, r4, r1)
            if (r6 != r0) goto L75
            goto L8a
        L75:
            gl.i r6 = (gl.InterfaceC3447i) r6
            if (r6 == 0) goto L88
            com.shakebugs.shake.internal.Y1 r1 = new com.shakebugs.shake.internal.Y1
            r4 = 0
            r1.<init>(r2, r4)
            r5.f40270k = r3
            java.lang.Object r6 = r6.collect(r1, r5)
            if (r6 != r0) goto L88
            goto L8a
        L88:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
        L8a:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.shakebugs.shake.internal.Z1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
