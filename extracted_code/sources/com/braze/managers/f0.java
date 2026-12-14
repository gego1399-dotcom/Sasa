package com.braze.managers;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes3.dex */
public final /* synthetic */ class f0 extends kotlin.jvm.internal.i implements Function1 {
    public f0(g0 g0Var) {
        super(1, 0, g0.class, g0Var, "onConnectionFailed", "onConnectionFailed(Ljava/lang/Integer;)V");
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ((g0) this.receiver).a((Integer) obj);
        return Unit.INSTANCE;
    }
}
