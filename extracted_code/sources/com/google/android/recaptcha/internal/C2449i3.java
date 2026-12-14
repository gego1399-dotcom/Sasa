package com.google.android.recaptcha.internal;

import dl.C3067t;
import nl.AbstractC4453d;
import nl.C4452c;

/* renamed from: com.google.android.recaptcha.internal.i3, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2449i3 {

    /* renamed from: a, reason: collision with root package name */
    public final Zc.l f32378a;

    /* renamed from: c, reason: collision with root package name */
    public long f32380c;

    /* renamed from: e, reason: collision with root package name */
    public boolean f32382e;

    /* renamed from: f, reason: collision with root package name */
    public C3067t f32383f;

    /* renamed from: g, reason: collision with root package name */
    public final E3 f32384g;

    /* renamed from: b, reason: collision with root package name */
    public P f32379b = P.f31897c;

    /* renamed from: d, reason: collision with root package name */
    public final C4452c f32381d = AbstractC4453d.a();

    public C2449i3(E3 e32, Zc.l lVar) {
        this.f32384g = e32;
        this.f32378a = lVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object a(com.google.android.recaptcha.internal.C2449i3 r10, Cj.c r11) {
        /*
            boolean r0 = r11 instanceof com.google.android.recaptcha.internal.C2395c3
            if (r0 == 0) goto L13
            r0 = r11
            com.google.android.recaptcha.internal.c3 r0 = (com.google.android.recaptcha.internal.C2395c3) r0
            int r1 = r0.f32219l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f32219l = r1
            goto L18
        L13:
            com.google.android.recaptcha.internal.c3 r0 = new com.google.android.recaptcha.internal.c3
            r0.<init>(r10, r11)
        L18:
            java.lang.Object r11 = r0.f32217j
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.f32219l
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            kotlin.ResultKt.a(r11)
            return r11
        L29:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L31:
            kotlin.ResultKt.a(r11)
            r11 = 2
            byte r2 = (byte) r11
            long r7 = r10.f32380c
            r2 = r2 | r3
            byte r2 = (byte) r2
            r4 = 3
            if (r2 == r4) goto L63
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            r0 = r2 & 1
            if (r0 != 0) goto L4b
            java.lang.String r0 = " cloudProjectNumber"
            r10.append(r0)
        L4b:
            r11 = r11 & r2
            if (r11 != 0) goto L53
            java.lang.String r11 = " webViewRequestMode"
            r10.append(r11)
        L53:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r10 = r10.toString()
            java.lang.String r0 = "Missing required properties:"
            java.lang.String r10 = r0.concat(r10)
            r11.<init>(r10)
            throw r11
        L63:
            Zc.w r11 = new Zc.w
            r11.<init>(r7)
            Zc.l r10 = r10.f32378a
            r10.getClass()
            Zc.r r5 = r10.f19260a
            java.lang.Long r2 = java.lang.Long.valueOf(r7)
            java.lang.Object[] r2 = new java.lang.Object[]{r2}
            ed.x r4 = r5.f19279a
            java.lang.String r6 = "warmUpIntegrityToken(%s)"
            r4.b(r6, r2)
            tc.j r6 = new tc.j
            r6.<init>()
            Zc.n r4 = new Zc.n
            r9 = r6
            r4.<init>(r5, r6, r7, r9)
            ed.b r2 = r5.f19283e
            r2.getClass()
            ed.z r5 = new ed.z
            r5.<init>(r2, r6, r6, r4)
            android.os.Handler r2 = r2.a()
            r2.post(r5)
            Ve.a r2 = new Ve.a
            r4 = 9
            r5 = 0
            r2.<init>(r4, r10, r11, r5)
            tc.q r10 = r6.f55147a
            tc.q r10 = r10.o(r2)
            dl.t r10 = com.google.android.recaptcha.internal.AbstractC2550t6.c(r10)
            r0.f32219l = r3
            java.lang.Object r10 = r10.g(r0)
            if (r10 != r1) goto Lb5
            return r1
        Lb5:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.recaptcha.internal.C2449i3.a(com.google.android.recaptcha.internal.i3, Cj.c):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x00aa, code lost:
    
        if (r1 == r3) goto L32;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object b(com.google.android.recaptcha.internal.C2449i3 r18, java.lang.String r19, Cj.c r20) {
        /*
            r0 = r18
            r1 = r20
            boolean r2 = r1 instanceof com.google.android.recaptcha.internal.C2422f3
            if (r2 == 0) goto L17
            r2 = r1
            com.google.android.recaptcha.internal.f3 r2 = (com.google.android.recaptcha.internal.C2422f3) r2
            int r3 = r2.f32312l
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r3 & r4
            if (r5 == 0) goto L17
            int r3 = r3 - r4
            r2.f32312l = r3
            goto L1c
        L17:
            com.google.android.recaptcha.internal.f3 r2 = new com.google.android.recaptcha.internal.f3
            r2.<init>(r0, r1)
        L1c:
            java.lang.Object r1 = r2.f32310j
            java.lang.Object r3 = Bj.h.getCOROUTINE_SUSPENDED()
            int r4 = r2.f32312l
            r5 = 2
            r6 = 1
            r7 = 0
            if (r4 == 0) goto L40
            if (r4 == r6) goto L3a
            if (r4 != r5) goto L32
            kotlin.ResultKt.a(r1)
            goto Lad
        L32:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L3a:
            java.lang.String r0 = r2.m
            kotlin.ResultKt.a(r1)
            goto L5b
        L40:
            kotlin.ResultKt.a(r1)
            dl.t r0 = r0.f32383f
            if (r0 == 0) goto L4a
        L47:
            r1 = r19
            goto L4c
        L4a:
            r0 = r7
            goto L47
        L4c:
            r2.m = r1
            r2.f32312l = r6
            java.lang.Object r0 = r0.g(r2)
            if (r0 == r3) goto Lba
            r17 = r1
            r1 = r0
            r0 = r17
        L5b:
            Zc.u r1 = (Zc.u) r1
            int r4 = ed.i.f44045c
            ed.k r4 = ed.k.f44050g
            if (r4 == 0) goto Lb2
            Zc.x r11 = new Zc.x
            r11.<init>(r0, r4)
            Zc.v r0 = r1.f19286a
            long r12 = r1.f19287b
            long r14 = r1.f19288c
            Zc.r r9 = r0.f19289a
            java.lang.Long r0 = java.lang.Long.valueOf(r14)
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            ed.x r1 = r9.f19279a
            java.lang.String r4 = "requestExpressIntegrityToken(%s)"
            r1.b(r4, r0)
            tc.j r10 = new tc.j
            r10.<init>()
            Zc.o r8 = new Zc.o
            r16 = r10
            r8.<init>(r9, r10, r11, r12, r14, r16)
            ed.b r0 = r9.f19283e
            r0.getClass()
            ed.z r1 = new ed.z
            r1.<init>(r0, r10, r10, r8)
            android.os.Handler r0 = r0.a()
            r0.post(r1)
            tc.q r0 = r10.f55147a
            dl.t r0 = com.google.android.recaptcha.internal.AbstractC2550t6.c(r0)
            r2.m = r7
            r2.f32312l = r5
            java.lang.Object r1 = r0.g(r2)
            if (r1 != r3) goto Lad
            goto Lba
        Lad:
            Zc.t r1 = (Zc.t) r1
            java.lang.String r0 = r1.f19285a
            return r0
        Lb2:
            java.lang.NullPointerException r0 = new java.lang.NullPointerException
            java.lang.String r1 = "Null verdictOptOut"
            r0.<init>(r1)
            throw r0
        Lba:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.recaptcha.internal.C2449i3.b(com.google.android.recaptcha.internal.i3, java.lang.String, Cj.c):java.lang.Object");
    }
}
