package xk;

import Ak.AbstractC0105b;
import Ak.AbstractC0115l;
import Ak.AbstractC0120q;
import Ak.y;

/* loaded from: classes4.dex */
public final class d extends AbstractC0115l implements y {

    /* renamed from: b, reason: collision with root package name */
    public int f57707b;

    /* renamed from: c, reason: collision with root package name */
    public b f57708c;

    /* renamed from: d, reason: collision with root package name */
    public c f57709d;

    /* renamed from: e, reason: collision with root package name */
    public c f57710e;

    /* renamed from: f, reason: collision with root package name */
    public c f57711f;

    /* renamed from: g, reason: collision with root package name */
    public c f57712g;

    public static d e() {
        d dVar = new d();
        dVar.f57708c = b.f57691g;
        c cVar = c.f57699g;
        dVar.f57709d = cVar;
        dVar.f57710e = cVar;
        dVar.f57711f = cVar;
        dVar.f57712g = cVar;
        return dVar;
    }

    @Override // Ak.AbstractC0115l
    public final AbstractC0105b a() {
        e d7 = d();
        d7.isInitialized();
        return d7;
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
            uk.a r1 = xk.e.f57714k     // Catch: java.lang.Throwable -> Lf Ak.C0122t -> L11
            r1.getClass()     // Catch: java.lang.Throwable -> Lf Ak.C0122t -> L11
            xk.e r1 = new xk.e     // Catch: java.lang.Throwable -> Lf Ak.C0122t -> L11
            r1.<init>(r3, r4)     // Catch: java.lang.Throwable -> Lf Ak.C0122t -> L11
            r2.f(r1)
            return r2
        Lf:
            r3 = move-exception
            goto L19
        L11:
            r3 = move-exception
            Ak.b r4 = r3.f944a     // Catch: java.lang.Throwable -> Lf
            xk.e r4 = (xk.e) r4     // Catch: java.lang.Throwable -> Lf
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
        throw new UnsupportedOperationException("Method not decompiled: xk.d.b(Ak.f, Ak.j):Ak.l");
    }

    @Override // Ak.AbstractC0115l
    public final /* bridge */ /* synthetic */ AbstractC0115l c(AbstractC0120q abstractC0120q) {
        f((e) abstractC0120q);
        return this;
    }

    public final Object clone() {
        d e10 = e();
        e10.f(d());
        return e10;
    }

    public final e d() {
        e eVar = new e(this);
        int i10 = this.f57707b;
        int i11 = (i10 & 1) != 1 ? 0 : 1;
        eVar.f57717c = this.f57708c;
        if ((i10 & 2) == 2) {
            i11 |= 2;
        }
        eVar.f57718d = this.f57709d;
        if ((i10 & 4) == 4) {
            i11 |= 4;
        }
        eVar.f57719e = this.f57710e;
        if ((i10 & 8) == 8) {
            i11 |= 8;
        }
        eVar.f57720f = this.f57711f;
        if ((i10 & 16) == 16) {
            i11 |= 16;
        }
        eVar.f57721g = this.f57712g;
        eVar.f57716b = i11;
        return eVar;
    }

    public final void f(e eVar) {
        c cVar;
        c cVar2;
        c cVar3;
        c cVar4;
        b bVar;
        if (eVar == e.f57713j) {
            return;
        }
        if ((eVar.f57716b & 1) == 1) {
            b bVar2 = eVar.f57717c;
            if ((this.f57707b & 1) != 1 || (bVar = this.f57708c) == b.f57691g) {
                this.f57708c = bVar2;
            } else {
                a aVar = new a(0);
                aVar.f(bVar);
                aVar.f(bVar2);
                this.f57708c = aVar.d();
            }
            this.f57707b |= 1;
        }
        if ((eVar.f57716b & 2) == 2) {
            c cVar5 = eVar.f57718d;
            if ((this.f57707b & 2) != 2 || (cVar4 = this.f57709d) == c.f57699g) {
                this.f57709d = cVar5;
            } else {
                a k10 = c.k(cVar4);
                k10.g(cVar5);
                this.f57709d = k10.e();
            }
            this.f57707b |= 2;
        }
        if ((eVar.f57716b & 4) == 4) {
            c cVar6 = eVar.f57719e;
            if ((this.f57707b & 4) != 4 || (cVar3 = this.f57710e) == c.f57699g) {
                this.f57710e = cVar6;
            } else {
                a k11 = c.k(cVar3);
                k11.g(cVar6);
                this.f57710e = k11.e();
            }
            this.f57707b |= 4;
        }
        if ((eVar.f57716b & 8) == 8) {
            c cVar7 = eVar.f57720f;
            if ((this.f57707b & 8) != 8 || (cVar2 = this.f57711f) == c.f57699g) {
                this.f57711f = cVar7;
            } else {
                a k12 = c.k(cVar2);
                k12.g(cVar7);
                this.f57711f = k12.e();
            }
            this.f57707b |= 8;
        }
        if (eVar.h()) {
            c cVar8 = eVar.f57721g;
            if ((this.f57707b & 16) != 16 || (cVar = this.f57712g) == c.f57699g) {
                this.f57712g = cVar8;
            } else {
                a k13 = c.k(cVar);
                k13.g(cVar8);
                this.f57712g = k13.e();
            }
            this.f57707b |= 16;
        }
        this.f931a = this.f931a.n(eVar.f57715a);
    }
}
