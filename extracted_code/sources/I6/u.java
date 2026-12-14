package I6;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes3.dex */
public final class u implements com.bumptech.glide.load.data.e, com.bumptech.glide.load.data.d {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f7557a;

    /* renamed from: b, reason: collision with root package name */
    public final Q1.d f7558b;

    /* renamed from: c, reason: collision with root package name */
    public int f7559c;

    /* renamed from: d, reason: collision with root package name */
    public com.bumptech.glide.f f7560d;

    /* renamed from: e, reason: collision with root package name */
    public com.bumptech.glide.load.data.d f7561e;

    /* renamed from: f, reason: collision with root package name */
    public List f7562f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f7563g;

    public u(ArrayList arrayList, Q1.d dVar) {
        this.f7558b = dVar;
        if (arrayList.isEmpty()) {
            throw new IllegalArgumentException("Must not be empty.");
        }
        this.f7557a = arrayList;
        this.f7559c = 0;
    }

    @Override // com.bumptech.glide.load.data.e
    public final void a() {
        List list = this.f7562f;
        if (list != null) {
            this.f7558b.a(list);
        }
        this.f7562f = null;
        Iterator it = this.f7557a.iterator();
        while (it.hasNext()) {
            ((com.bumptech.glide.load.data.e) it.next()).a();
        }
    }

    @Override // com.bumptech.glide.load.data.e
    public final Class b() {
        return ((com.bumptech.glide.load.data.e) this.f7557a.get(0)).b();
    }

    @Override // com.bumptech.glide.load.data.d
    public final void c(Exception exc) {
        List list = this.f7562f;
        Y6.g.c(list, "Argument must not be null");
        list.add(exc);
        g();
    }

    @Override // com.bumptech.glide.load.data.e
    public final void cancel() {
        this.f7563g = true;
        Iterator it = this.f7557a.iterator();
        while (it.hasNext()) {
            ((com.bumptech.glide.load.data.e) it.next()).cancel();
        }
    }

    @Override // com.bumptech.glide.load.data.e
    public final int d() {
        return ((com.bumptech.glide.load.data.e) this.f7557a.get(0)).d();
    }

    @Override // com.bumptech.glide.load.data.e
    public final void e(com.bumptech.glide.f fVar, com.bumptech.glide.load.data.d dVar) {
        this.f7560d = fVar;
        this.f7561e = dVar;
        this.f7562f = (List) this.f7558b.b();
        ((com.bumptech.glide.load.data.e) this.f7557a.get(this.f7559c)).e(fVar, this);
        if (this.f7563g) {
            cancel();
        }
    }

    @Override // com.bumptech.glide.load.data.d
    public final void f(Object obj) {
        if (obj != null) {
            this.f7561e.f(obj);
        } else {
            g();
        }
    }

    public final void g() {
        if (this.f7563g) {
            return;
        }
        if (this.f7559c < this.f7557a.size() - 1) {
            this.f7559c++;
            e(this.f7560d, this.f7561e);
        } else {
            Y6.g.b(this.f7562f);
            this.f7561e.c(new E6.z("Fetch failed", new ArrayList(this.f7562f)));
        }
    }
}
