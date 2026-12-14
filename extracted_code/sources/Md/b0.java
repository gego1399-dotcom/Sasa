package md;

import java.util.concurrent.Callable;

/* loaded from: classes.dex */
public final class b0 extends S {

    /* renamed from: c, reason: collision with root package name */
    public final Callable f51824c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c0 f51825d;

    public b0(c0 c0Var, Callable callable) {
        this.f51825d = c0Var;
        callable.getClass();
        this.f51824c = callable;
    }

    @Override // md.S
    public final void a(Throwable th2) {
        this.f51825d.m(th2);
    }

    @Override // md.S
    public final void b(Object obj) {
        this.f51825d.l(obj);
    }

    @Override // md.S
    public final boolean d() {
        return this.f51825d.isDone();
    }

    @Override // md.S
    public final Object e() {
        return this.f51824c.call();
    }

    @Override // md.S
    public final String f() {
        return this.f51824c.toString();
    }
}
