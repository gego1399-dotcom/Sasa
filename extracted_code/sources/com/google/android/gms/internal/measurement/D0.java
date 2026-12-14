package com.google.android.gms.internal.measurement;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* loaded from: classes3.dex */
public final class D0 extends N implements RandomAccess, InterfaceC2334w0, P0 {

    /* renamed from: d, reason: collision with root package name */
    public static final long[] f29617d;

    /* renamed from: e, reason: collision with root package name */
    public static final D0 f29618e;

    /* renamed from: b, reason: collision with root package name */
    public long[] f29619b;

    /* renamed from: c, reason: collision with root package name */
    public int f29620c;

    static {
        long[] jArr = new long[0];
        f29617d = jArr;
        f29618e = new D0(0, jArr, false);
    }

    public D0(int i10, long[] jArr, boolean z5) {
        super(z5);
        this.f29619b = jArr;
        this.f29620c = i10;
    }

    public static D0 s() {
        return f29618e;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i10, Object obj) {
        int i11;
        long longValue = ((Long) obj).longValue();
        f();
        if (i10 < 0 || i10 > (i11 = this.f29620c)) {
            throw new IndexOutOfBoundsException(P.c(this.f29620c, i10, (byte) 13, "Index:", ", Size:"));
        }
        int i12 = i10 + 1;
        long[] jArr = this.f29619b;
        int length = jArr.length;
        if (i11 < length) {
            System.arraycopy(jArr, i10, jArr, i12, i11 - i10);
        } else {
            long[] jArr2 = new long[Rh.C.d(length, 3, 2, 1, 10)];
            System.arraycopy(this.f29619b, 0, jArr2, 0, i10);
            System.arraycopy(this.f29619b, i10, jArr2, i12, this.f29620c - i10);
            this.f29619b = jArr2;
        }
        this.f29619b[i10] = longValue;
        this.f29620c++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.measurement.N, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        f();
        collection.getClass();
        if (!(collection instanceof D0)) {
            return super.addAll(collection);
        }
        D0 d02 = (D0) collection;
        int i10 = d02.f29620c;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f29620c;
        if (Integer.MAX_VALUE - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        long[] jArr = this.f29619b;
        if (i12 > jArr.length) {
            this.f29619b = Arrays.copyOf(jArr, i12);
        }
        System.arraycopy(d02.f29619b, 0, this.f29619b, this.f29620c, d02.f29620c);
        this.f29620c = i12;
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
        if (!(obj instanceof D0)) {
            return super.equals(obj);
        }
        D0 d02 = (D0) obj;
        if (this.f29620c != d02.f29620c) {
            return false;
        }
        long[] jArr = d02.f29619b;
        for (int i10 = 0; i10 < this.f29620c; i10++) {
            if (this.f29619b[i10] != jArr[i10]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* synthetic */ Object get(int i10) {
        x(i10);
        return Long.valueOf(this.f29619b[i10]);
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i10 = 1;
        for (int i11 = 0; i11 < this.f29620c; i11++) {
            long j10 = this.f29619b[i11];
            byte[] bArr = AbstractC2324v0.f30464a;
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
        int i10 = this.f29620c;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.f29619b[i11] == longValue) {
                return i11;
            }
        }
        return -1;
    }

    public final long n(int i10) {
        x(i10);
        return this.f29619b[i10];
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2344x0
    /* renamed from: r, reason: merged with bridge method [inline-methods] */
    public final D0 h(int i10) {
        if (i10 >= this.f29620c) {
            return new D0(this.f29620c, i10 == 0 ? f29617d : Arrays.copyOf(this.f29619b, i10), true);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.android.gms.internal.measurement.N, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i10) {
        f();
        x(i10);
        long[] jArr = this.f29619b;
        long j10 = jArr[i10];
        if (i10 < this.f29620c - 1) {
            System.arraycopy(jArr, i10 + 1, jArr, i10, (r3 - i10) - 1);
        }
        this.f29620c--;
        ((AbstractList) this).modCount++;
        return Long.valueOf(j10);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i10, int i11) {
        f();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        long[] jArr = this.f29619b;
        System.arraycopy(jArr, i11, jArr, i10, this.f29620c - i11);
        this.f29620c -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i10, Object obj) {
        long longValue = ((Long) obj).longValue();
        f();
        x(i10);
        long[] jArr = this.f29619b;
        long j10 = jArr[i10];
        jArr[i10] = longValue;
        return Long.valueOf(j10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f29620c;
    }

    public final void t(long j10) {
        f();
        int i10 = this.f29620c;
        int length = this.f29619b.length;
        if (i10 == length) {
            long[] jArr = new long[Rh.C.d(length, 3, 2, 1, 10)];
            System.arraycopy(this.f29619b, 0, jArr, 0, this.f29620c);
            this.f29619b = jArr;
        }
        long[] jArr2 = this.f29619b;
        int i11 = this.f29620c;
        this.f29620c = i11 + 1;
        jArr2[i11] = j10;
    }

    public final void w(int i10) {
        int length = this.f29619b.length;
        if (i10 <= length) {
            return;
        }
        if (length == 0) {
            this.f29619b = new long[Math.max(i10, 10)];
            return;
        }
        while (length < i10) {
            length = Rh.C.d(length, 3, 2, 1, 10);
        }
        this.f29619b = Arrays.copyOf(this.f29619b, length);
    }

    public final void x(int i10) {
        if (i10 < 0 || i10 >= this.f29620c) {
            throw new IndexOutOfBoundsException(P.c(this.f29620c, i10, (byte) 13, "Index:", ", Size:"));
        }
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        t(((Long) obj).longValue());
        return true;
    }
}
