package xk;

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
import uk.C4982a;

/* loaded from: classes4.dex */
public final class j extends AbstractC0120q {

    /* renamed from: g, reason: collision with root package name */
    public static final j f57751g;

    /* renamed from: h, reason: collision with root package name */
    public static final C4982a f57752h = new C4982a(27);

    /* renamed from: a, reason: collision with root package name */
    public final AbstractC0108e f57753a;

    /* renamed from: b, reason: collision with root package name */
    public List f57754b;

    /* renamed from: c, reason: collision with root package name */
    public List f57755c;

    /* renamed from: d, reason: collision with root package name */
    public int f57756d;

    /* renamed from: e, reason: collision with root package name */
    public byte f57757e;

    /* renamed from: f, reason: collision with root package name */
    public int f57758f;

    static {
        j jVar = new j();
        f57751g = jVar;
        List list = Collections.EMPTY_LIST;
        jVar.f57754b = list;
        jVar.f57755c = list;
    }

    public j() {
        this.f57756d = -1;
        this.f57757e = (byte) -1;
        this.f57758f = -1;
        this.f57753a = AbstractC0108e.f909a;
    }

    @Override // Ak.AbstractC0105b
    public final int a() {
        int i10 = this.f57758f;
        if (i10 != -1) {
            return i10;
        }
        int i11 = 0;
        for (int i12 = 0; i12 < this.f57754b.size(); i12++) {
            i11 += C0111h.f(1, (AbstractC0105b) this.f57754b.get(i12));
        }
        int i13 = 0;
        for (int i14 = 0; i14 < this.f57755c.size(); i14++) {
            i13 += C0111h.e(((Integer) this.f57755c.get(i14)).intValue());
        }
        int i15 = i11 + i13;
        if (!this.f57755c.isEmpty()) {
            i15 = i15 + 1 + C0111h.e(i13);
        }
        this.f57756d = i13;
        int size = this.f57753a.size() + i15;
        this.f57758f = size;
        return size;
    }

    @Override // Ak.AbstractC0105b
    public final AbstractC0115l b() {
        f fVar = new f();
        List list = Collections.EMPTY_LIST;
        fVar.f57725c = list;
        fVar.f57726d = list;
        return fVar;
    }

    @Override // Ak.AbstractC0105b
    public final AbstractC0115l c() {
        f fVar = new f();
        List list = Collections.EMPTY_LIST;
        fVar.f57725c = list;
        fVar.f57726d = list;
        fVar.e(this);
        return fVar;
    }

    @Override // Ak.AbstractC0105b
    public final void d(C0111h c0111h) {
        a();
        for (int i10 = 0; i10 < this.f57754b.size(); i10++) {
            c0111h.E(1, (AbstractC0105b) this.f57754b.get(i10));
        }
        if (this.f57755c.size() > 0) {
            c0111h.L(42);
            c0111h.L(this.f57756d);
        }
        for (int i11 = 0; i11 < this.f57755c.size(); i11++) {
            c0111h.D(((Integer) this.f57755c.get(i11)).intValue());
        }
        c0111h.H(this.f57753a);
    }

    @Override // Ak.y
    public final boolean isInitialized() {
        if (this.f57757e == 1) {
            return true;
        }
        this.f57757e = (byte) 1;
        return true;
    }

    public j(C0109f c0109f, C0113j c0113j) {
        this.f57756d = -1;
        this.f57757e = (byte) -1;
        this.f57758f = -1;
        List list = Collections.EMPTY_LIST;
        this.f57754b = list;
        this.f57755c = list;
        C0107d c0107d = new C0107d();
        C0111h t9 = C0111h.t(c0107d, 1);
        boolean z5 = false;
        int i10 = 0;
        while (!z5) {
            try {
                try {
                    int n = c0109f.n();
                    if (n != 0) {
                        if (n == 10) {
                            if ((i10 & 1) != 1) {
                                this.f57754b = new ArrayList();
                                i10 |= 1;
                            }
                            this.f57754b.add(c0109f.g(i.n, c0113j));
                        } else if (n == 40) {
                            if ((i10 & 2) != 2) {
                                this.f57755c = new ArrayList();
                                i10 |= 2;
                            }
                            this.f57755c.add(Integer.valueOf(c0109f.k()));
                        } else if (n != 42) {
                            if (!c0109f.q(n, t9)) {
                            }
                        } else {
                            int d7 = c0109f.d(c0109f.k());
                            if ((i10 & 2) != 2 && c0109f.b() > 0) {
                                this.f57755c = new ArrayList();
                                i10 |= 2;
                            }
                            while (c0109f.b() > 0) {
                                this.f57755c.add(Integer.valueOf(c0109f.k()));
                            }
                            c0109f.c(d7);
                        }
                    }
                    z5 = true;
                } catch (Throwable th2) {
                    if ((i10 & 1) == 1) {
                        this.f57754b = Collections.unmodifiableList(this.f57754b);
                    }
                    if ((i10 & 2) == 2) {
                        this.f57755c = Collections.unmodifiableList(this.f57755c);
                    }
                    try {
                        t9.k();
                    } catch (IOException unused) {
                    } catch (Throwable th3) {
                        this.f57753a = c0107d.c();
                        throw th3;
                    }
                    this.f57753a = c0107d.c();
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
        if ((i10 & 1) == 1) {
            this.f57754b = Collections.unmodifiableList(this.f57754b);
        }
        if ((i10 & 2) == 2) {
            this.f57755c = Collections.unmodifiableList(this.f57755c);
        }
        try {
            t9.k();
        } catch (IOException unused2) {
        } catch (Throwable th4) {
            this.f57753a = c0107d.c();
            throw th4;
        }
        this.f57753a = c0107d.c();
    }

    public j(f fVar) {
        this.f57756d = -1;
        this.f57757e = (byte) -1;
        this.f57758f = -1;
        this.f57753a = fVar.f931a;
    }
}
