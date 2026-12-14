package com.google.android.recaptcha.internal;

/* renamed from: com.google.android.recaptcha.internal.z4, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2602z4 {

    /* renamed from: a, reason: collision with root package name */
    public final G4 f32849a;

    public /* synthetic */ C2602z4(G4 g42) {
        this.f32849a = g42;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object a(Cj.c r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof com.google.android.recaptcha.internal.C4
            if (r0 == 0) goto L14
            r0 = r8
            com.google.android.recaptcha.internal.C4 r0 = (com.google.android.recaptcha.internal.C4) r0
            int r1 = r0.f31569l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.f31569l = r1
        L12:
            r6 = r0
            goto L1a
        L14:
            com.google.android.recaptcha.internal.C4 r0 = new com.google.android.recaptcha.internal.C4
            r0.<init>(r7, r8)
            goto L12
        L1a:
            java.lang.Object r8 = r6.f31567j
            java.lang.Object r0 = Bj.h.getCOROUTINE_SUSPENDED()
            int r1 = r6.f31569l
            r2 = 1
            if (r1 == 0) goto L39
            if (r1 != r2) goto L31
            kotlin.ResultKt.a(r8)     // Catch: java.lang.Exception -> L2b com.google.android.recaptcha.internal.C2592y3 -> L2e
            goto L4e
        L2b:
            r0 = move-exception
            r8 = r0
            goto L5d
        L2e:
            r0 = move-exception
            r8 = r0
            goto L6d
        L31:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L39:
            kotlin.ResultKt.a(r8)
            com.google.android.recaptcha.internal.G4 r1 = r7.f32849a     // Catch: java.lang.Exception -> L2b com.google.android.recaptcha.internal.C2592y3 -> L2e
            r6.f31569l = r2     // Catch: java.lang.Exception -> L2b com.google.android.recaptcha.internal.C2592y3 -> L2e
            kotlin.collections.t r5 = kotlin.collections.t.f50853a     // Catch: java.lang.Exception -> L2b com.google.android.recaptcha.internal.C2592y3 -> L2e
            java.lang.String r2 = "https://www.gstatic.com/recaptcha/verify_key/orcas/prod/android/verify_key.txt"
            java.lang.String r3 = "GET"
            r4 = 0
            java.lang.Object r8 = r1.b(r2, r3, r4, r5, r6)     // Catch: java.lang.Exception -> L2b com.google.android.recaptcha.internal.C2592y3 -> L2e
            if (r8 != r0) goto L4e
            return r0
        L4e:
            com.google.android.recaptcha.internal.H4 r8 = (com.google.android.recaptcha.internal.H4) r8     // Catch: java.lang.Exception -> L2b com.google.android.recaptcha.internal.C2592y3 -> L2e
            r8.a()     // Catch: java.lang.Exception -> L2b com.google.android.recaptcha.internal.C2592y3 -> L2e
            java.lang.String r0 = new java.lang.String     // Catch: java.lang.Exception -> L2b com.google.android.recaptcha.internal.C2592y3 -> L2e
            byte[] r8 = r8.f31764b     // Catch: java.lang.Exception -> L2b com.google.android.recaptcha.internal.C2592y3 -> L2e
            java.nio.charset.Charset r1 = kotlin.text.a.f50919a     // Catch: java.lang.Exception -> L2b com.google.android.recaptcha.internal.C2592y3 -> L2e
            r0.<init>(r8, r1)     // Catch: java.lang.Exception -> L2b com.google.android.recaptcha.internal.C2592y3 -> L2e
            return r0
        L5d:
            com.google.android.recaptcha.internal.y3 r0 = new com.google.android.recaptcha.internal.y3
            com.google.android.recaptcha.internal.x3 r1 = com.google.android.recaptcha.internal.C2583x3.f32729C0
            com.google.android.recaptcha.internal.x3 r2 = com.google.android.recaptcha.internal.C2583x3.f32782n0
            java.lang.String r8 = r8.getMessage()
            r3 = 8
            r0.<init>(r1, r2, r8, r3)
            throw r0
        L6d:
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.recaptcha.internal.C2602z4.a(Cj.c):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object b(com.google.android.recaptcha.internal.D3 r5, com.google.android.recaptcha.internal.M1 r6, Cj.c r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof com.google.android.recaptcha.internal.D4
            if (r0 == 0) goto L13
            r0 = r7
            com.google.android.recaptcha.internal.D4 r0 = (com.google.android.recaptcha.internal.D4) r0
            int r1 = r0.f31591l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f31591l = r1
            goto L18
        L13:
            com.google.android.recaptcha.internal.D4 r0 = new com.google.android.recaptcha.internal.D4
            r0.<init>(r4, r7)
        L18:
            java.lang.Object r7 = r0.f31589j
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.f31591l
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            kotlin.ResultKt.a(r7)     // Catch: java.lang.Exception -> L29 com.google.android.recaptcha.internal.C2592y3 -> L2b
            goto L4b
        L29:
            r5 = move-exception
            goto L56
        L2b:
            r5 = move-exception
            goto L66
        L2d:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L35:
            kotlin.ResultKt.a(r7)
            com.google.android.recaptcha.internal.G4 r7 = r4.f32849a     // Catch: java.lang.Exception -> L29 com.google.android.recaptcha.internal.C2592y3 -> L2b
            java.lang.Object r5 = r5.f31587c     // Catch: java.lang.Exception -> L29 com.google.android.recaptcha.internal.C2592y3 -> L2b
            java.lang.String r5 = (java.lang.String) r5     // Catch: java.lang.Exception -> L29 com.google.android.recaptcha.internal.C2592y3 -> L2b
            byte[] r6 = r6.d()     // Catch: java.lang.Exception -> L29 com.google.android.recaptcha.internal.C2592y3 -> L2b
            r0.f31591l = r3     // Catch: java.lang.Exception -> L29 com.google.android.recaptcha.internal.C2592y3 -> L2b
            java.lang.Object r7 = r7.a(r5, r6, r0)     // Catch: java.lang.Exception -> L29 com.google.android.recaptcha.internal.C2592y3 -> L2b
            if (r7 != r1) goto L4b
            return r1
        L4b:
            com.google.android.recaptcha.internal.H4 r7 = (com.google.android.recaptcha.internal.H4) r7     // Catch: java.lang.Exception -> L29 com.google.android.recaptcha.internal.C2592y3 -> L2b
            com.google.android.recaptcha.internal.N1 r5 = com.google.android.recaptcha.internal.N1.A()     // Catch: java.lang.Exception -> L29 com.google.android.recaptcha.internal.C2592y3 -> L2b
            com.google.android.recaptcha.internal.u r5 = r7.b(r5)     // Catch: java.lang.Exception -> L29 com.google.android.recaptcha.internal.C2592y3 -> L2b
            return r5
        L56:
            com.google.android.recaptcha.internal.y3 r6 = new com.google.android.recaptcha.internal.y3
            com.google.android.recaptcha.internal.x3 r7 = com.google.android.recaptcha.internal.C2583x3.f32729C0
            com.google.android.recaptcha.internal.x3 r0 = com.google.android.recaptcha.internal.C2583x3.f32779l
            java.lang.String r5 = r5.getMessage()
            r1 = 8
            r6.<init>(r7, r0, r5, r1)
            throw r6
        L66:
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.recaptcha.internal.C2602z4.b(com.google.android.recaptcha.internal.D3, com.google.android.recaptcha.internal.M1, Cj.c):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0027  */
    /* JADX WARN: Type inference failed for: r8v6, types: [java.lang.Object, java.util.Map] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object c(java.lang.String r7, com.google.android.recaptcha.internal.C2448i2 r8, Cj.c r9) {
        /*
            r6 = this;
            com.google.android.recaptcha.internal.x3 r0 = com.google.android.recaptcha.internal.C2583x3.f32729C0
            boolean r1 = r9 instanceof com.google.android.recaptcha.internal.C2593y4
            if (r1 == 0) goto L15
            r1 = r9
            com.google.android.recaptcha.internal.y4 r1 = (com.google.android.recaptcha.internal.C2593y4) r1
            int r2 = r1.f32831l
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.f32831l = r2
            goto L1a
        L15:
            com.google.android.recaptcha.internal.y4 r1 = new com.google.android.recaptcha.internal.y4
            r1.<init>(r6, r9)
        L1a:
            java.lang.Object r9 = r1.f32829j
            java.lang.Object r2 = Bj.h.getCOROUTINE_SUSPENDED()
            int r3 = r1.f32831l
            r4 = 8
            r5 = 1
            if (r3 == 0) goto L39
            if (r3 != r5) goto L31
            kotlin.ResultKt.a(r9)     // Catch: java.lang.Exception -> L2d com.google.android.recaptcha.internal.C2592y3 -> L2f
            goto L4b
        L2d:
            r7 = move-exception
            goto L95
        L2f:
            r7 = move-exception
            goto La1
        L31:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L39:
            kotlin.ResultKt.a(r9)
            com.google.android.recaptcha.internal.G4 r9 = r6.f32849a     // Catch: java.lang.Exception -> L2d com.google.android.recaptcha.internal.C2592y3 -> L2f
            byte[] r8 = r8.d()     // Catch: java.lang.Exception -> L2d com.google.android.recaptcha.internal.C2592y3 -> L2f
            r1.f32831l = r5     // Catch: java.lang.Exception -> L2d com.google.android.recaptcha.internal.C2592y3 -> L2f
            java.lang.Object r9 = r9.a(r7, r8, r1)     // Catch: java.lang.Exception -> L2d com.google.android.recaptcha.internal.C2592y3 -> L2f
            if (r9 != r2) goto L4b
            return r2
        L4b:
            com.google.android.recaptcha.internal.H4 r9 = (com.google.android.recaptcha.internal.H4) r9     // Catch: java.lang.Exception -> L2d com.google.android.recaptcha.internal.C2592y3 -> L2f
            com.google.android.recaptcha.internal.u1 r7 = com.google.android.recaptcha.internal.C2554u1.H()     // Catch: java.lang.Exception -> L2d com.google.android.recaptcha.internal.C2592y3 -> L5b
            com.google.android.recaptcha.internal.u r7 = r9.b(r7)     // Catch: java.lang.Exception -> L2d com.google.android.recaptcha.internal.C2592y3 -> L5b
            kotlin.jvm.internal.Intrinsics.checkNotNull(r7)     // Catch: java.lang.Exception -> L2d com.google.android.recaptcha.internal.C2592y3 -> L5b
            com.google.android.recaptcha.internal.u1 r7 = (com.google.android.recaptcha.internal.C2554u1) r7     // Catch: java.lang.Exception -> L2d com.google.android.recaptcha.internal.C2592y3 -> L5b
            return r7
        L5b:
            r7 = move-exception
            com.google.android.recaptcha.internal.x3 r8 = r7.f32825b     // Catch: java.lang.Exception -> L2d com.google.android.recaptcha.internal.C2592y3 -> L2f
            com.google.android.recaptcha.internal.x3 r1 = com.google.android.recaptcha.internal.C2583x3.f32740I     // Catch: java.lang.Exception -> L2d com.google.android.recaptcha.internal.C2592y3 -> L2f
            boolean r8 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r1)     // Catch: java.lang.Exception -> L2d com.google.android.recaptcha.internal.C2592y3 -> L2f
            if (r8 == 0) goto L94
            byte[] r7 = r9.f31764b     // Catch: java.lang.Exception -> L2d com.google.android.recaptcha.internal.C2592y3 -> L2f
            com.google.android.recaptcha.internal.j2 r7 = com.google.android.recaptcha.internal.C2457j2.x(r7)     // Catch: java.lang.Exception -> L87
            com.google.android.recaptcha.internal.k2 r7 = r7.w()     // Catch: java.lang.Exception -> L87
            java.lang.Object r8 = com.google.android.recaptcha.internal.C2592y3.f32823f     // Catch: java.lang.Exception -> L87
            java.lang.Object r7 = r8.get(r7)     // Catch: java.lang.Exception -> L87
            com.google.android.recaptcha.internal.y3 r7 = (com.google.android.recaptcha.internal.C2592y3) r7     // Catch: java.lang.Exception -> L87
            if (r7 != 0) goto L94
            com.google.android.recaptcha.internal.y3 r7 = new com.google.android.recaptcha.internal.y3     // Catch: java.lang.Exception -> L87
            com.google.android.recaptcha.internal.x3 r8 = com.google.android.recaptcha.internal.C2583x3.f32725A0     // Catch: java.lang.Exception -> L87
            com.google.android.recaptcha.internal.x3 r9 = com.google.android.recaptcha.internal.C2583x3.f32726B     // Catch: java.lang.Exception -> L87
            r1 = 0
            r2 = 12
            r7.<init>(r8, r9, r1, r2)     // Catch: java.lang.Exception -> L87
            goto L94
        L87:
            r7 = move-exception
            com.google.android.recaptcha.internal.y3 r8 = new com.google.android.recaptcha.internal.y3     // Catch: java.lang.Exception -> L2d com.google.android.recaptcha.internal.C2592y3 -> L2f
            com.google.android.recaptcha.internal.x3 r9 = com.google.android.recaptcha.internal.C2583x3.m     // Catch: java.lang.Exception -> L2d com.google.android.recaptcha.internal.C2592y3 -> L2f
            java.lang.String r7 = r7.getMessage()     // Catch: java.lang.Exception -> L2d com.google.android.recaptcha.internal.C2592y3 -> L2f
            r8.<init>(r0, r9, r7, r4)     // Catch: java.lang.Exception -> L2d com.google.android.recaptcha.internal.C2592y3 -> L2f
            r7 = r8
        L94:
            throw r7     // Catch: java.lang.Exception -> L2d com.google.android.recaptcha.internal.C2592y3 -> L2f
        L95:
            com.google.android.recaptcha.internal.y3 r8 = new com.google.android.recaptcha.internal.y3
            com.google.android.recaptcha.internal.x3 r9 = com.google.android.recaptcha.internal.C2583x3.f32779l
            java.lang.String r7 = r7.getMessage()
            r8.<init>(r0, r9, r7, r4)
            throw r8
        La1:
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.recaptcha.internal.C2602z4.c(java.lang.String, com.google.android.recaptcha.internal.i2, Cj.c):java.lang.Object");
    }
}
