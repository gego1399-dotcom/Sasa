package com.google.android.gms.auth.api.signin.internal;

import android.os.AsyncTask;
import com.google.android.gms.common.api.internal.SignInConnectionListener;
import g0.AbstractC3328c;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.Semaphore;
import w2.C5081b;
import x2.RunnableC5180a;

/* loaded from: classes3.dex */
public final class b implements SignInConnectionListener {

    /* renamed from: a, reason: collision with root package name */
    public C5081b f28658a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f28659b = false;

    /* renamed from: c, reason: collision with root package name */
    public boolean f28660c = false;

    /* renamed from: d, reason: collision with root package name */
    public boolean f28661d = true;

    /* renamed from: e, reason: collision with root package name */
    public boolean f28662e = false;

    /* renamed from: f, reason: collision with root package name */
    public Executor f28663f;

    /* renamed from: g, reason: collision with root package name */
    public volatile RunnableC5180a f28664g;

    /* renamed from: h, reason: collision with root package name */
    public volatile RunnableC5180a f28665h;

    /* renamed from: i, reason: collision with root package name */
    public final Semaphore f28666i;

    /* renamed from: j, reason: collision with root package name */
    public final Set f28667j;

    public b(SignInHubActivity signInHubActivity, Set set) {
        signInHubActivity.getApplicationContext();
        this.f28666i = new Semaphore(0);
        this.f28667j = set;
    }

    public final void a() {
        if (this.f28664g != null) {
            boolean z5 = this.f28659b;
            if (!z5) {
                if (z5) {
                    c();
                } else {
                    this.f28662e = true;
                }
            }
            if (this.f28665h != null) {
                this.f28664g.getClass();
                this.f28664g = null;
                return;
            }
            this.f28664g.getClass();
            RunnableC5180a runnableC5180a = this.f28664g;
            runnableC5180a.f57378c.set(true);
            if (runnableC5180a.f57376a.cancel(false)) {
                this.f28665h = this.f28664g;
            }
            this.f28664g = null;
        }
    }

    public final void b() {
        if (this.f28665h != null || this.f28664g == null) {
            return;
        }
        this.f28664g.getClass();
        if (this.f28663f == null) {
            this.f28663f = AsyncTask.THREAD_POOL_EXECUTOR;
        }
        RunnableC5180a runnableC5180a = this.f28664g;
        Executor executor = this.f28663f;
        if (runnableC5180a.f57377b == 1) {
            runnableC5180a.f57377b = 2;
            executor.execute(runnableC5180a.f57376a);
            return;
        }
        int d7 = AbstractC3328c.d(runnableC5180a.f57377b);
        if (d7 == 1) {
            throw new IllegalStateException("Cannot execute task: the task is already running.");
        }
        if (d7 == 2) {
            throw new IllegalStateException("Cannot execute task: the task has already been executed (a task can be executed only once)");
        }
        throw new IllegalStateException("We should never reach this state");
    }

    public final void c() {
        a();
        this.f28664g = new RunnableC5180a(this);
        b();
    }

    @Override // com.google.android.gms.common.api.internal.SignInConnectionListener
    public final void onComplete() {
        this.f28666i.release();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder(64);
        Class<?> cls = getClass();
        sb2.append(cls.getSimpleName());
        sb2.append("{");
        sb2.append(Integer.toHexString(System.identityHashCode(cls)));
        sb2.append(" id=0}");
        return sb2.toString();
    }
}
