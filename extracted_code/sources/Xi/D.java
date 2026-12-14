package xi;

import kotlin.jvm.internal.Intrinsics;
import oi.C4526b;
import ui.O;
import vi.InterfaceC5064a;

/* loaded from: classes4.dex */
public final class D implements InterfaceC5064a {

    /* renamed from: b, reason: collision with root package name */
    public static final D f57551b = new D(0);

    /* renamed from: c, reason: collision with root package name */
    public static final D f57552c = new D(1);

    /* renamed from: d, reason: collision with root package name */
    public static final D f57553d = new D(2);

    /* renamed from: e, reason: collision with root package name */
    public static final D f57554e = new D(3);

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f57555a;

    public /* synthetic */ D(int i10) {
        this.f57555a = i10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // vi.InterfaceC5064a
    public final void a(C4526b client, Cj.i iVar) {
        switch (this.f57555a) {
            case 0:
                Intrinsics.d(client, "client");
                client.f53545e.g(Ci.b.f2745j, new O((Kj.n) iVar, null, 3));
                break;
            case 1:
                Intrinsics.d(client, "client");
                D2.a aVar = new D2.a("AfterState", 1, false);
                Ci.b bVar = client.f53547g;
                bVar.f(Ci.b.f2743h, aVar);
                bVar.g(aVar, new O((Kj.n) iVar, null, 4));
                break;
            case 2:
                Intrinsics.d(client, "client");
                client.f53547g.g(Ci.b.f2743h, new O((Kj.n) iVar, null, 5));
                break;
            default:
                Intrinsics.d(client, "client");
                client.f53546f.g(Bi.f.n, new O((Kj.n) iVar, null, 6));
                break;
        }
    }
}
