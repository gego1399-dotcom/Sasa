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
import com.huawei.hms.adapter.internal.AvailableCode;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes4.dex */
public final class T extends AbstractC0117n {

    /* renamed from: o, reason: collision with root package name */
    public static final T f56107o;

    /* renamed from: p, reason: collision with root package name */
    public static final C4982a f56108p = new C4982a(18);

    /* renamed from: b, reason: collision with root package name */
    public final AbstractC0108e f56109b;

    /* renamed from: c, reason: collision with root package name */
    public int f56110c;

    /* renamed from: d, reason: collision with root package name */
    public int f56111d;

    /* renamed from: e, reason: collision with root package name */
    public int f56112e;

    /* renamed from: f, reason: collision with root package name */
    public List f56113f;

    /* renamed from: g, reason: collision with root package name */
    public Q f56114g;

    /* renamed from: h, reason: collision with root package name */
    public int f56115h;

    /* renamed from: i, reason: collision with root package name */
    public Q f56116i;

    /* renamed from: j, reason: collision with root package name */
    public int f56117j;

    /* renamed from: k, reason: collision with root package name */
    public List f56118k;

    /* renamed from: l, reason: collision with root package name */
    public List f56119l;
    public byte m;
    public int n;

    static {
        T t9 = new T();
        f56107o = t9;
        t9.f56111d = 6;
        t9.f56112e = 0;
        List list = Collections.EMPTY_LIST;
        t9.f56113f = list;
        Q q5 = Q.f56081t;
        t9.f56114g = q5;
        t9.f56115h = 0;
        t9.f56116i = q5;
        t9.f56117j = 0;
        t9.f56118k = list;
        t9.f56119l = list;
    }

    public T(S s6) {
        super(s6);
        this.m = (byte) -1;
        this.n = -1;
        this.f56109b = s6.f931a;
    }

    @Override // Ak.AbstractC0105b
    public final int a() {
        int i10 = this.n;
        if (i10 != -1) {
            return i10;
        }
        int d7 = (this.f56110c & 1) == 1 ? C0111h.d(1, this.f56111d) : 0;
        if ((this.f56110c & 2) == 2) {
            d7 += C0111h.d(2, this.f56112e);
        }
        for (int i11 = 0; i11 < this.f56113f.size(); i11++) {
            d7 += C0111h.f(3, (AbstractC0105b) this.f56113f.get(i11));
        }
        if ((this.f56110c & 4) == 4) {
            d7 += C0111h.f(4, this.f56114g);
        }
        if ((this.f56110c & 8) == 8) {
            d7 += C0111h.d(5, this.f56115h);
        }
        if ((this.f56110c & 16) == 16) {
            d7 += C0111h.f(6, this.f56116i);
        }
        if ((this.f56110c & 32) == 32) {
            d7 += C0111h.d(7, this.f56117j);
        }
        for (int i12 = 0; i12 < this.f56118k.size(); i12++) {
            d7 += C0111h.f(8, (AbstractC0105b) this.f56118k.get(i12));
        }
        int i13 = 0;
        for (int i14 = 0; i14 < this.f56119l.size(); i14++) {
            i13 += C0111h.e(((Integer) this.f56119l.get(i14)).intValue());
        }
        int size = this.f56109b.size() + h() + (this.f56119l.size() * 2) + d7 + i13;
        this.n = size;
        return size;
    }

    @Override // Ak.AbstractC0105b
    public final AbstractC0115l b() {
        return S.f();
    }

    @Override // Ak.AbstractC0105b
    public final AbstractC0115l c() {
        S f6 = S.f();
        f6.g(this);
        return f6;
    }

    @Override // Ak.AbstractC0105b
    public final void d(C0111h c0111h) {
        a();
        Y.i iVar = new Y.i(this);
        if ((this.f56110c & 1) == 1) {
            c0111h.C(1, this.f56111d);
        }
        if ((this.f56110c & 2) == 2) {
            c0111h.C(2, this.f56112e);
        }
        for (int i10 = 0; i10 < this.f56113f.size(); i10++) {
            c0111h.E(3, (AbstractC0105b) this.f56113f.get(i10));
        }
        if ((this.f56110c & 4) == 4) {
            c0111h.E(4, this.f56114g);
        }
        if ((this.f56110c & 8) == 8) {
            c0111h.C(5, this.f56115h);
        }
        if ((this.f56110c & 16) == 16) {
            c0111h.E(6, this.f56116i);
        }
        if ((this.f56110c & 32) == 32) {
            c0111h.C(7, this.f56117j);
        }
        for (int i11 = 0; i11 < this.f56118k.size(); i11++) {
            c0111h.E(8, (AbstractC0105b) this.f56118k.get(i11));
        }
        for (int i12 = 0; i12 < this.f56119l.size(); i12++) {
            c0111h.C(31, ((Integer) this.f56119l.get(i12)).intValue());
        }
        iVar.X0(200, c0111h);
        c0111h.H(this.f56109b);
    }

    @Override // Ak.y
    public final AbstractC0105b getDefaultInstanceForType() {
        return f56107o;
    }

