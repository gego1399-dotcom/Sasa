package uk;

import Ak.AbstractC0105b;
import Ak.AbstractC0115l;
import Ak.AbstractC0120q;

/* loaded from: classes4.dex */
public final class H extends AbstractC0115l implements Ak.y {

    /* renamed from: b, reason: collision with root package name */
    public int f56019b;

    /* renamed from: c, reason: collision with root package name */
    public int f56020c;

    /* renamed from: d, reason: collision with root package name */
    public int f56021d;

    /* renamed from: e, reason: collision with root package name */
    public I f56022e;

    public static H e() {
        H h6 = new H();
        h6.f56020c = -1;
        h6.f56022e = I.PACKAGE;
        return h6;
    }

    @Override // Ak.AbstractC0115l
    public final AbstractC0105b a() {
        J d7 = d();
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
    public final Ak.AbstractC0115l b(Ak.C0109f r2, Ak.C0113j r3) {
        /*
            r1 = this;
            r3 = 0
            uk.a r0 = uk.J.f56029i     // Catch: java.lang.Throwable -> Lf Ak.C0122t -> L11
            r0.getClass()     // Catch: java.lang.Throwable -> Lf Ak.C0122t -> L11
            uk.J r0 = new uk.J     // Catch: java.lang.Throwable -> Lf Ak.C0122t -> L11
            r0.<init>(r2)     // Catch: java.lang.Throwable -> Lf Ak.C0122t -> L11
            r1.f(r0)
            return r1
        Lf:
            r2 = move-exception
            goto L19
        L11:
            r2 = move-exception
            Ak.b r0 = r2.f944a     // Catch: java.lang.Throwable -> Lf
            uk.J r0 = (uk.J) r0     // Catch: java.lang.Throwable -> Lf
            throw r2     // Catch: java.lang.Throwable -> L17
        L17:
            r2 = move-exception
            r3 = r0
        L19:
            if (r3 == 0) goto L1e
            r1.f(r3)
        L1e:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: uk.H.b(Ak.f, Ak.j):Ak.l");
    }

    @Override // Ak.AbstractC0115l
    public final /* bridge */ /* synthetic */ AbstractC0115l c(AbstractC0120q abstractC0120q) {
        f((J) abstractC0120q);
        return this;
    }

    public final Object clone() {
        H e10 = e();
        e10.f(d());
        return e10;
    }

    public final J d() {
        J j10 = new J(this);
        int i10 = this.f56019b;
        int i11 = (i10 & 1) != 1 ? 0 : 1;
        j10.f56032c = this.f56020c;
        if ((i10 & 2) == 2) {
            i11 |= 2;
        }
        j10.f56033d = this.f56021d;
        if ((i10 & 4) == 4) {
            i11 |= 4;
        }
        j10.f56034e = this.f56022e;
        j10.f56031b = i11;
        return j10;
    }

    public final void f(J j10) {
        if (j10 == J.f56028h) {
            return;
        }
        int i10 = j10.f56031b;
        if ((i10 & 1) == 1) {
            int i11 = j10.f56032c;
            this.f56019b = 1 | this.f56019b;
            this.f56020c = i11;
        }
        if ((i10 & 2) == 2) {
            int i12 = j10.f56033d;
            this.f56019b = 2 | this.f56019b;
            this.f56021d = i12;
        }
        if ((i10 & 4) == 4) {
            I i13 = j10.f56034e;
            i13.getClass();
            this.f56019b = 4 | this.f56019b;
            this.f56022e = i13;
        }
        this.f931a = this.f931a.n(j10.f56030a);
    }
}
