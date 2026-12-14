package com.google.android.recaptcha.internal;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.List;
import java.util.RandomAccess;

/* renamed from: com.google.android.recaptcha.internal.t0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2544t0 extends AbstractC2561v implements RandomAccess {

    /* renamed from: d, reason: collision with root package name */
    public static final Object[] f32649d;

    /* renamed from: e, reason: collision with root package name */
    public static final C2544t0 f32650e;

    /* renamed from: b, reason: collision with root package name */
    public Object[] f32651b;

    /* renamed from: c, reason: collision with root package name */
    public int f32652c;

    static {
        Object[] objArr = new Object[0];
        f32649d = objArr;
        f32650e = new C2544t0(objArr, 0, false);
    }

    public C2544t0(Object[] objArr, int i10, boolean z5) {
        super(z5);
        this.f32651b = objArr;
        this.f32652c = i10;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i10, Object obj) {
        int i11;
        f();
        if (i10 < 0 || i10 > (i11 = this.f32652c)) {
            throw new IndexOutOfBoundsException(com.google.android.gms.internal.measurement.P.d(this.f32652c, i10, (byte) 13, "Index:", ", Size:"));
        }
        int i12 = i10 + 1;
        Object[] objArr = this.f32651b;
        int length = objArr.length;
        if (i11 < length) {
            System.arraycopy(objArr, i10, objArr, i12, i11 - i10);
        } else {
            Object[] objArr2 = new Object[Rh.C.d(length, 3, 2, 1, 10)];
            System.arraycopy(this.f32651b, 0, objArr2, 0, i10);
            System.arraycopy(this.f32651b, i10, objArr2, i12, this.f32652c - i10);
            this.f32651b = objArr2;
        }
        this.f32651b[i10] = obj;
        this.f32652c++;
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.recaptcha.internal.AbstractC2561v, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof List)) {
            return false;
        }
        if (!(obj instanceof RandomAccess)) {
            return super.equals(obj);
        }
        List list = (List) obj;
        int i10 = this.f32652c;
        if (i10 != list.size()) {
            return false;
        }
        if (!(obj instanceof C2544t0)) {
            for (int i11 = 0; i11 < i10; i11++) {
                if (!this.f32651b[i11].equals(list.get(i11))) {
                    return false;
                }
            }
            return true;
        }
        C2544t0 c2544t0 = (C2544t0) obj;
        for (int i12 = 0; i12 < i10; i12++) {
            if (!this.f32651b[i12].equals(c2544t0.f32651b[i12])) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i10) {
        n(i10);
        return this.f32651b[i10];
    }

    @Override // com.google.android.recaptcha.internal.Z
    public final /* bridge */ /* synthetic */ Z h(int i10) {
        if (i10 >= this.f32652c) {
            return new C2544t0(i10 == 0 ? f32649d : Arrays.copyOf(this.f32651b, i10), this.f32652c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i10 = this.f32652c;
        int i11 = 1;
        for (int i12 = 0; i12 < i10; i12++) {
            i11 = (i11 * 31) + this.f32651b[i12].hashCode();
        }
        return i11;
    }

    public final void n(int i10) {
        if (i10 < 0 || i10 >= this.f32652c) {
            throw new IndexOutOfBoundsException(com.google.android.gms.internal.measurement.P.d(this.f32652c, i10, (byte) 13, "Index:", ", Size:"));
        }
    }

    @Override // com.google.android.recaptcha.internal.AbstractC2561v, java.util.AbstractList, java.util.List
    public final Object remove(int i10) {
        f();
        n(i10);
        Object[] objArr = this.f32651b;
        Object obj = objArr[i10];
        if (i10 < this.f32652c - 1) {
            System.arraycopy(objArr, i10 + 1, objArr, i10, (r2 - i10) - 1);
        }
        this.f32652c--;
        ((AbstractList) this).modCount++;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i10, Object obj) {
        f();
        n(i10);
        Object[] objArr = this.f32651b;
        Object obj2 = objArr[i10];
        objArr[i10] = obj;
        ((AbstractList) this).modCount++;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f32652c;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        f();
        int i10 = this.f32652c;
        int length = this.f32651b.length;
        if (i10 == length) {
            this.f32651b = Arrays.copyOf(this.f32651b, Rh.C.d(length, 3, 2, 1, 10));
        }
        Object[] objArr = this.f32651b;
        int i11 = this.f32652c;
        this.f32652c = i11 + 1;
        objArr[i11] = obj;
        ((AbstractList) this).modCount++;
        return true;
    }
}
