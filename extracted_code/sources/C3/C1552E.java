package c3;

import C2.InterfaceC0214g;

/* renamed from: c3.E, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C1552E implements InterfaceC0214g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ O2.e f23260a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1575t f23261b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C1580y f23262c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f23263d;

    public /* synthetic */ C1552E(O2.e eVar, C1575t c1575t, C1580y c1580y, int i10) {
        this.f23260a = eVar;
        this.f23261b = c1575t;
        this.f23262c = c1580y;
        this.f23263d = i10;
    }

    @Override // C2.InterfaceC0214g
    public final void accept(Object obj) {
        InterfaceC1556I interfaceC1556I = (InterfaceC1556I) obj;
        O2.e eVar = this.f23260a;
        interfaceC1556I.c(eVar.f11046a, eVar.f11047b, this.f23261b, this.f23262c, this.f23263d);
    }
}
