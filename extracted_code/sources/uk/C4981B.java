package uk;

import Ak.AbstractC0105b;
import Ak.AbstractC0115l;
import Ak.AbstractC0116m;
import Ak.AbstractC0120q;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: uk.B, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C4981B extends AbstractC0116m {

    /* renamed from: d, reason: collision with root package name */
    public int f55956d;

    /* renamed from: e, reason: collision with root package name */
    public List f55957e;

    /* renamed from: f, reason: collision with root package name */
    public List f55958f;

    /* renamed from: g, reason: collision with root package name */
    public List f55959g;

    /* renamed from: h, reason: collision with root package name */
    public X f55960h;

    /* renamed from: i, reason: collision with root package name */
    public e0 f55961i;

    public static C4981B f() {
        C4981B c4981b = new C4981B();
        List list = Collections.EMPTY_LIST;
        c4981b.f55957e = list;
        c4981b.f55958f = list;
        c4981b.f55959g = list;
        c4981b.f55960h = X.f56143g;
        c4981b.f55961i = e0.f56246e;
        return c4981b;
    }

    @Override // Ak.AbstractC0115l
    public final AbstractC0105b a() {
        C e10 = e();
        if (e10.isInitialized()) {
            return e10;
        }
        throw new Ak.K();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x001b  */
    @Override // Ak.AbstractC0115l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final Ak.AbstractC0115l b(Ak.C0109f r3, Ak.C0113j r4) {
        /*
            r2 = this;
            r0 = 0
            uk.a r1 = uk.C.f55963l     // Catch: java.lang.Throwable -> Lf Ak.C0122t -> L11
            r1.getClass()     // Catch: java.lang.Throwable -> Lf Ak.C0122t -> L11
            uk.C r1 = new uk.C     // Catch: java.lang.Throwable -> Lf Ak.C0122t -> L11
            r1.<init>(r3, r4)     // Catch: java.lang.Throwable -> Lf Ak.C0122t -> L11
            r2.g(r1)
            return r2
        Lf:
            r3 = move-exception
            goto L19
        L11:
            r3 = move-exception
            Ak.b r4 = r3.f944a     // Catch: java.lang.Throwable -> Lf
            uk.C r4 = (uk.C) r4     // Catch: java.lang.Throwable -> Lf
            throw r3     // Catch: java.lang.Throwable -> L17
        L17:
            r3 = move-exception
            r0 = r4
        L19:
            if (r0 == 0) goto L1e
            r2.g(r0)
        L1e:
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: uk.C4981B.b(Ak.f, Ak.j):Ak.l");
    }

    @Override // Ak.AbstractC0115l
    public final /* bridge */ /* synthetic */ AbstractC0115l c(AbstractC0120q abstractC0120q) {
        g((C) abstractC0120q);
        return this;
    }

    public final Object clone() {
        C4981B f6 = f();
        f6.g(e());
        return f6;
    }

    public final C e() {
        C c2 = new C(this);
        int i10 = this.f55956d;
        if ((i10 & 1) == 1) {
            this.f55957e = Collections.unmodifiableList(this.f55957e);
            this.f55956d &= -2;
        }
        c2.f55966d = this.f55957e;
        if ((this.f55956d & 2) == 2) {
            this.f55958f = Collections.unmodifiableList(this.f55958f);
            this.f55956d &= -3;
        }
        c2.f55967e = this.f55958f;
        if ((this.f55956d & 4) == 4) {
            this.f55959g = Collections.unmodifiableList(this.f55959g);
            this.f55956d &= -5;
        }
        c2.f55968f = this.f55959g;
        int i11 = (i10 & 8) != 8 ? 0 : 1;
        c2.f55969g = this.f55960h;
        if ((i10 & 16) == 16) {
            i11 |= 2;
        }
        c2.f55970h = this.f55961i;
        c2.f55965c = i11;
        return c2;
    }

    public final void g(C c2) {
        e0 e0Var;
        X x10;
        if (c2 == C.f55962k) {
            return;
        }
        if (!c2.f55966d.isEmpty()) {
            if (this.f55957e.isEmpty()) {
                this.f55957e = c2.f55966d;
                this.f55956d &= -2;
            } else {
                if ((this.f55956d & 1) != 1) {
                    this.f55957e = new ArrayList(this.f55957e);
                    this.f55956d |= 1;
                }
                this.f55957e.addAll(c2.f55966d);
            }
        }
        if (!c2.f55967e.isEmpty()) {
            if (this.f55958f.isEmpty()) {
                this.f55958f = c2.f55967e;
                this.f55956d &= -3;
            } else {
                if ((this.f55956d & 2) != 2) {
                    this.f55958f = new ArrayList(this.f55958f);
                    this.f55956d |= 2;
                }
                this.f55958f.addAll(c2.f55967e);
            }
        }
        if (!c2.f55968f.isEmpty()) {
            if (this.f55959g.isEmpty()) {
                this.f55959g = c2.f55968f;
                this.f55956d &= -5;
            } else {
                if ((this.f55956d & 4) != 4) {
                    this.f55959g = new ArrayList(this.f55959g);
                    this.f55956d |= 4;
                }
                this.f55959g.addAll(c2.f55968f);
            }
        }
        if ((c2.f55965c & 1) == 1) {
            X x11 = c2.f55969g;
            if ((this.f55956d & 8) != 8 || (x10 = this.f55960h) == X.f56143g) {
                this.f55960h = x11;
            } else {
                C4987f g8 = X.g(x10);
                g8.j(x11);
                this.f55960h = g8.f();
            }
            this.f55956d |= 8;
        }
        if ((c2.f55965c & 2) == 2) {
            e0 e0Var2 = c2.f55970h;
            if ((this.f55956d & 16) != 16 || (e0Var = this.f55961i) == e0.f56246e) {
                this.f55961i = e0Var2;
            } else {
                C4994m c4994m = new C4994m(2);
                c4994m.f56343d = Collections.EMPTY_LIST;
                c4994m.k(e0Var);
                c4994m.k(e0Var2);
                this.f55961i = c4994m.g();
            }
            this.f55956d |= 16;
        }
        d(c2);
        this.f931a = this.f931a.n(c2.f55964b);
    }
}
