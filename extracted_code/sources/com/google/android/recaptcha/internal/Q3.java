package com.google.android.recaptcha.internal;

import fd.C3301c;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* loaded from: classes3.dex */
public final class Q3 extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public int f31928j;

    /* renamed from: k, reason: collision with root package name */
    public /* synthetic */ Object f31929k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ S3 f31930l;
    public final /* synthetic */ long m;
    public final /* synthetic */ C3301c n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Q3(S3 s32, long j10, C3301c c3301c, Continuation continuation) {
        super(2, continuation);
        this.f31930l = s32;
        this.m = j10;
        this.n = c3301c;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        Q3 q32 = new Q3(this.f31930l, this.m, this.n, continuation);
        q32.f31929k = obj;
        return q32;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((Q3) create((C2584x4) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0040, code lost:
    
        if (r12 != r0) goto L17;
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
            int r1 = r11.f31928j
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L1e
            if (r1 == r3) goto L16
            kotlin.ResultKt.a(r12)     // Catch: java.lang.Throwable -> L10 com.google.android.recaptcha.internal.C2592y3 -> L13
            goto L50
        L10:
            r0 = move-exception
            r12 = r0
            goto L56
        L13:
            r0 = move-exception
            r12 = r0
            goto L57
        L16:
            java.lang.Object r1 = r11.f31929k
            com.google.android.recaptcha.internal.x4 r1 = (com.google.android.recaptcha.internal.C2584x4) r1
            kotlin.ResultKt.a(r12)     // Catch: java.lang.Throwable -> L10 com.google.android.recaptcha.internal.C2592y3 -> L13
            goto L42
        L1e:
            kotlin.ResultKt.a(r12)
            java.lang.Object r12 = r11.f31929k
            r1 = r12
            com.google.android.recaptcha.internal.x4 r1 = (com.google.android.recaptcha.internal.C2584x4) r1
            kotlin.Result$Companion r12 = kotlin.Result.INSTANCE     // Catch: java.lang.Throwable -> L10 com.google.android.recaptcha.internal.C2592y3 -> L13
            com.google.android.recaptcha.internal.S3 r5 = r11.f31930l     // Catch: java.lang.Throwable -> L10 com.google.android.recaptcha.internal.C2592y3 -> L13
            long r6 = r11.m     // Catch: java.lang.Throwable -> L10 com.google.android.recaptcha.internal.C2592y3 -> L13
            fd.c r8 = r11.n     // Catch: java.lang.Throwable -> L10 com.google.android.recaptcha.internal.C2592y3 -> L13
            r11.f31929k = r1     // Catch: java.lang.Throwable -> L10 com.google.android.recaptcha.internal.C2592y3 -> L13
            r11.f31928j = r3     // Catch: java.lang.Throwable -> L10 com.google.android.recaptcha.internal.C2592y3 -> L13
            com.google.android.recaptcha.internal.R3 r4 = new com.google.android.recaptcha.internal.R3     // Catch: java.lang.Throwable -> L10 com.google.android.recaptcha.internal.C2592y3 -> L13
            r9 = 0
            r10 = 1
            r4.<init>(r5, r6, r8, r9, r10)     // Catch: java.lang.Throwable -> L10 com.google.android.recaptcha.internal.C2592y3 -> L13
            com.google.android.recaptcha.internal.t4 r12 = new com.google.android.recaptcha.internal.t4     // Catch: java.lang.Throwable -> L10 com.google.android.recaptcha.internal.C2592y3 -> L13
            r3 = 9
            r12.<init>(r3, r4, r2)     // Catch: java.lang.Throwable -> L10 com.google.android.recaptcha.internal.C2592y3 -> L13
            if (r12 == r0) goto L55
        L42:
            com.google.android.recaptcha.internal.t4 r12 = (com.google.android.recaptcha.internal.C2548t4) r12     // Catch: java.lang.Throwable -> L10 com.google.android.recaptcha.internal.C2592y3 -> L13
            r11.f31929k = r2     // Catch: java.lang.Throwable -> L10 com.google.android.recaptcha.internal.C2592y3 -> L13
            r2 = 2
            r11.f31928j = r2     // Catch: java.lang.Throwable -> L10 com.google.android.recaptcha.internal.C2592y3 -> L13
            java.lang.Object r12 = r12.a(r1, r11)     // Catch: java.lang.Throwable -> L10 com.google.android.recaptcha.internal.C2592y3 -> L13
            if (r12 != r0) goto L50
            goto L55
        L50:
            java.lang.Object r12 = kotlin.Result.m66constructorimpl(r12)     // Catch: java.lang.Throwable -> L10 com.google.android.recaptcha.internal.C2592y3 -> L13
            goto L65
        L55:
            return r0
        L56:
            throw r12
        L57:
            kotlin.Result$Companion r0 = kotlin.Result.INSTANCE
            fd.e r12 = r12.a()
            java.lang.Object r12 = kotlin.ResultKt.createFailure(r12)
            java.lang.Object r12 = kotlin.Result.m66constructorimpl(r12)
        L65:
            kotlin.Result r12 = kotlin.Result.m65boximpl(r12)
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.recaptcha.internal.Q3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
