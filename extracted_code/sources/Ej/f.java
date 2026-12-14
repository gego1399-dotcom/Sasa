package ej;

import aj.EnumC1156b;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes4.dex */
public final class f extends Wi.f implements Runnable {

    /* renamed from: b, reason: collision with root package name */
    public final e f44202b;

    /* renamed from: c, reason: collision with root package name */
    public final g f44203c;

    /* renamed from: d, reason: collision with root package name */
    public final AtomicBoolean f44204d = new AtomicBoolean();

    /* renamed from: a, reason: collision with root package name */
    public final Xi.a f44201a = new Xi.a(0);

    public f(e eVar) {
        g gVar;
        g gVar2;
        this.f44202b = eVar;
        if (eVar.f44197c.f18387b) {
            gVar2 = h.f44210f;
        } else {
            while (true) {
                if (eVar.f44196b.isEmpty()) {
                    gVar = new g(eVar.f44200f);
                    eVar.f44197c.c(gVar);
                    break;
                } else {
                    gVar = (g) eVar.f44196b.poll();
                    if (gVar != null) {
                        break;
                    }
                }
            }
            gVar2 = gVar;
        }
        this.f44203c = gVar2;
    }

    @Override // Xi.b
    public final boolean a() {
        return this.f44204d.get();
    }

    @Override // Wi.f
    public final Xi.b c(Runnable runnable, long j10, TimeUnit timeUnit) {
        return this.f44201a.f18387b ? EnumC1156b.f19996a : this.f44203c.e(runnable, j10, timeUnit, this.f44201a);
    }

    @Override // Xi.b
    public final void dispose() {
        if (this.f44204d.compareAndSet(false, true)) {
            this.f44201a.dispose();
            if (h.f44211g) {
                this.f44203c.e(this, 0L, TimeUnit.NANOSECONDS, null);
                return;
            }
            e eVar = this.f44202b;
            eVar.getClass();
            long nanoTime = System.nanoTime() + eVar.f44195a;
            g gVar = this.f44203c;
            gVar.f44205c = nanoTime;
            eVar.f44196b.offer(gVar);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        e eVar = this.f44202b;
        eVar.getClass();
        long nanoTime = System.nanoTime() + eVar.f44195a;
        g gVar = this.f44203c;
        gVar.f44205c = nanoTime;
        eVar.f44196b.offer(gVar);
    }
}
