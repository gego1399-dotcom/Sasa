package com.incognia.internal;

import dg.C2971b;

/* loaded from: classes.dex */
public abstract class njO {
    public static final void W(Gg gg2, d7p d7pVar) {
        D5f sVU = gg2.sVU();
        sVU.getClass();
        if (sVU instanceof L4) {
            return;
        }
        gg2.b().b(500L, new C2971b(26, gg2, d7pVar));
    }

    public static final boolean b(Gg gg2, d7p d7pVar) {
        D5f sVU = gg2.sVU();
        sVU.getClass();
        if (sVU instanceof L4) {
            return false;
        }
        gg2.b().b(d7pVar);
        return true;
    }

    public static final void f9(Gg gg2, d7p d7pVar) {
        D5f sVU = gg2.sVU();
        sVU.getClass();
        if (sVU instanceof L4) {
            return;
        }
        d7pVar.run();
    }
}
