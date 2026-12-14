package com.shakebugs.shake.internal;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.shakebugs.shake.internal.r1, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C2785r1 extends v8 {

    /* renamed from: b, reason: collision with root package name */
    private final C2761l0 f41019b;

    /* renamed from: c, reason: collision with root package name */
    private final ia f41020c;

    public C2785r1(C2761l0 chatWebSocket, ia userRepository) {
        Intrinsics.d(chatWebSocket, "chatWebSocket");
        Intrinsics.d(userRepository, "userRepository");
        this.f41019b = chatWebSocket;
        this.f41020c = userRepository;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    @Override // com.shakebugs.shake.internal.v8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object a(kotlin.Unit r4, kotlin.coroutines.Continuation r5) {
        /*
            r3 = this;
            boolean r4 = r5 instanceof com.shakebugs.shake.internal.R1
            if (r4 == 0) goto L13
            r4 = r5
            com.shakebugs.shake.internal.R1 r4 = (com.shakebugs.shake.internal.R1) r4
            int r0 = r4.m
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r0 & r1
            if (r2 == 0) goto L13
            int r0 = r0 - r1
            r4.m = r0
            goto L18
        L13:
            com.shakebugs.shake.internal.R1 r4 = new com.shakebugs.shake.internal.R1
            r4.<init>(r3, r5)
        L18:
            java.lang.Object r5 = r4.f40208k
            java.lang.Object r0 = Bj.h.getCOROUTINE_SUSPENDED()
            int r1 = r4.m
            r2 = 1
            if (r1 == 0) goto L33
            if (r1 != r2) goto L2b
            com.shakebugs.shake.internal.r1 r4 = r4.f40207j
            kotlin.ResultKt.a(r5)
            goto L44
        L2b:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L33:
            kotlin.ResultKt.a(r5)
            com.shakebugs.shake.internal.ia r5 = r3.f41020c
            r4.f40207j = r3
            r4.m = r2
            java.lang.Object r5 = r5.d(r4)
            if (r5 != r0) goto L43
            return r0
        L43:
            r4 = r3
        L44:
            com.shakebugs.shake.internal.domain.models.User r5 = (com.shakebugs.shake.internal.domain.models.User) r5
            if (r5 == 0) goto L4d
            java.lang.String r5 = r5.getUserId()
            goto L4e
        L4d:
            r5 = 0
        L4e:
            if (r5 == 0) goto L5c
            int r5 = r5.length()
            if (r5 != 0) goto L57
            goto L5c
        L57:
            com.shakebugs.shake.internal.l0 r4 = r4.f41019b
            r4.a()
        L5c:
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.shakebugs.shake.internal.C2785r1.a(kotlin.Unit, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
