package ya;

import android.os.Handler;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class x extends AbstractList {

    /* renamed from: e, reason: collision with root package name */
    public static final AtomicInteger f58464e = new AtomicInteger();

    /* renamed from: a, reason: collision with root package name */
    public Handler f58465a;

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f58467c;

    /* renamed from: b, reason: collision with root package name */
    public final String f58466b = String.valueOf(Integer.valueOf(f58464e.incrementAndGet()));

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f58468d = new ArrayList();

    public x(Collection collection) {
        this.f58467c = new ArrayList(collection);
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i10, Object obj) {
        v element = (v) obj;
        Intrinsics.d(element, "element");
        this.f58467c.add(i10, element);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        this.f58467c.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj == null ? true : obj instanceof v) {
            return super.contains((v) obj);
        }
        return false;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i10) {
        return (v) this.f58467c.get(i10);
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj == null ? true : obj instanceof v) {
            return super.indexOf((v) obj);
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj == null ? true : obj instanceof v) {
            return super.lastIndexOf((v) obj);
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean remove(Object obj) {
        if (obj == null ? true : obj instanceof v) {
            return super.remove((v) obj);
        }
        return false;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i10, Object obj) {
        v element = (v) obj;
        Intrinsics.d(element, "element");
        return (v) this.f58467c.set(i10, element);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f58467c.size();
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object remove(int i10) {
        return (v) this.f58467c.remove(i10);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        v element = (v) obj;
        Intrinsics.d(element, "element");
        return this.f58467c.add(element);
    }

    public x(v... vVarArr) {
        this.f58467c = new ArrayList(ArraysKt.o(vVarArr));
    }
}
