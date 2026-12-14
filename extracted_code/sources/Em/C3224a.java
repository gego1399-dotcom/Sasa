package em;

import dc.C2914i0;
import fm.C3322a;
import gm.C3466b;
import ie.i;
import im.b;
import im.d;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import jm.EnumC3996a;
import km.C4070a;
import kotlin.collections.m;
import kotlin.collections.q;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: em.a, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C3224a {

    /* renamed from: a, reason: collision with root package name */
    public final A8.a f44247a = new A8.a(10);

    /* renamed from: b, reason: collision with root package name */
    public final boolean f44248b = true;

    public final void a(List list) {
        Object obj;
        C3224a c3224a = this;
        A8.a aVar = c3224a.f44247a;
        aVar.getClass();
        LinkedHashSet<C4070a> linkedHashSet = new LinkedHashSet();
        m mVar = new m(q.s(list));
        while (!mVar.isEmpty()) {
            C4070a c4070a = (C4070a) mVar.removeLast();
            if (linkedHashSet.add(c4070a)) {
                Iterator it = c4070a.f50798e.iterator();
                while (it.hasNext()) {
                    C4070a c4070a2 = (C4070a) it.next();
                    if (!linkedHashSet.contains(c4070a2)) {
                        mVar.addLast(c4070a2);
                    }
                }
            }
        }
        C2914i0 c2914i0 = (C2914i0) aVar.f694f;
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) c2914i0.f42132d;
        for (C4070a c4070a3 : linkedHashSet) {
            for (Map.Entry entry : c4070a3.f50796c.entrySet()) {
                String mapping = (String) entry.getKey();
                b factory = (b) entry.getValue();
                i iVar = (i) ((A8.a) c2914i0.f42131c).f691c;
                Intrinsics.d(mapping, "mapping");
                Intrinsics.d(factory, "factory");
                C3322a c3322a = factory.f47266a;
                ConcurrentHashMap concurrentHashMap2 = (ConcurrentHashMap) c2914i0.f42130b;
                if (((b) concurrentHashMap2.get(mapping)) != null) {
                    if (!c3224a.f44248b) {
                        String msg = "Already existing definition for " + c3322a + " at " + mapping;
                        Intrinsics.d(msg, "msg");
                        throw new C3466b(msg);
                    }
                    String msg2 = "(+) override index '" + mapping + "' -> '" + c3322a + '\'';
                    iVar.getClass();
                    Intrinsics.d(msg2, "msg");
                    iVar.p(EnumC3996a.f50275c, msg2);
                    Iterator it2 = concurrentHashMap.values().iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            obj = it2.next();
                            if (Intrinsics.areEqual(((d) obj).f47266a, c3322a)) {
                                break;
                            }
                        } else {
                            obj = null;
                            break;
                        }
                    }
                    if (((d) obj) != null) {
                        concurrentHashMap.remove(Integer.valueOf(c3322a.hashCode()));
                    }
                }
                iVar.l("(+) index '" + mapping + "' -> '" + c3322a + '\'');
                concurrentHashMap2.put(mapping, factory);
                c3224a = this;
            }
            for (d dVar : c4070a3.f50795b) {
                concurrentHashMap.put(Integer.valueOf(dVar.f47266a.hashCode()), dVar);
            }
            c3224a = this;
        }
        nm.a aVar2 = (nm.a) aVar.f693e;
        aVar2.getClass();
        Iterator it3 = linkedHashSet.iterator();
        while (it3.hasNext()) {
            aVar2.f53313b.addAll(((C4070a) it3.next()).f50797d);
        }
    }
}
