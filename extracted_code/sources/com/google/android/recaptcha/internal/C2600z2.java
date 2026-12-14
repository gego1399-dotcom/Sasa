package com.google.android.recaptcha.internal;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* renamed from: com.google.android.recaptcha.internal.z2, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2600z2 extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public int f32842j;

    /* renamed from: k, reason: collision with root package name */
    public /* synthetic */ Object f32843k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ B2 f32844l;
    public final /* synthetic */ String m;
    public final /* synthetic */ C2501o1 n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ long f32845o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2600z2(long j10, C2501o1 c2501o1, B2 b22, String str, Continuation continuation) {
        super(2, continuation);
        this.f32844l = b22;
        this.m = str;
        this.n = c2501o1;
        this.f32845o = j10;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        C2600z2 c2600z2 = new C2600z2(this.f32845o, this.n, this.f32844l, this.m, continuation);
        c2600z2.f32843k = obj;
        return c2600z2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((C2600z2) create((C2584x4) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0053, code lost:
    
        if (r12 != r0) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0069, code lost:
    
        if (r12 != r0) goto L24;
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
            int r1 = r11.f32842j
            com.google.android.recaptcha.internal.B2 r6 = r11.f32844l
            r9 = 2
            r2 = 1
            r10 = 0
            if (r1 == 0) goto L21
            if (r1 == r2) goto L19
            if (r1 == r9) goto L15
            kotlin.ResultKt.a(r12)
            goto L6c
        L15:
            kotlin.ResultKt.a(r12)     // Catch: java.lang.Exception -> L5c
            goto L55
        L19:
            java.lang.Object r1 = r11.f32843k
            com.google.android.recaptcha.internal.x4 r1 = (com.google.android.recaptcha.internal.C2584x4) r1
            kotlin.ResultKt.a(r12)     // Catch: java.lang.Exception -> L5c
            goto L49
        L21:
            kotlin.ResultKt.a(r12)
            java.lang.Object r12 = r11.f32843k
            r1 = r12
            com.google.android.recaptcha.internal.x4 r1 = (com.google.android.recaptcha.internal.C2584x4) r1
            boolean r12 = r6.f31542a
            if (r12 == 0) goto L75
            java.lang.String r7 = r11.m     // Catch: java.lang.Exception -> L5c
            com.google.android.recaptcha.internal.o1 r5 = r11.n     // Catch: java.lang.Exception -> L5c
            long r3 = r11.f32845o     // Catch: java.lang.Exception -> L5c
            r11.f32843k = r1     // Catch: java.lang.Exception -> L5c
            r11.f32842j = r2     // Catch: java.lang.Exception -> L5c
            int r12 = r6.e()     // Catch: java.lang.Exception -> L5c
            com.google.android.recaptcha.internal.A2 r2 = new com.google.android.recaptcha.internal.A2     // Catch: java.lang.Exception -> L5c
            r8 = 0
            r2.<init>(r3, r5, r6, r7, r8)     // Catch: java.lang.Exception -> L5c
            com.google.android.recaptcha.internal.t4 r3 = new com.google.android.recaptcha.internal.t4     // Catch: java.lang.Exception -> L5c
            r3.<init>(r12, r2, r10)     // Catch: java.lang.Exception -> L5c
            if (r3 == r0) goto L6b
            r12 = r3
        L49:
            com.google.android.recaptcha.internal.t4 r12 = (com.google.android.recaptcha.internal.C2548t4) r12     // Catch: java.lang.Exception -> L5c
            r11.f32843k = r10     // Catch: java.lang.Exception -> L5c
            r11.f32842j = r9     // Catch: java.lang.Exception -> L5c
            java.lang.Object r12 = r12.a(r1, r11)     // Catch: java.lang.Exception -> L5c
            if (r12 == r0) goto L6b
        L55:
            com.google.android.recaptcha.internal.I1 r12 = (com.google.android.recaptcha.internal.I1) r12     // Catch: java.lang.Exception -> L5c
            java.lang.Object r12 = kotlin.Result.m66constructorimpl(r12)     // Catch: java.lang.Exception -> L5c
            goto L70
        L5c:
            kotlin.Result$Companion r12 = kotlin.Result.INSTANCE
            r11.f32843k = r10
            r12 = 3
            r11.f32842j = r12
            java.lang.String r12 = r11.m
            java.lang.Object r12 = r6.c(r12)
            if (r12 != r0) goto L6c
        L6b:
            return r0
        L6c:
            java.lang.Object r12 = kotlin.Result.m66constructorimpl(r12)
        L70:
            kotlin.Result r12 = kotlin.Result.m65boximpl(r12)
            return r12
        L75:
            com.google.android.recaptcha.internal.I1 r12 = com.google.android.recaptcha.internal.I1.x()
            java.lang.Object r12 = kotlin.Result.m66constructorimpl(r12)
            kotlin.Result r12 = kotlin.Result.m65boximpl(r12)
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.recaptcha.internal.C2600z2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
