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

/* loaded from: classes4.dex */
public final class e0 extends AbstractC0120q {

    /* renamed from: e, reason: collision with root package name */
    public static final e0 f56246e;

    /* renamed from: f, reason: collision with root package name */
    public static final C4982a f56247f = new C4982a(23);

    /* renamed from: a, reason: collision with root package name */
    public final AbstractC0108e f56248a;

    /* renamed from: b, reason: collision with root package name */
    public List f56249b;

    /* renamed from: c, reason: collision with root package name */
    public byte f56250c;

    /* renamed from: d, reason: collision with root package name */
    public int f56251d;

    static {
        e0 e0Var = new e0();
        f56246e = e0Var;
        e0Var.f56249b = Collections.EMPTY_LIST;
    }

    public e0() {
        this.f56250c = (byte) -1;
        this.f56251d = -1;
        this.f56248a = AbstractC0108e.f909a;
    }

    @Override // Ak.AbstractC0105b
    public final int a() {
        int i10 = this.f56251d;
        if (i10 != -1) {
            return i10;
        }
        int i11 = 0;
        for (int i12 = 0; i12 < this.f56249b.size(); i12++) {
            i11 += C0111h.f(1, (AbstractC0105b) this.f56249b.get(i12));
        }
        int size = this.f56248a.size() + i11;
        this.f56251d = size;
        return size;
    }

    @Override // Ak.AbstractC0105b
    public final AbstractC0115l b() {
        C4994m c4994m = new C4994m(2);
        c4994m.f56343d = Collections.EMPTY_LIST;
        return c4994m;
    }

    @Override // Ak.AbstractC0105b
    public final AbstractC0115l c() {
        C4994m c4994m = new C4994m(2);
        c4994m.f56343d = Collections.EMPTY_LIST;
        c4994m.k(this);
        return c4994m;
    }

    @Override // Ak.AbstractC0105b
    public final void d(C0111h c0111h) {
        a();
        for (int i10 = 0; i10 < this.f56249b.size(); i10++) {
            c0111h.E(1, (AbstractC0105b) this.f56249b.get(i10));
        }
        c0111h.H(this.f56248a);
    }

    public final C4994m g() {
        C4994m c4994m = new C4994m(2);
        c4994m.f56343d = Collections.EMPTY_LIST;
        c4994m.k(this);
        return c4994m;
    }

    @Override // Ak.y
    public final boolean isInitialized() {
        if (this.f56250c == 1) {
            return true;
        }
        this.f56250c = (byte) 1;
        return true;
    }

    public e0(C0109f c0109f, C0113j c0113j) {
        this.f56250c = (byte) -1;
        this.f56251d = -1;
        this.f56249b = Collections.EMPTY_LIST;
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
                            if (!z6) {
                                this.f56249b = new ArrayList();
                                z6 = true;
                            }
                            this.f56249b.add(c0109f.g(d0.f56227l, c0113j));
                        }
                    }
                    z5 = true;
                } catch (Throwable th2) {
                    if (z6) {
                        this.f56249b = Collections.unmodifiableList(this.f56249b);
                    }
                    try {
                        t9.k();
                    } catch (IOException unused) {
                    } catch (Throwable th3) {
                        this.f56248a = c0107d.c();
                        throw th3;
                    }
                    this.f56248a = c0107d.c();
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
        }
        if (z6) {
            this.f56249b = Collections.unmodifiableList(this.f56249b);
        }
        try {
            t9.k();
        } catch (IOException unused2) {
        } catch (Throwable th4) {
            this.f56248a = c0107d.c();
            throw th4;
        }
        this.f56248a = c0107d.c();
    }

    public e0(C4994m c4994m) {
        this.f56250c = (byte) -1;
        this.f56251d = -1;
        this.f56248a = c4994m.f931a;
    }
}
