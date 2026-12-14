package nh;

import nc.J0;

/* loaded from: classes.dex */
public interface h {
    default void a(e eVar, Runnable runnable) {
        b(new f(eVar == null ? null : new J0(2, eVar), runnable));
    }

    void b(f fVar);

    void c();

    void start();
}
