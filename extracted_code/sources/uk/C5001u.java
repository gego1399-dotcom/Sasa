package uk;

import Ak.AbstractC0105b;
import Ak.AbstractC0115l;
import Ak.AbstractC0120q;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: uk.u, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C5001u extends AbstractC0115l implements Ak.y {

    /* renamed from: b, reason: collision with root package name */
    public int f56384b;

    /* renamed from: c, reason: collision with root package name */
    public int f56385c;

    /* renamed from: d, reason: collision with root package name */
    public int f56386d;

    /* renamed from: e, reason: collision with root package name */
    public EnumC5002v f56387e;

    /* renamed from: f, reason: collision with root package name */
    public Q f56388f;

    /* renamed from: g, reason: collision with root package name */
    public int f56389g;

    /* renamed from: h, reason: collision with root package name */
    public List f56390h;

    /* renamed from: i, reason: collision with root package name */
    public List f56391i;

    public static C5001u e() {
        C5001u c5001u = new C5001u();
        c5001u.f56387e = EnumC5002v.TRUE;
        c5001u.f56388f = Q.f56081t;
        List list = Collections.EMPTY_LIST;
        c5001u.f56390h = list;
        c5001u.f56391i = list;
        return c5001u;
    }

    @Override // Ak.AbstractC0115l
    public final AbstractC0105b a() {
        C5003w d7 = d();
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
            uk.a r1 = uk.C5003w.m     // Catch: java.lang.Throwable -> Lf Ak.C0122t -> L11
            r1.getClass()     // Catch: java.lang.Throwable -> Lf Ak.C0122t -> L11
            uk.w r1 = new uk.w     // Catch: java.lang.Throwable -> Lf Ak.C0122t -> L11
            r1.<init>(r3, r4)     // Catch: java.lang.Throwable -> Lf Ak.C0122t -> L11
            r2.f(r1)
            return r2
        Lf:
            r3 = move-exception
            goto L19
        L11:
            r3 = move-exception
            Ak.b r4 = r3.f944a     // Catch: java.lang.Throwable -> Lf
            uk.w r4 = (uk.C5003w) r4     // Catch: java.lang.Throwable -> Lf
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
        throw new UnsupportedOperationException("Method not decompiled: uk.C5001u.b(Ak.f, Ak.j):Ak.l");
    }

    @Override // Ak.AbstractC0115l
    public final /* bridge */ /* synthetic */ AbstractC0115l c(AbstractC0120q abstractC0120q) {
        f((C5003w) abstractC0120q);
        return this;
    }

    public final Object clone() {
        C5001u e10 = e();
        e10.f(d());
        return e10;
    }

    public final C5003w d() {
        C5003w c5003w = new C5003w(this);
        int i10 = this.f56384b;
        int i11 = (i10 & 1) != 1 ? 0 : 1;
        c5003w.f56400c = this.f56385c;
        if ((i10 & 2) == 2) {
            i11 |= 2;
        }
        c5003w.f56401d = this.f56386d;
        if ((i10 & 4) == 4) {
            i11 |= 4;
        }
        c5003w.f56402e = this.f56387e;
        if ((i10 & 8) == 8) {
            i11 |= 8;
        }
        c5003w.f56403f = this.f56388f;
        if ((i10 & 16) == 16) {
            i11 |= 16;
        }
        c5003w.f56404g = this.f56389g;
        if ((i10 & 32) == 32) {
            this.f56390h = Collections.unmodifiableList(this.f56390h);
            this.f56384b &= -33;
        }
        c5003w.f56405h = this.f56390h;
        if ((this.f56384b & 64) == 64) {
            this.f56391i = Collections.unmodifiableList(this.f56391i);
            this.f56384b &= -65;
        }
        c5003w.f56406i = this.f56391i;
        c5003w.f56399b = i11;
        return c5003w;
    }

    public final void f(C5003w c5003w) {
        Q q5;
        if (c5003w == C5003w.f56397l) {
            return;
        }
        int i10 = c5003w.f56399b;
        if ((i10 & 1) == 1) {
            int i11 = c5003w.f56400c;
            this.f56384b = 1 | this.f56384b;
            this.f56385c = i11;
        }
        if ((i10 & 2) == 2) {
            int i12 = c5003w.f56401d;
            this.f56384b = 2 | this.f56384b;
            this.f56386d = i12;
        }
        if ((i10 & 4) == 4) {
            EnumC5002v enumC5002v = c5003w.f56402e;
            enumC5002v.getClass();
            this.f56384b = 4 | this.f56384b;
            this.f56387e = enumC5002v;
        }
        if ((c5003w.f56399b & 8) == 8) {
            Q q10 = c5003w.f56403f;
            if ((this.f56384b & 8) != 8 || (q5 = this.f56388f) == Q.f56081t) {
                this.f56388f = q10;
            } else {
                P p10 = Q.p(q5);
                p10.g(q10);
                this.f56388f = p10.e();
            }
            this.f56384b |= 8;
        }
        if ((c5003w.f56399b & 16) == 16) {
            int i13 = c5003w.f56404g;
            this.f56384b = 16 | this.f56384b;
            this.f56389g = i13;
        }
        if (!c5003w.f56405h.isEmpty()) {
            if (this.f56390h.isEmpty()) {
                this.f56390h = c5003w.f56405h;
                this.f56384b &= -33;
            } else {
                if ((this.f56384b & 32) != 32) {
                    this.f56390h = new ArrayList(this.f56390h);
                    this.f56384b |= 32;
                }
                this.f56390h.addAll(c5003w.f56405h);
            }
        }
        if (!c5003w.f56406i.isEmpty()) {
            if (this.f56391i.isEmpty()) {
                this.f56391i = c5003w.f56406i;
                this.f56384b &= -65;
            } else {
                if ((this.f56384b & 64) != 64) {
                    this.f56391i = new ArrayList(this.f56391i);
                    this.f56384b |= 64;
                }
                this.f56391i.addAll(c5003w.f56406i);
            }
        }
        this.f931a = this.f931a.n(c5003w.f56398a);
    }
}
