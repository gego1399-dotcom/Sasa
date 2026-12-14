package com.shakebugs.shake.internal;

import com.shakebugs.shake.internal.helpers.BackgroundObserver;

/* loaded from: classes4.dex */
public class z8 implements InterfaceC2787s {

    /* renamed from: a, reason: collision with root package name */
    private final b9 f41512a;

    /* renamed from: b, reason: collision with root package name */
    private final BackgroundObserver f41513b;

    public z8(b9 b9Var, BackgroundObserver backgroundObserver) {
        this.f41512a = b9Var;
        this.f41513b = backgroundObserver;
    }

    @Override // com.shakebugs.shake.internal.InterfaceC2787s
    public void a() {
        this.f41512a.c();
    }

    @Override // com.shakebugs.shake.internal.InterfaceC2787s
    public void b() {
        this.f41512a.b();
    }

    public void c() {
        this.f41513b.a(this);
        this.f41513b.a();
    }
}
