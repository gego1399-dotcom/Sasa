package V8;

import Ih.g;
import Rh.C;
import com.deliveryhero.perseus.e;
import dc.C2914i0;
import em.C3224a;
import io.flutter.plugin.platform.y;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public static final mm.a f16900a = new mm.a("publicKey");

    /* renamed from: b, reason: collision with root package name */
    public static final mm.a f16901b = new mm.a("serviceName");

    /* renamed from: c, reason: collision with root package name */
    public static final mm.a f16902c = new mm.a("serviceVersion");

    /* renamed from: d, reason: collision with root package name */
    public static final mm.a f16903d = new mm.a("onAuthenticated");

    /* renamed from: e, reason: collision with root package name */
    public static C3224a f16904e;

    public static void a() {
        C3224a c3224a = f16904e;
        if (c3224a != null) {
            A8.a aVar = c3224a.f44247a;
            nm.a aVar2 = (nm.a) aVar.f693e;
            for (Object obj : aVar2.f53314c.values().toArray(new pm.a[0])) {
                pm.a aVar3 = (pm.a) obj;
                aVar3.getClass();
                e eVar = new e(22, aVar3);
                synchronized (aVar3) {
                    eVar.invoke();
                }
            }
            aVar2.f53314c.clear();
            aVar2.f53313b.clear();
            ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) ((C2914i0) aVar.f694f).f42130b;
            for (im.b bVar : (im.b[]) concurrentHashMap.values().toArray(new im.b[0])) {
                bVar.b();
            }
            concurrentHashMap.clear();
            ((ConcurrentHashMap) ((y) aVar.f695g).f47495b).clear();
            Collection values = ((g) aVar.f690b).f8121b.values();
            Intrinsics.c(values, "<get-values>(...)");
            Iterator it = values.iterator();
            if (it.hasNext()) {
                throw C.h(it);
            }
        }
        f16904e = null;
    }
}
