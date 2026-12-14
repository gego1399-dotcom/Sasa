package uk;

import Ak.AbstractC0108e;
import Ak.AbstractC0115l;
import Ak.AbstractC0120q;
import Ak.C0107d;
import Ak.C0109f;
import Ak.C0111h;
import Ak.C0113j;
import Ak.C0122t;
import java.io.IOException;

/* renamed from: uk.e, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C4986e extends AbstractC0120q {

    /* renamed from: g, reason: collision with root package name */
    public static final C4986e f56238g;

    /* renamed from: h, reason: collision with root package name */
    public static final C4982a f56239h = new C4982a(1);

    /* renamed from: a, reason: collision with root package name */
    public final AbstractC0108e f56240a;

    /* renamed from: b, reason: collision with root package name */
    public int f56241b;

    /* renamed from: c, reason: collision with root package name */
    public int f56242c;

    /* renamed from: d, reason: collision with root package name */
    public C4985d f56243d;

    /* renamed from: e, reason: collision with root package name */
    public byte f56244e;

    /* renamed from: f, reason: collision with root package name */
    public int f56245f;

    static {
        C4986e c4986e = new C4986e();
        f56238g = c4986e;
        c4986e.f56242c = 0;
        c4986e.f56243d = C4985d.f56211p;
    }

    public C4986e() {
        this.f56244e = (byte) -1;
        this.f56245f = -1;
        this.f56240a = AbstractC0108e.f909a;
    }

    @Override // Ak.AbstractC0105b
    public final int a() {
        int i10 = this.f56245f;
        if (i10 != -1) {
            return i10;
        }
        int d7 = (this.f56241b & 1) == 1 ? C0111h.d(1, this.f56242c) : 0;
        if ((this.f56241b & 2) == 2) {
            d7 += C0111h.f(2, this.f56243d);
        }
        int size = this.f56240a.size() + d7;
        this.f56245f = size;
        return size;
    }

    @Override // Ak.AbstractC0105b
    public final AbstractC0115l b() {
        C4987f c4987f = new C4987f(2);
        c4987f.f56254d = C4985d.f56211p;
        return c4987f;
    }

    @Override // Ak.AbstractC0105b
    public final AbstractC0115l c() {
        C4987f c4987f = new C4987f(2);
        c4987f.f56254d = C4985d.f56211p;
        c4987f.h(this);
        return c4987f;
    }

    @Override // Ak.AbstractC0105b
    public final void d(C0111h c0111h) {
        a();
        if ((this.f56241b & 1) == 1) {
            c0111h.C(1, this.f56242c);
        }
        if ((this.f56241b & 2) == 2) {
            c0111h.E(2, this.f56243d);
        }
        c0111h.H(this.f56240a);
    }

    @Override // Ak.y
    public final boolean isInitialized() {
        byte b7 = this.f56244e;
        if (b7 == 1) {
            return true;
        }
        if (b7 == 0) {
            return false;
        }
        int i10 = this.f56241b;
        if ((i10 & 1) != 1) {
            this.f56244e = (byte) 0;
            return false;
        }
        if ((i10 & 2) != 2) {
            this.f56244e = (byte) 0;
            return false;
        }
        if (this.f56243d.isInitialized()) {
            this.f56244e = (byte) 1;
            return true;
        }
        this.f56244e = (byte) 0;
        return false;
    }

    public C4986e(C0109f c0109f, C0113j c0113j) {
        C4983b c4983b;
        this.f56244e = (byte) -1;
        this.f56245f = -1;
        boolean z5 = false;
        this.f56242c = 0;
        this.f56243d = C4985d.f56211p;
        C0107d c0107d = new C0107d();
        C0111h t9 = C0111h.t(c0107d, 1);
        while (!z5) {
            try {
                try {
                    try {
                        int n = c0109f.n();
                        if (n != 0) {
                            if (n == 8) {
                                this.f56241b |= 1;
                                this.f56242c = c0109f.k();
                            } else if (n != 18) {
                                if (!c0109f.q(n, t9)) {
                                }
                            } else {
                                if ((this.f56241b & 2) == 2) {
                                    C4985d c4985d = this.f56243d;
                                    c4985d.getClass();
                                    c4983b = C4983b.e();
                                    c4983b.f(c4985d);
                                } else {
                                    c4983b = null;
                                }
                                C4985d c4985d2 = (C4985d) c0109f.g(C4985d.f56212q, c0113j);
                                this.f56243d = c4985d2;
                                if (c4983b != null) {
                                    c4983b.f(c4985d2);
                                    this.f56243d = c4983b.d();
                                }
                                this.f56241b |= 2;
                            }
                        }
                        z5 = true;
                    } catch (C0122t e10) {
                        e10.f944a = this;
                        throw e10;
                    }
                } catch (IOException e11) {
                    C0122t c0122t = new C0122t(e11.getMessage());
                    c0122t.f944a = this;
                    throw c0122t;
                }
            } catch (Throwable th2) {
                try {
                    t9.k();
                } catch (IOException unused) {
                } catch (Throwable th3) {
                    this.f56240a = c0107d.c();
                    throw th3;
                }
                this.f56240a = c0107d.c();
                throw th2;
            }
        }
        try {
            t9.k();
        } catch (IOException unused2) {
        } catch (Throwable th4) {
            this.f56240a = c0107d.c();
            throw th4;
        }
        this.f56240a = c0107d.c();
    }

    public C4986e(C4987f c4987f) {
        this.f56244e = (byte) -1;
        this.f56245f = -1;
        this.f56240a = c4987f.f931a;
    }
}
