package uk;

import Ak.AbstractC0105b;
import Ak.AbstractC0108e;
import Ak.AbstractC0115l;
import Ak.AbstractC0117n;
import Ak.C0107d;
import Ak.C0109f;
import Ak.C0111h;
import Ak.C0113j;
import Ak.C0122t;
import java.io.IOException;

/* renamed from: uk.t, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C5000t extends AbstractC0117n {

    /* renamed from: g, reason: collision with root package name */
    public static final C5000t f56377g;

    /* renamed from: h, reason: collision with root package name */
    public static final C4982a f56378h = new C4982a(7);

    /* renamed from: b, reason: collision with root package name */
    public final AbstractC0108e f56379b;

    /* renamed from: c, reason: collision with root package name */
    public int f56380c;

    /* renamed from: d, reason: collision with root package name */
    public int f56381d;

    /* renamed from: e, reason: collision with root package name */
    public byte f56382e;

    /* renamed from: f, reason: collision with root package name */
    public int f56383f;

    static {
        C5000t c5000t = new C5000t();
        f56377g = c5000t;
        c5000t.f56381d = 0;
    }

    public C5000t(C4999s c4999s) {
        super(c4999s);
        this.f56382e = (byte) -1;
        this.f56383f = -1;
        this.f56379b = c4999s.f931a;
    }

    @Override // Ak.AbstractC0105b
    public final int a() {
        int i10 = this.f56383f;
        if (i10 != -1) {
            return i10;
        }
        int size = this.f56379b.size() + h() + ((this.f56380c & 1) == 1 ? C0111h.d(1, this.f56381d) : 0);
        this.f56383f = size;
        return size;
    }

    @Override // Ak.AbstractC0105b
    public final AbstractC0115l b() {
        return new C4999s();
    }

    @Override // Ak.AbstractC0105b
    public final AbstractC0115l c() {
        C4999s c4999s = new C4999s();
        c4999s.e(this);
        return c4999s;
    }

    @Override // Ak.AbstractC0105b
    public final void d(C0111h c0111h) {
        a();
        Y.i iVar = new Y.i(this);
        if ((this.f56380c & 1) == 1) {
            c0111h.C(1, this.f56381d);
        }
        iVar.X0(200, c0111h);
        c0111h.H(this.f56379b);
    }

    @Override // Ak.y
    public final AbstractC0105b getDefaultInstanceForType() {
        return f56377g;
    }

    @Override // Ak.y
    public final boolean isInitialized() {
        byte b7 = this.f56382e;
        if (b7 == 1) {
            return true;
        }
        if (b7 == 0) {
            return false;
        }
        if (g()) {
            this.f56382e = (byte) 1;
            return true;
        }
        this.f56382e = (byte) 0;
        return false;
    }

    public C5000t() {
        this.f56382e = (byte) -1;
        this.f56383f = -1;
        this.f56379b = AbstractC0108e.f909a;
    }

    public C5000t(C0109f c0109f, C0113j c0113j) {
        this.f56382e = (byte) -1;
        this.f56383f = -1;
        boolean z5 = false;
        this.f56381d = 0;
        C0107d c0107d = new C0107d();
        C0111h t9 = C0111h.t(c0107d, 1);
        while (!z5) {
            try {
                try {
                    try {
                        int n = c0109f.n();
                        if (n != 0) {
                            if (n != 8) {
                                if (!l(c0109f, t9, c0113j, n)) {
                                }
                            } else {
                                this.f56380c |= 1;
                                this.f56381d = c0109f.k();
                            }
                        }
                        z5 = true;
                    } catch (C0122t e10) {
                        e10.f944a = this;
                        throw e10;
                    }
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
                    this.f56379b = c0107d.c();
                    throw th3;
                }
                this.f56379b = c0107d.c();
                k();
                throw th2;
            }
        }
        try {
            t9.k();
        } catch (IOException unused2) {
        } catch (Throwable th4) {
            this.f56379b = c0107d.c();
            throw th4;
        }
        this.f56379b = c0107d.c();
        k();
    }
}
