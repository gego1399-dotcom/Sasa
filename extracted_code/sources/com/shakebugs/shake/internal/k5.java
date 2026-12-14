package com.shakebugs.shake.internal;

import gl.InterfaceC3447i;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class k5 extends AbstractC2797u1 {

    /* renamed from: b, reason: collision with root package name */
    private final ia f40761b;

    public k5(ia userRepository) {
        Intrinsics.d(userRepository, "userRepository");
        this.f40761b = userRepository;
    }

    @Override // com.shakebugs.shake.internal.AbstractC2797u1
    public InterfaceC3447i a(Unit unit) {
        return this.f40761b.a();
    }
}
