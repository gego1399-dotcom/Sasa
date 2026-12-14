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
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: uk.g, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C4988g extends AbstractC0120q {

    /* renamed from: g, reason: collision with root package name */
    public static final C4988g f56258g;

    /* renamed from: h, reason: collision with root package name */
    public static final C4982a f56259h = new C4982a(0);

    /* renamed from: a, reason: collision with root package name */
    public final AbstractC0108e f56260a;

    /* renamed from: b, reason: collision with root package name */
    public int f56261b;

    /* renamed from: c, reason: collision with root package name */
    public int f56262c;

    /* renamed from: d, reason: collision with root package name */
    public List f56263d;

    /* renamed from: e, reason: collision with root package name */
    public byte f56264e;

    /* renamed from: f, reason: collision with root package name */
    public int f56265f;

    static {
        C4988g c4988g = new C4988g();
        f56258g = c4988g;
        c4988g.f56262c = 0;
        c4988g.f56263d = Collections.EMPTY_LIST;
    }

    public C4988g() {
        this.f56264e = (byte) -1;
        this.f56265f = -1;
        this.f56260a = AbstractC0108e.f909a;
    }

    @Override // Ak.AbstractC0105b
    public final int a() {
        int i10 = this.f56265f;
        if (i10 != -1) {
            return i10;
        }
        int d7 = (this.f56261b & 1) == 1 ? C0111h.d(1, this.f56262c) : 0;
        for (int i11 = 0; i11 < this.f56263d.size(); i11++) {
            d7 += C0111h.f(2, (AbstractC0105b) this.f56263d.get(i11));
        }
        int size = this.f56260a.size() + d7;
        this.f56265f = size;
        return size;
    }

    @Override // Ak.AbstractC0105b
    public final AbstractC0115l b() {
        C4987f c4987f = new C4987f(0);
        c4987f.f56254d = Collections.EMPTY_LIST;
        return c4987f;
    }

    @Override // Ak.AbstractC0105b
    public final AbstractC0115l c() {
        C4987f c4987f = new C4987f(0);
        c4987f.f56254d = Collections.EMPTY_LIST;
        c4987f.i(this);
        return c4987f;
    }

    @Override // Ak.AbstractC0105b
    public final void d(C0111h c0111h) {
        a();
        if ((this.f56261b & 1) == 1) {
            c0111h.C(1, this.f56262c);
        }
        for (int i10 = 0; i10 < this.f56263d.size(); i10++) {
            c0111h.E(2, (AbstractC0105b) this.f56263d.get(i10));
        }
        c0111h.H(this.f56260a);
    }

    @Override // Ak.y
    public final boolean isInitialized() {
        byte b7 = this.f56264e;
        if (b7 == 1) {
            return true;
        }
        if (b7 == 0) {
            return false;
        }
        if ((this.f56261b & 1) != 1) {
            this.f56264e = (byte) 0;
            return false;
        }
        for (int i10 = 0; i10 < this.f56263d.size(); i10++) {
            if (!((C4986e) this.f56263d.get(i10)).isInitialized()) {
                this.f56264e = (byte) 0;
                return false;
            }
        }
        this.f56264e = (byte) 1;
        return true;
    }

    public C4988g(C0109f c0109f, C0113j c0113j) {
        this.f56264e = (byte) -1;
        this.f56265f = -1;
        boolean z5 = false;
        this.f56262c = 0;
        this.f56263d = Collections.EMPTY_LIST;
        C0107d c0107d = new C0107d();
        C0111h t9 = C0111h.t(c0107d, 1);
        char c2 = 0;
        while (!z5) {
            try {
                try {
                    try {
                        int n = c0109f.n();
                        if (n != 0) {
                            if (n == 8) {
                                this.f56261b |= 1;
                                this.f56262c = c0109f.k();
                            } else if (n != 18) {
                                if (!c0109f.q(n, t9)) {
                                }
                            } else {
                                if ((c2 & 2) != 2) {
                                    this.f56263d = new ArrayList();
                                    c2 = 2;
                                }
                                this.f56263d.add(c0109f.g(C4986e.f56239h, c0113j));
                            }
                        }
                        z5 = true;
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
                if ((c2 & 2) == 2) {
                    this.f56263d = Collections.unmodifiableList(this.f56263d);
                }
                try {
                    t9.k();
                } catch (IOException unused) {
                } catch (Throwable th3) {
                    this.f56260a = c0107d.c();
                    throw th3;
                }
                this.f56260a = c0107d.c();
                throw th2;
            }
        }
        if ((c2 & 2) == 2) {
            this.f56263d = Collections.unmodifiableList(this.f56263d);
        }
        try {
            t9.k();
        } catch (IOException unused2) {
        } catch (Throwable th4) {
            this.f56260a = c0107d.c();
            throw th4;
        }
        this.f56260a = c0107d.c();
    }

    public C4988g(C4987f c4987f) {
        this.f56264e = (byte) -1;
        this.f56265f = -1;
        this.f56260a = c4987f.f931a;
    }
}
