package ci;

import java.util.ArrayList;

/* renamed from: ci.t, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C1649t implements InterfaceC1651u {

    /* renamed from: a, reason: collision with root package name */
    public final bf.d f24025a;

    /* renamed from: b, reason: collision with root package name */
    public final lc.j f24026b;

    public C1649t(bf.d dVar, lc.j jVar) {
        this.f24025a = dVar;
        this.f24026b = jVar;
    }

    @Override // ci.InterfaceC1651u
    public final void c(int i10) {
        bf.d dVar = this.f24025a;
        dVar.f23106c = i10;
        E6.m mVar = bf.d.f23104l;
        dVar.f23113j = kotlin.jvm.internal.k.A(i10, i10 / 3.0d);
        dVar.f23114k = dVar.a(dVar.f23106c);
    }

    @Override // ci.InterfaceC1651u
    public final void g(double d7) {
        bf.d dVar = this.f24025a;
        dVar.f23108e = d7;
        dVar.b(dVar.f23107d);
    }

    @Override // ci.InterfaceC1651u
    public final void h(E6.m mVar) {
        this.f24025a.b(mVar);
    }

    @Override // ci.InterfaceC1651u
    public final void i(ArrayList arrayList) {
        this.f24025a.c(arrayList);
    }

    @Override // ci.InterfaceC1651u
    public final void j(double d7) {
        bf.d dVar = this.f24025a;
        dVar.f23109f = d7;
        dVar.c(dVar.f23105b);
    }
}
