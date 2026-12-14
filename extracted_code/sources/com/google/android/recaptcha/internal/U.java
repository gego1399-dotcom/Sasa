package com.google.android.recaptcha.internal;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* loaded from: classes3.dex */
public final class U extends AbstractC2561v implements RandomAccess, X, InterfaceC2526r0 {

    /* renamed from: d, reason: collision with root package name */
    public static final int[] f32040d;

    /* renamed from: e, reason: collision with root package name */
    public static final U f32041e;

    /* renamed from: b, reason: collision with root package name */
    public int[] f32042b;

    /* renamed from: c, reason: collision with root package name */
    public int f32043c;

    static {
        int[] iArr = new int[0];
        f32040d = iArr;
        f32041e = new U(0, iArr, false);
    }

    public U(int i10, int[] iArr, boolean z5) {
        super(z5);
        this.f32042b = iArr;
        this.f32043c = i10;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i10, Object obj) {
        int i11;
        int intValue = ((Integer) obj).intValue();
        f();
        if (i10 < 0 || i10 > (i11 = this.f32043c)) {
            throw new IndexOutOfBoundsException(com.google.android.gms.internal.measurement.P.d(this.f32043c, i10, (byte) 13, "Index:", ", Size:"));
        }
        int i12 = i10 + 1;
        int[] iArr = this.f32042b;
        int length = iArr.length;
        if (i11 < length) {
            System.arraycopy(iArr, i10, iArr, i12, i11 - i10);
        } else {
            int[] iArr2 = new int[Rh.C.d(length, 3, 2, 1, 10)];
            System.arraycopy(this.f32042b, 0, iArr2, 0, i10);
            System.arraycopy(this.f32042b, i10, iArr2, i12, this.f32043c - i10);
            this.f32042b = iArr2;
        }
        this.f32042b[i10] = intValue;
        this.f32043c++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.recaptcha.internal.AbstractC2561v, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        f();
        collection.getClass();
        if (!(collection instanceof U)) {
            return super.addAll(collection);
        }
        U u = (U) collection;
        int i10 = u.f32043c;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f32043c;
        if (Integer.MAX_VALUE - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        int[] iArr = this.f32042b;
        if (i12 > iArr.length) {
            this.f32042b = Arrays.copyOf(iArr, i12);
        }
        System.arraycopy(u.f32042b, 0, this.f32042b, this.f32043c, u.f32043c);
        this.f32043c = i12;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // com.google.android.recaptcha.internal.AbstractC2561v, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof U)) {
            return super.equals(obj);
        }
        U u = (U) obj;
        if (this.f32043c != u.f32043c) {
            return false;
        }
        int[] iArr = u.f32042b;
        for (int i10 = 0; i10 < this.f32043c; i10++) {
            if (this.f32042b[i10] != iArr[i10]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i10) {
        t(i10);
        return Integer.valueOf(this.f32042b[i10]);
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i10 = 1;
        for (int i11 = 0; i11 < this.f32043c; i11++) {
            i10 = (i10 * 31) + this.f32042b[i11];
        }
        return i10;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        int intValue = ((Integer) obj).intValue();
        int i10 = this.f32043c;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.f32042b[i11] == intValue) {
                return i11;
            }
        }
        return -1;
    }

    @Override // com.google.android.recaptcha.internal.Z
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public final U h(int i10) {
        if (i10 >= this.f32043c) {
            return new U(this.f32043c, i10 == 0 ? f32040d : Arrays.copyOf(this.f32042b, i10), true);
        }
        throw new IllegalArgumentException();
    }

    public final int r(int i10) {
        t(i10);
        return this.f32042b[i10];
    }

    @Override // com.google.android.recaptcha.internal.AbstractC2561v, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i10) {
        f();
        t(i10);
        int[] iArr = this.f32042b;
        int i11 = iArr[i10];
        if (i10 < this.f32043c - 1) {
            System.arraycopy(iArr, i10 + 1, iArr, i10, (r2 - i10) - 1);
        }
        this.f32043c--;
        ((AbstractList) this).modCount++;
        return Integer.valueOf(i11);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i10, int i11) {
        f();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        int[] iArr = this.f32042b;
        System.arraycopy(iArr, i11, iArr, i10, this.f32043c - i11);
        this.f32043c -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    public final void s(int i10) {
        f();
        int i11 = this.f32043c;
        int length = this.f32042b.length;
        if (i11 == length) {
            int[] iArr = new int[Rh.C.d(length, 3, 2, 1, 10)];
            System.arraycopy(this.f32042b, 0, iArr, 0, this.f32043c);
            this.f32042b = iArr;
        }
        int[] iArr2 = this.f32042b;
        int i12 = this.f32043c;
        this.f32043c = i12 + 1;
        iArr2[i12] = i10;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i10, Object obj) {
        int intValue = ((Integer) obj).intValue();
        f();
        t(i10);
        int[] iArr = this.f32042b;
        int i11 = iArr[i10];
        iArr[i10] = intValue;
        return Integer.valueOf(i11);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f32043c;
    }

    public final void t(int i10) {
        if (i10 < 0 || i10 >= this.f32043c) {
            throw new IndexOutOfBoundsException(com.google.android.gms.internal.measurement.P.d(this.f32043c, i10, (byte) 13, "Index:", ", Size:"));
        }
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        s(((Integer) obj).intValue());
        return true;
    }
}
