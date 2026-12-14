package com.shakebugs.shake.internal;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class ca extends v8 {

    /* renamed from: b, reason: collision with root package name */
    private final ia f40378b;

    /* renamed from: c, reason: collision with root package name */
    private final n9 f40379c;

    /* renamed from: d, reason: collision with root package name */
    private final sa f40380d;

    /* renamed from: e, reason: collision with root package name */
    private final C2785r1 f40381e;

    /* renamed from: f, reason: collision with root package name */
    private final C2765m0 f40382f;

    public ca(ia userRepository, n9 ticketRepository, sa fetchTimestampStorage, C2785r1 disconnectChatUseCase, C2765m0 clearChatNotificationsUseCase) {
        Intrinsics.d(userRepository, "userRepository");
        Intrinsics.d(ticketRepository, "ticketRepository");
        Intrinsics.d(fetchTimestampStorage, "fetchTimestampStorage");
        Intrinsics.d(disconnectChatUseCase, "disconnectChatUseCase");
        Intrinsics.d(clearChatNotificationsUseCase, "clearChatNotificationsUseCase");
        this.f40378b = userRepository;
        this.f40379c = ticketRepository;
        this.f40380d = fetchTimestampStorage;
        this.f40381e = disconnectChatUseCase;
        this.f40382f = clearChatNotificationsUseCase;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(7:0|1|(2:3|(4:5|6|7|8))|53|6|7|8) */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0034, code lost:
    
        r6 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00cd, code lost:
    
        com.shakebugs.shake.internal.d4.b("Failed to unregister user.", r6);
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x006e A[Catch: Exception -> 0x0034, TryCatch #0 {Exception -> 0x0034, blocks: (B:13:0x002f, B:14:0x00bd, B:18:0x0039, B:19:0x00ae, B:24:0x0040, B:25:0x00a0, B:29:0x0046, B:30:0x0092, B:34:0x004c, B:35:0x0084, B:39:0x0052, B:41:0x006e, B:43:0x0076, B:47:0x0059), top: B:7:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0076 A[Catch: Exception -> 0x0034, TryCatch #0 {Exception -> 0x0034, blocks: (B:13:0x002f, B:14:0x00bd, B:18:0x0039, B:19:0x00ae, B:24:0x0040, B:25:0x00a0, B:29:0x0046, B:30:0x0092, B:34:0x004c, B:35:0x0084, B:39:0x0052, B:41:0x006e, B:43:0x0076, B:47:0x0059), top: B:7:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    @Override // com.shakebugs.shake.internal.v8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object a(kotlin.Unit r6, kotlin.coroutines.Continuation r7) {
        /*
            Method dump skipped, instructions count: 232
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.shakebugs.shake.internal.ca.a(kotlin.Unit, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
