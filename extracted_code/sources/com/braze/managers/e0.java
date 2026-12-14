package com.braze.managers;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes3.dex */
public final /* synthetic */ class e0 extends kotlin.jvm.internal.i implements Function0 {
    public e0(g0 g0Var) {
        super(0, 0, g0.class, g0Var, "onConnectionSuccess", "onConnectionSuccess()V");
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ((g0) this.receiver).g();
        return Unit.INSTANCE;
    }
}
