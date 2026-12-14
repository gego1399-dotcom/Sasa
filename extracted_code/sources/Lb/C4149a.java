package lb;

import wj.InterfaceC5121a;

/* renamed from: lb.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4149a implements InterfaceC5121a {

    /* renamed from: c, reason: collision with root package name */
    public static final Object f51362c = new Object();

    /* renamed from: a, reason: collision with root package name */
    public volatile b f51363a;

    /* renamed from: b, reason: collision with root package name */
    public volatile Object f51364b;

    public static InterfaceC5121a a(b bVar) {
        if (bVar instanceof C4149a) {
            return bVar;
        }
        C4149a c4149a = new C4149a();
        c4149a.f51364b = f51362c;
        c4149a.f51363a = bVar;
        return c4149a;
    }

    @Override // wj.InterfaceC5121a
    public final Object get() {
        Object obj;
        Object obj2 = this.f51364b;
        Object obj3 = f51362c;
        if (obj2 != obj3) {
            return obj2;
        }
        synchronized (this) {
            try {
                obj = this.f51364b;
                if (obj == obj3) {
                    obj = this.f51363a.get();
                    Object obj4 = this.f51364b;
                    if (obj4 != obj3 && obj4 != obj) {
                        throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj4 + " & " + obj + ". This is likely due to a circular dependency.");
                    }
                    this.f51364b = obj;
                    this.f51363a = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return obj;
    }
}
