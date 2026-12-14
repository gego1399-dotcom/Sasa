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
public final class P extends AbstractC0116m {

    /* renamed from: d, reason: collision with root package name */
    public int f56068d;

    /* renamed from: e, reason: collision with root package name */
    public List f56069e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f56070f;

    /* renamed from: g, reason: collision with root package name */
    public int f56071g;

    /* renamed from: h, reason: collision with root package name */
    public Q f56072h;

    /* renamed from: i, reason: collision with root package name */
    public int f56073i;

    /* renamed from: j, reason: collision with root package name */
    public int f56074j;

    /* renamed from: k, reason: collision with root package name */
    public int f56075k;

    /* renamed from: l, reason: collision with root package name */
    public int f56076l;
    public int m;
    public Q n;

    /* renamed from: o, reason: collision with root package name */
    public int f56077o;

    /* renamed from: p, reason: collision with root package name */
    public Q f56078p;

    /* renamed from: q, reason: collision with root package name */
    public int f56079q;

    /* renamed from: r, reason: collision with root package name */
    public int f56080r;

    public static P f() {
        P p10 = new P();
        p10.f56069e = Collections.EMPTY_LIST;
        Q q5 = Q.f56081t;
        p10.f56072h = q5;
        p10.n = q5;
        p10.f56078p = q5;
        return p10;
    }

    @Override // Ak.AbstractC0115l
    public final AbstractC0105b a() {
        Q e10 = e();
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
            uk.a r1 = uk.Q.u     // Catch: java.lang.Throwable -> Lf Ak.C0122t -> L11
            r1.getClass()     // Catch: java.lang.Throwable -> Lf Ak.C0122t -> L11
            uk.Q r1 = new uk.Q     // Catch: java.lang.Throwable -> Lf Ak.C0122t -> L11
            r1.<init>(r3, r4)     // Catch: java.lang.Throwable -> Lf Ak.C0122t -> L11
            r2.g(r1)
            return r2
        Lf:
            r3 = move-exception
            goto L19
        L11:
            r3 = move-exception
            Ak.b r4 = r3.f944a     // Catch: java.lang.Throwable -> Lf
            uk.Q r4 = (uk.Q) r4     // Catch: java.lang.Throwable -> Lf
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
        throw new UnsupportedOperationException("Method not decompiled: uk.P.b(Ak.f, Ak.j):Ak.l");
    }

    @Override // Ak.AbstractC0115l
    public final /* bridge */ /* synthetic */ AbstractC0115l c(AbstractC0120q abstractC0120q) {
        g((Q) abstractC0120q);
        return this;
    }

    public final Object clone() {
        P f6 = f();
        f6.g(e());
        return f6;
    }

    public final Q e() {
        Q q5 = new Q(this);
        int i10 = this.f56068d;
        if ((i10 & 1) == 1) {
            this.f56069e = Collections.unmodifiableList(this.f56069e);
            this.f56068d &= -2;
        }
        q5.f56084d = this.f56069e;
        int i11 = (i10 & 2) != 2 ? 0 : 1;
        q5.f56085e = this.f56070f;
        if ((i10 & 4) == 4) {
            i11 |= 2;
        }
        q5.f56086f = this.f56071g;
        if ((i10 & 8) == 8) {
            i11 |= 4;
        }
        q5.f56087g = this.f56072h;
        if ((i10 & 16) == 16) {
            i11 |= 8;
        }
        q5.f56088h = this.f56073i;
        if ((i10 & 32) == 32) {
            i11 |= 16;
        }
        q5.f56089i = this.f56074j;
        if ((i10 & 64) == 64) {
            i11 |= 32;
        }
        q5.f56090j = this.f56075k;
        if ((i10 & 128) == 128) {
            i11 |= 64;
        }
        q5.f56091k = this.f56076l;
        if ((i10 & 256) == 256) {
            i11 |= 128;
        }
        q5.f56092l = this.m;
        if ((i10 & 512) == 512) {
            i11 |= 256;
        }
        q5.m = this.n;
        if ((i10 & 1024) == 1024) {
            i11 |= 512;
        }
        q5.n = this.f56077o;
        if ((i10 & 2048) == 2048) {
            i11 |= 1024;
        }
        q5.f56093o = this.f56078p;
        if ((i10 & 4096) == 4096) {
            i11 |= 2048;
        }
        q5.f56094p = this.f56079q;
        if ((i10 & JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE) == 8192) {
            i11 |= 4096;
        }
        q5.f56095q = this.f56080r;
        q5.f56083c = i11;
        return q5;
    }

