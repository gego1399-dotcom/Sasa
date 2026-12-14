package Em;

import java.util.concurrent.Executor;

/* renamed from: Em.p, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0311p implements InterfaceC0301f {

    /* renamed from: a, reason: collision with root package name */
    public final Executor f4453a;

    /* renamed from: b, reason: collision with root package name */
    public final InterfaceC0301f f4454b;

    public C0311p(Executor executor, InterfaceC0301f interfaceC0301f) {
        this.f4453a = executor;
        this.f4454b = interfaceC0301f;
    }

    @Override // Em.InterfaceC0301f
    public final V A() {
        return this.f4454b.A();
    }

    @Override // Em.InterfaceC0301f
    public final void R(InterfaceC0304i interfaceC0304i) {
        this.f4454b.R(new Y.i(this, interfaceC0304i));
    }

    @Override // Em.InterfaceC0301f
    public final Gl.D c0() {
        return this.f4454b.c0();
    }

    @Override // Em.InterfaceC0301f
    public final void cancel() {
        this.f4454b.cancel();
    }

    @Override // Em.InterfaceC0301f
    public final boolean x0() {
        return this.f4454b.x0();
    }

    @Override // Em.InterfaceC0301f
    /* renamed from: clone, reason: merged with bridge method [inline-methods] */
    public final InterfaceC0301f m1clone() {
        return new C0311p(this.f4453a, this.f4454b.m1clone());
    }
}
