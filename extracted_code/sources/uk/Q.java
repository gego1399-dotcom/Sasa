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
import com.oppwa.mobile.connect.BuildConfig;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.mp4parser.boxes.microsoft.XtraBox;

/* loaded from: classes4.dex */
public final class Q extends AbstractC0117n {

    /* renamed from: t, reason: collision with root package name */
    public static final Q f56081t;
    public static final C4982a u = new C4982a(16);

    /* renamed from: b, reason: collision with root package name */
    public final AbstractC0108e f56082b;

    /* renamed from: c, reason: collision with root package name */
    public int f56083c;

    /* renamed from: d, reason: collision with root package name */
    public List f56084d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f56085e;

    /* renamed from: f, reason: collision with root package name */
    public int f56086f;

    /* renamed from: g, reason: collision with root package name */
    public Q f56087g;

    /* renamed from: h, reason: collision with root package name */
    public int f56088h;

    /* renamed from: i, reason: collision with root package name */
    public int f56089i;

    /* renamed from: j, reason: collision with root package name */
    public int f56090j;

    /* renamed from: k, reason: collision with root package name */
    public int f56091k;

    /* renamed from: l, reason: collision with root package name */
    public int f56092l;
    public Q m;
    public int n;

    /* renamed from: o, reason: collision with root package name */
    public Q f56093o;

    /* renamed from: p, reason: collision with root package name */
    public int f56094p;

    /* renamed from: q, reason: collision with root package name */
    public int f56095q;

    /* renamed from: r, reason: collision with root package name */
    public byte f56096r;

    /* renamed from: s, reason: collision with root package name */
    public int f56097s;

    static {
        Q q5 = new Q();
        f56081t = q5;
        q5.o();
    }

    public Q(P p10) {
        super(p10);
        this.f56096r = (byte) -1;
        this.f56097s = -1;
        this.f56082b = p10.f931a;
    }

    public static P p(Q q5) {
        P f6 = P.f();
        f6.g(q5);
        return f6;
    }

    @Override // Ak.AbstractC0105b
    public final int a() {
        int i10 = this.f56097s;
        if (i10 != -1) {
            return i10;
        }
        int d7 = (this.f56083c & 4096) == 4096 ? C0111h.d(1, this.f56095q) : 0;
        for (int i11 = 0; i11 < this.f56084d.size(); i11++) {
            d7 += C0111h.f(2, (AbstractC0105b) this.f56084d.get(i11));
        }
        if ((this.f56083c & 1) == 1) {
            d7 += C0111h.j(3) + 1;
        }
        if ((this.f56083c & 2) == 2) {
            d7 += C0111h.d(4, this.f56086f);
        }
        if ((this.f56083c & 4) == 4) {
            d7 += C0111h.f(5, this.f56087g);
        }
        if ((this.f56083c & 16) == 16) {
            d7 += C0111h.d(6, this.f56089i);
        }
        if ((this.f56083c & 32) == 32) {
            d7 += C0111h.d(7, this.f56090j);
        }
        if ((this.f56083c & 8) == 8) {
            d7 += C0111h.d(8, this.f56088h);
        }
        if ((this.f56083c & 64) == 64) {
            d7 += C0111h.d(9, this.f56091k);
        }
        if ((this.f56083c & 256) == 256) {
            d7 += C0111h.f(10, this.m);
        }
        if ((this.f56083c & 512) == 512) {
            d7 += C0111h.d(11, this.n);
        }
        if ((this.f56083c & 128) == 128) {
            d7 += C0111h.d(12, this.f56092l);
        }
        if ((this.f56083c & 1024) == 1024) {
            d7 += C0111h.f(13, this.f56093o);
        }
        if ((this.f56083c & 2048) == 2048) {
            d7 += C0111h.d(14, this.f56094p);
        }
        int size = this.f56082b.size() + h() + d7;
        this.f56097s = size;
        return size;
    }

    @Override // Ak.AbstractC0105b
    public final AbstractC0115l b() {
        return P.f();
    }

