package com.google.android.recaptcha.internal;

import vi.C5066c;

/* renamed from: com.google.android.recaptcha.internal.w3, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2574w3 {

    /* renamed from: a, reason: collision with root package name */
    public final C5066c f32713a;

    /* renamed from: b, reason: collision with root package name */
    public dl.N f32714b;

    /* renamed from: c, reason: collision with root package name */
    public final C2602z4 f32715c;

    /* renamed from: d, reason: collision with root package name */
    public final E3 f32716d;

    public C2574w3(C2602z4 c2602z4, C5066c c5066c, E3 e32) {
        this.f32715c = c2602z4;
        this.f32713a = c5066c;
        this.f32716d = e32;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0058, code lost:
    
        if (r6 != r1) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0062, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0045, code lost:
    
        if (r6 != r1) goto L18;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x004b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(Cj.c r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.google.android.recaptcha.internal.C2547t3
            if (r0 == 0) goto L13
            r0 = r6
            com.google.android.recaptcha.internal.t3 r0 = (com.google.android.recaptcha.internal.C2547t3) r0
            int r1 = r0.f32658l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f32658l = r1
            goto L18
        L13:
            com.google.android.recaptcha.internal.t3 r0 = new com.google.android.recaptcha.internal.t3
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.f32656j
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.f32658l
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L38
            if (r2 == r4) goto L34
            if (r2 != r3) goto L2c
            kotlin.ResultKt.a(r6)
            goto L5a
        L2c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L34:
            kotlin.ResultKt.a(r6)
            goto L47
        L38:
            kotlin.ResultKt.a(r6)
            vi.c r6 = r5.f32713a
            r0.f32658l = r4
            java.lang.String r2 = "ovk"
            java.lang.Object r6 = r6.h(r2, r0)
            if (r6 == r1) goto L62
        L47:
            java.lang.String r6 = (java.lang.String) r6
            if (r6 == 0) goto L4c
            return r6
        L4c:
            monitor-enter(r5)
            dl.N r6 = r5.f32714b     // Catch: java.lang.Throwable -> L5f
            monitor-exit(r5)
            if (r6 == 0) goto L5d
            r0.f32658l = r3
            java.lang.Object r6 = r6.g(r0)
            if (r6 == r1) goto L62
        L5a:
            java.lang.String r6 = (java.lang.String) r6
            return r6
        L5d:
            r6 = 0
            return r6
        L5f:
            r6 = move-exception
            monitor-exit(r5)
            throw r6
        L62:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.recaptcha.internal.C2574w3.a(Cj.c):java.lang.Object");
    }
}
