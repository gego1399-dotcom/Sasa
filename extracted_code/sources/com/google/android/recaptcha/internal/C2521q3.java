package com.google.android.recaptcha.internal;

import java.util.Locale;
import java.util.Optional;

/* renamed from: com.google.android.recaptcha.internal.q3, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2521q3 extends Exception {
    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C2521q3(com.google.android.recaptcha.internal.EnumC2377a3 r5, com.google.android.recaptcha.internal.E2 r6, long r7) {
        /*
            r4 = this;
            java.util.Locale r0 = java.util.Locale.US
            r1 = 3
            java.lang.Object[] r1 = new java.lang.Object[r1]
            long r2 = r5.f32165a
            java.lang.Long r5 = java.lang.Long.valueOf(r2)
            r2 = 0
            r1[r2] = r5
            long r2 = r6.f31630a
            java.lang.Long r5 = java.lang.Long.valueOf(r2)
            r2 = 1
            r1[r2] = r5
            java.lang.Long r5 = java.lang.Long.valueOf(r7)
            r7 = 2
            r1[r7] = r5
            java.lang.String r7 = "bk3t6gFTc30="
            java.lang.String r7 = com.google.android.recaptcha.internal.A6.a(r7)
            java.lang.String r7 = java.lang.String.format(r0, r7, r1)
            r4.<init>(r7)
            java.util.Optional.of(r6)
            java.util.Optional.of(r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.recaptcha.internal.C2521q3.<init>(com.google.android.recaptcha.internal.a3, com.google.android.recaptcha.internal.E2, long):void");
    }

    public C2521q3(EnumC2377a3 enumC2377a3, Exception exc) {
        super(String.format(Locale.US, A6.a("bk0="), Long.valueOf(enumC2377a3.f32165a)), exc);
        Optional.empty();
        Optional.empty();
    }
}
