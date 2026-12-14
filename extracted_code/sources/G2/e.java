package G2;

import F2.InterfaceC0374g;
import F2.InterfaceC0375h;

/* loaded from: classes3.dex */
public final class e implements InterfaceC0374g {

    /* renamed from: a, reason: collision with root package name */
    public b f5473a;

    /* renamed from: b, reason: collision with root package name */
    public final F2.s f5474b = new F2.s();

    /* renamed from: c, reason: collision with root package name */
    public boolean f5475c;

    /* renamed from: d, reason: collision with root package name */
    public InterfaceC0374g f5476d;

    @Override // F2.InterfaceC0374g
    public final InterfaceC0375h a() {
        InterfaceC0374g interfaceC0374g = this.f5476d;
        return b(interfaceC0374g != null ? interfaceC0374g.a() : null, 0);
    }

    public final f b(InterfaceC0375h interfaceC0375h, int i10) {
        b bVar = this.f5473a;
        bVar.getClass();
        return new f(bVar, interfaceC0375h, this.f5474b.a(), (this.f5475c || interfaceC0375h == null) ? null : new d(bVar), i10);
    }

    public final void c(w wVar) {
        this.f5473a = wVar;
    }

    public final void d() {
        this.f5475c = true;
    }

    public final void e(F2.o oVar) {
        this.f5476d = oVar;
    }
}
