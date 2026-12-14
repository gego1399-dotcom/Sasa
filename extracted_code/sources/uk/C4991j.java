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
import com.google.android.material.button.MaterialButton;
import com.huawei.hms.maps.model.CameraPosition;
import com.oppwa.mobile.connect.BuildConfig;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.chromium.net.impl.JavaUploadDataSinkBase;

/* renamed from: uk.j, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C4991j extends AbstractC0117n {

    /* renamed from: J, reason: collision with root package name */
    public static final C4991j f56295J;

    /* renamed from: K, reason: collision with root package name */
    public static final C4982a f56296K = new C4982a(3);

    /* renamed from: A, reason: collision with root package name */
    public int f56297A;

    /* renamed from: B, reason: collision with root package name */
    public List f56298B;

    /* renamed from: C, reason: collision with root package name */
    public List f56299C;

    /* renamed from: D, reason: collision with root package name */
    public int f56300D;

    /* renamed from: E, reason: collision with root package name */
    public X f56301E;

    /* renamed from: F, reason: collision with root package name */
    public List f56302F;

    /* renamed from: G, reason: collision with root package name */
    public e0 f56303G;

    /* renamed from: H, reason: collision with root package name */
    public byte f56304H;

    /* renamed from: I, reason: collision with root package name */
    public int f56305I;

    /* renamed from: b, reason: collision with root package name */
    public final AbstractC0108e f56306b;

    /* renamed from: c, reason: collision with root package name */
    public int f56307c;

    /* renamed from: d, reason: collision with root package name */
    public int f56308d;

    /* renamed from: e, reason: collision with root package name */
    public int f56309e;

    /* renamed from: f, reason: collision with root package name */
    public int f56310f;

    /* renamed from: g, reason: collision with root package name */
    public List f56311g;

    /* renamed from: h, reason: collision with root package name */
    public List f56312h;

    /* renamed from: i, reason: collision with root package name */
    public List f56313i;

    /* renamed from: j, reason: collision with root package name */
    public int f56314j;

    /* renamed from: k, reason: collision with root package name */
    public List f56315k;

    /* renamed from: l, reason: collision with root package name */
    public int f56316l;
    public List m;
    public List n;

    /* renamed from: o, reason: collision with root package name */
    public int f56317o;

    /* renamed from: p, reason: collision with root package name */
    public List f56318p;

    /* renamed from: q, reason: collision with root package name */
    public List f56319q;

    /* renamed from: r, reason: collision with root package name */
    public List f56320r;

    /* renamed from: s, reason: collision with root package name */
    public List f56321s;

    /* renamed from: t, reason: collision with root package name */
    public List f56322t;
    public List u;

    /* renamed from: v, reason: collision with root package name */
    public int f56323v;

    /* renamed from: w, reason: collision with root package name */
    public int f56324w;

    /* renamed from: x, reason: collision with root package name */
    public Q f56325x;

    /* renamed from: y, reason: collision with root package name */
    public int f56326y;

    /* renamed from: z, reason: collision with root package name */
    public List f56327z;

    static {
        C4991j c4991j = new C4991j();
        f56295J = c4991j;
        c4991j.n();
    }

    public C4991j(C4989h c4989h) {
        super(c4989h);
        this.f56314j = -1;
        this.f56316l = -1;
        this.f56317o = -1;
        this.f56323v = -1;
        this.f56297A = -1;
        this.f56300D = -1;
        this.f56304H = (byte) -1;
        this.f56305I = -1;
        this.f56306b = c4989h.f931a;
    }

    @Override // Ak.AbstractC0105b
    public final int a() {
        int i10 = this.f56305I;
        if (i10 != -1) {
            return i10;
        }
        int d7 = (this.f56307c & 1) == 1 ? C0111h.d(1, this.f56308d) : 0;
        int i11 = 0;
        for (int i12 = 0; i12 < this.f56313i.size(); i12++) {
            i11 += C0111h.e(((Integer) this.f56313i.get(i12)).intValue());
        }
        int i13 = d7 + i11;
        if (!this.f56313i.isEmpty()) {
            i13 = i13 + 1 + C0111h.e(i11);
        }
        this.f56314j = i11;
        if ((this.f56307c & 2) == 2) {
            i13 += C0111h.d(3, this.f56309e);
        }
        if ((this.f56307c & 4) == 4) {
            i13 += C0111h.d(4, this.f56310f);
        }
        for (int i14 = 0; i14 < this.f56311g.size(); i14++) {
            i13 += C0111h.f(5, (AbstractC0105b) this.f56311g.get(i14));
        }
        for (int i15 = 0; i15 < this.f56312h.size(); i15++) {
            i13 += C0111h.f(6, (AbstractC0105b) this.f56312h.get(i15));
        }
        int i16 = 0;
        for (int i17 = 0; i17 < this.f56315k.size(); i17++) {
            i16 += C0111h.e(((Integer) this.f56315k.get(i17)).intValue());
        }
        int i18 = i13 + i16;
        if (!this.f56315k.isEmpty()) {
            i18 = i18 + 1 + C0111h.e(i16);
        }
        this.f56316l = i16;
        for (int i19 = 0; i19 < this.f56318p.size(); i19++) {
            i18 += C0111h.f(8, (AbstractC0105b) this.f56318p.get(i19));
        }
        for (int i20 = 0; i20 < this.f56319q.size(); i20++) {
            i18 += C0111h.f(9, (AbstractC0105b) this.f56319q.get(i20));
        }
        for (int i21 = 0; i21 < this.f56320r.size(); i21++) {
            i18 += C0111h.f(10, (AbstractC0105b) this.f56320r.get(i21));
        }
        for (int i22 = 0; i22 < this.f56321s.size(); i22++) {
            i18 += C0111h.f(11, (AbstractC0105b) this.f56321s.get(i22));
        }
        for (int i23 = 0; i23 < this.f56322t.size(); i23++) {
            i18 += C0111h.f(13, (AbstractC0105b) this.f56322t.get(i23));
        }
        int i24 = 0;
        for (int i25 = 0; i25 < this.u.size(); i25++) {
            i24 += C0111h.e(((Integer) this.u.get(i25)).intValue());
        }
        int i26 = i18 + i24;
        if (!this.u.isEmpty()) {
            i26 = i26 + 2 + C0111h.e(i24);
        }
        this.f56323v = i24;
        if ((this.f56307c & 8) == 8) {
            i26 += C0111h.d(17, this.f56324w);
        }
        if ((this.f56307c & 16) == 16) {
            i26 += C0111h.f(18, this.f56325x);
        }
        if ((this.f56307c & 32) == 32) {
            i26 += C0111h.d(19, this.f56326y);
        }
        for (int i27 = 0; i27 < this.m.size(); i27++) {
            i26 += C0111h.f(20, (AbstractC0105b) this.m.get(i27));
        }
        int i28 = 0;
        for (int i29 = 0; i29 < this.n.size(); i29++) {
            i28 += C0111h.e(((Integer) this.n.get(i29)).intValue());
        }
        int i30 = i26 + i28;
        if (!this.n.isEmpty()) {
            i30 = i30 + 2 + C0111h.e(i28);
        }
        this.f56317o = i28;
        int i31 = 0;
        for (int i32 = 0; i32 < this.f56327z.size(); i32++) {
            i31 += C0111h.e(((Integer) this.f56327z.get(i32)).intValue());
        }
        int i33 = i30 + i31;
        if (!this.f56327z.isEmpty()) {
            i33 = i33 + 2 + C0111h.e(i31);
        }
        this.f56297A = i31;
        for (int i34 = 0; i34 < this.f56298B.size(); i34++) {
            i33 += C0111h.f(23, (AbstractC0105b) this.f56298B.get(i34));
        }
        int i35 = 0;
        for (int i36 = 0; i36 < this.f56299C.size(); i36++) {
            i35 += C0111h.e(((Integer) this.f56299C.get(i36)).intValue());
        }
        int i37 = i33 + i35;
        if (!this.f56299C.isEmpty()) {
            i37 = i37 + 2 + C0111h.e(i35);
        }
        this.f56300D = i35;
        if ((this.f56307c & 64) == 64) {
            i37 += C0111h.f(30, this.f56301E);
        }
        int i38 = 0;
        for (int i39 = 0; i39 < this.f56302F.size(); i39++) {
            i38 += C0111h.e(((Integer) this.f56302F.get(i39)).intValue());
        }
        int size = (this.f56302F.size() * 2) + i37 + i38;
        if ((this.f56307c & 128) == 128) {
            size += C0111h.f(32, this.f56303G);
        }
        int size2 = this.f56306b.size() + h() + size;
        this.f56305I = size2;
        return size2;
    }

    @Override // Ak.AbstractC0105b
    public final AbstractC0115l b() {
        return C4989h.f();
    }

    @Override // Ak.AbstractC0105b
    public final AbstractC0115l c() {
        C4989h f6 = C4989h.f();
        f6.g(this);
        return f6;
    }

    @Override // Ak.AbstractC0105b
    public final void d(C0111h c0111h) {
        a();
        Y.i iVar = new Y.i(this);
        if ((this.f56307c & 1) == 1) {
            c0111h.C(1, this.f56308d);
        }
        if (this.f56313i.size() > 0) {
            c0111h.L(18);
            c0111h.L(this.f56314j);
        }
        for (int i10 = 0; i10 < this.f56313i.size(); i10++) {
            c0111h.D(((Integer) this.f56313i.get(i10)).intValue());
        }
        if ((this.f56307c & 2) == 2) {
            c0111h.C(3, this.f56309e);
        }
        if ((this.f56307c & 4) == 4) {
            c0111h.C(4, this.f56310f);
        }
        for (int i11 = 0; i11 < this.f56311g.size(); i11++) {
            c0111h.E(5, (AbstractC0105b) this.f56311g.get(i11));
        }
        for (int i12 = 0; i12 < this.f56312h.size(); i12++) {
            c0111h.E(6, (AbstractC0105b) this.f56312h.get(i12));
        }
        if (this.f56315k.size() > 0) {
            c0111h.L(58);
            c0111h.L(this.f56316l);
        }
        for (int i13 = 0; i13 < this.f56315k.size(); i13++) {
            c0111h.D(((Integer) this.f56315k.get(i13)).intValue());
        }
        for (int i14 = 0; i14 < this.f56318p.size(); i14++) {
            c0111h.E(8, (AbstractC0105b) this.f56318p.get(i14));
        }
        for (int i15 = 0; i15 < this.f56319q.size(); i15++) {
            c0111h.E(9, (AbstractC0105b) this.f56319q.get(i15));
        }
        for (int i16 = 0; i16 < this.f56320r.size(); i16++) {
            c0111h.E(10, (AbstractC0105b) this.f56320r.get(i16));
        }
        for (int i17 = 0; i17 < this.f56321s.size(); i17++) {
            c0111h.E(11, (AbstractC0105b) this.f56321s.get(i17));
        }
        for (int i18 = 0; i18 < this.f56322t.size(); i18++) {
            c0111h.E(13, (AbstractC0105b) this.f56322t.get(i18));
        }
        if (this.u.size() > 0) {
            c0111h.L(130);
            c0111h.L(this.f56323v);
        }
        for (int i19 = 0; i19 < this.u.size(); i19++) {
            c0111h.D(((Integer) this.u.get(i19)).intValue());
        }
        if ((this.f56307c & 8) == 8) {
            c0111h.C(17, this.f56324w);
        }
        if ((this.f56307c & 16) == 16) {
            c0111h.E(18, this.f56325x);
        }
        if ((this.f56307c & 32) == 32) {
            c0111h.C(19, this.f56326y);
        }
        for (int i20 = 0; i20 < this.m.size(); i20++) {
            c0111h.E(20, (AbstractC0105b) this.m.get(i20));
        }
        if (this.n.size() > 0) {
            c0111h.L(170);
            c0111h.L(this.f56317o);
        }
        for (int i21 = 0; i21 < this.n.size(); i21++) {
            c0111h.D(((Integer) this.n.get(i21)).intValue());
        }
        if (this.f56327z.size() > 0) {
            c0111h.L(178);
            c0111h.L(this.f56297A);
        }
        for (int i22 = 0; i22 < this.f56327z.size(); i22++) {
            c0111h.D(((Integer) this.f56327z.get(i22)).intValue());
        }
        for (int i23 = 0; i23 < this.f56298B.size(); i23++) {
            c0111h.E(23, (AbstractC0105b) this.f56298B.get(i23));
        }
        if (this.f56299C.size() > 0) {
            c0111h.L(194);
            c0111h.L(this.f56300D);
        }
        for (int i24 = 0; i24 < this.f56299C.size(); i24++) {
            c0111h.D(((Integer) this.f56299C.get(i24)).intValue());
        }
        if ((this.f56307c & 64) == 64) {
            c0111h.E(30, this.f56301E);
        }
        for (int i25 = 0; i25 < this.f56302F.size(); i25++) {
            c0111h.C(31, ((Integer) this.f56302F.get(i25)).intValue());
        }
        if ((this.f56307c & 128) == 128) {
            c0111h.E(32, this.f56303G);
        }
        iVar.X0(19000, c0111h);
        c0111h.H(this.f56306b);
    }

    @Override // Ak.y
    public final AbstractC0105b getDefaultInstanceForType() {
        return f56295J;
    }

    @Override // Ak.y
    public final boolean isInitialized() {
        byte b7 = this.f56304H;
        if (b7 == 1) {
            return true;
        }
        if (b7 == 0) {
            return false;
        }
        if ((this.f56307c & 2) != 2) {
            this.f56304H = (byte) 0;
            return false;
        }
        for (int i10 = 0; i10 < this.f56311g.size(); i10++) {
            if (!((W) this.f56311g.get(i10)).isInitialized()) {
                this.f56304H = (byte) 0;
                return false;
            }
        }
        for (int i11 = 0; i11 < this.f56312h.size(); i11++) {
            if (!((Q) this.f56312h.get(i11)).isInitialized()) {
                this.f56304H = (byte) 0;
                return false;
            }
        }
        for (int i12 = 0; i12 < this.m.size(); i12++) {
            if (!((Q) this.m.get(i12)).isInitialized()) {
                this.f56304H = (byte) 0;
                return false;
            }
        }
        for (int i13 = 0; i13 < this.f56318p.size(); i13++) {
            if (!((C4993l) this.f56318p.get(i13)).isInitialized()) {
                this.f56304H = (byte) 0;
                return false;
            }
        }
        for (int i14 = 0; i14 < this.f56319q.size(); i14++) {
            if (!((C5005y) this.f56319q.get(i14)).isInitialized()) {
                this.f56304H = (byte) 0;
                return false;
            }
        }
        for (int i15 = 0; i15 < this.f56320r.size(); i15++) {
            if (!((G) this.f56320r.get(i15)).isInitialized()) {
                this.f56304H = (byte) 0;
                return false;
            }
        }
        for (int i16 = 0; i16 < this.f56321s.size(); i16++) {
            if (!((T) this.f56321s.get(i16)).isInitialized()) {
                this.f56304H = (byte) 0;
                return false;
            }
        }
        for (int i17 = 0; i17 < this.f56322t.size(); i17++) {
            if (!((C5000t) this.f56322t.get(i17)).isInitialized()) {
                this.f56304H = (byte) 0;
                return false;
            }
        }
        if ((this.f56307c & 16) == 16 && !this.f56325x.isInitialized()) {
            this.f56304H = (byte) 0;
            return false;
        }
        for (int i18 = 0; i18 < this.f56298B.size(); i18++) {
            if (!((Q) this.f56298B.get(i18)).isInitialized()) {
                this.f56304H = (byte) 0;
                return false;
            }
        }
        if ((this.f56307c & 64) == 64 && !this.f56301E.isInitialized()) {
            this.f56304H = (byte) 0;
            return false;
        }
        if (g()) {
            this.f56304H = (byte) 1;
            return true;
        }
        this.f56304H = (byte) 0;
        return false;
    }

    public final void n() {
        this.f56308d = 6;
        this.f56309e = 0;
        this.f56310f = 0;
        List list = Collections.EMPTY_LIST;
        this.f56311g = list;
        this.f56312h = list;
        this.f56313i = list;
        this.f56315k = list;
        this.m = list;
        this.n = list;
        this.f56318p = list;
        this.f56319q = list;
        this.f56320r = list;
        this.f56321s = list;
        this.f56322t = list;
        this.u = list;
        this.f56324w = 0;
        this.f56325x = Q.f56081t;
        this.f56326y = 0;
        this.f56327z = list;
        this.f56298B = list;
        this.f56299C = list;
        this.f56301E = X.f56143g;
        this.f56302F = list;
        this.f56303G = e0.f56246e;
    }

    public C4991j() {
        this.f56314j = -1;
        this.f56316l = -1;
        this.f56317o = -1;
        this.f56323v = -1;
        this.f56297A = -1;
        this.f56300D = -1;
        this.f56304H = (byte) -1;
        this.f56305I = -1;
        this.f56306b = AbstractC0108e.f909a;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v19 */
    /* JADX WARN: Type inference failed for: r7v21 */
    /* JADX WARN: Type inference failed for: r7v23 */
    /* JADX WARN: Type inference failed for: r7v25 */
    /* JADX WARN: Type inference failed for: r7v27 */
    /* JADX WARN: Type inference failed for: r7v29 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v31 */
    /* JADX WARN: Type inference failed for: r7v33 */
    /* JADX WARN: Type inference failed for: r7v35 */
    /* JADX WARN: Type inference failed for: r7v37 */
    /* JADX WARN: Type inference failed for: r7v39 */
    /* JADX WARN: Type inference failed for: r7v41 */
    /* JADX WARN: Type inference failed for: r7v43 */
    /* JADX WARN: Type inference failed for: r7v45 */
    /* JADX WARN: Type inference failed for: r7v47 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v9 */
    public C4991j(C0109f c0109f, C0113j c0113j) {
        this.f56314j = -1;
        this.f56316l = -1;
        this.f56317o = -1;
        this.f56323v = -1;
        this.f56297A = -1;
        this.f56300D = -1;
        this.f56304H = (byte) -1;
        this.f56305I = -1;
        n();
        C0107d y6 = AbstractC0108e.y();
        boolean z5 = true;
        C0111h t9 = C0111h.t(y6, 1);
        boolean z6 = false;
        char c2 = 0;
        while (true) {
            boolean z10 = z5;
            if (!z6) {
                try {
                    try {
                        int n = c0109f.n();
                        switch (n) {
                            case 0:
                                z6 = z10;
                                z5 = z10;
                                c2 = c2;
                            case 8:
                                this.f56307c |= 1;
                                this.f56308d = c0109f.f();
                                z5 = z10;
                                c2 = c2;
                            case 16:
                                int i10 = (c2 == true ? 1 : 0) & 32;
                                c2 = c2;
                                if (i10 != 32) {
                                    this.f56313i = new ArrayList();
                                    c2 = (c2 == true ? 1 : 0) | ' ';
                                }
                                this.f56313i.add(Integer.valueOf(c0109f.f()));
                                z5 = z10;
                                c2 = c2;
                            case 18:
                                int d7 = c0109f.d(c0109f.k());
                                int i11 = (c2 == true ? 1 : 0) & 32;
                                c2 = c2;
                                if (i11 != 32) {
                                    c2 = c2;
                                    if (c0109f.b() > 0) {
                                        this.f56313i = new ArrayList();
                                        c2 = (c2 == true ? 1 : 0) | ' ';
                                    }
                                }
                                while (c0109f.b() > 0) {
                                    this.f56313i.add(Integer.valueOf(c0109f.f()));
                                }
                                c0109f.c(d7);
                                z5 = z10;
                                c2 = c2;
                            case BuildConfig.MIN_SDK_VERSION /* 24 */:
                                this.f56307c |= 2;
                                this.f56309e = c0109f.f();
                                z5 = z10;
                                c2 = c2;
                            case MaterialButton.ICON_GRAVITY_TEXT_TOP /* 32 */:
                                this.f56307c |= 4;
                                this.f56310f = c0109f.f();
                                z5 = z10;
                                c2 = c2;
                            case 42:
                                int i12 = (c2 == true ? 1 : 0) & 8;
                                c2 = c2;
                                if (i12 != 8) {
                                    this.f56311g = new ArrayList();
                                    c2 = (c2 == true ? 1 : 0) | '\b';
                                }
                                this.f56311g.add(c0109f.g(W.n, c0113j));
                                z5 = z10;
                                c2 = c2;
                            case 50:
                                int i13 = (c2 == true ? 1 : 0) & 16;
                                c2 = c2;
                                if (i13 != 16) {
                                    this.f56312h = new ArrayList();
                                    c2 = (c2 == true ? 1 : 0) | 16;
                                }
                                this.f56312h.add(c0109f.g(Q.u, c0113j));
                                z5 = z10;
                                c2 = c2;
                            case 56:
                                int i14 = (c2 == true ? 1 : 0) & 64;
                                c2 = c2;
                                if (i14 != 64) {
                                    this.f56315k = new ArrayList();
                                    c2 = (c2 == true ? 1 : 0) | '@';
                                }
                                this.f56315k.add(Integer.valueOf(c0109f.f()));
                                z5 = z10;
                                c2 = c2;
                            case 58:
                                int d8 = c0109f.d(c0109f.k());
                                int i15 = (c2 == true ? 1 : 0) & 64;
                                c2 = c2;
                                if (i15 != 64) {
                                    c2 = c2;
                                    if (c0109f.b() > 0) {
                                        this.f56315k = new ArrayList();
                                        c2 = (c2 == true ? 1 : 0) | '@';
                                    }
                                }
                                while (c0109f.b() > 0) {
                                    this.f56315k.add(Integer.valueOf(c0109f.f()));
                                }
                                c0109f.c(d8);
                                z5 = z10;
                                c2 = c2;
                            case 66:
                                int i16 = (c2 == true ? 1 : 0) & 512;
                                c2 = c2;
                                if (i16 != 512) {
                                    this.f56318p = new ArrayList();
                                    c2 = (c2 == true ? 1 : 0) | 512;
                                }
                                this.f56318p.add(c0109f.g(C4993l.f56333j, c0113j));
                                z5 = z10;
                                c2 = c2;
                            case 74:
                                int i17 = (c2 == true ? 1 : 0) & 1024;
                                c2 = c2;
                                if (i17 != 1024) {
                                    this.f56319q = new ArrayList();
                                    c2 = (c2 == true ? 1 : 0) | 1024;
                                }
                                this.f56319q.add(c0109f.g(C5005y.f56422v, c0113j));
                                z5 = z10;
                                c2 = c2;
                            case 82:
                                int i18 = (c2 == true ? 1 : 0) & 2048;
                                c2 = c2;
                                if (i18 != 2048) {
                                    this.f56320r = new ArrayList();
                                    c2 = (c2 == true ? 1 : 0) | 2048;
                                }
                                this.f56320r.add(c0109f.g(G.f56001v, c0113j));
                                z5 = z10;
                                c2 = c2;
                            case CameraPosition.TILT_90 /* 90 */:
                                int i19 = (c2 == true ? 1 : 0) & 4096;
                                c2 = c2;
                                if (i19 != 4096) {
                                    this.f56321s = new ArrayList();
                                    c2 = (c2 == true ? 1 : 0) | 4096;
                                }
                                this.f56321s.add(c0109f.g(T.f56108p, c0113j));
                                z5 = z10;
                                c2 = c2;
                            case 106:
                                int i20 = (c2 == true ? 1 : 0) & JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE;
                                c2 = c2;
                                if (i20 != 8192) {
                                    this.f56322t = new ArrayList();
                                    c2 = (c2 == true ? 1 : 0) | 8192;
                                }
                                this.f56322t.add(c0109f.g(C5000t.f56378h, c0113j));
                                z5 = z10;
                                c2 = c2;
                            case 128:
                                int i21 = (c2 == true ? 1 : 0) & 16384;
                                c2 = c2;
                                if (i21 != 16384) {
                                    this.u = new ArrayList();
                                    c2 = (c2 == true ? 1 : 0) | 16384;
                                }
                                this.u.add(Integer.valueOf(c0109f.f()));
                                z5 = z10;
                                c2 = c2;
                            case 130:
                                int d10 = c0109f.d(c0109f.k());
                                int i22 = (c2 == true ? 1 : 0) & 16384;
                                c2 = c2;
                                if (i22 != 16384) {
                                    c2 = c2;
                                    if (c0109f.b() > 0) {
                                        this.u = new ArrayList();
                                        c2 = (c2 == true ? 1 : 0) | 16384;
                                    }
                                }
                                while (c0109f.b() > 0) {
                                    this.u.add(Integer.valueOf(c0109f.f()));
                                }
                                c0109f.c(d10);
                                z5 = z10;
                                c2 = c2;
                            case 136:
                                this.f56307c |= 8;
                                this.f56324w = c0109f.f();
                                z5 = z10;
                                c2 = c2;
                            case 146:
                                P c4 = (this.f56307c & 16) == 16 ? this.f56325x.c() : null;
                                Q q5 = (Q) c0109f.g(Q.u, c0113j);
                                this.f56325x = q5;
                                if (c4 != null) {
                                    c4.g(q5);
                                    this.f56325x = c4.e();
                                }
                                this.f56307c |= 16;
                                z5 = z10;
                                c2 = c2;
                            case 152:
                                this.f56307c |= 32;
                                this.f56326y = c0109f.f();
                                z5 = z10;
                                c2 = c2;
                            case 162:
                                int i23 = (c2 == true ? 1 : 0) & 128;
                                c2 = c2;
                                if (i23 != 128) {
                                    this.m = new ArrayList();
                                    c2 = (c2 == true ? 1 : 0) | 128;
                                }
                                this.m.add(c0109f.g(Q.u, c0113j));
                                z5 = z10;
                                c2 = c2;
                            case 168:
                                int i24 = (c2 == true ? 1 : 0) & 256;
                                c2 = c2;
                                if (i24 != 256) {
                                    this.n = new ArrayList();
                                    c2 = (c2 == true ? 1 : 0) | 256;
                                }
                                this.n.add(Integer.valueOf(c0109f.f()));
                                z5 = z10;
                                c2 = c2;
                            case 170:
                                int d11 = c0109f.d(c0109f.k());
                                int i25 = (c2 == true ? 1 : 0) & 256;
                                c2 = c2;
                                if (i25 != 256) {
                                    c2 = c2;
                                    if (c0109f.b() > 0) {
                                        this.n = new ArrayList();
                                        c2 = (c2 == true ? 1 : 0) | 256;
                                    }
                                }
                                while (c0109f.b() > 0) {
                                    this.n.add(Integer.valueOf(c0109f.f()));
                                }
                                c0109f.c(d11);
                                z5 = z10;
                                c2 = c2;
                            case 176:
                                int i26 = (c2 == true ? 1 : 0) & 262144;
                                c2 = c2;
                                if (i26 != 262144) {
                                    this.f56327z = new ArrayList();
                                    c2 = (c2 == true ? 1 : 0) | 0;
                                }
                                this.f56327z.add(Integer.valueOf(c0109f.f()));
                                z5 = z10;
                                c2 = c2;
                            case 178:
                                int d12 = c0109f.d(c0109f.k());
                                int i27 = (c2 == true ? 1 : 0) & 262144;
                                c2 = c2;
                                if (i27 != 262144) {
                                    c2 = c2;
                                    if (c0109f.b() > 0) {
                                        this.f56327z = new ArrayList();
                                        c2 = (c2 == true ? 1 : 0) | 0;
                                    }
                                }
                                while (c0109f.b() > 0) {
                                    this.f56327z.add(Integer.valueOf(c0109f.f()));
                                }
                                c0109f.c(d12);
                                z5 = z10;
                                c2 = c2;
                            case 186:
                                int i28 = (c2 == true ? 1 : 0) & 524288;
                                c2 = c2;
                                if (i28 != 524288) {
                                    this.f56298B = new ArrayList();
                                    c2 = (c2 == true ? 1 : 0) | 0;
                                }
                                this.f56298B.add(c0109f.g(Q.u, c0113j));
                                z5 = z10;
                                c2 = c2;
                            case 192:
                                int i29 = (c2 == true ? 1 : 0) & 1048576;
                                c2 = c2;
                                if (i29 != 1048576) {
                                    this.f56299C = new ArrayList();
                                    c2 = (c2 == true ? 1 : 0) | 0;
                                }
                                this.f56299C.add(Integer.valueOf(c0109f.f()));
                                z5 = z10;
                                c2 = c2;
                            case 194:
                                int d13 = c0109f.d(c0109f.k());
                                int i30 = (c2 == true ? 1 : 0) & 1048576;
                                c2 = c2;
                                if (i30 != 1048576) {
                                    c2 = c2;
                                    if (c0109f.b() > 0) {
                                        this.f56299C = new ArrayList();
                                        c2 = (c2 == true ? 1 : 0) | 0;
                                    }
                                }
                                while (c0109f.b() > 0) {
                                    this.f56299C.add(Integer.valueOf(c0109f.f()));
                                }
                                c0109f.c(d13);
                                z5 = z10;
                                c2 = c2;
                            case 242:
                                C4987f h6 = (this.f56307c & 64) == 64 ? this.f56301E.h() : null;
                                X x10 = (X) c0109f.g(X.f56144h, c0113j);
                                this.f56301E = x10;
                                if (h6 != null) {
                                    h6.j(x10);
                                    this.f56301E = h6.f();
                                }
                                this.f56307c |= 64;
                                z5 = z10;
                                c2 = c2;
                            case 248:
                                int i31 = (c2 == true ? 1 : 0) & 4194304;
                                c2 = c2;
                                if (i31 != 4194304) {
                                    this.f56302F = new ArrayList();
                                    c2 = (c2 == true ? 1 : 0) | 0;
                                }
                                this.f56302F.add(Integer.valueOf(c0109f.f()));
                                z5 = z10;
                                c2 = c2;
                            case 250:
                                int d14 = c0109f.d(c0109f.k());
                                int i32 = (c2 == true ? 1 : 0) & 4194304;
                                c2 = c2;
                                if (i32 != 4194304) {
                                    c2 = c2;
                                    if (c0109f.b() > 0) {
                                        this.f56302F = new ArrayList();
                                        c2 = (c2 == true ? 1 : 0) | 0;
                                    }
                                }
                                while (c0109f.b() > 0) {
                                    this.f56302F.add(Integer.valueOf(c0109f.f()));
                                }
                                c0109f.c(d14);
                                z5 = z10;
                                c2 = c2;
                            case 258:
                                try {
                                    C4994m g8 = (this.f56307c & 128) == 128 ? this.f56303G.g() : null;
                                    e0 e0Var = (e0) c0109f.g(e0.f56247f, c0113j);
                                    this.f56303G = e0Var;
                                    if (g8 != null) {
                                        g8.k(e0Var);
                                        this.f56303G = g8.g();
                                    }
                                    this.f56307c |= 128;
                                    z5 = z10;
                                    c2 = c2;
                                } catch (C0122t e10) {
                                    e = e10;
                                    e.f944a = this;
                                    throw e;
                                } catch (IOException e11) {
                                    e = e11;
                                    C0122t c0122t = new C0122t(e.getMessage());
                                    c0122t.f944a = this;
                                    throw c0122t;
                                } catch (Throwable th2) {
                                    th = th2;
                                    if (((c2 == true ? 1 : 0) & 32) == 32) {
                                        this.f56313i = Collections.unmodifiableList(this.f56313i);
                                    }
                                    if (((c2 == true ? 1 : 0) & 8) == 8) {
                                        this.f56311g = Collections.unmodifiableList(this.f56311g);
                                    }
                                    if (((c2 == true ? 1 : 0) & 16) == 16) {
                                        this.f56312h = Collections.unmodifiableList(this.f56312h);
                                    }
                                    if (((c2 == true ? 1 : 0) & 64) == 64) {
                                        this.f56315k = Collections.unmodifiableList(this.f56315k);
                                    }
                                    if (((c2 == true ? 1 : 0) & 512) == 512) {
                                        this.f56318p = Collections.unmodifiableList(this.f56318p);
                                    }
                                    if (((c2 == true ? 1 : 0) & 1024) == 1024) {
                                        this.f56319q = Collections.unmodifiableList(this.f56319q);
                                    }
                                    if (((c2 == true ? 1 : 0) & 2048) == 2048) {
                                        this.f56320r = Collections.unmodifiableList(this.f56320r);
                                    }
                                    if (((c2 == true ? 1 : 0) & 4096) == 4096) {
                                        this.f56321s = Collections.unmodifiableList(this.f56321s);
                                    }
                                    if (((c2 == true ? 1 : 0) & JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE) == 8192) {
                                        this.f56322t = Collections.unmodifiableList(this.f56322t);
                                    }
                                    if (((c2 == true ? 1 : 0) & 16384) == 16384) {
                                        this.u = Collections.unmodifiableList(this.u);
                                    }
                                    if (((c2 == true ? 1 : 0) & 128) == 128) {
                                        this.m = Collections.unmodifiableList(this.m);
                                    }
                                    if (((c2 == true ? 1 : 0) & 256) == 256) {
                                        this.n = Collections.unmodifiableList(this.n);
                                    }
                                    if (((c2 == true ? 1 : 0) & 262144) == 262144) {
                                        this.f56327z = Collections.unmodifiableList(this.f56327z);
                                    }
                                    if (((c2 == true ? 1 : 0) & 524288) == 524288) {
                                        this.f56298B = Collections.unmodifiableList(this.f56298B);
                                    }
                                    if (((c2 == true ? 1 : 0) & 1048576) == 1048576) {
                                        this.f56299C = Collections.unmodifiableList(this.f56299C);
                                    }
                                    if (((c2 == true ? 1 : 0) & 4194304) == 4194304) {
                                        this.f56302F = Collections.unmodifiableList(this.f56302F);
                                    }
                                    try {
                                        t9.k();
                                    } catch (IOException unused) {
                                    } catch (Throwable th3) {
                                        this.f56306b = y6.c();
                                        throw th3;
                                    }
                                    this.f56306b = y6.c();
                                    k();
                                    throw th;
                                }
                            default:
                                if (l(c0109f, t9, c0113j, n)) {
                                    z5 = z10;
                                    c2 = c2;
                                }
                                z6 = z10;
                                z5 = z10;
                                c2 = c2;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                    }
                } catch (C0122t e12) {
                    e = e12;
                } catch (IOException e13) {
                    e = e13;
                }
            } else {
                if (((c2 == true ? 1 : 0) & 32) == 32) {
                    this.f56313i = Collections.unmodifiableList(this.f56313i);
                }
                if (((c2 == true ? 1 : 0) & 8) == 8) {
                    this.f56311g = Collections.unmodifiableList(this.f56311g);
                }
                if (((c2 == true ? 1 : 0) & 16) == 16) {
                    this.f56312h = Collections.unmodifiableList(this.f56312h);
                }
                if (((c2 == true ? 1 : 0) & 64) == 64) {
                    this.f56315k = Collections.unmodifiableList(this.f56315k);
                }
                if (((c2 == true ? 1 : 0) & 512) == 512) {
                    this.f56318p = Collections.unmodifiableList(this.f56318p);
                }
                if (((c2 == true ? 1 : 0) & 1024) == 1024) {
                    this.f56319q = Collections.unmodifiableList(this.f56319q);
                }
                if (((c2 == true ? 1 : 0) & 2048) == 2048) {
                    this.f56320r = Collections.unmodifiableList(this.f56320r);
                }
                if (((c2 == true ? 1 : 0) & 4096) == 4096) {
                    this.f56321s = Collections.unmodifiableList(this.f56321s);
                }
                if (((c2 == true ? 1 : 0) & JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE) == 8192) {
                    this.f56322t = Collections.unmodifiableList(this.f56322t);
                }
                if (((c2 == true ? 1 : 0) & 16384) == 16384) {
                    this.u = Collections.unmodifiableList(this.u);
                }
                if (((c2 == true ? 1 : 0) & 128) == 128) {
                    this.m = Collections.unmodifiableList(this.m);
                }
                if (((c2 == true ? 1 : 0) & 256) == 256) {
                    this.n = Collections.unmodifiableList(this.n);
                }
                if (((c2 == true ? 1 : 0) & 262144) == 262144) {
                    this.f56327z = Collections.unmodifiableList(this.f56327z);
                }
                if (((c2 == true ? 1 : 0) & 524288) == 524288) {
                    this.f56298B = Collections.unmodifiableList(this.f56298B);
                }
                if (((c2 == true ? 1 : 0) & 1048576) == 1048576) {
                    this.f56299C = Collections.unmodifiableList(this.f56299C);
                }
                if (((c2 == true ? 1 : 0) & 4194304) == 4194304) {
                    this.f56302F = Collections.unmodifiableList(this.f56302F);
                }
                try {
                    t9.k();
                } catch (IOException unused2) {
                } catch (Throwable th5) {
                    this.f56306b = y6.c();
                    throw th5;
                }
                this.f56306b = y6.c();
                k();
                return;
            }
        }
    }
}
