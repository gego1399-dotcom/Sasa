package R0;

import h0.H0;
import h0.InterfaceC3475b0;
import x8.AbstractC5192a;

/* loaded from: classes3.dex */
public final class h extends AbstractC5192a {

    /* renamed from: a, reason: collision with root package name */
    public final g f13078a;

    /* renamed from: b, reason: collision with root package name */
    public final InterfaceC3475b0 f13079b = androidx.compose.runtime.d.j(null);

    public h(g gVar) {
        this.f13078a = gVar;
    }

    @Override // x8.AbstractC5192a
    public final boolean l(g gVar) {
        return gVar == this.f13078a;
    }

    @Override // x8.AbstractC5192a
    public final Object w(g gVar) {
        if (!(gVar == this.f13078a)) {
            P0.a.b("Check failed.");
        }
        Object value = ((H0) this.f13079b).getValue();
        if (value == null) {
            return null;
        }
        return value;
    }
}
