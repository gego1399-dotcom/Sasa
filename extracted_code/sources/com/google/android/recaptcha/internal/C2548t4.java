package com.google.android.recaptcha.internal;

import kotlin.jvm.functions.Function2;

/* renamed from: com.google.android.recaptcha.internal.t4, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2548t4 {

    /* renamed from: a, reason: collision with root package name */
    public final Cj.i f32659a;

    /* renamed from: b, reason: collision with root package name */
    public final Integer f32660b;

    /* renamed from: c, reason: collision with root package name */
    public final int f32661c;

    /* JADX WARN: Multi-variable type inference failed */
    public C2548t4(int i10, Function2 function2, Integer num) {
        this.f32661c = i10;
        this.f32659a = (Cj.i) function2;
        this.f32660b = num;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0027  */
    /* JADX WARN: Type inference failed for: r9v8, types: [Cj.i, kotlin.jvm.functions.Function2] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(com.google.android.recaptcha.internal.C2584x4 r9, kotlin.coroutines.Continuation r10) {
        /*
            r8 = this;
            com.google.android.recaptcha.internal.x3 r0 = com.google.android.recaptcha.internal.C2583x3.f32727B0
            boolean r1 = r10 instanceof com.google.android.recaptcha.internal.C2539s4
            if (r1 == 0) goto L15
            r1 = r10
            com.google.android.recaptcha.internal.s4 r1 = (com.google.android.recaptcha.internal.C2539s4) r1
            int r2 = r1.f32643l
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L15
            int r2 = r2 - r3
            r1.f32643l = r2
            goto L1a
        L15:
            com.google.android.recaptcha.internal.s4 r1 = new com.google.android.recaptcha.internal.s4
            r1.<init>(r8, r10)
        L1a:
            java.lang.Object r10 = r1.f32641j
            java.lang.Object r2 = Bj.h.getCOROUTINE_SUSPENDED()
            int r3 = r1.f32643l
            r4 = 8
            r5 = 1
            if (r3 == 0) goto L40
            if (r3 != r5) goto L38
            com.google.android.recaptcha.internal.o4 r9 = r1.m
            kotlin.ResultKt.a(r10)     // Catch: java.lang.Throwable -> L2f java.lang.Exception -> L31 dl.K0 -> L33 com.google.android.recaptcha.internal.C2592y3 -> L35
            goto L5d
        L2f:
            r9 = move-exception
            goto L70
        L31:
            r10 = move-exception
            goto L74
        L33:
            r10 = move-exception
            goto L86
        L35:
            r10 = move-exception
            goto L98
        L38:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L40:
            kotlin.ResultKt.a(r10)
            com.google.android.recaptcha.internal.o4 r10 = new com.google.android.recaptcha.internal.o4
            com.google.android.recaptcha.internal.P r3 = r9.f32808b
            int r3 = r8.f32661c
            java.lang.Integer r6 = r8.f32660b
            r10.<init>(r9, r3, r6)
            Cj.i r9 = r8.f32659a     // Catch: java.lang.Throwable -> L2f java.lang.Exception -> L6a dl.K0 -> L6c com.google.android.recaptcha.internal.C2592y3 -> L6e
            r1.m = r10     // Catch: java.lang.Throwable -> L2f java.lang.Exception -> L6a dl.K0 -> L6c com.google.android.recaptcha.internal.C2592y3 -> L6e
            r1.f32643l = r5     // Catch: java.lang.Throwable -> L2f java.lang.Exception -> L6a dl.K0 -> L6c com.google.android.recaptcha.internal.C2592y3 -> L6e
            java.lang.Object r9 = r9.invoke(r10, r1)     // Catch: java.lang.Throwable -> L2f java.lang.Exception -> L6a dl.K0 -> L6c com.google.android.recaptcha.internal.C2592y3 -> L6e
            if (r9 == r2) goto L69
            r7 = r10
            r10 = r9
            r9 = r7
        L5d:
            com.google.android.recaptcha.internal.x4 r1 = r9.f32567a     // Catch: java.lang.Throwable -> L2f java.lang.Exception -> L31 dl.K0 -> L33 com.google.android.recaptcha.internal.C2592y3 -> L35
            r2 = 3
            com.google.android.recaptcha.internal.a1 r2 = r9.b(r2)     // Catch: java.lang.Throwable -> L2f java.lang.Exception -> L31 dl.K0 -> L33 com.google.android.recaptcha.internal.C2592y3 -> L35
            r3 = 0
            r1.b(r2, r3)     // Catch: java.lang.Throwable -> L2f java.lang.Exception -> L31 dl.K0 -> L33 com.google.android.recaptcha.internal.C2592y3 -> L35
            return r10
        L69:
            return r2
        L6a:
            r9 = move-exception
            goto L71
        L6c:
            r9 = move-exception
            goto L83
        L6e:
            r9 = move-exception
            goto L95
        L70:
            throw r9
        L71:
            r7 = r10
            r10 = r9
            r9 = r7
        L74:
            com.google.android.recaptcha.internal.y3 r1 = new com.google.android.recaptcha.internal.y3
            com.google.android.recaptcha.internal.x3 r2 = com.google.android.recaptcha.internal.C2583x3.f32761b
            java.lang.String r10 = r10.getMessage()
            r1.<init>(r0, r2, r10, r4)
            r9.a(r1)
            throw r1
        L83:
            r7 = r10
            r10 = r9
            r9 = r7
        L86:
            com.google.android.recaptcha.internal.y3 r1 = new com.google.android.recaptcha.internal.y3
            com.google.android.recaptcha.internal.x3 r2 = com.google.android.recaptcha.internal.C2583x3.f32762c
            java.lang.String r10 = r10.getMessage()
            r1.<init>(r0, r2, r10, r4)
            r9.a(r1)
            throw r1
        L95:
            r7 = r10
            r10 = r9
            r9 = r7
        L98:
            r9.a(r10)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.recaptcha.internal.C2548t4.a(com.google.android.recaptcha.internal.x4, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
