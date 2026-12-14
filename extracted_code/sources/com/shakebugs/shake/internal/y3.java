package com.shakebugs.shake.internal;

import B.C0133e0;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class y3 extends AbstractC2797u1 {

    /* renamed from: b, reason: collision with root package name */
    private final n9 f41437b;

    /* renamed from: c, reason: collision with root package name */
    private int f41438c;

    public y3(n9 ticketRepository) {
        Intrinsics.d(ticketRepository, "ticketRepository");
        this.f41437b = ticketRepository;
    }

    public final int b() {
        return this.f41438c;
    }

    @Override // com.shakebugs.shake.internal.AbstractC2797u1
    public /* bridge */ /* synthetic */ Object a(Object obj) {
        a((Unit) obj);
        return Unit.INSTANCE;
    }

    public final void a(int i10) {
        this.f41438c = i10;
    }

    public void a(Unit unit) {
        dl.J.x(a(), null, null, new C0133e0(this, null, 26), 3);
    }
}
