package vi;

import Kj.n;
import Kj.p;
import V7.C1006k;
import f0.C3243k;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import oi.C4526b;
import ui.AbstractC4976t;
import ui.C4958a;
import ui.J;

/* loaded from: classes4.dex */
public final class g implements InterfaceC5064a {

    /* renamed from: b, reason: collision with root package name */
    public static final g f56867b = new g(0);

    /* renamed from: c, reason: collision with root package name */
    public static final g f56868c = new g(1);

    /* renamed from: d, reason: collision with root package name */
    public static final g f56869d = new g(2);

    /* renamed from: e, reason: collision with root package name */
    public static final g f56870e = new g(3);

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f56871a;

    public /* synthetic */ g(int i10) {
        this.f56871a = i10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // vi.InterfaceC5064a
    public final void a(C4526b client, Cj.i iVar) {
        Continuation continuation = null;
        switch (this.f56871a) {
            case 0:
                n nVar = (n) iVar;
                Intrinsics.d(client, "client");
                C4958a c4958a = J.f55867b;
                Mi.a aVar = AbstractC4976t.f55935a;
                Mi.f fVar = (Mi.f) client.f53548h.e(AbstractC4976t.f55935a);
                Object e10 = fVar != null ? fVar.e(J.f55868c) : null;
                if (e10 != null) {
                    ((J) e10).f55869a.add(new ri.c(nVar, client, continuation, 2));
                    return;
                }
                throw new IllegalStateException("Plugin " + c4958a + " is not installed. Consider using `install(" + J.f55868c + ")` in client config first.");
            case 1:
                Intrinsics.d(client, "client");
                client.f53544d.g(Bi.f.f2051g, new C3243k((Function2) iVar, continuation, 4));
                return;
            case 2:
                Intrinsics.d(client, "client");
                client.f53544d.g(Bi.f.f2053i, new C3243k((p) iVar, continuation, 5));
                return;
            default:
                Intrinsics.d(client, "client");
                client.f53545e.g(Ci.b.f2747l, new C1006k((p) iVar, continuation, 10));
                return;
        }
    }
}
