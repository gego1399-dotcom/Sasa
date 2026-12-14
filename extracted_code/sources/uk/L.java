package uk;

import Ak.AbstractC0108e;
import Ak.AbstractC0115l;
import Ak.AbstractC0120q;
import Ak.C0107d;
import Ak.C0109f;
import Ak.C0111h;
import Ak.C0122t;
import Ak.C0123u;
import java.io.IOException;

/* loaded from: classes4.dex */
public final class L extends AbstractC0120q {

    /* renamed from: e, reason: collision with root package name */
    public static final L f56043e;

    /* renamed from: f, reason: collision with root package name */
    public static final C4982a f56044f = new C4982a(15);

    /* renamed from: a, reason: collision with root package name */
    public final AbstractC0108e f56045a;

    /* renamed from: b, reason: collision with root package name */
    public Ak.v f56046b;

    /* renamed from: c, reason: collision with root package name */
    public byte f56047c;

    /* renamed from: d, reason: collision with root package name */
    public int f56048d;

    static {
        L l10 = new L();
        f56043e = l10;
        l10.f56046b = C0123u.f945b;
    }

    public L() {
        this.f56047c = (byte) -1;
        this.f56048d = -1;
        this.f56045a = AbstractC0108e.f909a;
    }

    @Override // Ak.AbstractC0105b
    public final int a() {
        int i10 = this.f56048d;
        if (i10 != -1) {
            return i10;
        }
        int i11 = 0;
        for (int i12 = 0; i12 < this.f56046b.size(); i12++) {
            AbstractC0108e T7 = this.f56046b.T(i12);
            i11 += T7.size() + C0111h.h(T7.size());
        }
        int size = this.f56045a.size() + this.f56046b.size() + i11;
        this.f56048d = size;
        return size;
    }

    @Override // Ak.AbstractC0105b
    public final AbstractC0115l b() {
        C4994m c4994m = new C4994m(3);
        c4994m.f56343d = C0123u.f945b;
        return c4994m;
    }

    @Override // Ak.AbstractC0105b
    public final AbstractC0115l c() {
        C4994m c4994m = new C4994m(3);
        c4994m.f56343d = C0123u.f945b;
        c4994m.j(this);
        return c4994m;
    }

    @Override // Ak.AbstractC0105b
    public final void d(C0111h c0111h) {
        a();
        for (int i10 = 0; i10 < this.f56046b.size(); i10++) {
            AbstractC0108e T7 = this.f56046b.T(i10);
            c0111h.N(1, 2);
            c0111h.L(T7.size());
            c0111h.H(T7);
        }
        c0111h.H(this.f56045a);
    }

    @Override // Ak.y
    public final boolean isInitialized() {
        if (this.f56047c == 1) {
            return true;
        }
        this.f56047c = (byte) 1;
        return true;
    }

    public L(C0109f c0109f) {
        this.f56047c = (byte) -1;
        this.f56048d = -1;
        this.f56046b = C0123u.f945b;
        C0107d c0107d = new C0107d();
        C0111h t9 = C0111h.t(c0107d, 1);
        boolean z5 = false;
        boolean z6 = false;
        while (!z5) {
            try {
                try {
                    int n = c0109f.n();
                    if (n != 0) {
                        if (n != 10) {
                            if (!c0109f.q(n, t9)) {
                            }
                        } else {
                            Ak.x e10 = c0109f.e();
                            if (!z6) {
                                this.f56046b = new C0123u();
                                z6 = true;
                            }
                            this.f56046b.m(e10);
                        }
                    }
                    z5 = true;
                } catch (Throwable th2) {
                    if (z6) {
                        this.f56046b = this.f56046b.g();
                    }
                    try {
                        t9.k();
                    } catch (IOException unused) {
                    } catch (Throwable th3) {
                        this.f56045a = c0107d.c();
                        throw th3;
                    }
                    this.f56045a = c0107d.c();
                    throw th2;
                }
            } catch (C0122t e11) {
                e11.f944a = this;
                throw e11;
            } catch (IOException e12) {
                C0122t c0122t = new C0122t(e12.getMessage());
                c0122t.f944a = this;
                throw c0122t;
            }
        }
        if (z6) {
            this.f56046b = this.f56046b.g();
        }
        try {
            t9.k();
        } catch (IOException unused2) {
        } catch (Throwable th4) {
            this.f56045a = c0107d.c();
            throw th4;
        }
        this.f56045a = c0107d.c();
    }

    public L(C4994m c4994m) {
        this.f56047c = (byte) -1;
        this.f56048d = -1;
        this.f56045a = c4994m.f931a;
    }
}
