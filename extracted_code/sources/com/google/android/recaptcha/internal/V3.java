package com.google.android.recaptcha.internal;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import nl.InterfaceC4450a;

/* loaded from: classes3.dex */
public final class V3 extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public InterfaceC4450a f32093j;

    /* renamed from: k, reason: collision with root package name */
    public P f32094k;

    /* renamed from: l, reason: collision with root package name */
    public D3 f32095l;
    public String m;
    public long n;

    /* renamed from: o, reason: collision with root package name */
    public int f32096o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ D3 f32097p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ P f32098q;

    /* renamed from: r, reason: collision with root package name */
    public final /* synthetic */ String f32099r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ long f32100s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public V3(D3 d32, P p10, String str, long j10, Continuation continuation) {
        super(2, continuation);
        this.f32097p = d32;
        this.f32098q = p10;
        this.f32099r = str;
        this.f32100s = j10;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new V3(this.f32097p, this.f32098q, this.f32099r, this.f32100s, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((V3) create((dl.G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x008e, code lost:
    
        if (r3 != r0) goto L24;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1, types: [nl.a] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v5, types: [nl.a] */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r8v1, types: [nl.a] */
    @Override // Cj.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r19) {
        /*
            r18 = this;
            r1 = r18
            java.lang.Object r0 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r1.f32096o
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L2d
            if (r2 == r3) goto L1a
            nl.a r2 = r1.f32093j
            kotlin.ResultKt.a(r19)     // Catch: java.lang.Throwable -> L17
            r3 = r19
            goto L90
        L17:
            r0 = move-exception
            goto L96
        L1a:
            long r2 = r1.n
            java.lang.String r5 = r1.m
            com.google.android.recaptcha.internal.D3 r6 = r1.f32095l
            com.google.android.recaptcha.internal.P r7 = r1.f32094k
            nl.a r8 = r1.f32093j
            kotlin.ResultKt.a(r19)
            r13 = r2
            r2 = r8
        L29:
            r12 = r5
            r11 = r6
            r15 = r7
            goto L50
        L2d:
            kotlin.ResultKt.a(r19)
            com.google.android.recaptcha.internal.D3 r6 = r1.f32097p
            java.lang.Object r2 = r6.f31587c
            nl.c r2 = (nl.C4452c) r2
            r1.f32093j = r2
            com.google.android.recaptcha.internal.P r7 = r1.f32098q
            r1.f32094k = r7
            r1.f32095l = r6
            java.lang.String r5 = r1.f32099r
            r1.m = r5
            long r8 = r1.f32100s
            r1.n = r8
            r1.f32096o = r3
            java.lang.Object r3 = r2.a(r1)
            if (r3 == r0) goto L9a
            r13 = r8
            goto L29
        L50:
            com.google.android.recaptcha.internal.P r3 = com.google.android.recaptcha.internal.P.f31901g     // Catch: java.lang.Throwable -> L17
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r15, r3)     // Catch: java.lang.Throwable -> L17
            r5 = 2
            if (r3 == 0) goto L5b
            r3 = 3
            goto L66
        L5b:
            com.google.android.recaptcha.internal.P r3 = com.google.android.recaptcha.internal.P.f31902h     // Catch: java.lang.Throwable -> L17
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r15, r3)     // Catch: java.lang.Throwable -> L17
            if (r3 == 0) goto L65
            r3 = 4
            goto L66
        L65:
            r3 = r5
        L66:
            java.lang.Object r6 = r11.f31586b     // Catch: java.lang.Throwable -> L17
            B9.g r6 = (B9.g) r6     // Catch: java.lang.Throwable -> L17
            java.lang.Object r7 = r6.f1729c     // Catch: java.lang.Throwable -> L17
            com.google.android.recaptcha.internal.l4 r7 = (com.google.android.recaptcha.internal.C2477l4) r7     // Catch: java.lang.Throwable -> L17
            java.lang.Object r6 = r6.f1730d     // Catch: java.lang.Throwable -> L17
            com.google.android.recaptcha.internal.P r6 = (com.google.android.recaptcha.internal.P) r6     // Catch: java.lang.Throwable -> L17
            com.google.android.recaptcha.internal.A2 r10 = new com.google.android.recaptcha.internal.A2     // Catch: java.lang.Throwable -> L17
            r16 = 0
            r17 = 6
            r10.<init>(r11, r12, r13, r15, r16, r17)     // Catch: java.lang.Throwable -> L17
            r1.f32093j = r2     // Catch: java.lang.Throwable -> L17
            r1.f32094k = r4     // Catch: java.lang.Throwable -> L17
            r1.f32095l = r4     // Catch: java.lang.Throwable -> L17
            r1.m = r4     // Catch: java.lang.Throwable -> L17
            r1.f32096o = r5     // Catch: java.lang.Throwable -> L17
            com.google.android.recaptcha.internal.v4 r5 = new com.google.android.recaptcha.internal.v4     // Catch: java.lang.Throwable -> L17
            r5.<init>(r7, r6, r12, r3)     // Catch: java.lang.Throwable -> L17
            java.lang.Object r3 = r10.invoke(r5, r1)     // Catch: java.lang.Throwable -> L17
            if (r3 == r0) goto L9a
        L90:
            com.google.android.recaptcha.internal.S3 r3 = (com.google.android.recaptcha.internal.S3) r3     // Catch: java.lang.Throwable -> L17
            r2.c(r4)
            return r3
        L96:
            r2.c(r4)
            throw r0
        L9a:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.recaptcha.internal.V3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
