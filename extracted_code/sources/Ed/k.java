package ed;

import java.util.Iterator;

/* loaded from: classes3.dex */
public final class k extends i {

    /* renamed from: f, reason: collision with root package name */
    public static final Object[] f44049f;

    /* renamed from: g, reason: collision with root package name */
    public static final k f44050g;

    /* renamed from: d, reason: collision with root package name */
    public final transient Object[] f44051d;

    /* renamed from: e, reason: collision with root package name */
    public final transient Object[] f44052e;

    static {
        Object[] objArr = new Object[0];
        f44049f = objArr;
        f44050g = new k(objArr, objArr);
    }

    public k(Object[] objArr, Object[] objArr2) {
        this.f44051d = objArr;
        this.f44052e = objArr2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj == null) {
            return false;
        }
        int length = this.f44052e.length;
        return false;
    }

    @Override // ed.AbstractC3202e
    public final int f(Object[] objArr) {
        System.arraycopy(this.f44051d, 0, objArr, 0, 0);
        return 0;
    }

    @Override // java.util.Collection, java.util.Set
    public final int hashCode() {
        return 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        j jVar = this.f44046b;
        if (jVar == null) {
            f fVar = h.f44044b;
            jVar = j.f44047d;
            this.f44046b = jVar;
        }
        return jVar.listIterator(0);
    }

    @Override // ed.AbstractC3202e
    public final int n() {
        return 0;
    }

    @Override // ed.AbstractC3202e
    public final int r() {
        return 0;
    }

    @Override // ed.AbstractC3202e
    public final Object[] s() {
        return this.f44051d;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return 0;
    }
}
