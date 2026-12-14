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

/* loaded from: classes4.dex */
public final class Z extends AbstractC0117n {

    /* renamed from: l, reason: collision with root package name */
    public static final Z f56158l;
    public static final C4982a m = new C4982a(21);

    /* renamed from: b, reason: collision with root package name */
    public final AbstractC0108e f56159b;

    /* renamed from: c, reason: collision with root package name */
    public int f56160c;

    /* renamed from: d, reason: collision with root package name */
    public int f56161d;

    /* renamed from: e, reason: collision with root package name */
    public int f56162e;

    /* renamed from: f, reason: collision with root package name */
    public Q f56163f;

    /* renamed from: g, reason: collision with root package name */
    public int f56164g;

    /* renamed from: h, reason: collision with root package name */
    public Q f56165h;

    /* renamed from: i, reason: collision with root package name */
    public int f56166i;

    /* renamed from: j, reason: collision with root package name */
    public byte f56167j;

    /* renamed from: k, reason: collision with root package name */
    public int f56168k;

    static {
        Z z5 = new Z();
        f56158l = z5;
        z5.f56161d = 0;
        z5.f56162e = 0;
        Q q5 = Q.f56081t;
        z5.f56163f = q5;
        z5.f56164g = 0;
        z5.f56165h = q5;
        z5.f56166i = 0;
    }

    public Z(Y y6) {
        super(y6);
        this.f56167j = (byte) -1;
        this.f56168k = -1;
        this.f56159b = y6.f931a;
    }

    @Override // Ak.AbstractC0105b
    public final int a() {
        int i10 = this.f56168k;
        if (i10 != -1) {
            return i10;
        }
        int d7 = (this.f56160c & 1) == 1 ? C0111h.d(1, this.f56161d) : 0;
        if ((this.f56160c & 2) == 2) {
            d7 += C0111h.d(2, this.f56162e);
        }
        if ((this.f56160c & 4) == 4) {
            d7 += C0111h.f(3, this.f56163f);
        }
        if ((this.f56160c & 16) == 16) {
            d7 += C0111h.f(4, this.f56165h);
        }
        if ((this.f56160c & 8) == 8) {
            d7 += C0111h.d(5, this.f56164g);
        }
        if ((this.f56160c & 32) == 32) {
            d7 += C0111h.d(6, this.f56166i);
        }
        int size = this.f56159b.size() + h() + d7;
        this.f56168k = size;
        return size;
    }

    @Override // Ak.AbstractC0105b
    public final AbstractC0115l b() {
        Y y6 = new Y();
        Q q5 = Q.f56081t;
        y6.f56154g = q5;
        y6.f56156i = q5;
        return y6;
    }

    @Override // Ak.AbstractC0105b
    public final AbstractC0115l c() {
        Y y6 = new Y();
        Q q5 = Q.f56081t;
        y6.f56154g = q5;
        y6.f56156i = q5;
        y6.f(this);
        return y6;
    }

    @Override // Ak.AbstractC0105b
    public final void d(C0111h c0111h) {
        a();
        Y.i iVar = new Y.i(this);
        if ((this.f56160c & 1) == 1) {
            c0111h.C(1, this.f56161d);
        }
        if ((this.f56160c & 2) == 2) {
            c0111h.C(2, this.f56162e);
        }
        if ((this.f56160c & 4) == 4) {
            c0111h.E(3, this.f56163f);
        }
        if ((this.f56160c & 16) == 16) {
            c0111h.E(4, this.f56165h);
        }
        if ((this.f56160c & 8) == 8) {
            c0111h.C(5, this.f56164g);
        }
        if ((this.f56160c & 32) == 32) {
            c0111h.C(6, this.f56166i);
        }
        iVar.X0(200, c0111h);
        c0111h.H(this.f56159b);
    }

    @Override // Ak.y
    public final AbstractC0105b getDefaultInstanceForType() {
        return f56158l;
    }

    @Override // Ak.y
    public final boolean isInitialized() {
        byte b7 = this.f56167j;
        if (b7 == 1) {
            return true;
        }
        if (b7 == 0) {
            return false;
        }
        int i10 = this.f56160c;
        if ((i10 & 2) != 2) {
            this.f56167j = (byte) 0;
            return false;
        }
        if ((i10 & 4) == 4 && !this.f56163f.isInitialized()) {
            this.f56167j = (byte) 0;
            return false;
        }
        if ((this.f56160c & 16) == 16 && !this.f56165h.isInitialized()) {
            this.f56167j = (byte) 0;
            return false;
        }
        if (g()) {
            this.f56167j = (byte) 1;
            return true;
        }
        this.f56167j = (byte) 0;
        return false;
    }

    public Z() {
        this.f56167j = (byte) -1;
        this.f56168k = -1;
        this.f56159b = AbstractC0108e.f909a;
    }

    public Z(C0109f c0109f, C0113j c0113j) {
        this.f56167j = (byte) -1;
        this.f56168k = -1;
        boolean z5 = false;
        this.f56161d = 0;
        this.f56162e = 0;
        Q q5 = Q.f56081t;
        this.f56163f = q5;
        this.f56164g = 0;
        this.f56165h = q5;
        this.f56166i = 0;
        C0107d c0107d = new C0107d();
        C0111h t9 = C0111h.t(c0107d, 1);
        while (!z5) {
            try {
                try {
                    int n = c0109f.n();
                    if (n != 0) {
                        if (n == 8) {
                            this.f56160c |= 1;
                            this.f56161d = c0109f.k();
                        } else if (n != 16) {
                            P p10 = null;
                            if (n == 26) {
                                if ((this.f56160c & 4) == 4) {
                                    Q q10 = this.f56163f;
                                    q10.getClass();
                                    p10 = Q.p(q10);
                                }
                                Q q11 = (Q) c0109f.g(Q.u, c0113j);
                                this.f56163f = q11;
                                if (p10 != null) {
                                    p10.g(q11);
                                    this.f56163f = p10.e();
                                }
                                this.f56160c |= 4;
                            } else if (n == 34) {
                                if ((this.f56160c & 16) == 16) {
                                    Q q12 = this.f56165h;
                                    q12.getClass();
                                    p10 = Q.p(q12);
                                }
                                Q q13 = (Q) c0109f.g(Q.u, c0113j);
                                this.f56165h = q13;
                                if (p10 != null) {
                                    p10.g(q13);
                                    this.f56165h = p10.e();
                                }
                                this.f56160c |= 16;
                            } else if (n == 40) {
                                this.f56160c |= 8;
                                this.f56164g = c0109f.k();
                            } else if (n != 48) {
                                if (!l(c0109f, t9, c0113j, n)) {
                                }
                            } else {
                                this.f56160c |= 32;
                                this.f56166i = c0109f.k();
                            }
                        } else {
                            this.f56160c |= 2;
                            this.f56162e = c0109f.k();
                        }
                    }
                    z5 = true;
                } catch (Throwable th2) {
                    try {
                        t9.k();
                    } catch (IOException unused) {
                    } catch (Throwable th3) {
                        this.f56159b = c0107d.c();
                        throw th3;
                    }
                    this.f56159b = c0107d.c();
                    k();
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
            this.f56159b = c0107d.c();
            throw th4;
        }
        this.f56159b = c0107d.c();
        k();
    }
}
