package com.google.android.recaptcha.internal;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* renamed from: com.google.android.recaptcha.internal.o3, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2503o3 extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public C2584x4 f32564j;

    /* renamed from: k, reason: collision with root package name */
    public int f32565k;

    /* renamed from: l, reason: collision with root package name */
    public /* synthetic */ Object f32566l;
    public final /* synthetic */ C2538s3 m;
    public final /* synthetic */ C2554u1 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2503o3(C2538s3 c2538s3, C2554u1 c2554u1, Continuation continuation) {
        super(2, continuation);
        this.m = c2538s3;
        this.n = c2554u1;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        C2503o3 c2503o3 = new C2503o3(this.m, this.n, continuation);
        c2503o3.f32566l = obj;
        return c2503o3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((C2503o3) create((C2584x4) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0078, code lost:
    
        if (r9 == r0) goto L35;
     */
    /* JADX WARN: Type inference failed for: r9v10, types: [Cj.i, kotlin.jvm.functions.Function2] */
    /* JADX WARN: Type inference failed for: r9v16, types: [Cj.i, kotlin.jvm.functions.Function2] */
    @Override // Cj.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.Object r0 = Bj.h.getCOROUTINE_SUSPENDED()
            int r1 = r8.f32565k
            r2 = 4
            com.google.android.recaptcha.internal.u1 r3 = r8.n
            r4 = 3
            r5 = 2
            r6 = 1
            r7 = 0
            if (r1 == 0) goto L37
            if (r1 == r6) goto L2d
            if (r1 == r5) goto L25
            if (r1 == r4) goto L1d
            kotlin.ResultKt.a(r9)     // Catch: com.google.android.recaptcha.internal.C2592y3 -> L1a
            goto L89
        L1a:
            r9 = move-exception
            goto L97
        L1d:
            java.lang.Object r1 = r8.f32566l
            com.google.android.recaptcha.internal.x4 r1 = (com.google.android.recaptcha.internal.C2584x4) r1
            kotlin.ResultKt.a(r9)     // Catch: com.google.android.recaptcha.internal.C2592y3 -> L1a
            goto L7a
        L25:
            java.lang.Object r1 = r8.f32566l
            com.google.android.recaptcha.internal.x4 r1 = (com.google.android.recaptcha.internal.C2584x4) r1
            kotlin.ResultKt.a(r9)     // Catch: com.google.android.recaptcha.internal.C2592y3 -> L1a
            goto L66
        L2d:
            com.google.android.recaptcha.internal.x4 r1 = r8.f32564j
            java.lang.Object r6 = r8.f32566l
            com.google.android.recaptcha.internal.x4 r6 = (com.google.android.recaptcha.internal.C2584x4) r6
            kotlin.ResultKt.a(r9)     // Catch: com.google.android.recaptcha.internal.C2592y3 -> L1a
            goto L55
        L37:
            kotlin.ResultKt.a(r9)
            java.lang.Object r9 = r8.f32566l
            r1 = r9
            com.google.android.recaptcha.internal.x4 r1 = (com.google.android.recaptcha.internal.C2584x4) r1
            r8.f32566l = r1     // Catch: com.google.android.recaptcha.internal.C2592y3 -> L1a
            r8.f32564j = r1     // Catch: com.google.android.recaptcha.internal.C2592y3 -> L1a
            r8.f32565k = r6     // Catch: com.google.android.recaptcha.internal.C2592y3 -> L1a
            S7.f r9 = new S7.f     // Catch: com.google.android.recaptcha.internal.C2592y3 -> L1a
            r6 = 8
            r9.<init>(r3, r7, r6)     // Catch: com.google.android.recaptcha.internal.C2592y3 -> L1a
            com.google.android.recaptcha.internal.u4 r6 = new com.google.android.recaptcha.internal.u4     // Catch: com.google.android.recaptcha.internal.C2592y3 -> L1a
            r6.<init>(r9)     // Catch: com.google.android.recaptcha.internal.C2592y3 -> L1a
            if (r6 == r0) goto L96
            r9 = r6
            r6 = r1
        L55:
            com.google.android.recaptcha.internal.u4 r9 = (com.google.android.recaptcha.internal.C2557u4) r9     // Catch: com.google.android.recaptcha.internal.C2592y3 -> L1a
            r8.f32566l = r6     // Catch: com.google.android.recaptcha.internal.C2592y3 -> L1a
            r8.f32564j = r7     // Catch: com.google.android.recaptcha.internal.C2592y3 -> L1a
            r8.f32565k = r5     // Catch: com.google.android.recaptcha.internal.C2592y3 -> L1a
            Cj.i r9 = r9.f32679a     // Catch: com.google.android.recaptcha.internal.C2592y3 -> L1a
            java.lang.Object r9 = r9.invoke(r1, r8)     // Catch: com.google.android.recaptcha.internal.C2592y3 -> L1a
            if (r9 == r0) goto L96
            r1 = r6
        L66:
            com.google.android.recaptcha.internal.s3 r9 = r8.m     // Catch: com.google.android.recaptcha.internal.C2592y3 -> L1a
            r9.f32636h = r3     // Catch: com.google.android.recaptcha.internal.C2592y3 -> L1a
            r8.f32566l = r1     // Catch: com.google.android.recaptcha.internal.C2592y3 -> L1a
            r8.f32565k = r4     // Catch: com.google.android.recaptcha.internal.C2592y3 -> L1a
            Li.b r4 = new Li.b     // Catch: com.google.android.recaptcha.internal.C2592y3 -> L1a
            r4.<init>(r9, r3, r7, r2)     // Catch: com.google.android.recaptcha.internal.C2592y3 -> L1a
            com.google.android.recaptcha.internal.u4 r9 = new com.google.android.recaptcha.internal.u4     // Catch: com.google.android.recaptcha.internal.C2592y3 -> L1a
            r9.<init>(r4)     // Catch: com.google.android.recaptcha.internal.C2592y3 -> L1a
            if (r9 == r0) goto L96
        L7a:
            com.google.android.recaptcha.internal.u4 r9 = (com.google.android.recaptcha.internal.C2557u4) r9     // Catch: com.google.android.recaptcha.internal.C2592y3 -> L1a
            r8.f32566l = r7     // Catch: com.google.android.recaptcha.internal.C2592y3 -> L1a
            r8.f32565k = r2     // Catch: com.google.android.recaptcha.internal.C2592y3 -> L1a
            Cj.i r9 = r9.f32679a     // Catch: com.google.android.recaptcha.internal.C2592y3 -> L1a
            java.lang.Object r9 = r9.invoke(r1, r8)     // Catch: com.google.android.recaptcha.internal.C2592y3 -> L1a
            if (r9 != r0) goto L89
            goto L96
        L89:
            kotlin.Result$Companion r9 = kotlin.Result.INSTANCE     // Catch: com.google.android.recaptcha.internal.C2592y3 -> L1a
            kotlin.Unit r9 = kotlin.Unit.INSTANCE     // Catch: com.google.android.recaptcha.internal.C2592y3 -> L1a
            java.lang.Object r9 = kotlin.Result.m66constructorimpl(r9)     // Catch: com.google.android.recaptcha.internal.C2592y3 -> L1a
            kotlin.Result r9 = kotlin.Result.m65boximpl(r9)
            return r9
        L96:
            return r0
        L97:
            kotlin.Result$Companion r0 = kotlin.Result.INSTANCE
            java.lang.Object r9 = kotlin.ResultKt.createFailure(r9)
            java.lang.Object r9 = kotlin.Result.m66constructorimpl(r9)
            kotlin.Result r9 = kotlin.Result.m65boximpl(r9)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.recaptcha.internal.C2503o3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
