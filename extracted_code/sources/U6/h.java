package U6;

import Re.j;

/* loaded from: classes3.dex */
public final class h implements d, c {

    /* renamed from: a, reason: collision with root package name */
    public final d f16158a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f16159b;

    /* renamed from: c, reason: collision with root package name */
    public volatile g f16160c;

    /* renamed from: d, reason: collision with root package name */
    public volatile c f16161d;

    /* renamed from: e, reason: collision with root package name */
    public int f16162e = 3;

    /* renamed from: f, reason: collision with root package name */
    public int f16163f = 3;

    /* renamed from: g, reason: collision with root package name */
    public boolean f16164g;

    public h(Object obj, d dVar) {
        this.f16159b = obj;
        this.f16158a = dVar;
    }

    @Override // U6.d, U6.c
    public final boolean a() {
        boolean z5;
        synchronized (this.f16159b) {
            try {
                z5 = this.f16161d.a() || this.f16160c.a();
            } finally {
            }
        }
        return z5;
    }

    @Override // U6.c
    public final boolean b() {
        boolean z5;
        synchronized (this.f16159b) {
            z5 = this.f16162e == 4;
        }
        return z5;
    }

    @Override // U6.d
    public final boolean c(c cVar) {
        boolean z5;
        synchronized (this.f16159b) {
            try {
                d dVar = this.f16158a;
                z5 = (dVar == null || dVar.c(this)) && (cVar.equals(this.f16160c) || this.f16162e != 4);
            } finally {
            }
        }
        return z5;
    }

    @Override // U6.c
    public final void clear() {
        synchronized (this.f16159b) {
            this.f16164g = false;
            this.f16162e = 3;
            this.f16163f = 3;
            this.f16161d.clear();
            this.f16160c.clear();
        }
    }

    @Override // U6.d
    public final void d(c cVar) {
        synchronized (this.f16159b) {
            try {
                if (!cVar.equals(this.f16160c)) {
                    this.f16163f = 5;
                    return;
                }
                this.f16162e = 5;
                d dVar = this.f16158a;
                if (dVar != null) {
                    dVar.d(this);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // U6.d
    public final void e(c cVar) {
        synchronized (this.f16159b) {
            try {
                if (cVar.equals(this.f16161d)) {
                    this.f16163f = 4;
                    return;
                }
                this.f16162e = 4;
                d dVar = this.f16158a;
                if (dVar != null) {
                    dVar.e(this);
                }
                if (!j.h(this.f16163f)) {
                    this.f16161d.clear();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // U6.c
    public final boolean f() {
        boolean z5;
        synchronized (this.f16159b) {
            z5 = this.f16162e == 3;
        }
        return z5;
    }

    @Override // U6.c
    public final boolean g(c cVar) {
        if (!(cVar instanceof h)) {
            return false;
        }
        h hVar = (h) cVar;
        if (this.f16160c == null) {
            if (hVar.f16160c != null) {
                return false;
            }
        } else if (!this.f16160c.g(hVar.f16160c)) {
            return false;
        }
        return this.f16161d == null ? hVar.f16161d == null : this.f16161d.g(hVar.f16161d);
    }

    @Override // U6.d
    public final d getRoot() {
        d root;
        synchronized (this.f16159b) {
            try {
                d dVar = this.f16158a;
                root = dVar != null ? dVar.getRoot() : this;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return root;
    }

    @Override // U6.d
    public final boolean h(c cVar) {
        boolean z5;
        synchronized (this.f16159b) {
            try {
                d dVar = this.f16158a;
                z5 = (dVar == null || dVar.h(this)) && cVar.equals(this.f16160c) && this.f16162e != 2;
            } finally {
            }
        }
        return z5;
    }

    @Override // U6.d
    public final boolean i(c cVar) {
        boolean z5;
        synchronized (this.f16159b) {
            try {
                d dVar = this.f16158a;
                z5 = (dVar == null || dVar.i(this)) && cVar.equals(this.f16160c) && !a();
            } finally {
            }
        }
        return z5;
    }

    @Override // U6.c
    public final boolean isRunning() {
        boolean z5;
        synchronized (this.f16159b) {
            z5 = true;
            if (this.f16162e != 1) {
                z5 = false;
            }
        }
        return z5;
    }

    @Override // U6.c
    public final void j() {
        synchronized (this.f16159b) {
            try {
                this.f16164g = true;
                try {
                    if (this.f16162e != 4 && this.f16163f != 1) {
                        this.f16163f = 1;
                        this.f16161d.j();
                    }
                    if (this.f16164g && this.f16162e != 1) {
                        this.f16162e = 1;
                        this.f16160c.j();
                    }
                    this.f16164g = false;
                } catch (Throwable th2) {
                    this.f16164g = false;
                    throw th2;
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    @Override // U6.c
    public final void pause() {
        synchronized (this.f16159b) {
            try {
                if (!j.h(this.f16163f)) {
                    this.f16163f = 2;
                    this.f16161d.pause();
                }
                if (!j.h(this.f16162e)) {
                    this.f16162e = 2;
                    this.f16160c.pause();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
