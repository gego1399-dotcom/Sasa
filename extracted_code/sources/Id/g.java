package Id;

import P4.y;
import android.util.Log;
import com.google.firebase.components.ComponentRegistrar;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicReference;
import we.C5106a;
import we.InterfaceC5108c;
import ye.InterfaceC5344b;

/* loaded from: classes.dex */
public final class g implements c {

    /* renamed from: h, reason: collision with root package name */
    public static final f f7886h = new f(0);

    /* renamed from: a, reason: collision with root package name */
    public final HashMap f7887a;

    /* renamed from: b, reason: collision with root package name */
    public final HashMap f7888b;

    /* renamed from: c, reason: collision with root package name */
    public final HashMap f7889c;

    /* renamed from: d, reason: collision with root package name */
    public final HashSet f7890d;

    /* renamed from: e, reason: collision with root package name */
    public final m f7891e;

    /* renamed from: f, reason: collision with root package name */
    public final AtomicReference f7892f;

    /* renamed from: g, reason: collision with root package name */
    public final io.sentry.util.g f7893g;

    public g(ArrayList arrayList, ArrayList arrayList2, io.sentry.util.g gVar) {
        Jd.l lVar = Jd.l.f8480a;
        this.f7887a = new HashMap();
        this.f7888b = new HashMap();
        this.f7889c = new HashMap();
        this.f7890d = new HashSet();
        this.f7892f = new AtomicReference();
        m mVar = new m();
        this.f7891e = mVar;
        this.f7893g = gVar;
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(b.c(mVar, m.class, we.d.class, InterfaceC5108c.class));
        arrayList3.add(b.c(this, g.class, new Class[0]));
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            b bVar = (b) it.next();
            if (bVar != null) {
                arrayList3.add(bVar);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList4.add(it2.next());
        }
        ArrayList arrayList5 = new ArrayList();
        synchronized (this) {
            Iterator it3 = arrayList4.iterator();
            while (it3.hasNext()) {
                try {
                    ComponentRegistrar componentRegistrar = (ComponentRegistrar) ((InterfaceC5344b) it3.next()).get();
                    if (componentRegistrar != null) {
                        arrayList3.addAll(this.f7893g.o(componentRegistrar));
                        it3.remove();
                    }
                } catch (n e10) {
                    it3.remove();
                    Log.w("ComponentDiscovery", "Invalid component registrar.", e10);
                }
            }
            Iterator it4 = arrayList3.iterator();
            while (it4.hasNext()) {
                Object[] array = ((b) it4.next()).f7877b.toArray();
                int length = array.length;
                int i10 = 0;
                while (true) {
                    if (i10 < length) {
                        Object obj = array[i10];
                        if (obj.toString().contains("kotlinx.coroutines.CoroutineDispatcher")) {
                            if (this.f7890d.contains(obj.toString())) {
                                it4.remove();
                                break;
                            }
                            this.f7890d.add(obj.toString());
                        }
                        i10++;
                    }
                }
            }
            if (this.f7887a.isEmpty()) {
                A2.k.n(arrayList3);
            } else {
                ArrayList arrayList6 = new ArrayList(this.f7887a.keySet());
                arrayList6.addAll(arrayList3);
                A2.k.n(arrayList6);
            }
            Iterator it5 = arrayList3.iterator();
            while (it5.hasNext()) {
                b bVar2 = (b) it5.next();
                this.f7887a.put(bVar2, new o(new Dd.c(1, this, bVar2)));
            }
            arrayList5.addAll(k(arrayList3));
            arrayList5.addAll(l());
            j();
        }
        Iterator it6 = arrayList5.iterator();
        while (it6.hasNext()) {
            ((Runnable) it6.next()).run();
        }
        Boolean bool = (Boolean) this.f7892f.get();
        if (bool != null) {
            i(this.f7887a, bool.booleanValue());
        }
    }

    @Override // Id.c
    public final synchronized InterfaceC5344b b(t tVar) {
        y.r(tVar, "Null interface requested.");
        return (InterfaceC5344b) this.f7888b.get(tVar);
    }

    @Override // Id.c
    public final synchronized InterfaceC5344b d(t tVar) {
        p pVar = (p) this.f7889c.get(tVar);
        if (pVar != null) {
            return pVar;
        }
        return f7886h;
    }

