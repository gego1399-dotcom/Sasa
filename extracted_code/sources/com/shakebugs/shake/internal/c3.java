package com.shakebugs.shake.internal;

import B.C0133e0;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class c3 extends AbstractC2797u1 {

    /* renamed from: b, reason: collision with root package name */
    private final C2806x1 f40359b;

    /* renamed from: c, reason: collision with root package name */
    private final n9 f40360c;

    public c3(C2806x1 fetchTicketsUseCase, n9 ticketRepository) {
        Intrinsics.d(fetchTicketsUseCase, "fetchTicketsUseCase");
        Intrinsics.d(ticketRepository, "ticketRepository");
        this.f40359b = fetchTicketsUseCase;
        this.f40360c = ticketRepository;
    }

    @Override // com.shakebugs.shake.internal.AbstractC2797u1
    public /* bridge */ /* synthetic */ Object a(Object obj) {
        a((Unit) obj);
        return Unit.INSTANCE;
    }

    public void a(Unit unit) {
        dl.J.x(a(), null, null, new C0133e0(this, null, 17), 3);
    }
}
