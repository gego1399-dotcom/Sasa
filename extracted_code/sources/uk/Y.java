package uk;

import Ak.AbstractC0105b;
import Ak.AbstractC0115l;
import Ak.AbstractC0116m;
import Ak.AbstractC0120q;

/* loaded from: classes4.dex */
public final class Y extends AbstractC0116m {

    /* renamed from: d, reason: collision with root package name */
    public int f56151d;

    /* renamed from: e, reason: collision with root package name */
    public int f56152e;

    /* renamed from: f, reason: collision with root package name */
    public int f56153f;

    /* renamed from: g, reason: collision with root package name */
    public Q f56154g;

    /* renamed from: h, reason: collision with root package name */
    public int f56155h;

    /* renamed from: i, reason: collision with root package name */
    public Q f56156i;

    /* renamed from: j, reason: collision with root package name */
    public int f56157j;

    @Override // Ak.AbstractC0115l
    public final AbstractC0105b a() {
        Z e10 = e();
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
            uk.a r1 = uk.Z.m     // Catch: java.lang.Throwable -> Lf Ak.C0122t -> L11
            r1.getClass()     // Catch: java.lang.Throwable -> Lf Ak.C0122t -> L11
            uk.Z r1 = new uk.Z     // Catch: java.lang.Throwable -> Lf Ak.C0122t -> L11
            r1.<init>(r3, r4)     // Catch: java.lang.Throwable -> Lf Ak.C0122t -> L11
            r2.f(r1)
            return r2
        Lf:
            r3 = move-exception
            goto L19
        L11:
            r3 = move-exception
            Ak.b r4 = r3.f944a     // Catch: java.lang.Throwable -> Lf
            uk.Z r4 = (uk.Z) r4     // Catch: java.lang.Throwable -> Lf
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
        throw new UnsupportedOperationException("Method not decompiled: uk.Y.b(Ak.f, Ak.j):Ak.l");
    }

    @Override // Ak.AbstractC0115l
    public final /* bridge */ /* synthetic */ AbstractC0115l c(AbstractC0120q abstractC0120q) {
        f((Z) abstractC0120q);
        return this;
    }

    public final Object clone() {
        Y y6 = new Y();
        Q q5 = Q.f56081t;
        y6.f56154g = q5;
        y6.f56156i = q5;
        y6.f(e());
        return y6;
    }

    public final Z e() {
        Z z5 = new Z(this);
        int i10 = this.f56151d;
        int i11 = (i10 & 1) != 1 ? 0 : 1;
        z5.f56161d = this.f56152e;
        if ((i10 & 2) == 2) {
            i11 |= 2;
        }
        z5.f56162e = this.f56153f;
        if ((i10 & 4) == 4) {
            i11 |= 4;
        }
        z5.f56163f = this.f56154g;
        if ((i10 & 8) == 8) {
            i11 |= 8;
        }
        z5.f56164g = this.f56155h;
        if ((i10 & 16) == 16) {
            i11 |= 16;
        }
        z5.f56165h = this.f56156i;
        if ((i10 & 32) == 32) {
            i11 |= 32;
        }
        z5.f56166i = this.f56157j;
        z5.f56160c = i11;
        return z5;
    }

    public final void f(Z z5) {
        Q q5;
        Q q10;
        if (z5 == Z.f56158l) {
            return;
        }
        int i10 = z5.f56160c;
        if ((i10 & 1) == 1) {
            int i11 = z5.f56161d;
            this.f56151d = 1 | this.f56151d;
            this.f56152e = i11;
        }
        if ((i10 & 2) == 2) {
            int i12 = z5.f56162e;
            this.f56151d = 2 | this.f56151d;
            this.f56153f = i12;
        }
        if ((i10 & 4) == 4) {
            Q q11 = z5.f56163f;
            if ((this.f56151d & 4) != 4 || (q10 = this.f56154g) == Q.f56081t) {
                this.f56154g = q11;
            } else {
                P p10 = Q.p(q10);
                p10.g(q11);
                this.f56154g = p10.e();
            }
            this.f56151d |= 4;
        }
        int i13 = z5.f56160c;
        if ((i13 & 8) == 8) {
            int i14 = z5.f56164g;
            this.f56151d = 8 | this.f56151d;
            this.f56155h = i14;
        }
        if ((i13 & 16) == 16) {
            Q q12 = z5.f56165h;
            if ((this.f56151d & 16) != 16 || (q5 = this.f56156i) == Q.f56081t) {
                this.f56156i = q12;
            } else {
                P p11 = Q.p(q5);
                p11.g(q12);
                this.f56156i = p11.e();
            }
            this.f56151d |= 16;
        }
        if ((z5.f56160c & 32) == 32) {
            int i15 = z5.f56166i;
            this.f56151d = 32 | this.f56151d;
            this.f56157j = i15;
        }
        d(z5);
        this.f931a = this.f931a.n(z5.f56159b);
    }
}
