package c3;

import java.util.List;

/* renamed from: c3.n, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1570n implements g0 {

    /* renamed from: a, reason: collision with root package name */
    public final hd.l0 f23486a;

    /* renamed from: b, reason: collision with root package name */
    public long f23487b;

    public C1570n(List list, List list2) {
        hd.E z5 = hd.J.z();
        P4.y.k(list.size() == list2.size());
        for (int i10 = 0; i10 < list.size(); i10++) {
            z5.b(new C1569m((g0) list.get(i10), (List) list2.get(i10)));
        }
        this.f23486a = z5.g();
        this.f23487b = -9223372036854775807L;
    }

    @Override // c3.g0
    public final boolean c(I2.W w6) {
        boolean z5;
        boolean z6 = false;
        do {
            long d7 = d();
            if (d7 == Long.MIN_VALUE) {
                return z6;
            }
            int i10 = 0;
            z5 = false;
            while (true) {
                hd.l0 l0Var = this.f23486a;
                if (i10 >= l0Var.f46304d) {
                    break;
                }
                long d8 = ((C1569m) l0Var.get(i10)).f23483a.d();
                boolean z10 = d8 != Long.MIN_VALUE && d8 <= w6.f7108a;
                if (d8 == d7 || z10) {
                    z5 |= ((C1569m) l0Var.get(i10)).f23483a.c(w6);
                }
                i10++;
            }
            z6 |= z5;
        } while (z5);
        return z6;
    }

    @Override // c3.g0
    public final long d() {
        int i10 = 0;
        long j10 = Long.MAX_VALUE;
        while (true) {
            hd.l0 l0Var = this.f23486a;
            if (i10 >= l0Var.f46304d) {
                break;
            }
            long d7 = ((C1569m) l0Var.get(i10)).f23483a.d();
            if (d7 != Long.MIN_VALUE) {
                j10 = Math.min(j10, d7);
            }
            i10++;
        }
        if (j10 == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        return j10;
    }

    @Override // c3.g0
    public final boolean isLoading() {
        int i10 = 0;
        while (true) {
            hd.l0 l0Var = this.f23486a;
            if (i10 >= l0Var.f46304d) {
                return false;
            }
            if (((C1569m) l0Var.get(i10)).f23483a.isLoading()) {
                return true;
            }
            i10++;
        }
    }

    @Override // c3.g0
    public final long s() {
        int i10 = 0;
        long j10 = Long.MAX_VALUE;
        long j11 = Long.MAX_VALUE;
        while (true) {
            hd.l0 l0Var = this.f23486a;
            if (i10 >= l0Var.f46304d) {
                break;
            }
            C1569m c1569m = (C1569m) l0Var.get(i10);
            long s6 = c1569m.f23483a.s();
            hd.J j12 = c1569m.f23484b;
            if ((j12.contains(1) || j12.contains(2) || j12.contains(4)) && s6 != Long.MIN_VALUE) {
                j10 = Math.min(j10, s6);
            }
            if (s6 != Long.MIN_VALUE) {
                j11 = Math.min(j11, s6);
            }
            i10++;
        }
        if (j10 != Long.MAX_VALUE) {
            this.f23487b = j10;
            return j10;
        }
        if (j11 == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        long j13 = this.f23487b;
        return j13 != -9223372036854775807L ? j13 : j11;
    }

    @Override // c3.g0
    public final void v(long j10) {
        int i10 = 0;
        while (true) {
            hd.l0 l0Var = this.f23486a;
            if (i10 >= l0Var.f46304d) {
                return;
            }
            ((C1569m) l0Var.get(i10)).v(j10);
            i10++;
        }
    }
}
