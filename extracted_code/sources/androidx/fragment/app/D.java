package androidx.fragment.app;

import i.AbstractC3621h;
import i.InterfaceC3614a;
import java.util.concurrent.atomic.AtomicReference;
import t.InterfaceC4819a;

/* loaded from: classes3.dex */
public final class D extends G {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC4819a f21373a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AtomicReference f21374b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ j.b f21375c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ InterfaceC3614a f21376d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ I f21377e;

    public D(I i10, InterfaceC4819a interfaceC4819a, AtomicReference atomicReference, j.b bVar, InterfaceC3614a interfaceC3614a) {
        this.f21377e = i10;
        this.f21373a = interfaceC4819a;
        this.f21374b = atomicReference;
        this.f21375c = bVar;
        this.f21376d = interfaceC3614a;
    }

    @Override // androidx.fragment.app.G
    public final void a() {
        I i10 = this.f21377e;
        this.f21374b.set(((AbstractC3621h) this.f21373a.apply()).c(i10.generateActivityResultKey(), i10, this.f21375c, this.f21376d));
    }
}
