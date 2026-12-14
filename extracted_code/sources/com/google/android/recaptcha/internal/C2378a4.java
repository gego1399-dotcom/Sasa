package com.google.android.recaptcha.internal;

import a0.C1064S;
import dl.C3067t;
import fd.C3301c;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.google.android.recaptcha.internal.a4, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2378a4 implements InterfaceC2405d4 {

    /* renamed from: b, reason: collision with root package name */
    public C2592y3 f32167b;

    /* renamed from: c, reason: collision with root package name */
    public C2554u1 f32168c;

    /* renamed from: e, reason: collision with root package name */
    public final B9.q f32170e;

    /* renamed from: f, reason: collision with root package name */
    public final E3 f32171f;

    /* renamed from: a, reason: collision with root package name */
    public C3067t f32166a = dl.J.a();

    /* renamed from: d, reason: collision with root package name */
    public C2396c4 f32169d = C2396c4.f32220a;

    public C2378a4(E3 e32, B9.q qVar) {
        this.f32171f = e32;
        this.f32170e = qVar;
    }

    public static final boolean c(Exception exc) {
        if (!(exc instanceof C2592y3)) {
            return true;
        }
        C2583x3 c2583x3 = ((C2592y3) exc).f32824a;
        return (Intrinsics.areEqual(c2583x3, C2583x3.f32731D0) || Intrinsics.areEqual(c2583x3, C2583x3.f32733E0) || Intrinsics.areEqual(c2583x3, C2583x3.f32735F0)) ? false : true;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object d(com.google.android.recaptcha.internal.C2378a4 r6, com.google.android.recaptcha.internal.X3 r7, Cj.c r8) {
        /*
            boolean r0 = r8 instanceof com.google.android.recaptcha.internal.W3
            if (r0 == 0) goto L13
            r0 = r8
            com.google.android.recaptcha.internal.W3 r0 = (com.google.android.recaptcha.internal.W3) r0
            int r1 = r0.f32115l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f32115l = r1
            goto L18
        L13:
            com.google.android.recaptcha.internal.W3 r0 = new com.google.android.recaptcha.internal.W3
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r6 = r0.f32113j
            java.lang.Object r8 = Bj.h.getCOROUTINE_SUSPENDED()
            int r1 = r0.f32115l
            r2 = 1
            if (r1 == 0) goto L33
            if (r1 != r2) goto L2b
            com.google.android.recaptcha.internal.i0 r7 = r0.m
            kotlin.ResultKt.a(r6)
            goto L48
        L2b:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L33:
            kotlin.ResultKt.a(r6)
            com.google.android.recaptcha.internal.i0 r6 = new com.google.android.recaptcha.internal.i0
            r1 = 11
            r6.<init>(r1)
            r0.m = r6
            r0.f32115l = r2
            java.lang.Object r7 = r7.invoke(r0)
            if (r7 == r8) goto L87
            r7 = r6
        L48:
            java.lang.Object r6 = r7.f32377a
            com.google.android.recaptcha.internal.W4 r6 = (com.google.android.recaptcha.internal.W4) r6
            r6.getClass()
            long r0 = java.lang.System.nanoTime()
            boolean r8 = r6.f32116a
            java.lang.String r2 = "This stopwatch is already stopped."
            com.google.android.recaptcha.internal.M6.r(r2, r8)
            r8 = 0
            r6.f32116a = r8
            long r2 = r6.f32117b
            long r4 = r6.f32118c
            long r0 = r0 - r4
            long r0 = r0 + r2
            r6.f32117b = r0
            java.util.concurrent.TimeUnit r6 = java.util.concurrent.TimeUnit.MILLISECONDS
            java.lang.Object r7 = r7.f32377a
            com.google.android.recaptcha.internal.W4 r7 = (com.google.android.recaptcha.internal.W4) r7
            boolean r8 = r7.f32116a
            if (r8 == 0) goto L7a
            long r0 = java.lang.System.nanoTime()
            long r2 = r7.f32118c
            long r0 = r0 - r2
            long r7 = r7.f32117b
            long r0 = r0 + r7
            goto L7c
        L7a:
            long r0 = r7.f32117b
        L7c:
            java.util.concurrent.TimeUnit r7 = java.util.concurrent.TimeUnit.NANOSECONDS
            long r6 = r6.convert(r0, r7)
            java.lang.Long r8 = new java.lang.Long
            r8.<init>(r6)
        L87:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.recaptcha.internal.C2378a4.d(com.google.android.recaptcha.internal.a4, com.google.android.recaptcha.internal.X3, Cj.c):java.lang.Object");
    }

    @Override // com.google.android.recaptcha.internal.InterfaceC2405d4
    public final C2557u4 a(long j10, T3 t32) {
        return new C2557u4(new Z3(this, j10, null, 0));
    }

    @Override // com.google.android.recaptcha.internal.InterfaceC2405d4
    public final C2557u4 b(String str, C3301c c3301c, long j10) {
        return new C2557u4(new C1064S(this, j10, str, c3301c, null));
    }
}
