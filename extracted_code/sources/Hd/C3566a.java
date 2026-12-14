package hd;

import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* renamed from: hd.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3566a implements Iterator {

    /* renamed from: a, reason: collision with root package name */
    public final Iterator f46259a;

    /* renamed from: b, reason: collision with root package name */
    public Object f46260b = null;

    /* renamed from: c, reason: collision with root package name */
    public Collection f46261c = null;

    /* renamed from: d, reason: collision with root package name */
    public Iterator f46262d = X.f46255a;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h0 f46263e;

    public C3566a(h0 h0Var) {
        this.f46263e = h0Var;
        this.f46259a = h0Var.f46288d.entrySet().iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f46259a.hasNext() || this.f46262d.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!this.f46262d.hasNext()) {
            Map.Entry entry = (Map.Entry) this.f46259a.next();
            this.f46260b = entry.getKey();
            Collection collection = (Collection) entry.getValue();
            this.f46261c = collection;
            this.f46262d = collection.iterator();
        }
        return this.f46262d.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.f46262d.remove();
        Collection collection = this.f46261c;
        Objects.requireNonNull(collection);
        if (collection.isEmpty()) {
            this.f46259a.remove();
        }
        h0 h0Var = this.f46263e;
        h0Var.f46289e--;
    }
}
