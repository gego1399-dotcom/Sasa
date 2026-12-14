package androidx.datastore.preferences.protobuf;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* loaded from: classes.dex */
public final class Y extends AbstractC1268b implements RandomAccess {

    /* renamed from: d, reason: collision with root package name */
    public static final Y f21246d = new Y(new Object[0], 0, false);

    /* renamed from: b, reason: collision with root package name */
    public Object[] f21247b;

    /* renamed from: c, reason: collision with root package name */
    public int f21248c;

    public Y(Object[] objArr, int i10, boolean z5) {
        this.f21253a = z5;
        this.f21247b = objArr;
        this.f21248c = i10;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        f();
        int i10 = this.f21248c;
        Object[] objArr = this.f21247b;
        if (i10 == objArr.length) {
            this.f21247b = Arrays.copyOf(objArr, ((i10 * 3) / 2) + 1);
        }
        Object[] objArr2 = this.f21247b;
        int i11 = this.f21248c;
        this.f21248c = i11 + 1;
        objArr2[i11] = obj;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i10) {
        n(i10);
        return this.f21247b[i10];
    }

    public final void n(int i10) {
        if (i10 < 0 || i10 >= this.f21248c) {
            StringBuilder l10 = j0.f.l(i10, "Index:", ", Size:");
            l10.append(this.f21248c);
            throw new IndexOutOfBoundsException(l10.toString());
        }
    }

    public final Y r(int i10) {
        if (i10 >= this.f21248c) {
            return new Y(Arrays.copyOf(this.f21247b, i10), this.f21248c, true);
        }
        throw new IllegalArgumentException();
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC1268b, java.util.AbstractList, java.util.List
    public final Object remove(int i10) {
        f();
        n(i10);
        Object[] objArr = this.f21247b;
        Object obj = objArr[i10];
        if (i10 < this.f21248c - 1) {
            System.arraycopy(objArr, i10 + 1, objArr, i10, (r2 - i10) - 1);
        }
        this.f21248c--;
        ((AbstractList) this).modCount++;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i10, Object obj) {
        f();
        n(i10);
        Object[] objArr = this.f21247b;
        Object obj2 = objArr[i10];
        objArr[i10] = obj;
        ((AbstractList) this).modCount++;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f21248c;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i10, Object obj) {
        int i11;
        f();
        if (i10 >= 0 && i10 <= (i11 = this.f21248c)) {
            Object[] objArr = this.f21247b;
            if (i11 < objArr.length) {
                System.arraycopy(objArr, i10, objArr, i10 + 1, i11 - i10);
            } else {
                Object[] objArr2 = new Object[Rh.C.A(i11, 3, 2, 1)];
                System.arraycopy(objArr, 0, objArr2, 0, i10);
                System.arraycopy(this.f21247b, i10, objArr2, i10 + 1, this.f21248c - i10);
                this.f21247b = objArr2;
            }
            this.f21247b[i10] = obj;
            this.f21248c++;
            ((AbstractList) this).modCount++;
            return;
        }
        StringBuilder l10 = j0.f.l(i10, "Index:", ", Size:");
        l10.append(this.f21248c);
        throw new IndexOutOfBoundsException(l10.toString());
    }
}
