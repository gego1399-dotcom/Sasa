package j5;

import androidx.lifecycle.InterfaceC1349x;
import dl.InterfaceC3061p0;

/* renamed from: j5.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3921a extends p {

    /* renamed from: a, reason: collision with root package name */
    public final androidx.lifecycle.r f49834a;

    /* renamed from: b, reason: collision with root package name */
    public final InterfaceC3061p0 f49835b;

    public C3921a(androidx.lifecycle.r rVar, InterfaceC3061p0 interfaceC3061p0) {
        this.f49834a = rVar;
        this.f49835b = interfaceC3061p0;
    }

    @Override // j5.p
    public final void c() {
        this.f49834a.c(this);
    }

    @Override // j5.p
    public final void d() {
        this.f49834a.a(this);
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onDestroy(InterfaceC1349x interfaceC1349x) {
        this.f49835b.b(null);
    }
}
