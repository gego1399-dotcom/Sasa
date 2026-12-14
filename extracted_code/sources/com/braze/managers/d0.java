package com.braze.managers;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final /* synthetic */ class d0 extends kotlin.jvm.internal.i implements Function1 {
    public d0(g0 g0Var) {
        super(1, 0, g0.class, g0Var, "ingestDustMessages", "ingestDustMessages$android_sdk_base_release(Lcom/braze/models/dust/IDustMessage;)V");
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        com.braze.models.dust.g p02 = (com.braze.models.dust.g) obj;
        Intrinsics.d(p02, "p0");
        ((g0) this.receiver).a(p02);
        return Unit.INSTANCE;
    }
}
