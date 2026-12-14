package com.google.android.recaptcha.internal;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* renamed from: com.google.android.recaptcha.internal.n3, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2494n3 extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public C2584x4 f32539j;

    /* renamed from: k, reason: collision with root package name */
    public int f32540k;

    /* renamed from: l, reason: collision with root package name */
    public /* synthetic */ Object f32541l;
    public final /* synthetic */ C2538s3 m;
    public final /* synthetic */ String n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2494n3(C2538s3 c2538s3, String str, Continuation continuation) {
        super(2, continuation);
        this.m = c2538s3;
        this.n = str;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        C2494n3 c2494n3 = new C2494n3(this.m, this.n, continuation);
        c2494n3.f32541l = obj;
        return c2494n3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((C2494n3) create((C2584x4) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0085  */
    /* JADX WARN: Type inference failed for: r11v12, types: [Cj.i, kotlin.jvm.functions.Function2] */
    @Override // Cj.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            java.lang.Object r0 = Bj.h.getCOROUTINE_SUSPENDED()
            int r1 = r10.f32540k
            java.lang.String r2 = r10.n
            r3 = 3
            r4 = 2
            r5 = 1
            com.google.android.recaptcha.internal.s3 r6 = r10.m
            r7 = 0
            if (r1 == 0) goto L38
            if (r1 == r5) goto L2e
            if (r1 == r4) goto L26
            if (r1 == r3) goto L1e
            kotlin.ResultKt.a(r11)     // Catch: java.lang.Exception -> L1b
            goto L94
        L1b:
            r11 = move-exception
            goto La0
        L1e:
            java.lang.Object r1 = r10.f32541l
            com.google.android.recaptcha.internal.x4 r1 = (com.google.android.recaptcha.internal.C2584x4) r1
            kotlin.ResultKt.a(r11)     // Catch: java.lang.Exception -> L1b
            goto L86
        L26:
            java.lang.Object r1 = r10.f32541l
            com.google.android.recaptcha.internal.x4 r1 = (com.google.android.recaptcha.internal.C2584x4) r1
            kotlin.ResultKt.a(r11)     // Catch: java.lang.Exception -> L1b
            goto L73
        L2e:
            com.google.android.recaptcha.internal.x4 r1 = r10.f32539j
            java.lang.Object r5 = r10.f32541l
            com.google.android.recaptcha.internal.x4 r5 = (com.google.android.recaptcha.internal.C2584x4) r5
            kotlin.ResultKt.a(r11)     // Catch: java.lang.Exception -> L1b
            goto L62
        L38:
            kotlin.ResultKt.a(r11)
            java.lang.Object r11 = r10.f32541l
            r1 = r11
            com.google.android.recaptcha.internal.x4 r1 = (com.google.android.recaptcha.internal.C2584x4) r1
            java.util.HashMap r11 = r6.f32633e
            java.lang.Integer r8 = new java.lang.Integer
            r9 = 212(0xd4, float:2.97E-43)
            r8.<init>(r9)
            r11.put(r8, r2)
            r10.f32541l = r1     // Catch: java.lang.Exception -> L1b
            r10.f32539j = r1     // Catch: java.lang.Exception -> L1b
            r10.f32540k = r5     // Catch: java.lang.Exception -> L1b
            A.F r11 = new A.F     // Catch: java.lang.Exception -> L1b
            r5 = 29
            r11.<init>(r6, r7, r5)     // Catch: java.lang.Exception -> L1b
            com.google.android.recaptcha.internal.u4 r5 = new com.google.android.recaptcha.internal.u4     // Catch: java.lang.Exception -> L1b
            r5.<init>(r11)     // Catch: java.lang.Exception -> L1b
            if (r5 == r0) goto L9f
            r11 = r5
            r5 = r1
        L62:
            com.google.android.recaptcha.internal.u4 r11 = (com.google.android.recaptcha.internal.C2557u4) r11     // Catch: java.lang.Exception -> L1b
            r10.f32541l = r5     // Catch: java.lang.Exception -> L1b
            r10.f32539j = r7     // Catch: java.lang.Exception -> L1b
            r10.f32540k = r4     // Catch: java.lang.Exception -> L1b
            Cj.i r11 = r11.f32679a     // Catch: java.lang.Exception -> L1b
            java.lang.Object r11 = r11.invoke(r1, r10)     // Catch: java.lang.Exception -> L1b
            if (r11 == r0) goto L9f
            r1 = r5
        L73:
            r10.f32541l = r1     // Catch: java.lang.Exception -> L1b
            r10.f32540k = r3     // Catch: java.lang.Exception -> L1b
            com.google.android.recaptcha.internal.l3 r11 = new com.google.android.recaptcha.internal.l3     // Catch: java.lang.Exception -> L1b
            r11.<init>(r6, r2, r7)     // Catch: java.lang.Exception -> L1b
            com.google.android.recaptcha.internal.t4 r2 = new com.google.android.recaptcha.internal.t4     // Catch: java.lang.Exception -> L1b
            r3 = 51
            r2.<init>(r3, r11, r7)     // Catch: java.lang.Exception -> L1b
            if (r2 == r0) goto L9f
            r11 = r2
        L86:
            com.google.android.recaptcha.internal.t4 r11 = (com.google.android.recaptcha.internal.C2548t4) r11     // Catch: java.lang.Exception -> L1b
            r10.f32541l = r7     // Catch: java.lang.Exception -> L1b
            r2 = 4
            r10.f32540k = r2     // Catch: java.lang.Exception -> L1b
            java.lang.Object r11 = r11.a(r1, r10)     // Catch: java.lang.Exception -> L1b
            if (r11 != r0) goto L94
            goto L9f
        L94:
            kotlin.Result r11 = (kotlin.Result) r11     // Catch: java.lang.Exception -> L1b
            java.lang.Object r11 = r11.getValue()     // Catch: java.lang.Exception -> L1b
            kotlin.Result r11 = kotlin.Result.m65boximpl(r11)     // Catch: java.lang.Exception -> L1b
            return r11
        L9f:
            return r0
        La0:
            kotlin.Result$Companion r0 = kotlin.Result.INSTANCE
            boolean r0 = r11 instanceof com.google.android.recaptcha.internal.C2592y3
            if (r0 == 0) goto La9
            r7 = r11
            com.google.android.recaptcha.internal.y3 r7 = (com.google.android.recaptcha.internal.C2592y3) r7
        La9:
            if (r7 != 0) goto Lba
            com.google.android.recaptcha.internal.y3 r7 = new com.google.android.recaptcha.internal.y3
            com.google.android.recaptcha.internal.x3 r0 = com.google.android.recaptcha.internal.C2583x3.f32727B0
            com.google.android.recaptcha.internal.x3 r1 = com.google.android.recaptcha.internal.C2583x3.f32776j0
            java.lang.String r11 = r11.getMessage()
            r2 = 8
            r7.<init>(r0, r1, r11, r2)
        Lba:
            java.lang.Object r11 = kotlin.ResultKt.createFailure(r7)
            java.lang.Object r11 = kotlin.Result.m66constructorimpl(r11)
            kotlin.Result r11 = kotlin.Result.m65boximpl(r11)
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.recaptcha.internal.C2494n3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
