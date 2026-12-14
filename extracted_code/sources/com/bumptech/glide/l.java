package com.bumptech.glide;

import G0.C0398g;
import I6.q;
import I6.r;
import I6.s;
import I6.t;
import I6.v;
import I6.w;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes3.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    public final t f25507a;

    /* renamed from: b, reason: collision with root package name */
    public final C0398g f25508b;

    /* renamed from: c, reason: collision with root package name */
    public final Y.i f25509c;

    /* renamed from: d, reason: collision with root package name */
    public final C0398g f25510d;

    /* renamed from: e, reason: collision with root package name */
    public final com.bumptech.glide.load.data.h f25511e;

    /* renamed from: f, reason: collision with root package name */
    public final C0398g f25512f;

    /* renamed from: g, reason: collision with root package name */
    public final C0398g f25513g;

    /* renamed from: h, reason: collision with root package name */
    public final io.sentry.internal.debugmeta.b f25514h = new io.sentry.internal.debugmeta.b(26);

    /* renamed from: i, reason: collision with root package name */
    public final T6.b f25515i = new T6.b();

    /* renamed from: j, reason: collision with root package name */
    public final com.google.android.gms.auth.api.signin.internal.i f25516j;

    public l() {
        com.google.android.gms.auth.api.signin.internal.i iVar = new com.google.android.gms.auth.api.signin.internal.i(new Q1.f(20), new V2.f(17), new V2.f(18));
        this.f25516j = iVar;
        this.f25507a = new t(iVar);
        this.f25508b = new C0398g(2, (byte) 0);
        this.f25509c = new Y.i(28);
        this.f25510d = new C0398g(4, (byte) 0);
        this.f25511e = new com.bumptech.glide.load.data.h();
        this.f25512f = new C0398g(1, (byte) 0);
        this.f25513g = new C0398g(3, (byte) 0);
        List asList = Arrays.asList("Animation", "Bitmap", "BitmapDrawable");
        ArrayList arrayList = new ArrayList(asList.size());
        arrayList.add("legacy_prepend_all");
        Iterator it = asList.iterator();
        while (it.hasNext()) {
            arrayList.add((String) it.next());
        }
        arrayList.add("legacy_append");
        Y.i iVar2 = this.f25509c;
        synchronized (iVar2) {
            try {
                ArrayList arrayList2 = new ArrayList((ArrayList) iVar2.f18534a);
                ((ArrayList) iVar2.f18534a).clear();
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    ((ArrayList) iVar2.f18534a).add((String) it2.next());
                }
                Iterator it3 = arrayList2.iterator();
                while (it3.hasNext()) {
                    String str = (String) it3.next();
                    if (!arrayList.contains(str)) {
                        ((ArrayList) iVar2.f18534a).add(str);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void a(Class cls, C6.b bVar) {
        C0398g c0398g = this.f25508b;
        synchronized (c0398g) {
            c0398g.f5385b.add(new T6.a(cls, bVar));
        }
    }

    public final void b(Class cls, C6.l lVar) {
        C0398g c0398g = this.f25510d;
        synchronized (c0398g) {
            c0398g.f5385b.add(new T6.d(cls, lVar));
        }
    }

    public final void c(Class cls, Class cls2, r rVar) {
        t tVar = this.f25507a;
        synchronized (tVar) {
            w wVar = tVar.f7555a;
            synchronized (wVar) {
                try {
                    v vVar = new v(cls, cls2, rVar);
                    ArrayList arrayList = wVar.f7569a;
                    arrayList.add(arrayList.size(), vVar);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            tVar.f7556b.f8121b.clear();
        }
    }

    public final void d(String str, Class cls, Class cls2, C6.k kVar) {
        Y.i iVar = this.f25509c;
        synchronized (iVar) {
            iVar.L0(str).add(new T6.c(cls, cls2, kVar));
        }
    }

    public final ArrayList e() {
        ArrayList arrayList;
        C0398g c0398g = this.f25513g;
        synchronized (c0398g) {
            arrayList = c0398g.f5385b;
        }
        if (arrayList.isEmpty()) {
            throw new h();
        }
        return arrayList;
    }

    public final List f(Object obj) {
        List list;
        t tVar = this.f25507a;
        tVar.getClass();
        Class<?> cls = obj.getClass();
        synchronized (tVar) {
            s sVar = (s) tVar.f7556b.f8121b.get(cls);
            list = sVar == null ? null : sVar.f7554a;
            if (list == null) {
                list = Collections.unmodifiableList(tVar.f7555a.b(cls));
                if (((s) tVar.f7556b.f8121b.put(cls, new s(list))) != null) {
                    throw new IllegalStateException("Already cached loaders for model: " + cls);
                }
            }
        }
        if (list.isEmpty()) {
            throw new i("Failed to find any ModelLoaders registered for model class: " + obj.getClass());
        }
        int size = list.size();
        List list2 = Collections.EMPTY_LIST;
        boolean z5 = true;
        for (int i10 = 0; i10 < size; i10++) {
            q qVar = (q) list.get(i10);
            if (qVar.b(obj)) {
                if (z5) {
                    list2 = new ArrayList(size - i10);
                    z5 = false;
                }
                list2.add(qVar);
            }
        }
        if (!list2.isEmpty()) {
            return list2;
        }
        throw new i("Found ModelLoaders for model class: " + list + ", but none that handle this specific model instance: " + obj);
    }

    public final com.bumptech.glide.load.data.g g(Object obj) {
        com.bumptech.glide.load.data.g a2;
        com.bumptech.glide.load.data.h hVar = this.f25511e;
        synchronized (hVar) {
            try {
                Y6.g.b(obj);
                com.bumptech.glide.load.data.f fVar = (com.bumptech.glide.load.data.f) ((HashMap) hVar.f25530b).get(obj.getClass());
                if (fVar == null) {
                    Iterator it = ((HashMap) hVar.f25530b).values().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        com.bumptech.glide.load.data.f fVar2 = (com.bumptech.glide.load.data.f) it.next();
                        if (fVar2.b().isAssignableFrom(obj.getClass())) {
                            fVar = fVar2;
                            break;
                        }
                    }
                }
                if (fVar == null) {
                    fVar = com.bumptech.glide.load.data.h.f25528c;
                }
                a2 = fVar.a(obj);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return a2;
    }

    public final void h(com.bumptech.glide.load.data.f fVar) {
        com.bumptech.glide.load.data.h hVar = this.f25511e;
        synchronized (hVar) {
            ((HashMap) hVar.f25530b).put(fVar.b(), fVar);
        }
    }

    public final void i(Class cls, Class cls2, Q6.a aVar) {
        C0398g c0398g = this.f25512f;
        synchronized (c0398g) {
            c0398g.f5385b.add(new Q6.b(cls, cls2, aVar));
        }
    }
}
