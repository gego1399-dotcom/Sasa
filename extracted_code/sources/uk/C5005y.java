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
import com.huawei.hms.maps.model.CameraPosition;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.mp4parser.boxes.microsoft.XtraBox;

/* renamed from: uk.y, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C5005y extends AbstractC0117n {
    public static final C5005y u;

    /* renamed from: v, reason: collision with root package name */
    public static final C4982a f56422v = new C4982a(9);

    /* renamed from: b, reason: collision with root package name */
    public final AbstractC0108e f56423b;

    /* renamed from: c, reason: collision with root package name */
    public int f56424c;

    /* renamed from: d, reason: collision with root package name */
    public int f56425d;

    /* renamed from: e, reason: collision with root package name */
    public int f56426e;

    /* renamed from: f, reason: collision with root package name */
    public int f56427f;

    /* renamed from: g, reason: collision with root package name */
    public Q f56428g;

    /* renamed from: h, reason: collision with root package name */
    public int f56429h;

    /* renamed from: i, reason: collision with root package name */
    public List f56430i;

    /* renamed from: j, reason: collision with root package name */
    public Q f56431j;

    /* renamed from: k, reason: collision with root package name */
    public int f56432k;

    /* renamed from: l, reason: collision with root package name */
    public List f56433l;
    public List m;
    public int n;

    /* renamed from: o, reason: collision with root package name */
    public List f56434o;

    /* renamed from: p, reason: collision with root package name */
    public X f56435p;

    /* renamed from: q, reason: collision with root package name */
    public List f56436q;

    /* renamed from: r, reason: collision with root package name */
    public C4995n f56437r;

    /* renamed from: s, reason: collision with root package name */
    public byte f56438s;

    /* renamed from: t, reason: collision with root package name */
    public int f56439t;

    static {
        C5005y c5005y = new C5005y();
        u = c5005y;
        c5005y.n();
    }

    public C5005y(C5004x c5004x) {
        super(c5004x);
        this.n = -1;
        this.f56438s = (byte) -1;
        this.f56439t = -1;
        this.f56423b = c5004x.f931a;
    }

    @Override // Ak.AbstractC0105b
    public final int a() {
        int i10 = this.f56439t;
        if (i10 != -1) {
            return i10;
        }
        int d7 = (this.f56424c & 2) == 2 ? C0111h.d(1, this.f56426e) : 0;
        if ((this.f56424c & 4) == 4) {
            d7 += C0111h.d(2, this.f56427f);
        }
        if ((this.f56424c & 8) == 8) {
            d7 += C0111h.f(3, this.f56428g);
        }
        for (int i11 = 0; i11 < this.f56430i.size(); i11++) {
            d7 += C0111h.f(4, (AbstractC0105b) this.f56430i.get(i11));
        }
        if ((this.f56424c & 32) == 32) {
            d7 += C0111h.f(5, this.f56431j);
        }
        for (int i12 = 0; i12 < this.f56434o.size(); i12++) {
            d7 += C0111h.f(6, (AbstractC0105b) this.f56434o.get(i12));
        }
        if ((this.f56424c & 16) == 16) {
            d7 += C0111h.d(7, this.f56429h);
        }
        if ((this.f56424c & 64) == 64) {
            d7 += C0111h.d(8, this.f56432k);
        }
        if ((this.f56424c & 1) == 1) {
            d7 += C0111h.d(9, this.f56425d);
        }
        for (int i13 = 0; i13 < this.f56433l.size(); i13++) {
            d7 += C0111h.f(10, (AbstractC0105b) this.f56433l.get(i13));
        }
        int i14 = 0;
        for (int i15 = 0; i15 < this.m.size(); i15++) {
            i14 += C0111h.e(((Integer) this.m.get(i15)).intValue());
        }
        int i16 = d7 + i14;
        if (!this.m.isEmpty()) {
            i16 = i16 + 1 + C0111h.e(i14);
        }
        this.n = i14;
        if ((this.f56424c & 128) == 128) {
            i16 += C0111h.f(30, this.f56435p);
        }
        int i17 = 0;
        for (int i18 = 0; i18 < this.f56436q.size(); i18++) {
            i17 += C0111h.e(((Integer) this.f56436q.get(i18)).intValue());
        }
        int size = (this.f56436q.size() * 2) + i16 + i17;
        if ((this.f56424c & 256) == 256) {
            size += C0111h.f(32, this.f56437r);
        }
        int size2 = this.f56423b.size() + h() + size;
        this.f56439t = size2;
        return size2;
    }

    @Override // Ak.AbstractC0105b
    public final AbstractC0115l b() {
        return C5004x.f();
    }

    @Override // Ak.AbstractC0105b
    public final AbstractC0115l c() {
        C5004x f6 = C5004x.f();
        f6.g(this);
        return f6;
    }

    @Override // Ak.AbstractC0105b
    public final void d(C0111h c0111h) {
        a();
        Y.i iVar = new Y.i(this);
        if ((this.f56424c & 2) == 2) {
            c0111h.C(1, this.f56426e);
        }
        if ((this.f56424c & 4) == 4) {
            c0111h.C(2, this.f56427f);
        }
        if ((this.f56424c & 8) == 8) {
            c0111h.E(3, this.f56428g);
        }
        for (int i10 = 0; i10 < this.f56430i.size(); i10++) {
            c0111h.E(4, (AbstractC0105b) this.f56430i.get(i10));
        }
        if ((this.f56424c & 32) == 32) {
            c0111h.E(5, this.f56431j);
        }
        for (int i11 = 0; i11 < this.f56434o.size(); i11++) {
            c0111h.E(6, (AbstractC0105b) this.f56434o.get(i11));
        }
        if ((this.f56424c & 16) == 16) {
            c0111h.C(7, this.f56429h);
        }
        if ((this.f56424c & 64) == 64) {
            c0111h.C(8, this.f56432k);
        }
        if ((this.f56424c & 1) == 1) {
            c0111h.C(9, this.f56425d);
        }
        for (int i12 = 0; i12 < this.f56433l.size(); i12++) {
            c0111h.E(10, (AbstractC0105b) this.f56433l.get(i12));
        }
        if (this.m.size() > 0) {
            c0111h.L(90);
            c0111h.L(this.n);
        }
        for (int i13 = 0; i13 < this.m.size(); i13++) {
            c0111h.D(((Integer) this.m.get(i13)).intValue());
        }
        if ((this.f56424c & 128) == 128) {
            c0111h.E(30, this.f56435p);
        }
        for (int i14 = 0; i14 < this.f56436q.size(); i14++) {
            c0111h.C(31, ((Integer) this.f56436q.get(i14)).intValue());
        }
        if ((this.f56424c & 256) == 256) {
            c0111h.E(32, this.f56437r);
        }
        iVar.X0(19000, c0111h);
        c0111h.H(this.f56423b);
    }

    @Override // Ak.y
    public final AbstractC0105b getDefaultInstanceForType() {
        return u;
    }

    @Override // Ak.y
    public final boolean isInitialized() {
        byte b7 = this.f56438s;
        if (b7 == 1) {
            return true;
        }
        if (b7 == 0) {
            return false;
        }
        int i10 = this.f56424c;
        if ((i10 & 4) != 4) {
            this.f56438s = (byte) 0;
            return false;
        }
        if ((i10 & 8) == 8 && !this.f56428g.isInitialized()) {
            this.f56438s = (byte) 0;
            return false;
        }
        for (int i11 = 0; i11 < this.f56430i.size(); i11++) {
            if (!((W) this.f56430i.get(i11)).isInitialized()) {
                this.f56438s = (byte) 0;
                return false;
            }
        }
        if ((this.f56424c & 32) == 32 && !this.f56431j.isInitialized()) {
            this.f56438s = (byte) 0;
            return false;
        }
        for (int i12 = 0; i12 < this.f56433l.size(); i12++) {
            if (!((Q) this.f56433l.get(i12)).isInitialized()) {
                this.f56438s = (byte) 0;
                return false;
            }
        }
        for (int i13 = 0; i13 < this.f56434o.size(); i13++) {
            if (!((Z) this.f56434o.get(i13)).isInitialized()) {
                this.f56438s = (byte) 0;
                return false;
            }
        }
        if ((this.f56424c & 128) == 128 && !this.f56435p.isInitialized()) {
            this.f56438s = (byte) 0;
            return false;
        }
        if ((this.f56424c & 256) == 256 && !this.f56437r.isInitialized()) {
            this.f56438s = (byte) 0;
            return false;
        }
        if (g()) {
            this.f56438s = (byte) 1;
            return true;
        }
        this.f56438s = (byte) 0;
        return false;
    }

    public final void n() {
        this.f56425d = 6;
        this.f56426e = 6;
        this.f56427f = 0;
        Q q5 = Q.f56081t;
        this.f56428g = q5;
        this.f56429h = 0;
        List list = Collections.EMPTY_LIST;
        this.f56430i = list;
        this.f56431j = q5;
        this.f56432k = 0;
        this.f56433l = list;
        this.m = list;
        this.f56434o = list;
        this.f56435p = X.f56143g;
        this.f56436q = list;
        this.f56437r = C4995n.f56344e;
    }

    public C5005y() {
        this.n = -1;
        this.f56438s = (byte) -1;
        this.f56439t = -1;
        this.f56423b = AbstractC0108e.f909a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [boolean] */
    public C5005y(C0109f c0109f, C0113j c0113j) {
        this.n = -1;
        this.f56438s = (byte) -1;
        this.f56439t = -1;
        n();
        C0107d c0107d = new C0107d();
        C0111h t9 = C0111h.t(c0107d, 1);
        boolean z5 = false;
        char c2 = 0;
        while (true) {
            ?? r5 = 1024;
            if (!z5) {
                try {
                    try {
                        int n = c0109f.n();
                        P p10 = null;
                        C4994m c4994m = null;
                        C4987f c4987f = null;
                        P p11 = null;
                        switch (n) {
                            case 0:
                                z5 = true;
                            case 8:
                                this.f56424c |= 2;
                                this.f56426e = c0109f.k();
                            case 16:
                                this.f56424c |= 4;
                                this.f56427f = c0109f.k();
                            case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                                if ((this.f56424c & 8) == 8) {
                                    Q q5 = this.f56428g;
                                    q5.getClass();
                                    p10 = Q.p(q5);
                                }
                                Q q10 = (Q) c0109f.g(Q.u, c0113j);
                                this.f56428g = q10;
                                if (p10 != null) {
                                    p10.g(q10);
                                    this.f56428g = p10.e();
                                }
                                this.f56424c |= 8;
                            case 34:
                                int i10 = (c2 == true ? 1 : 0) & 32;
                                c2 = c2;
                                if (i10 != 32) {
                                    this.f56430i = new ArrayList();
                                    c2 = (c2 == true ? 1 : 0) | ' ';
                                }
                                this.f56430i.add(c0109f.g(W.n, c0113j));
                            case 42:
                                if ((this.f56424c & 32) == 32) {
                                    Q q11 = this.f56431j;
                                    q11.getClass();
                                    p11 = Q.p(q11);
                                }
                                Q q12 = (Q) c0109f.g(Q.u, c0113j);
                                this.f56431j = q12;
                                if (p11 != null) {
                                    p11.g(q12);
                                    this.f56431j = p11.e();
                                }
                                this.f56424c |= 32;
                            case 50:
                                int i11 = (c2 == true ? 1 : 0) & 1024;
                                c2 = c2;
                                if (i11 != 1024) {
                                    this.f56434o = new ArrayList();
                                    c2 = (c2 == true ? 1 : 0) | 1024;
                                }
                                this.f56434o.add(c0109f.g(Z.m, c0113j));
                            case 56:
                                this.f56424c |= 16;
                                this.f56429h = c0109f.k();
                            case 64:
                                this.f56424c |= 64;
                                this.f56432k = c0109f.k();
                            case XtraBox.MP4_XTRA_BT_GUID /* 72 */:
                                this.f56424c |= 1;
                                this.f56425d = c0109f.k();
                            case 82:
                                int i12 = (c2 == true ? 1 : 0) & 256;
                                c2 = c2;
                                if (i12 != 256) {
                                    this.f56433l = new ArrayList();
                                    c2 = (c2 == true ? 1 : 0) | 256;
                                }
                                this.f56433l.add(c0109f.g(Q.u, c0113j));
                            case 88:
                                int i13 = (c2 == true ? 1 : 0) & 512;
                                c2 = c2;
                                if (i13 != 512) {
                                    this.m = new ArrayList();
                                    c2 = (c2 == true ? 1 : 0) | 512;
                                }
                                this.m.add(Integer.valueOf(c0109f.k()));
                            case CameraPosition.TILT_90 /* 90 */:
                                int d7 = c0109f.d(c0109f.k());
                                int i14 = (c2 == true ? 1 : 0) & 512;
                                c2 = c2;
                                if (i14 != 512) {
                                    c2 = c2;
                                    if (c0109f.b() > 0) {
                                        this.m = new ArrayList();
                                        c2 = (c2 == true ? 1 : 0) | 512;
                                    }
                                }
                                while (c0109f.b() > 0) {
                                    this.m.add(Integer.valueOf(c0109f.k()));
                                }
                                c0109f.c(d7);
                            case 242:
                                if ((this.f56424c & 128) == 128) {
                                    X x10 = this.f56435p;
                                    x10.getClass();
                                    c4987f = X.g(x10);
                                }
                                X x11 = (X) c0109f.g(X.f56144h, c0113j);
                                this.f56435p = x11;
                                if (c4987f != null) {
                                    c4987f.j(x11);
                                    this.f56435p = c4987f.f();
                                }
                                this.f56424c |= 128;
                            case 248:
                                int i15 = (c2 == true ? 1 : 0) & 4096;
                                c2 = c2;
                                if (i15 != 4096) {
                                    this.f56436q = new ArrayList();
                                    c2 = (c2 == true ? 1 : 0) | 4096;
                                }
                                this.f56436q.add(Integer.valueOf(c0109f.k()));
                            case 250:
                                int d8 = c0109f.d(c0109f.k());
                                int i16 = (c2 == true ? 1 : 0) & 4096;
                                c2 = c2;
                                if (i16 != 4096) {
                                    c2 = c2;
                                    if (c0109f.b() > 0) {
                                        this.f56436q = new ArrayList();
                                        c2 = (c2 == true ? 1 : 0) | 4096;
                                    }
                                }
                                while (c0109f.b() > 0) {
                                    this.f56436q.add(Integer.valueOf(c0109f.k()));
                                }
                                c0109f.c(d8);
                            case 258:
                                if ((this.f56424c & 256) == 256) {
                                    C4995n c4995n = this.f56437r;
                                    c4995n.getClass();
                                    c4994m = new C4994m(0);
                                    c4994m.f56343d = Collections.EMPTY_LIST;
                                    c4994m.h(c4995n);
                                }
                                C4995n c4995n2 = (C4995n) c0109f.g(C4995n.f56345f, c0113j);
                                this.f56437r = c4995n2;
                                if (c4994m != null) {
                                    c4994m.h(c4995n2);
                                    this.f56437r = c4994m.d();
                                }
                                this.f56424c |= 256;
                            default:
                                r5 = l(c0109f, t9, c0113j, n);
                                if (r5 == 0) {
                                    z5 = true;
                                }
                        }
                    } catch (C0122t e10) {
                        e10.f944a = this;
                        throw e10;
                    } catch (IOException e11) {
                        C0122t c0122t = new C0122t(e11.getMessage());
                        c0122t.f944a = this;
                        throw c0122t;
                    }
                } catch (Throwable th2) {
                    if (((c2 == true ? 1 : 0) & 32) == 32) {
                        this.f56430i = Collections.unmodifiableList(this.f56430i);
                    }
                    if (((c2 == true ? 1 : 0) & 1024) == r5) {
                        this.f56434o = Collections.unmodifiableList(this.f56434o);
                    }
                    if (((c2 == true ? 1 : 0) & 256) == 256) {
                        this.f56433l = Collections.unmodifiableList(this.f56433l);
                    }
                    if (((c2 == true ? 1 : 0) & 512) == 512) {
                        this.m = Collections.unmodifiableList(this.m);
                    }
                    if (((c2 == true ? 1 : 0) & 4096) == 4096) {
                        this.f56436q = Collections.unmodifiableList(this.f56436q);
                    }
                    try {
                        t9.k();
                    } catch (IOException unused) {
                    } catch (Throwable th3) {
                        this.f56423b = c0107d.c();
                        throw th3;
                    }
                    this.f56423b = c0107d.c();
                    k();
                    throw th2;
                }
            } else {
                if (((c2 == true ? 1 : 0) & 32) == 32) {
                    this.f56430i = Collections.unmodifiableList(this.f56430i);
                }
                if (((c2 == true ? 1 : 0) & 1024) == 1024) {
                    this.f56434o = Collections.unmodifiableList(this.f56434o);
                }
                if (((c2 == true ? 1 : 0) & 256) == 256) {
                    this.f56433l = Collections.unmodifiableList(this.f56433l);
                }
                if (((c2 == true ? 1 : 0) & 512) == 512) {
                    this.m = Collections.unmodifiableList(this.m);
                }
                if (((c2 == true ? 1 : 0) & 4096) == 4096) {
                    this.f56436q = Collections.unmodifiableList(this.f56436q);
                }
                try {
                    t9.k();
                } catch (IOException unused2) {
                } catch (Throwable th4) {
                    this.f56423b = c0107d.c();
                    throw th4;
                }
                this.f56423b = c0107d.c();
                k();
                return;
            }
        }
    }
}
