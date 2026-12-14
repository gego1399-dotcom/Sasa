package com.incognia.internal;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes.dex */
public final /* synthetic */ class z5 extends kotlin.jvm.internal.i implements Function1 {
    public z5(Me me2) {
        super(1, 0, Me.class, me2, "onTimeoutStep", "onTimeoutStep(Z)V");
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean booleanValue = ((Boolean) obj).booleanValue();
        Me me2 = (Me) this.receiver;
        if (booleanValue) {
            me2.getClass();
            kT kTVar = QHn.f36287f9;
            String str = Me.eeB;
            Long sVU = kTVar.sVU(str);
            kTVar.b(str, Long.valueOf((sVU != null ? sVU.longValue() : 0L) + 1));
            me2.b(IW7.f35694b, new YO(me2));
        } else if (!me2.f35933E) {
            me2.b(rc.f38029b, QdM.f36301b);
            pl2 pl2Var = mXi.f37696b;
            me2.FL = mXi.b(Me.jG);
        }
        return Unit.INSTANCE;
    }
}
