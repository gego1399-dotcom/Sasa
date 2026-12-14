package com.shakebugs.shake.internal;

import kotlin.jvm.internal.Intrinsics;
import mj.InterfaceC4326a;

/* loaded from: classes4.dex */
public final class w4 implements InterfaceC4326a {

    /* renamed from: a, reason: collision with root package name */
    private final C2806x1 f41373a;

    public w4(C2806x1 fetchTicketsUseCase) {
        Intrinsics.d(fetchTicketsUseCase, "fetchTicketsUseCase");
        this.f41373a = fetchTicketsUseCase;
    }

    @Override // mj.InterfaceC4326a
    public void call(Object... args) {
        Intrinsics.d(args, "args");
        AbstractC2797u1.a(this.f41373a, null, 1, null);
    }
}
