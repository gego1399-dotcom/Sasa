package com.shakebugs.shake.internal;

import kotlin.jvm.internal.Intrinsics;
import mj.InterfaceC4326a;

/* renamed from: com.shakebugs.shake.internal.g0, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C2741g0 implements InterfaceC4326a {

    /* renamed from: a, reason: collision with root package name */
    private final C2806x1 f40532a;

    /* renamed from: b, reason: collision with root package name */
    private int f40533b;

    public C2741g0(C2806x1 fetchTicketsUseCase) {
        Intrinsics.d(fetchTicketsUseCase, "fetchTicketsUseCase");
        this.f40532a = fetchTicketsUseCase;
    }

    public final void a() {
        this.f40533b = 0;
    }

    @Override // mj.InterfaceC4326a
    public void call(Object... args) {
        Intrinsics.d(args, "args");
        int i10 = this.f40533b + 1;
        this.f40533b = i10;
        if (i10 > 1) {
            AbstractC2797u1.a(this.f40532a, null, 1, null);
        }
    }
}
