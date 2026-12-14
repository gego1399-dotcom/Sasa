package com.google.android.recaptcha.internal;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* renamed from: com.google.android.recaptcha.internal.j4, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2459j4 extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public C2584x4 f32435j;

    /* renamed from: k, reason: collision with root package name */
    public int f32436k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ C2584x4 f32437l;
    public final /* synthetic */ L6 m;
    public final /* synthetic */ C2448i2 n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ long f32438o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2459j4(C2584x4 c2584x4, L6 l62, C2448i2 c2448i2, long j10, Continuation continuation) {
        super(2, continuation);
        this.f32437l = c2584x4;
        this.m = l62;
        this.n = c2448i2;
        this.f32438o = j10;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new C2459j4(this.f32437l, this.m, this.n, this.f32438o, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((C2459j4) create((dl.G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0037, code lost:
    
        if (r12 != r0) goto L15;
     */
    @Override // Cj.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            java.lang.Object r0 = Bj.h.getCOROUTINE_SUSPENDED()
            int r1 = r11.f32436k
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L19
            if (r1 == r3) goto L13
            kotlin.ResultKt.a(r12)     // Catch: com.google.android.recaptcha.internal.C2592y3 -> L10
            goto L47
        L10:
            r0 = move-exception
            r12 = r0
            goto L4f
        L13:
            com.google.android.recaptcha.internal.x4 r1 = r11.f32435j
            kotlin.ResultKt.a(r12)     // Catch: com.google.android.recaptcha.internal.C2592y3 -> L10
            goto L39
        L19:
            kotlin.ResultKt.a(r12)
            com.google.android.recaptcha.internal.x4 r1 = r11.f32437l     // Catch: com.google.android.recaptcha.internal.C2592y3 -> L10
            com.google.android.recaptcha.internal.L6 r7 = r11.m     // Catch: com.google.android.recaptcha.internal.C2592y3 -> L10
            com.google.android.recaptcha.internal.i2 r8 = r11.n     // Catch: com.google.android.recaptcha.internal.C2592y3 -> L10
            long r5 = r11.f32438o     // Catch: com.google.android.recaptcha.internal.C2592y3 -> L10
            r11.f32435j = r1     // Catch: com.google.android.recaptcha.internal.C2592y3 -> L10
            r11.f32436k = r3     // Catch: com.google.android.recaptcha.internal.C2592y3 -> L10
            D.d r4 = new D.d     // Catch: com.google.android.recaptcha.internal.C2592y3 -> L10
            r9 = 0
            r10 = 12
            r4.<init>(r5, r7, r8, r9, r10)     // Catch: com.google.android.recaptcha.internal.C2592y3 -> L10
            com.google.android.recaptcha.internal.t4 r12 = new com.google.android.recaptcha.internal.t4     // Catch: com.google.android.recaptcha.internal.C2592y3 -> L10
            r3 = 55
            r12.<init>(r3, r4, r2)     // Catch: com.google.android.recaptcha.internal.C2592y3 -> L10
            if (r12 == r0) goto L4e
        L39:
            com.google.android.recaptcha.internal.t4 r12 = (com.google.android.recaptcha.internal.C2548t4) r12     // Catch: com.google.android.recaptcha.internal.C2592y3 -> L10
            r11.f32435j = r2     // Catch: com.google.android.recaptcha.internal.C2592y3 -> L10
            r2 = 2
            r11.f32436k = r2     // Catch: com.google.android.recaptcha.internal.C2592y3 -> L10
            java.lang.Object r12 = r12.a(r1, r11)     // Catch: com.google.android.recaptcha.internal.C2592y3 -> L10
            if (r12 != r0) goto L47
            goto L4e
        L47:
            com.google.android.recaptcha.internal.u1 r12 = (com.google.android.recaptcha.internal.C2554u1) r12     // Catch: com.google.android.recaptcha.internal.C2592y3 -> L10
            java.lang.Object r12 = kotlin.Result.m66constructorimpl(r12)     // Catch: com.google.android.recaptcha.internal.C2592y3 -> L10
            goto L59
        L4e:
            return r0
        L4f:
            kotlin.Result$Companion r0 = kotlin.Result.INSTANCE
            java.lang.Object r12 = kotlin.ResultKt.createFailure(r12)
            java.lang.Object r12 = kotlin.Result.m66constructorimpl(r12)
        L59:
            kotlin.Result r12 = kotlin.Result.m65boximpl(r12)
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.recaptcha.internal.C2459j4.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
