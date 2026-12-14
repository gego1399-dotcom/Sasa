package com.incognia.internal;

import I2.G;
import dg.C2978i;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public abstract class Q4n {
    public static Executor b(pl2 pl2Var) {
        return new G(1, pl2Var);
    }

    public static final void b(pl2 pl2Var, Runnable runnable) {
        if (runnable != null) {
            pl2Var.b(new C2978i(4, runnable));
        }
    }

    public static final void b(Runnable runnable) {
        runnable.run();
    }
}
