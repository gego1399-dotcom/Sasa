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
public final class r extends AbstractC0120q {

    /* renamed from: i, reason: collision with root package name */
    public static final r f56365i;

    /* renamed from: j, reason: collision with root package name */
    public static final C4982a f56366j = new C4982a(6);

    /* renamed from: a, reason: collision with root package name */
    public final AbstractC0108e f56367a;

    /* renamed from: b, reason: collision with root package name */
    public int f56368b;

    /* renamed from: c, reason: collision with root package name */
    public EnumC4997p f56369c;

    /* renamed from: d, reason: collision with root package name */
    public List f56370d;

    /* renamed from: e, reason: collision with root package name */
    public C5003w f56371e;

    /* renamed from: f, reason: collision with root package name */
    public EnumC4998q f56372f;

    /* renamed from: g, reason: collision with root package name */
    public byte f56373g;

    /* renamed from: h, reason: collision with root package name */
    public int f56374h;

    static {
        r rVar = new r();
        f56365i = rVar;
        rVar.f56369c = EnumC4997p.RETURNS_CONSTANT;
        rVar.f56370d = Collections.EMPTY_LIST;
        rVar.f56371e = C5003w.f56397l;
        rVar.f56372f = EnumC4998q.AT_MOST_ONCE;
    }

    public r() {
        this.f56373g = (byte) -1;
        this.f56374h = -1;
        this.f56367a = AbstractC0108e.f909a;
    }

    @Override // Ak.AbstractC0105b
    public final int a() {
        int i10 = this.f56374h;
        if (i10 != -1) {
            return i10;
        }
        int c2 = (this.f56368b & 1) == 1 ? C0111h.c(1, this.f56369c.f56359a) : 0;
        for (int i11 = 0; i11 < this.f56370d.size(); i11++) {
            c2 += C0111h.f(2, (AbstractC0105b) this.f56370d.get(i11));
        }
        if ((this.f56368b & 2) == 2) {
            c2 += C0111h.f(3, this.f56371e);
        }
        if ((this.f56368b & 4) == 4) {
            c2 += C0111h.c(4, this.f56372f.f56364a);
        }
        int size = this.f56367a.size() + c2;
        this.f56374h = size;
        return size;
    }

    @Override // Ak.AbstractC0105b
    public final AbstractC0115l b() {
        return C4996o.e();
    }

    @Override // Ak.AbstractC0105b
    public final AbstractC0115l c() {
        C4996o e10 = C4996o.e();
        e10.f(this);
        return e10;
    }

    @Override // Ak.AbstractC0105b
    public final void d(C0111h c0111h) {
        a();
        if ((this.f56368b & 1) == 1) {
            c0111h.B(1, this.f56369c.f56359a);
        }
        for (int i10 = 0; i10 < this.f56370d.size(); i10++) {
            c0111h.E(2, (AbstractC0105b) this.f56370d.get(i10));
        }
        if ((this.f56368b & 2) == 2) {
            c0111h.E(3, this.f56371e);
        }
        if ((this.f56368b & 4) == 4) {
            c0111h.B(4, this.f56372f.f56364a);
        }
        c0111h.H(this.f56367a);
    }

    @Override // Ak.y
    public final boolean isInitialized() {
        byte b7 = this.f56373g;
        if (b7 == 1) {
            return true;
        }
        if (b7 == 0) {
            return false;
        }
        for (int i10 = 0; i10 < this.f56370d.size(); i10++) {
            if (!((C5003w) this.f56370d.get(i10)).isInitialized()) {
                this.f56373g = (byte) 0;
                return false;
            }
        }
        if ((this.f56368b & 2) != 2 || this.f56371e.isInitialized()) {
            this.f56373g = (byte) 1;
            return true;
        }
        this.f56373g = (byte) 0;
        return false;
    }

