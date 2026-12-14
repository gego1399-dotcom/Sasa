package Vd;

import Ae.d;
import Gl.C;
import android.os.SystemClock;
import android.util.Log;
import gb.C3365a;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import tc.C4874j;

/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final double f17019a;

    /* renamed from: b, reason: collision with root package name */
    public final double f17020b;

    /* renamed from: c, reason: collision with root package name */
    public final long f17021c;

    /* renamed from: d, reason: collision with root package name */
    public final long f17022d;

    /* renamed from: e, reason: collision with root package name */
    public final int f17023e;

    /* renamed from: f, reason: collision with root package name */
    public final ArrayBlockingQueue f17024f;

    /* renamed from: g, reason: collision with root package name */
    public final ThreadPoolExecutor f17025g;

    /* renamed from: h, reason: collision with root package name */
    public final C f17026h;

    /* renamed from: i, reason: collision with root package name */
    public final d f17027i;

    /* renamed from: j, reason: collision with root package name */
    public int f17028j;

    /* renamed from: k, reason: collision with root package name */
    public long f17029k;

    public c(C c2, Wd.c cVar, d dVar) {
        double d7 = cVar.f17983d;
        double d8 = cVar.f17984e;
        this.f17019a = d7;
        this.f17020b = d8;
        this.f17021c = cVar.f17985f * 1000;
        this.f17026h = c2;
        this.f17027i = dVar;
        this.f17022d = SystemClock.elapsedRealtime();
        int i10 = (int) d7;
        this.f17023e = i10;
        ArrayBlockingQueue arrayBlockingQueue = new ArrayBlockingQueue(i10);
        this.f17024f = arrayBlockingQueue;
        this.f17025g = new ThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, arrayBlockingQueue);
        this.f17028j = 0;
        this.f17029k = 0L;
    }

    public final int a() {
        if (this.f17029k == 0) {
            this.f17029k = System.currentTimeMillis();
        }
        int currentTimeMillis = (int) ((System.currentTimeMillis() - this.f17029k) / this.f17021c);
        int min = this.f17024f.size() == this.f17023e ? Math.min(100, this.f17028j + currentTimeMillis) : Math.max(0, this.f17028j - currentTimeMillis);
        if (this.f17028j != min) {
            this.f17028j = min;
            this.f17029k = System.currentTimeMillis();
        }
        return min;
    }

    public final void b(Od.b bVar, C4874j c4874j) {
        Log.isLoggable("FirebaseCrashlytics", 3);
        this.f17026h.l(new C3365a(bVar.b(), gb.d.f45285c, null), new b(SystemClock.elapsedRealtime() - this.f17022d < 2000, this, c4874j, bVar));
    }
}
