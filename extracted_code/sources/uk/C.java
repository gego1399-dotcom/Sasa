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
public final class C extends AbstractC0117n {

    /* renamed from: k, reason: collision with root package name */
    public static final C f55962k;

    /* renamed from: l, reason: collision with root package name */
    public static final C4982a f55963l = new C4982a(10);

    /* renamed from: b, reason: collision with root package name */
    public final AbstractC0108e f55964b;

    /* renamed from: c, reason: collision with root package name */
    public int f55965c;

    /* renamed from: d, reason: collision with root package name */
    public List f55966d;

    /* renamed from: e, reason: collision with root package name */
    public List f55967e;

    /* renamed from: f, reason: collision with root package name */
    public List f55968f;

    /* renamed from: g, reason: collision with root package name */
    public X f55969g;

    /* renamed from: h, reason: collision with root package name */
    public e0 f55970h;

    /* renamed from: i, reason: collision with root package name */
    public byte f55971i;

    /* renamed from: j, reason: collision with root package name */
    public int f55972j;

    static {
        C c2 = new C();
        f55962k = c2;
        List list = Collections.EMPTY_LIST;
        c2.f55966d = list;
        c2.f55967e = list;
        c2.f55968f = list;
        c2.f55969g = X.f56143g;
        c2.f55970h = e0.f56246e;
    }

    public C(C4981B c4981b) {
        super(c4981b);
        this.f55971i = (byte) -1;
        this.f55972j = -1;
        this.f55964b = c4981b.f931a;
    }

    @Override // Ak.AbstractC0105b
    public final int a() {
        int i10 = this.f55972j;
        if (i10 != -1) {
            return i10;
        }
        int i11 = 0;
        for (int i12 = 0; i12 < this.f55966d.size(); i12++) {
            i11 += C0111h.f(3, (AbstractC0105b) this.f55966d.get(i12));
        }
        for (int i13 = 0; i13 < this.f55967e.size(); i13++) {
            i11 += C0111h.f(4, (AbstractC0105b) this.f55967e.get(i13));
        }
        for (int i14 = 0; i14 < this.f55968f.size(); i14++) {
            i11 += C0111h.f(5, (AbstractC0105b) this.f55968f.get(i14));
        }
        if ((this.f55965c & 1) == 1) {
            i11 += C0111h.f(30, this.f55969g);
        }
        if ((this.f55965c & 2) == 2) {
            i11 += C0111h.f(32, this.f55970h);
        }
        int size = this.f55964b.size() + h() + i11;
        this.f55972j = size;
        return size;
    }

    @Override // Ak.AbstractC0105b
    public final AbstractC0115l b() {
        return C4981B.f();
    }

    @Override // Ak.AbstractC0105b
    public final AbstractC0115l c() {
        C4981B f6 = C4981B.f();
        f6.g(this);
        return f6;
    }

    @Override // Ak.AbstractC0105b
    public final void d(C0111h c0111h) {
        a();
        Y.i iVar = new Y.i(this);
        for (int i10 = 0; i10 < this.f55966d.size(); i10++) {
            c0111h.E(3, (AbstractC0105b) this.f55966d.get(i10));
        }
        for (int i11 = 0; i11 < this.f55967e.size(); i11++) {
            c0111h.E(4, (AbstractC0105b) this.f55967e.get(i11));
        }
        for (int i12 = 0; i12 < this.f55968f.size(); i12++) {
            c0111h.E(5, (AbstractC0105b) this.f55968f.get(i12));
        }
        if ((this.f55965c & 1) == 1) {
            c0111h.E(30, this.f55969g);
        }
        if ((this.f55965c & 2) == 2) {
            c0111h.E(32, this.f55970h);
        }
        iVar.X0(200, c0111h);
        c0111h.H(this.f55964b);
    }

    @Override // Ak.y
    public final AbstractC0105b getDefaultInstanceForType() {
        return f55962k;
    }

    @Override // Ak.y
    public final boolean isInitialized() {
        byte b7 = this.f55971i;
        if (b7 == 1) {
            return true;
        }
        if (b7 == 0) {
            return false;
        }
        for (int i10 = 0; i10 < this.f55966d.size(); i10++) {
            if (!((C5005y) this.f55966d.get(i10)).isInitialized()) {
                this.f55971i = (byte) 0;
                return false;
            }
        }
        for (int i11 = 0; i11 < this.f55967e.size(); i11++) {
            if (!((G) this.f55967e.get(i11)).isInitialized()) {
                this.f55971i = (byte) 0;
                return false;
            }
        }
        for (int i12 = 0; i12 < this.f55968f.size(); i12++) {
            if (!((T) this.f55968f.get(i12)).isInitialized()) {
                this.f55971i = (byte) 0;
                return false;
            }
        }
        if ((this.f55965c & 1) == 1 && !this.f55969g.isInitialized()) {
            this.f55971i = (byte) 0;
            return false;
        }
        if (g()) {
            this.f55971i = (byte) 1;
            return true;
        }
        this.f55971i = (byte) 0;
        return false;
    }

