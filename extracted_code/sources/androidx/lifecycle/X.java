package androidx.lifecycle;

import T0.C0937x0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class X implements InterfaceC1347v, AutoCloseable {

    /* renamed from: a, reason: collision with root package name */
    public final String f21694a;

    /* renamed from: b, reason: collision with root package name */
    public final V f21695b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f21696c;

    public X(String str, V v10) {
        this.f21694a = str;
        this.f21695b = v10;
    }

    @Override // androidx.lifecycle.InterfaceC1347v
    public final void a(InterfaceC1349x interfaceC1349x, EnumC1342p enumC1342p) {
        if (enumC1342p == EnumC1342p.ON_DESTROY) {
            this.f21696c = false;
            interfaceC1349x.getLifecycle().c(this);
        }
    }

    public final void b(r lifecycle, m4.d registry) {
        Intrinsics.d(registry, "registry");
        Intrinsics.d(lifecycle, "lifecycle");
        if (this.f21696c) {
            throw new IllegalStateException("Already attached to lifecycleOwner");
        }
        this.f21696c = true;
        lifecycle.a(this);
        registry.c(this.f21694a, (C0937x0) this.f21695b.f21692b.f9364f);
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
    }
}
