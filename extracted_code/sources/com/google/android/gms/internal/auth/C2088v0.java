package com.google.android.gms.internal.auth;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* renamed from: com.google.android.gms.internal.auth.v0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2088v0 extends N implements RandomAccess {

    /* renamed from: d, reason: collision with root package name */
    public static final C2088v0 f29466d = new C2088v0(new Object[0], 0, false);

    /* renamed from: b, reason: collision with root package name */
    public Object[] f29467b;

    /* renamed from: c, reason: collision with root package name */
    public int f29468c;

    public C2088v0(Object[] objArr, int i10, boolean z5) {
        super(z5);
        this.f29467b = objArr;
        this.f29468c = i10;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i10, Object obj) {
        int i11;
        f();
        if (i10 < 0 || i10 > (i11 = this.f29468c)) {
            throw new IndexOutOfBoundsException(j0.f.g(i10, "Index:", this.f29468c, ", Size:"));
        }
        Object[] objArr = this.f29467b;
        if (i11 < objArr.length) {
            System.arraycopy(objArr, i10, objArr, i10 + 1, i11 - i10);
        } else {
            Object[] objArr2 = new Object[Rh.C.A(i11, 3, 2, 1)];
            System.arraycopy(objArr, 0, objArr2, 0, i10);
            System.arraycopy(this.f29467b, i10, objArr2, i10 + 1, this.f29468c - i10);
            this.f29467b = objArr2;
        }
        this.f29467b[i10] = obj;
        this.f29468c++;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i10) {
        n(i10);
        return this.f29467b[i10];
    }

    @Override // com.google.android.gms.internal.auth.Z
    public final /* bridge */ /* synthetic */ Z l(int i10) {
        if (i10 >= this.f29468c) {
            return new C2088v0(Arrays.copyOf(this.f29467b, i10), this.f29468c, true);
        }
        throw new IllegalArgumentException();
    }

    public final void n(int i10) {
        if (i10 < 0 || i10 >= this.f29468c) {
            throw new IndexOutOfBoundsException(j0.f.g(i10, "Index:", this.f29468c, ", Size:"));
        }
    }

    @Override // com.google.android.gms.internal.auth.N, java.util.AbstractList, java.util.List
    public final Object remove(int i10) {
        f();
        n(i10);
        Object[] objArr = this.f29467b;
        Object obj = objArr[i10];
        if (i10 < this.f29468c - 1) {
            System.arraycopy(objArr, i10 + 1, objArr, i10, (r2 - i10) - 1);
        }
        this.f29468c--;
        ((AbstractList) this).modCount++;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i10, Object obj) {
        f();
        n(i10);
        Object[] objArr = this.f29467b;
        Object obj2 = objArr[i10];
        objArr[i10] = obj;
        ((AbstractList) this).modCount++;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f29468c;
    }

    @Override // com.google.android.gms.internal.auth.N, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        f();
        int i10 = this.f29468c;
        Object[] objArr = this.f29467b;
        if (i10 == objArr.length) {
            this.f29467b = Arrays.copyOf(objArr, ((i10 * 3) / 2) + 1);
        }
        Object[] objArr2 = this.f29467b;
        int i11 = this.f29468c;
        this.f29468c = i11 + 1;
        objArr2[i11] = obj;
        ((AbstractList) this).modCount++;
        return true;
    }
}
