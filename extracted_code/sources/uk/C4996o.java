package uk;

import Ak.AbstractC0105b;
import Ak.AbstractC0115l;
import Ak.AbstractC0120q;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: uk.o, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C4996o extends AbstractC0115l implements Ak.y {

    /* renamed from: b, reason: collision with root package name */
    public int f56350b;

    /* renamed from: c, reason: collision with root package name */
    public EnumC4997p f56351c;

    /* renamed from: d, reason: collision with root package name */
    public List f56352d;

    /* renamed from: e, reason: collision with root package name */
    public C5003w f56353e;

    /* renamed from: f, reason: collision with root package name */
    public EnumC4998q f56354f;

    public static C4996o e() {
        C4996o c4996o = new C4996o();
        c4996o.f56351c = EnumC4997p.RETURNS_CONSTANT;
        c4996o.f56352d = Collections.EMPTY_LIST;
        c4996o.f56353e = C5003w.f56397l;
        c4996o.f56354f = EnumC4998q.AT_MOST_ONCE;
        return c4996o;
    }

    @Override // Ak.AbstractC0115l
    public final AbstractC0105b a() {
        r d7 = d();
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
            uk.a r1 = uk.r.f56366j     // Catch: java.lang.Throwable -> Lf Ak.C0122t -> L11
            r1.getClass()     // Catch: java.lang.Throwable -> Lf Ak.C0122t -> L11
            uk.r r1 = new uk.r     // Catch: java.lang.Throwable -> Lf Ak.C0122t -> L11
            r1.<init>(r3, r4)     // Catch: java.lang.Throwable -> Lf Ak.C0122t -> L11
            r2.f(r1)
            return r2
        Lf:
            r3 = move-exception
            goto L19
        L11:
            r3 = move-exception
            Ak.b r4 = r3.f944a     // Catch: java.lang.Throwable -> Lf
            uk.r r4 = (uk.r) r4     // Catch: java.lang.Throwable -> Lf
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
        throw new UnsupportedOperationException("Method not decompiled: uk.C4996o.b(Ak.f, Ak.j):Ak.l");
    }

    @Override // Ak.AbstractC0115l
    public final /* bridge */ /* synthetic */ AbstractC0115l c(AbstractC0120q abstractC0120q) {
        f((r) abstractC0120q);
        return this;
    }

    public final Object clone() {
        C4996o e10 = e();
        e10.f(d());
        return e10;
    }

    public final r d() {
        r rVar = new r(this);
        int i10 = this.f56350b;
        int i11 = (i10 & 1) != 1 ? 0 : 1;
        rVar.f56369c = this.f56351c;
        if ((i10 & 2) == 2) {
            this.f56352d = Collections.unmodifiableList(this.f56352d);
            this.f56350b &= -3;
        }
        rVar.f56370d = this.f56352d;
        if ((i10 & 4) == 4) {
            i11 |= 2;
        }
        rVar.f56371e = this.f56353e;
        if ((i10 & 8) == 8) {
            i11 |= 4;
        }
        rVar.f56372f = this.f56354f;
        rVar.f56368b = i11;
        return rVar;
    }

    public final void f(r rVar) {
        C5003w c5003w;
        if (rVar == r.f56365i) {
            return;
        }
        if ((rVar.f56368b & 1) == 1) {
            EnumC4997p enumC4997p = rVar.f56369c;
            enumC4997p.getClass();
            this.f56350b = 1 | this.f56350b;
            this.f56351c = enumC4997p;
        }
        if (!rVar.f56370d.isEmpty()) {
            if (this.f56352d.isEmpty()) {
                this.f56352d = rVar.f56370d;
                this.f56350b &= -3;
            } else {
                if ((this.f56350b & 2) != 2) {
                    this.f56352d = new ArrayList(this.f56352d);
                    this.f56350b |= 2;
                }
                this.f56352d.addAll(rVar.f56370d);
            }
        }
        if ((rVar.f56368b & 2) == 2) {
            C5003w c5003w2 = rVar.f56371e;
            if ((this.f56350b & 4) != 4 || (c5003w = this.f56353e) == C5003w.f56397l) {
                this.f56353e = c5003w2;
            } else {
                C5001u e10 = C5001u.e();
                e10.f(c5003w);
                e10.f(c5003w2);
                this.f56353e = e10.d();
            }
            this.f56350b |= 4;
        }
        if ((rVar.f56368b & 4) == 4) {
            EnumC4998q enumC4998q = rVar.f56372f;
            enumC4998q.getClass();
            this.f56350b |= 8;
            this.f56354f = enumC4998q;
        }
        this.f931a = this.f931a.n(rVar.f56367a);
    }
}