    public final X n() {
        return this.f55969g;
    }

    public C() {
        this.f55971i = (byte) -1;
        this.f55972j = -1;
        this.f55964b = AbstractC0108e.f909a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v8 */
    public C(C0109f c0109f, C0113j c0113j) {
        this.f55971i = (byte) -1;
        this.f55972j = -1;
        List list = Collections.EMPTY_LIST;
        this.f55966d = list;
        this.f55967e = list;
        this.f55968f = list;
        this.f55969g = X.f56143g;
        this.f55970h = e0.f56246e;
        C0107d c0107d = new C0107d();
        C0111h t9 = C0111h.t(c0107d, 1);
        boolean z5 = false;
        char c2 = 0;
        while (!z5) {
            try {
                try {
                    int n = c0109f.n();
                    if (n != 0) {
                        if (n == 26) {
                            int i10 = (c2 == true ? 1 : 0) & 1;
                            c2 = c2;
                            if (i10 != 1) {
                                this.f55966d = new ArrayList();
                                c2 = (c2 == true ? 1 : 0) | 1;
                            }
                            this.f55966d.add(c0109f.g(C5005y.f56422v, c0113j));
                        } else if (n == 34) {
                            int i11 = (c2 == true ? 1 : 0) & 2;
                            c2 = c2;
                            if (i11 != 2) {
                                this.f55967e = new ArrayList();
                                c2 = (c2 == true ? 1 : 0) | 2;
                            }
                            this.f55967e.add(c0109f.g(G.f56001v, c0113j));
                        } else if (n != 42) {
                            C4994m c4994m = null;
                            C4987f c4987f = null;
                            if (n == 242) {
                                if ((this.f55965c & 1) == 1) {
                                    X x10 = this.f55969g;
                                    x10.getClass();
                                    c4987f = X.g(x10);
                                }
                                X x11 = (X) c0109f.g(X.f56144h, c0113j);
                                this.f55969g = x11;
                                if (c4987f != null) {
                                    c4987f.j(x11);
                                    this.f55969g = c4987f.f();
                                }
                                this.f55965c |= 1;
                            } else if (n != 258) {
                                if (!l(c0109f, t9, c0113j, n)) {
                                }
                            } else {
                                if ((this.f55965c & 2) == 2) {
                                    e0 e0Var = this.f55970h;
                                    e0Var.getClass();
                                    c4994m = new C4994m(2);
                                    c4994m.f56343d = Collections.EMPTY_LIST;
                                    c4994m.k(e0Var);
                                }
                                e0 e0Var2 = (e0) c0109f.g(e0.f56247f, c0113j);
                                this.f55970h = e0Var2;
                                if (c4994m != null) {
                                    c4994m.k(e0Var2);
                                    this.f55970h = c4994m.g();
                                }
                                this.f55965c |= 2;
                            }
                        } else {
                            int i12 = (c2 == true ? 1 : 0) & 4;
                            c2 = c2;
                            if (i12 != 4) {
                                this.f55968f = new ArrayList();
                                c2 = (c2 == true ? 1 : 0) | 4;
                            }
                            this.f55968f.add(c0109f.g(T.f56108p, c0113j));
                        }
                    }
                    z5 = true;
                } catch (Throwable th2) {
                    if (((c2 == true ? 1 : 0) & 1) == 1) {
                        this.f55966d = Collections.unmodifiableList(this.f55966d);
                    }
                    if (((c2 == true ? 1 : 0) & 2) == 2) {
                        this.f55967e = Collections.unmodifiableList(this.f55967e);
                    }
                    if (((c2 == true ? 1 : 0) & 4) == 4) {
                        this.f55968f = Collections.unmodifiableList(this.f55968f);
                    }
                    try {
                        t9.k();
                    } catch (IOException unused) {
                    } catch (Throwable th3) {
                        this.f55964b = c0107d.c();
                        throw th3;
                    }
                    this.f55964b = c0107d.c();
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
        if (((c2 == true ? 1 : 0) & 1) == 1) {
            this.f55966d = Collections.unmodifiableList(this.f55966d);
        }
        if (((c2 == true ? 1 : 0) & 2) == 2) {
            this.f55967e = Collections.unmodifiableList(this.f55967e);
        }
        if (((c2 == true ? 1 : 0) & 4) == 4) {
            this.f55968f = Collections.unmodifiableList(this.f55968f);
        }
        try {
            t9.k();
        } catch (IOException unused2) {
        } catch (Throwable th4) {
            this.f55964b = c0107d.c();
            throw th4;
        }
        this.f55964b = c0107d.c();
        k();
    }
}
