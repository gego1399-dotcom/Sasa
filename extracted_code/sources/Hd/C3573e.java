package hd;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* renamed from: hd.e, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public class C3573e extends z0 {

    /* renamed from: a, reason: collision with root package name */
    public final Map f46281a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h0 f46282b;

    public C3573e(h0 h0Var, Map map) {
        this.f46282b = h0Var;
        map.getClass();
        this.f46281a = map;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        Iterator it = iterator();
        while (true) {
            C3570c c3570c = (C3570c) it;
            if (!c3570c.hasNext()) {
                return;
            }
            c3570c.next();
            c3570c.remove();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.f46281a.containsKey(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean containsAll(Collection collection) {
        return this.f46281a.keySet().containsAll(collection);
    }

    @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        return this == obj || this.f46281a.keySet().equals(obj);
    }

    @Override // java.util.AbstractSet, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.f46281a.keySet().hashCode();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        return this.f46281a.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new C3570c(this, this.f46281a.entrySet().iterator());
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        int i10;
        Collection collection = (Collection) this.f46281a.remove(obj);
        if (collection != null) {
            i10 = collection.size();
            collection.clear();
            this.f46282b.f46289e -= i10;
        } else {
            i10 = 0;
        }
        return i10 > 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f46281a.size();
    }
}
