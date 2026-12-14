package com.google.android.recaptcha.internal;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;

/* renamed from: com.google.android.recaptcha.internal.h4, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2441h4 extends Cj.i implements Function2 {

    /* renamed from: j, reason: collision with root package name */
    public Ref.ObjectRef f32367j;

    /* renamed from: k, reason: collision with root package name */
    public int f32368k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ long f32369l;
    public final /* synthetic */ D3 m;
    public final /* synthetic */ C2504o4 n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ M1 f32370o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2441h4(long j10, D3 d32, C2504o4 c2504o4, M1 m12, Continuation continuation) {
        super(2, continuation);
        this.f32369l = j10;
        this.m = d32;
        this.n = c2504o4;
        this.f32370o = m12;
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new C2441h4(this.f32369l, this.m, this.n, this.f32370o, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((C2441h4) create((dl.G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:17:? A[RETURN, SYNTHETIC] */
    @Override // Cj.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            java.lang.Object r0 = Bj.h.getCOROUTINE_SUSPENDED()
            int r1 = r10.f32368k
            com.google.android.recaptcha.internal.D3 r4 = r10.m
            if (r1 == 0) goto L16
            kotlin.jvm.internal.Ref$ObjectRef r1 = r10.f32367j
            kotlin.ResultKt.a(r11)     // Catch: java.lang.Throwable -> L10 java.lang.Exception -> L13
            goto L3d
        L10:
            r0 = move-exception
            r11 = r0
            goto L44
        L13:
            r0 = move-exception
            r11 = r0
            goto L46
        L16:
            kotlin.ResultKt.a(r11)
            kotlin.jvm.internal.Ref$ObjectRef r6 = new kotlin.jvm.internal.Ref$ObjectRef
            r6.<init>()
            long r8 = r10.f32369l     // Catch: java.lang.Throwable -> L10 java.lang.Exception -> L41
            com.google.android.recaptcha.internal.g4 r2 = new com.google.android.recaptcha.internal.g4     // Catch: java.lang.Throwable -> L10 java.lang.Exception -> L41
            com.google.android.recaptcha.internal.o4 r3 = r10.n     // Catch: java.lang.Throwable -> L10 java.lang.Exception -> L41
            com.google.android.recaptcha.internal.M1 r5 = r10.f32370o     // Catch: java.lang.Throwable -> L10 java.lang.Exception -> L41
            r7 = 0
            r2.<init>(r3, r4, r5, r6, r7)     // Catch: java.lang.Throwable -> L10 java.lang.Exception -> L41
            r10.f32367j = r6     // Catch: java.lang.Throwable -> L10 java.lang.Exception -> L41
            r11 = 1
            r10.f32368k = r11     // Catch: java.lang.Throwable -> L10 java.lang.Exception -> L41
            a0.Z r11 = new a0.Z     // Catch: java.lang.Throwable -> L10 java.lang.Exception -> L41
            r1 = 0
            r3 = 1
            r11.<init>(r3, r1, r2)     // Catch: java.lang.Throwable -> L10 java.lang.Exception -> L41
            java.lang.Object r11 = dl.N0.b(r8, r11, r10)     // Catch: java.lang.Throwable -> L10 java.lang.Exception -> L41
            if (r11 == r0) goto L40
            r1 = r6
        L3d:
            com.google.android.recaptcha.internal.N1 r11 = (com.google.android.recaptcha.internal.N1) r11     // Catch: java.lang.Throwable -> L10 java.lang.Exception -> L13
            return r11
        L40:
            return r0
        L41:
            r0 = move-exception
            r11 = r0
            goto L45
        L44:
            throw r11
        L45:
            r1 = r6
        L46:
            r11.getMessage()
            java.lang.Object r0 = r1.f50892a
            com.google.android.recaptcha.internal.y3 r0 = (com.google.android.recaptcha.internal.C2592y3) r0
            if (r0 != 0) goto L53
            com.google.android.recaptcha.internal.y3 r0 = com.google.android.recaptcha.internal.D3.c(r4, r11)
        L53:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.recaptcha.internal.C2441h4.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
