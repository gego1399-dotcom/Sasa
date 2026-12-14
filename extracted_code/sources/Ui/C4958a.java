package ui;

import V7.C1006k;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import oi.C4526b;
import vi.InterfaceC5064a;

/* renamed from: ui.a, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C4958a implements InterfaceC5064a, InterfaceC4975s {

    /* renamed from: b, reason: collision with root package name */
    public static final C4958a f55882b = new C4958a(0);

    /* renamed from: c, reason: collision with root package name */
    public static final C4958a f55883c = new C4958a(1);

    /* renamed from: d, reason: collision with root package name */
    public static final C4958a f55884d = new C4958a(2);

    /* renamed from: e, reason: collision with root package name */
    public static final C4958a f55885e = new C4958a(3);

    /* renamed from: f, reason: collision with root package name */
    public static final C4958a f55886f = new C4958a(4);

    /* renamed from: g, reason: collision with root package name */
    public static final C4958a f55887g = new C4958a(5);

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f55888a;

    public /* synthetic */ C4958a(int i10) {
        this.f55888a = i10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // vi.InterfaceC5064a
    public void a(C4526b client, Cj.i iVar) {
        switch (this.f55888a) {
            case 0:
                Intrinsics.d(client, "client");
                client.f53547g.g(Ci.b.f2744i, new C1006k((Function2) iVar, null, 5));
                return;
            case 1:
                Intrinsics.d(client, "client");
                D2.a aVar = new D2.a("ObservableContent", 1, false);
                Bi.f fVar = client.f53544d;
                fVar.f(Bi.f.f2054j, aVar);
                fVar.g(aVar, new C4959b((Kj.n) iVar, null, 0));
                return;
            case 2:
                Kj.n nVar = (Kj.n) iVar;
                Intrinsics.d(client, "client");
                D2.a aVar2 = new D2.a("BeforeReceive", 1, false);
                Ci.b bVar = client.f53545e;
                D2.a reference = Ci.b.f2745j;
                bVar.getClass();
                Intrinsics.d(reference, "reference");
                if (!bVar.e(aVar2)) {
                    int c2 = bVar.c(reference);
                    if (c2 == -1) {
                        throw new Pi.c("Phase " + reference + " was not registered for this pipeline");
                    }
                    bVar.f12467a.add(c2, new Pi.d(aVar2, new Pi.i()));
                }
                bVar.g(aVar2, new O(nVar, null, 0));
                return;
            case 3:
                Intrinsics.d(client, "client");
                client.f53544d.g(Bi.f.f2054j, new C4959b((Kj.n) iVar, null, 1));
                return;
            case 4:
                Intrinsics.d(client, "client");
                client.f53544d.g(Bi.f.f2051g, new O((Kj.n) iVar, null, 1));
                return;
            default:
                Intrinsics.d(client, "client");
                client.f53544d.g(Bi.f.f2051g, new O((Kj.n) iVar, null, 2));
                return;
        }
    }

    @Override // ui.InterfaceC4975s
    public void e(Object obj, C4526b scope) {
        J plugin = (J) obj;
        Intrinsics.d(plugin, "plugin");
        Intrinsics.d(scope, "scope");
        scope.f53544d.g(Bi.f.f2055k, new ri.c(plugin, scope, null, 1));
    }

    @Override // ui.InterfaceC4975s
    public Mi.a getKey() {
        return J.f55868c;
    }

    @Override // ui.InterfaceC4975s
    public Object o(Function1 block) {
        Intrinsics.d(block, "block");
        block.invoke(new C4958a(6));
        return new J();
    }
}
