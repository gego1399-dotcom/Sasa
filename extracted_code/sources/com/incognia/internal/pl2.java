package com.incognia.internal;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import dg.U;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class pl2 {

    /* renamed from: W, reason: collision with root package name */
    public final Handler f37880W;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f37881b;

    /* renamed from: f9, reason: collision with root package name */
    public final XYO f37882f9;

    public pl2(HUf hUf, boolean z5) {
        Handler handler;
        this.f37881b = z5;
        if (Intrinsics.areEqual(hUf, G6.f35550b)) {
            handler = (Handler) Vpb.olU.get(Vpb.f36595b.getAndIncrement() % 2);
        } else if (Intrinsics.areEqual(hUf, FD.f35439b)) {
            AtomicInteger atomicInteger = Vpb.f36595b;
            AtomicInteger atomicInteger2 = TVm.f36471b;
            HandlerThread b7 = TVm.b(Vpb.f36596f9);
            Vpb.f36592J.add(b7);
            handler = new Handler(b7.getLooper());
        } else if (Intrinsics.areEqual(hUf, Pgh.f36235b)) {
            handler = Vpb.PqK;
        } else if (Intrinsics.areEqual(hUf, ZH6.f36830b)) {
            handler = Vpb.f36593V;
        } else {
            if (!Intrinsics.areEqual(hUf, l4V.f37587b)) {
                throw new NoWhenBranchMatchedException();
            }
            AtomicInteger atomicInteger3 = Vpb.f36595b;
            handler = new Handler(Looper.getMainLooper());
        }
        this.f37880W = handler;
        this.f37882f9 = new XYO();
    }

    public static final void W(d7p d7pVar, pl2 pl2Var) {
        try {
            d7pVar.run();
        } catch (Throwable th2) {
            if (pl2Var.f37881b) {
                pl2Var.f37882f9.b(th2);
            }
        }
    }

    public final void b(d7p d7pVar) {
        this.f37880W.post(new U(d7pVar, this, 1));
    }

    public final void b(long j10, d7p d7pVar) {
        this.f37880W.postDelayed(new U(d7pVar, this, 0), j10);
    }

    public static final void b(d7p d7pVar, pl2 pl2Var) {
        try {
            d7pVar.run();
        } catch (Throwable th2) {
            if (pl2Var.f37881b) {
                pl2Var.f37882f9.b(th2);
            }
        }
    }
}
