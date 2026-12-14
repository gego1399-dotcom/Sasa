package hd;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;

/* loaded from: classes.dex */
public abstract class B {

    /* renamed from: a, reason: collision with root package name */
    public Object[] f46213a;

    /* renamed from: b, reason: collision with root package name */
    public int f46214b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f46215c;

    public B(int i10) {
        Vb.c.i(i10, "initialCapacity");
        this.f46213a = new Object[i10];
        this.f46214b = 0;
    }

    public static int f(int i10, int i11) {
        if (i11 < 0) {
            throw new IllegalArgumentException("cannot store more than MAX_VALUE elements");
        }
        if (i11 <= i10) {
            return i10;
        }
        int i12 = i10 + (i10 >> 1) + 1;
        if (i12 < i11) {
            i12 = Integer.highestOneBit(i11 - 1) << 1;
        }
        if (i12 < 0) {
            return Integer.MAX_VALUE;
        }
        return i12;
    }

    public abstract B a(Object obj);

    public final void b(Object obj) {
        obj.getClass();
        e(1);
        Object[] objArr = this.f46213a;
        int i10 = this.f46214b;
        this.f46214b = i10 + 1;
        objArr[i10] = obj;
    }

    public final void c(Object... objArr) {
        int length = objArr.length;
        P4.y.o(length, objArr);
        e(length);
        System.arraycopy(objArr, 0, this.f46213a, this.f46214b, length);
        this.f46214b += length;
    }

    public final void d(Iterable iterable) {
        if (iterable instanceof Collection) {
            Collection collection = (Collection) iterable;
            e(collection.size());
            if (collection instanceof C) {
                this.f46214b = ((C) collection).n(this.f46214b, this.f46213a);
                return;
            }
        }
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            a(it.next());
        }
    }

    public final void e(int i10) {
        Object[] objArr = this.f46213a;
        int f6 = f(objArr.length, this.f46214b + i10);
        if (f6 > objArr.length || this.f46215c) {
            this.f46213a = Arrays.copyOf(this.f46213a, f6);
            this.f46215c = false;
        }
    }
}