    @Override // Ak.AbstractC0105b
    public final void d(C0111h c0111h) {
        a();
        Y.i iVar = new Y.i(this);
        if ((this.f56083c & 4096) == 4096) {
            c0111h.C(1, this.f56095q);
        }
        for (int i10 = 0; i10 < this.f56084d.size(); i10++) {
            c0111h.E(2, (AbstractC0105b) this.f56084d.get(i10));
        }
        if ((this.f56083c & 1) == 1) {
            boolean z5 = this.f56085e;
            c0111h.N(3, 0);
            c0111h.G(z5 ? 1 : 0);
        }
        if ((this.f56083c & 2) == 2) {
            c0111h.C(4, this.f56086f);
        }
        if ((this.f56083c & 4) == 4) {
            c0111h.E(5, this.f56087g);
        }
        if ((this.f56083c & 16) == 16) {
            c0111h.C(6, this.f56089i);
        }
        if ((this.f56083c & 32) == 32) {
            c0111h.C(7, this.f56090j);
        }
        if ((this.f56083c & 8) == 8) {
            c0111h.C(8, this.f56088h);
        }
        if ((this.f56083c & 64) == 64) {
            c0111h.C(9, this.f56091k);
        }
        if ((this.f56083c & 256) == 256) {
            c0111h.E(10, this.m);
        }
        if ((this.f56083c & 512) == 512) {
            c0111h.C(11, this.n);
        }
        if ((this.f56083c & 128) == 128) {
            c0111h.C(12, this.f56092l);
        }
        if ((this.f56083c & 1024) == 1024) {
            c0111h.E(13, this.f56093o);
        }
        if ((this.f56083c & 2048) == 2048) {
            c0111h.C(14, this.f56094p);
        }
        iVar.X0(200, c0111h);
        c0111h.H(this.f56082b);
    }

    @Override // Ak.y
    public final AbstractC0105b getDefaultInstanceForType() {
        return f56081t;
    }

    @Override // Ak.y
    public final boolean isInitialized() {
        byte b7 = this.f56096r;
        if (b7 == 1) {
            return true;
        }
        if (b7 == 0) {
            return false;
        }
        for (int i10 = 0; i10 < this.f56084d.size(); i10++) {
            if (!((O) this.f56084d.get(i10)).isInitialized()) {
                this.f56096r = (byte) 0;
                return false;
            }
        }
        if ((this.f56083c & 4) == 4 && !this.f56087g.isInitialized()) {
            this.f56096r = (byte) 0;
            return false;
        }
        if ((this.f56083c & 256) == 256 && !this.m.isInitialized()) {
            this.f56096r = (byte) 0;
            return false;
        }
        if ((this.f56083c & 1024) == 1024 && !this.f56093o.isInitialized()) {
            this.f56096r = (byte) 0;
            return false;
        }
        if (g()) {
            this.f56096r = (byte) 1;
            return true;
        }
        this.f56096r = (byte) 0;
        return false;
    }

    public final boolean n() {
        return (this.f56083c & 16) == 16;
    }

    public final void o() {
        this.f56084d = Collections.EMPTY_LIST;
        this.f56085e = false;
        this.f56086f = 0;
        Q q5 = f56081t;
        this.f56087g = q5;
        this.f56088h = 0;
        this.f56089i = 0;
        this.f56090j = 0;
        this.f56091k = 0;
        this.f56092l = 0;
        this.m = q5;
        this.n = 0;
        this.f56093o = q5;
        this.f56094p = 0;
        this.f56095q = 0;
    }

    @Override // Ak.AbstractC0105b
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public final P c() {
        return p(this);
    }

    public Q() {
        this.f56096r = (byte) -1;
        this.f56097s = -1;
        this.f56082b = AbstractC0108e.f909a;
    }

