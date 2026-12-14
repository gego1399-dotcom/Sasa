package com.shakebugs.shake.internal;

import com.shakebugs.shake.internal.m8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class i7 implements m8.a {

    /* renamed from: a, reason: collision with root package name */
    private final n8 f40677a;

    /* renamed from: b, reason: collision with root package name */
    private final InterfaceC2803w1 f40678b;

    /* renamed from: c, reason: collision with root package name */
    private final y6 f40679c;

    /* renamed from: d, reason: collision with root package name */
    private final h7 f40680d;

    /* renamed from: e, reason: collision with root package name */
    private m8 f40681e;

    public i7(n8 shootWatchFactory, InterfaceC2803w1 featureFlagProvider, y6 screenProvider, h7 screenshotEventHandler) {
        Intrinsics.d(shootWatchFactory, "shootWatchFactory");
        Intrinsics.d(featureFlagProvider, "featureFlagProvider");
        Intrinsics.d(screenProvider, "screenProvider");
        Intrinsics.d(screenshotEventHandler, "screenshotEventHandler");
        this.f40677a = shootWatchFactory;
        this.f40678b = featureFlagProvider;
        this.f40679c = screenProvider;
        this.f40680d = screenshotEventHandler;
    }

    @Override // com.shakebugs.shake.internal.m8.a
    public void a() {
        this.f40680d.a();
    }

    public void b() {
        this.f40681e = this.f40677a.a(this);
    }

    public void c() {
        if (this.f40678b.s()) {
            d();
        } else {
            e();
        }
    }

    public void d() {
        m8 m8Var;
        if (!this.f40678b.s() || this.f40679c.c() || (m8Var = this.f40681e) == null) {
            return;
        }
        m8Var.a();
    }

    public void e() {
        m8 m8Var = this.f40681e;
        if (m8Var != null) {
            m8Var.b();
        }
    }
}
