package Em;

import Vl.C1022m;
import Vl.InterfaceC1020k;

/* loaded from: classes.dex */
public final class Q extends Gl.G {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4361a = 0;

    /* renamed from: b, reason: collision with root package name */
    public final Gl.w f4362b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f4363c;

    public Q(Gl.w wVar, C1022m c1022m) {
        this.f4362b = wVar;
        this.f4363c = c1022m;
    }

    @Override // Gl.G
    public final long a() {
        switch (this.f4361a) {
            case 0:
                return ((Gl.G) this.f4363c).a();
            default:
                return ((C1022m) this.f4363c).c();
        }
    }

    @Override // Gl.G
    public final Gl.w b() {
        switch (this.f4361a) {
        }
        return this.f4362b;
    }

    @Override // Gl.G
    public final void c(InterfaceC1020k interfaceC1020k) {
        switch (this.f4361a) {
            case 0:
                ((Gl.G) this.f4363c).c(interfaceC1020k);
                break;
            default:
                interfaceC1020k.Z1((C1022m) this.f4363c);
                break;
        }
    }

    public Q(Gl.G g8, Gl.w wVar) {
        this.f4363c = g8;
        this.f4362b = wVar;
    }
}
