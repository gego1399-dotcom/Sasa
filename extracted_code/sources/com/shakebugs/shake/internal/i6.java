package com.shakebugs.shake.internal;

import com.shakebugs.shake.ShakeScreen;
import com.shakebugs.shake.internal.h6;

/* loaded from: classes4.dex */
public class i6 implements h6.h {

    /* renamed from: a, reason: collision with root package name */
    private final InterfaceC2803w1 f40671a;

    /* renamed from: b, reason: collision with root package name */
    private final k6 f40672b;

    /* renamed from: c, reason: collision with root package name */
    private final y6 f40673c;

    /* renamed from: d, reason: collision with root package name */
    private final g8 f40674d;

    /* renamed from: e, reason: collision with root package name */
    private final a7 f40675e;

    /* renamed from: f, reason: collision with root package name */
    private j6 f40676f;

    public i6(InterfaceC2803w1 interfaceC2803w1, k6 k6Var, y6 y6Var, g8 g8Var, a7 a7Var) {
        this.f40671a = interfaceC2803w1;
        this.f40672b = k6Var;
        this.f40673c = y6Var;
        this.f40674d = g8Var;
        this.f40675e = a7Var;
    }

    private void c() {
        j6 j6Var = this.f40676f;
        if (j6Var != null) {
            j6Var.a();
            this.f40676f = null;
        }
    }

    private j6 d() {
        if (this.f40676f == null) {
            this.f40676f = this.f40672b.a();
        }
        return this.f40676f;
    }

    @Override // com.shakebugs.shake.internal.h6.h
    public void a() {
        if (this.f40675e.b()) {
            this.f40674d.a(false, true, false);
            return;
        }
        AbstractC2792t0.e(true);
        this.f40675e.d();
        g();
    }

    @Override // com.shakebugs.shake.internal.h6.h
    public void b() {
        d4.a("Bubble pressed");
        if (AbstractC2792t0.n()) {
            this.f40674d.a(true, false, false);
            return;
        }
        if (this.f40671a.t() == ShakeScreen.HOME) {
            this.f40674d.a();
        } else if (this.f40671a.t() == ShakeScreen.CHAT) {
            this.f40674d.b();
        } else {
            this.f40674d.a(this.f40671a.p(), true, true);
        }
    }

    public void e() {
        j6 j6Var = this.f40676f;
        if (j6Var != null) {
            j6Var.a(null);
            a(this.f40671a.j(), this.f40671a.l(), this.f40671a.f());
        }
    }

    public void f() {
        boolean j10 = this.f40671a.j();
        boolean l10 = this.f40671a.l();
        boolean f6 = this.f40671a.f();
        if (j10 || l10 || f6) {
            a(j10, l10, f6);
        } else {
            c();
        }
    }

    public void g() {
        boolean j10 = this.f40671a.j();
        boolean l10 = this.f40671a.l();
        boolean f6 = this.f40671a.f();
        if (j10 || l10 || f6) {
            a(j10, l10, f6);
        }
    }

    public void h() {
        c();
    }

    @Override // com.shakebugs.shake.internal.h6.h
    public void a(float f6, float f10) {
        this.f40676f.a(f6, f10);
    }

    private void a(boolean z5, boolean z6, boolean z10) {
        if (this.f40673c.c()) {
            return;
        }
        try {
            j6 d7 = d();
            if (!d7.b()) {
                if (d7.b(z5, z6, z10)) {
                    d7.a(this);
                    return;
                }
                return;
            }
            d7.a(z5, z6, z10);
        } catch (IllegalStateException e10) {
            d4.a("Failed attaching shake button", e10);
        }
    }
}
