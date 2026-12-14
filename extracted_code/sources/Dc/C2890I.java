package dc;

import android.content.Context;
import android.os.Bundle;
import androidx.room.C1410o;
import com.fingerprintjs.android.fpjs_pro.AbstractC1704b;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.Clock;
import java.util.ArrayList;
import java.util.Date;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* renamed from: dc.I, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2890I {

    /* renamed from: a, reason: collision with root package name */
    public final Context f41928a;

    /* renamed from: b, reason: collision with root package name */
    public final String f41929b;

    /* renamed from: c, reason: collision with root package name */
    public final String f41930c;

    /* renamed from: d, reason: collision with root package name */
    public final String f41931d;

    /* renamed from: e, reason: collision with root package name */
    public final C2908f0 f41932e;

    /* renamed from: f, reason: collision with root package name */
    public final V0 f41933f;

    /* renamed from: g, reason: collision with root package name */
    public final ExecutorService f41934g;

    /* renamed from: h, reason: collision with root package name */
    public final ScheduledExecutorService f41935h;

    /* renamed from: i, reason: collision with root package name */
    public final sc.n f41936i;

    /* renamed from: j, reason: collision with root package name */
    public final Clock f41937j;

    /* renamed from: k, reason: collision with root package name */
    public final C2892K f41938k;

    /* renamed from: l, reason: collision with root package name */
    public C1410o f41939l;
    public volatile int m = 1;
    public ArrayList n = new ArrayList();

    /* renamed from: o, reason: collision with root package name */
    public ScheduledFuture f41940o = null;

    /* renamed from: p, reason: collision with root package name */
    public boolean f41941p = false;

    public C2890I(Context context, String str, String str2, String str3, C2908f0 c2908f0, V0 v02, ExecutorService executorService, ScheduledExecutorService scheduledExecutorService, sc.n nVar, Clock clock, C2892K c2892k) {
        this.f41928a = context;
        String str4 = (String) Preconditions.checkNotNull(str);
        this.f41929b = str4;
        this.f41932e = (C2908f0) Preconditions.checkNotNull(c2908f0);
        this.f41933f = (V0) Preconditions.checkNotNull(v02);
        ExecutorService executorService2 = (ExecutorService) Preconditions.checkNotNull(executorService);
        this.f41934g = executorService2;
        this.f41935h = (ScheduledExecutorService) Preconditions.checkNotNull(scheduledExecutorService);
        sc.n nVar2 = (sc.n) Preconditions.checkNotNull(nVar);
        this.f41936i = nVar2;
        this.f41937j = (Clock) Preconditions.checkNotNull(clock);
        this.f41938k = (C2892K) Preconditions.checkNotNull(c2892k);
        this.f41930c = str3;
        this.f41931d = str2;
        this.n.add(new C2894M("gtm.load", new Bundle(), "gtm", new Date(), false, nVar2));
        new StringBuilder(String.valueOf(str4).length() + 35);
        AbstractC2931r0.c(2);
        executorService2.execute(new RunnableC2891J(this, 3));
    }

    public static void a(C2890I c2890i, long j10) {
        ScheduledFuture scheduledFuture = c2890i.f41940o;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
        AbstractC1704b.h(Rh.C.f(45, c2890i.f41929b), 2);
        c2890i.f41940o = c2890i.f41935h.schedule(new RunnableC2891J(c2890i, 1), j10, TimeUnit.MILLISECONDS);
    }
}
