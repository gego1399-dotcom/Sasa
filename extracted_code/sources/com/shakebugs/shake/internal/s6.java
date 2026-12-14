package com.shakebugs.shake.internal;

import com.shakebugs.shake.ShakeScreen;
import com.shakebugs.shake.internal.r6;

/* loaded from: classes4.dex */
public class s6 implements r6.c {

    /* renamed from: a, reason: collision with root package name */
    private final InterfaceC2803w1 f41089a;

    /* renamed from: b, reason: collision with root package name */
    private final u6 f41090b;

    /* renamed from: c, reason: collision with root package name */
    private final y6 f41091c;

    /* renamed from: d, reason: collision with root package name */
    private final g8 f41092d;

    /* renamed from: e, reason: collision with root package name */
    private t6 f41093e;

    public s6(InterfaceC2803w1 interfaceC2803w1, u6 u6Var, y6 y6Var, g8 g8Var) {
        this.f41089a = interfaceC2803w1;
        this.f41090b = u6Var;
        this.f41091c = y6Var;
        this.f41092d = g8Var;
    }

    private void e() {
        if (this.f41091c.c()) {
            return;
        }
        this.f41093e.b();
        this.f41093e.a(this);
    }

    private void g() {
        this.f41093e.a(null);
        this.f41093e.a();
    }

    @Override // com.shakebugs.shake.internal.r6.c
    public void a() {
        d4.a("Right edge pan");
        if (this.f41089a.t() == ShakeScreen.HOME) {
            this.f41092d.a();
        } else if (this.f41089a.t() == ShakeScreen.CHAT) {
            this.f41092d.b();
        } else {
            this.f41092d.a(this.f41089a.p(), true, true);
        }
    }

    public void b() {
        this.f41093e = this.f41090b.a();
    }

    public void c() {
        if (this.f41089a.m()) {
            e();
        } else {
            g();
        }
    }

    public void d() {
        if (this.f41089a.m()) {
            e();
        }
    }

    public void f() {
        g();
    }
}
