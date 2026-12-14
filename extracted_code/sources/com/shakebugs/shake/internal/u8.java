package com.shakebugs.shake.internal;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class u8 extends v8 {

    /* renamed from: b, reason: collision with root package name */
    private final f8 f41250b;

    /* renamed from: c, reason: collision with root package name */
    private final z7 f41251c;

    public u8(f8 shakeReportGenerator, z7 invocationData) {
        Intrinsics.d(shakeReportGenerator, "shakeReportGenerator");
        Intrinsics.d(invocationData, "invocationData");
        this.f41250b = shakeReportGenerator;
        this.f41251c = invocationData;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    @Override // com.shakebugs.shake.internal.v8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object a(kotlin.Unit r10, kotlin.coroutines.Continuation r11) {
        /*
            r9 = this;
            boolean r10 = r11 instanceof com.shakebugs.shake.internal.D2
            if (r10 == 0) goto L14
            r10 = r11
            com.shakebugs.shake.internal.D2 r10 = (com.shakebugs.shake.internal.D2) r10
            int r0 = r10.m
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r0 & r1
            if (r2 == 0) goto L14
            int r0 = r0 - r1
            r10.m = r0
        L12:
            r6 = r10
            goto L1a
        L14:
            com.shakebugs.shake.internal.D2 r10 = new com.shakebugs.shake.internal.D2
            r10.<init>(r9, r11)
            goto L12
        L1a:
            java.lang.Object r10 = r6.f40066k
            java.lang.Object r11 = Bj.h.getCOROUTINE_SUSPENDED()
            int r0 = r6.m
            r1 = 1
            if (r0 == 0) goto L35
            if (r0 != r1) goto L2d
            com.shakebugs.shake.internal.u8 r11 = r6.f40065j
            kotlin.ResultKt.a(r10)
            goto L4e
        L2d:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L35:
            kotlin.ResultKt.a(r10)
            com.shakebugs.shake.internal.f8 r0 = r9.f41250b
            r6.f40065j = r9
            r6.m = r1
            r7 = 28
            r8 = 0
            r1 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            java.lang.Object r10 = com.shakebugs.shake.internal.f8.a(r0, r1, r2, r3, r4, r5, r6, r7, r8)
            if (r10 != r11) goto L4d
            return r11
        L4d:
            r11 = r9
        L4e:
            com.shakebugs.shake.internal.z7 r10 = (com.shakebugs.shake.internal.z7) r10
            com.shakebugs.shake.internal.z7 r11 = r11.f41251c
            java.lang.String r0 = r10.d()
            r11.b(r0)
            java.lang.String r0 = r10.b()
            r11.a(r0)
            com.shakebugs.shake.internal.domain.models.ShakeReport r10 = r10.c()
            r11.a(r10)
            kotlin.Unit r10 = kotlin.Unit.INSTANCE
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.shakebugs.shake.internal.u8.a(kotlin.Unit, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
