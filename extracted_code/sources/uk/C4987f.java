package uk;

import Ak.AbstractC0105b;
import Ak.AbstractC0115l;
import Ak.AbstractC0120q;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: uk.f, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C4987f extends AbstractC0115l implements Ak.y {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f56252b;

    /* renamed from: c, reason: collision with root package name */
    public int f56253c;

    /* renamed from: d, reason: collision with root package name */
    public Object f56254d;

    /* renamed from: e, reason: collision with root package name */
    public int f56255e;

    public /* synthetic */ C4987f(int i10) {
        this.f56252b = i10;
    }

    public static C4987f g() {
        C4987f c4987f = new C4987f(1);
        c4987f.f56254d = Collections.EMPTY_LIST;
        c4987f.f56255e = -1;
        return c4987f;
    }

    @Override // Ak.AbstractC0115l
    public final AbstractC0105b a() {
        switch (this.f56252b) {
            case 0:
                C4988g e10 = e();
                if (e10.isInitialized()) {
                    return e10;
                }
                throw new Ak.K();
            case 1:
                X f6 = f();
                if (f6.isInitialized()) {
                    return f6;
                }
                throw new Ak.K();
            default:
                C4986e d7 = d();
                if (d7.isInitialized()) {
                    return d7;
                }
                throw new Ak.K();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0020  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x005c  */
    @Override // Ak.AbstractC0115l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final Ak.AbstractC0115l b(Ak.C0109f r3, Ak.C0113j r4) {
        /*
            r2 = this;
            int r0 = r2.f56252b
            switch(r0) {
                case 0: goto L43;
                case 1: goto L24;
                default: goto L5;
            }
        L5:
            r0 = 0
            uk.a r1 = uk.C4986e.f56239h     // Catch: java.lang.Throwable -> L14 Ak.C0122t -> L16
            r1.getClass()     // Catch: java.lang.Throwable -> L14 Ak.C0122t -> L16
            uk.e r1 = new uk.e     // Catch: java.lang.Throwable -> L14 Ak.C0122t -> L16
            r1.<init>(r3, r4)     // Catch: java.lang.Throwable -> L14 Ak.C0122t -> L16
            r2.h(r1)
            return r2
        L14:
            r3 = move-exception
            goto L1e
        L16:
            r3 = move-exception
            Ak.b r4 = r3.f944a     // Catch: java.lang.Throwable -> L14
            uk.e r4 = (uk.C4986e) r4     // Catch: java.lang.Throwable -> L14
            throw r3     // Catch: java.lang.Throwable -> L1c
        L1c:
            r3 = move-exception
            r0 = r4
        L1e:
            if (r0 == 0) goto L23
            r2.h(r0)
        L23:
            throw r3
        L24:
            r0 = 0
            uk.a r1 = uk.X.f56144h     // Catch: java.lang.Throwable -> L33 Ak.C0122t -> L35
            r1.getClass()     // Catch: java.lang.Throwable -> L33 Ak.C0122t -> L35
            uk.X r1 = new uk.X     // Catch: java.lang.Throwable -> L33 Ak.C0122t -> L35
            r1.<init>(r3, r4)     // Catch: java.lang.Throwable -> L33 Ak.C0122t -> L35
            r2.j(r1)
            return r2
        L33:
            r3 = move-exception
            goto L3d
        L35:
            r3 = move-exception
            Ak.b r4 = r3.f944a     // Catch: java.lang.Throwable -> L33
            uk.X r4 = (uk.X) r4     // Catch: java.lang.Throwable -> L33
            throw r3     // Catch: java.lang.Throwable -> L3b
        L3b:
            r3 = move-exception
            r0 = r4
        L3d:
            if (r0 == 0) goto L42
            r2.j(r0)
        L42:
            throw r3
        L43:
            r0 = 0
            uk.a r1 = uk.C4988g.f56259h     // Catch: java.lang.Throwable -> L50 Ak.C0122t -> L52
            java.lang.Object r3 = r1.a(r3, r4)     // Catch: java.lang.Throwable -> L50 Ak.C0122t -> L52
            uk.g r3 = (uk.C4988g) r3     // Catch: java.lang.Throwable -> L50 Ak.C0122t -> L52
            r2.i(r3)
            return r2
        L50:
            r3 = move-exception
            goto L5a
        L52:
            r3 = move-exception
            Ak.b r4 = r3.f944a     // Catch: java.lang.Throwable -> L50
            uk.g r4 = (uk.C4988g) r4     // Catch: java.lang.Throwable -> L50
            throw r3     // Catch: java.lang.Throwable -> L58
        L58:
            r3 = move-exception
            r0 = r4
        L5a:
            if (r0 == 0) goto L5f
            r2.i(r0)
        L5f:
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: uk.C4987f.b(Ak.f, Ak.j):Ak.l");
    }

    @Override // Ak.AbstractC0115l
    public final /* bridge */ /* synthetic */ AbstractC0115l c(AbstractC0120q abstractC0120q) {
        switch (this.f56252b) {
            case 0:
                i((C4988g) abstractC0120q);
                break;
            case 1:
                j((X) abstractC0120q);
                break;
            default:
                h((C4986e) abstractC0120q);
                break;
        }
        return this;
    }

    public final Object clone() {
        switch (this.f56252b) {
            case 0:
                C4987f c4987f = new C4987f(0);
                c4987f.f56254d = Collections.EMPTY_LIST;
                c4987f.i(e());
                return c4987f;
            case 1:
                C4987f g8 = g();
                g8.j(f());
                return g8;
            default:
                C4987f c4987f2 = new C4987f(2);
                c4987f2.f56254d = C4985d.f56211p;
                c4987f2.h(d());
                return c4987f2;
        }
    }

    public C4986e d() {
        C4986e c4986e = new C4986e(this);
        int i10 = this.f56253c;
        int i11 = (i10 & 1) != 1 ? 0 : 1;
        c4986e.f56242c = this.f56255e;
        if ((i10 & 2) == 2) {
            i11 |= 2;
        }
        c4986e.f56243d = (C4985d) this.f56254d;
        c4986e.f56241b = i11;
        return c4986e;
    }

    public C4988g e() {
        C4988g c4988g = new C4988g(this);
        int i10 = this.f56253c;
        int i11 = (i10 & 1) != 1 ? 0 : 1;
        c4988g.f56262c = this.f56255e;
        if ((i10 & 2) == 2) {
            this.f56254d = Collections.unmodifiableList((List) this.f56254d);
            this.f56253c &= -3;
        }
        c4988g.f56263d = (List) this.f56254d;
        c4988g.f56261b = i11;
        return c4988g;
    }

    public X f() {
        X x10 = new X(this);
        int i10 = this.f56253c;
        if ((i10 & 1) == 1) {
            this.f56254d = Collections.unmodifiableList((List) this.f56254d);
            this.f56253c &= -2;
        }
        x10.f56147c = (List) this.f56254d;
        int i11 = (i10 & 2) != 2 ? 0 : 1;
        x10.f56148d = this.f56255e;
        x10.f56146b = i11;
        return x10;
    }

    public void h(C4986e c4986e) {
        C4985d c4985d;
        if (c4986e == C4986e.f56238g) {
            return;
        }
        int i10 = c4986e.f56241b;
        if ((i10 & 1) == 1) {
            int i11 = c4986e.f56242c;
            this.f56253c = 1 | this.f56253c;
            this.f56255e = i11;
        }
        if ((i10 & 2) == 2) {
            C4985d c4985d2 = c4986e.f56243d;
            if ((this.f56253c & 2) != 2 || (c4985d = (C4985d) this.f56254d) == C4985d.f56211p) {
                this.f56254d = c4985d2;
            } else {
                C4983b e10 = C4983b.e();
                e10.f(c4985d);
                e10.f(c4985d2);
                this.f56254d = e10.d();
            }
            this.f56253c |= 2;
        }
        this.f931a = this.f931a.n(c4986e.f56240a);
    }

    public void i(C4988g c4988g) {
        if (c4988g == C4988g.f56258g) {
            return;
        }
        if ((c4988g.f56261b & 1) == 1) {
            int i10 = c4988g.f56262c;
            this.f56253c = 1 | this.f56253c;
            this.f56255e = i10;
        }
        if (!c4988g.f56263d.isEmpty()) {
            if (((List) this.f56254d).isEmpty()) {
                this.f56254d = c4988g.f56263d;
                this.f56253c &= -3;
            } else {
                if ((this.f56253c & 2) != 2) {
                    this.f56254d = new ArrayList((List) this.f56254d);
                    this.f56253c |= 2;
                }
                ((List) this.f56254d).addAll(c4988g.f56263d);
            }
        }
        this.f931a = this.f931a.n(c4988g.f56260a);
    }

    public void j(X x10) {
        if (x10 == X.f56143g) {
            return;
        }
        if (!x10.f56147c.isEmpty()) {
            if (((List) this.f56254d).isEmpty()) {
                this.f56254d = x10.f56147c;
                this.f56253c &= -2;
            } else {
                if ((this.f56253c & 1) != 1) {
                    this.f56254d = new ArrayList((List) this.f56254d);
                    this.f56253c |= 1;
                }
                ((List) this.f56254d).addAll(x10.f56147c);
            }
        }
        if ((x10.f56146b & 1) == 1) {
            int i10 = x10.f56148d;
            this.f56253c |= 2;
            this.f56255e = i10;
        }
        this.f931a = this.f931a.n(x10.f56145a);
    }
}
