package com.google.protobuf;

import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* renamed from: com.google.protobuf.u, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2682u extends AbstractC2649d implements M, RandomAccess, InterfaceC2683u0 {

    /* renamed from: d, reason: collision with root package name */
    public static final C2682u f33525d;

    /* renamed from: b, reason: collision with root package name */
    public double[] f33526b;

    /* renamed from: c, reason: collision with root package name */
    public int f33527c;

    static {
        C2682u c2682u = new C2682u(0, new double[0]);
        f33525d = c2682u;
        c2682u.f33442a = false;
    }

    public C2682u(int i10, double[] dArr) {
        this.f33526b = dArr;
        this.f33527c = i10;
    }

    public static C2682u r() {
        return f33525d;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i10, Object obj) {
        int i11;
        double doubleValue = ((Double) obj).doubleValue();
        f();
        if (i10 < 0 || i10 > (i11 = this.f33527c)) {
            StringBuilder l10 = j0.f.l(i10, "Index:", ", Size:");
            l10.append(this.f33527c);
            throw new IndexOutOfBoundsException(l10.toString());
        }
        double[] dArr = this.f33526b;
        if (i11 < dArr.length) {
            System.arraycopy(dArr, i10, dArr, i10 + 1, i11 - i10);
        } else {
            double[] dArr2 = new double[Rh.C.A(i11, 3, 2, 1)];
            System.arraycopy(dArr, 0, dArr2, 0, i10);
            System.arraycopy(this.f33526b, i10, dArr2, i10 + 1, this.f33527c - i10);
            this.f33526b = dArr2;
        }
        this.f33526b[i10] = doubleValue;
        this.f33527c++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.protobuf.AbstractC2649d, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        f();
        Charset charset = V.f33406a;
        collection.getClass();
        if (!(collection instanceof C2682u)) {
            return super.addAll(collection);
        }
        C2682u c2682u = (C2682u) collection;
        int i10 = c2682u.f33527c;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f33527c;
        if (Integer.MAX_VALUE - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        double[] dArr = this.f33526b;
        if (i12 > dArr.length) {
            this.f33526b = Arrays.copyOf(dArr, i12);
        }
        System.arraycopy(c2682u.f33526b, 0, this.f33526b, this.f33527c, c2682u.f33527c);
        this.f33527c = i12;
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
        if (!(obj instanceof C2682u)) {
            return super.equals(obj);
        }
        C2682u c2682u = (C2682u) obj;
        if (this.f33527c != c2682u.f33527c) {
            return false;
        }
        double[] dArr = c2682u.f33526b;
        for (int i10 = 0; i10 < this.f33527c; i10++) {
            if (Double.doubleToLongBits(this.f33526b[i10]) != Double.doubleToLongBits(dArr[i10])) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i10) {
        s(i10);
        return Double.valueOf(this.f33526b[i10]);
    }

    @Override // com.google.protobuf.AbstractC2649d, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i10 = 1;
        for (int i11 = 0; i11 < this.f33527c; i11++) {
            i10 = (i10 * 31) + V.b(Double.doubleToLongBits(this.f33526b[i11]));
        }
        return i10;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Double)) {
            return -1;
        }
        double doubleValue = ((Double) obj).doubleValue();
        int i10 = this.f33527c;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.f33526b[i11] == doubleValue) {
                return i11;
            }
        }
        return -1;
    }

    public final void n(double d7) {
        f();
        int i10 = this.f33527c;
        double[] dArr = this.f33526b;
        if (i10 == dArr.length) {
            double[] dArr2 = new double[Rh.C.A(i10, 3, 2, 1)];
            System.arraycopy(dArr, 0, dArr2, 0, i10);
            this.f33526b = dArr2;
        }
        double[] dArr3 = this.f33526b;
        int i11 = this.f33527c;
        this.f33527c = i11 + 1;
        dArr3[i11] = d7;
    }

    @Override // com.google.protobuf.AbstractC2649d, java.util.AbstractList, java.util.List
    public final Object remove(int i10) {
        f();
        s(i10);
        double[] dArr = this.f33526b;
        double d7 = dArr[i10];
        if (i10 < this.f33527c - 1) {
            System.arraycopy(dArr, i10 + 1, dArr, i10, (r3 - i10) - 1);
        }
        this.f33527c--;
        ((AbstractList) this).modCount++;
        return Double.valueOf(d7);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i10, int i11) {
        f();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        double[] dArr = this.f33526b;
        System.arraycopy(dArr, i11, dArr, i10, this.f33527c - i11);
        this.f33527c -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    public final void s(int i10) {
        if (i10 < 0 || i10 >= this.f33527c) {
            StringBuilder l10 = j0.f.l(i10, "Index:", ", Size:");
            l10.append(this.f33527c);
            throw new IndexOutOfBoundsException(l10.toString());
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i10, Object obj) {
        double doubleValue = ((Double) obj).doubleValue();
        f();
        s(i10);
        double[] dArr = this.f33526b;
        double d7 = dArr[i10];
        dArr[i10] = doubleValue;
        return Double.valueOf(d7);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f33527c;
    }

    @Override // com.google.protobuf.U
    /* renamed from: t, reason: merged with bridge method [inline-methods] */
    public final C2682u i(int i10) {
        if (i10 < this.f33527c) {
            throw new IllegalArgumentException();
        }
        return new C2682u(this.f33527c, Arrays.copyOf(this.f33526b, i10));
    }

    @Override // com.google.protobuf.AbstractC2649d, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        n(((Double) obj).doubleValue());
        return true;
    }
}