    public final P g(Q q5) {
        Q q10;
        Q q11;
        Q q12;
        Q q13 = Q.f56081t;
        if (q5 == q13) {
            return this;
        }
        if (!q5.f56084d.isEmpty()) {
            if (this.f56069e.isEmpty()) {
                this.f56069e = q5.f56084d;
                this.f56068d &= -2;
            } else {
                if ((this.f56068d & 1) != 1) {
                    this.f56069e = new ArrayList(this.f56069e);
                    this.f56068d |= 1;
                }
                this.f56069e.addAll(q5.f56084d);
            }
        }
        int i10 = q5.f56083c;
        if ((i10 & 1) == 1) {
            boolean z5 = q5.f56085e;
            this.f56068d |= 2;
            this.f56070f = z5;
        }
        if ((i10 & 2) == 2) {
            int i11 = q5.f56086f;
            this.f56068d |= 4;
            this.f56071g = i11;
        }
        if ((i10 & 4) == 4) {
            Q q14 = q5.f56087g;
            if ((this.f56068d & 8) != 8 || (q12 = this.f56072h) == q13) {
                this.f56072h = q14;
            } else {
                P p10 = Q.p(q12);
                p10.g(q14);
                this.f56072h = p10.e();
            }
            this.f56068d |= 8;
        }
        if ((q5.f56083c & 8) == 8) {
            int i12 = q5.f56088h;
            this.f56068d |= 16;
            this.f56073i = i12;
        }
        if (q5.n()) {
            int i13 = q5.f56089i;
            this.f56068d |= 32;
            this.f56074j = i13;
        }
        int i14 = q5.f56083c;
        if ((i14 & 32) == 32) {
            int i15 = q5.f56090j;
            this.f56068d |= 64;
            this.f56075k = i15;
        }
        if ((i14 & 64) == 64) {
            int i16 = q5.f56091k;
            this.f56068d |= 128;
            this.f56076l = i16;
        }
        if ((i14 & 128) == 128) {
            int i17 = q5.f56092l;
            this.f56068d |= 256;
            this.m = i17;
        }
        if ((i14 & 256) == 256) {
            Q q15 = q5.m;
            if ((this.f56068d & 512) != 512 || (q11 = this.n) == q13) {
                this.n = q15;
            } else {
                P p11 = Q.p(q11);
                p11.g(q15);
                this.n = p11.e();
            }
            this.f56068d |= 512;
        }
        int i18 = q5.f56083c;
        if ((i18 & 512) == 512) {
            int i19 = q5.n;
            this.f56068d |= 1024;
            this.f56077o = i19;
        }
        if ((i18 & 1024) == 1024) {
            Q q16 = q5.f56093o;
            if ((this.f56068d & 2048) != 2048 || (q10 = this.f56078p) == q13) {
                this.f56078p = q16;
            } else {
                P p12 = Q.p(q10);
                p12.g(q16);
                this.f56078p = p12.e();
            }
            this.f56068d |= 2048;
        }
        int i20 = q5.f56083c;
        if ((i20 & 2048) == 2048) {
            int i21 = q5.f56094p;
            this.f56068d |= 4096;
            this.f56079q = i21;
        }
        if ((i20 & 4096) == 4096) {
            int i22 = q5.f56095q;
            this.f56068d |= JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE;
            this.f56080r = i22;
        }
        d(q5);
        this.f931a = this.f931a.n(q5.f56082b);
        return this;
    }
}
