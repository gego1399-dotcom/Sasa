package com.google.protobuf;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* renamed from: com.google.protobuf.w0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2687w0 extends AbstractC2649d implements RandomAccess {

    /* renamed from: d, reason: collision with root package name */
    public static final C2687w0 f33532d;

    /* renamed from: b, reason: collision with root package name */
    public Object[] f33533b;

    /* renamed from: c, reason: collision with root package name */
    public int f33534c;

    static {
        C2687w0 c2687w0 = new C2687w0(0, new Object[0]);
        f33532d = c2687w0;
        c2687w0.f33442a = false;
    }

    public C2687w0(int i10, Object[] objArr) {
        this.f33533b = objArr;
        this.f33534c = i10;
    }

    @Override // com.google.protobuf.AbstractC2649d, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        f();
        int i10 = this.f33534c;
        Object[] objArr = this.f33533b;
        if (i10 == objArr.length) {
            this.f33533b = Arrays.copyOf(objArr, ((i10 * 3) / 2) + 1);
        }
        Object[] objArr2 = this.f33533b;
        int i11 = this.f33534c;
        this.f33534c = i11 + 1;
        objArr2[i11] = obj;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i10) {
        n(i10);
        return this.f33533b[i10];
    }

    @Override // com.google.protobuf.U
    public final U i(int i10) {
        if (i10 < this.f33534c) {
            throw new IllegalArgumentException();
        }
        return new C2687w0(this.f33534c, Arrays.copyOf(this.f33533b, i10));
    }

    public final void n(int i10) {
        if (i10 < 0 || i10 >= this.f33534c) {
            StringBuilder l10 = j0.f.l(i10, "Index:", ", Size:");
            l10.append(this.f33534c);
            throw new IndexOutOfBoundsException(l10.toString());
        }
    }

    @Override // com.google.protobuf.AbstractC2649d, java.util.AbstractList, java.util.List
    public final Object remove(int i10) {
        f();
        n(i10);
        Object[] objArr = this.f33533b;
        Object obj = objArr[i10];
        if (i10 < this.f33534c - 1) {
            System.arraycopy(objArr, i10 + 1, objArr, i10, (r2 - i10) - 1);
        }
        this.f33534c--;
        ((AbstractList) this).modCount++;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i10, Object obj) {
        f();
        n(i10);
        Object[] objArr = this.f33533b;
        Object obj2 = objArr[i10];
        objArr[i10] = obj;
        ((AbstractList) this).modCount++;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f33534c;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i10, Object obj) {
        int i11;
        f();
        if (i10 >= 0 && i10 <= (i11 = this.f33534c)) {
            Object[] objArr = this.f33533b;
            if (i11 < objArr.length) {
                System.arraycopy(objArr, i10, objArr, i10 + 1, i11 - i10);
            } else {
                Object[] objArr2 = new Object[Rh.C.A(i11, 3, 2, 1)];
                System.arraycopy(objArr, 0, objArr2, 0, i10);
                System.arraycopy(this.f33533b, i10, objArr2, i10 + 1, this.f33534c - i10);
                this.f33533b = objArr2;
            }
            this.f33533b[i10] = obj;
            this.f33534c++;
            ((AbstractList) this).modCount++;
            return;
        }
        StringBuilder l10 = j0.f.l(i10, "Index:", ", Size:");
        l10.append(this.f33534c);
        throw new IndexOutOfBoundsException(l10.toString());
    }
}
