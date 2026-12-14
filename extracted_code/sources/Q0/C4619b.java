package q0;

import dc.C2914i0;
import h0.W;
import h0.s0;
import r0.o;

/* renamed from: q0.b, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4619b implements s0 {

    /* renamed from: a, reason: collision with root package name */
    public InterfaceC4627j f54222a;

    /* renamed from: b, reason: collision with root package name */
    public InterfaceC4623f f54223b;

    /* renamed from: c, reason: collision with root package name */
    public String f54224c;

    /* renamed from: d, reason: collision with root package name */
    public Object f54225d;

    /* renamed from: e, reason: collision with root package name */
    public Object[] f54226e;

    /* renamed from: f, reason: collision with root package name */
    public InterfaceC4622e f54227f;

    /* renamed from: g, reason: collision with root package name */
    public final com.deliveryhero.perseus.e f54228g = new com.deliveryhero.perseus.e(23, this);

    public C4619b(InterfaceC4627j interfaceC4627j, InterfaceC4623f interfaceC4623f, String str, Object obj, Object[] objArr) {
        this.f54222a = interfaceC4627j;
        this.f54223b = interfaceC4623f;
        this.f54224c = str;
        this.f54225d = obj;
        this.f54226e = objArr;
    }

    @Override // h0.s0
    public final void a() {
        b();
    }

    public final void b() {
        String a2;
        InterfaceC4623f interfaceC4623f = this.f54223b;
        if (this.f54227f != null) {
            throw new IllegalArgumentException(("entry(" + this.f54227f + ") is not null").toString());
        }
        if (interfaceC4623f != null) {
            com.deliveryhero.perseus.e eVar = this.f54228g;
            Object invoke = eVar.invoke();
            if (invoke == null || interfaceC4623f.d(invoke)) {
                this.f54227f = interfaceC4623f.a(this.f54224c, eVar);
                return;
            }
            if (invoke instanceof o) {
                o oVar = (o) invoke;
                if (oVar.b() == W.f45773c || oVar.b() == W.f45776f || oVar.b() == W.f45774d) {
                    a2 = "MutableState containing " + oVar.getValue() + " cannot be saved using the current SaveableStateRegistry. The default implementation only supports types which can be stored inside the Bundle. Please consider implementing a custom Saver for this class and pass it as a stateSaver parameter to rememberSaveable().";
                } else {
                    a2 = "If you use a custom SnapshotMutationPolicy for your MutableState you have to write a custom Saver";
                }
            } else {
                a2 = AbstractC4628k.a(invoke);
            }
            throw new IllegalArgumentException(a2);
        }
    }

    @Override // h0.s0
    public final void j() {
        InterfaceC4622e interfaceC4622e = this.f54227f;
        if (interfaceC4622e != null) {
            ((C2914i0) interfaceC4622e).w();
        }
    }

    @Override // h0.s0
    public final void n() {
        InterfaceC4622e interfaceC4622e = this.f54227f;
        if (interfaceC4622e != null) {
            ((C2914i0) interfaceC4622e).w();
        }
    }
}
