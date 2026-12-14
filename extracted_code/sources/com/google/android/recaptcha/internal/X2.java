package com.google.android.recaptcha.internal;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* loaded from: classes3.dex */
public final class X2 extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f32124j;

    /* renamed from: k, reason: collision with root package name */
    public int f32125k;

    /* renamed from: l, reason: collision with root package name */
    public /* synthetic */ Object f32126l;
    public final /* synthetic */ Y2 m;
    public final /* synthetic */ String n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ C2501o1 f32127o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ X2(Y2 y22, String str, C2501o1 c2501o1, Continuation continuation, int i10) {
        super(2, continuation);
        this.f32124j = i10;
        this.m = y22;
        this.n = str;
        this.f32127o = c2501o1;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        switch (this.f32124j) {
            case 0:
                X2 x22 = new X2(this.m, this.n, this.f32127o, continuation, 0);
                x22.f32126l = obj;
                return x22;
            default:
                X2 x23 = new X2(this.m, this.n, this.f32127o, continuation, 1);
                x23.f32126l = obj;
                return x23;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.f32124j) {
            case 0:
                return ((X2) create((C2504o4) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            default:
                return ((X2) create((C2584x4) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x0087, code lost:
    
        if (r11 != r0) goto L29;
     */
    /* JADX WARN: Type inference failed for: r11v7, types: [Cj.i, kotlin.jvm.functions.Function2] */
    @Override // Cj.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            int r0 = r10.f32124j
            switch(r0) {
                case 0: goto L5c;
                default: goto L5;
            }
        L5:
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r0 = r10.f32125k
            com.google.android.recaptcha.internal.Y2 r3 = r10.m
            r8 = 1
            if (r0 == 0) goto L1d
            if (r0 == r8) goto L16
            kotlin.ResultKt.a(r11)
            goto L58
        L16:
            kotlin.ResultKt.a(r11)     // Catch: java.lang.Exception -> L1a
            goto L4a
        L1a:
            r0 = move-exception
            r11 = r0
            goto L4e
        L1d:
            kotlin.ResultKt.a(r11)
            java.lang.Object r11 = r10.f32126l
            com.google.android.recaptcha.internal.x4 r11 = (com.google.android.recaptcha.internal.C2584x4) r11
            int r0 = r3.b()     // Catch: java.lang.Exception -> L1a
            java.lang.Integer r9 = new java.lang.Integer     // Catch: java.lang.Exception -> L1a
            r9.<init>(r0)     // Catch: java.lang.Exception -> L1a
            com.google.android.recaptcha.internal.X2 r2 = new com.google.android.recaptcha.internal.X2     // Catch: java.lang.Exception -> L1a
            java.lang.String r4 = r10.n     // Catch: java.lang.Exception -> L1a
            com.google.android.recaptcha.internal.o1 r5 = r10.f32127o     // Catch: java.lang.Exception -> L1a
            r6 = 0
            r7 = 0
            r2.<init>(r3, r4, r5, r6, r7)     // Catch: java.lang.Exception -> L1a
            r10.f32125k = r8     // Catch: java.lang.Exception -> L1a
            r11.getClass()     // Catch: java.lang.Exception -> L1a
            com.google.android.recaptcha.internal.t4 r0 = new com.google.android.recaptcha.internal.t4     // Catch: java.lang.Exception -> L1a
            r4 = 37
            r0.<init>(r4, r2, r9)     // Catch: java.lang.Exception -> L1a
            java.lang.Object r11 = r0.a(r11, r10)     // Catch: java.lang.Exception -> L1a
            if (r11 == r1) goto L5b
        L4a:
            com.google.android.recaptcha.internal.Z2 r11 = (com.google.android.recaptcha.internal.Z2) r11     // Catch: java.lang.Exception -> L1a
            r1 = r11
            goto L5b
        L4e:
            r0 = 2
            r10.f32125k = r0
            com.google.android.recaptcha.internal.V2 r11 = r3.a(r11)
            if (r11 != r1) goto L58
            goto L5b
        L58:
            r1 = r11
            com.google.android.recaptcha.internal.Z2 r1 = (com.google.android.recaptcha.internal.Z2) r1
        L5b:
            return r1
        L5c:
            java.lang.Object r0 = Bj.h.getCOROUTINE_SUSPENDED()
            int r1 = r10.f32125k
            r2 = 1
            if (r1 == 0) goto L73
            if (r1 == r2) goto L6b
            kotlin.ResultKt.a(r11)
            goto L9c
        L6b:
            java.lang.Object r1 = r10.f32126l
            com.google.android.recaptcha.internal.o4 r1 = (com.google.android.recaptcha.internal.C2504o4) r1
            kotlin.ResultKt.a(r11)
            goto L89
        L73:
            kotlin.ResultKt.a(r11)
            java.lang.Object r11 = r10.f32126l
            r1 = r11
            com.google.android.recaptcha.internal.o4 r1 = (com.google.android.recaptcha.internal.C2504o4) r1
            r10.f32126l = r1
            r10.f32125k = r2
            com.google.android.recaptcha.internal.Y2 r11 = r10.m
            com.google.android.recaptcha.internal.o1 r2 = r10.f32127o
            com.google.android.recaptcha.internal.u4 r11 = r11.c(r2)
            if (r11 == r0) goto L9b
        L89:
            com.google.android.recaptcha.internal.u4 r11 = (com.google.android.recaptcha.internal.C2557u4) r11
            r2 = 0
            r10.f32126l = r2
            r2 = 2
            r10.f32125k = r2
            com.google.android.recaptcha.internal.x4 r1 = r1.f32567a
            Cj.i r11 = r11.f32679a
            java.lang.Object r11 = r11.invoke(r1, r10)
            if (r11 != r0) goto L9c
        L9b:
            r11 = r0
        L9c:
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.recaptcha.internal.X2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
