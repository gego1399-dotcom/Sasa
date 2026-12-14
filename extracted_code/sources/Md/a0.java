package md;

import com.google.common.util.concurrent.ListenableFuture;

/* loaded from: classes3.dex */
public final class a0 extends S {

    /* renamed from: c, reason: collision with root package name */
    public final InterfaceC4249z f51822c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c0 f51823d;

    public a0(c0 c0Var, InterfaceC4249z interfaceC4249z) {
        this.f51823d = c0Var;
        this.f51822c = interfaceC4249z;
    }

    @Override // md.S
    public final void a(Throwable th2) {
        this.f51823d.m(th2);
    }

    @Override // md.S
    public final void b(Object obj) {
        this.f51823d.n((ListenableFuture) obj);
    }

    @Override // md.S
    public final boolean d() {
        return this.f51823d.isDone();
    }

    @Override // md.S
    public final Object e() {
        InterfaceC4249z interfaceC4249z = this.f51822c;
        ListenableFuture call = interfaceC4249z.call();
        P4.y.q(call, "AsyncCallable.call returned null instead of a Future. Did you mean to return immediateFuture(null)? %s", interfaceC4249z);
        return call;
    }

    @Override // md.S
    public final String f() {
        return this.f51822c.toString();
    }
}
