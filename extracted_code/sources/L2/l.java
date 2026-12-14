package L2;

import a3.C1120b;
import d3.AbstractC2851b;

/* loaded from: classes3.dex */
public final class l extends AbstractC2851b {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f9626d = 0;

    /* renamed from: e, reason: collision with root package name */
    public final Object f9627e;

    public l(C1120b c1120b, int i10) {
        super(i10, c1120b.f19755k - 1);
        this.f9627e = c1120b;
    }

    @Override // d3.n
    public final long c() {
        switch (this.f9626d) {
            case 0:
                a();
                return ((k) this.f9627e).e(this.f41744c);
            default:
                a();
                C1120b c1120b = (C1120b) this.f9627e;
                return c1120b.f19757o[(int) this.f41744c];
        }
    }

    @Override // d3.n
    public final long d() {
        switch (this.f9626d) {
            case 0:
                a();
                return ((k) this.f9627e).d(this.f41744c);
            default:
                return ((C1120b) this.f9627e).c((int) this.f41744c) + c();
        }
    }

    public l(k kVar, long j10, long j11) {
        super(j10, j11);
        this.f9627e = kVar;
    }
}
