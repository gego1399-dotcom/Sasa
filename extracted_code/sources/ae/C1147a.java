package ae;

import B.V0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: ae.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1147a extends AbstractC1148b {

    /* renamed from: a, reason: collision with root package name */
    public final Object[] f19914a;

    /* renamed from: b, reason: collision with root package name */
    public final Object[] f19915b;

    /* renamed from: c, reason: collision with root package name */
    public final Comparator f19916c;

    public C1147a(Comparator comparator) {
        this.f19914a = new Object[0];
        this.f19915b = new Object[0];
        this.f19916c = comparator;
    }

    public static C1147a A(List list, Map map, Comparator comparator) {
        Collections.sort(list, comparator);
        int size = list.size();
        Object[] objArr = new Object[size];
        Object[] objArr2 = new Object[size];
        int i10 = 0;
        for (Object obj : list) {
            objArr[i10] = obj;
            objArr2[i10] = map.get(obj);
            i10++;
        }
        return new C1147a(comparator, objArr, objArr2);
    }

    public final int B(Object obj) {
        int i10 = 0;
        for (Object obj2 : this.f19914a) {
            if (this.f19916c.compare(obj, obj2) == 0) {
                return i10;
            }
            i10++;
        }
        return -1;
    }

    @Override // ae.AbstractC1148b
    public final Iterator G0() {
        return new Zk.k(this, this.f19914a.length - 1, true);
    }

    @Override // ae.AbstractC1148b
    public final boolean f(Object obj) {
        return B(obj) != -1;
    }

    @Override // ae.AbstractC1148b
    public final boolean isEmpty() {
        return this.f19914a.length == 0;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new Zk.k(this, 0, false);
    }

    @Override // ae.AbstractC1148b
    public final Object n(le.c cVar) {
        int B10 = B(cVar);
        if (B10 != -1) {
            return this.f19915b[B10];
        }
        return null;
    }

    @Override // ae.AbstractC1148b
    public final Comparator r() {
        return this.f19916c;
    }

    @Override // ae.AbstractC1148b
    public final Object s() {
        Object[] objArr = this.f19914a;
        if (objArr.length > 0) {
            return objArr[objArr.length - 1];
        }
        return null;
    }

    @Override // ae.AbstractC1148b
    public final int size() {
        return this.f19914a.length;
    }

    @Override // ae.AbstractC1148b
    public final Object t() {
        Object[] objArr = this.f19914a;
        if (objArr.length > 0) {
            return objArr[0];
        }
        return null;
    }

    @Override // ae.AbstractC1148b
    public final Object w(Object obj) {
        int B10 = B(obj);
        if (B10 == -1) {
            throw new IllegalArgumentException("Can't find predecessor of nonexistent key");
        }
        if (B10 <= 0) {
            return null;
        }
        return this.f19914a[B10 - 1];
    }

    @Override // ae.AbstractC1148b
    public final void x(com.bumptech.glide.d dVar) {
        int i10 = 0;
        while (true) {
            Object[] objArr = this.f19914a;
            if (i10 >= objArr.length) {
                return;
            }
            dVar.Q(objArr[i10], this.f19915b[i10]);
            i10++;
        }
    }

    @Override // ae.AbstractC1148b
    public final AbstractC1148b y(Iterable iterable, Object obj) {
        int B10 = B(obj);
        Comparator comparator = this.f19916c;
        Object[] objArr = this.f19915b;
        Object[] objArr2 = this.f19914a;
        if (B10 != -1) {
            if (objArr2[B10] == obj && objArr[B10] == iterable) {
                return this;
            }
            int length = objArr2.length;
            Object[] objArr3 = new Object[length];
            System.arraycopy(objArr2, 0, objArr3, 0, length);
            objArr3[B10] = obj;
            int length2 = objArr.length;
            Object[] objArr4 = new Object[length2];
            System.arraycopy(objArr, 0, objArr4, 0, length2);
            objArr4[B10] = iterable;
            return new C1147a(comparator, objArr3, objArr4);
        }
        if (objArr2.length > 25) {
            HashMap hashMap = new HashMap(objArr2.length + 1);
            for (int i10 = 0; i10 < objArr2.length; i10++) {
                hashMap.put(objArr2[i10], objArr[i10]);
            }
            hashMap.put(obj, iterable);
            return V0.m(new ArrayList(hashMap.keySet()), hashMap, comparator);
        }
        int i11 = 0;
        while (i11 < objArr2.length && comparator.compare(objArr2[i11], obj) < 0) {
            i11++;
        }
        Object[] objArr5 = new Object[objArr2.length + 1];
        System.arraycopy(objArr2, 0, objArr5, 0, i11);
        objArr5[i11] = obj;
        int i12 = i11 + 1;
        System.arraycopy(objArr2, i11, objArr5, i12, (r1 - i11) - 1);
        Object[] objArr6 = new Object[objArr.length + 1];
        System.arraycopy(objArr, 0, objArr6, 0, i11);
        objArr6[i11] = iterable;
        System.arraycopy(objArr, i11, objArr6, i12, (r1 - i11) - 1);
        return new C1147a(comparator, objArr5, objArr6);
    }

    @Override // ae.AbstractC1148b
    public final AbstractC1148b z(Object obj) {
        int B10 = B(obj);
        if (B10 == -1) {
            return this;
        }
        Object[] objArr = this.f19914a;
        int length = objArr.length - 1;
        Object[] objArr2 = new Object[length];
        System.arraycopy(objArr, 0, objArr2, 0, B10);
        int i10 = B10 + 1;
        System.arraycopy(objArr, i10, objArr2, B10, length - B10);
        Object[] objArr3 = this.f19915b;
        int length2 = objArr3.length - 1;
        Object[] objArr4 = new Object[length2];
        System.arraycopy(objArr3, 0, objArr4, 0, B10);
        System.arraycopy(objArr3, i10, objArr4, B10, length2 - B10);
        return new C1147a(this.f19916c, objArr2, objArr4);
    }

    public C1147a(Comparator comparator, Object[] objArr, Object[] objArr2) {
        this.f19914a = objArr;
        this.f19915b = objArr2;
        this.f19916c = comparator;
    }
}
