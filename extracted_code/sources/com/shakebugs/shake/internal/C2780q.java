package com.shakebugs.shake.internal;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.shakebugs.shake.internal.q, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C2780q implements InterfaceC2776p {

    /* renamed from: a, reason: collision with root package name */
    private final v7 f40989a;

    /* renamed from: b, reason: collision with root package name */
    private final sa f40990b;

    /* renamed from: c, reason: collision with root package name */
    private final sa f40991c;

    public C2780q(v7 shakeApi, sa registeredStorage, sa archivedStorage) {
        Intrinsics.d(shakeApi, "shakeApi");
        Intrinsics.d(registeredStorage, "registeredStorage");
        Intrinsics.d(archivedStorage, "archivedStorage");
        this.f40989a = shakeApi;
        this.f40990b = registeredStorage;
        this.f40991c = archivedStorage;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:0|1|(2:3|(8:5|6|7|(1:(2:10|11)(2:22|23))(3:24|25|(1:27)(1:28))|12|(1:14)(2:18|(1:20)(1:21))|15|16))|31|6|7|(0)(0)|12|(0)(0)|15|16) */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0030, code lost:
    
        r8 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00c2, code lost:
    
        com.shakebugs.shake.internal.d4.b("Failed to register app. " + r8.getMessage());
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x005b A[Catch: Exception -> 0x0030, TryCatch #0 {Exception -> 0x0030, blocks: (B:11:0x002c, B:12:0x0051, B:14:0x005b, B:18:0x0076, B:20:0x007e, B:21:0x00a9, B:25:0x003e), top: B:7:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0076 A[Catch: Exception -> 0x0030, TryCatch #0 {Exception -> 0x0030, blocks: (B:11:0x002c, B:12:0x0051, B:14:0x005b, B:18:0x0076, B:20:0x007e, B:21:0x00a9, B:25:0x003e), top: B:7:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0028  */
    @Override // com.shakebugs.shake.internal.InterfaceC2776p
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object a(kotlin.coroutines.Continuation r8) {
        /*
            r7 = this;
            java.lang.String r0 = "App is archived. "
            boolean r1 = r8 instanceof com.shakebugs.shake.internal.Q1
            if (r1 == 0) goto L15
            r1 = r8
            com.shakebugs.shake.internal.Q1 r1 = (com.shakebugs.shake.internal.Q1) r1
            int r2 = r1.m
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.m = r2
            goto L1a
        L15:
            com.shakebugs.shake.internal.Q1 r1 = new com.shakebugs.shake.internal.Q1
            r1.<init>(r7, r8)
        L1a:
            java.lang.Object r8 = r1.f40202k
            java.lang.Object r2 = Bj.h.getCOROUTINE_SUSPENDED()
            int r3 = r1.m
            r4 = 0
            r5 = 1
            java.lang.String r6 = "Failed to register app. "
            if (r3 == 0) goto L3b
            if (r3 != r5) goto L33
            com.shakebugs.shake.internal.q r1 = r1.f40201j
            kotlin.ResultKt.a(r8)     // Catch: java.lang.Exception -> L30
            goto L51
        L30:
            r8 = move-exception
            goto Lc2
        L33:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L3b:
            kotlin.ResultKt.a(r8)
            java.lang.String r8 = "Registering app..."
            com.shakebugs.shake.internal.d4.a(r8)     // Catch: java.lang.Exception -> L30
            com.shakebugs.shake.internal.v7 r8 = r7.f40989a     // Catch: java.lang.Exception -> L30
            r1.f40201j = r7     // Catch: java.lang.Exception -> L30
            r1.m = r5     // Catch: java.lang.Exception -> L30
            java.lang.Object r8 = r8.a(r1)     // Catch: java.lang.Exception -> L30
            if (r8 != r2) goto L50
            return r2
        L50:
            r1 = r7
        L51:
            Em.V r8 = (Em.V) r8     // Catch: java.lang.Exception -> L30
            Gl.I r2 = r8.f4411a     // Catch: java.lang.Exception -> L30
            boolean r2 = r2.b()     // Catch: java.lang.Exception -> L30
            if (r2 == 0) goto L76
            java.lang.String r8 = "App registered successfully."
            com.shakebugs.shake.internal.d4.c(r8)     // Catch: java.lang.Exception -> L30
            com.shakebugs.shake.internal.AbstractC2792t0.d(r4)     // Catch: java.lang.Exception -> L30
            com.shakebugs.shake.internal.AbstractC2792t0.g(r5)     // Catch: java.lang.Exception -> L30
            com.shakebugs.shake.internal.sa r8 = r1.f40991c     // Catch: java.lang.Exception -> L30
            java.lang.Boolean r0 = java.lang.Boolean.FALSE     // Catch: java.lang.Exception -> L30
            r8.a(r0)     // Catch: java.lang.Exception -> L30
            com.shakebugs.shake.internal.sa r8 = r1.f40990b     // Catch: java.lang.Exception -> L30
            java.lang.Boolean r0 = java.lang.Boolean.TRUE     // Catch: java.lang.Exception -> L30
            r8.a(r0)     // Catch: java.lang.Exception -> L30
            r4 = r5
            goto Ld5
        L76:
            Gl.I r2 = r8.f4411a     // Catch: java.lang.Exception -> L30
            int r2 = r2.f5855d     // Catch: java.lang.Exception -> L30
            r3 = 404(0x194, float:5.66E-43)
            if (r2 != r3) goto La9
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L30
            r2.<init>(r0)     // Catch: java.lang.Exception -> L30
            Em.r r0 = new Em.r     // Catch: java.lang.Exception -> L30
            r0.<init>(r8)     // Catch: java.lang.Exception -> L30
            java.lang.String r8 = r0.getMessage()     // Catch: java.lang.Exception -> L30
            r2.append(r8)     // Catch: java.lang.Exception -> L30
            java.lang.String r8 = r2.toString()     // Catch: java.lang.Exception -> L30
            com.shakebugs.shake.internal.d4.d(r8)     // Catch: java.lang.Exception -> L30
            com.shakebugs.shake.internal.AbstractC2792t0.d(r5)     // Catch: java.lang.Exception -> L30
            com.shakebugs.shake.internal.AbstractC2792t0.g(r5)     // Catch: java.lang.Exception -> L30
            com.shakebugs.shake.internal.sa r8 = r1.f40991c     // Catch: java.lang.Exception -> L30
            java.lang.Boolean r0 = java.lang.Boolean.TRUE     // Catch: java.lang.Exception -> L30
            r8.a(r0)     // Catch: java.lang.Exception -> L30
            com.shakebugs.shake.internal.sa r8 = r1.f40990b     // Catch: java.lang.Exception -> L30
            r8.a(r0)     // Catch: java.lang.Exception -> L30
            goto Ld5
        La9:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L30
            r0.<init>(r6)     // Catch: java.lang.Exception -> L30
            Em.r r1 = new Em.r     // Catch: java.lang.Exception -> L30
            r1.<init>(r8)     // Catch: java.lang.Exception -> L30
            java.lang.String r8 = r1.getMessage()     // Catch: java.lang.Exception -> L30
            r0.append(r8)     // Catch: java.lang.Exception -> L30
            java.lang.String r8 = r0.toString()     // Catch: java.lang.Exception -> L30
            com.shakebugs.shake.internal.d4.b(r8)     // Catch: java.lang.Exception -> L30
            goto Ld5
        Lc2:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r6)
            java.lang.String r8 = r8.getMessage()
            r0.append(r8)
            java.lang.String r8 = r0.toString()
            com.shakebugs.shake.internal.d4.b(r8)
        Ld5:
            java.lang.Boolean r8 = java.lang.Boolean.valueOf(r4)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.shakebugs.shake.internal.C2780q.a(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
