package kotlin.collections;

import java.util.Arrays;
import java.util.Iterator;
import java.util.RandomAccess;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class F extends AbstractC4076f implements RandomAccess {

    /* renamed from: a, reason: collision with root package name */
    public final Object[] f50822a;

    /* renamed from: b, reason: collision with root package name */
    public final int f50823b;

    /* renamed from: c, reason: collision with root package name */
    public int f50824c;

    /* renamed from: d, reason: collision with root package name */
    public int f50825d;

    public F(int i10, Object[] objArr) {
        this.f50822a = objArr;
        if (i10 < 0) {
            throw new IllegalArgumentException(j0.f.f(i10, "ring buffer filled size should not be negative but it is ").toString());
        }
        if (i10 <= objArr.length) {
            this.f50823b = objArr.length;
            this.f50825d = i10;
        } else {
            StringBuilder l10 = j0.f.l(i10, "ring buffer filled size: ", " cannot be larger than the buffer size: ");
            l10.append(objArr.length);
            throw new IllegalArgumentException(l10.toString().toString());
        }
    }

    @Override // kotlin.collections.AbstractC4071a
    public final int f() {
        return this.f50825d;
    }

    @Override // java.util.List
    public final Object get(int i10) {
        int f6 = f();
        if (i10 < 0 || i10 >= f6) {
            throw new IndexOutOfBoundsException(j0.f.g(i10, "index: ", f6, ", size: "));
        }
        return this.f50822a[(this.f50824c + i10) % this.f50823b];
    }

    @Override // kotlin.collections.AbstractC4076f, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return new E(this);
    }

    public final void n(int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException(j0.f.f(i10, "n shouldn't be negative but it is ").toString());
        }
        if (i10 > this.f50825d) {
            StringBuilder l10 = j0.f.l(i10, "n shouldn't be greater than the buffer size: n = ", ", size = ");
            l10.append(this.f50825d);
            throw new IllegalArgumentException(l10.toString().toString());
        }
        if (i10 > 0) {
            int i11 = this.f50824c;
            int i12 = this.f50823b;
            int i13 = (i11 + i10) % i12;
            Object[] objArr = this.f50822a;
            if (i11 > i13) {
                Arrays.fill(objArr, i11, i12, (Object) null);
                Arrays.fill(objArr, 0, i13, (Object) null);
            } else {
                Arrays.fill(objArr, i11, i13, (Object) null);
            }
            this.f50824c = i13;
            this.f50825d -= i10;
        }
    }

    @Override // kotlin.collections.AbstractC4071a, java.util.Collection, java.util.List
    public final Object[] toArray() {
        return toArray(new Object[f()]);
    }

    @Override // kotlin.collections.AbstractC4071a, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] array) {
        Object[] objArr;
        Intrinsics.d(array, "array");
        int length = array.length;
        int i10 = this.f50825d;
        if (length < i10) {
            array = Arrays.copyOf(array, i10);
            Intrinsics.c(array, "copyOf(...)");
        }
        int i11 = this.f50825d;
        int i12 = this.f50824c;
        int i13 = 0;
        int i14 = 0;
        while (true) {
            objArr = this.f50822a;
            if (i14 >= i11 || i12 >= this.f50823b) {
                break;
            }
            array[i14] = objArr[i12];
            i14++;
            i12++;
        }
        while (i14 < i11) {
            array[i14] = objArr[i13];
            i14++;
            i13++;
        }
        if (i11 < array.length) {
            array[i11] = null;
        }
        return array;
    }
}
