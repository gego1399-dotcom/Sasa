package com.google.android.recaptcha.internal;

import D.C0229b;
import kotlin.coroutines.Continuation;
import nl.AbstractC4453d;
import nl.C4452c;

/* loaded from: classes3.dex */
public abstract class R4 {

    /* renamed from: a, reason: collision with root package name */
    public final U4 f31945a;

    /* renamed from: b, reason: collision with root package name */
    public final C2446i0 f31946b;

    /* renamed from: c, reason: collision with root package name */
    public final String f31947c;

    /* renamed from: d, reason: collision with root package name */
    public final InterfaceC2518q0 f31948d;

    /* renamed from: e, reason: collision with root package name */
    public final C4452c f31949e = AbstractC4453d.a();

    /* renamed from: f, reason: collision with root package name */
    public final int f31950f;

    /* renamed from: g, reason: collision with root package name */
    public final int f31951g;

    /* renamed from: h, reason: collision with root package name */
    public final int f31952h;

    /* renamed from: i, reason: collision with root package name */
    public final int f31953i;

    public /* synthetic */ R4(U4 u42, C2446i0 c2446i0, String str, int i10, int i11, int i12, int i13, InterfaceC2518q0 interfaceC2518q0) {
        this.f31945a = u42;
        this.f31946b = c2446i0;
        this.f31947c = str;
        this.f31950f = i10;
        this.f31951g = i11;
        this.f31952h = i12;
        this.f31953i = i13;
        this.f31948d = interfaceC2518q0;
    }

    public static /* synthetic */ C2557u4 a(R4 r42) {
        return new C2557u4(new C0229b(r42, (Continuation) null, 29));
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0093, code lost:
    
        if (r6.m(r5, (java.lang.String) r8, r0) != r1) goto L22;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object b(com.google.android.recaptcha.internal.R4 r5, com.google.android.recaptcha.internal.AbstractC2552u r6, java.lang.String r7, Cj.c r8) {
        /*
            r5.getClass()
            boolean r0 = r8 instanceof com.google.android.recaptcha.internal.Q4
            if (r0 == 0) goto L16
            r0 = r8
            com.google.android.recaptcha.internal.Q4 r0 = (com.google.android.recaptcha.internal.Q4) r0
            int r1 = r0.m
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.m = r1
            goto L1b
        L16:
            com.google.android.recaptcha.internal.Q4 r0 = new com.google.android.recaptcha.internal.Q4
            r0.<init>(r5, r8)
        L1b:
            java.lang.Object r8 = r0.f31932k
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.m
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L3f
            if (r2 == r4) goto L37
            if (r2 != r3) goto L2f
            kotlin.ResultKt.a(r8)
            goto L96
        L2f:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L37:
            java.lang.String r5 = r0.n
            com.google.android.recaptcha.internal.U4 r6 = r0.f31931j
            kotlin.ResultKt.a(r8)
            goto L86
        L3f:
            kotlin.ResultKt.a(r8)
            com.google.android.recaptcha.internal.U4 r8 = r5.f31945a
            java.lang.String r2 = r5.f31947c
            java.lang.String r7 = java.lang.String.valueOf(r7)
            r0.f31931j = r8
            java.lang.String r7 = r2.concat(r7)
            r0.n = r7
            r0.m = r4
            byte[] r6 = r6.d()
            com.google.android.recaptcha.internal.i0 r5 = r5.f31946b
            java.lang.String r2 = "AES/GCM/NoPadding"
            javax.crypto.Cipher r2 = javax.crypto.Cipher.getInstance(r2)
            javax.crypto.SecretKey r5 = r5.o()
            java.security.Key r5 = (java.security.Key) r5
            r2.init(r4, r5)
            byte[] r5 = r2.getIV()
            byte[] r6 = r2.doFinal(r6)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r6)
            byte[] r5 = kotlin.collections.ArraysKt.U(r5, r6)
            r6 = 8
            java.lang.String r5 = android.util.Base64.encodeToString(r5, r6)
            if (r5 == r1) goto L99
            r6 = r8
            r8 = r5
            r5 = r7
        L86:
            java.lang.String r8 = (java.lang.String) r8
            r7 = 0
            r0.f31931j = r7
            r0.n = r7
            r0.m = r3
            java.lang.Object r5 = r6.m(r5, r8, r0)
            if (r5 != r1) goto L96
            goto L99
        L96:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        L99:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.recaptcha.internal.R4.b(com.google.android.recaptcha.internal.R4, com.google.android.recaptcha.internal.u, java.lang.String, Cj.c):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:?, code lost:
    
        return r2;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object c(com.google.android.recaptcha.internal.R4 r11, java.lang.String r12, Cj.c r13) {
        /*
            Method dump skipped, instructions count: 237
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.recaptcha.internal.R4.c(com.google.android.recaptcha.internal.R4, java.lang.String, Cj.c):java.lang.Object");
    }
}
