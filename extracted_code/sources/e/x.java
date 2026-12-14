package e;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class x extends Y3.e {

    /* renamed from: f, reason: collision with root package name */
    public final y f43098f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f43099g;

    public x(y yVar, Y3.g gVar) {
        super(gVar, yVar.isEnabled());
        this.f43098f = yVar;
        this.f43099g = true;
    }

    @Override // Y3.e
    public final void a() {
        this.f43098f.handleOnBackCancelled();
    }

    @Override // Y3.e
    public final void b() {
        this.f43098f.handleOnBackPressed();
    }

    @Override // Y3.e
    public final void c(Y3.b bVar) {
        this.f43098f.handleOnBackProgressed(new C3080a(bVar));
    }

    @Override // Y3.e
    public final void d(Y3.b event) {
        Intrinsics.d(event, "event");
        this.f43098f.handleOnBackStarted(new C3080a(event));
    }

    public final void g(boolean z5) {
        this.f43099g = z5;
        f(z5 && this.f43098f.isEnabled());
    }
}
