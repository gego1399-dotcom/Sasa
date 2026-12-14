package com.google.android.recaptcha.internal;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;
import vi.C5066c;

/* loaded from: classes3.dex */
public final class K2 extends Cj.i implements Function1 {

    /* renamed from: j, reason: collision with root package name */
    public C2504o4 f31802j;

    /* renamed from: k, reason: collision with root package name */
    public int f31803k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ C2504o4 f31804l;
    public final /* synthetic */ C5066c m;
    public final /* synthetic */ Q1 n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Ref.ObjectRef f31805o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public K2(C2504o4 c2504o4, C5066c c5066c, Q1 q12, Ref.ObjectRef objectRef, Continuation continuation) {
        super(1, continuation);
        this.f31804l = c2504o4;
        this.m = c5066c;
        this.n = q12;
        this.f31805o = objectRef;
    }

    @Override // Cj.a
    public final Continuation create(Continuation continuation) {
        return new K2(this.f31804l, this.m, this.n, this.f31805o, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return ((K2) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x003f, code lost:
    
        if (r7 == r0) goto L18;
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
            int r1 = r6.f31803k
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L18
            if (r1 == r3) goto L12
            kotlin.ResultKt.a(r7)     // Catch: com.google.android.recaptcha.internal.C2592y3 -> L10
            goto L42
        L10:
            r7 = move-exception
            goto L45
        L12:
            com.google.android.recaptcha.internal.o4 r1 = r6.f31802j
            kotlin.ResultKt.a(r7)     // Catch: com.google.android.recaptcha.internal.C2592y3 -> L10
            goto L32
        L18:
            kotlin.ResultKt.a(r7)
            com.google.android.recaptcha.internal.o4 r1 = r6.f31804l     // Catch: com.google.android.recaptcha.internal.C2592y3 -> L10
            vi.c r7 = r6.m     // Catch: com.google.android.recaptcha.internal.C2592y3 -> L10
            com.google.android.recaptcha.internal.Q1 r4 = r6.n     // Catch: com.google.android.recaptcha.internal.C2592y3 -> L10
            r6.f31802j = r1     // Catch: com.google.android.recaptcha.internal.C2592y3 -> L10
            r6.f31803k = r3     // Catch: com.google.android.recaptcha.internal.C2592y3 -> L10
            com.google.android.recaptcha.internal.J2 r3 = new com.google.android.recaptcha.internal.J2     // Catch: com.google.android.recaptcha.internal.C2592y3 -> L10
            r5 = 1
            r3.<init>(r7, r4, r2, r5)     // Catch: com.google.android.recaptcha.internal.C2592y3 -> L10
            java.lang.Object r7 = dl.J.k(r3, r6)     // Catch: com.google.android.recaptcha.internal.C2592y3 -> L10
            if (r7 != r0) goto L32
            goto L41
        L32:
            com.google.android.recaptcha.internal.t4 r7 = (com.google.android.recaptcha.internal.C2548t4) r7     // Catch: com.google.android.recaptcha.internal.C2592y3 -> L10
            r6.f31802j = r2     // Catch: com.google.android.recaptcha.internal.C2592y3 -> L10
            r2 = 2
            r6.f31803k = r2     // Catch: com.google.android.recaptcha.internal.C2592y3 -> L10
            com.google.android.recaptcha.internal.x4 r1 = r1.f32567a     // Catch: com.google.android.recaptcha.internal.C2592y3 -> L10
            java.lang.Object r7 = r7.a(r1, r6)     // Catch: com.google.android.recaptcha.internal.C2592y3 -> L10
            if (r7 != r0) goto L42
        L41:
            return r0
        L42:
            com.google.android.recaptcha.internal.R1 r7 = (com.google.android.recaptcha.internal.R1) r7     // Catch: com.google.android.recaptcha.internal.C2592y3 -> L10
            return r7
        L45:
            kotlin.jvm.internal.Ref$ObjectRef r0 = r6.f31805o
            r0.f50892a = r7
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.recaptcha.internal.K2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
