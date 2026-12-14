package com.google.android.gms.internal.measurement;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* renamed from: com.google.android.gms.internal.measurement.o0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2255o0 extends N implements RandomAccess, InterfaceC2294s0, P0 {

    /* renamed from: d, reason: collision with root package name */
    public static final int[] f30334d;

    /* renamed from: e, reason: collision with root package name */
    public static final C2255o0 f30335e;

    /* renamed from: b, reason: collision with root package name */
    public int[] f30336b;

    /* renamed from: c, reason: collision with root package name */
    public int f30337c;

    static {
        int[] iArr = new int[0];
        f30334d = iArr;
        f30335e = new C2255o0(0, iArr, false);
    }

    public C2255o0(int i10, int[] iArr, boolean z5) {
        super(z5);
        this.f30336b = iArr;
        this.f30337c = i10;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i10, Object obj) {
        int i11;
        int intValue = ((Integer) obj).intValue();
        f();
        if (i10 < 0 || i10 > (i11 = this.f30337c)) {
            throw new IndexOutOfBoundsException(P.c(this.f30337c, i10, (byte) 13, "Index:", ", Size:"));
        }
        int i12 = i10 + 1;
        int[] iArr = this.f30336b;
        int length = iArr.length;
        if (i11 < length) {
            System.arraycopy(iArr, i10, iArr, i12, i11 - i10);
        } else {
            int[] iArr2 = new int[Rh.C.d(length, 3, 2, 1, 10)];
            System.arraycopy(this.f30336b, 0, iArr2, 0, i10);
            System.arraycopy(this.f30336b, i10, iArr2, i12, this.f30337c - i10);
            this.f30336b = iArr2;
        }
        this.f30336b[i10] = intValue;
        this.f30337c++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.measurement.N, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        f();
        collection.getClass();
        if (!(collection instanceof C2255o0)) {
            return super.addAll(collection);
        }
        C2255o0 c2255o0 = (C2255o0) collection;
        int i10 = c2255o0.f30337c;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f30337c;
        if (Integer.MAX_VALUE - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        int[] iArr = this.f30336b;
        if (i12 > iArr.length) {
            this.f30336b = Arrays.copyOf(iArr, i12);
        }
        System.arraycopy(c2255o0.f30336b, 0, this.f30336b, this.f30337c, c2255o0.f30337c);
        this.f30337c = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // com.google.android.gms.internal.measurement.N, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2255o0)) {
            return super.equals(obj);
        }
        C2255o0 c2255o0 = (C2255o0) obj;
        if (this.f30337c != c2255o0.f30337c) {
            return false;
        }
        int[] iArr = c2255o0.f30336b;
        for (int i10 = 0; i10 < this.f30337c; i10++) {
            if (this.f30336b[i10] != iArr[i10]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i10) {
        t(i10);
        return Integer.valueOf(this.f30336b[i10]);
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i10 = 1;
        for (int i11 = 0; i11 < this.f30337c; i11++) {
            i10 = (i10 * 31) + this.f30336b[i11];
        }
        return i10;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        int intValue = ((Integer) obj).intValue();
        int i10 = this.f30337c;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.f30336b[i11] == intValue) {
                return i11;
            }
        }
        return -1;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2344x0
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public final C2255o0 h(int i10) {
        if (i10 >= this.f30337c) {
            return new C2255o0(this.f30337c, i10 == 0 ? f30334d : Arrays.copyOf(this.f30336b, i10), true);
        }
        throw new IllegalArgumentException();
    }

    public final int r(int i10) {
        t(i10);
        return this.f30336b[i10];
    }

    @Override // com.google.android.gms.internal.measurement.N, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i10) {
        f();
        t(i10);
        int[] iArr = this.f30336b;
        int i11 = iArr[i10];
        if (i10 < this.f30337c - 1) {
            System.arraycopy(iArr, i10 + 1, iArr, i10, (r2 - i10) - 1);
        }
        this.f30337c--;
        ((AbstractList) this).modCount++;
        return Integer.valueOf(i11);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i10, int i11) {
        f();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        int[] iArr = this.f30336b;
        System.arraycopy(iArr, i11, iArr, i10, this.f30337c - i11);
        this.f30337c -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    public final void s(int i10) {
        f();
        int i11 = this.f30337c;
        int length = this.f30336b.length;
        if (i11 == length) {
            int[] iArr = new int[Rh.C.d(length, 3, 2, 1, 10)];
            System.arraycopy(this.f30336b, 0, iArr, 0, this.f30337c);
            this.f30336b = iArr;
        }
        int[] iArr2 = this.f30336b;
        int i12 = this.f30337c;
        this.f30337c = i12 + 1;
        iArr2[i12] = i10;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i10, Object obj) {
        int intValue = ((Integer) obj).intValue();
        f();
        t(i10);
        int[] iArr = this.f30336b;
        int i11 = iArr[i10];
        iArr[i10] = intValue;
        return Integer.valueOf(i11);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f30337c;
    }

    public final void t(int i10) {
        if (i10 < 0 || i10 >= this.f30337c) {
            throw new IndexOutOfBoundsException(P.c(this.f30337c, i10, (byte) 13, "Index:", ", Size:"));
        }
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        s(((Integer) obj).intValue());
        return true;
    }
}
