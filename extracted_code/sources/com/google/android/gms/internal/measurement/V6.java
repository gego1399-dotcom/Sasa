package com.google.android.gms.internal.measurement;

import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

/* loaded from: classes3.dex */
public final class V6 implements X6 {

    /* renamed from: d, reason: collision with root package name */
    public static boolean f30023d;

    /* renamed from: a, reason: collision with root package name */
    public final gd.s f30024a;

    /* renamed from: b, reason: collision with root package name */
    public final int f30025b = Math.max(5, 10);

    /* renamed from: c, reason: collision with root package name */
    public final U6 f30026c = U6.f30005a;

    public V6(gd.s sVar) {
        this.f30024a = sVar;
    }

    @Override // com.google.android.gms.internal.measurement.X6
    public final void b() {
        synchronized (V6.class) {
            try {
                if (!f30023d) {
                    N6 n62 = new N6(3, this);
                    long j10 = this.f30025b;
                    TimeUnit timeUnit = TimeUnit.MINUTES;
                    md.U u = (md.U) this.f30024a.get();
                    T6 t62 = new T6(this, n62, u, j10);
                    md.X x10 = (md.X) u;
                    x10.getClass();
                    md.c0 c0Var = new md.c0(Executors.callable(t62, null));
                    Ol.l.h0(new md.V(c0Var, x10.f51815b.schedule(c0Var, j10, timeUnit)));
                    f30023d = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
