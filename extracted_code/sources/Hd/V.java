package hd;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.util.Collections;
import java.util.Comparator;
import java.util.NavigableSet;
import java.util.SortedSet;

/* loaded from: classes3.dex */
public abstract class V extends S implements NavigableSet, B0 {

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f46247f = 0;

    /* renamed from: d, reason: collision with root package name */
    public final transient Comparator f46248d;

    /* renamed from: e, reason: collision with root package name */
    public transient V f46249e;

    public V(Comparator comparator) {
        this.f46248d = comparator;
    }

    public static t0 E(Comparator comparator) {
        return j0.f46294a.equals(comparator) ? t0.f46347h : new t0(l0.f46302e, comparator);
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    @Override // java.util.NavigableSet
    /* renamed from: F, reason: merged with bridge method [inline-methods] */
    public final t0 subSet(Object obj, boolean z5, Object obj2, boolean z6) {
        obj.getClass();
        obj2.getClass();
        P4.y.k(this.f46248d.compare(obj, obj2) <= 0);
        t0 t0Var = (t0) this;
        t0 G5 = t0Var.G(t0Var.I(obj, z5), t0Var.f46348g.size());
        return G5.G(0, G5.H(obj2, z6));
    }

    @Override // java.util.SortedSet
    public final Comparator comparator() {
        return this.f46248d;
    }

    @Override // java.util.NavigableSet
    public final NavigableSet descendingSet() {
        V v10 = this.f46249e;
        if (v10 == null) {
            t0 t0Var = (t0) this;
            Comparator reverseOrder = Collections.reverseOrder(t0Var.f46248d);
            v10 = t0Var.isEmpty() ? E(reverseOrder) : new t0(t0Var.f46348g.K(), reverseOrder);
            this.f46249e = v10;
            v10.f46249e = this;
        }
        return v10;
    }

    @Override // java.util.NavigableSet
    public final NavigableSet headSet(Object obj, boolean z5) {
        obj.getClass();
        t0 t0Var = (t0) this;
        return t0Var.G(0, t0Var.H(obj, z5));
    }

    @Override // java.util.NavigableSet
    public final Object pollFirst() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.NavigableSet
    public final Object pollLast() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.NavigableSet
    public final NavigableSet tailSet(Object obj, boolean z5) {
        obj.getClass();
        t0 t0Var = (t0) this;
        return t0Var.G(t0Var.I(obj, z5), t0Var.f46348g.size());
    }

    @Override // hd.S, hd.C
    public Object writeReplace() {
        return new U(this.f46248d, toArray(C.f46216a));
    }

    @Override // java.util.NavigableSet, java.util.SortedSet
    public final SortedSet subSet(Object obj, Object obj2) {
        return subSet(obj, true, obj2, false);
    }

    @Override // java.util.NavigableSet, java.util.SortedSet
    public final SortedSet headSet(Object obj) {
        obj.getClass();
        t0 t0Var = (t0) this;
        return t0Var.G(0, t0Var.H(obj, false));
    }

    @Override // java.util.NavigableSet, java.util.SortedSet
    public final SortedSet tailSet(Object obj) {
        obj.getClass();
        t0 t0Var = (t0) this;
        return t0Var.G(t0Var.I(obj, true), t0Var.f46348g.size());
    }
}
