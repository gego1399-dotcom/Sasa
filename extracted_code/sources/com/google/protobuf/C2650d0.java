package com.google.protobuf;

import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* renamed from: com.google.protobuf.d0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2650d0 extends AbstractC2649d implements T, RandomAccess, InterfaceC2683u0 {

    /* renamed from: d, reason: collision with root package name */
    public static final C2650d0 f33443d;

    /* renamed from: b, reason: collision with root package name */
    public long[] f33444b;

    /* renamed from: c, reason: collision with root package name */
    public int f33445c;

    static {
        C2650d0 c2650d0 = new C2650d0(0, new long[0]);
        f33443d = c2650d0;
        c2650d0.f33442a = false;
    }

    public C2650d0(int i10, long[] jArr) {
        this.f33444b = jArr;
        this.f33445c = i10;
    }

    public static C2650d0 r() {
        return f33443d;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i10, Object obj) {
        int i11;
        long longValue = ((Long) obj).longValue();
        f();
        if (i10 < 0 || i10 > (i11 = this.f33445c)) {
            StringBuilder l10 = j0.f.l(i10, "Index:", ", Size:");
            l10.append(this.f33445c);
            throw new IndexOutOfBoundsException(l10.toString());
        }
        long[] jArr = this.f33444b;
        if (i11 < jArr.length) {
            System.arraycopy(jArr, i10, jArr, i10 + 1, i11 - i10);
        } else {
            long[] jArr2 = new long[Rh.C.A(i11, 3, 2, 1)];
            System.arraycopy(jArr, 0, jArr2, 0, i10);
            System.arraycopy(this.f33444b, i10, jArr2, i10 + 1, this.f33445c - i10);
            this.f33444b = jArr2;
        }
        this.f33444b[i10] = longValue;
        this.f33445c++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.protobuf.AbstractC2649d, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        f();
        Charset charset = V.f33406a;
        collection.getClass();
        if (!(collection instanceof C2650d0)) {
            return super.addAll(collection);
        }
        C2650d0 c2650d0 = (C2650d0) collection;
        int i10 = c2650d0.f33445c;
        if (i10 == 0) {
            return false;
        }
        int i11 = this.f33445c;
        if (Integer.MAX_VALUE - i11 < i10) {
            throw new OutOfMemoryError();
        }
        int i12 = i11 + i10;
        long[] jArr = this.f33444b;
        if (i12 > jArr.length) {
            this.f33444b = Arrays.copyOf(jArr, i12);
        }
        System.arraycopy(c2650d0.f33444b, 0, this.f33444b, this.f33445c, c2650d0.f33445c);
        this.f33445c = i12;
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
        if (!(obj instanceof C2650d0)) {
            return super.equals(obj);
        }
        C2650d0 c2650d0 = (C2650d0) obj;
        if (this.f33445c != c2650d0.f33445c) {
            return false;
        }
        long[] jArr = c2650d0.f33444b;
        for (int i10 = 0; i10 < this.f33445c; i10++) {
            if (this.f33444b[i10] != jArr[i10]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i10) {
        return Long.valueOf(t(i10));
    }

    @Override // com.google.protobuf.AbstractC2649d, java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i10 = 1;
        for (int i11 = 0; i11 < this.f33445c; i11++) {
            i10 = (i10 * 31) + V.b(this.f33444b[i11]);
        }
        return i10;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Long)) {
            return -1;
        }
        long longValue = ((Long) obj).longValue();
        int i10 = this.f33445c;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.f33444b[i11] == longValue) {
                return i11;
            }
        }
        return -1;
    }

    public final void n(long j10) {
        f();
        int i10 = this.f33445c;
        long[] jArr = this.f33444b;
        if (i10 == jArr.length) {
            long[] jArr2 = new long[Rh.C.A(i10, 3, 2, 1)];
            System.arraycopy(jArr, 0, jArr2, 0, i10);
            this.f33444b = jArr2;
        }
        long[] jArr3 = this.f33444b;
        int i11 = this.f33445c;
        this.f33445c = i11 + 1;
        jArr3[i11] = j10;
    }

    @Override // com.google.protobuf.AbstractC2649d, java.util.AbstractList, java.util.List
    public final Object remove(int i10) {
        f();
        s(i10);
        long[] jArr = this.f33444b;
        long j10 = jArr[i10];
        if (i10 < this.f33445c - 1) {
            System.arraycopy(jArr, i10 + 1, jArr, i10, (r3 - i10) - 1);
        }
        this.f33445c--;
        ((AbstractList) this).modCount++;
        return Long.valueOf(j10);
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i10, int i11) {
        f();
        if (i11 < i10) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        long[] jArr = this.f33444b;
        System.arraycopy(jArr, i11, jArr, i10, this.f33445c - i11);
        this.f33445c -= i11 - i10;
        ((AbstractList) this).modCount++;
    }

    public final void s(int i10) {
        if (i10 < 0 || i10 >= this.f33445c) {
            StringBuilder l10 = j0.f.l(i10, "Index:", ", Size:");
            l10.append(this.f33445c);
            throw new IndexOutOfBoundsException(l10.toString());
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i10, Object obj) {
        long longValue = ((Long) obj).longValue();
        f();
        s(i10);
        long[] jArr = this.f33444b;
        long j10 = jArr[i10];
        jArr[i10] = longValue;
        return Long.valueOf(j10);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f33445c;
    }

    public final long t(int i10) {
        s(i10);
        return this.f33444b[i10];
    }

    @Override // com.google.protobuf.U
    /* renamed from: w, reason: merged with bridge method [inline-methods] */
    public final C2650d0 i(int i10) {
        if (i10 < this.f33445c) {
            throw new IllegalArgumentException();
        }
        return new C2650d0(this.f33445c, Arrays.copyOf(this.f33444b, i10));
    }

    @Override // com.google.protobuf.AbstractC2649d, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        n(((Long) obj).longValue());
        return true;
    }
}
