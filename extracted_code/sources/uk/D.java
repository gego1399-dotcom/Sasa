package uk;

import Ak.AbstractC0105b;
import Ak.AbstractC0115l;
import Ak.AbstractC0116m;
import Ak.AbstractC0120q;
import Ak.C0123u;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes4.dex */
public final class D extends AbstractC0116m {

    /* renamed from: d, reason: collision with root package name */
    public int f55973d;

    /* renamed from: e, reason: collision with root package name */
    public L f55974e;

    /* renamed from: f, reason: collision with root package name */
    public K f55975f;

    /* renamed from: g, reason: collision with root package name */
    public C f55976g;

    /* renamed from: h, reason: collision with root package name */
    public List f55977h;

    public static D f() {
        D d7 = new D();
        d7.f55974e = L.f56043e;
        d7.f55975f = K.f56037e;
        d7.f55976g = C.f55962k;
        d7.f55977h = Collections.EMPTY_LIST;
        return d7;
    }

    @Override // Ak.AbstractC0115l
    public final AbstractC0105b a() {
        E e10 = e();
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
            uk.a r1 = uk.E.f55979k     // Catch: java.lang.Throwable -> Lf Ak.C0122t -> L11
            r1.getClass()     // Catch: java.lang.Throwable -> Lf Ak.C0122t -> L11
            uk.E r1 = new uk.E     // Catch: java.lang.Throwable -> Lf Ak.C0122t -> L11
            r1.<init>(r3, r4)     // Catch: java.lang.Throwable -> Lf Ak.C0122t -> L11
            r2.g(r1)
            return r2
        Lf:
            r3 = move-exception
            goto L19
        L11:
            r3 = move-exception
            Ak.b r4 = r3.f944a     // Catch: java.lang.Throwable -> Lf
            uk.E r4 = (uk.E) r4     // Catch: java.lang.Throwable -> Lf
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
        throw new UnsupportedOperationException("Method not decompiled: uk.D.b(Ak.f, Ak.j):Ak.l");
    }

    @Override // Ak.AbstractC0115l
    public final /* bridge */ /* synthetic */ AbstractC0115l c(AbstractC0120q abstractC0120q) {
        g((E) abstractC0120q);
        return this;
    }

    public final Object clone() {
        D f6 = f();
        f6.g(e());
        return f6;
    }

    public final E e() {
        E e10 = new E(this);
        int i10 = this.f55973d;
        int i11 = (i10 & 1) != 1 ? 0 : 1;
        e10.f55982d = this.f55974e;
        if ((i10 & 2) == 2) {
            i11 |= 2;
        }
        e10.f55983e = this.f55975f;
        if ((i10 & 4) == 4) {
            i11 |= 4;
        }
        e10.f55984f = this.f55976g;
        if ((i10 & 8) == 8) {
            this.f55977h = Collections.unmodifiableList(this.f55977h);
            this.f55973d &= -9;
        }
        e10.f55985g = this.f55977h;
        e10.f55981c = i11;
        return e10;
    }

    public final void g(E e10) {
        C c2;
        K k10;
        L l10;
        if (e10 == E.f55978j) {
            return;
        }
        if ((e10.f55981c & 1) == 1) {
            L l11 = e10.f55982d;
            if ((this.f55973d & 1) != 1 || (l10 = this.f55974e) == L.f56043e) {
                this.f55974e = l11;
            } else {
                C4994m c4994m = new C4994m(3);
                c4994m.f56343d = C0123u.f945b;
                c4994m.j(l10);
                c4994m.j(l11);
                this.f55974e = c4994m.f();
            }
            this.f55973d |= 1;
        }
        if ((e10.f55981c & 2) == 2) {
            K k11 = e10.f55983e;
            if ((this.f55973d & 2) != 2 || (k10 = this.f55975f) == K.f56037e) {
                this.f55975f = k11;
            } else {
                C4994m c4994m2 = new C4994m(1);
                c4994m2.f56343d = Collections.EMPTY_LIST;
                c4994m2.i(k10);
                c4994m2.i(k11);
                this.f55975f = c4994m2.e();
            }
            this.f55973d |= 2;
        }
        if ((e10.f55981c & 4) == 4) {
            C c4 = e10.f55984f;
            if ((this.f55973d & 4) != 4 || (c2 = this.f55976g) == C.f55962k) {
                this.f55976g = c4;
            } else {
                C4981B f6 = C4981B.f();
                f6.g(c2);
                f6.g(c4);
                this.f55976g = f6.e();
            }
            this.f55973d |= 4;
        }
        if (!e10.f55985g.isEmpty()) {
            if (this.f55977h.isEmpty()) {
                this.f55977h = e10.f55985g;
                this.f55973d &= -9;
            } else {
                if ((this.f55973d & 8) != 8) {
                    this.f55977h = new ArrayList(this.f55977h);
                    this.f55973d |= 8;
                }
                this.f55977h.addAll(e10.f55985g);
            }
        }
        d(e10);
        this.f931a = this.f931a.n(e10.f55980b);
    }
}
