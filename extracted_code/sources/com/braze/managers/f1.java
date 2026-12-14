package com.braze.managers;

import com.braze.support.BrazeLogger;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final /* synthetic */ class f1 extends kotlin.jvm.internal.i implements Kj.o {
    public f1(h1 h1Var) {
        super(4, 0, h1.class, h1Var, "log", "log$android_sdk_base_release(Ljava/lang/String;Lcom/braze/support/BrazeLogger$Priority;Ljava/lang/String;Ljava/lang/Throwable;)V");
    }

    @Override // Kj.o
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        String p02 = (String) obj;
        BrazeLogger.Priority p1 = (BrazeLogger.Priority) obj2;
        String p22 = (String) obj3;
        Intrinsics.d(p02, "p0");
        Intrinsics.d(p1, "p1");
        Intrinsics.d(p22, "p2");
        ((h1) this.receiver).a(p02, p1, p22, (Throwable) obj4);
        return Unit.INSTANCE;
    }
}
