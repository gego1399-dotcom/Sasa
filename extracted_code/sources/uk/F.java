package uk;

import Ak.AbstractC0105b;
import Ak.AbstractC0115l;
import Ak.AbstractC0116m;
import Ak.AbstractC0120q;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.chromium.net.impl.JavaUploadDataSinkBase;

/* loaded from: classes4.dex */
public final class F extends AbstractC0116m {

    /* renamed from: d, reason: collision with root package name */
    public int f55988d;

    /* renamed from: e, reason: collision with root package name */
    public int f55989e;

    /* renamed from: f, reason: collision with root package name */
    public int f55990f;

    /* renamed from: g, reason: collision with root package name */
    public int f55991g;

    /* renamed from: h, reason: collision with root package name */
    public Q f55992h;

    /* renamed from: i, reason: collision with root package name */
    public int f55993i;

    /* renamed from: j, reason: collision with root package name */
    public List f55994j;

    /* renamed from: k, reason: collision with root package name */
    public Q f55995k;

    /* renamed from: l, reason: collision with root package name */
    public int f55996l;
    public List m;
    public List n;

    /* renamed from: o, reason: collision with root package name */
    public Z f55997o;

    /* renamed from: p, reason: collision with root package name */
    public int f55998p;

    /* renamed from: q, reason: collision with root package name */
    public int f55999q;

    /* renamed from: r, reason: collision with root package name */
    public List f56000r;

    public static F f() {
        F f6 = new F();
        f6.f55989e = 518;
        f6.f55990f = 2054;
        Q q5 = Q.f56081t;
        f6.f55992h = q5;
        List list = Collections.EMPTY_LIST;
        f6.f55994j = list;
        f6.f55995k = q5;
        f6.m = list;
        f6.n = list;
        f6.f55997o = Z.f56158l;
        f6.f56000r = list;
        return f6;
    }

    @Override // Ak.AbstractC0115l
    public final AbstractC0105b a() {
        G e10 = e();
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
            uk.a r1 = uk.G.f56001v     // Catch: java.lang.Throwable -> Lf Ak.C0122t -> L11
            r1.getClass()     // Catch: java.lang.Throwable -> Lf Ak.C0122t -> L11
            uk.G r1 = new uk.G     // Catch: java.lang.Throwable -> Lf Ak.C0122t -> L11
            r1.<init>(r3, r4)     // Catch: java.lang.Throwable -> Lf Ak.C0122t -> L11
            r2.g(r1)
            return r2
        Lf:
            r3 = move-exception
            goto L19
        L11:
            r3 = move-exception
            Ak.b r4 = r3.f944a     // Catch: java.lang.Throwable -> Lf
            uk.G r4 = (uk.G) r4     // Catch: java.lang.Throwable -> Lf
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
        throw new UnsupportedOperationException("Method not decompiled: uk.F.b(Ak.f, Ak.j):Ak.l");
    }

    @Override // Ak.AbstractC0115l
    public final /* bridge */ /* synthetic */ AbstractC0115l c(AbstractC0120q abstractC0120q) {
        g((G) abstractC0120q);
        return this;
    }

    public final Object clone() {
        F f6 = f();
        f6.g(e());
        return f6;
    }

    public final G e() {
        G g8 = new G(this);
        int i10 = this.f55988d;
        int i11 = (i10 & 1) != 1 ? 0 : 1;
        g8.f56004d = this.f55989e;
        if ((i10 & 2) == 2) {
            i11 |= 2;
        }
        g8.f56005e = this.f55990f;
        if ((i10 & 4) == 4) {
            i11 |= 4;
        }
        g8.f56006f = this.f55991g;
        if ((i10 & 8) == 8) {
            i11 |= 8;
        }
        g8.f56007g = this.f55992h;
        if ((i10 & 16) == 16) {
            i11 |= 16;
        }
        g8.f56008h = this.f55993i;
        if ((i10 & 32) == 32) {
            this.f55994j = Collections.unmodifiableList(this.f55994j);
            this.f55988d &= -33;
        }
        g8.f56009i = this.f55994j;
        if ((i10 & 64) == 64) {
            i11 |= 32;
        }
        g8.f56010j = this.f55995k;
        if ((i10 & 128) == 128) {
            i11 |= 64;
        }
        g8.f56011k = this.f55996l;
        if ((this.f55988d & 256) == 256) {
            this.m = Collections.unmodifiableList(this.m);
            this.f55988d &= -257;
        }
        g8.f56012l = this.m;
        if ((this.f55988d & 512) == 512) {
            this.n = Collections.unmodifiableList(this.n);
            this.f55988d &= -513;
        }
        g8.m = this.n;
        if ((i10 & 1024) == 1024) {
            i11 |= 128;
        }
        g8.f56013o = this.f55997o;
        if ((i10 & 2048) == 2048) {
            i11 |= 256;
        }
        g8.f56014p = this.f55998p;
        if ((i10 & 4096) == 4096) {
            i11 |= 512;
        }
        g8.f56015q = this.f55999q;
        if ((this.f55988d & JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE) == 8192) {
            this.f56000r = Collections.unmodifiableList(this.f56000r);
            this.f55988d &= -8193;
        }
        g8.f56016r = this.f56000r;
        g8.f56003c = i11;
        return g8;
    }

