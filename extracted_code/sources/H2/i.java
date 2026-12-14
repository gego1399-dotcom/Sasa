package H2;

import P4.y;
import java.util.ArrayDeque;

/* loaded from: classes3.dex */
public abstract class i implements c {

    /* renamed from: a, reason: collision with root package name */
    public final h f6112a;

    /* renamed from: e, reason: collision with root package name */
    public final f[] f6116e;

    /* renamed from: f, reason: collision with root package name */
    public final g[] f6117f;

    /* renamed from: g, reason: collision with root package name */
    public int f6118g;

    /* renamed from: h, reason: collision with root package name */
    public int f6119h;

    /* renamed from: i, reason: collision with root package name */
    public f f6120i;

    /* renamed from: j, reason: collision with root package name */
    public d f6121j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f6122k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f6123l;

    /* renamed from: b, reason: collision with root package name */
    public final Object f6113b = new Object();
    public long m = -9223372036854775807L;

    /* renamed from: c, reason: collision with root package name */
    public final ArrayDeque f6114c = new ArrayDeque();

    /* renamed from: d, reason: collision with root package name */
    public final ArrayDeque f6115d = new ArrayDeque();

    public i(f[] fVarArr, g[] gVarArr) {
        this.f6116e = fVarArr;
        this.f6118g = fVarArr.length;
        for (int i10 = 0; i10 < this.f6118g; i10++) {
            this.f6116e[i10] = f();
        }
        this.f6117f = gVarArr;
        this.f6119h = gVarArr.length;
        for (int i11 = 0; i11 < this.f6119h; i11++) {
            this.f6117f[i11] = g();
        }
        h hVar = new h(this);
        this.f6112a = hVar;
        hVar.start();
    }

    @Override // H2.c
    public final void c(long j10) {
        boolean z5;
        synchronized (this.f6113b) {
            try {
                if (this.f6118g != this.f6116e.length && !this.f6122k) {
                    z5 = false;
                    y.x(z5);
                    this.m = j10;
                }
                z5 = true;
                y.x(z5);
                this.m = j10;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // H2.c
    public final Object d() {
        f fVar;
        synchronized (this.f6113b) {
            try {
                d dVar = this.f6121j;
                if (dVar != null) {
                    throw dVar;
                }
                y.x(this.f6120i == null);
                int i10 = this.f6118g;
                if (i10 == 0) {
                    fVar = null;
                } else {
                    f[] fVarArr = this.f6116e;
                    int i11 = i10 - 1;
                    this.f6118g = i11;
                    fVar = fVarArr[i11];
                }
                this.f6120i = fVar;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return fVar;
    }

    public abstract f f();

    @Override // H2.c
    public final void flush() {
        synchronized (this.f6113b) {
            try {
                this.f6122k = true;
                f fVar = this.f6120i;
                if (fVar != null) {
                    fVar.k();
                    f[] fVarArr = this.f6116e;
                    int i10 = this.f6118g;
                    this.f6118g = i10 + 1;
                    fVarArr[i10] = fVar;
                    this.f6120i = null;
                }
                while (!this.f6114c.isEmpty()) {
                    f fVar2 = (f) this.f6114c.removeFirst();
                    fVar2.k();
                    f[] fVarArr2 = this.f6116e;
                    int i11 = this.f6118g;
                    this.f6118g = i11 + 1;
                    fVarArr2[i11] = fVar2;
                }
                while (!this.f6115d.isEmpty()) {
                    ((g) this.f6115d.removeFirst()).l();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public abstract g g();

    public abstract d h(Throwable th2);

    public abstract d i(f fVar, g gVar, boolean z5);

    public final boolean j() {
        boolean z5;
        d h6;
        synchronized (this.f6113b) {
            while (!this.f6123l) {
                try {
                    if (!this.f6114c.isEmpty() && this.f6119h > 0) {
                        break;
                    }
                    this.f6113b.wait();
                } finally {
                }
            }
            if (this.f6123l) {
                return false;
            }
            f fVar = (f) this.f6114c.removeFirst();
            g[] gVarArr = this.f6117f;
            int i10 = this.f6119h - 1;
            this.f6119h = i10;
            g gVar = gVarArr[i10];
            boolean z6 = this.f6122k;
            this.f6122k = false;
            if (fVar.b(4)) {
                gVar.a(4);
            } else {
                gVar.f6109b = fVar.f6106f;
                if (fVar.b(134217728)) {
                    gVar.a(134217728);
                }
                long j10 = fVar.f6106f;
                synchronized (this.f6113b) {
                    long j11 = this.m;
                    if (j11 != -9223372036854775807L && j10 < j11) {
                        z5 = false;
                    }
                    z5 = true;
                }
                if (!z5) {
                    gVar.f6110c = true;
                }
                try {
                    h6 = i(fVar, gVar, z6);
                } catch (OutOfMemoryError e10) {
                    h6 = h(e10);
                } catch (RuntimeException e11) {
                    h6 = h(e11);
                }
                if (h6 != null) {
                    synchronized (this.f6113b) {
                        this.f6121j = h6;
                    }
                    return false;
                }
            }
            synchronized (this.f6113b) {
                try {
                    if (this.f6122k) {
                        gVar.l();
                    } else if (gVar.f6110c) {
                        gVar.l();
                    } else {
                        this.f6115d.addLast(gVar);
                    }
                    fVar.k();
                    f[] fVarArr = this.f6116e;
                    int i11 = this.f6118g;
                    this.f6118g = i11 + 1;
                    fVarArr[i11] = fVar;
                } finally {
                }
            }
            return true;
        }
    }

    @Override // H2.c
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public final g b() {
        synchronized (this.f6113b) {
            try {
                d dVar = this.f6121j;
                if (dVar != null) {
                    throw dVar;
                }
                if (this.f6115d.isEmpty()) {
                    return null;
                }
                return (g) this.f6115d.removeFirst();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public /* bridge */ S2.a l() {
        return (S2.a) b();
    }

    @Override // H2.c
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public final void e(f fVar) {
        synchronized (this.f6113b) {
            try {
                d dVar = this.f6121j;
                if (dVar != null) {
                    throw dVar;
                }
                y.k(fVar == this.f6120i);
                this.f6114c.addLast(fVar);
                if (!this.f6114c.isEmpty() && this.f6119h > 0) {
                    this.f6113b.notify();
                }
                this.f6120i = null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void n(g gVar) {
        synchronized (this.f6113b) {
            gVar.k();
            g[] gVarArr = this.f6117f;
            int i10 = this.f6119h;
            this.f6119h = i10 + 1;
            gVarArr[i10] = gVar;
            if (!this.f6114c.isEmpty() && this.f6119h > 0) {
                this.f6113b.notify();
            }
        }
    }

    @Override // H2.c
    public final void release() {
        synchronized (this.f6113b) {
            this.f6123l = true;
            this.f6113b.notify();
        }
        try {
            this.f6112a.join();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
        }
    }
}
