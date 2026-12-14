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
import com.google.android.gms.location.LocationRequest;
import com.huawei.hms.adapter.internal.AvailableCode;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.chromium.net.impl.JavaUploadDataSinkBase;
import org.mp4parser.boxes.microsoft.XtraBox;

/* loaded from: classes4.dex */
public final class G extends AbstractC0117n {
    public static final G u;

    /* renamed from: v, reason: collision with root package name */
    public static final C4982a f56001v = new C4982a(12);

    /* renamed from: b, reason: collision with root package name */
    public final AbstractC0108e f56002b;

    /* renamed from: c, reason: collision with root package name */
    public int f56003c;

    /* renamed from: d, reason: collision with root package name */
    public int f56004d;

    /* renamed from: e, reason: collision with root package name */
    public int f56005e;

    /* renamed from: f, reason: collision with root package name */
    public int f56006f;

    /* renamed from: g, reason: collision with root package name */
    public Q f56007g;

    /* renamed from: h, reason: collision with root package name */
    public int f56008h;

    /* renamed from: i, reason: collision with root package name */
    public List f56009i;

    /* renamed from: j, reason: collision with root package name */
    public Q f56010j;

    /* renamed from: k, reason: collision with root package name */
    public int f56011k;

    /* renamed from: l, reason: collision with root package name */
    public List f56012l;
    public List m;
    public int n;

    /* renamed from: o, reason: collision with root package name */
    public Z f56013o;

    /* renamed from: p, reason: collision with root package name */
    public int f56014p;

    /* renamed from: q, reason: collision with root package name */
    public int f56015q;

    /* renamed from: r, reason: collision with root package name */
    public List f56016r;

    /* renamed from: s, reason: collision with root package name */
    public byte f56017s;

    /* renamed from: t, reason: collision with root package name */
    public int f56018t;

    static {
        G g8 = new G();
        u = g8;
        g8.n();
    }

    public G(F f6) {
        super(f6);
        this.n = -1;
        this.f56017s = (byte) -1;
        this.f56018t = -1;
        this.f56002b = f6.f931a;
    }

    @Override // Ak.AbstractC0105b
    public final int a() {
        int i10 = this.f56018t;
        if (i10 != -1) {
            return i10;
        }
        int d7 = (this.f56003c & 2) == 2 ? C0111h.d(1, this.f56005e) : 0;
        if ((this.f56003c & 4) == 4) {
            d7 += C0111h.d(2, this.f56006f);
        }
        if ((this.f56003c & 8) == 8) {
            d7 += C0111h.f(3, this.f56007g);
        }
        for (int i11 = 0; i11 < this.f56009i.size(); i11++) {
            d7 += C0111h.f(4, (AbstractC0105b) this.f56009i.get(i11));
        }
        if ((this.f56003c & 32) == 32) {
            d7 += C0111h.f(5, this.f56010j);
        }
        if ((this.f56003c & 128) == 128) {
            d7 += C0111h.f(6, this.f56013o);
        }
        if ((this.f56003c & 256) == 256) {
            d7 += C0111h.d(7, this.f56014p);
        }
        if ((this.f56003c & 512) == 512) {
            d7 += C0111h.d(8, this.f56015q);
        }
        if ((this.f56003c & 16) == 16) {
            d7 += C0111h.d(9, this.f56008h);
        }
        if ((this.f56003c & 64) == 64) {
            d7 += C0111h.d(10, this.f56011k);
        }
        if ((this.f56003c & 1) == 1) {
            d7 += C0111h.d(11, this.f56004d);
        }
        for (int i12 = 0; i12 < this.f56012l.size(); i12++) {
            d7 += C0111h.f(12, (AbstractC0105b) this.f56012l.get(i12));
        }
        int i13 = 0;
        for (int i14 = 0; i14 < this.m.size(); i14++) {
            i13 += C0111h.e(((Integer) this.m.get(i14)).intValue());
        }
        int i15 = d7 + i13;
        if (!this.m.isEmpty()) {
            i15 = i15 + 1 + C0111h.e(i13);
        }
        this.n = i13;
        int i16 = 0;
        for (int i17 = 0; i17 < this.f56016r.size(); i17++) {
            i16 += C0111h.e(((Integer) this.f56016r.get(i17)).intValue());
        }
        int size = this.f56002b.size() + h() + (this.f56016r.size() * 2) + i15 + i16;
        this.f56018t = size;
        return size;
    }