    public r(C0109f c0109f, C0113j c0113j) {
        this.f56373g = (byte) -1;
        this.f56374h = -1;
        EnumC4997p enumC4997p = EnumC4997p.RETURNS_CONSTANT;
        this.f56369c = enumC4997p;
        this.f56370d = Collections.EMPTY_LIST;
        this.f56371e = C5003w.f56397l;
        EnumC4998q enumC4998q = EnumC4998q.AT_MOST_ONCE;
        this.f56372f = enumC4998q;
        C0107d c0107d = new C0107d();
        C0111h t9 = C0111h.t(c0107d, 1);
        boolean z5 = false;
        char c2 = 0;
        while (!z5) {
            try {
                try {
                    int n = c0109f.n();
                    if (n != 0) {
                        EnumC4998q enumC4998q2 = null;
                        EnumC4997p enumC4997p2 = null;
                        C5001u c5001u = null;
                        if (n == 8) {
                            int k10 = c0109f.k();
                            if (k10 == 0) {
                                enumC4997p2 = enumC4997p;
                            } else if (k10 == 1) {
                                enumC4997p2 = EnumC4997p.CALLS;
                            } else if (k10 == 2) {
                                enumC4997p2 = EnumC4997p.RETURNS_NOT_NULL;
                            }
                            if (enumC4997p2 == null) {
                                t9.L(n);
                                t9.L(k10);
                            } else {
                                this.f56368b |= 1;
                                this.f56369c = enumC4997p2;
                            }
                        } else if (n == 18) {
                            int i10 = (c2 == true ? 1 : 0) & 2;
                            c2 = c2;
                            if (i10 != 2) {
                                this.f56370d = new ArrayList();
                                c2 = 2;
                            }
                            this.f56370d.add(c0109f.g(C5003w.m, c0113j));
                        } else if (n == 26) {
                            if ((this.f56368b & 2) == 2) {
                                C5003w c5003w = this.f56371e;
                                c5003w.getClass();
                                c5001u = C5001u.e();
                                c5001u.f(c5003w);
                            }
                            C5003w c5003w2 = (C5003w) c0109f.g(C5003w.m, c0113j);
                            this.f56371e = c5003w2;
                            if (c5001u != null) {
                                c5001u.f(c5003w2);
                                this.f56371e = c5001u.d();
                            }
                            this.f56368b |= 2;
                        } else if (n != 32) {
                            if (!c0109f.q(n, t9)) {
                            }
                        } else {
                            int k11 = c0109f.k();
                            if (k11 == 0) {
                                enumC4998q2 = enumC4998q;
                            } else if (k11 == 1) {
                                enumC4998q2 = EnumC4998q.EXACTLY_ONCE;
                            } else if (k11 == 2) {
                                enumC4998q2 = EnumC4998q.AT_LEAST_ONCE;
                            }
                            if (enumC4998q2 == null) {
                                t9.L(n);
                                t9.L(k11);
                            } else {
                                this.f56368b |= 4;
                                this.f56372f = enumC4998q2;
                            }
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
                if (((c2 == true ? 1 : 0) & 2) == 2) {
                    this.f56370d = Collections.unmodifiableList(this.f56370d);
                }
                try {
                    t9.k();
                } catch (IOException unused) {
                } catch (Throwable th3) {
                    this.f56367a = c0107d.c();
                    throw th3;
                }
                this.f56367a = c0107d.c();
                throw th2;
            }
        }
        if (((c2 == true ? 1 : 0) & 2) == 2) {
            this.f56370d = Collections.unmodifiableList(this.f56370d);
        }
        try {
            t9.k();
        } catch (IOException unused2) {
        } catch (Throwable th4) {
            this.f56367a = c0107d.c();
            throw th4;
        }
        this.f56367a = c0107d.c();
    }

    public r(C4996o c4996o) {
        this.f56373g = (byte) -1;
        this.f56374h = -1;
        this.f56367a = c4996o.f931a;
    }
}
