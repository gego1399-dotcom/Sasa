package ed;

/* loaded from: classes3.dex */
public final class l implements n {

    /* renamed from: c, reason: collision with root package name */
    public static final Object f44053c = new Object();

    /* renamed from: a, reason: collision with root package name */
    public volatile m f44054a;

    /* renamed from: b, reason: collision with root package name */
    public volatile Object f44055b;

    /* JADX WARN: Multi-variable type inference failed */
    public static l b(m mVar) {
        if (mVar instanceof l) {
            return (l) mVar;
        }
        l lVar = new l();
        lVar.f44055b = f44053c;
        lVar.f44054a = mVar;
        return lVar;
    }

    @Override // ed.n
    public final Object a() {
        Object obj;
        Object obj2 = this.f44055b;
        Object obj3 = f44053c;
        if (obj2 != obj3) {
            return obj2;
        }
        synchronized (this) {
            try {
                obj = this.f44055b;
                if (obj == obj3) {
                    obj = this.f44054a.a();
                    Object obj4 = this.f44055b;
                    if (obj4 != obj3 && obj4 != obj) {
                        throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj4 + " & " + obj + ". This is likely due to a circular dependency.");
                    }
                    this.f44055b = obj;
                    this.f44054a = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return obj;
    }
}
