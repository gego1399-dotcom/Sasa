package ui;

import Fi.InterfaceC0391p;

/* renamed from: ui.q, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C4974q implements Bi.b {

    /* renamed from: a, reason: collision with root package name */
    public final Fi.v f55928a;

    /* renamed from: b, reason: collision with root package name */
    public final Fi.M f55929b;

    /* renamed from: c, reason: collision with root package name */
    public final Mi.f f55930c;

    /* renamed from: d, reason: collision with root package name */
    public final Fi.r f55931d;

    public C4974q(Bi.c cVar) {
        this.f55928a = cVar.f2038b;
        this.f55929b = cVar.f2037a.b();
        this.f55930c = cVar.f2042f;
        this.f55931d = cVar.f2039c.b3();
    }

    @Override // Fi.u
    public final InterfaceC0391p a() {
        return this.f55931d;
    }

    @Override // Bi.b
    public final Mi.f getAttributes() {
        return this.f55930c;
    }

    @Override // Bi.b, dl.G
    public final Aj.k getCoroutineContext() {
        throw new IllegalStateException("Call is not initialized");
    }

    @Override // Bi.b
    public final Fi.v getMethod() {
        return this.f55928a;
    }

    @Override // Bi.b
    public final Fi.M getUrl() {
        return this.f55929b;
    }
}
