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
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: uk.l, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C4993l extends AbstractC0117n {

    /* renamed from: i, reason: collision with root package name */
    public static final C4993l f56332i;

    /* renamed from: j, reason: collision with root package name */
    public static final C4982a f56333j = new C4982a(4);

    /* renamed from: b, reason: collision with root package name */
    public final AbstractC0108e f56334b;

    /* renamed from: c, reason: collision with root package name */
    public int f56335c;

    /* renamed from: d, reason: collision with root package name */
    public int f56336d;

    /* renamed from: e, reason: collision with root package name */
    public List f56337e;

    /* renamed from: f, reason: collision with root package name */
    public List f56338f;

    /* renamed from: g, reason: collision with root package name */
    public byte f56339g;

    /* renamed from: h, reason: collision with root package name */
    public int f56340h;

    static {
        C4993l c4993l = new C4993l();
        f56332i = c4993l;
        c4993l.f56336d = 6;
        List list = Collections.EMPTY_LIST;
        c4993l.f56337e = list;
        c4993l.f56338f = list;
    }

    public C4993l(C4992k c4992k) {
        super(c4992k);
        this.f56339g = (byte) -1;
        this.f56340h = -1;
        this.f56334b = c4992k.f931a;
    }

    @Override // Ak.AbstractC0105b
    public final int a() {
        int i10 = this.f56340h;
        if (i10 != -1) {
            return i10;
        }
        int d7 = (this.f56335c & 1) == 1 ? C0111h.d(1, this.f56336d) : 0;
        for (int i11 = 0; i11 < this.f56337e.size(); i11++) {
            d7 += C0111h.f(2, (AbstractC0105b) this.f56337e.get(i11));
        }
        int i12 = 0;
        for (int i13 = 0; i13 < this.f56338f.size(); i13++) {
            i12 += C0111h.e(((Integer) this.f56338f.get(i13)).intValue());
        }
        int size = this.f56334b.size() + h() + (this.f56338f.size() * 2) + d7 + i12;
        this.f56340h = size;
        return size;
    }

    @Override // Ak.AbstractC0105b
    public final AbstractC0115l b() {
        return C4992k.f();
    }

    @Override // Ak.AbstractC0105b
    public final AbstractC0115l c() {
        C4992k f6 = C4992k.f();
        f6.g(this);
        return f6;
    }

    @Override // Ak.AbstractC0105b
    public final void d(C0111h c0111h) {
        a();
        Y.i iVar = new Y.i(this);
        if ((this.f56335c & 1) == 1) {
            c0111h.C(1, this.f56336d);
        }
        for (int i10 = 0; i10 < this.f56337e.size(); i10++) {
            c0111h.E(2, (AbstractC0105b) this.f56337e.get(i10));
        }
        for (int i11 = 0; i11 < this.f56338f.size(); i11++) {
            c0111h.C(31, ((Integer) this.f56338f.get(i11)).intValue());
        }
        iVar.X0(19000, c0111h);
        c0111h.H(this.f56334b);
    }

    @Override // Ak.y
    public final AbstractC0105b getDefaultInstanceForType() {
        return f56332i;
    }

    @Override // Ak.y
    public final boolean isInitialized() {
        byte b7 = this.f56339g;
        if (b7 == 1) {
            return true;
        }
        if (b7 == 0) {
            return false;
        }
        for (int i10 = 0; i10 < this.f56337e.size(); i10++) {
            if (!((Z) this.f56337e.get(i10)).isInitialized()) {
                this.f56339g = (byte) 0;
                return false;
            }
        }
        if (g()) {
            this.f56339g = (byte) 1;
            return true;
        }
        this.f56339g = (byte) 0;
        return false;
    }

    public C4993l() {
        this.f56339g = (byte) -1;
        this.f56340h = -1;
        this.f56334b = AbstractC0108e.f909a;
    }

    public C4993l(C0109f c0109f, C0113j c0113j) {
        this.f56339g = (byte) -1;
        this.f56340h = -1;
        this.f56336d = 6;
        List list = Collections.EMPTY_LIST;
        this.f56337e = list;
        this.f56338f = list;
        C0107d c0107d = new C0107d();
        C0111h t9 = C0111h.t(c0107d, 1);
        boolean z5 = false;
        int i10 = 0;
        while (!z5) {
            try {
                try {
                    int n = c0109f.n();
                    if (n != 0) {
                        if (n == 8) {
                            this.f56335c |= 1;
                            this.f56336d = c0109f.k();
                        } else if (n == 18) {
                            if ((i10 & 2) != 2) {
                                this.f56337e = new ArrayList();
                                i10 |= 2;
                            }
                            this.f56337e.add(c0109f.g(Z.m, c0113j));
                        } else if (n == 248) {
                            if ((i10 & 4) != 4) {
                                this.f56338f = new ArrayList();
                                i10 |= 4;
                            }
                            this.f56338f.add(Integer.valueOf(c0109f.k()));
                        } else if (n != 250) {
                            if (!l(c0109f, t9, c0113j, n)) {
                            }
                        } else {
                            int d7 = c0109f.d(c0109f.k());
                            if ((i10 & 4) != 4 && c0109f.b() > 0) {
                                this.f56338f = new ArrayList();
                                i10 |= 4;
                            }
                            while (c0109f.b() > 0) {
                                this.f56338f.add(Integer.valueOf(c0109f.k()));
                            }
                            c0109f.c(d7);
                        }
                    }
                    z5 = true;
                } catch (Throwable th2) {
                    if ((i10 & 2) == 2) {
                        this.f56337e = Collections.unmodifiableList(this.f56337e);
                    }
                    if ((i10 & 4) == 4) {
                        this.f56338f = Collections.unmodifiableList(this.f56338f);
                    }
                    try {
                        t9.k();
                    } catch (IOException unused) {
                    } catch (Throwable th3) {
                        this.f56334b = c0107d.c();
                        throw th3;
                    }
                    this.f56334b = c0107d.c();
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
        if ((i10 & 2) == 2) {
            this.f56337e = Collections.unmodifiableList(this.f56337e);
        }
        if ((i10 & 4) == 4) {
            this.f56338f = Collections.unmodifiableList(this.f56338f);
        }
        try {
            t9.k();
        } catch (IOException unused2) {
        } catch (Throwable th4) {
            this.f56334b = c0107d.c();
            throw th4;
        }
        this.f56334b = c0107d.c();
        k();
    }
}
