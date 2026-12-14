package Id;

import ye.InterfaceC5343a;
import ye.InterfaceC5344b;

/* loaded from: classes.dex */
public final class r implements InterfaceC5344b {

    /* renamed from: c, reason: collision with root package name */
    public static final D3.d f7910c = new D3.d(11);

    /* renamed from: d, reason: collision with root package name */
    public static final f f7911d = new f(1);

    /* renamed from: a, reason: collision with root package name */
    public InterfaceC5343a f7912a;

    /* renamed from: b, reason: collision with root package name */
    public volatile InterfaceC5344b f7913b;

    public r(D3.d dVar, InterfaceC5344b interfaceC5344b) {
        this.f7912a = dVar;
        this.f7913b = interfaceC5344b;
    }

    public final void a(InterfaceC5343a interfaceC5343a) {
        InterfaceC5344b interfaceC5344b;
        InterfaceC5344b interfaceC5344b2;
        InterfaceC5344b interfaceC5344b3 = this.f7913b;
        f fVar = f7911d;
        if (interfaceC5344b3 != fVar) {
            interfaceC5343a.b(interfaceC5344b3);
            return;
        }
        synchronized (this) {
            interfaceC5344b = this.f7913b;
            if (interfaceC5344b != fVar) {
                interfaceC5344b2 = interfaceC5344b;
            } else {
                this.f7912a = new Ca.c(2, this.f7912a, interfaceC5343a);
                interfaceC5344b2 = null;
            }
        }
        if (interfaceC5344b2 != null) {
            interfaceC5343a.b(interfaceC5344b);
        }
    }

    @Override // ye.InterfaceC5344b
    public final Object get() {
        return this.f7913b.get();
    }
}
