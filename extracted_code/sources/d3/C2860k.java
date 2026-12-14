package d3;

import F2.D;
import F2.InterfaceC0375h;
import P4.y;
import Rj.J;
import V2.r;
import c3.d0;
import k3.F;
import z2.E;

/* renamed from: d3.k, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2860k extends AbstractC2850a {

    /* renamed from: o, reason: collision with root package name */
    public final int f41800o;

    /* renamed from: p, reason: collision with root package name */
    public final long f41801p;

    /* renamed from: q, reason: collision with root package name */
    public final C2854e f41802q;

    /* renamed from: r, reason: collision with root package name */
    public long f41803r;

    /* renamed from: s, reason: collision with root package name */
    public volatile boolean f41804s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f41805t;

    public C2860k(InterfaceC0375h interfaceC0375h, F2.l lVar, androidx.media3.common.b bVar, int i10, Object obj, long j10, long j11, long j12, long j13, long j14, int i11, long j15, C2854e c2854e) {
        super(interfaceC0375h, lVar, bVar, i10, obj, j10, j11, j12, j13, j14);
        this.f41800o = i11;
        this.f41801p = j15;
        this.f41802q = c2854e;
    }

    @Override // d3.m
    public final long a() {
        return this.f41809j + this.f41800o;
    }

    @Override // g3.l
    public final void b() {
        r rVar = this.m;
        rVar.getClass();
        if (this.f41803r == 0) {
            long j10 = this.f41801p;
            for (d0 d0Var : (d0[]) rVar.f16521c) {
                if (d0Var.f23413F != j10) {
                    d0Var.f23413F = j10;
                    d0Var.f23437z = true;
                }
            }
            C2854e c2854e = this.f41802q;
            long j11 = this.f41740k;
            long j12 = j11 == -9223372036854775807L ? -9223372036854775807L : j11 - this.f41801p;
            long j13 = this.f41741l;
            c2854e.b(rVar, j12, j13 != -9223372036854775807L ? j13 - this.f41801p : -9223372036854775807L);
        }
        try {
            F2.l b7 = this.f41765b.b(this.f41803r);
            D d7 = this.f41772i;
            k3.k kVar = new k3.k(d7, b7.f4847f, d7.d(b7));
            while (!this.f41804s) {
                try {
                    int d8 = this.f41802q.f41754a.d(kVar, C2854e.f41753k);
                    y.x(d8 != 1);
                    if (!(d8 == 0)) {
                        break;
                    }
                } finally {
                    this.f41803r = kVar.f50472d - this.f41765b.f4847f;
                }
            }
            androidx.media3.common.b bVar = this.f41767d;
            String str = bVar.m;
            int i10 = bVar.f21793M;
            int i11 = bVar.f21794N;
            if (E.m(str) && ((i10 > 1 || i11 > 1) && i10 != -1 && i11 != -1)) {
                F r5 = rVar.r(4);
                int i12 = i10 * i11;
                long j14 = (this.f41771h - this.f41770g) / i12;
                for (int i13 = 1; i13 < i12; i13++) {
                    r5.c(0, new C2.y());
                    r5.d(i13 * j14, 0, 0, 0, null);
                }
            }
            J.h(this.f41772i);
            this.f41805t = !this.f41804s;
        } catch (Throwable th2) {
            J.h(this.f41772i);
            throw th2;
        }
    }

    @Override // d3.m
    public final boolean c() {
        return this.f41805t;
    }

    @Override // g3.l
    public final void k() {
        this.f41804s = true;
    }
}
