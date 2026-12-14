package com.google.android.recaptcha.internal;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* renamed from: com.google.android.recaptcha.internal.g4, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2432g4 extends Cj.i implements Function1 {

    /* renamed from: j, reason: collision with root package name */
    public C2504o4 f32339j;

    /* renamed from: k, reason: collision with root package name */
    public int f32340k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ C2504o4 f32341l;
    public final /* synthetic */ D3 m;
    public final /* synthetic */ M1 n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ Ref.ObjectRef f32342o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2432g4(C2504o4 c2504o4, D3 d32, M1 m12, Ref.ObjectRef objectRef, Continuation continuation) {
        super(1, continuation);
        this.f32341l = c2504o4;
        this.m = d32;
        this.n = m12;
        this.f32342o = objectRef;
    }

    @Override // Cj.a
    public final Continuation create(Continuation continuation) {
        return new C2432g4(this.f32341l, this.m, this.n, this.f32342o, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return ((C2432g4) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x003f, code lost:
    
        if (r8 == r0) goto L18;
     */
    @Override // Cj.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r0 = Bj.h.getCOROUTINE_SUSPENDED()
            int r1 = r7.f32340k
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L18
            if (r1 == r3) goto L12
            kotlin.ResultKt.a(r8)     // Catch: com.google.android.recaptcha.internal.C2592y3 -> L10
            goto L42
        L10:
            r8 = move-exception
            goto L6b
        L12:
            com.google.android.recaptcha.internal.o4 r1 = r7.f32339j
            kotlin.ResultKt.a(r8)     // Catch: com.google.android.recaptcha.internal.C2592y3 -> L10
            goto L32
        L18:
            kotlin.ResultKt.a(r8)
            com.google.android.recaptcha.internal.o4 r1 = r7.f32341l     // Catch: com.google.android.recaptcha.internal.C2592y3 -> L10
            com.google.android.recaptcha.internal.D3 r8 = r7.m     // Catch: com.google.android.recaptcha.internal.C2592y3 -> L10
            com.google.android.recaptcha.internal.M1 r4 = r7.n     // Catch: com.google.android.recaptcha.internal.C2592y3 -> L10
            r7.f32339j = r1     // Catch: com.google.android.recaptcha.internal.C2592y3 -> L10
            r7.f32340k = r3     // Catch: com.google.android.recaptcha.internal.C2592y3 -> L10
            com.google.android.recaptcha.internal.f4 r5 = new com.google.android.recaptcha.internal.f4     // Catch: com.google.android.recaptcha.internal.C2592y3 -> L10
            r6 = 1
            r5.<init>(r8, r4, r2, r6)     // Catch: com.google.android.recaptcha.internal.C2592y3 -> L10
            java.lang.Object r8 = dl.J.k(r5, r7)     // Catch: com.google.android.recaptcha.internal.C2592y3 -> L10
            if (r8 != r0) goto L32
            goto L41
        L32:
            com.google.android.recaptcha.internal.t4 r8 = (com.google.android.recaptcha.internal.C2548t4) r8     // Catch: com.google.android.recaptcha.internal.C2592y3 -> L10
            r7.f32339j = r2     // Catch: com.google.android.recaptcha.internal.C2592y3 -> L10
            r4 = 2
            r7.f32340k = r4     // Catch: com.google.android.recaptcha.internal.C2592y3 -> L10
            com.google.android.recaptcha.internal.x4 r1 = r1.f32567a     // Catch: com.google.android.recaptcha.internal.C2592y3 -> L10
            java.lang.Object r8 = r8.a(r1, r7)     // Catch: com.google.android.recaptcha.internal.C2592y3 -> L10
            if (r8 != r0) goto L42
        L41:
            return r0
        L42:
            com.google.android.recaptcha.internal.N1 r8 = (com.google.android.recaptcha.internal.N1) r8     // Catch: com.google.android.recaptcha.internal.C2592y3 -> L10
            java.lang.String r0 = r8.w()     // Catch: com.google.android.recaptcha.internal.C2592y3 -> L10
            int r0 = r0.length()     // Catch: com.google.android.recaptcha.internal.C2592y3 -> L10
            if (r0 != 0) goto L6a
            com.google.android.recaptcha.internal.y3 r0 = new com.google.android.recaptcha.internal.y3     // Catch: com.google.android.recaptcha.internal.C2592y3 -> L10
            com.google.android.recaptcha.internal.x3 r1 = com.google.android.recaptcha.internal.C2583x3.f32727B0     // Catch: com.google.android.recaptcha.internal.C2592y3 -> L10
            com.google.android.recaptcha.internal.x3 r4 = com.google.android.recaptcha.internal.C2583x3.f32778k0     // Catch: com.google.android.recaptcha.internal.C2592y3 -> L10
            int r8 = r8.B()     // Catch: com.google.android.recaptcha.internal.C2592y3 -> L10
            if (r8 != r3) goto L5e
            com.google.android.recaptcha.internal.AbstractC2374a0.a()     // Catch: com.google.android.recaptcha.internal.C2592y3 -> L10
            throw r2     // Catch: com.google.android.recaptcha.internal.C2592y3 -> L10
        L5e:
            int r8 = r8 + (-2)
            java.lang.String r8 = java.lang.String.valueOf(r8)     // Catch: com.google.android.recaptcha.internal.C2592y3 -> L10
            r2 = 8
            r0.<init>(r1, r4, r8, r2)     // Catch: com.google.android.recaptcha.internal.C2592y3 -> L10
            throw r0     // Catch: com.google.android.recaptcha.internal.C2592y3 -> L10
        L6a:
            return r8
        L6b:
            kotlin.jvm.internal.Ref$ObjectRef r0 = r7.f32342o
            r0.f50892a = r8
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.recaptcha.internal.C2432g4.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