    @Override // Ak.y
    public final boolean isInitialized() {
        byte b7 = this.m;
        if (b7 == 1) {
            return true;
        }
        if (b7 == 0) {
            return false;
        }
        if ((this.f56110c & 2) != 2) {
            this.m = (byte) 0;
            return false;
        }
        for (int i10 = 0; i10 < this.f56113f.size(); i10++) {
            if (!((W) this.f56113f.get(i10)).isInitialized()) {
                this.m = (byte) 0;
                return false;
            }
        }
        if ((this.f56110c & 4) == 4 && !this.f56114g.isInitialized()) {
            this.m = (byte) 0;
            return false;
        }
        if ((this.f56110c & 16) == 16 && !this.f56116i.isInitialized()) {
            this.m = (byte) 0;
            return false;
        }
        for (int i11 = 0; i11 < this.f56118k.size(); i11++) {
            if (!((C4988g) this.f56118k.get(i11)).isInitialized()) {
                this.m = (byte) 0;
                return false;
            }
        }
        if (g()) {
            this.m = (byte) 1;
            return true;
        }
        this.m = (byte) 0;
        return false;
    }

    public T() {
        this.m = (byte) -1;
        this.n = -1;
        this.f56109b = AbstractC0108e.f909a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [boolean] */
    public T(C0109f c0109f, C0113j c0113j) {
        this.m = (byte) -1;
        this.n = -1;
        this.f56111d = 6;
        boolean z5 = false;
        this.f56112e = 0;
        List list = Collections.EMPTY_LIST;
        this.f56113f = list;
        Q q5 = Q.f56081t;
        this.f56114g = q5;
        this.f56115h = 0;
        this.f56116i = q5;
        this.f56117j = 0;
        this.f56118k = list;
        this.f56119l = list;
        C0107d c0107d = new C0107d();
        C0111h t9 = C0111h.t(c0107d, 1);
        int i10 = 0;
        while (true) {
            ?? r5 = 128;
            if (!z5) {
                try {
                    try {
                        try {
                            int n = c0109f.n();
                            P p10 = null;
                            switch (n) {
                                case 0:
                                    z5 = true;
                                case 8:
                                    this.f56110c |= 1;
                                    this.f56111d = c0109f.k();
                                case 16:
                                    this.f56110c |= 2;
                                    this.f56112e = c0109f.k();
                                case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                                    if ((i10 & 4) != 4) {
                                        this.f56113f = new ArrayList();
                                        i10 |= 4;
                                    }
                                    this.f56113f.add(c0109f.g(W.n, c0113j));
                                case 34:
                                    if ((this.f56110c & 4) == 4) {
                                        Q q10 = this.f56114g;
                                        q10.getClass();
                                        p10 = Q.p(q10);
                                    }
                                    Q q11 = (Q) c0109f.g(Q.u, c0113j);
                                    this.f56114g = q11;
                                    if (p10 != null) {
                                        p10.g(q11);
                                        this.f56114g = p10.e();
                                    }
                                    this.f56110c |= 4;
                                case 40:
                                    this.f56110c |= 8;
                                    this.f56115h = c0109f.k();
                                case 50:
                                    if ((this.f56110c & 16) == 16) {
                                        Q q12 = this.f56116i;
                                        q12.getClass();
                                        p10 = Q.p(q12);
                                    }
                                    Q q13 = (Q) c0109f.g(Q.u, c0113j);
                                    this.f56116i = q13;
                                    if (p10 != null) {
                                        p10.g(q13);
                                        this.f56116i = p10.e();
                                    }
                                    this.f56110c |= 16;
                                case 56:
                                    this.f56110c |= 32;
                                    this.f56117j = c0109f.k();
                                case 66:
                                    if ((i10 & 128) != 128) {
                                        this.f56118k = new ArrayList();
                                        i10 |= 128;
                                    }
                                    this.f56118k.add(c0109f.g(C4988g.f56259h, c0113j));
                                case 248:
                                    if ((i10 & 256) != 256) {
                                        this.f56119l = new ArrayList();
                                        i10 |= 256;
                                    }
                                    this.f56119l.add(Integer.valueOf(c0109f.k()));
                                case 250:
                                    int d7 = c0109f.d(c0109f.k());
                                    if ((i10 & 256) != 256 && c0109f.b() > 0) {
                                        this.f56119l = new ArrayList();
                                        i10 |= 256;
                                    }
                                    while (c0109f.b() > 0) {
                                        this.f56119l.add(Integer.valueOf(c0109f.k()));
                                    }
                                    c0109f.c(d7);
                                    break;
                                default:
                                    r5 = l(c0109f, t9, c0113j, n);
                                    if (r5 == 0) {
                                        z5 = true;
                                    }
                            }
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
                    if ((i10 & 4) == 4) {
                        this.f56113f = Collections.unmodifiableList(this.f56113f);
                    }
                    if ((i10 & 128) == r5) {
                        this.f56118k = Collections.unmodifiableList(this.f56118k);
                    }
                    if ((i10 & 256) == 256) {
                        this.f56119l = Collections.unmodifiableList(this.f56119l);
                    }
                    try {
                        t9.k();
                    } catch (IOException unused) {
                    } catch (Throwable th3) {
                        this.f56109b = c0107d.c();
                        throw th3;
                    }
                    this.f56109b = c0107d.c();
                    k();
                    throw th2;
                }
            } else {
                if ((i10 & 4) == 4) {
                    this.f56113f = Collections.unmodifiableList(this.f56113f);
                }
                if ((i10 & 128) == 128) {
                    this.f56118k = Collections.unmodifiableList(this.f56118k);
                }
                if ((i10 & 256) == 256) {
                    this.f56119l = Collections.unmodifiableList(this.f56119l);
                }
                try {
                    t9.k();
                } catch (IOException unused2) {
                } catch (Throwable th4) {
                    this.f56109b = c0107d.c();
                    throw th4;
                }
                this.f56109b = c0107d.c();
                k();
                return;
            }
        }
    }
}
