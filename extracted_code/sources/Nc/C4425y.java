package nc;

/* renamed from: nc.y, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4425y {

    /* renamed from: f, reason: collision with root package name */
    public static final Object f52885f = new Object();

    /* renamed from: a, reason: collision with root package name */
    public final String f52886a;

    /* renamed from: b, reason: collision with root package name */
    public final InterfaceC4410q f52887b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f52888c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f52889d = new Object();

    /* renamed from: e, reason: collision with root package name */
    public volatile Object f52890e = null;

    public /* synthetic */ C4425y(String str, Object obj, InterfaceC4410q interfaceC4410q) {
        this.f52886a = str;
        this.f52888c = obj;
        this.f52887b = interfaceC4410q;
    }

    public final Object a(Object obj) {
        synchronized (this.f52889d) {
        }
        if (obj != null) {
            return obj;
        }
        if (AbstractC4418u0.f52855j == null) {
            return this.f52888c;
        }
        synchronized (f52885f) {
            try {
                if (W4.f.k()) {
                    return this.f52890e == null ? this.f52888c : this.f52890e;
                }
                try {
                    for (C4425y c4425y : AbstractC4427z.f52944a) {
                        if (W4.f.k()) {
                            throw new IllegalStateException("Refreshing flag cache must be done on a worker thread.");
                        }
                        Object obj2 = null;
                        try {
                            InterfaceC4410q interfaceC4410q = c4425y.f52887b;
                            if (interfaceC4410q != null) {
                                obj2 = interfaceC4410q.b();
                            }
                        } catch (IllegalStateException unused) {
                        }
                        synchronized (f52885f) {
                            c4425y.f52890e = obj2;
                        }
                    }
                } catch (SecurityException unused2) {
                }
                InterfaceC4410q interfaceC4410q2 = this.f52887b;
                if (interfaceC4410q2 != null) {
                    try {
                        return interfaceC4410q2.b();
                    } catch (IllegalStateException | SecurityException unused3) {
                    }
                }
                return this.f52888c;
            } finally {
            }
        }
    }
}
