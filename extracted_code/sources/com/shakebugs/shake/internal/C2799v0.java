package com.shakebugs.shake.internal;

import com.shakebugs.shake.internal.domain.models.User;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.shakebugs.shake.internal.v0, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C2799v0 extends AbstractC2797u1 {

    /* renamed from: b, reason: collision with root package name */
    private final C2761l0 f41262b;

    /* renamed from: c, reason: collision with root package name */
    private final ia f41263c;

    public C2799v0(C2761l0 chatWebSocket, ia userRepository) {
        Intrinsics.d(chatWebSocket, "chatWebSocket");
        Intrinsics.d(userRepository, "userRepository");
        this.f41262b = chatWebSocket;
        this.f41263c = userRepository;
    }

    @Override // com.shakebugs.shake.internal.AbstractC2797u1
    public /* bridge */ /* synthetic */ Object a(Object obj) {
        a((Unit) obj);
        return Unit.INSTANCE;
    }

    public void a(Unit unit) {
        User b7 = this.f41263c.b();
        String userId = b7 != null ? b7.getUserId() : null;
        if (userId == null || userId.length() == 0) {
            return;
        }
        this.f41262b.a(userId);
    }
}
