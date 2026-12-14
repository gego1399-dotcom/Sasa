package y;

import java.util.Arrays;
import java.util.ConcurrentModificationException;
import java.util.Map;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import z.AbstractC5362a;

/* loaded from: classes.dex */
public class U {

    /* renamed from: a, reason: collision with root package name */
    public int[] f57900a;

    /* renamed from: b, reason: collision with root package name */
    public Object[] f57901b;

    /* renamed from: c, reason: collision with root package name */
    public int f57902c;

    public U(int i10) {
        this.f57900a = i10 == 0 ? AbstractC5362a.f58651a : new int[i10];
        this.f57901b = i10 == 0 ? AbstractC5362a.f58653c : new Object[i10 << 1];
    }

    public final int a(Object obj) {
        int i10 = this.f57902c * 2;
        Object[] objArr = this.f57901b;
        if (obj == null) {
            for (int i11 = 1; i11 < i10; i11 += 2) {
                if (objArr[i11] == null) {
                    return i11 >> 1;
                }
            }
            return -1;
        }
        for (int i12 = 1; i12 < i10; i12 += 2) {
            if (Intrinsics.areEqual(obj, objArr[i12])) {
                return i12 >> 1;
            }
        }
        return -1;
    }

    public final void b(int i10) {
        int i11 = this.f57902c;
        int[] iArr = this.f57900a;
        if (iArr.length < i10) {
            int[] copyOf = Arrays.copyOf(iArr, i10);
            Intrinsics.c(copyOf, "copyOf(...)");
            this.f57900a = copyOf;
            Object[] copyOf2 = Arrays.copyOf(this.f57901b, i10 * 2);
            Intrinsics.c(copyOf2, "copyOf(...)");
            this.f57901b = copyOf2;
        }
        if (this.f57902c != i11) {
            throw new ConcurrentModificationException();
        }
    }

    public final int c(int i10, Object obj) {
        int i11 = this.f57902c;
        if (i11 == 0) {
            return -1;
        }
        int a2 = AbstractC5362a.a(i11, i10, this.f57900a);
        if (a2 < 0 || Intrinsics.areEqual(obj, this.f57901b[a2 << 1])) {
            return a2;
        }
        int i12 = a2 + 1;
        while (i12 < i11 && this.f57900a[i12] == i10) {
            if (Intrinsics.areEqual(obj, this.f57901b[i12 << 1])) {
                return i12;
            }
            i12++;
        }
        for (int i13 = a2 - 1; i13 >= 0 && this.f57900a[i13] == i10; i13--) {
            if (Intrinsics.areEqual(obj, this.f57901b[i13 << 1])) {
                return i13;
            }
        }
        return ~i12;
    }

    public void clear() {
        if (this.f57902c > 0) {
            this.f57900a = AbstractC5362a.f58651a;
            this.f57901b = AbstractC5362a.f58653c;
            this.f57902c = 0;
        }
        if (this.f57902c > 0) {
            throw new ConcurrentModificationException();
        }
    }

    public boolean containsKey(Object obj) {
        return d(obj) >= 0;
    }

    public boolean containsValue(Object obj) {
        return a(obj) >= 0;
    }

    public final int d(Object obj) {
        return obj == null ? e() : c(obj.hashCode(), obj);
    }

    public final int e() {
        int i10 = this.f57902c;
        if (i10 == 0) {
            return -1;
        }
        int a2 = AbstractC5362a.a(i10, 0, this.f57900a);
        if (a2 < 0 || this.f57901b[a2 << 1] == null) {
            return a2;
        }
        int i11 = a2 + 1;
        while (i11 < i10 && this.f57900a[i11] == 0) {
            if (this.f57901b[i11 << 1] == null) {
                return i11;
            }
            i11++;
        }
        for (int i12 = a2 - 1; i12 >= 0 && this.f57900a[i12] == 0; i12--) {
            if (this.f57901b[i12 << 1] == null) {
                return i12;
            }
        }
        return ~i11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        try {
            if (obj instanceof U) {
                int i10 = this.f57902c;
                if (i10 != ((U) obj).f57902c) {
                    return false;
                }
                U u = (U) obj;
                for (int i11 = 0; i11 < i10; i11++) {
                    Object f6 = f(i11);
                    Object j10 = j(i11);
                    Object obj2 = u.get(f6);
                    if (j10 == null) {
                        if (obj2 != null || !u.containsKey(f6)) {
                            return false;
                        }
                    } else if (!Intrinsics.areEqual(j10, obj2)) {
                        return false;
                    }
                }
                return true;
            }
            if (!(obj instanceof Map) || this.f57902c != ((Map) obj).size()) {
                return false;
            }
            int i12 = this.f57902c;
            for (int i13 = 0; i13 < i12; i13++) {
                Object f10 = f(i13);
                Object j11 = j(i13);
                Object obj3 = ((Map) obj).get(f10);
                if (j11 == null) {
                    if (obj3 != null || !((Map) obj).containsKey(f10)) {
                        return false;
                    }
                } else if (!Intrinsics.areEqual(j11, obj3)) {
                    return false;
                }
            }
            return true;
        } catch (ClassCastException | NullPointerException unused) {
        }
        return false;
    }

