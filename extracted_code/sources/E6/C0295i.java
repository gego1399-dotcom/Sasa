package E6;

import G0.C0398g;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: E6.i, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0295i {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f4017a = new ArrayList();

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f4018b = new ArrayList();

    /* renamed from: c, reason: collision with root package name */
    public com.bumptech.glide.e f4019c;

    /* renamed from: d, reason: collision with root package name */
    public Object f4020d;

    /* renamed from: e, reason: collision with root package name */
    public int f4021e;

    /* renamed from: f, reason: collision with root package name */
    public int f4022f;

    /* renamed from: g, reason: collision with root package name */
    public Class f4023g;

    /* renamed from: h, reason: collision with root package name */
    public n f4024h;

    /* renamed from: i, reason: collision with root package name */
    public C6.i f4025i;

    /* renamed from: j, reason: collision with root package name */
    public Map f4026j;

    /* renamed from: k, reason: collision with root package name */
    public Class f4027k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f4028l;
    public boolean m;
    public C6.f n;

    /* renamed from: o, reason: collision with root package name */
    public com.bumptech.glide.f f4029o;

    /* renamed from: p, reason: collision with root package name */
    public l f4030p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f4031q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f4032r;

    public final ArrayList a() {
        boolean z5 = this.m;
        ArrayList arrayList = this.f4018b;
        if (!z5) {
            this.m = true;
            arrayList.clear();
            ArrayList b7 = b();
            int size = b7.size();
            for (int i10 = 0; i10 < size; i10++) {
                I6.p pVar = (I6.p) b7.get(i10);
                C6.f fVar = pVar.f7551a;
                List list = pVar.f7552b;
                if (!arrayList.contains(fVar)) {
                    arrayList.add(pVar.f7551a);
                }
                for (int i11 = 0; i11 < list.size(); i11++) {
                    if (!arrayList.contains(list.get(i11))) {
                        arrayList.add(list.get(i11));
                    }
                }
            }
        }
        return arrayList;
    }

    public final ArrayList b() {
        boolean z5 = this.f4028l;
        ArrayList arrayList = this.f4017a;
        if (!z5) {
            this.f4028l = true;
            arrayList.clear();
            List f6 = this.f4019c.a().f(this.f4020d);
            int size = f6.size();
            for (int i10 = 0; i10 < size; i10++) {
                I6.p a2 = ((I6.q) f6.get(i10)).a(this.f4020d, this.f4021e, this.f4022f, this.f4025i);
                if (a2 != null) {
                    arrayList.add(a2);
                }
            }
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final C c(Class cls) {
        C c2;
        Class cls2;
        Class cls3;
        Class cls4;
        C c4;
        ArrayList arrayList;
        Q6.a aVar;
        Class cls5 = cls;
        com.bumptech.glide.l a2 = this.f4019c.a();
        Class cls6 = this.f4023g;
        Class cls7 = this.f4027k;
        T6.b bVar = a2.f25515i;
        Y6.k kVar = (Y6.k) bVar.f15663b.getAndSet(null);
        if (kVar == null) {
            kVar = new Y6.k();
        }
        kVar.f18679a = cls5;
        kVar.f18680b = cls6;
        kVar.f18681c = cls7;
        synchronized (bVar.f15662a) {
            c2 = (C) bVar.f15662a.get(kVar);
        }
        bVar.f15663b.set(kVar);
        a2.f25515i.getClass();
        if (T6.b.f15661c.equals(c2)) {
            return null;
        }
        if (c2 != null) {
            return c2;
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = a2.f25509c.N0(cls5, cls6).iterator();
        while (it.hasNext()) {
            Class<?> cls8 = (Class) it.next();
            Iterator it2 = a2.f25512f.m(cls8, cls7).iterator();
            while (it2.hasNext()) {
                Class cls9 = (Class) it2.next();
                Y.i iVar = a2.f25509c;
                synchronized (iVar) {
                    arrayList = new ArrayList();
                    Iterator it3 = ((ArrayList) iVar.f18534a).iterator();
                    while (it3.hasNext()) {
                        List<T6.c> list = (List) ((HashMap) iVar.f18535b).get((String) it3.next());
                        if (list != null) {
                            for (T6.c cVar : list) {
                                if (cVar.f15664a.isAssignableFrom(cls5) && cls8.isAssignableFrom(cVar.f15665b)) {
                                    arrayList.add(cVar.f15666c);
                                }
                            }
                        }
                    }
                }
                C0398g c0398g = a2.f25512f;
                synchronized (c0398g) {
                    if (!cls9.isAssignableFrom(cls8)) {
                        Iterator it4 = c0398g.f5385b.iterator();
                        while (it4.hasNext()) {
                            Q6.b bVar2 = (Q6.b) it4.next();
                            if (bVar2.f12787a.isAssignableFrom(cls8) && cls9.isAssignableFrom(bVar2.f12788b)) {
                                aVar = bVar2.f12789c;
                            } else {
                                cls5 = cls;
                            }
                        }
                        throw new IllegalArgumentException("No transcoder registered to transcode from " + cls8 + " to " + cls9);
                    }
                    aVar = Q6.c.f12790b;
                }
                arrayList2.add(new k(cls5, cls8, cls9, arrayList, aVar, a2.f25516j));
                cls5 = cls;
            }
            cls5 = cls;
        }
        if (arrayList2.isEmpty()) {
            cls2 = cls;
            cls3 = cls6;
            cls4 = cls7;
            c4 = null;
        } else {
            cls2 = cls;
            cls3 = cls6;
            cls4 = cls7;
            c4 = new C(cls2, cls3, cls4, arrayList2, a2.f25516j);
        }
        T6.b bVar3 = a2.f25515i;
        synchronized (bVar3.f15662a) {
            bVar3.f15662a.put(new Y6.k(cls2, cls3, cls4), c4 != null ? c4 : T6.b.f15661c);
        }
        return c4;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0027, code lost:
    
        r1 = r3.f15660b;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final C6.b d(java.lang.Object r6) {
        /*
            r5 = this;
            com.bumptech.glide.e r0 = r5.f4019c
            com.bumptech.glide.l r0 = r0.a()
            G0.g r0 = r0.f25508b
            java.lang.Class r1 = r6.getClass()
            monitor-enter(r0)
            java.util.ArrayList r2 = r0.f5385b     // Catch: java.lang.Throwable -> L2b
            java.util.Iterator r2 = r2.iterator()     // Catch: java.lang.Throwable -> L2b
        L13:
            boolean r3 = r2.hasNext()     // Catch: java.lang.Throwable -> L2b
            if (r3 == 0) goto L2d
            java.lang.Object r3 = r2.next()     // Catch: java.lang.Throwable -> L2b
            T6.a r3 = (T6.a) r3     // Catch: java.lang.Throwable -> L2b
            java.lang.Class r4 = r3.f15659a     // Catch: java.lang.Throwable -> L2b
            boolean r4 = r4.isAssignableFrom(r1)     // Catch: java.lang.Throwable -> L2b
            if (r4 == 0) goto L13
            C6.b r1 = r3.f15660b     // Catch: java.lang.Throwable -> L2b
            monitor-exit(r0)
            goto L2f
        L2b:
            r6 = move-exception
            goto L42
        L2d:
            monitor-exit(r0)
            r1 = 0
        L2f:
            if (r1 == 0) goto L32
            return r1
        L32:
            com.bumptech.glide.k r0 = new com.bumptech.glide.k
            java.lang.Class r6 = r6.getClass()
            java.lang.String r1 = "Failed to find source encoder for data class: "
            java.lang.String r6 = Rh.C.o(r1, r6)
            r0.<init>(r6)
            throw r0
        L42:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L2b
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: E6.C0295i.d(java.lang.Object):C6.b");
    }

    public final C6.m e(Class cls) {
        C6.m mVar = (C6.m) this.f4026j.get(cls);
        if (mVar == null) {
            Iterator it = this.f4026j.entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry entry = (Map.Entry) it.next();
                if (((Class) entry.getKey()).isAssignableFrom(cls)) {
                    mVar = (C6.m) entry.getValue();
                    break;
                }
            }
        }
        if (mVar != null) {
            return mVar;
        }
        if (!this.f4026j.isEmpty() || !this.f4031q) {
            return K6.c.f9089b;
        }
        throw new IllegalArgumentException("Missing transformation for " + cls + ". If you wish to ignore unknown resource types, use the optional transformation methods.");
    }
}
