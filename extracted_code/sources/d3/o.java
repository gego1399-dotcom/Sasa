package d3;

import F2.D;
import F2.InterfaceC0375h;
import Rj.J;
import V2.r;
import c3.d0;
import k3.F;

/* loaded from: classes3.dex */
public final class o extends AbstractC2850a {

    /* renamed from: o, reason: collision with root package name */
    public final int f41811o;

    /* renamed from: p, reason: collision with root package name */
    public final androidx.media3.common.b f41812p;

    /* renamed from: q, reason: collision with root package name */
    public long f41813q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f41814r;

    public o(InterfaceC0375h interfaceC0375h, F2.l lVar, androidx.media3.common.b bVar, int i10, Object obj, long j10, long j11, long j12, int i11, androidx.media3.common.b bVar2) {
        super(interfaceC0375h, lVar, bVar, i10, obj, j10, j11, -9223372036854775807L, -9223372036854775807L, j12);
        this.f41811o = i11;
        this.f41812p = bVar2;
    }

    @Override // g3.l
    public final void b() {
        D d7 = this.f41772i;
        r rVar = this.m;
        rVar.getClass();
        for (d0 d0Var : (d0[]) rVar.f16521c) {
            if (d0Var.f23413F != 0) {
                d0Var.f23413F = 0L;
                d0Var.f23437z = true;
            }
        }
        F r5 = rVar.r(this.f41811o);
        r5.b(this.f41812p);
        try {
            long d8 = d7.d(this.f41765b.b(this.f41813q));
            if (d8 != -1) {
                d8 += this.f41813q;
            }
            k3.k kVar = new k3.k(this.f41772i, this.f41813q, d8);
            for (int i10 = 0; i10 != -1; i10 = r5.a(kVar, Integer.MAX_VALUE, true)) {
                this.f41813q += i10;
            }
            r5.d(this.f41770g, 1, (int) this.f41813q, 0, null);
            J.h(d7);
            this.f41814r = true;
        } catch (Throwable th2) {
            J.h(d7);
            throw th2;
        }
    }

    @Override // d3.m
    public final boolean c() {
        return this.f41814r;
    }

    @Override // g3.l
    public final void k() {
    }
}
