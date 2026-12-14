package com.google.android.recaptcha.internal;

import io.sentry.C3867k;
import io.sentry.C3869l;
import io.sentry.C3886t0;
import io.sentry.ITransaction;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.TimerTask;
import java.util.concurrent.TimeUnit;
import kotlin.coroutines.Continuation;

/* renamed from: com.google.android.recaptcha.internal.h3, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2440h3 extends TimerTask {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32364a = 0;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f32365b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f32366c;

    public C2440h3(C2449i3 c2449i3, C2584x4 c2584x4) {
        this.f32365b = c2449i3;
        this.f32366c = c2584x4;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        ITransaction iTransaction;
        switch (this.f32364a) {
            case 0:
                C2449i3 c2449i3 = (C2449i3) this.f32365b;
                dl.J.x(c2449i3.f32384g.f31633c, null, null, new C2431g3(c2449i3, (C2584x4) this.f32366c, (Continuation) null), 3);
                return;
            default:
                ((ArrayList) this.f32365b).clear();
                C3886t0 c3886t0 = new C3886t0(((C3869l) this.f32366c).f49188g.getDateProvider().a().d());
                Iterator it = ((C3869l) this.f32366c).f49185d.iterator();
                while (it.hasNext()) {
                    ((io.sentry.C) it.next()).b(c3886t0);
                }
                for (C3867k c3867k : ((C3869l) this.f32366c).f49184c.values()) {
                    long j10 = c3886t0.f49537g;
                    synchronized (c3867k.f49178a) {
                        c3867k.f49178a.add(c3886t0);
                    }
                    if (c3867k.f49179b != null) {
                        if (j10 > TimeUnit.MILLISECONDS.toNanos(30000L) + c3867k.f49180c && (iTransaction = c3867k.f49179b) != null) {
                            ((ArrayList) this.f32365b).add(iTransaction);
                        }
                    }
                }
                Iterator it2 = ((ArrayList) this.f32365b).iterator();
                while (it2.hasNext()) {
                    ((C3869l) this.f32366c).e((ITransaction) it2.next());
                }
                return;
        }
    }

    public C2440h3(C3869l c3869l, ArrayList arrayList) {
        this.f32366c = c3869l;
        this.f32365b = arrayList;
    }
}
