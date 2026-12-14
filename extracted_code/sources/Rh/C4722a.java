package rh;

/* renamed from: rh.a, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C4722a implements InterfaceC4725d {

    /* renamed from: c, reason: collision with root package name */
    public static final Object f54617c = new Object();

    /* renamed from: a, reason: collision with root package name */
    public volatile InterfaceC4723b f54618a;

    /* renamed from: b, reason: collision with root package name */
    public volatile Object f54619b;

    public static InterfaceC4725d a(InterfaceC4723b interfaceC4723b) {
        if (interfaceC4723b instanceof C4722a) {
            return interfaceC4723b;
        }
        C4722a c4722a = new C4722a();
        c4722a.f54619b = f54617c;
        c4722a.f54618a = interfaceC4723b;
        return c4722a;
    }

    @Override // wj.InterfaceC5121a
    public final Object get() {
        Object obj;
        Object obj2 = this.f54619b;
        Object obj3 = f54617c;
        if (obj2 != obj3) {
            return obj2;
        }
        synchronized (this) {
            obj = this.f54619b;
            if (obj == obj3) {
                obj = this.f54618a.get();
                Object obj4 = this.f54619b;
                if (obj4 != obj3 && obj4 != obj) {
                    throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj4 + " & " + obj + ". This is likely due to a circular dependency.");
                }
                this.f54619b = obj;
                this.f54618a = null;
            }
        }
        return obj;
    }
}
