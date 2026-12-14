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

/* loaded from: classes4.dex */
public final class W extends AbstractC0117n {
    public static final W m;
    public static final C4982a n = new C4982a(19);

    /* renamed from: b, reason: collision with root package name */
    public final AbstractC0108e f56132b;

    /* renamed from: c, reason: collision with root package name */
    public int f56133c;

    /* renamed from: d, reason: collision with root package name */
    public int f56134d;

    /* renamed from: e, reason: collision with root package name */
    public int f56135e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f56136f;

    /* renamed from: g, reason: collision with root package name */
    public V f56137g;

    /* renamed from: h, reason: collision with root package name */
    public List f56138h;

    /* renamed from: i, reason: collision with root package name */
    public List f56139i;

    /* renamed from: j, reason: collision with root package name */
    public int f56140j;

    /* renamed from: k, reason: collision with root package name */
    public byte f56141k;

    /* renamed from: l, reason: collision with root package name */
    public int f56142l;

    static {
        W w6 = new W();
        m = w6;
        w6.f56134d = 0;
        w6.f56135e = 0;
        w6.f56136f = false;
        w6.f56137g = V.INV;
        List list = Collections.EMPTY_LIST;
        w6.f56138h = list;
        w6.f56139i = list;
    }

    public W(U u) {
        super(u);
        this.f56140j = -1;
        this.f56141k = (byte) -1;
        this.f56142l = -1;
        this.f56132b = u.f931a;
    }

    @Override // Ak.AbstractC0105b
    public final int a() {
        int i10 = this.f56142l;
        if (i10 != -1) {
            return i10;
        }
        int d7 = (this.f56133c & 1) == 1 ? C0111h.d(1, this.f56134d) : 0;
        if ((this.f56133c & 2) == 2) {
            d7 += C0111h.d(2, this.f56135e);
        }
        if ((this.f56133c & 4) == 4) {
            d7 += C0111h.j(3) + 1;
        }
        if ((this.f56133c & 8) == 8) {
            d7 += C0111h.c(4, this.f56137g.f56131a);
        }
        for (int i11 = 0; i11 < this.f56138h.size(); i11++) {
            d7 += C0111h.f(5, (AbstractC0105b) this.f56138h.get(i11));
        }
        int i12 = 0;
        for (int i13 = 0; i13 < this.f56139i.size(); i13++) {
            i12 += C0111h.e(((Integer) this.f56139i.get(i13)).intValue());
        }
        int i14 = d7 + i12;
        if (!this.f56139i.isEmpty()) {
            i14 = i14 + 1 + C0111h.e(i12);
        }
        this.f56140j = i12;
        int size = this.f56132b.size() + h() + i14;
        this.f56142l = size;
        return size;
    }

    @Override // Ak.AbstractC0105b
    public final AbstractC0115l b() {
        return U.f();
    }

    @Override // Ak.AbstractC0105b
    public final AbstractC0115l c() {
        U f6 = U.f();
        f6.g(this);
        return f6;
    }

    @Override // Ak.AbstractC0105b
    public final void d(C0111h c0111h) {
        a();
        Y.i iVar = new Y.i(this);
        if ((this.f56133c & 1) == 1) {
            c0111h.C(1, this.f56134d);
        }
        if ((this.f56133c & 2) == 2) {
            c0111h.C(2, this.f56135e);
        }
        if ((this.f56133c & 4) == 4) {
            boolean z5 = this.f56136f;
            c0111h.N(3, 0);
            c0111h.G(z5 ? 1 : 0);
        }
        if ((this.f56133c & 8) == 8) {
            c0111h.B(4, this.f56137g.f56131a);
        }
        for (int i10 = 0; i10 < this.f56138h.size(); i10++) {
            c0111h.E(5, (AbstractC0105b) this.f56138h.get(i10));
        }
        if (this.f56139i.size() > 0) {
            c0111h.L(50);
            c0111h.L(this.f56140j);
        }
        for (int i11 = 0; i11 < this.f56139i.size(); i11++) {
            c0111h.D(((Integer) this.f56139i.get(i11)).intValue());
        }
        iVar.X0(1000, c0111h);
        c0111h.H(this.f56132b);
    }

    @Override // Ak.y
    public final AbstractC0105b getDefaultInstanceForType() {
        return m;
    }

