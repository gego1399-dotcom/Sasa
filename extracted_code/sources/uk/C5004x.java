package uk;

import Ak.AbstractC0105b;
import Ak.AbstractC0115l;
import Ak.AbstractC0116m;
import Ak.AbstractC0120q;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.chromium.net.impl.JavaUploadDataSinkBase;

/* renamed from: uk.x, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C5004x extends AbstractC0116m {

    /* renamed from: d, reason: collision with root package name */
    public int f56409d;

    /* renamed from: e, reason: collision with root package name */
    public int f56410e;

    /* renamed from: f, reason: collision with root package name */
    public int f56411f;

    /* renamed from: g, reason: collision with root package name */
    public int f56412g;

    /* renamed from: h, reason: collision with root package name */
    public Q f56413h;

    /* renamed from: i, reason: collision with root package name */
    public int f56414i;

    /* renamed from: j, reason: collision with root package name */
    public List f56415j;

    /* renamed from: k, reason: collision with root package name */
    public Q f56416k;

    /* renamed from: l, reason: collision with root package name */
    public int f56417l;
    public List m;
    public List n;

    /* renamed from: o, reason: collision with root package name */
    public List f56418o;

    /* renamed from: p, reason: collision with root package name */
    public X f56419p;

    /* renamed from: q, reason: collision with root package name */
    public List f56420q;

    /* renamed from: r, reason: collision with root package name */
    public C4995n f56421r;

    public static C5004x f() {
        C5004x c5004x = new C5004x();
        c5004x.f56410e = 6;
        c5004x.f56411f = 6;
        Q q5 = Q.f56081t;
        c5004x.f56413h = q5;
        List list = Collections.EMPTY_LIST;
        c5004x.f56415j = list;
        c5004x.f56416k = q5;
        c5004x.m = list;
        c5004x.n = list;
        c5004x.f56418o = list;
        c5004x.f56419p = X.f56143g;
        c5004x.f56420q = list;
        c5004x.f56421r = C4995n.f56344e;
        return c5004x;
    }

    @Override // Ak.AbstractC0115l
    public final AbstractC0105b a() {
        C5005y e10 = e();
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
            uk.a r1 = uk.C5005y.f56422v     // Catch: java.lang.Throwable -> Lf Ak.C0122t -> L11
            r1.getClass()     // Catch: java.lang.Throwable -> Lf Ak.C0122t -> L11
            uk.y r1 = new uk.y     // Catch: java.lang.Throwable -> Lf Ak.C0122t -> L11
            r1.<init>(r3, r4)     // Catch: java.lang.Throwable -> Lf Ak.C0122t -> L11
            r2.g(r1)
            return r2
        Lf:
            r3 = move-exception
            goto L19
        L11:
            r3 = move-exception
            Ak.b r4 = r3.f944a     // Catch: java.lang.Throwable -> Lf
            uk.y r4 = (uk.C5005y) r4     // Catch: java.lang.Throwable -> Lf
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
        throw new UnsupportedOperationException("Method not decompiled: uk.C5004x.b(Ak.f, Ak.j):Ak.l");
    }

    @Override // Ak.AbstractC0115l
    public final /* bridge */ /* synthetic */ AbstractC0115l c(AbstractC0120q abstractC0120q) {
        g((C5005y) abstractC0120q);
        return this;
    }

    public final Object clone() {
        C5004x f6 = f();
        f6.g(e());
        return f6;
    }

    public final C5005y e() {
        C5005y c5005y = new C5005y(this);
        int i10 = this.f56409d;
        int i11 = (i10 & 1) != 1 ? 0 : 1;
        c5005y.f56425d = this.f56410e;
        if ((i10 & 2) == 2) {
            i11 |= 2;
        }
        c5005y.f56426e = this.f56411f;
        if ((i10 & 4) == 4) {
            i11 |= 4;
        }
        c5005y.f56427f = this.f56412g;
        if ((i10 & 8) == 8) {
            i11 |= 8;
        }
        c5005y.f56428g = this.f56413h;
        if ((i10 & 16) == 16) {
            i11 |= 16;
        }
        c5005y.f56429h = this.f56414i;
        if ((i10 & 32) == 32) {
            this.f56415j = Collections.unmodifiableList(this.f56415j);
            this.f56409d &= -33;
        }
        c5005y.f56430i = this.f56415j;
        if ((i10 & 64) == 64) {
            i11 |= 32;
        }
        c5005y.f56431j = this.f56416k;
        if ((i10 & 128) == 128) {
            i11 |= 64;
        }
        c5005y.f56432k = this.f56417l;
        if ((this.f56409d & 256) == 256) {
            this.m = Collections.unmodifiableList(this.m);
            this.f56409d &= -257;
        }
        c5005y.f56433l = this.m;
        if ((this.f56409d & 512) == 512) {
            this.n = Collections.unmodifiableList(this.n);
            this.f56409d &= -513;
        }
        c5005y.m = this.n;
        if ((this.f56409d & 1024) == 1024) {
            this.f56418o = Collections.unmodifiableList(this.f56418o);
            this.f56409d &= -1025;
        }
        c5005y.f56434o = this.f56418o;
        if ((i10 & 2048) == 2048) {
            i11 |= 128;
        }
        c5005y.f56435p = this.f56419p;
        if ((this.f56409d & 4096) == 4096) {
            this.f56420q = Collections.unmodifiableList(this.f56420q);
            this.f56409d &= -4097;
        }
        c5005y.f56436q = this.f56420q;
        if ((i10 & JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE) == 8192) {
            i11 |= 256;
        }
        c5005y.f56437r = this.f56421r;
        c5005y.f56424c = i11;
        return c5005y;
    }

    public final void g(C5005y c5005y) {
        C4995n c4995n;
        X x10;
        Q q5;
        Q q10;
        if (c5005y == C5005y.u) {
            return;
        }
        int i10 = c5005y.f56424c;
        if ((i10 & 1) == 1) {
            int i11 = c5005y.f56425d;
            this.f56409d = 1 | this.f56409d;
            this.f56410e = i11;
        }
        if ((i10 & 2) == 2) {
            int i12 = c5005y.f56426e;
            this.f56409d = 2 | this.f56409d;
            this.f56411f = i12;
        }
        if ((i10 & 4) == 4) {
            int i13 = c5005y.f56427f;
            this.f56409d = 4 | this.f56409d;
            this.f56412g = i13;
        }
        if ((i10 & 8) == 8) {
            Q q11 = c5005y.f56428g;
            if ((this.f56409d & 8) != 8 || (q10 = this.f56413h) == Q.f56081t) {
                this.f56413h = q11;
            } else {
                P p10 = Q.p(q10);
                p10.g(q11);
                this.f56413h = p10.e();
            }
            this.f56409d |= 8;
        }
        if ((c5005y.f56424c & 16) == 16) {
            int i14 = c5005y.f56429h;
            this.f56409d = 16 | this.f56409d;
            this.f56414i = i14;
        }
        if (!c5005y.f56430i.isEmpty()) {
            if (this.f56415j.isEmpty()) {
                this.f56415j = c5005y.f56430i;
                this.f56409d &= -33;
            } else {
                if ((this.f56409d & 32) != 32) {
                    this.f56415j = new ArrayList(this.f56415j);
                    this.f56409d |= 32;
                }
                this.f56415j.addAll(c5005y.f56430i);
            }
        }
        if ((c5005y.f56424c & 32) == 32) {
            Q q12 = c5005y.f56431j;
            if ((this.f56409d & 64) != 64 || (q5 = this.f56416k) == Q.f56081t) {
                this.f56416k = q12;
            } else {
                P p11 = Q.p(q5);
                p11.g(q12);
                this.f56416k = p11.e();
            }
            this.f56409d |= 64;
        }
        if ((c5005y.f56424c & 64) == 64) {
            int i15 = c5005y.f56432k;
            this.f56409d |= 128;
            this.f56417l = i15;
        }
        if (!c5005y.f56433l.isEmpty()) {
            if (this.m.isEmpty()) {
                this.m = c5005y.f56433l;
                this.f56409d &= -257;
            } else {
                if ((this.f56409d & 256) != 256) {
                    this.m = new ArrayList(this.m);
                    this.f56409d |= 256;
                }
                this.m.addAll(c5005y.f56433l);
            }
        }
        if (!c5005y.m.isEmpty()) {
            if (this.n.isEmpty()) {
                this.n = c5005y.m;
                this.f56409d &= -513;
            } else {
                if ((this.f56409d & 512) != 512) {
                    this.n = new ArrayList(this.n);
                    this.f56409d |= 512;
                }
                this.n.addAll(c5005y.m);
            }
        }
        if (!c5005y.f56434o.isEmpty()) {
            if (this.f56418o.isEmpty()) {
                this.f56418o = c5005y.f56434o;
                this.f56409d &= -1025;
            } else {
                if ((this.f56409d & 1024) != 1024) {
                    this.f56418o = new ArrayList(this.f56418o);
                    this.f56409d |= 1024;
                }
                this.f56418o.addAll(c5005y.f56434o);
            }
        }
        if ((c5005y.f56424c & 128) == 128) {
            X x11 = c5005y.f56435p;
            if ((this.f56409d & 2048) != 2048 || (x10 = this.f56419p) == X.f56143g) {
                this.f56419p = x11;
            } else {
                C4987f g8 = X.g(x10);
                g8.j(x11);
                this.f56419p = g8.f();
            }
            this.f56409d |= 2048;
        }
        if (!c5005y.f56436q.isEmpty()) {
            if (this.f56420q.isEmpty()) {
                this.f56420q = c5005y.f56436q;
                this.f56409d &= -4097;
            } else {
                if ((this.f56409d & 4096) != 4096) {
                    this.f56420q = new ArrayList(this.f56420q);
                    this.f56409d |= 4096;
                }
                this.f56420q.addAll(c5005y.f56436q);
            }
        }
        if ((c5005y.f56424c & 256) == 256) {
            C4995n c4995n2 = c5005y.f56437r;
            if ((this.f56409d & JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE) != 8192 || (c4995n = this.f56421r) == C4995n.f56344e) {
                this.f56421r = c4995n2;
            } else {
                C4994m c4994m = new C4994m(0);
                c4994m.f56343d = Collections.EMPTY_LIST;
                c4994m.h(c4995n);
                c4994m.h(c4995n2);
                this.f56421r = c4994m.d();
            }
            this.f56409d |= JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE;
        }
        d(c5005y);
        this.f931a = this.f931a.n(c5005y.f56423b);
    }
}
