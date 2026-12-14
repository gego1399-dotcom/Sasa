package com.google.crypto.tink.shaded.protobuf;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* loaded from: classes.dex */
public final class b0 extends AbstractC2607b implements RandomAccess {

    /* renamed from: d, reason: collision with root package name */
    public static final b0 f32915d;

    /* renamed from: b, reason: collision with root package name */
    public Object[] f32916b;

    /* renamed from: c, reason: collision with root package name */
    public int f32917c;

    static {
        b0 b0Var = new b0(0, new Object[0]);
        f32915d = b0Var;
        b0Var.f32914a = false;
    }

    public b0(int i10, Object[] objArr) {
        this.f32916b = objArr;
        this.f32917c = i10;
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2607b, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        f();
        int i10 = this.f32917c;
        Object[] objArr = this.f32916b;
        if (i10 == objArr.length) {
            this.f32916b = Arrays.copyOf(objArr, ((i10 * 3) / 2) + 1);
        }
        Object[] objArr2 = this.f32916b;
        int i11 = this.f32917c;
        this.f32917c = i11 + 1;
        objArr2[i11] = obj;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i10) {
        n(i10);
        return this.f32916b[i10];
    }

    @Override // com.google.crypto.tink.shaded.protobuf.D
    public final D i(int i10) {
        if (i10 < this.f32917c) {
            throw new IllegalArgumentException();
        }
        return new b0(this.f32917c, Arrays.copyOf(this.f32916b, i10));
    }

    public final void n(int i10) {
        if (i10 < 0 || i10 >= this.f32917c) {
            StringBuilder l10 = j0.f.l(i10, "Index:", ", Size:");
            l10.append(this.f32917c);
            throw new IndexOutOfBoundsException(l10.toString());
        }
    }

    @Override // com.google.crypto.tink.shaded.protobuf.AbstractC2607b, java.util.AbstractList, java.util.List
    public final Object remove(int i10) {
        f();
        n(i10);
        Object[] objArr = this.f32916b;
        Object obj = objArr[i10];
        if (i10 < this.f32917c - 1) {
            System.arraycopy(objArr, i10 + 1, objArr, i10, (r2 - i10) - 1);
        }
        this.f32917c--;
        ((AbstractList) this).modCount++;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i10, Object obj) {
        f();
        n(i10);
        Object[] objArr = this.f32916b;
        Object obj2 = objArr[i10];
        objArr[i10] = obj;
        ((AbstractList) this).modCount++;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f32917c;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i10, Object obj) {
        int i11;
        f();
        if (i10 >= 0 && i10 <= (i11 = this.f32917c)) {
            Object[] objArr = this.f32916b;
            if (i11 < objArr.length) {
                System.arraycopy(objArr, i10, objArr, i10 + 1, i11 - i10);
            } else {
                Object[] objArr2 = new Object[Rh.C.A(i11, 3, 2, 1)];
                System.arraycopy(objArr, 0, objArr2, 0, i10);
                System.arraycopy(this.f32916b, i10, objArr2, i10 + 1, this.f32917c - i10);
                this.f32916b = objArr2;
            }
            this.f32916b[i10] = obj;
            this.f32917c++;
            ((AbstractList) this).modCount++;
            return;
        }
        StringBuilder l10 = j0.f.l(i10, "Index:", ", Size:");
        l10.append(this.f32917c);
        throw new IndexOutOfBoundsException(l10.toString());
    }
}
