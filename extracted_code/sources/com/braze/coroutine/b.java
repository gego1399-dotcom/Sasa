package com.braze.coroutine;

import Cj.i;
import dl.G;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: classes3.dex */
public final class b extends i implements Function2 {

    /* renamed from: a, reason: collision with root package name */
    public int f24371a;

    /* renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f24372b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Number f24373c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Function1 f24374d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Number number, Function1 function1, Continuation continuation) {
        super(2, continuation);
        this.f24373c = number;
        this.f24374d = function1;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        b bVar = new b(this.f24373c, this.f24374d, continuation);
        bVar.f24372b = obj;
        return bVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((b) create((G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x004c, code lost:
    
        if (r7.invoke(r6) == r0) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x004e, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0038, code lost:
    
        if (dl.J.l(r4, r6) == r0) goto L17;
     */
    @Override // Cj.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            java.lang.Object r0 = Bj.h.getCOROUTINE_SUSPENDED()
            int r1 = r6.f24371a
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L22
            if (r1 == r3) goto L1a
            if (r1 != r2) goto L12
            kotlin.ResultKt.a(r7)
            goto L4f
        L12:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L1a:
            java.lang.Object r1 = r6.f24372b
            dl.G r1 = (dl.G) r1
            kotlin.ResultKt.a(r7)
            goto L3b
        L22:
            kotlin.ResultKt.a(r7)
            java.lang.Object r7 = r6.f24372b
            r1 = r7
            dl.G r1 = (dl.G) r1
            java.lang.Number r7 = r6.f24373c
            long r4 = r7.longValue()
            r6.f24372b = r1
            r6.f24371a = r3
            java.lang.Object r7 = dl.J.l(r4, r6)
            if (r7 != r0) goto L3b
            goto L4e
        L3b:
            boolean r7 = dl.J.v(r1)
            if (r7 == 0) goto L4f
            kotlin.jvm.functions.Function1 r7 = r6.f24374d
            r1 = 0
            r6.f24372b = r1
            r6.f24371a = r2
            java.lang.Object r7 = r7.invoke(r6)
            if (r7 != r0) goto L4f
        L4e:
            return r0
        L4f:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.braze.coroutine.b.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
