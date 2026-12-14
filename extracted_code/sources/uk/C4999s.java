package uk;

import Ak.AbstractC0105b;
import Ak.AbstractC0115l;
import Ak.AbstractC0116m;
import Ak.AbstractC0120q;

/* renamed from: uk.s, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C4999s extends AbstractC0116m {

    /* renamed from: d, reason: collision with root package name */
    public int f56375d;

    /* renamed from: e, reason: collision with root package name */
    public int f56376e;

    @Override // Ak.AbstractC0115l
    public final AbstractC0105b a() {
        C5000t c5000t = new C5000t(this);
        int i10 = (this.f56375d & 1) != 1 ? 0 : 1;
        c5000t.f56381d = this.f56376e;
        c5000t.f56380c = i10;
        if (c5000t.isInitialized()) {
            return c5000t;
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
            uk.a r1 = uk.C5000t.f56378h     // Catch: java.lang.Throwable -> Lf Ak.C0122t -> L11
            r1.getClass()     // Catch: java.lang.Throwable -> Lf Ak.C0122t -> L11
            uk.t r1 = new uk.t     // Catch: java.lang.Throwable -> Lf Ak.C0122t -> L11
            r1.<init>(r3, r4)     // Catch: java.lang.Throwable -> Lf Ak.C0122t -> L11
            r2.e(r1)
            return r2
        Lf:
            r3 = move-exception
            goto L19
        L11:
            r3 = move-exception
            Ak.b r4 = r3.f944a     // Catch: java.lang.Throwable -> Lf
            uk.t r4 = (uk.C5000t) r4     // Catch: java.lang.Throwable -> Lf
            throw r3     // Catch: java.lang.Throwable -> L17
        L17:
            r3 = move-exception
            r0 = r4
        L19:
            if (r0 == 0) goto L1e
            r2.e(r0)
        L1e:
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: uk.C4999s.b(Ak.f, Ak.j):Ak.l");
    }

    @Override // Ak.AbstractC0115l
    public final /* bridge */ /* synthetic */ AbstractC0115l c(AbstractC0120q abstractC0120q) {
        e((C5000t) abstractC0120q);
        return this;
    }

    public final Object clone() {
        C4999s c4999s = new C4999s();
        C5000t c5000t = new C5000t(this);
        int i10 = (this.f56375d & 1) != 1 ? 0 : 1;
        c5000t.f56381d = this.f56376e;
        c5000t.f56380c = i10;
        c4999s.e(c5000t);
        return c4999s;
    }

    public final void e(C5000t c5000t) {
        if (c5000t == C5000t.f56377g) {
            return;
        }
        if ((c5000t.f56380c & 1) == 1) {
            int i10 = c5000t.f56381d;
            this.f56375d = 1 | this.f56375d;
            this.f56376e = i10;
        }
        d(c5000t);
        this.f931a = this.f931a.n(c5000t.f56379b);
    }
}
