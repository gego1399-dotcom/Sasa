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
import Ak.C0123u;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes4.dex */
public final class E extends AbstractC0117n {

    /* renamed from: j, reason: collision with root package name */
    public static final E f55978j;

    /* renamed from: k, reason: collision with root package name */
    public static final C4982a f55979k = new C4982a(11);

    /* renamed from: b, reason: collision with root package name */
    public final AbstractC0108e f55980b;

    /* renamed from: c, reason: collision with root package name */
    public int f55981c;

    /* renamed from: d, reason: collision with root package name */
    public L f55982d;

    /* renamed from: e, reason: collision with root package name */
    public K f55983e;

    /* renamed from: f, reason: collision with root package name */
    public C f55984f;

    /* renamed from: g, reason: collision with root package name */
    public List f55985g;

    /* renamed from: h, reason: collision with root package name */
    public byte f55986h;

    /* renamed from: i, reason: collision with root package name */
    public int f55987i;

    static {
        E e10 = new E();
        f55978j = e10;
        e10.f55982d = L.f56043e;
        e10.f55983e = K.f56037e;
        e10.f55984f = C.f55962k;
        e10.f55985g = Collections.EMPTY_LIST;
    }

    public E(D d7) {
        super(d7);
        this.f55986h = (byte) -1;
        this.f55987i = -1;
        this.f55980b = d7.f931a;
    }

    @Override // Ak.AbstractC0105b
    public final int a() {
        int i10 = this.f55987i;
        if (i10 != -1) {
            return i10;
        }
        int f6 = (this.f55981c & 1) == 1 ? C0111h.f(1, this.f55982d) : 0;
        if ((this.f55981c & 2) == 2) {
            f6 += C0111h.f(2, this.f55983e);
        }
        if ((this.f55981c & 4) == 4) {
            f6 += C0111h.f(3, this.f55984f);
        }
        for (int i11 = 0; i11 < this.f55985g.size(); i11++) {
            f6 += C0111h.f(4, (AbstractC0105b) this.f55985g.get(i11));
        }
        int size = this.f55980b.size() + h() + f6;
        this.f55987i = size;
        return size;
    }

    @Override // Ak.AbstractC0105b
    public final AbstractC0115l b() {
        return D.f();
    }

    @Override // Ak.AbstractC0105b
    public final AbstractC0115l c() {
        D f6 = D.f();
        f6.g(this);
        return f6;
    }

    @Override // Ak.AbstractC0105b
    public final void d(C0111h c0111h) {
        a();
        Y.i iVar = new Y.i(this);
        if ((this.f55981c & 1) == 1) {
            c0111h.E(1, this.f55982d);
        }
        if ((this.f55981c & 2) == 2) {
            c0111h.E(2, this.f55983e);
        }
        if ((this.f55981c & 4) == 4) {
            c0111h.E(3, this.f55984f);
        }
        for (int i10 = 0; i10 < this.f55985g.size(); i10++) {
            c0111h.E(4, (AbstractC0105b) this.f55985g.get(i10));
        }
        iVar.X0(200, c0111h);
        c0111h.H(this.f55980b);
    }

    @Override // Ak.y
    public final AbstractC0105b getDefaultInstanceForType() {
        return f55978j;
    }

    @Override // Ak.y
    public final boolean isInitialized() {
        byte b7 = this.f55986h;
        if (b7 == 1) {
            return true;
        }
        if (b7 == 0) {
            return false;
        }
        if ((this.f55981c & 2) == 2 && !this.f55983e.isInitialized()) {
            this.f55986h = (byte) 0;
            return false;
        }
        if ((this.f55981c & 4) == 4 && !this.f55984f.isInitialized()) {
            this.f55986h = (byte) 0;
            return false;
        }
        for (int i10 = 0; i10 < this.f55985g.size(); i10++) {
            if (!((C4991j) this.f55985g.get(i10)).isInitialized()) {
                this.f55986h = (byte) 0;
                return false;
            }
        }
        if (g()) {
            this.f55986h = (byte) 1;
            return true;
        }
        this.f55986h = (byte) 0;
        return false;
    }

