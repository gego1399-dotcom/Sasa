package U6;

import A.B;
import E6.z;
import Y6.m;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import androidx.recyclerview.widget.LinearLayoutManager;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* loaded from: classes3.dex */
public final class e implements Future, V6.c {

    /* renamed from: a, reason: collision with root package name */
    public Object f16128a;

    /* renamed from: b, reason: collision with root package name */
    public c f16129b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f16130c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f16131d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f16132e;

    /* renamed from: f, reason: collision with root package name */
    public z f16133f;

    @Override // V6.c
    public final synchronized void a(c cVar) {
        this.f16129b = cVar;
    }

    @Override // V6.c
    public final synchronized void b(Object obj) {
    }

    @Override // V6.c
    public final void c(g gVar) {
        gVar.k(LinearLayoutManager.INVALID_OFFSET, LinearLayoutManager.INVALID_OFFSET);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z5) {
        synchronized (this) {
            try {
                if (isDone()) {
                    return false;
                }
                this.f16130c = true;
                notifyAll();
                c cVar = null;
                if (z5) {
                    c cVar2 = this.f16129b;
                    this.f16129b = null;
                    cVar = cVar2;
                }
                if (cVar != null) {
                    cVar.clear();
                }
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // V6.c
    public final void d(g gVar) {
    }

    @Override // V6.c
    public final void e(Drawable drawable) {
    }

    @Override // V6.c
    public final void f(Drawable drawable) {
    }

    @Override // V6.c
    public final synchronized void g(Drawable drawable) {
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        try {
            return h(null);
        } catch (TimeoutException e10) {
            throw new AssertionError(e10);
        }
    }

    @Override // V6.c
    public final synchronized c getRequest() {
        return this.f16129b;
    }

    public final synchronized Object h(Long l10) {
        if (!isDone()) {
            char[] cArr = m.f18683a;
            if (Looper.myLooper() == Looper.getMainLooper()) {
                throw new IllegalArgumentException("You must call this method on a background thread");
            }
        }
        if (this.f16130c) {
            throw new CancellationException();
        }
        if (this.f16132e) {
            throw new ExecutionException(this.f16133f);
        }
        if (this.f16131d) {
            return this.f16128a;
        }
        if (l10 == null) {
            wait(0L);
        } else if (l10.longValue() > 0) {
            long currentTimeMillis = System.currentTimeMillis();
            long longValue = l10.longValue() + currentTimeMillis;
            while (!isDone() && currentTimeMillis < longValue) {
                wait(longValue - currentTimeMillis);
                currentTimeMillis = System.currentTimeMillis();
            }
        }
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        if (this.f16132e) {
            throw new ExecutionException(this.f16133f);
        }
        if (this.f16130c) {
            throw new CancellationException();
        }
        if (this.f16131d) {
            return this.f16128a;
        }
        throw new TimeoutException();
    }

    public final synchronized void i(z zVar) {
        this.f16132e = true;
        this.f16133f = zVar;
        notifyAll();
    }

    @Override // java.util.concurrent.Future
    public final synchronized boolean isCancelled() {
        return this.f16130c;
    }

    @Override // java.util.concurrent.Future
    public final synchronized boolean isDone() {
        boolean z5;
        if (!this.f16130c && !this.f16131d) {
            z5 = this.f16132e;
        }
        return z5;
    }

    public final synchronized void j(Object obj) {
        this.f16131d = true;
        this.f16128a = obj;
        notifyAll();
    }

    @Override // R6.i
    public final void onDestroy() {
    }

    @Override // R6.i
    public final void onStart() {
    }

    @Override // R6.i
    public final void onStop() {
    }

    public final String toString() {
        c cVar;
        String str;
        String q5 = B.q(new StringBuilder(), super.toString(), "[status=");
        synchronized (this) {
            try {
                cVar = null;
                if (this.f16130c) {
                    str = "CANCELLED";
                } else if (this.f16132e) {
                    str = "FAILURE";
                } else if (this.f16131d) {
                    str = "SUCCESS";
                } else {
                    str = "PENDING";
                    cVar = this.f16129b;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (cVar == null) {
            return j0.f.i(q5, str, "]");
        }
        return q5 + str + ", request=[" + cVar + "]]";
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j10, TimeUnit timeUnit) {
        return h(Long.valueOf(timeUnit.toMillis(j10)));
    }
}
