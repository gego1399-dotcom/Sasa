package uk;

import Ak.AbstractC0108e;
import Ak.AbstractC0115l;
import Ak.AbstractC0120q;
import Ak.C0107d;
import Ak.C0109f;
import Ak.C0111h;
import Ak.C0122t;
import java.io.IOException;

/* loaded from: classes4.dex */
public final class d0 extends AbstractC0120q {

    /* renamed from: k, reason: collision with root package name */
    public static final d0 f56226k;

    /* renamed from: l, reason: collision with root package name */
    public static final C4982a f56227l = new C4982a(22);

    /* renamed from: a, reason: collision with root package name */
    public final AbstractC0108e f56228a;

    /* renamed from: b, reason: collision with root package name */
    public int f56229b;

    /* renamed from: c, reason: collision with root package name */
    public int f56230c;

    /* renamed from: d, reason: collision with root package name */
    public int f56231d;

    /* renamed from: e, reason: collision with root package name */
    public b0 f56232e;

    /* renamed from: f, reason: collision with root package name */
    public int f56233f;

    /* renamed from: g, reason: collision with root package name */
    public int f56234g;

    /* renamed from: h, reason: collision with root package name */
    public c0 f56235h;

    /* renamed from: i, reason: collision with root package name */
    public byte f56236i;

    /* renamed from: j, reason: collision with root package name */
    public int f56237j;

    static {
        d0 d0Var = new d0();
        f56226k = d0Var;
        d0Var.f56230c = 0;
        d0Var.f56231d = 0;
        d0Var.f56232e = b0.ERROR;
        d0Var.f56233f = 0;
        d0Var.f56234g = 0;
        d0Var.f56235h = c0.LANGUAGE_VERSION;
    }

    public d0() {
        this.f56236i = (byte) -1;
        this.f56237j = -1;
        this.f56228a = AbstractC0108e.f909a;
    }

    @Override // Ak.AbstractC0105b
    public final int a() {
        int i10 = this.f56237j;
        if (i10 != -1) {
            return i10;
        }
        int d7 = (this.f56229b & 1) == 1 ? C0111h.d(1, this.f56230c) : 0;
        if ((this.f56229b & 2) == 2) {
            d7 += C0111h.d(2, this.f56231d);
        }
        if ((this.f56229b & 4) == 4) {
            d7 += C0111h.c(3, this.f56232e.f56192a);
        }
        if ((this.f56229b & 8) == 8) {
            d7 += C0111h.d(4, this.f56233f);
        }
        if ((this.f56229b & 16) == 16) {
            d7 += C0111h.d(5, this.f56234g);
        }
        if ((this.f56229b & 32) == 32) {
            d7 += C0111h.c(6, this.f56235h.f56210a);
        }
        int size = this.f56228a.size() + d7;
        this.f56237j = size;
        return size;
    }

    @Override // Ak.AbstractC0105b
    public final AbstractC0115l b() {
        return a0.e();
    }

    @Override // Ak.AbstractC0105b
    public final AbstractC0115l c() {
        a0 e10 = a0.e();
        e10.f(this);
        return e10;
    }

    @Override // Ak.AbstractC0105b
    public final void d(C0111h c0111h) {
        a();
        if ((this.f56229b & 1) == 1) {
            c0111h.C(1, this.f56230c);
        }
        if ((this.f56229b & 2) == 2) {
            c0111h.C(2, this.f56231d);
        }
        if ((this.f56229b & 4) == 4) {
            c0111h.B(3, this.f56232e.f56192a);
        }
        if ((this.f56229b & 8) == 8) {
            c0111h.C(4, this.f56233f);
        }
        if ((this.f56229b & 16) == 16) {
            c0111h.C(5, this.f56234g);
        }
        if ((this.f56229b & 32) == 32) {
            c0111h.B(6, this.f56235h.f56210a);
        }
        c0111h.H(this.f56228a);
    }

    @Override // Ak.y
    public final boolean isInitialized() {
        if (this.f56236i == 1) {
            return true;
        }
        this.f56236i = (byte) 1;
        return true;
    }

    public d0(C0109f c0109f) {
        this.f56236i = (byte) -1;
        this.f56237j = -1;
        boolean z5 = false;
        this.f56230c = 0;
        this.f56231d = 0;
        b0 b0Var = b0.ERROR;
        this.f56232e = b0Var;
        this.f56233f = 0;
        this.f56234g = 0;
        c0 c0Var = c0.LANGUAGE_VERSION;
        this.f56235h = c0Var;
        C0107d c0107d = new C0107d();
        C0111h t9 = C0111h.t(c0107d, 1);
        while (!z5) {
            try {
                try {
                    int n = c0109f.n();
                    if (n != 0) {
                        if (n == 8) {
                            this.f56229b |= 1;
                            this.f56230c = c0109f.k();
                        } else if (n != 16) {
                            c0 c0Var2 = null;
                            b0 b0Var2 = null;
                            if (n == 24) {
                                int k10 = c0109f.k();
                                if (k10 == 0) {
                                    b0Var2 = b0.WARNING;
                                } else if (k10 == 1) {
                                    b0Var2 = b0Var;
                                } else if (k10 == 2) {
                                    b0Var2 = b0.HIDDEN;
                                }
                                if (b0Var2 == null) {
                                    t9.L(n);
                                    t9.L(k10);
                                } else {
                                    this.f56229b |= 4;
                                    this.f56232e = b0Var2;
                                }
                            } else if (n == 32) {
                                this.f56229b |= 8;
                                this.f56233f = c0109f.k();
                            } else if (n == 40) {
                                this.f56229b |= 16;
                                this.f56234g = c0109f.k();
                            } else if (n != 48) {
                                if (!c0109f.q(n, t9)) {
                                }
                            } else {
                                int k11 = c0109f.k();
                                if (k11 == 0) {
                                    c0Var2 = c0Var;
                                } else if (k11 == 1) {
                                    c0Var2 = c0.COMPILER_VERSION;
                                } else if (k11 == 2) {
                                    c0Var2 = c0.API_VERSION;
                                }
                                if (c0Var2 == null) {
                                    t9.L(n);
                                    t9.L(k11);
                                } else {
                                    this.f56229b |= 32;
                                    this.f56235h = c0Var2;
                                }
                            }
                        } else {
                            this.f56229b |= 2;
                            this.f56231d = c0109f.k();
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
                    this.f56228a = c0107d.c();
                    throw th3;
                }
                this.f56228a = c0107d.c();
                throw th2;
            }
        }
        try {
            t9.k();
        } catch (IOException unused2) {
        } catch (Throwable th4) {
            this.f56228a = c0107d.c();
            throw th4;
        }
        this.f56228a = c0107d.c();
    }

    public d0(a0 a0Var) {
        this.f56236i = (byte) -1;
        this.f56237j = -1;
        this.f56228a = a0Var.f931a;
    }
}
