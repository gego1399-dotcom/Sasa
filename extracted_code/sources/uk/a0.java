package uk;

import Ak.AbstractC0105b;
import Ak.AbstractC0115l;
import Ak.AbstractC0120q;

/* loaded from: classes4.dex */
public final class a0 extends AbstractC0115l implements Ak.y {

    /* renamed from: b, reason: collision with root package name */
    public int f56170b;

    /* renamed from: c, reason: collision with root package name */
    public int f56171c;

    /* renamed from: d, reason: collision with root package name */
    public int f56172d;

    /* renamed from: e, reason: collision with root package name */
    public b0 f56173e;

    /* renamed from: f, reason: collision with root package name */
    public int f56174f;

    /* renamed from: g, reason: collision with root package name */
    public int f56175g;

    /* renamed from: h, reason: collision with root package name */
    public c0 f56176h;

    public static a0 e() {
        a0 a0Var = new a0();
        a0Var.f56173e = b0.ERROR;
        a0Var.f56176h = c0.LANGUAGE_VERSION;
        return a0Var;
    }

    @Override // Ak.AbstractC0115l
    public final AbstractC0105b a() {
        d0 d7 = d();
        d7.isInitialized();
        return d7;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x001b  */
    @Override // Ak.AbstractC0115l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final Ak.AbstractC0115l b(Ak.C0109f r2, Ak.C0113j r3) {
        /*
            r1 = this;
            r3 = 0
            uk.a r0 = uk.d0.f56227l     // Catch: java.lang.Throwable -> Lf Ak.C0122t -> L11
            r0.getClass()     // Catch: java.lang.Throwable -> Lf Ak.C0122t -> L11
            uk.d0 r0 = new uk.d0     // Catch: java.lang.Throwable -> Lf Ak.C0122t -> L11
            r0.<init>(r2)     // Catch: java.lang.Throwable -> Lf Ak.C0122t -> L11
            r1.f(r0)
            return r1
        Lf:
            r2 = move-exception
            goto L19
        L11:
            r2 = move-exception
            Ak.b r0 = r2.f944a     // Catch: java.lang.Throwable -> Lf
            uk.d0 r0 = (uk.d0) r0     // Catch: java.lang.Throwable -> Lf
            throw r2     // Catch: java.lang.Throwable -> L17
        L17:
            r2 = move-exception
            r3 = r0
        L19:
            if (r3 == 0) goto L1e
            r1.f(r3)
        L1e:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: uk.a0.b(Ak.f, Ak.j):Ak.l");
    }

    @Override // Ak.AbstractC0115l
    public final /* bridge */ /* synthetic */ AbstractC0115l c(AbstractC0120q abstractC0120q) {
        f((d0) abstractC0120q);
        return this;
    }

    public final Object clone() {
        a0 e10 = e();
        e10.f(d());
        return e10;
    }

    public final d0 d() {
        d0 d0Var = new d0(this);
        int i10 = this.f56170b;
        int i11 = (i10 & 1) != 1 ? 0 : 1;
        d0Var.f56230c = this.f56171c;
        if ((i10 & 2) == 2) {
            i11 |= 2;
        }
        d0Var.f56231d = this.f56172d;
        if ((i10 & 4) == 4) {
            i11 |= 4;
        }
        d0Var.f56232e = this.f56173e;
        if ((i10 & 8) == 8) {
            i11 |= 8;
        }
        d0Var.f56233f = this.f56174f;
        if ((i10 & 16) == 16) {
            i11 |= 16;
        }
        d0Var.f56234g = this.f56175g;
        if ((i10 & 32) == 32) {
            i11 |= 32;
        }
        d0Var.f56235h = this.f56176h;
        d0Var.f56229b = i11;
        return d0Var;
    }

    public final void f(d0 d0Var) {
        if (d0Var == d0.f56226k) {
            return;
        }
        int i10 = d0Var.f56229b;
        if ((i10 & 1) == 1) {
            int i11 = d0Var.f56230c;
            this.f56170b = 1 | this.f56170b;
            this.f56171c = i11;
        }
        if ((i10 & 2) == 2) {
            int i12 = d0Var.f56231d;
            this.f56170b = 2 | this.f56170b;
            this.f56172d = i12;
        }
        if ((i10 & 4) == 4) {
            b0 b0Var = d0Var.f56232e;
            b0Var.getClass();
            this.f56170b = 4 | this.f56170b;
            this.f56173e = b0Var;
        }
        int i13 = d0Var.f56229b;
        if ((i13 & 8) == 8) {
            int i14 = d0Var.f56233f;
            this.f56170b = 8 | this.f56170b;
            this.f56174f = i14;
        }
        if ((i13 & 16) == 16) {
            int i15 = d0Var.f56234g;
            this.f56170b = 16 | this.f56170b;
            this.f56175g = i15;
        }
        if ((i13 & 32) == 32) {
            c0 c0Var = d0Var.f56235h;
            c0Var.getClass();
            this.f56170b = 32 | this.f56170b;
            this.f56176h = c0Var;
        }
        this.f931a = this.f931a.n(d0Var.f56228a);
    }
}
