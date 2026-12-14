package Qg;

import androidx.lifecycle.C1351z;
import androidx.lifecycle.EnumC1343q;
import androidx.lifecycle.InterfaceC1349x;
import androidx.lifecycle.m0;
import androidx.lifecycle.n0;
import androidx.lifecycle.r;
import i4.q;
import o4.C4488a;

/* loaded from: classes4.dex */
public final class j implements InterfaceC1349x, n0, m4.f {

    /* renamed from: a, reason: collision with root package name */
    public final C1351z f12944a = new C1351z(this, true);

    /* renamed from: b, reason: collision with root package name */
    public final m0 f12945b = new m0();

    /* renamed from: c, reason: collision with root package name */
    public final m4.e f12946c = new m4.e(new C4488a(this, new q(2, this)));

    /* renamed from: d, reason: collision with root package name */
    public boolean f12947d;

    public final void a() {
        this.f12944a.h(EnumC1343q.f21740a);
        this.f12945b.a();
    }

    @Override // androidx.lifecycle.InterfaceC1349x
    public final r getLifecycle() {
        return this.f12944a;
    }

    @Override // m4.f
    public final m4.d getSavedStateRegistry() {
        return this.f12946c.f51642b;
    }

    @Override // androidx.lifecycle.n0
    public final m0 getViewModelStore() {
        return this.f12945b;
    }
}