    @Override // Ak.AbstractC0105b
    public final AbstractC0115l b() {
        return F.f();
    }

    @Override // Ak.AbstractC0105b
    public final AbstractC0115l c() {
        F f6 = F.f();
        f6.g(this);
        return f6;
    }

    @Override // Ak.AbstractC0105b
    public final void d(C0111h c0111h) {
        a();
        Y.i iVar = new Y.i(this);
        if ((this.f56003c & 2) == 2) {
            c0111h.C(1, this.f56005e);
        }
        if ((this.f56003c & 4) == 4) {
            c0111h.C(2, this.f56006f);
        }
        if ((this.f56003c & 8) == 8) {
            c0111h.E(3, this.f56007g);
        }
        for (int i10 = 0; i10 < this.f56009i.size(); i10++) {
            c0111h.E(4, (AbstractC0105b) this.f56009i.get(i10));
        }
        if ((this.f56003c & 32) == 32) {
            c0111h.E(5, this.f56010j);
        }
        if ((this.f56003c & 128) == 128) {
            c0111h.E(6, this.f56013o);
        }
        if ((this.f56003c & 256) == 256) {
            c0111h.C(7, this.f56014p);
        }
        if ((this.f56003c & 512) == 512) {
            c0111h.C(8, this.f56015q);
        }
        if ((this.f56003c & 16) == 16) {
            c0111h.C(9, this.f56008h);
        }
        if ((this.f56003c & 64) == 64) {
            c0111h.C(10, this.f56011k);
        }
        if ((this.f56003c & 1) == 1) {
            c0111h.C(11, this.f56004d);
        }
        for (int i11 = 0; i11 < this.f56012l.size(); i11++) {
            c0111h.E(12, (AbstractC0105b) this.f56012l.get(i11));
        }
        if (this.m.size() > 0) {
            c0111h.L(106);
            c0111h.L(this.n);
        }
        for (int i12 = 0; i12 < this.m.size(); i12++) {
            c0111h.D(((Integer) this.m.get(i12)).intValue());
        }
        for (int i13 = 0; i13 < this.f56016r.size(); i13++) {
            c0111h.C(31, ((Integer) this.f56016r.get(i13)).intValue());
        }
        iVar.X0(19000, c0111h);
        c0111h.H(this.f56002b);
    }

    @Override // Ak.y
    public final AbstractC0105b getDefaultInstanceForType() {
        return u;
    }

    @Override // Ak.y
    public final boolean isInitialized() {
        byte b7 = this.f56017s;
        if (b7 == 1) {
            return true;
        }
        if (b7 == 0) {
            return false;
        }
        int i10 = this.f56003c;
        if ((i10 & 4) != 4) {
            this.f56017s = (byte) 0;
            return false;
        }
        if ((i10 & 8) == 8 && !this.f56007g.isInitialized()) {
            this.f56017s = (byte) 0;
            return false;
        }
        for (int i11 = 0; i11 < this.f56009i.size(); i11++) {
            if (!((W) this.f56009i.get(i11)).isInitialized()) {
                this.f56017s = (byte) 0;
                return false;
            }
        }
        if ((this.f56003c & 32) == 32 && !this.f56010j.isInitialized()) {
            this.f56017s = (byte) 0;
            return false;
        }
        for (int i12 = 0; i12 < this.f56012l.size(); i12++) {
            if (!((Q) this.f56012l.get(i12)).isInitialized()) {
                this.f56017s = (byte) 0;
                return false;
            }
        }
        if ((this.f56003c & 128) == 128 && !this.f56013o.isInitialized()) {
            this.f56017s = (byte) 0;
            return false;
        }
        if (g()) {
            this.f56017s = (byte) 1;
            return true;
        }
        this.f56017s = (byte) 0;
        return false;
    }

