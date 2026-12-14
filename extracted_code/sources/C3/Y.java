package c3;

import F2.InterfaceC0374g;
import z2.C5398y;

/* loaded from: classes.dex */
public final class Y implements InterfaceC1549B {

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC0374g f23365a;

    /* renamed from: b, reason: collision with root package name */
    public final B5.K f23366b;

    /* renamed from: c, reason: collision with root package name */
    public Je.c f23367c;

    /* renamed from: d, reason: collision with root package name */
    public final x5.f f23368d;

    /* renamed from: e, reason: collision with root package name */
    public final int f23369e;

    public Y(InterfaceC0374g interfaceC0374g, k3.q qVar) {
        B5.K k10 = new B5.K(13, qVar);
        Je.c cVar = new Je.c();
        x5.f fVar = new x5.f(12);
        this.f23365a = interfaceC0374g;
        this.f23366b = k10;
        this.f23367c = cVar;
        this.f23368d = fVar;
        this.f23369e = 1048576;
    }

    @Override // c3.InterfaceC1549B
    public final AbstractC1557a c(C5398y c5398y) {
        c5398y.f58972b.getClass();
        return new Z(c5398y, this.f23365a, this.f23366b, this.f23367c.c(c5398y), this.f23368d, this.f23369e, null);
    }

    @Override // c3.InterfaceC1549B
    public final InterfaceC1549B e(Je.c cVar) {
        P4.y.s(cVar, "MediaSource.Factory#setDrmSessionManagerProvider no longer handles null by instantiating a new DefaultDrmSessionManagerProvider. Explicitly construct and pass an instance in order to retain the old behavior.");
        this.f23367c = cVar;
        return this;
    }
}
