package com.google.android.gms.internal.measurement;

import com.adjust.sdk.AdjustFactory;
import com.adjust.sdk.scheduler.SingleThreadCachedScheduler;
import com.oppwa.mobile.connect.checkout.uicomponent.UiComponentContainer;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import uj.C4979a;

/* loaded from: classes3.dex */
public final class T6 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29980a = 1;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f29981b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f29982c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f29983d;

    public T6(SingleThreadCachedScheduler singleThreadCachedScheduler, long j10, Runnable runnable) {
        this.f29983d = singleThreadCachedScheduler;
        this.f29981b = j10;
        this.f29982c = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f29980a) {
            case 0:
                ((N6) this.f29982c).run();
                TimeUnit timeUnit = TimeUnit.MINUTES;
                md.X x10 = (md.X) ((md.U) this.f29983d);
                x10.getClass();
                md.c0 c0Var = new md.c0(Executors.callable(this, null));
                Ol.l.h0(new md.V(c0Var, x10.f51815b.schedule(c0Var, this.f29981b, timeUnit)));
                break;
            case 1:
                lj.h.f51491r.fine(String.format("connect attempt timed out after %d", Long.valueOf(this.f29981b)));
                ((lj.i) this.f29982c).destroy();
                nj.k kVar = (nj.k) this.f29983d;
                kVar.getClass();
                C4979a.a(new nj.d(kVar, 3));
                kVar.a(UiComponentContainer.RESULT_ERROR, new lj.p("timeout"));
                break;
            default:
                try {
                    Thread.sleep(this.f29981b);
                } catch (InterruptedException e10) {
                    AdjustFactory.getLogger().warn("Sleep delay exception: %s", e10.getMessage());
                }
                ((SingleThreadCachedScheduler) this.f29983d).submit((Runnable) this.f29982c);
                break;
        }
    }

    public T6(V6 v62, N6 n62, md.U u, long j10) {
        TimeUnit timeUnit = TimeUnit.MINUTES;
        this.f29982c = n62;
        this.f29983d = u;
        this.f29981b = j10;
    }

    public T6(long j10, lj.i iVar, lj.g gVar) {
        this.f29981b = j10;
        this.f29982c = iVar;
        this.f29983d = gVar;
    }
}
