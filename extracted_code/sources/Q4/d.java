package Q4;

import A2.j;
import P4.C0692k;
import android.content.SharedPreferences;
import android.os.Handler;
import com.google.android.gms.common.internal.Preconditions;
import java.util.LinkedHashMap;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import nc.C4390i0;
import nc.Z;

/* loaded from: classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final long f12781a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f12782b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f12783c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f12784d;

    /* renamed from: e, reason: collision with root package name */
    public final Object f12785e;

    public d(C3.c runnableScheduler, Ae.d dVar) {
        Intrinsics.d(runnableScheduler, "runnableScheduler");
        long millis = TimeUnit.MINUTES.toMillis(90L);
        this.f12782b = runnableScheduler;
        this.f12783c = dVar;
        this.f12781a = millis;
        this.f12784d = new Object();
        this.f12785e = new LinkedHashMap();
    }

    public void a(C0692k token) {
        Runnable runnable;
        Intrinsics.d(token, "token");
        synchronized (this.f12784d) {
            runnable = (Runnable) ((LinkedHashMap) this.f12785e).remove(token);
        }
        if (runnable != null) {
            ((Handler) ((C3.c) this.f12782b).f2418a).removeCallbacks(runnable);
        }
    }

    public void b(C0692k token) {
        Intrinsics.d(token, "token");
        j jVar = new j(17, this, token);
        synchronized (this.f12784d) {
        }
        C3.c cVar = (C3.c) this.f12782b;
        ((Handler) cVar.f2418a).postDelayed(jVar, this.f12781a);
    }

    public void c() {
        Z z5 = (Z) this.f12785e;
        z5.B();
        long currentTimeMillis = ((C4390i0) z5.f50144b).f52678l.currentTimeMillis();
        SharedPreferences.Editor edit = z5.F().edit();
        edit.remove((String) this.f12783c);
        edit.remove((String) this.f12784d);
        edit.putLong((String) this.f12782b, currentTimeMillis);
        edit.apply();
    }

    public /* synthetic */ d(Z z5, long j10) {
        this.f12785e = z5;
        Preconditions.checkNotEmpty("health_monitor");
        Preconditions.checkArgument(j10 > 0);
        this.f12782b = "health_monitor:start";
        this.f12783c = "health_monitor:count";
        this.f12784d = "health_monitor:value";
        this.f12781a = j10;
    }
}
