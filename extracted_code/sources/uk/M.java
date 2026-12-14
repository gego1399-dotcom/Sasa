package uk;

import Ak.AbstractC0105b;
import Ak.AbstractC0115l;
import Ak.AbstractC0120q;

/* loaded from: classes4.dex */
public final class M extends AbstractC0115l implements Ak.y {

    /* renamed from: b, reason: collision with root package name */
    public int f56049b;

    /* renamed from: c, reason: collision with root package name */
    public N f56050c;

    /* renamed from: d, reason: collision with root package name */
    public Q f56051d;

    /* renamed from: e, reason: collision with root package name */
    public int f56052e;

    public static M e() {
        M m = new M();
        m.f56050c = N.INV;
        m.f56051d = Q.f56081t;
        return m;
    }

    @Override // Ak.AbstractC0115l
    public final AbstractC0105b a() {
        O d7 = d();
        if (d7.isInitialized()) {
            return d7;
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
            uk.a r1 = uk.O.f56060i     // Catch: java.lang.Throwable -> Lf Ak.C0122t -> L11
            r1.getClass()     // Catch: java.lang.Throwable -> Lf Ak.C0122t -> L11
            uk.O r1 = new uk.O     // Catch: java.lang.Throwable -> Lf Ak.C0122t -> L11
            r1.<init>(r3, r4)     // Catch: java.lang.Throwable -> Lf Ak.C0122t -> L11
            r2.f(r1)
            return r2
        Lf:
            r3 = move-exception
            goto L19
        L11:
            r3 = move-exception
            Ak.b r4 = r3.f944a     // Catch: java.lang.Throwable -> Lf
            uk.O r4 = (uk.O) r4     // Catch: java.lang.Throwable -> Lf
            throw r3     // Catch: java.lang.Throwable -> L17
        L17:
            r3 = move-exception
            r0 = r4
        L19:
            if (r0 == 0) goto L1e
            r2.f(r0)
        L1e:
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: uk.M.b(Ak.f, Ak.j):Ak.l");
    }

    @Override // Ak.AbstractC0115l
    public final /* bridge */ /* synthetic */ AbstractC0115l c(AbstractC0120q abstractC0120q) {
        f((O) abstractC0120q);
        return this;
    }

    public final Object clone() {
        M e10 = e();
        e10.f(d());
        return e10;
    }

    public final O d() {
        O o3 = new O(this);
        int i10 = this.f56049b;
        int i11 = (i10 & 1) != 1 ? 0 : 1;
        o3.f56063c = this.f56050c;
        if ((i10 & 2) == 2) {
            i11 |= 2;
        }
        o3.f56064d = this.f56051d;
        if ((i10 & 4) == 4) {
            i11 |= 4;
        }
        o3.f56065e = this.f56052e;
        o3.f56062b = i11;
        return o3;
    }

    public final void f(O o3) {
        Q q5;
        if (o3 == O.f56059h) {
            return;
        }
        if ((o3.f56062b & 1) == 1) {
            N n = o3.f56063c;
            n.getClass();
            this.f56049b = 1 | this.f56049b;
            this.f56050c = n;
        }
        if ((o3.f56062b & 2) == 2) {
            Q q10 = o3.f56064d;
            if ((this.f56049b & 2) != 2 || (q5 = this.f56051d) == Q.f56081t) {
                this.f56051d = q10;
            } else {
                P p10 = Q.p(q5);
                p10.g(q10);
                this.f56051d = p10.e();
            }
            this.f56049b |= 2;
        }
        if ((o3.f56062b & 4) == 4) {
            int i10 = o3.f56065e;
            this.f56049b = 4 | this.f56049b;
            this.f56052e = i10;
        }
        this.f931a = this.f931a.n(o3.f56061a);
    }
}
