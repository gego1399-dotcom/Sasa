package com.google.android.recaptcha.internal;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* renamed from: com.google.android.recaptcha.internal.h0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2437h0 extends AbstractC2561v implements RandomAccess, Y, InterfaceC2526r0 {

    /* renamed from: d, reason: collision with root package name */
    public static final long[] f32360d;

    /* renamed from: e, reason: collision with root package name */
    public static final C2437h0 f32361e;

    /* renamed from: b, reason: collision with root package name */
    public long[] f32362b;

    /* renamed from: c, reason: collision with root package name */
    public int f32363c;

    static {
        long[] jArr = new long[0];
        f32360d = jArr;
        f32361e = new C2437h0(0, jArr, false);
    }

    public C2437h0(int i10, long[] jArr, boolean z5) {
        super(z5);
        this.f32362b = jArr;
        this.f32363c = i10;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i10, Object obj) {
        int i11;
        long longValue = ((Long) obj).longValue();
        f();
        if (i10 < 0 || i10 > (i11 = this.f32363c)) {
            throw new IndexOutOfBoundsException(com.google.android.gms.internal.measurement.P.d(this.f32363c, i10, (byte) 13, "Index:", ", Size:"));
        }
        int i12 = i10 + 1;
        long[] jArr = this.f32362b;
        int length = jArr.length;
        if (i11 < length) {
            System.arraycopy(jArr, i10, jArr, i12, i11 - i10);
        } else {
            long[] jArr2 = new long[Rh.C.d(length, 3, 2, 1, 10)];
            System.arraycopy(this.f32362b, 0, jArr2, 0, i10);
            System.arraycopy(this.f32362b, i10, jArr2, i12, this.f32363c - i10);
            this.f32362b = jArr2;
        }
        this.f32362b[i10] = longValue;
        this.f32363c++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.recaptcha.internal.AbstractC2561v, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        f();
        collection.getClass();
        if (!(collection instanceof C2437h0)) {
            return super.addAll(collection);
        }
        C2437h0 c2437h0 = (C2437h0) collection;
        int i10 = c2437h0.f32363c;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f32363c;
        if (Integer.MAX_VALUE - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        long[] jArr = this.f32362b;
        if (i12 > jArr.length) {
            this.f32362b = Arrays.copyOf(jArr, i12);
        }
        System.arraycopy(c2437h0.f32362b, 0, this.f32362b, this.f32363c, c2437h0.f32363c);
        this.f32363c = i12;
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
        if (!(obj instanceof C2437h0)) {
            return super.equals(obj);
        }
        C2437h0 c2437h0 = (C2437h0) obj;
        if (this.f32363c != c2437h0.f32363c) {
            return false;
        }
        long[] jArr = c2437h0.f32362b;
        for (int i10 = 0; i10 < this.f32363c; i10++) {
            if (this.f32362b[i10] != jArr[i10]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i10) {
        s(i10);
        return Long.valueOf(this.f32362b[i10]);
    }

    @Override // com.google.android.recaptcha.internal.Z
    public final Z h(int i10) {
        if (i10 >= this.f32363c) {
            return new C2437h0(this.f32363c, i10 == 0 ? f32360d : Arrays.copyOf(this.f32362b, i10), true);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i10 = 1;
        for (int i11 = 0; i11 < this.f32363c; i11++) {
            long j10 = this.f32362b[i11];
            byte[] bArr = AbstractC2374a0.f32155a;
            i10 = (i10 * 31) + ((int) (j10 ^ (j10 >>> 32)));
        }
        return i10;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Long)) {
            return -1;
        }
        long longValue = ((Long) obj).longValue();
        int i10 = this.f32363c;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.f32362b[i11] == longValue) {
                return i11;
            }
        }
        return -1;
    }

    public final long n(int i10) {
        s(i10);
        return this.f32362b[i10];
    }

    public final void r(long j10) {
        f();
        int i10 = this.f32363c;
        int length = this.f32362b.length;
        if (i10 == length) {
            long[] jArr = new long[Rh.C.d(length, 3, 2, 1, 10)];
            System.arraycopy(this.f32362b, 0, jArr, 0, this.f32363c);
            this.f32362b = jArr;
        }
        long[] jArr2 = this.f32362b;
        int i11 = this.f32363c;
        this.f32363c = i11 + 1;
        jArr2[i11] = j10;
    }

    @Override // com.google.android.recaptcha.internal.AbstractC2561v, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i10) {
        f();
        s(i10);
        long[] jArr = this.f32362b;
        long j10 = jArr[i10];
        if (i10 < this.f32363c - 1) {
            System.arraycopy(jArr, i10 + 1, jArr, i10, (r3 - i10) - 1);
        }
        this.f32363c--;
        ((AbstractList) this).modCount++;
        return Long.valueOf(j10);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i10, int i11) {
        f();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        long[] jArr = this.f32362b;
        System.arraycopy(jArr, i11, jArr, i10, this.f32363c - i11);
        this.f32363c -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    public final void s(int i10) {
        if (i10 < 0 || i10 >= this.f32363c) {
            throw new IndexOutOfBoundsException(com.google.android.gms.internal.measurement.P.d(this.f32363c, i10, (byte) 13, "Index:", ", Size:"));
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i10, Object obj) {
        long longValue = ((Long) obj).longValue();
        f();
        s(i10);
        long[] jArr = this.f32362b;
        long j10 = jArr[i10];
        jArr[i10] = longValue;
        return Long.valueOf(j10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f32363c;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        r(((Long) obj).longValue());
        return true;
    }
}
