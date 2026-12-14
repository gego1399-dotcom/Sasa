package uk;

import Ak.AbstractC0105b;
import Ak.AbstractC0115l;
import Ak.AbstractC0120q;
import Ak.C0123u;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: uk.m, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C4994m extends AbstractC0115l implements Ak.y {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f56341b;

    /* renamed from: c, reason: collision with root package name */
    public int f56342c;

    /* renamed from: d, reason: collision with root package name */
    public List f56343d;

    public /* synthetic */ C4994m(int i10) {
        this.f56341b = i10;
    }

    @Override // Ak.AbstractC0115l
    public final AbstractC0105b a() {
        switch (this.f56341b) {
            case 0:
                C4995n d7 = d();
                if (d7.isInitialized()) {
                    return d7;
                }
                throw new Ak.K();
            case 1:
                K e10 = e();
                if (e10.isInitialized()) {
                    return e10;
                }
                throw new Ak.K();
            case 2:
                e0 g8 = g();
                g8.isInitialized();
                return g8;
            default:
                L f6 = f();
                f6.isInitialized();
                return f6;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0020  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x007d  */
    @Override // Ak.AbstractC0115l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final Ak.AbstractC0115l b(Ak.C0109f r3, Ak.C0113j r4) {
        /*
            r2 = this;
            int r0 = r2.f56341b
            switch(r0) {
                case 0: goto L62;
                case 1: goto L43;
                case 2: goto L24;
                default: goto L5;
            }
        L5:
            r4 = 0
            uk.a r0 = uk.L.f56044f     // Catch: java.lang.Throwable -> L14 Ak.C0122t -> L16
            r0.getClass()     // Catch: java.lang.Throwable -> L14 Ak.C0122t -> L16
            uk.L r0 = new uk.L     // Catch: java.lang.Throwable -> L14 Ak.C0122t -> L16
            r0.<init>(r3)     // Catch: java.lang.Throwable -> L14 Ak.C0122t -> L16
            r2.j(r0)
            return r2
        L14:
            r3 = move-exception
            goto L1e
        L16:
            r3 = move-exception
            Ak.b r0 = r3.f944a     // Catch: java.lang.Throwable -> L14
            uk.L r0 = (uk.L) r0     // Catch: java.lang.Throwable -> L14
            throw r3     // Catch: java.lang.Throwable -> L1c
        L1c:
            r3 = move-exception
            r4 = r0
        L1e:
            if (r4 == 0) goto L23
            r2.j(r4)
        L23:
            throw r3
        L24:
            r0 = 0
            uk.a r1 = uk.e0.f56247f     // Catch: java.lang.Throwable -> L33 Ak.C0122t -> L35
            r1.getClass()     // Catch: java.lang.Throwable -> L33 Ak.C0122t -> L35
            uk.e0 r1 = new uk.e0     // Catch: java.lang.Throwable -> L33 Ak.C0122t -> L35
            r1.<init>(r3, r4)     // Catch: java.lang.Throwable -> L33 Ak.C0122t -> L35
            r2.k(r1)
            return r2
        L33:
            r3 = move-exception
            goto L3d
        L35:
            r3 = move-exception
            Ak.b r4 = r3.f944a     // Catch: java.lang.Throwable -> L33
            uk.e0 r4 = (uk.e0) r4     // Catch: java.lang.Throwable -> L33
            throw r3     // Catch: java.lang.Throwable -> L3b
        L3b:
            r3 = move-exception
            r0 = r4
        L3d:
            if (r0 == 0) goto L42
            r2.k(r0)
        L42:
            throw r3
        L43:
            r0 = 0
            uk.a r1 = uk.K.f56038f     // Catch: java.lang.Throwable -> L52 Ak.C0122t -> L54
            r1.getClass()     // Catch: java.lang.Throwable -> L52 Ak.C0122t -> L54
            uk.K r1 = new uk.K     // Catch: java.lang.Throwable -> L52 Ak.C0122t -> L54
            r1.<init>(r3, r4)     // Catch: java.lang.Throwable -> L52 Ak.C0122t -> L54
            r2.i(r1)
            return r2
        L52:
            r3 = move-exception
            goto L5c
        L54:
            r3 = move-exception
            Ak.b r4 = r3.f944a     // Catch: java.lang.Throwable -> L52
            uk.K r4 = (uk.K) r4     // Catch: java.lang.Throwable -> L52
            throw r3     // Catch: java.lang.Throwable -> L5a
        L5a:
            r3 = move-exception
            r0 = r4
        L5c:
            if (r0 == 0) goto L61
            r2.i(r0)
        L61:
            throw r3
        L62:
            r0 = 0
            uk.a r1 = uk.C4995n.f56345f     // Catch: java.lang.Throwable -> L71 Ak.C0122t -> L73
            r1.getClass()     // Catch: java.lang.Throwable -> L71 Ak.C0122t -> L73
            uk.n r1 = new uk.n     // Catch: java.lang.Throwable -> L71 Ak.C0122t -> L73
            r1.<init>(r3, r4)     // Catch: java.lang.Throwable -> L71 Ak.C0122t -> L73
            r2.h(r1)
            return r2
        L71:
            r3 = move-exception
            goto L7b
        L73:
            r3 = move-exception
            Ak.b r4 = r3.f944a     // Catch: java.lang.Throwable -> L71
            uk.n r4 = (uk.C4995n) r4     // Catch: java.lang.Throwable -> L71
            throw r3     // Catch: java.lang.Throwable -> L79
        L79:
            r3 = move-exception
            r0 = r4
        L7b:
            if (r0 == 0) goto L80
            r2.h(r0)
        L80:
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: uk.C4994m.b(Ak.f, Ak.j):Ak.l");
    }

    @Override // Ak.AbstractC0115l
    public final /* bridge */ /* synthetic */ AbstractC0115l c(AbstractC0120q abstractC0120q) {
        switch (this.f56341b) {
            case 0:
                h((C4995n) abstractC0120q);
                break;
            case 1:
                i((K) abstractC0120q);
                break;
            case 2:
                k((e0) abstractC0120q);
                break;
            default:
                j((L) abstractC0120q);
                break;
        }
        return this;
    }

    public final Object clone() {
        switch (this.f56341b) {
            case 0:
                C4994m c4994m = new C4994m(0);
                c4994m.f56343d = Collections.EMPTY_LIST;
                c4994m.h(d());
                return c4994m;
            case 1:
                C4994m c4994m2 = new C4994m(1);
                c4994m2.f56343d = Collections.EMPTY_LIST;
                c4994m2.i(e());
                return c4994m2;
            case 2:
                C4994m c4994m3 = new C4994m(2);
                c4994m3.f56343d = Collections.EMPTY_LIST;
                c4994m3.k(g());
                return c4994m3;
            default:
                C4994m c4994m4 = new C4994m(3);
                c4994m4.f56343d = C0123u.f945b;
                c4994m4.j(f());
                return c4994m4;
        }
    }

    public C4995n d() {
        C4995n c4995n = new C4995n(this);
        if ((this.f56342c & 1) == 1) {
            this.f56343d = Collections.unmodifiableList(this.f56343d);
            this.f56342c &= -2;
        }
        c4995n.f56347b = this.f56343d;
        return c4995n;
    }

    public K e() {
        K k10 = new K(this);
        if ((this.f56342c & 1) == 1) {
            this.f56343d = Collections.unmodifiableList(this.f56343d);
            this.f56342c &= -2;
        }
        k10.f56040b = this.f56343d;
        return k10;
    }

    public L f() {
        L l10 = new L(this);
        if ((this.f56342c & 1) == 1) {
            this.f56343d = ((Ak.v) this.f56343d).g();
            this.f56342c &= -2;
        }
        l10.f56046b = (Ak.v) this.f56343d;
        return l10;
    }

    public e0 g() {
        e0 e0Var = new e0(this);
        if ((this.f56342c & 1) == 1) {
            this.f56343d = Collections.unmodifiableList(this.f56343d);
            this.f56342c &= -2;
        }
        e0Var.f56249b = this.f56343d;
        return e0Var;
    }

    public void h(C4995n c4995n) {
        if (c4995n == C4995n.f56344e) {
            return;
        }
        if (!c4995n.f56347b.isEmpty()) {
            if (this.f56343d.isEmpty()) {
                this.f56343d = c4995n.f56347b;
                this.f56342c &= -2;
            } else {
                if ((this.f56342c & 1) != 1) {
                    this.f56343d = new ArrayList(this.f56343d);
                    this.f56342c |= 1;
                }
                this.f56343d.addAll(c4995n.f56347b);
            }
        }
        this.f931a = this.f931a.n(c4995n.f56346a);
    }

    public void i(K k10) {
        if (k10 == K.f56037e) {
            return;
        }
        if (!k10.f56040b.isEmpty()) {
            if (this.f56343d.isEmpty()) {
                this.f56343d = k10.f56040b;
                this.f56342c &= -2;
            } else {
                if ((this.f56342c & 1) != 1) {
                    this.f56343d = new ArrayList(this.f56343d);
                    this.f56342c |= 1;
                }
                this.f56343d.addAll(k10.f56040b);
            }
        }
        this.f931a = this.f931a.n(k10.f56039a);
    }

    public void j(L l10) {
        if (l10 == L.f56043e) {
            return;
        }
        if (!l10.f56046b.isEmpty()) {
            if (((Ak.v) this.f56343d).isEmpty()) {
                this.f56343d = l10.f56046b;
                this.f56342c &= -2;
            } else {
                if ((this.f56342c & 1) != 1) {
                    this.f56343d = new C0123u((Ak.v) this.f56343d);
                    this.f56342c |= 1;
                }
                ((Ak.v) this.f56343d).addAll(l10.f56046b);
            }
        }
        this.f931a = this.f931a.n(l10.f56045a);
    }

    public void k(e0 e0Var) {
        if (e0Var == e0.f56246e) {
            return;
        }
        if (!e0Var.f56249b.isEmpty()) {
            if (this.f56343d.isEmpty()) {
                this.f56343d = e0Var.f56249b;
                this.f56342c &= -2;
            } else {
                if ((this.f56342c & 1) != 1) {
                    this.f56343d = new ArrayList(this.f56343d);
                    this.f56342c |= 1;
                }
                this.f56343d.addAll(e0Var.f56249b);
            }
        }
        this.f931a = this.f931a.n(e0Var.f56248a);
    }
}
