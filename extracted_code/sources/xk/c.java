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
public final class c extends AbstractC0120q {

    /* renamed from: g, reason: collision with root package name */
    public static final c f57699g;

    /* renamed from: h, reason: collision with root package name */
    public static final C4982a f57700h = new C4982a(25);

    /* renamed from: a, reason: collision with root package name */
    public final AbstractC0108e f57701a;

    /* renamed from: b, reason: collision with root package name */
    public int f57702b;

    /* renamed from: c, reason: collision with root package name */
    public int f57703c;

    /* renamed from: d, reason: collision with root package name */
    public int f57704d;

    /* renamed from: e, reason: collision with root package name */
    public byte f57705e;

    /* renamed from: f, reason: collision with root package name */
    public int f57706f;

    static {
        c cVar = new c();
        f57699g = cVar;
        cVar.f57703c = 0;
        cVar.f57704d = 0;
    }

    public c() {
        this.f57705e = (byte) -1;
        this.f57706f = -1;
        this.f57701a = AbstractC0108e.f909a;
    }

    public static a k(c cVar) {
        a aVar = new a(1);
        aVar.g(cVar);
        return aVar;
    }

    @Override // Ak.AbstractC0105b
    public final int a() {
        int i10 = this.f57706f;
        if (i10 != -1) {
            return i10;
        }
        int d7 = (this.f57702b & 1) == 1 ? C0111h.d(1, this.f57703c) : 0;
        if ((this.f57702b & 2) == 2) {
            d7 += C0111h.d(2, this.f57704d);
        }
        int size = this.f57701a.size() + d7;
        this.f57706f = size;
        return size;
    }

    @Override // Ak.AbstractC0105b
    public final AbstractC0115l b() {
        return new a(1);
    }

    @Override // Ak.AbstractC0105b
    public final AbstractC0115l c() {
        return k(this);
    }

    @Override // Ak.AbstractC0105b
    public final void d(C0111h c0111h) {
        a();
        if ((this.f57702b & 1) == 1) {
            c0111h.C(1, this.f57703c);
        }
        if ((this.f57702b & 2) == 2) {
            c0111h.C(2, this.f57704d);
        }
        c0111h.H(this.f57701a);
    }

    public final int g() {
        return this.f57704d;
    }

    public final int h() {
        return this.f57703c;
    }

    public final boolean i() {
        return (this.f57702b & 2) == 2;
    }

    @Override // Ak.y
    public final boolean isInitialized() {
        if (this.f57705e == 1) {
            return true;
        }
        this.f57705e = (byte) 1;
        return true;
    }

    public final boolean j() {
        return (this.f57702b & 1) == 1;
    }

    public c(C0109f c0109f) {
        this.f57705e = (byte) -1;
        this.f57706f = -1;
        boolean z5 = false;
        this.f57703c = 0;
        this.f57704d = 0;
        C0107d c0107d = new C0107d();
        C0111h t9 = C0111h.t(c0107d, 1);
        while (!z5) {
            try {
                try {
                    int n = c0109f.n();
                    if (n != 0) {
                        if (n == 8) {
                            this.f57702b |= 1;
                            this.f57703c = c0109f.k();
                        } else if (n != 16) {
                            if (!c0109f.q(n, t9)) {
                            }
                        } else {
                            this.f57702b |= 2;
                            this.f57704d = c0109f.k();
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
                    this.f57701a = c0107d.c();
                    throw th3;
                }
                this.f57701a = c0107d.c();
                throw th2;
            }
        }
        try {
            t9.k();
        } catch (IOException unused2) {
        } catch (Throwable th4) {
            this.f57701a = c0107d.c();
            throw th4;
        }
        this.f57701a = c0107d.c();
    }

    public c(a aVar) {
        this.f57705e = (byte) -1;
        this.f57706f = -1;
        this.f57701a = aVar.f931a;
    }
}
