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

/* renamed from: uk.w, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C5003w extends AbstractC0120q {

    /* renamed from: l, reason: collision with root package name */
    public static final C5003w f56397l;
    public static final C4982a m = new C4982a(8);

    /* renamed from: a, reason: collision with root package name */
    public final AbstractC0108e f56398a;

    /* renamed from: b, reason: collision with root package name */
    public int f56399b;

    /* renamed from: c, reason: collision with root package name */
    public int f56400c;

    /* renamed from: d, reason: collision with root package name */
    public int f56401d;

    /* renamed from: e, reason: collision with root package name */
    public EnumC5002v f56402e;

    /* renamed from: f, reason: collision with root package name */
    public Q f56403f;

    /* renamed from: g, reason: collision with root package name */
    public int f56404g;

    /* renamed from: h, reason: collision with root package name */
    public List f56405h;

    /* renamed from: i, reason: collision with root package name */
    public List f56406i;

    /* renamed from: j, reason: collision with root package name */
    public byte f56407j;

    /* renamed from: k, reason: collision with root package name */
    public int f56408k;

    static {
        C5003w c5003w = new C5003w();
        f56397l = c5003w;
        c5003w.f56400c = 0;
        c5003w.f56401d = 0;
        c5003w.f56402e = EnumC5002v.TRUE;
        c5003w.f56403f = Q.f56081t;
        c5003w.f56404g = 0;
        List list = Collections.EMPTY_LIST;
        c5003w.f56405h = list;
        c5003w.f56406i = list;
    }

    public C5003w() {
        this.f56407j = (byte) -1;
        this.f56408k = -1;
        this.f56398a = AbstractC0108e.f909a;
    }

    @Override // Ak.AbstractC0105b
    public final int a() {
        int i10 = this.f56408k;
        if (i10 != -1) {
            return i10;
        }
        int d7 = (this.f56399b & 1) == 1 ? C0111h.d(1, this.f56400c) : 0;
        if ((this.f56399b & 2) == 2) {
            d7 += C0111h.d(2, this.f56401d);
        }
        if ((this.f56399b & 4) == 4) {
            d7 += C0111h.c(3, this.f56402e.f56396a);
        }
        if ((this.f56399b & 8) == 8) {
            d7 += C0111h.f(4, this.f56403f);
        }
        if ((this.f56399b & 16) == 16) {
            d7 += C0111h.d(5, this.f56404g);
        }
        for (int i11 = 0; i11 < this.f56405h.size(); i11++) {
            d7 += C0111h.f(6, (AbstractC0105b) this.f56405h.get(i11));
        }
        for (int i12 = 0; i12 < this.f56406i.size(); i12++) {
            d7 += C0111h.f(7, (AbstractC0105b) this.f56406i.get(i12));
        }
        int size = this.f56398a.size() + d7;
        this.f56408k = size;
        return size;
    }

    @Override // Ak.AbstractC0105b
    public final AbstractC0115l b() {
        return C5001u.e();
    }

    @Override // Ak.AbstractC0105b
    public final AbstractC0115l c() {
        C5001u e10 = C5001u.e();
        e10.f(this);
        return e10;
    }

    @Override // Ak.AbstractC0105b
    public final void d(C0111h c0111h) {
        a();
        if ((this.f56399b & 1) == 1) {
            c0111h.C(1, this.f56400c);
        }
        if ((this.f56399b & 2) == 2) {
            c0111h.C(2, this.f56401d);
        }
        if ((this.f56399b & 4) == 4) {
            c0111h.B(3, this.f56402e.f56396a);
        }
        if ((this.f56399b & 8) == 8) {
            c0111h.E(4, this.f56403f);
        }
        if ((this.f56399b & 16) == 16) {
            c0111h.C(5, this.f56404g);
        }
        for (int i10 = 0; i10 < this.f56405h.size(); i10++) {
            c0111h.E(6, (AbstractC0105b) this.f56405h.get(i10));
        }
        for (int i11 = 0; i11 < this.f56406i.size(); i11++) {
            c0111h.E(7, (AbstractC0105b) this.f56406i.get(i11));
        }
        c0111h.H(this.f56398a);
    }

    @Override // Ak.y
    public final boolean isInitialized() {
        byte b7 = this.f56407j;
        if (b7 == 1) {
            return true;
        }
        if (b7 == 0) {
            return false;
        }
        if ((this.f56399b & 8) == 8 && !this.f56403f.isInitialized()) {
            this.f56407j = (byte) 0;
            return false;
        }
        for (int i10 = 0; i10 < this.f56405h.size(); i10++) {
            if (!((C5003w) this.f56405h.get(i10)).isInitialized()) {
                this.f56407j = (byte) 0;
                return false;
            }
        }
        for (int i11 = 0; i11 < this.f56406i.size(); i11++) {
            if (!((C5003w) this.f56406i.get(i11)).isInitialized()) {
                this.f56407j = (byte) 0;
                return false;
            }
        }
        this.f56407j = (byte) 1;
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v6 */
    public C5003w(C0109f c0109f, C0113j c0113j) {
        EnumC5002v enumC5002v;
        this.f56407j = (byte) -1;
        this.f56408k = -1;
        boolean z5 = false;
        this.f56400c = 0;
        this.f56401d = 0;
        EnumC5002v enumC5002v2 = EnumC5002v.TRUE;
        this.f56402e = enumC5002v2;
        this.f56403f = Q.f56081t;
        this.f56404g = 0;
        List list = Collections.EMPTY_LIST;
        this.f56405h = list;
        this.f56406i = list;
        C0107d c0107d = new C0107d();
        C0111h t9 = C0111h.t(c0107d, 1);
        char c2 = 0;
        while (!z5) {
            try {
                try {
                    try {
                        int n = c0109f.n();
                        if (n != 0) {
                            if (n == 8) {
                                this.f56399b |= 1;
                                this.f56400c = c0109f.k();
                            } else if (n != 16) {
                                P p10 = null;
                                EnumC5002v enumC5002v3 = null;
                                if (n == 24) {
                                    int k10 = c0109f.k();
                                    if (k10 != 0) {
                                        if (k10 == 1) {
                                            enumC5002v3 = EnumC5002v.FALSE;
                                        } else if (k10 == 2) {
                                            enumC5002v3 = EnumC5002v.NULL;
                                        }
                                        enumC5002v = enumC5002v3;
                                    } else {
                                        enumC5002v = enumC5002v2;
                                    }
                                    if (enumC5002v == null) {
                                        t9.L(n);
                                        t9.L(k10);
                                    } else {
                                        this.f56399b |= 4;
                                        this.f56402e = enumC5002v;
                                    }
                                } else if (n == 34) {
                                    if ((this.f56399b & 8) == 8) {
                                        Q q5 = this.f56403f;
                                        q5.getClass();
                                        p10 = Q.p(q5);
                                    }
                                    P p11 = p10;
                                    Q q10 = (Q) c0109f.g(Q.u, c0113j);
                                    this.f56403f = q10;
                                    if (p11 != null) {
                                        p11.g(q10);
                                        this.f56403f = p11.e();
                                    }
                                    this.f56399b |= 8;
                                } else if (n != 40) {
                                    C4982a c4982a = m;
                                    if (n == 50) {
                                        int i10 = (c2 == true ? 1 : 0) & 32;
                                        c2 = c2;
                                        if (i10 != 32) {
                                            this.f56405h = new ArrayList();
                                            c2 = (c2 == true ? 1 : 0) | ' ';
                                        }
                                        this.f56405h.add(c0109f.g(c4982a, c0113j));
                                    } else if (n != 58) {
                                        if (!c0109f.q(n, t9)) {
                                        }
                                    } else {
                                        int i11 = (c2 == true ? 1 : 0) & 64;
                                        c2 = c2;
                                        if (i11 != 64) {
                                            this.f56406i = new ArrayList();
                                            c2 = (c2 == true ? 1 : 0) | '@';
                                        }
                                        this.f56406i.add(c0109f.g(c4982a, c0113j));
                                    }
                                } else {
                                    this.f56399b |= 16;
                                    this.f56404g = c0109f.k();
                                }
                            } else {
                                this.f56399b |= 2;
                                this.f56401d = c0109f.k();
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
                if (((c2 == true ? 1 : 0) & 32) == 32) {
                    this.f56405h = Collections.unmodifiableList(this.f56405h);
                }
                if (((c2 == true ? 1 : 0) & 64) == 64) {
                    this.f56406i = Collections.unmodifiableList(this.f56406i);
                }
                try {
                    t9.k();
                } catch (IOException unused) {
                } catch (Throwable th3) {
                    this.f56398a = c0107d.c();
                    throw th3;
                }
                this.f56398a = c0107d.c();
                throw th2;
            }
        }
        if (((c2 == true ? 1 : 0) & 32) == 32) {
            this.f56405h = Collections.unmodifiableList(this.f56405h);
        }
        if (((c2 == true ? 1 : 0) & 64) == 64) {
            this.f56406i = Collections.unmodifiableList(this.f56406i);
        }
        try {
            t9.k();
        } catch (IOException unused2) {
        } catch (Throwable th4) {
            this.f56398a = c0107d.c();
            throw th4;
        }
        this.f56398a = c0107d.c();
    }

    public C5003w(C5001u c5001u) {
        this.f56407j = (byte) -1;
        this.f56408k = -1;
        this.f56398a = c5001u.f931a;
    }
}
