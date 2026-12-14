package com.google.android.gms.internal.measurement;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.List;
import java.util.RandomAccess;

/* loaded from: classes.dex */
public final class R0 extends N implements RandomAccess {

    /* renamed from: d, reason: collision with root package name */
    public static final Object[] f29942d;

    /* renamed from: e, reason: collision with root package name */
    public static final R0 f29943e;

    /* renamed from: b, reason: collision with root package name */
    public Object[] f29944b;

    /* renamed from: c, reason: collision with root package name */
    public int f29945c;

    static {
        Object[] objArr = new Object[0];
        f29942d = objArr;
        f29943e = new R0(objArr, 0, false);
    }

    public R0(Object[] objArr, int i10, boolean z5) {
        super(z5);
        this.f29944b = objArr;
        this.f29945c = i10;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i10, Object obj) {
        int i11;
        f();
        if (i10 < 0 || i10 > (i11 = this.f29945c)) {
            throw new IndexOutOfBoundsException(P.c(this.f29945c, i10, (byte) 13, "Index:", ", Size:"));
        }
        int i12 = i10 + 1;
        Object[] objArr = this.f29944b;
        int length = objArr.length;
        if (i11 < length) {
            System.arraycopy(objArr, i10, objArr, i12, i11 - i10);
        } else {
            Object[] objArr2 = new Object[Rh.C.d(length, 3, 2, 1, 10)];
            System.arraycopy(this.f29944b, 0, objArr2, 0, i10);
            System.arraycopy(this.f29944b, i10, objArr2, i12, this.f29945c - i10);
            this.f29944b = objArr2;
        }
        this.f29944b[i10] = obj;
        this.f29945c++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.measurement.N, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof List)) {
            return false;
        }
        if (!(obj instanceof RandomAccess)) {
            return super.equals(obj);
        }
        List list = (List) obj;
        int i10 = this.f29945c;
        if (i10 != list.size()) {
            return false;
        }
        if (!(obj instanceof R0)) {
            for (int i11 = 0; i11 < i10; i11++) {
                if (!this.f29944b[i11].equals(list.get(i11))) {
                    return false;
                }
            }
            return true;
        }
        R0 r02 = (R0) obj;
        for (int i12 = 0; i12 < i10; i12++) {
            if (!this.f29944b[i12].equals(r02.f29944b[i12])) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i10) {
        n(i10);
        return this.f29944b[i10];
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2344x0
    public final /* bridge */ /* synthetic */ InterfaceC2344x0 h(int i10) {
        if (i10 >= this.f29945c) {
            return new R0(i10 == 0 ? f29942d : Arrays.copyOf(this.f29944b, i10), this.f29945c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i10 = this.f29945c;
        int i11 = 1;
        for (int i12 = 0; i12 < i10; i12++) {
            i11 = (i11 * 31) + this.f29944b[i12].hashCode();
        }
        return i11;
    }

    public final void n(int i10) {
        if (i10 < 0 || i10 >= this.f29945c) {
            throw new IndexOutOfBoundsException(P.c(this.f29945c, i10, (byte) 13, "Index:", ", Size:"));
        }
    }

    @Override // com.google.android.gms.internal.measurement.N, java.util.AbstractList, java.util.List
    public final Object remove(int i10) {
        f();
        n(i10);
        Object[] objArr = this.f29944b;
        Object obj = objArr[i10];
        if (i10 < this.f29945c - 1) {
            System.arraycopy(objArr, i10 + 1, objArr, i10, (r2 - i10) - 1);
        }
        this.f29945c--;
        ((AbstractList) this).modCount++;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i10, Object obj) {
        f();
        n(i10);
        Object[] objArr = this.f29944b;
        Object obj2 = objArr[i10];
        objArr[i10] = obj;
        ((AbstractList) this).modCount++;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f29945c;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        f();
        int i10 = this.f29945c;
        int length = this.f29944b.length;
        if (i10 == length) {
            this.f29944b = Arrays.copyOf(this.f29944b, Rh.C.d(length, 3, 2, 1, 10));
        }
        Object[] objArr = this.f29944b;
        int i11 = this.f29945c;
        this.f29945c = i11 + 1;
        objArr[i11] = obj;
        ((AbstractList) this).modCount++;
        return true;
    }
}