    @Override // Id.c
    public final r g(t tVar) {
        InterfaceC5344b b7 = b(tVar);
        return b7 == null ? new r(r.f7910c, r.f7911d) : b7 instanceof r ? (r) b7 : new r(null, b7);
    }

    public final void i(HashMap hashMap, boolean z5) {
        ArrayDeque arrayDeque;
        for (Map.Entry entry : hashMap.entrySet()) {
            b bVar = (b) entry.getKey();
            InterfaceC5344b interfaceC5344b = (InterfaceC5344b) entry.getValue();
            int i10 = bVar.f7879d;
            if (i10 == 1 || (i10 == 2 && z5)) {
                interfaceC5344b.get();
            }
        }
        m mVar = this.f7891e;
        synchronized (mVar) {
            try {
                arrayDeque = mVar.f7903b;
                if (arrayDeque != null) {
                    mVar.f7903b = null;
                } else {
                    arrayDeque = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (arrayDeque != null) {
            Iterator it = arrayDeque.iterator();
            while (it.hasNext()) {
                mVar.a((C5106a) it.next());
            }
        }
    }

    public final void j() {
        HashMap hashMap = this.f7888b;
        HashMap hashMap2 = this.f7889c;
        for (b bVar : this.f7887a.keySet()) {
            for (j jVar : bVar.f7878c) {
                boolean z5 = jVar.f7900b == 2;
                t tVar = jVar.f7899a;
                if (z5 && !hashMap2.containsKey(tVar)) {
                    Set set = Collections.EMPTY_SET;
                    p pVar = new p();
                    pVar.f7909b = null;
                    pVar.f7908a = Collections.newSetFromMap(new ConcurrentHashMap());
                    pVar.f7908a.addAll(set);
                    hashMap2.put(tVar, pVar);
                } else if (hashMap.containsKey(tVar)) {
                    continue;
                } else {
                    int i10 = jVar.f7900b;
                    if (i10 == 1) {
                        throw new q("Unsatisfied dependency for component " + bVar + ": " + tVar);
                    }
                    if (i10 != 2) {
                        hashMap.put(tVar, new r(r.f7910c, r.f7911d));
                    }
                }
            }
        }
    }

    public final ArrayList k(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            b bVar = (b) it.next();
            if (bVar.f7880e == 0) {
                InterfaceC5344b interfaceC5344b = (InterfaceC5344b) this.f7887a.get(bVar);
                for (t tVar : bVar.f7877b) {
                    HashMap hashMap = this.f7888b;
                    if (hashMap.containsKey(tVar)) {
                        arrayList2.add(new A2.j(6, (r) ((InterfaceC5344b) hashMap.get(tVar)), interfaceC5344b));
                    } else {
                        hashMap.put(tVar, interfaceC5344b);
                    }
                }
            }
        }
        return arrayList2;
    }

    public final ArrayList l() {
        HashMap hashMap = this.f7889c;
        ArrayList arrayList = new ArrayList();
        HashMap hashMap2 = new HashMap();
        for (Map.Entry entry : this.f7887a.entrySet()) {
            b bVar = (b) entry.getKey();
            if (bVar.f7880e != 0) {
                InterfaceC5344b interfaceC5344b = (InterfaceC5344b) entry.getValue();
                for (t tVar : bVar.f7877b) {
                    if (!hashMap2.containsKey(tVar)) {
                        hashMap2.put(tVar, new HashSet());
                    }
                    ((Set) hashMap2.get(tVar)).add(interfaceC5344b);
                }
            }
        }
        for (Map.Entry entry2 : hashMap2.entrySet()) {
            if (hashMap.containsKey(entry2.getKey())) {
                p pVar = (p) hashMap.get(entry2.getKey());
                Iterator it = ((Set) entry2.getValue()).iterator();
                while (it.hasNext()) {
                    arrayList.add(new A2.j(7, pVar, (InterfaceC5344b) it.next()));
                }
            } else {
                t tVar2 = (t) entry2.getKey();
                Set set = (Set) ((Collection) entry2.getValue());
                p pVar2 = new p();
                pVar2.f7909b = null;
                pVar2.f7908a = Collections.newSetFromMap(new ConcurrentHashMap());
                pVar2.f7908a.addAll(set);
                hashMap.put(tVar2, pVar2);
            }
        }
        return arrayList;
    }
}
