package com.shakebugs.shake.internal;

import com.shakebugs.shake.internal.ea;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.shakebugs.shake.internal.t2, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C2794t2 extends v8 {

    /* renamed from: b, reason: collision with root package name */
    private final ia f41128b;

    public C2794t2(ia userRepository) {
        Intrinsics.d(userRepository, "userRepository");
        this.f41128b = userRepository;
    }

    @Override // com.shakebugs.shake.internal.v8
    public Object a(ea.a aVar, Continuation continuation) {
        return this.f41128b.d(continuation);
    }
}
