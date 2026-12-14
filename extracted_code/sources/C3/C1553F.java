package c3;

import C2.InterfaceC0214g;

/* renamed from: c3.F, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class C1553F implements InterfaceC0214g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f23264a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ O2.e f23265b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C1575t f23266c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C1580y f23267d;

    public /* synthetic */ C1553F(O2.e eVar, C1575t c1575t, C1580y c1580y, int i10) {
        this.f23264a = i10;
        this.f23265b = eVar;
        this.f23266c = c1575t;
        this.f23267d = c1580y;
    }

    @Override // C2.InterfaceC0214g
    public final void accept(Object obj) {
        InterfaceC1556I interfaceC1556I = (InterfaceC1556I) obj;
        switch (this.f23264a) {
            case 0:
                O2.e eVar = this.f23265b;
                interfaceC1556I.b(eVar.f11046a, eVar.f11047b, this.f23266c, this.f23267d);
                break;
            default:
                O2.e eVar2 = this.f23265b;
                interfaceC1556I.a(eVar2.f11046a, eVar2.f11047b, this.f23266c, this.f23267d);
                break;
        }
    }
}
