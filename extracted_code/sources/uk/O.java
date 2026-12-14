package uk;

import Ak.AbstractC0108e;
import Ak.AbstractC0115l;
import Ak.AbstractC0120q;
import Ak.C0107d;
import Ak.C0109f;
import Ak.C0111h;
import Ak.C0113j;
import Ak.C0122t;
import java.io.IOException;

/* loaded from: classes4.dex */
public final class O extends AbstractC0120q {

    /* renamed from: h, reason: collision with root package name */
    public static final O f56059h;

    /* renamed from: i, reason: collision with root package name */
    public static final C4982a f56060i = new C4982a(17);

    /* renamed from: a, reason: collision with root package name */
    public final AbstractC0108e f56061a;

    /* renamed from: b, reason: collision with root package name */
    public int f56062b;

    /* renamed from: c, reason: collision with root package name */
    public N f56063c;

    /* renamed from: d, reason: collision with root package name */
    public Q f56064d;

    /* renamed from: e, reason: collision with root package name */
    public int f56065e;

    /* renamed from: f, reason: collision with root package name */
    public byte f56066f;

    /* renamed from: g, reason: collision with root package name */
    public int f56067g;

    static {
        O o3 = new O();
        f56059h = o3;
        o3.f56063c = N.INV;
        o3.f56064d = Q.f56081t;
        o3.f56065e = 0;
    }

    public O() {
        this.f56066f = (byte) -1;
        this.f56067g = -1;
        this.f56061a = AbstractC0108e.f909a;
    }

    @Override // Ak.AbstractC0105b
    public final int a() {
        int i10 = this.f56067g;
        if (i10 != -1) {
            return i10;
        }
        int c2 = (this.f56062b & 1) == 1 ? C0111h.c(1, this.f56063c.f56058a) : 0;
        if ((this.f56062b & 2) == 2) {
            c2 += C0111h.f(2, this.f56064d);
        }
        if ((this.f56062b & 4) == 4) {
            c2 += C0111h.d(3, this.f56065e);
        }
        int size = this.f56061a.size() + c2;
        this.f56067g = size;
        return size;
    }

    @Override // Ak.AbstractC0105b
    public final AbstractC0115l b() {
        return M.e();
    }

    @Override // Ak.AbstractC0105b
    public final AbstractC0115l c() {
        M e10 = M.e();
        e10.f(this);
        return e10;
    }

    @Override // Ak.AbstractC0105b
    public final void d(C0111h c0111h) {
        a();
        if ((this.f56062b & 1) == 1) {
            c0111h.B(1, this.f56063c.f56058a);
        }
        if ((this.f56062b & 2) == 2) {
            c0111h.E(2, this.f56064d);
        }
        if ((this.f56062b & 4) == 4) {
            c0111h.C(3, this.f56065e);
        }
        c0111h.H(this.f56061a);
    }

    @Override // Ak.y
    public final boolean isInitialized() {
        byte b7 = this.f56066f;
        if (b7 == 1) {
            return true;
        }
        if (b7 == 0) {
            return false;
        }
        if ((this.f56062b & 2) != 2 || this.f56064d.isInitialized()) {
            this.f56066f = (byte) 1;
            return true;
        }
        this.f56066f = (byte) 0;
        return false;
    }

    public O(C0109f c0109f, C0113j c0113j) {
        this.f56066f = (byte) -1;
        this.f56067g = -1;
        N n = N.INV;
        this.f56063c = n;
        this.f56064d = Q.f56081t;
        boolean z5 = false;
        this.f56065e = 0;
        C0107d c0107d = new C0107d();
        C0111h t9 = C0111h.t(c0107d, 1);
        while (!z5) {
            try {
                try {
                    int n3 = c0109f.n();
                    if (n3 != 0) {
                        P p10 = null;
                        N n10 = null;
                        if (n3 == 8) {
                            int k10 = c0109f.k();
                            if (k10 == 0) {
                                n10 = N.IN;
                            } else if (k10 == 1) {
                                n10 = N.OUT;
                            } else if (k10 == 2) {
                                n10 = n;
                            } else if (k10 == 3) {
                                n10 = N.STAR;
                            }
                            if (n10 == null) {
                                t9.L(n3);
                                t9.L(k10);
                            } else {
                                this.f56062b |= 1;
                                this.f56063c = n10;
                            }
                        } else if (n3 == 18) {
                            if ((this.f56062b & 2) == 2) {
                                Q q5 = this.f56064d;
                                q5.getClass();
                                p10 = Q.p(q5);
                            }
                            Q q10 = (Q) c0109f.g(Q.u, c0113j);
                            this.f56064d = q10;
                            if (p10 != null) {
                                p10.g(q10);
                                this.f56064d = p10.e();
                            }
                            this.f56062b |= 2;
                        } else if (n3 != 24) {
                            if (!c0109f.q(n3, t9)) {
                            }
                        } else {
                            this.f56062b |= 4;
                            this.f56065e = c0109f.k();
                        }
                    }
                    z5 = true;
                } catch (Throwable th2) {
                    try {
                        t9.k();
                    } catch (IOException unused) {
                    } catch (Throwable th3) {
                        this.f56061a = c0107d.c();
                        throw th3;
                    }
                    this.f56061a = c0107d.c();
                    throw th2;
                }
            } catch (C0122t e10) {
                e10.f944a = this;
                throw e10;
            } catch (IOException e11) {
                C0122t c0122t = new C0122t(e11.getMessage());
                c0122t.f944a = this;
                throw c0122t;
            }
        }
        try {
            t9.k();
        } catch (IOException unused2) {
        } catch (Throwable th4) {
            this.f56061a = c0107d.c();
            throw th4;
        }
        this.f56061a = c0107d.c();
    }

    public O(M m) {
        this.f56066f = (byte) -1;
        this.f56067g = -1;
        this.f56061a = m.f931a;
    }
}
