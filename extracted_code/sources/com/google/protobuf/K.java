package com.google.protobuf;

import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* loaded from: classes3.dex */
public final class K extends AbstractC2649d implements S, RandomAccess, InterfaceC2683u0 {

    /* renamed from: d, reason: collision with root package name */
    public static final K f33392d;

    /* renamed from: b, reason: collision with root package name */
    public int[] f33393b;

    /* renamed from: c, reason: collision with root package name */
    public int f33394c;

    static {
        K k10 = new K(0, new int[0]);
        f33392d = k10;
        k10.f33442a = false;
    }

    public K(int i10, int[] iArr) {
        this.f33393b = iArr;
        this.f33394c = i10;
    }

    public static K r() {
        return f33392d;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i10, Object obj) {
        int i11;
        int intValue = ((Integer) obj).intValue();
        f();
        if (i10 < 0 || i10 > (i11 = this.f33394c)) {
            StringBuilder l10 = j0.f.l(i10, "Index:", ", Size:");
            l10.append(this.f33394c);
            throw new IndexOutOfBoundsException(l10.toString());
        }
        int[] iArr = this.f33393b;
        if (i11 < iArr.length) {
            System.arraycopy(iArr, i10, iArr, i10 + 1, i11 - i10);
        } else {
            int[] iArr2 = new int[Rh.C.A(i11, 3, 2, 1)];
            System.arraycopy(iArr, 0, iArr2, 0, i10);
            System.arraycopy(this.f33393b, i10, iArr2, i10 + 1, this.f33394c - i10);
            this.f33393b = iArr2;
        }
        this.f33393b[i10] = intValue;
        this.f33394c++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.protobuf.AbstractC2649d, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        f();
        Charset charset = V.f33406a;
        collection.getClass();
        if (!(collection instanceof K)) {
            return super.addAll(collection);
        }
        K k10 = (K) collection;
        int i10 = k10.f33394c;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f33394c;
        if (Integer.MAX_VALUE - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        int[] iArr = this.f33393b;
        if (i12 > iArr.length) {
            this.f33393b = Arrays.copyOf(iArr, i12);
        }
        System.arraycopy(k10.f33393b, 0, this.f33393b, this.f33394c, k10.f33394c);
        this.f33394c = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // com.google.protobuf.AbstractC2649d, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof K)) {
            return super.equals(obj);
        }
        K k10 = (K) obj;
        if (this.f33394c != k10.f33394c) {
            return false;
        }
        int[] iArr = k10.f33393b;
        for (int i10 = 0; i10 < this.f33394c; i10++) {
            if (this.f33393b[i10] != iArr[i10]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i10) {
        return Integer.valueOf(t(i10));
    }

    @Override // com.google.protobuf.AbstractC2649d, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i10 = 1;
        for (int i11 = 0; i11 < this.f33394c; i11++) {
            i10 = (i10 * 31) + this.f33393b[i11];
        }
        return i10;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        int intValue = ((Integer) obj).intValue();
        int i10 = this.f33394c;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.f33393b[i11] == intValue) {
                return i11;
            }
        }
        return -1;
    }

    public final void n(int i10) {
        f();
        int i11 = this.f33394c;
        int[] iArr = this.f33393b;
        if (i11 == iArr.length) {
            int[] iArr2 = new int[Rh.C.A(i11, 3, 2, 1)];
            System.arraycopy(iArr, 0, iArr2, 0, i11);
            this.f33393b = iArr2;
        }
        int[] iArr3 = this.f33393b;
        int i12 = this.f33394c;
        this.f33394c = i12 + 1;
        iArr3[i12] = i10;
    }

    @Override // com.google.protobuf.AbstractC2649d, java.util.AbstractList, java.util.List
    public final Object remove(int i10) {
        f();
        s(i10);
        int[] iArr = this.f33393b;
        int i11 = iArr[i10];
        if (i10 < this.f33394c - 1) {
            System.arraycopy(iArr, i10 + 1, iArr, i10, (r2 - i10) - 1);
        }
        this.f33394c--;
        ((AbstractList) this).modCount++;
        return Integer.valueOf(i11);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i10, int i11) {
        f();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        int[] iArr = this.f33393b;
        System.arraycopy(iArr, i11, iArr, i10, this.f33394c - i11);
        this.f33394c -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    public final void s(int i10) {
        if (i10 < 0 || i10 >= this.f33394c) {
            StringBuilder l10 = j0.f.l(i10, "Index:", ", Size:");
            l10.append(this.f33394c);
            throw new IndexOutOfBoundsException(l10.toString());
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i10, Object obj) {
        int intValue = ((Integer) obj).intValue();
        f();
        s(i10);
        int[] iArr = this.f33393b;
        int i11 = iArr[i10];
        iArr[i10] = intValue;
        return Integer.valueOf(i11);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f33394c;
    }

    public final int t(int i10) {
        s(i10);
        return this.f33393b[i10];
    }

    @Override // com.google.protobuf.U
    /* renamed from: w, reason: merged with bridge method [inline-methods] */
    public final K i(int i10) {
        if (i10 < this.f33394c) {
            throw new IllegalArgumentException();
        }
        return new K(this.f33394c, Arrays.copyOf(this.f33393b, i10));
    }

    @Override // com.google.protobuf.AbstractC2649d, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        n(((Integer) obj).intValue());
        return true;
    }
}
