package uk;

import Ak.AbstractC0105b;
import Ak.AbstractC0108e;
import Ak.AbstractC0115l;
import Ak.AbstractC0120q;
import Ak.C0107d;
import Ak.C0109f;
import Ak.C0111h;
import Ak.C0113j;
import Ak.C0122t;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes4.dex */
public final class X extends AbstractC0120q {

    /* renamed from: g, reason: collision with root package name */
    public static final X f56143g;

    /* renamed from: h, reason: collision with root package name */
    public static final C4982a f56144h = new C4982a(20);

    /* renamed from: a, reason: collision with root package name */
    public final AbstractC0108e f56145a;

    /* renamed from: b, reason: collision with root package name */
    public int f56146b;

    /* renamed from: c, reason: collision with root package name */
    public List f56147c;

    /* renamed from: d, reason: collision with root package name */
    public int f56148d;

    /* renamed from: e, reason: collision with root package name */
    public byte f56149e;

    /* renamed from: f, reason: collision with root package name */
    public int f56150f;

    static {
        X x10 = new X();
        f56143g = x10;
        x10.f56147c = Collections.EMPTY_LIST;
        x10.f56148d = -1;
    }

    public X() {
        this.f56149e = (byte) -1;
        this.f56150f = -1;
        this.f56145a = AbstractC0108e.f909a;
    }

    public static C4987f g(X x10) {
        C4987f g8 = C4987f.g();
        g8.j(x10);
        return g8;
    }

    @Override // Ak.AbstractC0105b
    public final int a() {
        int i10 = this.f56150f;
        if (i10 != -1) {
            return i10;
        }
        int i11 = 0;
        for (int i12 = 0; i12 < this.f56147c.size(); i12++) {
            i11 += C0111h.f(1, (AbstractC0105b) this.f56147c.get(i12));
        }
        if ((this.f56146b & 1) == 1) {
            i11 += C0111h.d(2, this.f56148d);
        }
        int size = this.f56145a.size() + i11;
        this.f56150f = size;
        return size;
    }

    @Override // Ak.AbstractC0105b
    public final AbstractC0115l b() {
        return C4987f.g();
    }

    @Override // Ak.AbstractC0105b
    public final AbstractC0115l c() {
        return g(this);
    }

    @Override // Ak.AbstractC0105b
    public final void d(C0111h c0111h) {
        a();
        for (int i10 = 0; i10 < this.f56147c.size(); i10++) {
            c0111h.E(1, (AbstractC0105b) this.f56147c.get(i10));
        }
        if ((this.f56146b & 1) == 1) {
            c0111h.C(2, this.f56148d);
        }
        c0111h.H(this.f56145a);
    }

    public final C4987f h() {
        return g(this);
    }

    @Override // Ak.y
    public final boolean isInitialized() {
        byte b7 = this.f56149e;
        if (b7 == 1) {
            return true;
        }
        if (b7 == 0) {
            return false;
        }
        for (int i10 = 0; i10 < this.f56147c.size(); i10++) {
            if (!((Q) this.f56147c.get(i10)).isInitialized()) {
                this.f56149e = (byte) 0;
                return false;
            }
        }
        this.f56149e = (byte) 1;
        return true;
    }

    public X(C0109f c0109f, C0113j c0113j) {
        this.f56149e = (byte) -1;
        this.f56150f = -1;
        this.f56147c = Collections.EMPTY_LIST;
        this.f56148d = -1;
        C0107d c0107d = new C0107d();
        C0111h t9 = C0111h.t(c0107d, 1);
        boolean z5 = false;
        boolean z6 = false;
        while (!z5) {
            try {
                try {
                    try {
                        int n = c0109f.n();
                        if (n != 0) {
                            if (n == 10) {
                                if (!z6) {
                                    this.f56147c = new ArrayList();
                                    z6 = true;
                                }
                                this.f56147c.add(c0109f.g(Q.u, c0113j));
                            } else if (n != 16) {
                                if (!c0109f.q(n, t9)) {
                                }
                            } else {
                                this.f56146b |= 1;
                                this.f56148d = c0109f.k();
                            }
                        }
                        z5 = true;
                    } catch (IOException e10) {
                        C0122t c0122t = new C0122t(e10.getMessage());
                        c0122t.f944a = this;
                        throw c0122t;
                    }
                } catch (C0122t e11) {
                    e11.f944a = this;
                    throw e11;
                }
            } catch (Throwable th2) {
                if (z6) {
                    this.f56147c = Collections.unmodifiableList(this.f56147c);
                }
                try {
                    t9.k();
                } catch (IOException unused) {
                } catch (Throwable th3) {
                    this.f56145a = c0107d.c();
                    throw th3;
                }
                this.f56145a = c0107d.c();
                throw th2;
            }
        }
        if (z6) {
            this.f56147c = Collections.unmodifiableList(this.f56147c);
        }
        try {
            t9.k();
        } catch (IOException unused2) {
        } catch (Throwable th4) {
            this.f56145a = c0107d.c();
            throw th4;
        }
        this.f56145a = c0107d.c();
    }

    public X(C4987f c4987f) {
        this.f56149e = (byte) -1;
        this.f56150f = -1;
        this.f56145a = c4987f.f931a;
    }
}