    public final void g(G g8) {
        Z z5;
        Q q5;
        Q q10;
        if (g8 == G.u) {
            return;
        }
        int i10 = g8.f56003c;
        if ((i10 & 1) == 1) {
            int i11 = g8.f56004d;
            this.f55988d = 1 | this.f55988d;
            this.f55989e = i11;
        }
        if ((i10 & 2) == 2) {
            int i12 = g8.f56005e;
            this.f55988d = 2 | this.f55988d;
            this.f55990f = i12;
        }
        if ((i10 & 4) == 4) {
            int i13 = g8.f56006f;
            this.f55988d = 4 | this.f55988d;
            this.f55991g = i13;
        }
        if ((i10 & 8) == 8) {
            Q q11 = g8.f56007g;
            if ((this.f55988d & 8) != 8 || (q10 = this.f55992h) == Q.f56081t) {
                this.f55992h = q11;
            } else {
                P p10 = Q.p(q10);
                p10.g(q11);
                this.f55992h = p10.e();
            }
            this.f55988d |= 8;
        }
        if ((g8.f56003c & 16) == 16) {
            int i14 = g8.f56008h;
            this.f55988d = 16 | this.f55988d;
            this.f55993i = i14;
        }
        if (!g8.f56009i.isEmpty()) {
            if (this.f55994j.isEmpty()) {
                this.f55994j = g8.f56009i;
                this.f55988d &= -33;
            } else {
                if ((this.f55988d & 32) != 32) {
                    this.f55994j = new ArrayList(this.f55994j);
                    this.f55988d |= 32;
                }
                this.f55994j.addAll(g8.f56009i);
            }
        }
        if ((g8.f56003c & 32) == 32) {
            Q q12 = g8.f56010j;
            if ((this.f55988d & 64) != 64 || (q5 = this.f55995k) == Q.f56081t) {
                this.f55995k = q12;
            } else {
                P p11 = Q.p(q5);
                p11.g(q12);
                this.f55995k = p11.e();
            }
            this.f55988d |= 64;
        }
        if ((g8.f56003c & 64) == 64) {
            int i15 = g8.f56011k;
            this.f55988d |= 128;
            this.f55996l = i15;
        }
        if (!g8.f56012l.isEmpty()) {
            if (this.m.isEmpty()) {
                this.m = g8.f56012l;
                this.f55988d &= -257;
            } else {
                if ((this.f55988d & 256) != 256) {
                    this.m = new ArrayList(this.m);
                    this.f55988d |= 256;
                }
                this.m.addAll(g8.f56012l);
            }
        }
        if (!g8.m.isEmpty()) {
            if (this.n.isEmpty()) {
                this.n = g8.m;
                this.f55988d &= -513;
            } else {
                if ((this.f55988d & 512) != 512) {
                    this.n = new ArrayList(this.n);
                    this.f55988d |= 512;
                }
                this.n.addAll(g8.m);
            }
        }
        if ((g8.f56003c & 128) == 128) {
            Z z6 = g8.f56013o;
            if ((this.f55988d & 1024) != 1024 || (z5 = this.f55997o) == Z.f56158l) {
                this.f55997o = z6;
            } else {
                Y y6 = new Y();
                Q q13 = Q.f56081t;
                y6.f56154g = q13;
                y6.f56156i = q13;
                y6.f(z5);
                y6.f(z6);
                this.f55997o = y6.e();
            }
            this.f55988d |= 1024;
        }
        int i16 = g8.f56003c;
        if ((i16 & 256) == 256) {
            int i17 = g8.f56014p;
            this.f55988d |= 2048;
            this.f55998p = i17;
        }
        if ((i16 & 512) == 512) {
            int i18 = g8.f56015q;
            this.f55988d |= 4096;
            this.f55999q = i18;
        }
        if (!g8.f56016r.isEmpty()) {
            if (this.f56000r.isEmpty()) {
                this.f56000r = g8.f56016r;
                this.f55988d &= -8193;
            } else {
                if ((this.f55988d & JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE) != 8192) {
                    this.f56000r = new ArrayList(this.f56000r);
                    this.f55988d |= JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE;
                }
                this.f56000r.addAll(g8.f56016r);
            }
        }
        d(g8);
        this.f931a = this.f931a.n(g8.f56002b);
    }
}
