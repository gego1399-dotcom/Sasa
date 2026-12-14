package I2;

import android.util.Pair;
import c3.C1550C;
import c3.C1575t;
import c3.C1580y;
import c3.InterfaceC1556I;
import java.io.IOException;

/* loaded from: classes.dex */
public final class i0 implements InterfaceC1556I, O2.f {

    /* renamed from: a, reason: collision with root package name */
    public final k0 f7250a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l0 f7251b;

    public i0(l0 l0Var, k0 k0Var) {
        this.f7251b = l0Var;
        this.f7250a = k0Var;
    }

    @Override // c3.InterfaceC1556I
    public final void a(int i10, C1550C c1550c, C1575t c1575t, C1580y c1580y) {
        Pair g8 = g(i10, c1550c);
        if (g8 != null) {
            this.f7251b.f7276i.c(new f0(this, g8, c1575t, c1580y, 0));
        }
    }

    @Override // c3.InterfaceC1556I
    public final void b(int i10, C1550C c1550c, C1575t c1575t, C1580y c1580y) {
        Pair g8 = g(i10, c1550c);
        if (g8 != null) {
            this.f7251b.f7276i.c(new f0(this, g8, c1575t, c1580y, 1));
        }
    }

    @Override // c3.InterfaceC1556I
    public final void c(int i10, C1550C c1550c, final C1575t c1575t, final C1580y c1580y, final int i11) {
        final Pair g8 = g(i10, c1550c);
        if (g8 != null) {
            this.f7251b.f7276i.c(new Runnable() { // from class: I2.g0
                @Override // java.lang.Runnable
                public final void run() {
                    J2.d dVar = i0.this.f7251b.f7275h;
                    Pair pair = g8;
                    dVar.c(((Integer) pair.first).intValue(), (C1550C) pair.second, c1575t, c1580y, i11);
                }
            });
        }
    }

    @Override // c3.InterfaceC1556I
    public final void d(int i10, C1550C c1550c, C1580y c1580y) {
        Pair g8 = g(i10, c1550c);
        if (g8 != null) {
            this.f7251b.f7276i.c(new e0(this, g8, c1580y, 1));
        }
    }

    @Override // c3.InterfaceC1556I
    public final void e(int i10, C1550C c1550c, C1580y c1580y) {
        Pair g8 = g(i10, c1550c);
        if (g8 != null) {
            this.f7251b.f7276i.c(new e0(this, g8, c1580y, 0));
        }
    }

    @Override // c3.InterfaceC1556I
    public final void f(int i10, C1550C c1550c, final C1575t c1575t, final C1580y c1580y, final IOException iOException, final boolean z5) {
        final Pair g8 = g(i10, c1550c);
        if (g8 != null) {
            this.f7251b.f7276i.c(new Runnable() { // from class: I2.h0
                @Override // java.lang.Runnable
                public final void run() {
                    J2.d dVar = i0.this.f7251b.f7275h;
                    Pair pair = g8;
                    dVar.f(((Integer) pair.first).intValue(), (C1550C) pair.second, c1575t, c1580y, iOException, z5);
                }
            });
        }
    }

    public final Pair g(int i10, C1550C c1550c) {
        C1550C c1550c2;
        k0 k0Var = this.f7250a;
        C1550C c1550c3 = null;
        if (c1550c != null) {
            int i11 = 0;
            while (true) {
                if (i11 >= k0Var.f7264c.size()) {
                    c1550c2 = null;
                    break;
                }
                if (((C1550C) k0Var.f7264c.get(i11)).f23258d == c1550c.f23258d) {
                    Object obj = c1550c.f23255a;
                    Object obj2 = k0Var.f7263b;
                    int i12 = r0.f7337k;
                    c1550c2 = c1550c.a(Pair.create(obj2, obj));
                    break;
                }
                i11++;
            }
            if (c1550c2 == null) {
                return null;
            }
            c1550c3 = c1550c2;
        }
        return Pair.create(Integer.valueOf(i10 + k0Var.f7265d), c1550c3);
    }
}
