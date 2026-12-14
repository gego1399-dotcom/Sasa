package uk;

import Ak.AbstractC0105b;
import Ak.AbstractC0115l;
import Ak.AbstractC0116m;
import Ak.AbstractC0120q;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.chromium.net.impl.JavaUploadDataSinkBase;

/* renamed from: uk.h, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C4989h extends AbstractC0116m {

    /* renamed from: A, reason: collision with root package name */
    public List f56266A;

    /* renamed from: B, reason: collision with root package name */
    public e0 f56267B;

    /* renamed from: d, reason: collision with root package name */
    public int f56268d;

    /* renamed from: e, reason: collision with root package name */
    public int f56269e;

    /* renamed from: f, reason: collision with root package name */
    public int f56270f;

    /* renamed from: g, reason: collision with root package name */
    public int f56271g;

    /* renamed from: h, reason: collision with root package name */
    public List f56272h;

    /* renamed from: i, reason: collision with root package name */
    public List f56273i;

    /* renamed from: j, reason: collision with root package name */
    public List f56274j;

    /* renamed from: k, reason: collision with root package name */
    public List f56275k;

    /* renamed from: l, reason: collision with root package name */
    public List f56276l;
    public List m;
    public List n;

    /* renamed from: o, reason: collision with root package name */
    public List f56277o;

    /* renamed from: p, reason: collision with root package name */
    public List f56278p;

    /* renamed from: q, reason: collision with root package name */
    public List f56279q;

    /* renamed from: r, reason: collision with root package name */
    public List f56280r;

    /* renamed from: s, reason: collision with root package name */
    public List f56281s;

    /* renamed from: t, reason: collision with root package name */
    public int f56282t;
    public Q u;

    /* renamed from: v, reason: collision with root package name */
    public int f56283v;

    /* renamed from: w, reason: collision with root package name */
    public List f56284w;

    /* renamed from: x, reason: collision with root package name */
    public List f56285x;

    /* renamed from: y, reason: collision with root package name */
    public List f56286y;

    /* renamed from: z, reason: collision with root package name */
    public X f56287z;

    public static C4989h f() {
        C4989h c4989h = new C4989h();
        c4989h.f56269e = 6;
        List list = Collections.EMPTY_LIST;
        c4989h.f56272h = list;
        c4989h.f56273i = list;
        c4989h.f56274j = list;
        c4989h.f56275k = list;
        c4989h.f56276l = list;
        c4989h.m = list;
        c4989h.n = list;
        c4989h.f56277o = list;
        c4989h.f56278p = list;
        c4989h.f56279q = list;
        c4989h.f56280r = list;
        c4989h.f56281s = list;
        c4989h.u = Q.f56081t;
        c4989h.f56284w = list;
        c4989h.f56285x = list;
        c4989h.f56286y = list;
        c4989h.f56287z = X.f56143g;
        c4989h.f56266A = list;
        c4989h.f56267B = e0.f56246e;
        return c4989h;
    }

    @Override // Ak.AbstractC0115l
    public final AbstractC0105b a() {
        C4991j e10 = e();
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
            uk.a r1 = uk.C4991j.f56296K     // Catch: java.lang.Throwable -> Lf Ak.C0122t -> L11
            r1.getClass()     // Catch: java.lang.Throwable -> Lf Ak.C0122t -> L11
            uk.j r1 = new uk.j     // Catch: java.lang.Throwable -> Lf Ak.C0122t -> L11
            r1.<init>(r3, r4)     // Catch: java.lang.Throwable -> Lf Ak.C0122t -> L11
            r2.g(r1)
            return r2
        Lf:
            r3 = move-exception
            goto L19
        L11:
            r3 = move-exception
            Ak.b r4 = r3.f944a     // Catch: java.lang.Throwable -> Lf
            uk.j r4 = (uk.C4991j) r4     // Catch: java.lang.Throwable -> Lf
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
        throw new UnsupportedOperationException("Method not decompiled: uk.C4989h.b(Ak.f, Ak.j):Ak.l");
    }

    @Override // Ak.AbstractC0115l
    public final /* bridge */ /* synthetic */ AbstractC0115l c(AbstractC0120q abstractC0120q) {
        g((C4991j) abstractC0120q);
        return this;
    }

    public final Object clone() {
        C4989h f6 = f();
        f6.g(e());
        return f6;
    }

    public final C4991j e() {
        C4991j c4991j = new C4991j(this);
        int i10 = this.f56268d;
        int i11 = (i10 & 1) != 1 ? 0 : 1;
        c4991j.f56308d = this.f56269e;
        if ((i10 & 2) == 2) {
            i11 |= 2;
        }
        c4991j.f56309e = this.f56270f;
        if ((i10 & 4) == 4) {
            i11 |= 4;
        }
        c4991j.f56310f = this.f56271g;
        if ((i10 & 8) == 8) {
            this.f56272h = Collections.unmodifiableList(this.f56272h);
            this.f56268d &= -9;
        }
        c4991j.f56311g = this.f56272h;
        if ((this.f56268d & 16) == 16) {
            this.f56273i = Collections.unmodifiableList(this.f56273i);
            this.f56268d &= -17;
        }
        c4991j.f56312h = this.f56273i;
        if ((this.f56268d & 32) == 32) {
            this.f56274j = Collections.unmodifiableList(this.f56274j);
            this.f56268d &= -33;
        }
        c4991j.f56313i = this.f56274j;
        if ((this.f56268d & 64) == 64) {
            this.f56275k = Collections.unmodifiableList(this.f56275k);
            this.f56268d &= -65;
        }
        c4991j.f56315k = this.f56275k;
        if ((this.f56268d & 128) == 128) {
            this.f56276l = Collections.unmodifiableList(this.f56276l);
            this.f56268d &= -129;
        }
        c4991j.m = this.f56276l;
        if ((this.f56268d & 256) == 256) {
            this.m = Collections.unmodifiableList(this.m);
            this.f56268d &= -257;
        }
        c4991j.n = this.m;
        if ((this.f56268d & 512) == 512) {
            this.n = Collections.unmodifiableList(this.n);
            this.f56268d &= -513;
        }
        c4991j.f56318p = this.n;
        if ((this.f56268d & 1024) == 1024) {
            this.f56277o = Collections.unmodifiableList(this.f56277o);
            this.f56268d &= -1025;
        }
        c4991j.f56319q = this.f56277o;
        if ((this.f56268d & 2048) == 2048) {
            this.f56278p = Collections.unmodifiableList(this.f56278p);
            this.f56268d &= -2049;
        }
        c4991j.f56320r = this.f56278p;
        if ((this.f56268d & 4096) == 4096) {
            this.f56279q = Collections.unmodifiableList(this.f56279q);
            this.f56268d &= -4097;
        }
        c4991j.f56321s = this.f56279q;
        if ((this.f56268d & JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE) == 8192) {
            this.f56280r = Collections.unmodifiableList(this.f56280r);
            this.f56268d &= -8193;
        }
        c4991j.f56322t = this.f56280r;
        if ((this.f56268d & 16384) == 16384) {
            this.f56281s = Collections.unmodifiableList(this.f56281s);
            this.f56268d &= -16385;
        }
        c4991j.u = this.f56281s;
        if ((i10 & 32768) == 32768) {
            i11 |= 8;
        }
        c4991j.f56324w = this.f56282t;
        if ((i10 & 65536) == 65536) {
            i11 |= 16;
        }
        c4991j.f56325x = this.u;
        if ((i10 & 131072) == 131072) {
            i11 |= 32;
        }
        c4991j.f56326y = this.f56283v;
        if ((this.f56268d & 262144) == 262144) {
            this.f56284w = Collections.unmodifiableList(this.f56284w);
            this.f56268d &= -262145;
        }
        c4991j.f56327z = this.f56284w;
        if ((this.f56268d & 524288) == 524288) {
            this.f56285x = Collections.unmodifiableList(this.f56285x);
            this.f56268d &= -524289;
        }
        c4991j.f56298B = this.f56285x;
        if ((this.f56268d & 1048576) == 1048576) {
            this.f56286y = Collections.unmodifiableList(this.f56286y);
            this.f56268d &= -1048577;
        }
        c4991j.f56299C = this.f56286y;
        if ((i10 & 2097152) == 2097152) {
            i11 |= 64;
        }
        c4991j.f56301E = this.f56287z;
        if ((this.f56268d & 4194304) == 4194304) {
            this.f56266A = Collections.unmodifiableList(this.f56266A);
            this.f56268d &= -4194305;
        }
        c4991j.f56302F = this.f56266A;
        if ((i10 & 8388608) == 8388608) {
            i11 |= 128;
        }
        c4991j.f56303G = this.f56267B;
        c4991j.f56307c = i11;
        return c4991j;
    }

    public final void g(C4991j c4991j) {
        e0 e0Var;
        X x10;
        Q q5;
        if (c4991j == C4991j.f56295J) {
            return;
        }
        int i10 = c4991j.f56307c;
        if ((i10 & 1) == 1) {
            int i11 = c4991j.f56308d;
            this.f56268d = 1 | this.f56268d;
            this.f56269e = i11;
        }
        if ((i10 & 2) == 2) {
            int i12 = c4991j.f56309e;
            this.f56268d = 2 | this.f56268d;
            this.f56270f = i12;
        }
        if ((i10 & 4) == 4) {
            int i13 = c4991j.f56310f;
            this.f56268d = 4 | this.f56268d;
            this.f56271g = i13;
        }
        if (!c4991j.f56311g.isEmpty()) {
            if (this.f56272h.isEmpty()) {
                this.f56272h = c4991j.f56311g;
                this.f56268d &= -9;
            } else {
                if ((this.f56268d & 8) != 8) {
                    this.f56272h = new ArrayList(this.f56272h);
                    this.f56268d |= 8;
                }
                this.f56272h.addAll(c4991j.f56311g);
            }
        }
        if (!c4991j.f56312h.isEmpty()) {
            if (this.f56273i.isEmpty()) {
                this.f56273i = c4991j.f56312h;
                this.f56268d &= -17;
            } else {
                if ((this.f56268d & 16) != 16) {
                    this.f56273i = new ArrayList(this.f56273i);
                    this.f56268d |= 16;
                }
                this.f56273i.addAll(c4991j.f56312h);
            }
        }
        if (!c4991j.f56313i.isEmpty()) {
            if (this.f56274j.isEmpty()) {
                this.f56274j = c4991j.f56313i;
                this.f56268d &= -33;
            } else {
                if ((this.f56268d & 32) != 32) {
                    this.f56274j = new ArrayList(this.f56274j);
                    this.f56268d |= 32;
                }
                this.f56274j.addAll(c4991j.f56313i);
            }
        }
        if (!c4991j.f56315k.isEmpty()) {
            if (this.f56275k.isEmpty()) {
                this.f56275k = c4991j.f56315k;
                this.f56268d &= -65;
            } else {
                if ((this.f56268d & 64) != 64) {
                    this.f56275k = new ArrayList(this.f56275k);
                    this.f56268d |= 64;
                }
                this.f56275k.addAll(c4991j.f56315k);
            }
        }
        if (!c4991j.m.isEmpty()) {
            if (this.f56276l.isEmpty()) {
                this.f56276l = c4991j.m;
                this.f56268d &= -129;
            } else {
                if ((this.f56268d & 128) != 128) {
                    this.f56276l = new ArrayList(this.f56276l);
                    this.f56268d |= 128;
                }
                this.f56276l.addAll(c4991j.m);
            }
        }
        if (!c4991j.n.isEmpty()) {
            if (this.m.isEmpty()) {
                this.m = c4991j.n;
                this.f56268d &= -257;
            } else {
                if ((this.f56268d & 256) != 256) {
                    this.m = new ArrayList(this.m);
                    this.f56268d |= 256;
                }
                this.m.addAll(c4991j.n);
            }
        }
        if (!c4991j.f56318p.isEmpty()) {
            if (this.n.isEmpty()) {
                this.n = c4991j.f56318p;
                this.f56268d &= -513;
            } else {
                if ((this.f56268d & 512) != 512) {
                    this.n = new ArrayList(this.n);
                    this.f56268d |= 512;
                }
                this.n.addAll(c4991j.f56318p);
            }
        }
        if (!c4991j.f56319q.isEmpty()) {
            if (this.f56277o.isEmpty()) {
                this.f56277o = c4991j.f56319q;
                this.f56268d &= -1025;
            } else {
                if ((this.f56268d & 1024) != 1024) {
                    this.f56277o = new ArrayList(this.f56277o);
                    this.f56268d |= 1024;
                }
                this.f56277o.addAll(c4991j.f56319q);
            }
        }
        if (!c4991j.f56320r.isEmpty()) {
            if (this.f56278p.isEmpty()) {
                this.f56278p = c4991j.f56320r;
                this.f56268d &= -2049;
            } else {
                if ((this.f56268d & 2048) != 2048) {
                    this.f56278p = new ArrayList(this.f56278p);
                    this.f56268d |= 2048;
                }
                this.f56278p.addAll(c4991j.f56320r);
            }
        }
        if (!c4991j.f56321s.isEmpty()) {
            if (this.f56279q.isEmpty()) {
                this.f56279q = c4991j.f56321s;
                this.f56268d &= -4097;
            } else {
                if ((this.f56268d & 4096) != 4096) {
                    this.f56279q = new ArrayList(this.f56279q);
                    this.f56268d |= 4096;
                }
                this.f56279q.addAll(c4991j.f56321s);
            }
        }
        if (!c4991j.f56322t.isEmpty()) {
            if (this.f56280r.isEmpty()) {
                this.f56280r = c4991j.f56322t;
                this.f56268d &= -8193;
            } else {
                if ((this.f56268d & JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE) != 8192) {
                    this.f56280r = new ArrayList(this.f56280r);
                    this.f56268d |= JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE;
                }
                this.f56280r.addAll(c4991j.f56322t);
            }
        }
        if (!c4991j.u.isEmpty()) {
            if (this.f56281s.isEmpty()) {
                this.f56281s = c4991j.u;
                this.f56268d &= -16385;
            } else {
                if ((this.f56268d & 16384) != 16384) {
                    this.f56281s = new ArrayList(this.f56281s);
                    this.f56268d |= 16384;
                }
                this.f56281s.addAll(c4991j.u);
            }
        }
        int i14 = c4991j.f56307c;
        if ((i14 & 8) == 8) {
            int i15 = c4991j.f56324w;
            this.f56268d |= 32768;
            this.f56282t = i15;
        }
        if ((i14 & 16) == 16) {
            Q q10 = c4991j.f56325x;
            if ((this.f56268d & 65536) != 65536 || (q5 = this.u) == Q.f56081t) {
                this.u = q10;
            } else {
                P p10 = Q.p(q5);
                p10.g(q10);
                this.u = p10.e();
            }
            this.f56268d |= 65536;
        }
        if ((c4991j.f56307c & 32) == 32) {
            int i16 = c4991j.f56326y;
            this.f56268d |= 131072;
            this.f56283v = i16;
        }
        if (!c4991j.f56327z.isEmpty()) {
            if (this.f56284w.isEmpty()) {
                this.f56284w = c4991j.f56327z;
                this.f56268d &= -262145;
            } else {
                if ((this.f56268d & 262144) != 262144) {
                    this.f56284w = new ArrayList(this.f56284w);
                    this.f56268d |= 262144;
                }
                this.f56284w.addAll(c4991j.f56327z);
            }
        }
        if (!c4991j.f56298B.isEmpty()) {
            if (this.f56285x.isEmpty()) {
                this.f56285x = c4991j.f56298B;
                this.f56268d &= -524289;
            } else {
                if ((this.f56268d & 524288) != 524288) {
                    this.f56285x = new ArrayList(this.f56285x);
                    this.f56268d |= 524288;
                }
                this.f56285x.addAll(c4991j.f56298B);
            }
        }
        if (!c4991j.f56299C.isEmpty()) {
            if (this.f56286y.isEmpty()) {
                this.f56286y = c4991j.f56299C;
                this.f56268d &= -1048577;
            } else {
                if ((this.f56268d & 1048576) != 1048576) {
                    this.f56286y = new ArrayList(this.f56286y);
                    this.f56268d |= 1048576;
                }
                this.f56286y.addAll(c4991j.f56299C);
            }
        }
        if ((c4991j.f56307c & 64) == 64) {
            X x11 = c4991j.f56301E;
            if ((this.f56268d & 2097152) != 2097152 || (x10 = this.f56287z) == X.f56143g) {
                this.f56287z = x11;
            } else {
                C4987f g8 = X.g(x10);
                g8.j(x11);
                this.f56287z = g8.f();
            }
            this.f56268d |= 2097152;
        }
        if (!c4991j.f56302F.isEmpty()) {
            if (this.f56266A.isEmpty()) {
                this.f56266A = c4991j.f56302F;
                this.f56268d &= -4194305;
            } else {
                if ((this.f56268d & 4194304) != 4194304) {
                    this.f56266A = new ArrayList(this.f56266A);
                    this.f56268d |= 4194304;
                }
                this.f56266A.addAll(c4991j.f56302F);
            }
        }
        if ((c4991j.f56307c & 128) == 128) {
            e0 e0Var2 = c4991j.f56303G;
            if ((this.f56268d & 8388608) != 8388608 || (e0Var = this.f56267B) == e0.f56246e) {
                this.f56267B = e0Var2;
            } else {
                C4994m c4994m = new C4994m(2);
                c4994m.f56343d = Collections.EMPTY_LIST;
                c4994m.k(e0Var);
                c4994m.k(e0Var2);
                this.f56267B = c4994m.g();
            }
            this.f56268d |= 8388608;
        }
        d(c4991j);
        this.f931a = this.f931a.n(c4991j.f56306b);
    }
}