    public E() {
        this.f55986h = (byte) -1;
        this.f55987i = -1;
        this.f55980b = AbstractC0108e.f909a;
    }

    public E(C0109f c0109f, C0113j c0113j) {
        this.f55986h = (byte) -1;
        this.f55987i = -1;
        this.f55982d = L.f56043e;
        this.f55983e = K.f56037e;
        this.f55984f = C.f55962k;
        this.f55985g = Collections.EMPTY_LIST;
        C0107d c0107d = new C0107d();
        C0111h t9 = C0111h.t(c0107d, 1);
        boolean z5 = false;
        char c2 = 0;
        while (!z5) {
            try {
                try {
                    int n = c0109f.n();
                    if (n != 0) {
                        C4981B c4981b = null;
                        C4994m c4994m = null;
                        C4994m c4994m2 = null;
                        if (n == 10) {
                            if ((this.f55981c & 1) == 1) {
                                L l10 = this.f55982d;
                                l10.getClass();
                                c4994m = new C4994m(3);
                                c4994m.f56343d = C0123u.f945b;
                                c4994m.j(l10);
                            }
                            L l11 = (L) c0109f.g(L.f56044f, c0113j);
                            this.f55982d = l11;
                            if (c4994m != null) {
                                c4994m.j(l11);
                                this.f55982d = c4994m.f();
                            }
                            this.f55981c |= 1;
                        } else if (n == 18) {
                            if ((this.f55981c & 2) == 2) {
                                K k10 = this.f55983e;
                                k10.getClass();
                                c4994m2 = new C4994m(1);
                                c4994m2.f56343d = Collections.EMPTY_LIST;
                                c4994m2.i(k10);
                            }
                            K k11 = (K) c0109f.g(K.f56038f, c0113j);
                            this.f55983e = k11;
                            if (c4994m2 != null) {
                                c4994m2.i(k11);
                                this.f55983e = c4994m2.e();
                            }
                            this.f55981c |= 2;
                        } else if (n == 26) {
                            if ((this.f55981c & 4) == 4) {
                                C c4 = this.f55984f;
                                c4.getClass();
                                c4981b = C4981B.f();
                                c4981b.g(c4);
                            }
                            C c10 = (C) c0109f.g(C.f55963l, c0113j);
                            this.f55984f = c10;
                            if (c4981b != null) {
                                c4981b.g(c10);
                                this.f55984f = c4981b.e();
                            }
                            this.f55981c |= 4;
                        } else if (n != 34) {
                            if (!l(c0109f, t9, c0113j, n)) {
                            }
                        } else {
                            int i10 = (c2 == true ? 1 : 0) & '\b';
                            c2 = c2;
                            if (i10 != 8) {
                                this.f55985g = new ArrayList();
                                c2 = '\b';
                            }
                            this.f55985g.add(c0109f.g(C4991j.f56296K, c0113j));
                        }
                    }
                    z5 = true;
                } catch (Throwable th2) {
                    if (((c2 == true ? 1 : 0) & '\b') == 8) {
                        this.f55985g = Collections.unmodifiableList(this.f55985g);
                    }
                    try {
                        t9.k();
                    } catch (IOException unused) {
                    } catch (Throwable th3) {
                        this.f55980b = c0107d.c();
                        throw th3;
                    }
                    this.f55980b = c0107d.c();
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
        if (((c2 == true ? 1 : 0) & '\b') == 8) {
            this.f55985g = Collections.unmodifiableList(this.f55985g);
        }
        try {
            t9.k();
        } catch (IOException unused2) {
        } catch (Throwable th4) {
            this.f55980b = c0107d.c();
            throw th4;
        }
        this.f55980b = c0107d.c();
        k();
    }
}