    public final void n() {
        this.f56004d = 518;
        this.f56005e = 2054;
        this.f56006f = 0;
        Q q5 = Q.f56081t;
        this.f56007g = q5;
        this.f56008h = 0;
        List list = Collections.EMPTY_LIST;
        this.f56009i = list;
        this.f56010j = q5;
        this.f56011k = 0;
        this.f56012l = list;
        this.m = list;
        this.f56013o = Z.f56158l;
        this.f56014p = 0;
        this.f56015q = 0;
        this.f56016r = list;
    }

    public G() {
        this.n = -1;
        this.f56017s = (byte) -1;
        this.f56018t = -1;
        this.f56002b = AbstractC0108e.f909a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [boolean] */
    public G(C0109f c0109f, C0113j c0113j) {
        this.n = -1;
        this.f56017s = (byte) -1;
        this.f56018t = -1;
        n();
        C0107d c0107d = new C0107d();
        C0111h t9 = C0111h.t(c0107d, 1);
        boolean z5 = false;
        char c2 = 0;
        while (true) {
            ?? r5 = 256;
            if (!z5) {
                try {
                    try {
                        try {
                            int n = c0109f.n();
                            P p10 = null;
                            Y y6 = null;
                            P p11 = null;
                            switch (n) {
                                case 0:
                                    z5 = true;
                                case 8:
                                    this.f56003c |= 2;
                                    this.f56005e = c0109f.k();
                                case 16:
                                    this.f56003c |= 4;
                                    this.f56006f = c0109f.k();
                                case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                                    if ((this.f56003c & 8) == 8) {
                                        Q q5 = this.f56007g;
                                        q5.getClass();
                                        p10 = Q.p(q5);
                                    }
                                    Q q10 = (Q) c0109f.g(Q.u, c0113j);
                                    this.f56007g = q10;
                                    if (p10 != null) {
                                        p10.g(q10);
                                        this.f56007g = p10.e();
                                    }
                                    this.f56003c |= 8;
                                case 34:
                                    int i10 = (c2 == true ? 1 : 0) & 32;
                                    c2 = c2;
                                    if (i10 != 32) {
                                        this.f56009i = new ArrayList();
                                        c2 = (c2 == true ? 1 : 0) | ' ';
                                    }
                                    this.f56009i.add(c0109f.g(W.n, c0113j));
                                case 42:
                                    if ((this.f56003c & 32) == 32) {
                                        Q q11 = this.f56010j;
                                        q11.getClass();
                                        p11 = Q.p(q11);
                                    }
                                    Q q12 = (Q) c0109f.g(Q.u, c0113j);
                                    this.f56010j = q12;
                                    if (p11 != null) {
                                        p11.g(q12);
                                        this.f56010j = p11.e();
                                    }
                                    this.f56003c |= 32;
                                case 50:
                                    if ((this.f56003c & 128) == 128) {
                                        Z z6 = this.f56013o;
                                        z6.getClass();
                                        y6 = new Y();
                                        Q q13 = Q.f56081t;
                                        y6.f56154g = q13;
                                        y6.f56156i = q13;
                                        y6.f(z6);
                                    }
                                    Z z10 = (Z) c0109f.g(Z.m, c0113j);
                                    this.f56013o = z10;
                                    if (y6 != null) {
                                        y6.f(z10);
                                        this.f56013o = y6.e();
                                    }
                                    this.f56003c |= 128;
                                case 56:
                                    this.f56003c |= 256;
                                    this.f56014p = c0109f.k();
                                case 64:
                                    this.f56003c |= 512;
                                    this.f56015q = c0109f.k();
                                case XtraBox.MP4_XTRA_BT_GUID /* 72 */:
                                    this.f56003c |= 16;
                                    this.f56008h = c0109f.k();
                                case 80:
                                    this.f56003c |= 64;
                                    this.f56011k = c0109f.k();
                                case 88:
                                    this.f56003c |= 1;
                                    this.f56004d = c0109f.k();
                                case 98:
                                    int i11 = (c2 == true ? 1 : 0) & 256;
                                    c2 = c2;
                                    if (i11 != 256) {
                                        this.f56012l = new ArrayList();
                                        c2 = (c2 == true ? 1 : 0) | 256;
                                    }
                                    this.f56012l.add(c0109f.g(Q.u, c0113j));
                                case LocationRequest.PRIORITY_LOW_POWER /* 104 */:
                                    int i12 = (c2 == true ? 1 : 0) & 512;
                                    c2 = c2;
                                    if (i12 != 512) {
                                        this.m = new ArrayList();
                                        c2 = (c2 == true ? 1 : 0) | 512;
                                    }
                                    this.m.add(Integer.valueOf(c0109f.k()));
                                case 106:
                                    int d7 = c0109f.d(c0109f.k());
                                    int i13 = (c2 == true ? 1 : 0) & 512;
                                    c2 = c2;
                                    if (i13 != 512) {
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
                                case 248:
                                    int i14 = (c2 == true ? 1 : 0) & JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE;
                                    c2 = c2;
                                    if (i14 != 8192) {
                                        this.f56016r = new ArrayList();
                                        c2 = (c2 == true ? 1 : 0) | 8192;
                                    }
                                    this.f56016r.add(Integer.valueOf(c0109f.k()));
                                case 250:
                                    int d8 = c0109f.d(c0109f.k());
                                    int i15 = (c2 == true ? 1 : 0) & JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE;
                                    c2 = c2;
                                    if (i15 != 8192) {
                                        c2 = c2;
                                        if (c0109f.b() > 0) {
                                            this.f56016r = new ArrayList();
                                            c2 = (c2 == true ? 1 : 0) | 8192;
                                        }
                                    }
                                    while (c0109f.b() > 0) {
                                        this.f56016r.add(Integer.valueOf(c0109f.k()));
                                    }
                                    c0109f.c(d8);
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
                    if (((c2 == true ? 1 : 0) & 32) == 32) {
                        this.f56009i = Collections.unmodifiableList(this.f56009i);
                    }
                    if (((c2 == true ? 1 : 0) & 256) == r5) {
                        this.f56012l = Collections.unmodifiableList(this.f56012l);
                    }
                    if (((c2 == true ? 1 : 0) & 512) == 512) {
                        this.m = Collections.unmodifiableList(this.m);
                    }
                    if (((c2 == true ? 1 : 0) & JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE) == 8192) {
                        this.f56016r = Collections.unmodifiableList(this.f56016r);
                    }
                    try {
                        t9.k();
                    } catch (IOException unused) {
                    } catch (Throwable th3) {
                        this.f56002b = c0107d.c();
                        throw th3;
                    }
                    this.f56002b = c0107d.c();
                    k();
                    throw th2;
                }
            } else {
                if (((c2 == true ? 1 : 0) & 32) == 32) {
                    this.f56009i = Collections.unmodifiableList(this.f56009i);
                }
                if (((c2 == true ? 1 : 0) & 256) == 256) {
                    this.f56012l = Collections.unmodifiableList(this.f56012l);
                }
                if (((c2 == true ? 1 : 0) & 512) == 512) {
                    this.m = Collections.unmodifiableList(this.m);
                }
                if (((c2 == true ? 1 : 0) & JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE) == 8192) {
                    this.f56016r = Collections.unmodifiableList(this.f56016r);
                }
                try {
                    t9.k();
                } catch (IOException unused2) {
                } catch (Throwable th4) {
                    this.f56002b = c0107d.c();
                    throw th4;
                }
                this.f56002b = c0107d.c();
                k();
                return;
            }
        }
    }
}