    public final Object f(int i10) {
        boolean z5 = false;
        if (i10 >= 0 && i10 < this.f57902c) {
            z5 = true;
        }
        if (z5) {
            return this.f57901b[i10 << 1];
        }
        pj.c.f("Expected index to be within 0..size()-1, but was " + i10);
        throw null;
    }

    public void g(C5263f c5263f) {
        int i10 = c5263f.f57902c;
        b(this.f57902c + i10);
        if (this.f57902c != 0) {
            for (int i11 = 0; i11 < i10; i11++) {
                put(c5263f.f(i11), c5263f.j(i11));
            }
        } else if (i10 > 0) {
            ArraysKt.v(0, 0, c5263f.f57900a, this.f57900a, i10);
            ArraysKt.u(0, 0, i10 << 1, c5263f.f57901b, this.f57901b);
            this.f57902c = i10;
        }
    }

    public Object get(Object obj) {
        int d7 = d(obj);
        if (d7 >= 0) {
            return this.f57901b[(d7 << 1) + 1];
        }
        return null;
    }

    public final Object getOrDefault(Object obj, Object obj2) {
        int d7 = d(obj);
        return d7 >= 0 ? this.f57901b[(d7 << 1) + 1] : obj2;
    }

    public Object h(int i10) {
        int i11;
        if (i10 < 0 || i10 >= (i11 = this.f57902c)) {
            pj.c.f("Expected index to be within 0..size()-1, but was " + i10);
            throw null;
        }
        Object[] objArr = this.f57901b;
        int i12 = i10 << 1;
        Object obj = objArr[i12 + 1];
        if (i11 <= 1) {
            clear();
            return obj;
        }
        int i13 = i11 - 1;
        int[] iArr = this.f57900a;
        if (iArr.length <= 8 || i11 >= iArr.length / 3) {
            if (i10 < i13) {
                int i14 = i10 + 1;
                ArraysKt.v(i10, i14, iArr, iArr, i11);
                Object[] objArr2 = this.f57901b;
                ArraysKt.u(i12, i14 << 1, i11 << 1, objArr2, objArr2);
            }
            Object[] objArr3 = this.f57901b;
            int i15 = i13 << 1;
            objArr3[i15] = null;
            objArr3[i15 + 1] = null;
        } else {
            int i16 = i11 > 8 ? i11 + (i11 >> 1) : 8;
            int[] copyOf = Arrays.copyOf(iArr, i16);
            Intrinsics.c(copyOf, "copyOf(...)");
            this.f57900a = copyOf;
            Object[] copyOf2 = Arrays.copyOf(this.f57901b, i16 << 1);
            Intrinsics.c(copyOf2, "copyOf(...)");
            this.f57901b = copyOf2;
            if (i11 != this.f57902c) {
                throw new ConcurrentModificationException();
            }
            if (i10 > 0) {
                ArraysKt.v(0, 0, iArr, this.f57900a, i10);
                ArraysKt.u(0, 0, i12, objArr, this.f57901b);
            }
            if (i10 < i13) {
                int i17 = i10 + 1;
                ArraysKt.v(i10, i17, iArr, this.f57900a, i11);
                ArraysKt.u(i12, i17 << 1, i11 << 1, objArr, this.f57901b);
            }
        }
        if (i11 != this.f57902c) {
            throw new ConcurrentModificationException();
        }
        this.f57902c = i13;
        return obj;
    }

    public int hashCode() {
        int[] iArr = this.f57900a;
        Object[] objArr = this.f57901b;
        int i10 = this.f57902c;
        int i11 = 1;
        int i12 = 0;
        int i13 = 0;
        while (i12 < i10) {
            Object obj = objArr[i11];
            i13 += (obj != null ? obj.hashCode() : 0) ^ iArr[i12];
            i12++;
            i11 += 2;
        }
        return i13;
    }

