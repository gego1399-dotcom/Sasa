package E6;

import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import y.C5263f;

/* loaded from: classes3.dex */
public final class F implements InterfaceC0294h, com.bumptech.glide.load.data.d {

    /* renamed from: a, reason: collision with root package name */
    public final j f3973a;

    /* renamed from: b, reason: collision with root package name */
    public final C0295i f3974b;

    /* renamed from: c, reason: collision with root package name */
    public int f3975c;

    /* renamed from: d, reason: collision with root package name */
    public int f3976d = -1;

    /* renamed from: e, reason: collision with root package name */
    public C6.f f3977e;

    /* renamed from: f, reason: collision with root package name */
    public List f3978f;

    /* renamed from: g, reason: collision with root package name */
    public int f3979g;

    /* renamed from: h, reason: collision with root package name */
    public volatile I6.p f3980h;

    /* renamed from: i, reason: collision with root package name */
    public File f3981i;

    /* renamed from: j, reason: collision with root package name */
    public G f3982j;

    public F(C0295i c0295i, j jVar) {
        this.f3974b = c0295i;
        this.f3973a = jVar;
    }

    @Override // E6.InterfaceC0294h
    public final boolean a() {
        List list;
        ArrayList c2;
        ArrayList a2 = this.f3974b.a();
        boolean z5 = false;
        if (!a2.isEmpty()) {
            C0295i c0295i = this.f3974b;
            com.bumptech.glide.l a10 = c0295i.f4019c.a();
            Class<?> cls = c0295i.f4020d.getClass();
            Class cls2 = c0295i.f4023g;
            Class cls3 = c0295i.f4027k;
            io.sentry.internal.debugmeta.b bVar = a10.f25514h;
            Y6.k kVar = (Y6.k) ((AtomicReference) bVar.f49152b).getAndSet(null);
            if (kVar == null) {
                kVar = new Y6.k(cls, cls2, cls3);
            } else {
                kVar.f18679a = cls;
                kVar.f18680b = cls2;
                kVar.f18681c = cls3;
            }
            synchronized (((C5263f) bVar.f49153c)) {
                list = (List) ((C5263f) bVar.f49153c).get(kVar);
            }
            ((AtomicReference) bVar.f49152b).set(kVar);
            List list2 = list;
            if (list == null) {
                ArrayList arrayList = new ArrayList();
                I6.t tVar = a10.f25507a;
                synchronized (tVar) {
                    c2 = tVar.f7555a.c(cls);
                }
                Iterator it = c2.iterator();
                while (it.hasNext()) {
                    Iterator it2 = a10.f25509c.N0((Class) it.next(), cls2).iterator();
                    while (it2.hasNext()) {
                        Class cls4 = (Class) it2.next();
                        if (!a10.f25512f.m(cls4, cls3).isEmpty() && !arrayList.contains(cls4)) {
                            arrayList.add(cls4);
                        }
                    }
                }
                io.sentry.internal.debugmeta.b bVar2 = a10.f25514h;
                List unmodifiableList = Collections.unmodifiableList(arrayList);
                synchronized (((C5263f) bVar2.f49153c)) {
                    ((C5263f) bVar2.f49153c).put(new Y6.k(cls, cls2, cls3), unmodifiableList);
                }
                list2 = arrayList;
            }
            if (!list2.isEmpty()) {
                while (true) {
                    List list3 = this.f3978f;
                    if (list3 != null && this.f3979g < list3.size()) {
                        this.f3980h = null;
                        while (!z5 && this.f3979g < this.f3978f.size()) {
                            List list4 = this.f3978f;
                            int i10 = this.f3979g;
                            this.f3979g = i10 + 1;
                            I6.q qVar = (I6.q) list4.get(i10);
                            File file = this.f3981i;
                            C0295i c0295i2 = this.f3974b;
                            this.f3980h = qVar.a(file, c0295i2.f4021e, c0295i2.f4022f, c0295i2.f4025i);
                            if (this.f3980h != null && this.f3974b.c(this.f3980h.f7553c.b()) != null) {
                                this.f3980h.f7553c.e(this.f3974b.f4029o, this);
                                z5 = true;
                            }
                        }
                        return z5;
                    }
                    int i11 = this.f3976d + 1;
                    this.f3976d = i11;
                    if (i11 >= list2.size()) {
                        int i12 = this.f3975c + 1;
                        this.f3975c = i12;
                        if (i12 >= a2.size()) {
                            break;
                        }
                        this.f3976d = 0;
                    }
                    C6.f fVar = (C6.f) a2.get(this.f3975c);
                    Class cls5 = (Class) list2.get(this.f3976d);
                    C6.m e10 = this.f3974b.e(cls5);
                    C0295i c0295i3 = this.f3974b;
                    this.f3982j = new G(c0295i3.f4019c.f25492a, fVar, c0295i3.n, c0295i3.f4021e, c0295i3.f4022f, e10, cls5, c0295i3.f4025i);
                    File a11 = c0295i3.f4024h.a().a(this.f3982j);
                    this.f3981i = a11;
                    if (a11 != null) {
                        this.f3977e = fVar;
                        this.f3978f = this.f3974b.f4019c.a().f(a11);
                        this.f3979g = 0;
                    }
                }
            } else if (!File.class.equals(this.f3974b.f4027k)) {
                throw new IllegalStateException("Failed to find any load path from " + this.f3974b.f4020d.getClass() + " to " + this.f3974b.f4027k);
            }
        }
        return false;
    }

    @Override // com.bumptech.glide.load.data.d
    public final void c(Exception exc) {
        this.f3973a.c(this.f3982j, exc, this.f3980h.f7553c, 4);
    }

    @Override // E6.InterfaceC0294h
    public final void cancel() {
        I6.p pVar = this.f3980h;
        if (pVar != null) {
            pVar.f7553c.cancel();
        }
    }

    @Override // com.bumptech.glide.load.data.d
    public final void f(Object obj) {
        this.f3973a.b(this.f3977e, obj, this.f3980h.f7553c, 4, this.f3982j);
    }
}
