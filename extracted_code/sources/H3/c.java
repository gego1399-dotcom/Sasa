package H3;

import C2.P;
import P4.y;
import hd.C3584p;
import hd.F;
import hd.J;
import hd.j0;
import hd.l0;
import java.util.List;

/* loaded from: classes3.dex */
public final class c implements e {

    /* renamed from: c, reason: collision with root package name */
    public static final C3584p f6129c = new C3584p(new a(2), j0.f46294a);

    /* renamed from: a, reason: collision with root package name */
    public final J f6130a;

    /* renamed from: b, reason: collision with root package name */
    public final long[] f6131b;

    /* JADX WARN: Removed duplicated region for block: B:45:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0111 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public c(hd.l0 r19) {
        /*
            Method dump skipped, instructions count: 285
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: H3.c.<init>(hd.l0):void");
    }

    @Override // H3.e
    public final int c(long j10) {
        int b7 = P.b(this.f6131b, j10, false);
        if (b7 < this.f6130a.size()) {
            return b7;
        }
        return -1;
    }

    @Override // H3.e
    public final List f(long j10) {
        int f6 = P.f(this.f6131b, j10, false);
        if (f6 != -1) {
            return (J) this.f6130a.get(f6);
        }
        F f10 = J.f46228b;
        return l0.f46302e;
    }

    @Override // H3.e
    public final long i(int i10) {
        y.k(i10 < this.f6130a.size());
        return this.f6131b[i10];
    }

    @Override // H3.e
    public final int n() {
        return this.f6130a.size();
    }
}
