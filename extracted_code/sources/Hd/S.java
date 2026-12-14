package hd;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.util.Arrays;
import java.util.Collection;
import java.util.Objects;
import java.util.Set;
import java.util.SortedSet;

/* loaded from: classes.dex */
public abstract class S extends C implements Set {

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f46242c = 0;

    /* renamed from: b, reason: collision with root package name */
    public transient J f46243b;

    public static S A(Collection collection) {
        if ((collection instanceof S) && !(collection instanceof SortedSet)) {
            S s6 = (S) collection;
            if (!s6.w()) {
                return s6;
            }
        }
        Object[] array = collection.toArray();
        return z(array.length, array);
    }

    public static S B(Object[] objArr) {
        int length = objArr.length;
        return length != 0 ? length != 1 ? z(objArr.length, (Object[]) objArr.clone()) : new A0(objArr[0]) : s0.f46331j;
    }

    private void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    public static int y(int i10) {
        int max = Math.max(i10, 2);
        if (max >= 751619276) {
            P4.y.j("collection too large", max < 1073741824);
            return 1073741824;
        }
        int highestOneBit = Integer.highestOneBit(max - 1) << 1;
        while (highestOneBit * 0.7d < max) {
            highestOneBit <<= 1;
        }
        return highestOneBit;
    }

    public static S z(int i10, Object... objArr) {
        if (i10 == 0) {
            return s0.f46331j;
        }
        if (i10 == 1) {
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            return new A0(obj);
        }
        int y6 = y(i10);
        Object[] objArr2 = new Object[y6];
        int i11 = y6 - 1;
        int i12 = 0;
        int i13 = 0;
        for (int i14 = 0; i14 < i10; i14++) {
            Object obj2 = objArr[i14];
            if (obj2 == null) {
                throw new NullPointerException(j0.f.f(i14, "at index "));
            }
            int hashCode = obj2.hashCode();
            int w02 = za.f.w0(hashCode);
            while (true) {
                int i15 = w02 & i11;
                Object obj3 = objArr2[i15];
                if (obj3 == null) {
                    objArr[i13] = obj2;
                    objArr2[i15] = obj2;
                    i12 += hashCode;
                    i13++;
                    break;
                }
                if (obj3.equals(obj2)) {
                    break;
                }
                w02++;
            }
        }
        Arrays.fill(objArr, i13, i10, (Object) null);
        if (i13 == 1) {
            Object obj4 = objArr[0];
            Objects.requireNonNull(obj4);
            return new A0(obj4);
        }
        if (y(i13) < y6 / 2) {
            return z(i13, objArr);
        }
        int length = objArr.length;
        if (i13 < (length >> 1) + (length >> 2)) {
            objArr = Arrays.copyOf(objArr, i13);
        }
        return new s0(i12, i11, i13, objArr, objArr2);
    }

    public J D() {
        Object[] array = toArray(C.f46216a);
        F f6 = J.f46228b;
        return J.y(array.length, array);
    }

    @Override // java.util.Collection, java.util.Set
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof S) && (this instanceof s0) && (((S) obj) instanceof s0) && hashCode() != obj.hashCode()) {
            return false;
        }
        return AbstractC3588u.g(this, obj);
    }

    @Override // hd.C
    public J f() {
        J j10 = this.f46243b;
        if (j10 != null) {
            return j10;
        }
        J D10 = D();
        this.f46243b = D10;
        return D10;
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return AbstractC3588u.k(this);
    }

    @Override // hd.C
    public Object writeReplace() {
        return new Q(toArray(C.f46216a));
    }
}
