package uk;

import Ak.AbstractC0105b;
import Ak.AbstractC0115l;
import Ak.AbstractC0116m;
import Ak.AbstractC0120q;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: uk.k, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C4992k extends AbstractC0116m {

    /* renamed from: d, reason: collision with root package name */
    public int f56328d;

    /* renamed from: e, reason: collision with root package name */
    public int f56329e;

    /* renamed from: f, reason: collision with root package name */
    public List f56330f;

    /* renamed from: g, reason: collision with root package name */
    public List f56331g;

    public static C4992k f() {
        C4992k c4992k = new C4992k();
        c4992k.f56329e = 6;
        List list = Collections.EMPTY_LIST;
        c4992k.f56330f = list;
        c4992k.f56331g = list;
        return c4992k;
    }

    @Override // Ak.AbstractC0115l
    public final AbstractC0105b a() {
        C4993l e10 = e();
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
            uk.a r1 = uk.C4993l.f56333j     // Catch: java.lang.Throwable -> Lf Ak.C0122t -> L11
            r1.getClass()     // Catch: java.lang.Throwable -> Lf Ak.C0122t -> L11
            uk.l r1 = new uk.l     // Catch: java.lang.Throwable -> Lf Ak.C0122t -> L11
            r1.<init>(r3, r4)     // Catch: java.lang.Throwable -> Lf Ak.C0122t -> L11
            r2.g(r1)
            return r2
        Lf:
            r3 = move-exception
            goto L19
        L11:
            r3 = move-exception
            Ak.b r4 = r3.f944a     // Catch: java.lang.Throwable -> Lf
            uk.l r4 = (uk.C4993l) r4     // Catch: java.lang.Throwable -> Lf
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
        throw new UnsupportedOperationException("Method not decompiled: uk.C4992k.b(Ak.f, Ak.j):Ak.l");
    }

    @Override // Ak.AbstractC0115l
    public final /* bridge */ /* synthetic */ AbstractC0115l c(AbstractC0120q abstractC0120q) {
        g((C4993l) abstractC0120q);
        return this;
    }

    public final Object clone() {
        C4992k f6 = f();
        f6.g(e());
        return f6;
    }

    public final C4993l e() {
        C4993l c4993l = new C4993l(this);
        int i10 = this.f56328d;
        int i11 = (i10 & 1) != 1 ? 0 : 1;
        c4993l.f56336d = this.f56329e;
        if ((i10 & 2) == 2) {
            this.f56330f = Collections.unmodifiableList(this.f56330f);
            this.f56328d &= -3;
        }
        c4993l.f56337e = this.f56330f;
        if ((this.f56328d & 4) == 4) {
            this.f56331g = Collections.unmodifiableList(this.f56331g);
            this.f56328d &= -5;
        }
        c4993l.f56338f = this.f56331g;
        c4993l.f56335c = i11;
        return c4993l;
    }

    public final void g(C4993l c4993l) {
        if (c4993l == C4993l.f56332i) {
            return;
        }
        if ((c4993l.f56335c & 1) == 1) {
            int i10 = c4993l.f56336d;
            this.f56328d = 1 | this.f56328d;
            this.f56329e = i10;
        }
        if (!c4993l.f56337e.isEmpty()) {
            if (this.f56330f.isEmpty()) {
                this.f56330f = c4993l.f56337e;
                this.f56328d &= -3;
            } else {
                if ((this.f56328d & 2) != 2) {
                    this.f56330f = new ArrayList(this.f56330f);
                    this.f56328d |= 2;
                }
                this.f56330f.addAll(c4993l.f56337e);
            }
        }
        if (!c4993l.f56338f.isEmpty()) {
            if (this.f56331g.isEmpty()) {
                this.f56331g = c4993l.f56338f;
                this.f56328d &= -5;
            } else {
                if ((this.f56328d & 4) != 4) {
                    this.f56331g = new ArrayList(this.f56331g);
                    this.f56328d |= 4;
                }
                this.f56331g.addAll(c4993l.f56338f);
            }
        }
        d(c4993l);
        this.f931a = this.f931a.n(c4993l.f56334b);
    }
}
