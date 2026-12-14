package com.google.protobuf;

import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* renamed from: com.google.protobuf.f, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2653f extends AbstractC2649d implements L, RandomAccess, InterfaceC2683u0 {

    /* renamed from: d, reason: collision with root package name */
    public static final C2653f f33449d;

    /* renamed from: b, reason: collision with root package name */
    public boolean[] f33450b;

    /* renamed from: c, reason: collision with root package name */
    public int f33451c;

    static {
        C2653f c2653f = new C2653f(0, new boolean[0]);
        f33449d = c2653f;
        c2653f.f33442a = false;
    }

    public C2653f(int i10, boolean[] zArr) {
        this.f33450b = zArr;
        this.f33451c = i10;
    }

    public static C2653f r() {
        return f33449d;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i10, Object obj) {
        int i11;
        boolean booleanValue = ((Boolean) obj).booleanValue();
        f();
        if (i10 < 0 || i10 > (i11 = this.f33451c)) {
            StringBuilder l10 = j0.f.l(i10, "Index:", ", Size:");
            l10.append(this.f33451c);
            throw new IndexOutOfBoundsException(l10.toString());
        }
        boolean[] zArr = this.f33450b;
        if (i11 < zArr.length) {
            System.arraycopy(zArr, i10, zArr, i10 + 1, i11 - i10);
        } else {
            boolean[] zArr2 = new boolean[Rh.C.A(i11, 3, 2, 1)];
            System.arraycopy(zArr, 0, zArr2, 0, i10);
            System.arraycopy(this.f33450b, i10, zArr2, i10 + 1, this.f33451c - i10);
            this.f33450b = zArr2;
        }
        this.f33450b[i10] = booleanValue;
        this.f33451c++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.protobuf.AbstractC2649d, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        f();
        Charset charset = V.f33406a;
        collection.getClass();
        if (!(collection instanceof C2653f)) {
            return super.addAll(collection);
        }
        C2653f c2653f = (C2653f) collection;
        int i10 = c2653f.f33451c;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f33451c;
        if (Integer.MAX_VALUE - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        boolean[] zArr = this.f33450b;
        if (i12 > zArr.length) {
            this.f33450b = Arrays.copyOf(zArr, i12);
        }
        System.arraycopy(c2653f.f33450b, 0, this.f33450b, this.f33451c, c2653f.f33451c);
        this.f33451c = i12;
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
        if (!(obj instanceof C2653f)) {
            return super.equals(obj);
        }
        C2653f c2653f = (C2653f) obj;
        if (this.f33451c != c2653f.f33451c) {
            return false;
        }
        boolean[] zArr = c2653f.f33450b;
        for (int i10 = 0; i10 < this.f33451c; i10++) {
            if (this.f33450b[i10] != zArr[i10]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i10) {
        s(i10);
        return Boolean.valueOf(this.f33450b[i10]);
    }

    @Override // com.google.protobuf.AbstractC2649d, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i10 = 1;
        for (int i11 = 0; i11 < this.f33451c; i11++) {
            int i12 = i10 * 31;
            boolean z5 = this.f33450b[i11];
            Charset charset = V.f33406a;
            i10 = i12 + (z5 ? 1231 : 1237);
        }
        return i10;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Boolean)) {
            return -1;
        }
        boolean booleanValue = ((Boolean) obj).booleanValue();
        int i10 = this.f33451c;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.f33450b[i11] == booleanValue) {
                return i11;
            }
        }
        return -1;
    }

    public final void n(boolean z5) {
        f();
        int i10 = this.f33451c;
        boolean[] zArr = this.f33450b;
        if (i10 == zArr.length) {
            boolean[] zArr2 = new boolean[Rh.C.A(i10, 3, 2, 1)];
            System.arraycopy(zArr, 0, zArr2, 0, i10);
            this.f33450b = zArr2;
        }
        boolean[] zArr3 = this.f33450b;
        int i11 = this.f33451c;
        this.f33451c = i11 + 1;
        zArr3[i11] = z5;
    }

    @Override // com.google.protobuf.AbstractC2649d, java.util.AbstractList, java.util.List
    public final Object remove(int i10) {
        f();
        s(i10);
        boolean[] zArr = this.f33450b;
        boolean z5 = zArr[i10];
        if (i10 < this.f33451c - 1) {
            System.arraycopy(zArr, i10 + 1, zArr, i10, (r2 - i10) - 1);
        }
        this.f33451c--;
        ((AbstractList) this).modCount++;
        return Boolean.valueOf(z5);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i10, int i11) {
        f();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        boolean[] zArr = this.f33450b;
        System.arraycopy(zArr, i11, zArr, i10, this.f33451c - i11);
        this.f33451c -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    public final void s(int i10) {
        if (i10 < 0 || i10 >= this.f33451c) {
            StringBuilder l10 = j0.f.l(i10, "Index:", ", Size:");
            l10.append(this.f33451c);
            throw new IndexOutOfBoundsException(l10.toString());
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i10, Object obj) {
        boolean booleanValue = ((Boolean) obj).booleanValue();
        f();
        s(i10);
        boolean[] zArr = this.f33450b;
        boolean z5 = zArr[i10];
        zArr[i10] = booleanValue;
        return Boolean.valueOf(z5);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f33451c;
    }

    @Override // com.google.protobuf.U
    /* renamed from: t, reason: merged with bridge method [inline-methods] */
    public final C2653f i(int i10) {
        if (i10 < this.f33451c) {
            throw new IllegalArgumentException();
        }
        return new C2653f(this.f33451c, Arrays.copyOf(this.f33450b, i10));
    }

    @Override // com.google.protobuf.AbstractC2649d, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        n(((Boolean) obj).booleanValue());
        return true;
    }
}
