package uk;

import Ak.AbstractC0108e;
import Ak.AbstractC0115l;
import Ak.AbstractC0120q;
import Ak.C0107d;
import Ak.C0109f;
import Ak.C0111h;
import Ak.C0122t;
import java.io.IOException;

/* loaded from: classes4.dex */
public final class J extends AbstractC0120q {

    /* renamed from: h, reason: collision with root package name */
    public static final J f56028h;

    /* renamed from: i, reason: collision with root package name */
    public static final C4982a f56029i = new C4982a(14);

    /* renamed from: a, reason: collision with root package name */
    public final AbstractC0108e f56030a;

    /* renamed from: b, reason: collision with root package name */
    public int f56031b;

    /* renamed from: c, reason: collision with root package name */
    public int f56032c;

    /* renamed from: d, reason: collision with root package name */
    public int f56033d;

    /* renamed from: e, reason: collision with root package name */
    public I f56034e;

    /* renamed from: f, reason: collision with root package name */
    public byte f56035f;

    /* renamed from: g, reason: collision with root package name */
    public int f56036g;

    static {
        J j10 = new J();
        f56028h = j10;
        j10.f56032c = -1;
        j10.f56033d = 0;
        j10.f56034e = I.PACKAGE;
    }

    public J() {
        this.f56035f = (byte) -1;
        this.f56036g = -1;
        this.f56030a = AbstractC0108e.f909a;
    }

    @Override // Ak.AbstractC0105b
    public final int a() {
        int i10 = this.f56036g;
        if (i10 != -1) {
            return i10;
        }
        int d7 = (this.f56031b & 1) == 1 ? C0111h.d(1, this.f56032c) : 0;
        if ((this.f56031b & 2) == 2) {
            d7 += C0111h.d(2, this.f56033d);
        }
        if ((this.f56031b & 4) == 4) {
            d7 += C0111h.c(3, this.f56034e.f56027a);
        }
        int size = this.f56030a.size() + d7;
        this.f56036g = size;
        return size;
    }

    @Override // Ak.AbstractC0105b
    public final AbstractC0115l b() {
        return H.e();
    }

    @Override // Ak.AbstractC0105b
    public final AbstractC0115l c() {
        H e10 = H.e();
        e10.f(this);
        return e10;
    }

    @Override // Ak.AbstractC0105b
    public final void d(C0111h c0111h) {
        a();
        if ((this.f56031b & 1) == 1) {
            c0111h.C(1, this.f56032c);
        }
        if ((this.f56031b & 2) == 2) {
            c0111h.C(2, this.f56033d);
        }
        if ((this.f56031b & 4) == 4) {
            c0111h.B(3, this.f56034e.f56027a);
        }
        c0111h.H(this.f56030a);
    }

    @Override // Ak.y
    public final boolean isInitialized() {
        byte b7 = this.f56035f;
        if (b7 == 1) {
            return true;
        }
        if (b7 == 0) {
            return false;
        }
        if ((this.f56031b & 2) == 2) {
            this.f56035f = (byte) 1;
            return true;
        }
        this.f56035f = (byte) 0;
        return false;
    }

    public J(C0109f c0109f) {
        I i10;
        this.f56035f = (byte) -1;
        this.f56036g = -1;
        this.f56032c = -1;
        boolean z5 = false;
        this.f56033d = 0;
        I i11 = I.PACKAGE;
        this.f56034e = i11;
        C0107d c0107d = new C0107d();
        C0111h t9 = C0111h.t(c0107d, 1);
        while (!z5) {
            try {
                try {
                    int n = c0109f.n();
                    if (n != 0) {
                        if (n == 8) {
                            this.f56031b |= 1;
                            this.f56032c = c0109f.k();
                        } else if (n == 16) {
                            this.f56031b |= 2;
                            this.f56033d = c0109f.k();
                        } else if (n != 24) {
                            if (!c0109f.q(n, t9)) {
                            }
                        } else {
                            int k10 = c0109f.k();
                            if (k10 == 0) {
                                i10 = I.CLASS;
                            } else if (k10 != 1) {
                                i10 = k10 != 2 ? null : I.LOCAL;
                            } else {
                                i10 = i11;
                            }
                            if (i10 == null) {
                                t9.L(n);
                                t9.L(k10);
                            } else {
                                this.f56031b |= 4;
                                this.f56034e = i10;
                            }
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
                try {
                    t9.k();
                } catch (IOException unused) {
                } catch (Throwable th3) {
                    this.f56030a = c0107d.c();
                    throw th3;
                }
                this.f56030a = c0107d.c();
                throw th2;
            }
        }
        try {
            t9.k();
        } catch (IOException unused2) {
        } catch (Throwable th4) {
            this.f56030a = c0107d.c();
            throw th4;
        }
        this.f56030a = c0107d.c();
    }

    public J(H h6) {
        this.f56035f = (byte) -1;
        this.f56036g = -1;
        this.f56030a = h6.f931a;
    }
}
