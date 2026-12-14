package com.shakebugs.shake.internal;

import B.C0133e0;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.shakebugs.shake.internal.x1, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C2806x1 extends AbstractC2797u1 {

    /* renamed from: b, reason: collision with root package name */
    private final sa f41392b;

    /* renamed from: c, reason: collision with root package name */
    private final n9 f41393c;

    /* renamed from: d, reason: collision with root package name */
    private final ia f41394d;

    /* renamed from: e, reason: collision with root package name */
    private final C2786r2 f41395e;

    /* renamed from: f, reason: collision with root package name */
    private final o8 f41396f;

    public C2806x1(sa fetchTimestampStorage, n9 ticketRepository, ia userRepository, C2786r2 firebaseTokenStorage, o8 showChatNotificationUseCase) {
        Intrinsics.d(fetchTimestampStorage, "fetchTimestampStorage");
        Intrinsics.d(ticketRepository, "ticketRepository");
        Intrinsics.d(userRepository, "userRepository");
        Intrinsics.d(firebaseTokenStorage, "firebaseTokenStorage");
        Intrinsics.d(showChatNotificationUseCase, "showChatNotificationUseCase");
        this.f41392b = fetchTimestampStorage;
        this.f41393c = ticketRepository;
        this.f41394d = userRepository;
        this.f41395e = firebaseTokenStorage;
        this.f41396f = showChatNotificationUseCase;
    }

    @Override // com.shakebugs.shake.internal.AbstractC2797u1
    public /* bridge */ /* synthetic */ Object a(Object obj) {
        a((Unit) obj);
        return Unit.INSTANCE;
    }

    public void a(Unit unit) {
        dl.J.x(a(), null, null, new C0133e0(this, null, 25), 3);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x00d1, code lost:
    
        if (r5.a(r4, r2, r0) != r1) goto L43;
     */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(kotlin.coroutines.Continuation r12) {
        /*
            Method dump skipped, instructions count: 218
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.shakebugs.shake.internal.C2806x1.a(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(java.lang.String r6, java.util.List r7, kotlin.coroutines.Continuation r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof com.shakebugs.shake.internal.K2
            if (r0 == 0) goto L13
            r0 = r8
            com.shakebugs.shake.internal.K2 r0 = (com.shakebugs.shake.internal.K2) r0
            int r1 = r0.f40134o
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f40134o = r1
            goto L18
        L13:
            com.shakebugs.shake.internal.K2 r0 = new com.shakebugs.shake.internal.K2
            r0.<init>(r5, r8)
        L18:
            java.lang.Object r8 = r0.m
            java.lang.Object r1 = Bj.h.getCOROUTINE_SUSPENDED()
            int r2 = r0.f40134o
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            java.util.Iterator r6 = r0.f40133l
            java.lang.String r7 = r0.f40132k
            com.shakebugs.shake.internal.x1 r2 = r0.f40131j
            kotlin.ResultKt.a(r8)
            goto L5f
        L2f:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L37:
            kotlin.ResultKt.a(r8)
            boolean r8 = r7.isEmpty()
            if (r8 != 0) goto L84
            com.shakebugs.shake.internal.r2 r8 = r5.f41395e
            java.lang.String r8 = r8.b()
            if (r8 == 0) goto L57
            int r8 = r8.length()
            if (r8 != 0) goto L4f
            goto L57
        L4f:
            java.lang.String r6 = "Push notifications are enabled. Skipping default chat notifications."
            com.shakebugs.shake.internal.d4.a(r6)
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        L57:
            java.util.Iterator r7 = r7.iterator()
            r2 = r7
            r7 = r6
            r6 = r2
            r2 = r5
        L5f:
            boolean r8 = r6.hasNext()
            if (r8 == 0) goto L84
            java.lang.Object r8 = r6.next()
            com.shakebugs.shake.chat.ChatNotification r8 = (com.shakebugs.shake.chat.ChatNotification) r8
            r8.setUserId(r7)
            com.shakebugs.shake.internal.o8$a r4 = new com.shakebugs.shake.internal.o8$a
            r4.<init>(r8)
            com.shakebugs.shake.internal.o8 r8 = r2.f41396f
            r0.f40131j = r2
            r0.f40132k = r7
            r0.f40133l = r6
            r0.f40134o = r3
            java.lang.Object r8 = r8.a(r4, r0)
            if (r8 != r1) goto L5f
            return r1
        L84:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.shakebugs.shake.internal.C2806x1.a(java.lang.String, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
