package Y;

import C2.r;
import i1.InterfaceC3651g;

/* loaded from: classes3.dex */
public final class h implements InterfaceC3651g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC3651g[] f18533a;

    public h(InterfaceC3651g[] interfaceC3651gArr) {
        this.f18533a = interfaceC3651gArr;
    }

    @Override // i1.InterfaceC3651g
    public final void a(r rVar) {
        for (InterfaceC3651g interfaceC3651g : this.f18533a) {
            interfaceC3651g.a(rVar);
        }
    }
}
