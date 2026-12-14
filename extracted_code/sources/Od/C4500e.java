package od;

import O4.M;
import java.security.GeneralSecurityException;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.logging.Logger;

/* renamed from: od.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4500e {

    /* renamed from: b, reason: collision with root package name */
    public static final Logger f53456b = Logger.getLogger(C4500e.class.getName());

    /* renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap f53457a;

    public C4500e(C4500e c4500e) {
        this.f53457a = new ConcurrentHashMap(c4500e.f53457a);
    }

    public final synchronized C4499d a(String str) {
        if (!this.f53457a.containsKey(str)) {
            throw new GeneralSecurityException("No key manager found for key type " + str);
        }
        return (C4499d) this.f53457a.get(str);
    }

    public final synchronized void b(M m) {
        int c2 = m.c();
        if (!(c2 != 1 ? j0.f.b(c2) : j0.f.a(c2))) {
            throw new GeneralSecurityException("failed to register key manager " + m.getClass() + " as it is not FIPS compatible.");
        }
        c(new C4499d(m));
    }

    public final synchronized void c(C4499d c4499d) {
        try {
            M m = c4499d.f53455a;
            Class cls = (Class) m.f11089c;
            if (!((Map) m.f11088b).keySet().contains(cls) && !Void.class.equals(cls)) {
                throw new IllegalArgumentException("Given internalKeyMananger " + m.toString() + " does not support primitive class " + cls.getName());
            }
            String d7 = m.d();
            C4499d c4499d2 = (C4499d) this.f53457a.get(d7);
            if (c4499d2 != null && !c4499d2.f53455a.getClass().equals(c4499d.f53455a.getClass())) {
                f53456b.warning("Attempted overwrite of a registered key manager for key type ".concat(d7));
                throw new GeneralSecurityException("typeUrl (" + d7 + ") is already registered with " + c4499d2.f53455a.getClass().getName() + ", cannot be re-registered with " + c4499d.f53455a.getClass().getName());
            }
            this.f53457a.putIfAbsent(d7, c4499d);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public C4500e() {
        this.f53457a = new ConcurrentHashMap();
    }
}
