package uk;

import Ak.AbstractC0105b;
import Ak.AbstractC0115l;
import Ak.AbstractC0116m;
import Ak.AbstractC0120q;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes4.dex */
public final class S extends AbstractC0116m {

    /* renamed from: d, reason: collision with root package name */
    public int f56098d;

    /* renamed from: e, reason: collision with root package name */
    public int f56099e;

    /* renamed from: f, reason: collision with root package name */
    public int f56100f;

    /* renamed from: g, reason: collision with root package name */
    public List f56101g;

    /* renamed from: h, reason: collision with root package name */
    public Q f56102h;

    /* renamed from: i, reason: collision with root package name */
    public int f56103i;

    /* renamed from: j, reason: collision with root package name */
    public Q f56104j;

    /* renamed from: k, reason: collision with root package name */
    public int f56105k;

    /* renamed from: l, reason: collision with root package name */
    public List f56106l;
    public List m;

    public static S f() {
        S s6 = new S();
        s6.f56099e = 6;
        List list = Collections.EMPTY_LIST;
        s6.f56101g = list;
        Q q5 = Q.f56081t;
        s6.f56102h = q5;
        s6.f56104j = q5;
        s6.f56106l = list;
        s6.m = list;
        return s6;
    }

    @Override // Ak.AbstractC0115l
    public final AbstractC0105b a() {
        T e10 = e();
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
            uk.a r1 = uk.T.f56108p     // Catch: java.lang.Throwable -> Lf Ak.C0122t -> L11
            r1.getClass()     // Catch: java.lang.Throwable -> Lf Ak.C0122t -> L11
            uk.T r1 = new uk.T     // Catch: java.lang.Throwable -> Lf Ak.C0122t -> L11
            r1.<init>(r3, r4)     // Catch: java.lang.Throwable -> Lf Ak.C0122t -> L11
            r2.g(r1)
            return r2
        Lf:
            r3 = move-exception
            goto L19
        L11:
            r3 = move-exception
            Ak.b r4 = r3.f944a     // Catch: java.lang.Throwable -> Lf
            uk.T r4 = (uk.T) r4     // Catch: java.lang.Throwable -> Lf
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
        throw new UnsupportedOperationException("Method not decompiled: uk.S.b(Ak.f, Ak.j):Ak.l");
    }

    @Override // Ak.AbstractC0115l
    public final /* bridge */ /* synthetic */ AbstractC0115l c(AbstractC0120q abstractC0120q) {
        g((T) abstractC0120q);
        return this;
    }

    public final Object clone() {
        S f6 = f();
        f6.g(e());
        return f6;
    }

    public final T e() {
        T t9 = new T(this);
        int i10 = this.f56098d;
        int i11 = (i10 & 1) != 1 ? 0 : 1;
        t9.f56111d = this.f56099e;
        if ((i10 & 2) == 2) {
            i11 |= 2;
        }
        t9.f56112e = this.f56100f;
        if ((i10 & 4) == 4) {
            this.f56101g = Collections.unmodifiableList(this.f56101g);
            this.f56098d &= -5;
        }
        t9.f56113f = this.f56101g;
        if ((i10 & 8) == 8) {
            i11 |= 4;
        }
        t9.f56114g = this.f56102h;
        if ((i10 & 16) == 16) {
            i11 |= 8;
        }
        t9.f56115h = this.f56103i;
        if ((i10 & 32) == 32) {
            i11 |= 16;
        }
        t9.f56116i = this.f56104j;
        if ((i10 & 64) == 64) {
            i11 |= 32;
        }
        t9.f56117j = this.f56105k;
        if ((this.f56098d & 128) == 128) {
            this.f56106l = Collections.unmodifiableList(this.f56106l);
            this.f56098d &= -129;
        }
        t9.f56118k = this.f56106l;
        if ((this.f56098d & 256) == 256) {
            this.m = Collections.unmodifiableList(this.m);
            this.f56098d &= -257;
        }
        t9.f56119l = this.m;
        t9.f56110c = i11;
        return t9;
    }

    public final void g(T t9) {
        Q q5;
        Q q10;
        if (t9 == T.f56107o) {
            return;
        }
        int i10 = t9.f56110c;
        if ((i10 & 1) == 1) {
            int i11 = t9.f56111d;
            this.f56098d = 1 | this.f56098d;
            this.f56099e = i11;
        }
        if ((i10 & 2) == 2) {
            int i12 = t9.f56112e;
            this.f56098d = 2 | this.f56098d;
            this.f56100f = i12;
        }
        if (!t9.f56113f.isEmpty()) {
            if (this.f56101g.isEmpty()) {
                this.f56101g = t9.f56113f;
                this.f56098d &= -5;
            } else {
                if ((this.f56098d & 4) != 4) {
                    this.f56101g = new ArrayList(this.f56101g);
                    this.f56098d |= 4;
                }
                this.f56101g.addAll(t9.f56113f);
            }
        }
        if ((t9.f56110c & 4) == 4) {
            Q q11 = t9.f56114g;
            if ((this.f56098d & 8) != 8 || (q10 = this.f56102h) == Q.f56081t) {
                this.f56102h = q11;
            } else {
                P p10 = Q.p(q10);
                p10.g(q11);
                this.f56102h = p10.e();
            }
            this.f56098d |= 8;
        }
        int i13 = t9.f56110c;
        if ((i13 & 8) == 8) {
            int i14 = t9.f56115h;
            this.f56098d |= 16;
            this.f56103i = i14;
        }
        if ((i13 & 16) == 16) {
            Q q12 = t9.f56116i;
            if ((this.f56098d & 32) != 32 || (q5 = this.f56104j) == Q.f56081t) {
                this.f56104j = q12;
            } else {
                P p11 = Q.p(q5);
                p11.g(q12);
                this.f56104j = p11.e();
            }
            this.f56098d |= 32;
        }
        if ((t9.f56110c & 32) == 32) {
            int i15 = t9.f56117j;
            this.f56098d |= 64;
            this.f56105k = i15;
        }
        if (!t9.f56118k.isEmpty()) {
            if (this.f56106l.isEmpty()) {
                this.f56106l = t9.f56118k;
                this.f56098d &= -129;
            } else {
                if ((this.f56098d & 128) != 128) {
                    this.f56106l = new ArrayList(this.f56106l);
                    this.f56098d |= 128;
                }
                this.f56106l.addAll(t9.f56118k);
            }
        }
        if (!t9.f56119l.isEmpty()) {
            if (this.m.isEmpty()) {
                this.m = t9.f56119l;
                this.f56098d &= -257;
            } else {
                if ((this.f56098d & 256) != 256) {
                    this.m = new ArrayList(this.m);
                    this.f56098d |= 256;
                }
                this.m.addAll(t9.f56119l);
            }
        }
        d(t9);
        this.f931a = this.f931a.n(t9.f56109b);
    }
}
