package U6;

/* loaded from: classes3.dex */
public final class b implements d, c {

    /* renamed from: a, reason: collision with root package name */
    public final Object f16122a;

    /* renamed from: b, reason: collision with root package name */
    public final d f16123b;

    /* renamed from: c, reason: collision with root package name */
    public volatile c f16124c;

    /* renamed from: d, reason: collision with root package name */
    public volatile c f16125d;

    /* renamed from: e, reason: collision with root package name */
    public int f16126e = 3;

    /* renamed from: f, reason: collision with root package name */
    public int f16127f = 3;

    public b(Object obj, d dVar) {
        this.f16122a = obj;
        this.f16123b = dVar;
    }

    @Override // U6.d, U6.c
    public final boolean a() {
        boolean z5;
        synchronized (this.f16122a) {
            try {
                z5 = this.f16124c.a() || this.f16125d.a();
            } finally {
            }
        }
        return z5;
    }

    @Override // U6.c
    public final boolean b() {
        boolean z5;
        synchronized (this.f16122a) {
            try {
                z5 = this.f16126e == 4 || this.f16127f == 4;
            } finally {
            }
        }
        return z5;
    }

    @Override // U6.d
    public final boolean c(c cVar) {
        boolean z5;
        synchronized (this.f16122a) {
            d dVar = this.f16123b;
            z5 = dVar == null || dVar.c(this);
        }
        return z5;
    }

    @Override // U6.c
    public final void clear() {
        synchronized (this.f16122a) {
            try {
                this.f16126e = 3;
                this.f16124c.clear();
                if (this.f16127f != 3) {
                    this.f16127f = 3;
                    this.f16125d.clear();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // U6.d
    public final void d(c cVar) {
        synchronized (this.f16122a) {
            try {
                if (cVar.equals(this.f16125d)) {
                    this.f16127f = 5;
                    d dVar = this.f16123b;
                    if (dVar != null) {
                        dVar.d(this);
                    }
                    return;
                }
                this.f16126e = 5;
                if (this.f16127f != 1) {
                    this.f16127f = 1;
                    this.f16125d.j();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // U6.d
    public final void e(c cVar) {
        synchronized (this.f16122a) {
            try {
                if (cVar.equals(this.f16124c)) {
                    this.f16126e = 4;
                } else if (cVar.equals(this.f16125d)) {
                    this.f16127f = 4;
                }
                d dVar = this.f16123b;
                if (dVar != null) {
                    dVar.e(this);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // U6.c
    public final boolean f() {
        boolean z5;
        synchronized (this.f16122a) {
            try {
                z5 = this.f16126e == 3 && this.f16127f == 3;
            } finally {
            }
        }
        return z5;
    }

    @Override // U6.c
    public final boolean g(c cVar) {
        if (cVar instanceof b) {
            b bVar = (b) cVar;
            if (this.f16124c.g(bVar.f16124c) && this.f16125d.g(bVar.f16125d)) {
                return true;
            }
        }
        return false;
    }

    @Override // U6.d
    public final d getRoot() {
        d root;
        synchronized (this.f16122a) {
            try {
                d dVar = this.f16123b;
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
        synchronized (this.f16122a) {
            d dVar = this.f16123b;
            z5 = (dVar == null || dVar.h(this)) && cVar.equals(this.f16124c);
        }
        return z5;
    }

    @Override // U6.d
    public final boolean i(c cVar) {
        boolean z5;
        int i10;
        synchronized (this.f16122a) {
            d dVar = this.f16123b;
            z5 = false;
            if (dVar == null || dVar.i(this)) {
                if (this.f16126e != 5 ? cVar.equals(this.f16124c) : cVar.equals(this.f16125d) && ((i10 = this.f16127f) == 4 || i10 == 5)) {
                    z5 = true;
                }
            }
        }
        return z5;
    }

    @Override // U6.c
    public final boolean isRunning() {
        boolean z5;
        synchronized (this.f16122a) {
            try {
                z5 = true;
                if (this.f16126e != 1 && this.f16127f != 1) {
                    z5 = false;
                }
            } finally {
            }
        }
        return z5;
    }

    @Override // U6.c
    public final void j() {
        synchronized (this.f16122a) {
            try {
                if (this.f16126e != 1) {
                    this.f16126e = 1;
                    this.f16124c.j();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // U6.c
    public final void pause() {
        synchronized (this.f16122a) {
            try {
                if (this.f16126e == 1) {
                    this.f16126e = 2;
                    this.f16124c.pause();
                }
                if (this.f16127f == 1) {
                    this.f16127f = 2;
                    this.f16125d.pause();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