    @Override // Ak.y
    public final boolean isInitialized() {
        byte b7 = this.f56141k;
        if (b7 == 1) {
            return true;
        }
        if (b7 == 0) {
            return false;
        }
        int i10 = this.f56133c;
        if ((i10 & 1) != 1) {
            this.f56141k = (byte) 0;
            return false;
        }
        if ((i10 & 2) != 2) {
            this.f56141k = (byte) 0;
            return false;
        }
        for (int i11 = 0; i11 < this.f56138h.size(); i11++) {
            if (!((Q) this.f56138h.get(i11)).isInitialized()) {
                this.f56141k = (byte) 0;
                return false;
            }
        }
        if (g()) {
            this.f56141k = (byte) 1;
            return true;
        }
        this.f56141k = (byte) 0;
        return false;
    }

    public W() {
        this.f56140j = -1;
        this.f56141k = (byte) -1;
        this.f56142l = -1;
        this.f56132b = AbstractC0108e.f909a;
    }

    public W(C0109f c0109f, C0113j c0113j) {
        V v10;
        this.f56140j = -1;
        this.f56141k = (byte) -1;
        this.f56142l = -1;
        this.f56134d = 0;
        this.f56135e = 0;
        this.f56136f = false;
        V v11 = V.INV;
        this.f56137g = v11;
        List list = Collections.EMPTY_LIST;
        this.f56138h = list;
        this.f56139i = list;
        C0107d c0107d = new C0107d();
        C0111h t9 = C0111h.t(c0107d, 1);
        boolean z5 = false;
        int i10 = 0;
        while (!z5) {
            try {
                try {
                    int n3 = c0109f.n();
                    if (n3 != 0) {
                        if (n3 == 8) {
                            this.f56133c |= 1;
                            this.f56134d = c0109f.k();
                        } else if (n3 == 16) {
                            this.f56133c |= 2;
                            this.f56135e = c0109f.k();
                        } else if (n3 == 24) {
                            this.f56133c |= 4;
                            this.f56136f = c0109f.l() != 0;
                        } else if (n3 == 32) {
                            int k10 = c0109f.k();
                            if (k10 == 0) {
                                v10 = V.IN;
                            } else if (k10 != 1) {
                                v10 = k10 != 2 ? null : v11;
                            } else {
                                v10 = V.OUT;
                            }
                            if (v10 == null) {
                                t9.L(n3);
                                t9.L(k10);
                            } else {
                                this.f56133c |= 8;
                                this.f56137g = v10;
                            }
                        } else if (n3 == 42) {
                            if ((i10 & 16) != 16) {
                                this.f56138h = new ArrayList();
                                i10 |= 16;
                            }
                            this.f56138h.add(c0109f.g(Q.u, c0113j));
                        } else if (n3 == 48) {
                            if ((i10 & 32) != 32) {
                                this.f56139i = new ArrayList();
                                i10 |= 32;
                            }
                            this.f56139i.add(Integer.valueOf(c0109f.k()));
                        } else if (n3 != 50) {
                            if (!l(c0109f, t9, c0113j, n3)) {
                            }
                        } else {
                            int d7 = c0109f.d(c0109f.k());
                            if ((i10 & 32) != 32 && c0109f.b() > 0) {
                                this.f56139i = new ArrayList();
                                i10 |= 32;
                            }
                            while (c0109f.b() > 0) {
                                this.f56139i.add(Integer.valueOf(c0109f.k()));
                            }
                            c0109f.c(d7);
                        }
                    }
                    z5 = true;
                } catch (Throwable th2) {
                    if ((i10 & 16) == 16) {
                        this.f56138h = Collections.unmodifiableList(this.f56138h);
                    }
                    if ((i10 & 32) == 32) {
                        this.f56139i = Collections.unmodifiableList(this.f56139i);
                    }
                    try {
                        t9.k();
                    } catch (IOException unused) {
                    } catch (Throwable th3) {
                        this.f56132b = c0107d.c();
                        throw th3;
                    }
                    this.f56132b = c0107d.c();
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
        if ((i10 & 16) == 16) {
            this.f56138h = Collections.unmodifiableList(this.f56138h);
        }
        if ((i10 & 32) == 32) {
            this.f56139i = Collections.unmodifiableList(this.f56139i);
        }
        try {
            t9.k();
        } catch (IOException unused2) {
        } catch (Throwable th4) {
            this.f56132b = c0107d.c();
            throw th4;
        }
        this.f56132b = c0107d.c();
        k();
    }
}
