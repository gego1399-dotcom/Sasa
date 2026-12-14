package com.shakebugs.shake.internal;

import com.shakebugs.shake.ShakeScreen;
import com.shakebugs.shake.internal.x7;

/* loaded from: classes4.dex */
public class a8 implements x7.a {

    /* renamed from: a, reason: collision with root package name */
    private final InterfaceC2803w1 f40303a;

    /* renamed from: b, reason: collision with root package name */
    private final r7 f40304b;

    /* renamed from: c, reason: collision with root package name */
    private final y6 f40305c;

    /* renamed from: d, reason: collision with root package name */
    private final g8 f40306d;

    /* renamed from: e, reason: collision with root package name */
    private final y7 f40307e;

    /* renamed from: f, reason: collision with root package name */
    private x7 f40308f;

    public a8(InterfaceC2803w1 interfaceC2803w1, r7 r7Var, y6 y6Var, g8 g8Var, y7 y7Var) {
        this.f40303a = interfaceC2803w1;
        this.f40304b = r7Var;
        this.f40305c = y6Var;
        this.f40306d = g8Var;
        this.f40307e = y7Var;
    }

    private void e() {
        if (this.f40305c.c()) {
            return;
        }
        this.f40308f.a(this.f40304b);
    }

    private void g() {
        this.f40308f.a();
    }

    @Override // com.shakebugs.shake.internal.x7.a
    public void a() {
        if (this.f40303a.g()) {
            if (this.f40303a.t() == ShakeScreen.HOME) {
                this.f40306d.a();
            } else if (this.f40303a.t() == ShakeScreen.CHAT) {
                this.f40306d.b();
            } else {
                this.f40306d.a(this.f40303a.p(), true, true);
            }
        }
    }

    public void b() {
        this.f40308f = this.f40307e.a(this);
    }

    public void c() {
        if (this.f40303a.g()) {
            e();
        } else {
            g();
        }
    }

    public void d() {
        if (this.f40303a.g()) {
            e();
        }
    }

    public void f() {
        g();
    }

    public void a(double d7) {
        this.f40308f.b(d7);
    }
}
