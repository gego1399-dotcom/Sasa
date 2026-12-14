package com.shakebugs.shake.internal;

import B.C0133e0;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class e6 extends AbstractC2797u1 {

    /* renamed from: b, reason: collision with root package name */
    private final InterfaceC2776p f40473b;

    /* renamed from: c, reason: collision with root package name */
    private final la f40474c;

    public e6(InterfaceC2776p appRepository, la userUseCaseExecutor) {
        Intrinsics.d(appRepository, "appRepository");
        Intrinsics.d(userUseCaseExecutor, "userUseCaseExecutor");
        this.f40473b = appRepository;
        this.f40474c = userUseCaseExecutor;
    }

    @Override // com.shakebugs.shake.internal.AbstractC2797u1
    public /* bridge */ /* synthetic */ Object a(Object obj) {
        a((Unit) obj);
        return Unit.INSTANCE;
    }

    public void a(Unit unit) {
        dl.J.x(a(), null, null, new C0133e0(this, null, 18), 3);
    }
}
