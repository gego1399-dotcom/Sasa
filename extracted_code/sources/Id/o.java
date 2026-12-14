package Id;

import ye.InterfaceC5344b;

/* loaded from: classes.dex */
public final class o implements InterfaceC5344b {

    /* renamed from: c, reason: collision with root package name */
    public static final Object f7905c = new Object();

    /* renamed from: a, reason: collision with root package name */
    public volatile Object f7906a = f7905c;

    /* renamed from: b, reason: collision with root package name */
    public volatile InterfaceC5344b f7907b;

    public o(InterfaceC5344b interfaceC5344b) {
        this.f7907b = interfaceC5344b;
    }

    @Override // ye.InterfaceC5344b
    public final Object get() {
        Object obj;
        Object obj2 = this.f7906a;
        Object obj3 = f7905c;
        if (obj2 != obj3) {
            return obj2;
        }
        synchronized (this) {
            try {
                obj = this.f7906a;
                if (obj == obj3) {
                    obj = this.f7907b.get();
                    this.f7906a = obj;
                    this.f7907b = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return obj;
    }
}
