package de;

import java.util.HashMap;
import java.util.Map;

/* loaded from: classes3.dex */
public final class r {

    /* renamed from: b, reason: collision with root package name */
    public static final r f42444b = new r();

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f42445a = new HashMap();

    public static p a(C2954e c2954e, q qVar) {
        p pVar;
        r rVar = f42444b;
        rVar.getClass();
        synchronized (c2954e) {
            if (!c2954e.f42389l) {
                c2954e.f42389l = true;
                c2954e.d();
            }
        }
        String str = "https://" + qVar.f42441a + "/" + qVar.f42443c;
        synchronized (rVar.f42445a) {
            try {
                if (!rVar.f42445a.containsKey(c2954e)) {
                    rVar.f42445a.put(c2954e, new HashMap());
                }
                Map map = (Map) rVar.f42445a.get(c2954e);
                if (map.containsKey(str)) {
                    throw new IllegalStateException("createLocalRepo() called for existing repo.");
                }
                pVar = new p(c2954e, qVar);
                map.put(str, pVar);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return pVar;
    }
}
