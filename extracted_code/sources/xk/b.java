package xk;

import Ak.AbstractC0108e;
import Ak.AbstractC0115l;
import Ak.AbstractC0120q;
import Ak.C0107d;
import Ak.C0109f;
import Ak.C0111h;
import Ak.C0122t;
import java.io.IOException;
import uk.C4982a;

/* loaded from: classes4.dex */
public final class b extends AbstractC0120q {

    /* renamed from: g, reason: collision with root package name */
    public static final b f57691g;

    /* renamed from: h, reason: collision with root package name */
    public static final C4982a f57692h = new C4982a(24);

    /* renamed from: a, reason: collision with root package name */
    public final AbstractC0108e f57693a;

    /* renamed from: b, reason: collision with root package name */
    public int f57694b;

    /* renamed from: c, reason: collision with root package name */
    public int f57695c;

    /* renamed from: d, reason: collision with root package name */
    public int f57696d;

    /* renamed from: e, reason: collision with root package name */
    public byte f57697e;

    /* renamed from: f, reason: collision with root package name */
    public int f57698f;

    static {
        b bVar = new b();
        f57691g = bVar;
        bVar.f57695c = 0;
        bVar.f57696d = 0;
    }

    public b() {
        this.f57697e = (byte) -1;
        this.f57698f = -1;
        this.f57693a = AbstractC0108e.f909a;
    }

    @Override // Ak.AbstractC0105b
    public final int a() {
        int i10 = this.f57698f;
        if (i10 != -1) {
            return i10;
        }
        int d7 = (this.f57694b & 1) == 1 ? C0111h.d(1, this.f57695c) : 0;
        if ((this.f57694b & 2) == 2) {
            d7 += C0111h.d(2, this.f57696d);
        }
        int size = this.f57693a.size() + d7;
        this.f57698f = size;
        return size;
    }

    @Override // Ak.AbstractC0105b
    public final AbstractC0115l b() {
        return new a(0);
    }

    @Override // Ak.AbstractC0105b
    public final AbstractC0115l c() {
        a aVar = new a(0);
        aVar.f(this);
        return aVar;
    }

    @Override // Ak.AbstractC0105b
    public final void d(C0111h c0111h) {
        a();
        if ((this.f57694b & 1) == 1) {
            c0111h.C(1, this.f57695c);
        }
        if ((this.f57694b & 2) == 2) {
            c0111h.C(2, this.f57696d);
        }
        c0111h.H(this.f57693a);
    }

    @Override // Ak.y
    public final boolean isInitialized() {
        if (this.f57697e == 1) {
            return true;
        }
        this.f57697e = (byte) 1;
        return true;
    }

    public b(C0109f c0109f) {
        this.f57697e = (byte) -1;
        this.f57698f = -1;
        boolean z5 = false;
        this.f57695c = 0;
        this.f57696d = 0;
        C0107d c0107d = new C0107d();
        C0111h t9 = C0111h.t(c0107d, 1);
        while (!z5) {
            try {
                try {
                    int n = c0109f.n();
                    if (n != 0) {
                        if (n == 8) {
                            this.f57694b |= 1;
                            this.f57695c = c0109f.k();
                        } else if (n != 16) {
                            if (!c0109f.q(n, t9)) {
                            }
                        } else {
                            this.f57694b |= 2;
                            this.f57696d = c0109f.k();
                        }
                    }
                    z5 = true;
                } catch (C0122t e10) {
                    e10.f944a = this;
                    throw e10;
                } catch (IOException e11) {
                    C0122t c0122t = new C0122t(e11.getMessage());
                    c0122t.f944a = this;
                    throw c0122t;
                }
            } catch (Throwable th2) {
                try {
                    t9.k();
                } catch (IOException unused) {
                } catch (Throwable th3) {
                    this.f57693a = c0107d.c();
                    throw th3;
                }
                this.f57693a = c0107d.c();
                throw th2;
            }
        }
        try {
            t9.k();
        } catch (IOException unused2) {
        } catch (Throwable th4) {
            this.f57693a = c0107d.c();
            throw th4;
        }
        this.f57693a = c0107d.c();
    }

    public b(a aVar) {
        this.f57697e = (byte) -1;
        this.f57698f = -1;
        this.f57693a = aVar.f931a;
    }
}
