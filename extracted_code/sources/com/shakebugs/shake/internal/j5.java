package com.shakebugs.shake.internal;

import gl.InterfaceC3447i;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class j5 extends AbstractC2797u1 {

    /* renamed from: b, reason: collision with root package name */
    private final n9 f40734b;

    public j5(n9 ticketRepository) {
        Intrinsics.d(ticketRepository, "ticketRepository");
        this.f40734b = ticketRepository;
    }

    @Override // com.shakebugs.shake.internal.AbstractC2797u1
    public InterfaceC3447i a(Unit unit) {
        return this.f40734b.d();
    }
}
