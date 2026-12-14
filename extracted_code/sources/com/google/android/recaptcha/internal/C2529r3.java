package com.google.android.recaptcha.internal;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* renamed from: com.google.android.recaptcha.internal.r3, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2529r3 extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public C2538s3 f32610j;

    /* renamed from: k, reason: collision with root package name */
    public int f32611k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ C2584x4 f32612l;
    public final /* synthetic */ C2538s3 m;
    public final /* synthetic */ C2554u1 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2529r3(C2584x4 c2584x4, C2538s3 c2538s3, C2554u1 c2554u1, Continuation continuation) {
        super(2, continuation);
        this.f32612l = c2584x4;
        this.m = c2538s3;
        this.n = c2554u1;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new C2529r3(this.f32612l, this.m, this.n, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((C2529r3) create((dl.G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0044, code lost:
    
        if (new com.google.android.recaptcha.internal.C2548t4(50, r9, null).a(r3, r8) != r0) goto L19;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0067  */
    @Override // Cj.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.Object r0 = Bj.h.getCOROUTINE_SUSPENDED()
            int r1 = r8.f32611k
            com.google.android.recaptcha.internal.u1 r2 = r8.n
            com.google.android.recaptcha.internal.x4 r3 = r8.f32612l
            r4 = 2
            r5 = 1
            com.google.android.recaptcha.internal.s3 r6 = r8.m
            r7 = 0
            if (r1 == 0) goto L2a
            if (r1 == r5) goto L26
            if (r1 == r4) goto L20
            kotlin.ResultKt.a(r9)     // Catch: java.lang.Exception -> L1a com.google.android.recaptcha.internal.C2592y3 -> L1d
            goto L8e
        L1a:
            r9 = move-exception
            goto L9f
        L1d:
            r9 = move-exception
            goto Lb9
        L20:
            com.google.android.recaptcha.internal.s3 r1 = r8.f32610j
            kotlin.ResultKt.a(r9)     // Catch: java.lang.Exception -> L1a com.google.android.recaptcha.internal.C2592y3 -> L1d
            goto L59
        L26:
            kotlin.ResultKt.a(r9)     // Catch: java.lang.Exception -> L1a com.google.android.recaptcha.internal.C2592y3 -> L1d
            goto L46
        L2a:
            kotlin.ResultKt.a(r9)
            A.F r9 = new A.F     // Catch: java.lang.Exception -> L1a com.google.android.recaptcha.internal.C2592y3 -> L1d
            r1 = 28
            r9.<init>(r6, r2, r7, r1)     // Catch: java.lang.Exception -> L1a com.google.android.recaptcha.internal.C2592y3 -> L1d
            r8.f32611k = r5     // Catch: java.lang.Exception -> L1a com.google.android.recaptcha.internal.C2592y3 -> L1d
            r3.getClass()     // Catch: java.lang.Exception -> L1a com.google.android.recaptcha.internal.C2592y3 -> L1d
            com.google.android.recaptcha.internal.t4 r1 = new com.google.android.recaptcha.internal.t4     // Catch: java.lang.Exception -> L1a com.google.android.recaptcha.internal.C2592y3 -> L1d
            r5 = 50
            r1.<init>(r5, r9, r7)     // Catch: java.lang.Exception -> L1a com.google.android.recaptcha.internal.C2592y3 -> L1d
            java.lang.Object r9 = r1.a(r3, r8)     // Catch: java.lang.Exception -> L1a com.google.android.recaptcha.internal.C2592y3 -> L1d
            if (r9 == r0) goto L9e
        L46:
            com.google.android.recaptcha.internal.B1 r9 = r2.D()     // Catch: java.lang.Exception -> L1a com.google.android.recaptcha.internal.C2592y3 -> L1d
            com.google.android.recaptcha.internal.C2538s3.g(r6, r9)     // Catch: java.lang.Exception -> L1a com.google.android.recaptcha.internal.C2592y3 -> L1d
            r8.f32610j = r6     // Catch: java.lang.Exception -> L1a com.google.android.recaptcha.internal.C2592y3 -> L1d
            r8.f32611k = r4     // Catch: java.lang.Exception -> L1a com.google.android.recaptcha.internal.C2592y3 -> L1d
            java.lang.Object r9 = com.google.android.recaptcha.internal.C2538s3.h(r6, r8)     // Catch: java.lang.Exception -> L1a com.google.android.recaptcha.internal.C2592y3 -> L1d
            if (r9 != r0) goto L58
            goto L9e
        L58:
            r1 = r6
        L59:
            java.util.List r9 = (java.util.List) r9     // Catch: java.lang.Exception -> L1a com.google.android.recaptcha.internal.C2592y3 -> L1d
            r1.f32634f = r9     // Catch: java.lang.Exception -> L1a com.google.android.recaptcha.internal.C2592y3 -> L1d
            com.google.android.recaptcha.internal.v4 r9 = r3.f32809c     // Catch: java.lang.Exception -> L1a com.google.android.recaptcha.internal.C2592y3 -> L1d
            com.google.android.recaptcha.internal.C2538s3.i(r6, r9)     // Catch: java.lang.Exception -> L1a com.google.android.recaptcha.internal.C2592y3 -> L1d
            java.util.List r9 = r6.f32634f     // Catch: java.lang.Exception -> L1a com.google.android.recaptcha.internal.C2592y3 -> L1d
            if (r9 == 0) goto L67
            goto L68
        L67:
            r9 = r7
        L68:
            r1 = 0
            java.lang.Object r9 = r9.get(r1)     // Catch: java.lang.Exception -> L1a com.google.android.recaptcha.internal.C2592y3 -> L1d
            java.lang.Number r9 = (java.lang.Number) r9     // Catch: java.lang.Exception -> L1a com.google.android.recaptcha.internal.C2592y3 -> L1d
            long r1 = r9.longValue()     // Catch: java.lang.Exception -> L1a com.google.android.recaptcha.internal.C2592y3 -> L1d
            java.lang.Long r9 = new java.lang.Long     // Catch: java.lang.Exception -> L1a com.google.android.recaptcha.internal.C2592y3 -> L1d
            r9.<init>(r1)     // Catch: java.lang.Exception -> L1a com.google.android.recaptcha.internal.C2592y3 -> L1d
            java.util.HashMap r1 = r6.f32633e     // Catch: java.lang.Exception -> L1a com.google.android.recaptcha.internal.C2592y3 -> L1d
            java.util.Optional r1 = java.util.Optional.of(r1)     // Catch: java.lang.Exception -> L1a com.google.android.recaptcha.internal.C2592y3 -> L1d
            dl.N r9 = r6.k(r9, r1)     // Catch: java.lang.Exception -> L1a com.google.android.recaptcha.internal.C2592y3 -> L1d
            r8.f32610j = r7     // Catch: java.lang.Exception -> L1a com.google.android.recaptcha.internal.C2592y3 -> L1d
            r1 = 3
            r8.f32611k = r1     // Catch: java.lang.Exception -> L1a com.google.android.recaptcha.internal.C2592y3 -> L1d
            java.lang.Object r9 = r9.g(r8)     // Catch: java.lang.Exception -> L1a com.google.android.recaptcha.internal.C2592y3 -> L1d
            if (r9 != r0) goto L8e
            goto L9e
        L8e:
            kotlin.Result r9 = (kotlin.Result) r9     // Catch: java.lang.Exception -> L1a com.google.android.recaptcha.internal.C2592y3 -> L1d
            java.lang.Object r9 = r9.getValue()     // Catch: java.lang.Exception -> L1a com.google.android.recaptcha.internal.C2592y3 -> L1d
            kotlin.ResultKt.a(r9)     // Catch: java.lang.Exception -> L1a com.google.android.recaptcha.internal.C2592y3 -> L1d
            kotlin.Unit r9 = kotlin.Unit.INSTANCE     // Catch: java.lang.Exception -> L1a com.google.android.recaptcha.internal.C2592y3 -> L1d
            java.lang.Object r9 = kotlin.Result.m66constructorimpl(r9)     // Catch: java.lang.Exception -> L1a com.google.android.recaptcha.internal.C2592y3 -> L1d
            goto Lc3
        L9e:
            return r0
        L9f:
            kotlin.Result$Companion r0 = kotlin.Result.INSTANCE
            com.google.android.recaptcha.internal.y3 r0 = new com.google.android.recaptcha.internal.y3
            com.google.android.recaptcha.internal.x3 r1 = com.google.android.recaptcha.internal.C2583x3.f32727B0
            com.google.android.recaptcha.internal.x3 r2 = com.google.android.recaptcha.internal.C2583x3.f32774i0
            java.lang.String r9 = r9.getMessage()
            r3 = 8
            r0.<init>(r1, r2, r9, r3)
            java.lang.Object r9 = kotlin.ResultKt.createFailure(r0)
            java.lang.Object r9 = kotlin.Result.m66constructorimpl(r9)
            goto Lc3
        Lb9:
            kotlin.Result$Companion r0 = kotlin.Result.INSTANCE
            java.lang.Object r9 = kotlin.ResultKt.createFailure(r9)
            java.lang.Object r9 = kotlin.Result.m66constructorimpl(r9)
        Lc3:
            kotlin.Result r9 = kotlin.Result.m65boximpl(r9)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.recaptcha.internal.C2529r3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
