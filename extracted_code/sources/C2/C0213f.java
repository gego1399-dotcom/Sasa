package C2;

import android.os.SystemClock;

/* renamed from: C2.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0213f {

    /* renamed from: a, reason: collision with root package name */
    public final I f2335a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f2336b;

    public C0213f() {
        this(I.f2278a);
    }

    public final synchronized void a() {
        while (!this.f2336b) {
            this.f2335a.getClass();
            wait();
        }
    }

    public final synchronized void b() {
        boolean z5 = false;
        while (!this.f2336b) {
            try {
                this.f2335a.getClass();
                wait();
            } catch (InterruptedException unused) {
                z5 = true;
            }
        }
        if (z5) {
            Thread.currentThread().interrupt();
        }
    }

    public final synchronized boolean c(long j10) {
        if (j10 <= 0) {
            return this.f2336b;
        }
        this.f2335a.getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j11 = j10 + elapsedRealtime;
        if (j11 < elapsedRealtime) {
            b();
        } else {
            boolean z5 = false;
            while (!this.f2336b && elapsedRealtime < j11) {
                try {
                    this.f2335a.getClass();
                    wait(j11 - elapsedRealtime);
                } catch (InterruptedException unused) {
                    z5 = true;
                }
                this.f2335a.getClass();
                elapsedRealtime = SystemClock.elapsedRealtime();
            }
            if (z5) {
                Thread.currentThread().interrupt();
            }
        }
        return this.f2336b;
    }

    public final synchronized boolean d() {
        if (this.f2336b) {
            return false;
        }
        this.f2336b = true;
        notifyAll();
        return true;
    }

    public C0213f(I i10) {
        this.f2335a = i10;
    }
}