    public Q(C0109f c0109f, C0113j c0113j) {
        this.f56096r = (byte) -1;
        this.f56097s = -1;
        o();
        C0107d c0107d = new C0107d();
        C0111h t9 = C0111h.t(c0107d, 1);
        boolean z5 = false;
        boolean z6 = false;
        while (!z5) {
            try {
                try {
                    int n = c0109f.n();
                    C4982a c4982a = u;
                    P p10 = null;
                    switch (n) {
                        case 0:
                            break;
                        case 8:
                            this.f56083c |= 4096;
                            this.f56095q = c0109f.k();
                            continue;
                        case 18:
                            if (!z6) {
                                this.f56084d = new ArrayList();
                                z6 = true;
                            }
                            this.f56084d.add(c0109f.g(O.f56060i, c0113j));
                            continue;
                        case BuildConfig.MIN_SDK_VERSION /* 24 */:
                            this.f56083c |= 1;
                            this.f56085e = c0109f.l() != 0;
                            continue;
                        case MaterialButton.ICON_GRAVITY_TEXT_TOP /* 32 */:
                            this.f56083c |= 2;
                            this.f56086f = c0109f.k();
                            continue;
                        case 42:
                            if ((this.f56083c & 4) == 4) {
                                Q q5 = this.f56087g;
                                q5.getClass();
                                p10 = p(q5);
                            }
                            Q q10 = (Q) c0109f.g(c4982a, c0113j);
                            this.f56087g = q10;
                            if (p10 != null) {
                                p10.g(q10);
                                this.f56087g = p10.e();
                            }
                            this.f56083c |= 4;
                            continue;
                        case 48:
                            this.f56083c |= 16;
                            this.f56089i = c0109f.k();
                            continue;
                        case 56:
                            this.f56083c |= 32;
                            this.f56090j = c0109f.k();
                            continue;
                        case 64:
                            this.f56083c |= 8;
                            this.f56088h = c0109f.k();
                            continue;
                        case XtraBox.MP4_XTRA_BT_GUID /* 72 */:
                            this.f56083c |= 64;
                            this.f56091k = c0109f.k();
                            continue;
                        case 82:
                            if ((this.f56083c & 256) == 256) {
                                Q q11 = this.m;
                                q11.getClass();
                                p10 = p(q11);
                            }
                            Q q12 = (Q) c0109f.g(c4982a, c0113j);
                            this.m = q12;
                            if (p10 != null) {
                                p10.g(q12);
                                this.m = p10.e();
                            }
                            this.f56083c |= 256;
                            continue;
                        case 88:
                            this.f56083c |= 512;
                            this.n = c0109f.k();
                            continue;
                        case 96:
                            this.f56083c |= 128;
                            this.f56092l = c0109f.k();
                            continue;
                        case 106:
                            if ((this.f56083c & 1024) == 1024) {
                                Q q13 = this.f56093o;
                                q13.getClass();
                                p10 = p(q13);
                            }
                            Q q14 = (Q) c0109f.g(c4982a, c0113j);
                            this.f56093o = q14;
                            if (p10 != null) {
                                p10.g(q14);
                                this.f56093o = p10.e();
                            }
                            this.f56083c |= 1024;
                            continue;
                        case 112:
                            this.f56083c |= 2048;
                            this.f56094p = c0109f.k();
                            continue;
                        default:
                            if (!l(c0109f, t9, c0113j, n)) {
                                break;
                            } else {
                                break;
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
                if (z6) {
                    this.f56084d = Collections.unmodifiableList(this.f56084d);
                }
                try {
                    t9.k();
                } catch (IOException unused) {
                } catch (Throwable th3) {
                    this.f56082b = c0107d.c();
                    throw th3;
                }
                this.f56082b = c0107d.c();
                k();
                throw th2;
            }
        }
        if (z6) {
            this.f56084d = Collections.unmodifiableList(this.f56084d);
        }
        try {
            t9.k();
        } catch (IOException unused2) {
        } catch (Throwable th4) {
            this.f56082b = c0107d.c();
            throw th4;
        }
        this.f56082b = c0107d.c();
        k();
    }
}
