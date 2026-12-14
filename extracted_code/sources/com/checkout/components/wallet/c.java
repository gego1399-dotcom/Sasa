package com.checkout.components.wallet;

import com.google.android.gms.tasks.Task;
import i.AbstractC3615b;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final /* synthetic */ class c extends kotlin.jvm.internal.i implements Function1 {
    public c(AbstractC3615b abstractC3615b) {
        super(1, 0, AbstractC3615b.class, abstractC3615b, "launch", "launch(Ljava/lang/Object;)V");
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Task p02 = (Task) obj;
        Intrinsics.d(p02, "p0");
        ((AbstractC3615b) this.receiver).a(p02);
        return Unit.INSTANCE;
    }
}