    public Object i(int i10, Object obj) {
        boolean z5 = false;
        if (i10 >= 0 && i10 < this.f57902c) {
            z5 = true;
        }
        if (!z5) {
            pj.c.f("Expected index to be within 0..size()-1, but was " + i10);
            throw null;
        }
        int i11 = (i10 << 1) + 1;
        Object[] objArr = this.f57901b;
        Object obj2 = objArr[i11];
        objArr[i11] = obj;
        return obj2;
    }

    public final boolean isEmpty() {
        return this.f57902c <= 0;
    }

    public final Object j(int i10) {
        boolean z5 = false;
        if (i10 >= 0 && i10 < this.f57902c) {
            z5 = true;
        }
        if (z5) {
            return this.f57901b[(i10 << 1) + 1];
        }
        pj.c.f("Expected index to be within 0..size()-1, but was " + i10);
        throw null;
    }

    public Object put(Object obj, Object obj2) {
        int i10 = this.f57902c;
        int hashCode = obj != null ? obj.hashCode() : 0;
        int c2 = obj != null ? c(hashCode, obj) : e();
        if (c2 >= 0) {
            int i11 = (c2 << 1) + 1;
            Object[] objArr = this.f57901b;
            Object obj3 = objArr[i11];
            objArr[i11] = obj2;
            return obj3;
        }
        int i12 = ~c2;
        int[] iArr = this.f57900a;
        if (i10 >= iArr.length) {
            int i13 = 8;
            if (i10 >= 8) {
                i13 = (i10 >> 1) + i10;
            } else if (i10 < 4) {
                i13 = 4;
            }
            int[] copyOf = Arrays.copyOf(iArr, i13);
            Intrinsics.c(copyOf, "copyOf(...)");
            this.f57900a = copyOf;
            Object[] copyOf2 = Arrays.copyOf(this.f57901b, i13 << 1);
            Intrinsics.c(copyOf2, "copyOf(...)");
            this.f57901b = copyOf2;
            if (i10 != this.f57902c) {
                throw new ConcurrentModificationException();
            }
        }
        if (i12 < i10) {
            int[] iArr2 = this.f57900a;
            int i14 = i12 + 1;
            ArraysKt.v(i14, i12, iArr2, iArr2, i10);
            Object[] objArr2 = this.f57901b;
            ArraysKt.u(i14 << 1, i12 << 1, this.f57902c << 1, objArr2, objArr2);
        }
        int i15 = this.f57902c;
        if (i10 == i15) {
            int[] iArr3 = this.f57900a;
            if (i12 < iArr3.length) {
                iArr3[i12] = hashCode;
                Object[] objArr3 = this.f57901b;
                int i16 = i12 << 1;
                objArr3[i16] = obj;
                objArr3[i16 + 1] = obj2;
                this.f57902c = i15 + 1;
                return null;
            }
        }
        throw new ConcurrentModificationException();
    }

    public final Object putIfAbsent(Object obj, Object obj2) {
        Object obj3 = get(obj);
        return obj3 == null ? put(obj, obj2) : obj3;
    }

    public Object remove(Object obj) {
        int d7 = d(obj);
        if (d7 >= 0) {
            return h(d7);
        }
        return null;
    }

    public final Object replace(Object obj, Object obj2) {
        int d7 = d(obj);
        if (d7 >= 0) {
            return i(d7, obj2);
        }
        return null;
    }

    public final int size() {
        return this.f57902c;
    }

    public final String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb2 = new StringBuilder(this.f57902c * 28);
        sb2.append('{');
        int i10 = this.f57902c;
        for (int i11 = 0; i11 < i10; i11++) {
            if (i11 > 0) {
                sb2.append(", ");
            }
            Object f6 = f(i11);
            if (f6 != sb2) {
                sb2.append(f6);
            } else {
                sb2.append("(this Map)");
            }
            sb2.append('=');
            Object j10 = j(i11);
            if (j10 != sb2) {
                sb2.append(j10);
            } else {
                sb2.append("(this Map)");
            }
        }
        sb2.append('}');
        String sb3 = sb2.toString();
        Intrinsics.c(sb3, "toString(...)");
        return sb3;
    }

    public final boolean remove(Object obj, Object obj2) {
        int d7 = d(obj);
        if (d7 < 0 || !Intrinsics.areEqual(obj2, j(d7))) {
            return false;
        }
        h(d7);
        return true;
    }

    public final boolean replace(Object obj, Object obj2, Object obj3) {
        int d7 = d(obj);
        if (d7 < 0 || !Intrinsics.areEqual(obj2, j(d7))) {
            return false;
        }
        i(d7, obj3);
        return true;
    }
}
