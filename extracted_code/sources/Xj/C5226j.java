package xj;

import java.io.InvalidObjectException;
import java.io.NotSerializableException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: xj.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5226j extends kotlin.collections.j implements Serializable {

    /* renamed from: b, reason: collision with root package name */
    public static final C5226j f57685b;

    /* renamed from: a, reason: collision with root package name */
    public final C5222f f57686a;

    static {
        C5222f c5222f = C5222f.n;
        f57685b = new C5226j(C5222f.n);
    }

    public C5226j(C5222f backing) {
        Intrinsics.d(backing, "backing");
        this.f57686a = backing;
    }

    private final void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization is supported via proxy only");
    }

    private final Object writeReplace() {
        if (this.f57686a.m) {
            return new C5224h(this, 1);
        }
        throw new NotSerializableException("The set cannot be serialized while it is being built.");
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        return this.f57686a.a(obj) >= 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean addAll(Collection elements) {
        Intrinsics.d(elements, "elements");
        this.f57686a.c();
        return super.addAll(elements);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        this.f57686a.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.f57686a.containsKey(obj);
    }

    @Override // kotlin.collections.j
    public final int f() {
        return this.f57686a.f57676i;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        return this.f57686a.isEmpty();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        C5222f c5222f = this.f57686a;
        c5222f.getClass();
        return new C5221e(c5222f);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        C5222f c5222f = this.f57686a;
        c5222f.c();
        int h6 = c5222f.h(obj);
        if (h6 < 0) {
            return false;
        }
        c5222f.l(h6);
        return true;
    }

    @Override // java.util.AbstractSet, java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean removeAll(Collection elements) {
        Intrinsics.d(elements, "elements");
        this.f57686a.c();
        return super.removeAll(elements);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean retainAll(Collection elements) {
        Intrinsics.d(elements, "elements");
        this.f57686a.c();
        return super.retainAll(elements);
    }

    public C5226j() {
        this(new C5222f());
    }
}
