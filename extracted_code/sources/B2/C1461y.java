package b2;

import java.io.Serializable;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* renamed from: b2.y, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1461y extends Cj.i implements Function1 {

    /* renamed from: j, reason: collision with root package name */
    public Serializable f22815j;

    /* renamed from: k, reason: collision with root package name */
    public int f22816k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Ref.ObjectRef f22817l;
    public final /* synthetic */ C1432E m;
    public final /* synthetic */ kotlin.jvm.internal.u n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1461y(Ref.ObjectRef objectRef, C1432E c1432e, kotlin.jvm.internal.u uVar, Continuation continuation) {
        super(1, continuation);
        this.f22817l = objectRef;
        this.m = c1432e;
        this.n = uVar;
    }

    @Override // Cj.a
    public final Continuation create(Continuation continuation) {
        return new C1461y(this.f22817l, this.m, this.n, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((C1461y) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x006c, code lost:
    
        if (r9 != r0) goto L30;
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
            int r1 = r8.f22816k
            kotlin.jvm.internal.u r2 = r8.n
            kotlin.jvm.internal.Ref$ObjectRef r3 = r8.f22817l
            r4 = 3
            r5 = 2
            b2.E r6 = r8.m
            r7 = 1
            if (r1 == 0) goto L38
            if (r1 == r7) goto L30
            if (r1 == r5) goto L28
            if (r1 != r4) goto L20
            java.io.Serializable r0 = r8.f22815j
            r2 = r0
            kotlin.jvm.internal.u r2 = (kotlin.jvm.internal.u) r2
            kotlin.ResultKt.a(r9)
            goto L6f
        L20:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L28:
            java.io.Serializable r1 = r8.f22815j
            kotlin.jvm.internal.u r1 = (kotlin.jvm.internal.u) r1
            kotlin.ResultKt.a(r9)     // Catch: b2.C1439b -> L62
            goto L59
        L30:
            java.io.Serializable r1 = r8.f22815j
            kotlin.jvm.internal.Ref$ObjectRef r1 = (kotlin.jvm.internal.Ref.ObjectRef) r1
            kotlin.ResultKt.a(r9)     // Catch: b2.C1439b -> L62
            goto L47
        L38:
            kotlin.ResultKt.a(r9)
            r8.f22815j = r3     // Catch: b2.C1439b -> L62
            r8.f22816k = r7     // Catch: b2.C1439b -> L62
            java.lang.Object r9 = r6.i(r8)     // Catch: b2.C1439b -> L62
            if (r9 != r0) goto L46
            goto L6e
        L46:
            r1 = r3
        L47:
            r1.f50892a = r9     // Catch: b2.C1439b -> L62
            b2.Q r9 = r6.g()     // Catch: b2.C1439b -> L62
            r8.f22815j = r2     // Catch: b2.C1439b -> L62
            r8.f22816k = r5     // Catch: b2.C1439b -> L62
            java.lang.Object r9 = r9.b(r8)     // Catch: b2.C1439b -> L62
            if (r9 != r0) goto L58
            goto L6e
        L58:
            r1 = r2
        L59:
            java.lang.Number r9 = (java.lang.Number) r9     // Catch: b2.C1439b -> L62
            int r9 = r9.intValue()     // Catch: b2.C1439b -> L62
            r1.f50900a = r9     // Catch: b2.C1439b -> L62
            goto L77
        L62:
            java.lang.Object r9 = r3.f50892a
            r8.f22815j = r2
            r8.f22816k = r4
            java.lang.Object r9 = r6.j(r9, r7, r8)
            if (r9 != r0) goto L6f
        L6e:
            return r0
        L6f:
            java.lang.Number r9 = (java.lang.Number) r9
            int r9 = r9.intValue()
            r2.f50900a = r9
        L77:
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: b2.C1461y.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
