package Je;

/* loaded from: classes.dex */
public final class a implements d {

    /* renamed from: c, reason: collision with root package name */
    public static final Object f8483c = new Object();

    /* renamed from: a, reason: collision with root package name */
    public volatile b f8484a;

    /* renamed from: b, reason: collision with root package name */
    public volatile Object f8485b;

    public static d a(b bVar) {
        if (bVar instanceof a) {
            return bVar;
        }
        a aVar = new a();
        aVar.f8485b = f8483c;
        aVar.f8484a = bVar;
        return aVar;
    }

    @Override // wj.InterfaceC5121a
    public final Object get() {
        Object obj;
        Object obj2 = this.f8485b;
        Object obj3 = f8483c;
        if (obj2 != obj3) {
            return obj2;
        }
        synchronized (this) {
            obj = this.f8485b;
            if (obj == obj3) {
                obj = this.f8484a.get();
                Object obj4 = this.f8485b;
                if (obj4 != obj3 && obj4 != obj) {
                    throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj4 + " & " + obj + ". This is likely due to a circular dependency.");
                }
                this.f8485b = obj;
                this.f8484a = null;
            }
        }
        return obj;
    }
}
