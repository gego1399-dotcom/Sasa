package uk;

import Ak.AbstractC0105b;
import Ak.AbstractC0108e;
import Ak.AbstractC0115l;
import Ak.AbstractC0120q;
import Ak.C0107d;
import Ak.C0109f;
import Ak.C0111h;
import Ak.C0113j;
import Ak.C0122t;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import com.oppwa.mobile.connect.BuildConfig;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: uk.d, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C4985d extends AbstractC0120q {

    /* renamed from: p, reason: collision with root package name */
    public static final C4985d f56211p;

    /* renamed from: q, reason: collision with root package name */
    public static final C4982a f56212q = new C4982a(2);

    /* renamed from: a, reason: collision with root package name */
    public final AbstractC0108e f56213a;

    /* renamed from: b, reason: collision with root package name */
    public int f56214b;

    /* renamed from: c, reason: collision with root package name */
    public EnumC4984c f56215c;

    /* renamed from: d, reason: collision with root package name */
    public long f56216d;

    /* renamed from: e, reason: collision with root package name */
    public float f56217e;

    /* renamed from: f, reason: collision with root package name */
    public double f56218f;

    /* renamed from: g, reason: collision with root package name */
    public int f56219g;

    /* renamed from: h, reason: collision with root package name */
    public int f56220h;

    /* renamed from: i, reason: collision with root package name */
    public int f56221i;

    /* renamed from: j, reason: collision with root package name */
    public C4988g f56222j;

    /* renamed from: k, reason: collision with root package name */
    public List f56223k;

    /* renamed from: l, reason: collision with root package name */
    public int f56224l;
    public int m;
    public byte n;

    /* renamed from: o, reason: collision with root package name */
    public int f56225o;

    static {
        C4985d c4985d = new C4985d();
        f56211p = c4985d;
        c4985d.g();
    }

    public C4985d() {
        this.n = (byte) -1;
        this.f56225o = -1;
        this.f56213a = AbstractC0108e.f909a;
    }

    @Override // Ak.AbstractC0105b
    public final int a() {
        int i10 = this.f56225o;
        if (i10 != -1) {
            return i10;
        }
        int c2 = (this.f56214b & 1) == 1 ? C0111h.c(1, this.f56215c.f56205a) : 0;
        if ((this.f56214b & 2) == 2) {
            long j10 = this.f56216d;
            c2 += C0111h.i((j10 >> 63) ^ (j10 << 1)) + C0111h.j(2);
        }
        if ((this.f56214b & 4) == 4) {
            c2 += C0111h.j(3) + 4;
        }
        if ((this.f56214b & 8) == 8) {
            c2 += C0111h.j(4) + 8;
        }
        if ((this.f56214b & 16) == 16) {
            c2 += C0111h.d(5, this.f56219g);
        }
        if ((this.f56214b & 32) == 32) {
            c2 += C0111h.d(6, this.f56220h);
        }
        if ((this.f56214b & 64) == 64) {
            c2 += C0111h.d(7, this.f56221i);
        }
        if ((this.f56214b & 128) == 128) {
            c2 += C0111h.f(8, this.f56222j);
        }
        for (int i11 = 0; i11 < this.f56223k.size(); i11++) {
            c2 += C0111h.f(9, (AbstractC0105b) this.f56223k.get(i11));
        }
        if ((this.f56214b & 512) == 512) {
            c2 += C0111h.d(10, this.m);
        }
        if ((this.f56214b & 256) == 256) {
            c2 += C0111h.d(11, this.f56224l);
        }
        int size = this.f56213a.size() + c2;
        this.f56225o = size;
        return size;
    }

    @Override // Ak.AbstractC0105b
    public final AbstractC0115l b() {
        return C4983b.e();
    }

    @Override // Ak.AbstractC0105b
    public final AbstractC0115l c() {
        C4983b e10 = C4983b.e();
        e10.f(this);
        return e10;
    }

    @Override // Ak.AbstractC0105b
    public final void d(C0111h c0111h) {
        a();
        if ((this.f56214b & 1) == 1) {
            c0111h.B(1, this.f56215c.f56205a);
        }
        if ((this.f56214b & 2) == 2) {
            long j10 = this.f56216d;
            c0111h.N(2, 0);
            c0111h.M((j10 >> 63) ^ (j10 << 1));
        }
        if ((this.f56214b & 4) == 4) {
            float f6 = this.f56217e;
            c0111h.N(3, 5);
            c0111h.J(Float.floatToRawIntBits(f6));
        }
        if ((this.f56214b & 8) == 8) {
            double d7 = this.f56218f;
            c0111h.N(4, 1);
            c0111h.K(Double.doubleToRawLongBits(d7));
        }
        if ((this.f56214b & 16) == 16) {
            c0111h.C(5, this.f56219g);
        }
        if ((this.f56214b & 32) == 32) {
            c0111h.C(6, this.f56220h);
        }
        if ((this.f56214b & 64) == 64) {
            c0111h.C(7, this.f56221i);
        }
        if ((this.f56214b & 128) == 128) {
            c0111h.E(8, this.f56222j);
        }
        for (int i10 = 0; i10 < this.f56223k.size(); i10++) {
            c0111h.E(9, (AbstractC0105b) this.f56223k.get(i10));
        }
        if ((this.f56214b & 512) == 512) {
            c0111h.C(10, this.m);
        }
        if ((this.f56214b & 256) == 256) {
            c0111h.C(11, this.f56224l);
        }
        c0111h.H(this.f56213a);
    }

    public final void g() {
        this.f56215c = EnumC4984c.BYTE;
        this.f56216d = 0L;
        this.f56217e = BitmapDescriptorFactory.HUE_RED;
        this.f56218f = 0.0d;
        this.f56219g = 0;
        this.f56220h = 0;
        this.f56221i = 0;
        this.f56222j = C4988g.f56258g;
        this.f56223k = Collections.EMPTY_LIST;
        this.f56224l = 0;
        this.m = 0;
    }

    @Override // Ak.y
    public final boolean isInitialized() {
        byte b7 = this.n;
        if (b7 == 1) {
            return true;
        }
        if (b7 == 0) {
            return false;
        }
        if ((this.f56214b & 128) == 128 && !this.f56222j.isInitialized()) {
            this.n = (byte) 0;
            return false;
        }
        for (int i10 = 0; i10 < this.f56223k.size(); i10++) {
            if (!((C4985d) this.f56223k.get(i10)).isInitialized()) {
                this.n = (byte) 0;
                return false;
            }
        }
        this.n = (byte) 1;
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [boolean] */
    public C4985d(C0109f c0109f, C0113j c0113j) {
        C4987f c4987f;
        this.n = (byte) -1;
        this.f56225o = -1;
        g();
        C0107d c0107d = new C0107d();
        C0111h t9 = C0111h.t(c0107d, 1);
        boolean z5 = false;
        char c2 = 0;
        while (true) {
            ?? r5 = 256;
            if (!z5) {
                try {
                    try {
                        int n = c0109f.n();
                        switch (n) {
                            case 0:
                                z5 = true;
                            case 8:
                                int k10 = c0109f.k();
                                EnumC4984c a2 = EnumC4984c.a(k10);
                                if (a2 == null) {
                                    t9.L(n);
                                    t9.L(k10);
                                } else {
                                    this.f56214b |= 1;
                                    this.f56215c = a2;
                                }
                            case 16:
                                this.f56214b |= 2;
                                long l10 = c0109f.l();
                                this.f56216d = (-(l10 & 1)) ^ (l10 >>> 1);
                            case AvailableCode.HMS_IS_SPOOF /* 29 */:
                                this.f56214b |= 4;
                                this.f56217e = Float.intBitsToFloat(c0109f.i());
                            case BuildConfig.TARGET_SDK_VERSION /* 33 */:
                                this.f56214b |= 8;
                                this.f56218f = Double.longBitsToDouble(c0109f.j());
                            case 40:
                                this.f56214b |= 16;
                                this.f56219g = c0109f.k();
                            case 48:
                                this.f56214b |= 32;
                                this.f56220h = c0109f.k();
                            case 56:
                                this.f56214b |= 64;
                                this.f56221i = c0109f.k();
                            case 66:
                                if ((this.f56214b & 128) == 128) {
                                    C4988g c4988g = this.f56222j;
                                    c4988g.getClass();
                                    c4987f = new C4987f(0);
                                    c4987f.f56254d = Collections.EMPTY_LIST;
                                    c4987f.i(c4988g);
                                } else {
                                    c4987f = null;
                                }
                                C4988g c4988g2 = (C4988g) c0109f.g(C4988g.f56259h, c0113j);
                                this.f56222j = c4988g2;
                                if (c4987f != null) {
                                    c4987f.i(c4988g2);
                                    this.f56222j = c4987f.e();
                                }
                                this.f56214b |= 128;
                            case 74:
                                if ((c2 & 256) != 256) {
                                    this.f56223k = new ArrayList();
                                    c2 = 256;
                                }
                                this.f56223k.add(c0109f.g(f56212q, c0113j));
                            case 80:
                                this.f56214b |= 512;
                                this.m = c0109f.k();
                            case 88:
                                this.f56214b |= 256;
                                this.f56224l = c0109f.k();
                            default:
                                r5 = c0109f.q(n, t9);
                                if (r5 == 0) {
                                    z5 = true;
                                }
                        }
                    } catch (Throwable th2) {
                        if ((c2 & 256) == r5) {
                            this.f56223k = Collections.unmodifiableList(this.f56223k);
                        }
                        try {
                            t9.k();
                        } catch (IOException unused) {
                        } catch (Throwable th3) {
                            this.f56213a = c0107d.c();
                            throw th3;
                        }
                        this.f56213a = c0107d.c();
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
            } else {
                if ((c2 & 256) == 256) {
                    this.f56223k = Collections.unmodifiableList(this.f56223k);
                }
                try {
                    t9.k();
                } catch (IOException unused2) {
                } catch (Throwable th4) {
                    this.f56213a = c0107d.c();
                    throw th4;
                }
                this.f56213a = c0107d.c();
                return;
            }
        }
    }

    public C4985d(C4983b c4983b) {
        this.n = (byte) -1;
        this.f56225o = -1;
        this.f56213a = c4983b.f931a;
    }
}
