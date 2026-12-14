package com.google.android.recaptcha.internal;

import hd.C3566a;
import hd.C3585q;
import hd.C3587t;
import java.io.Serializable;
import java.util.AbstractCollection;
import java.util.AbstractMap;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;

/* renamed from: com.google.android.recaptcha.internal.d5, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2406d5 extends AbstractCollection {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32252a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f32253b;

    public /* synthetic */ C2406d5(int i10, Serializable serializable) {
        this.f32252a = i10;
        this.f32253b = serializable;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        switch (this.f32252a) {
            case 0:
                ((C2415e5) this.f32253b).clear();
                break;
            case 1:
                ((hd.h0) this.f32253b).f();
                break;
            case 2:
                ((C3587t) this.f32253b).clear();
                break;
            default:
                ((AbstractMap) this.f32253b).clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean contains(Object obj) {
        switch (this.f32252a) {
            case 1:
                return ((hd.h0) this.f32253b).b(obj);
            case 2:
            default:
                return super.contains(obj);
            case 3:
                return ((AbstractMap) this.f32253b).containsValue(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean isEmpty() {
        switch (this.f32252a) {
            case 3:
                return ((AbstractMap) this.f32253b).isEmpty();
            default:
                return super.isEmpty();
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        switch (this.f32252a) {
            case 0:
                C2415e5 c2415e5 = (C2415e5) this.f32253b;
                Map d7 = c2415e5.d();
                return d7 != null ? d7.values().iterator() : new Z4(c2415e5, 2);
            case 1:
                return new C3566a((hd.h0) this.f32253b);
            case 2:
                C3587t c3587t = (C3587t) this.f32253b;
                Map c2 = c3587t.c();
                return c2 != null ? c2.values().iterator() : new C3585q(c3587t, 2);
            default:
                return new hd.f0(((AbstractMap) this.f32253b).entrySet().iterator());
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean remove(Object obj) {
        switch (this.f32252a) {
            case 3:
                AbstractMap abstractMap = (AbstractMap) this.f32253b;
                try {
                    return super.remove(obj);
                } catch (UnsupportedOperationException unused) {
                    for (Map.Entry entry : abstractMap.entrySet()) {
                        if (Ol.l.w(obj, entry.getValue())) {
                            abstractMap.remove(entry.getKey());
                            return true;
                        }
                    }
                    return false;
                }
            default:
                return super.remove(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean removeAll(Collection collection) {
        switch (this.f32252a) {
            case 3:
                AbstractMap abstractMap = (AbstractMap) this.f32253b;
                try {
                    collection.getClass();
                    return super.removeAll(collection);
                } catch (UnsupportedOperationException unused) {
                    HashSet hashSet = new HashSet();
                    for (Map.Entry entry : abstractMap.entrySet()) {
                        if (collection.contains(entry.getValue())) {
                            hashSet.add(entry.getKey());
                        }
                    }
                    return abstractMap.keySet().removeAll(hashSet);
                }
            default:
                return super.removeAll(collection);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public boolean retainAll(Collection collection) {
        switch (this.f32252a) {
            case 3:
                AbstractMap abstractMap = (AbstractMap) this.f32253b;
                try {
                    collection.getClass();
                    return super.retainAll(collection);
                } catch (UnsupportedOperationException unused) {
                    HashSet hashSet = new HashSet();
                    for (Map.Entry entry : abstractMap.entrySet()) {
                        if (collection.contains(entry.getValue())) {
                            hashSet.add(entry.getKey());
                        }
                    }
                    return abstractMap.keySet().retainAll(hashSet);
                }
            default:
                return super.retainAll(collection);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        switch (this.f32252a) {
            case 0:
                return ((C2415e5) this.f32253b).size();
            case 1:
                return ((hd.h0) this.f32253b).f46289e;
            case 2:
                return ((C3587t) this.f32253b).size();
            default:
                return ((AbstractMap) this.f32253b).size();
        }
    }

    public C2406d5(AbstractMap abstractMap) {
        this.f32252a = 3;
        this.f32253b = abstractMap;
    }
}
