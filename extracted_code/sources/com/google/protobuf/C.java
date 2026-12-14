package com.google.protobuf;

import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* loaded from: classes3.dex */
public final class C extends AbstractC2649d implements Q, RandomAccess, InterfaceC2683u0 {

    /* renamed from: d, reason: collision with root package name */
    public static final C f33365d;

    /* renamed from: b, reason: collision with root package name */
    public float[] f33366b;

    /* renamed from: c, reason: collision with root package name */
    public int f33367c;

    static {
        C c2 = new C(0, new float[0]);
        f33365d = c2;
        c2.f33442a = false;
    }

    public C(int i10, float[] fArr) {
        this.f33366b = fArr;
        this.f33367c = i10;
    }

    public static C r() {
        return f33365d;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i10, Object obj) {
        int i11;
        float floatValue = ((Float) obj).floatValue();
        f();
        if (i10 < 0 || i10 > (i11 = this.f33367c)) {
            StringBuilder l10 = j0.f.l(i10, "Index:", ", Size:");
            l10.append(this.f33367c);
            throw new IndexOutOfBoundsException(l10.toString());
        }
        float[] fArr = this.f33366b;
        if (i11 < fArr.length) {
            System.arraycopy(fArr, i10, fArr, i10 + 1, i11 - i10);
        } else {
            float[] fArr2 = new float[Rh.C.A(i11, 3, 2, 1)];
            System.arraycopy(fArr, 0, fArr2, 0, i10);
            System.arraycopy(this.f33366b, i10, fArr2, i10 + 1, this.f33367c - i10);
            this.f33366b = fArr2;
        }
        this.f33366b[i10] = floatValue;
        this.f33367c++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.protobuf.AbstractC2649d, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        f();
        Charset charset = V.f33406a;
        collection.getClass();
        if (!(collection instanceof C)) {
            return super.addAll(collection);
        }
        C c2 = (C) collection;
        int i10 = c2.f33367c;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f33367c;
        if (Integer.MAX_VALUE - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        float[] fArr = this.f33366b;
        if (i12 > fArr.length) {
            this.f33366b = Arrays.copyOf(fArr, i12);
        }
        System.arraycopy(c2.f33366b, 0, this.f33366b, this.f33367c, c2.f33367c);
        this.f33367c = i12;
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
        if (!(obj instanceof C)) {
            return super.equals(obj);
        }
        C c2 = (C) obj;
        if (this.f33367c != c2.f33367c) {
            return false;
        }
        float[] fArr = c2.f33366b;
        for (int i10 = 0; i10 < this.f33367c; i10++) {
            if (Float.floatToIntBits(this.f33366b[i10]) != Float.floatToIntBits(fArr[i10])) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i10) {
        s(i10);
        return Float.valueOf(this.f33366b[i10]);
    }

    @Override // com.google.protobuf.AbstractC2649d, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i10 = 1;
        for (int i11 = 0; i11 < this.f33367c; i11++) {
            i10 = (i10 * 31) + Float.floatToIntBits(this.f33366b[i11]);
        }
        return i10;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Float)) {
            return -1;
        }
        float floatValue = ((Float) obj).floatValue();
        int i10 = this.f33367c;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.f33366b[i11] == floatValue) {
                return i11;
            }
        }
        return -1;
    }

    public final void n(float f6) {
        f();
        int i10 = this.f33367c;
        float[] fArr = this.f33366b;
        if (i10 == fArr.length) {
            float[] fArr2 = new float[Rh.C.A(i10, 3, 2, 1)];
            System.arraycopy(fArr, 0, fArr2, 0, i10);
            this.f33366b = fArr2;
        }
        float[] fArr3 = this.f33366b;
        int i11 = this.f33367c;
        this.f33367c = i11 + 1;
        fArr3[i11] = f6;
    }

    @Override // com.google.protobuf.AbstractC2649d, java.util.AbstractList, java.util.List
    public final Object remove(int i10) {
        f();
        s(i10);
        float[] fArr = this.f33366b;
        float f6 = fArr[i10];
        if (i10 < this.f33367c - 1) {
            System.arraycopy(fArr, i10 + 1, fArr, i10, (r2 - i10) - 1);
        }
        this.f33367c--;
        ((AbstractList) this).modCount++;
        return Float.valueOf(f6);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i10, int i11) {
        f();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        float[] fArr = this.f33366b;
        System.arraycopy(fArr, i11, fArr, i10, this.f33367c - i11);
        this.f33367c -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    public final void s(int i10) {
        if (i10 < 0 || i10 >= this.f33367c) {
            StringBuilder l10 = j0.f.l(i10, "Index:", ", Size:");
            l10.append(this.f33367c);
            throw new IndexOutOfBoundsException(l10.toString());
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i10, Object obj) {
        float floatValue = ((Float) obj).floatValue();
        f();
        s(i10);
        float[] fArr = this.f33366b;
        float f6 = fArr[i10];
        fArr[i10] = floatValue;
        return Float.valueOf(f6);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f33367c;
    }

    @Override // com.google.protobuf.U
    /* renamed from: t, reason: merged with bridge method [inline-methods] */
    public final C i(int i10) {
        if (i10 < this.f33367c) {
            throw new IllegalArgumentException();
        }
        return new C(this.f33367c, Arrays.copyOf(this.f33366b, i10));
    }

    @Override // com.google.protobuf.AbstractC2649d, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        n(((Float) obj).floatValue());
        return true;
    }
}
