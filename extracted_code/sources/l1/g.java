package l1;

import h0.H0;
import h0.InterfaceC3475b0;
import h2.AbstractC3541g;
import io.flutter.plugin.platform.y;

/* loaded from: classes3.dex */
public final class g extends AbstractC3541g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC3475b0 f51210a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ y f51211b;

    public g(InterfaceC3475b0 interfaceC3475b0, y yVar) {
        this.f51210a = interfaceC3475b0;
        this.f51211b = yVar;
    }

    @Override // h2.AbstractC3541g
    public final void a() {
        this.f51211b.f47495b = j.f51214a;
    }

    @Override // h2.AbstractC3541g
    public final void b() {
        ((H0) this.f51210a).setValue(Boolean.TRUE);
        this.f51211b.f47495b = new k(true);
    }
}
