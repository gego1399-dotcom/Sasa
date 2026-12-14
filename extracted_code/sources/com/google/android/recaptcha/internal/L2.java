package com.google.android.recaptcha.internal;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import vi.C5066c;

/* loaded from: classes3.dex */
public final class L2 extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public Ref.ObjectRef f31820j;

    /* renamed from: k, reason: collision with root package name */
    public int f31821k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ C5066c f31822l;
    public final /* synthetic */ C2504o4 m;
    public final /* synthetic */ Q1 n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L2(C5066c c5066c, C2504o4 c2504o4, Q1 q12, Continuation continuation) {
        super(2, continuation);
        this.f31822l = c5066c;
        this.m = c2504o4;
        this.n = q12;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new L2(this.f31822l, this.m, this.n, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((L2) create((dl.G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:17:? A[RETURN, SYNTHETIC] */
    @Override // Cj.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.Object r0 = Bj.h.getCOROUTINE_SUSPENDED()
            int r1 = r8.f31821k
            vi.c r4 = r8.f31822l
            if (r1 == 0) goto L16
            kotlin.jvm.internal.Ref$ObjectRef r1 = r8.f31820j
            kotlin.ResultKt.a(r9)     // Catch: java.lang.Throwable -> L10 java.lang.Exception -> L13
            goto L3d
        L10:
            r0 = move-exception
            r9 = r0
            goto L44
        L13:
            r0 = move-exception
            r9 = r0
            goto L46
        L16:
            kotlin.ResultKt.a(r9)
            kotlin.jvm.internal.Ref$ObjectRef r6 = new kotlin.jvm.internal.Ref$ObjectRef
            r6.<init>()
            com.google.android.recaptcha.internal.K2 r2 = new com.google.android.recaptcha.internal.K2     // Catch: java.lang.Throwable -> L10 java.lang.Exception -> L41
            com.google.android.recaptcha.internal.o4 r3 = r8.m     // Catch: java.lang.Throwable -> L10 java.lang.Exception -> L41
            com.google.android.recaptcha.internal.Q1 r5 = r8.n     // Catch: java.lang.Throwable -> L10 java.lang.Exception -> L41
            r7 = 0
            r2.<init>(r3, r4, r5, r6, r7)     // Catch: java.lang.Throwable -> L10 java.lang.Exception -> L41
            r8.f31820j = r6     // Catch: java.lang.Throwable -> L10 java.lang.Exception -> L41
            r9 = 1
            r8.f31821k = r9     // Catch: java.lang.Throwable -> L10 java.lang.Exception -> L41
            a0.Z r9 = new a0.Z     // Catch: java.lang.Throwable -> L10 java.lang.Exception -> L41
            r1 = 0
            r3 = 1
            r9.<init>(r3, r1, r2)     // Catch: java.lang.Throwable -> L10 java.lang.Exception -> L41
            r1 = 10000(0x2710, double:4.9407E-320)
            java.lang.Object r9 = dl.N0.b(r1, r9, r8)     // Catch: java.lang.Throwable -> L10 java.lang.Exception -> L41
            if (r9 == r0) goto L40
            r1 = r6
        L3d:
            com.google.android.recaptcha.internal.R1 r9 = (com.google.android.recaptcha.internal.R1) r9     // Catch: java.lang.Throwable -> L10 java.lang.Exception -> L13
            return r9
        L40:
            return r0
        L41:
            r0 = move-exception
            r9 = r0
            goto L45
        L44:
            throw r9
        L45:
            r1 = r6
        L46:
            r9.getMessage()
            java.lang.Object r0 = r1.f50892a
            com.google.android.recaptcha.internal.y3 r0 = (com.google.android.recaptcha.internal.C2592y3) r0
            if (r0 != 0) goto L53
            com.google.android.recaptcha.internal.y3 r0 = vi.C5066c.H(r4, r9)
        L53:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.recaptcha.internal.L2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
