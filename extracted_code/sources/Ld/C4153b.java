package ld;

import P4.y;
import androidx.room.I;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* renamed from: ld.b, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4153b extends AbstractList implements RandomAccess, Serializable {

    /* renamed from: a, reason: collision with root package name */
    public final int[] f51383a;

    /* renamed from: b, reason: collision with root package name */
    public final int f51384b;

    /* renamed from: c, reason: collision with root package name */
    public final int f51385c;

    public C4153b(int[] iArr) {
        this(0, iArr.length, iArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return (obj instanceof Integer) && I.i1(((Integer) obj).intValue(), this.f51384b, this.f51385c, this.f51383a) != -1;
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C4153b)) {
            return super.equals(obj);
        }
        C4153b c4153b = (C4153b) obj;
        int size = size();
        if (c4153b.size() != size) {
            return false;
        }
        for (int i10 = 0; i10 < size; i10++) {
            if (this.f51383a[this.f51384b + i10] != c4153b.f51383a[c4153b.f51384b + i10]) {
                return false;
            }
        }
        return true;
    }

    public final int[] f() {
        return Arrays.copyOfRange(this.f51383a, this.f51384b, this.f51385c);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i10) {
        y.n(i10, size());
        return Integer.valueOf(this.f51383a[this.f51384b + i10]);
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        int i10 = 1;
        for (int i11 = this.f51384b; i11 < this.f51385c; i11++) {
            i10 = (i10 * 31) + this.f51383a[i11];
        }
        return i10;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        int intValue = ((Integer) obj).intValue();
        int i10 = this.f51385c;
        int i11 = this.f51384b;
        int i12 = I.i1(intValue, i11, i10, this.f51383a);
        if (i12 >= 0) {
            return i12 - i11;
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return false;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        int i10;
        if (obj instanceof Integer) {
            int intValue = ((Integer) obj).intValue();
            int i11 = this.f51385c;
            while (true) {
                i11--;
                i10 = this.f51384b;
                if (i11 < i10) {
                    i11 = -1;
                    break;
                }
                if (this.f51383a[i11] == intValue) {
                    break;
                }
            }
            if (i11 >= 0) {
                return i11 - i10;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i10, Object obj) {
        Integer num = (Integer) obj;
        y.n(i10, size());
        int i11 = this.f51384b + i10;
        int[] iArr = this.f51383a;
        int i12 = iArr[i11];
        num.getClass();
        iArr[i11] = num.intValue();
        return Integer.valueOf(i12);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f51385c - this.f51384b;
    }

    @Override // java.util.AbstractList, java.util.List
    public final List subList(int i10, int i11) {
        y.v(i10, i11, size());
        if (i10 == i11) {
            return Collections.EMPTY_LIST;
        }
        int i12 = this.f51384b;
        return new C4153b(i10 + i12, i12 + i11, this.f51383a);
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        StringBuilder sb2 = new StringBuilder(size() * 5);
        sb2.append('[');
        int[] iArr = this.f51383a;
        int i10 = this.f51384b;
        sb2.append(iArr[i10]);
        while (true) {
            i10++;
            if (i10 >= this.f51385c) {
                sb2.append(']');
                return sb2.toString();
            }
            sb2.append(", ");
            sb2.append(iArr[i10]);
        }
    }

    public C4153b(int i10, int i11, int[] iArr) {
        this.f51383a = iArr;
        this.f51384b = i10;
        this.f51385c = i11;
    }
}
