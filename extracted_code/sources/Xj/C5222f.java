package xj;

import Rd.A0;
import java.io.InvalidObjectException;
import java.io.NotSerializableException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import m0.C4186g;

/* renamed from: xj.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5222f implements Map, Serializable, Lj.d {
    public static final C5222f n;

    /* renamed from: a, reason: collision with root package name */
    public Object[] f57668a;

    /* renamed from: b, reason: collision with root package name */
    public Object[] f57669b;

    /* renamed from: c, reason: collision with root package name */
    public int[] f57670c;

    /* renamed from: d, reason: collision with root package name */
    public int[] f57671d;

    /* renamed from: e, reason: collision with root package name */
    public int f57672e;

    /* renamed from: f, reason: collision with root package name */
    public int f57673f;

    /* renamed from: g, reason: collision with root package name */
    public int f57674g;

    /* renamed from: h, reason: collision with root package name */
    public int f57675h;

    /* renamed from: i, reason: collision with root package name */
    public int f57676i;

    /* renamed from: j, reason: collision with root package name */
    public C5223g f57677j;

    /* renamed from: k, reason: collision with root package name */
    public C4186g f57678k;

    /* renamed from: l, reason: collision with root package name */
    public C5223g f57679l;
    public boolean m;

    static {
        C5222f c5222f = new C5222f(0);
        c5222f.m = true;
        n = c5222f;
    }

    public C5222f() {
        this(8);
    }

    private final void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization is supported via proxy only");
    }

    private final Object writeReplace() {
        if (this.m) {
            return new C5225i(this);
        }
        throw new NotSerializableException("The map cannot be serialized while it is being built.");
    }

    public final int a(Object obj) {
        c();
        while (true) {
            int j10 = j(obj);
            int i10 = this.f57672e * 2;
            int length = this.f57671d.length / 2;
            if (i10 > length) {
                i10 = length;
            }
            int i11 = 0;
            while (true) {
                int[] iArr = this.f57671d;
                int i12 = iArr[j10];
                if (i12 <= 0) {
                    int i13 = this.f57673f;
                    Object[] objArr = this.f57668a;
                    if (i13 < objArr.length) {
                        int i14 = i13 + 1;
                        this.f57673f = i14;
                        objArr[i13] = obj;
                        this.f57670c[i13] = j10;
                        iArr[j10] = i14;
                        this.f57676i++;
                        this.f57675h++;
                        if (i11 > this.f57672e) {
                            this.f57672e = i11;
                        }
                        return i13;
                    }
                    g(1);
                } else {
                    if (Intrinsics.areEqual(this.f57668a[i12 - 1], obj)) {
                        return -i12;
                    }
                    i11++;
                    if (i11 > i10) {
                        k(this.f57671d.length * 2);
                        break;
                    }
                    j10 = j10 == 0 ? this.f57671d.length - 1 : j10 - 1;
                }
            }
        }
    }

    public final C5222f b() {
        c();
        this.m = true;
        if (this.f57676i > 0) {
            return this;
        }
        C5222f c5222f = n;
        Intrinsics.b(c5222f, "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.builders.MapBuilder, V of kotlin.collections.builders.MapBuilder>");
        return c5222f;
    }

    public final void c() {
        if (this.m) {
            throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.Map
    public final void clear() {
        c();
        int i10 = this.f57673f - 1;
        if (i10 >= 0) {
            int i11 = 0;
            while (true) {
                int[] iArr = this.f57670c;
                int i12 = iArr[i11];
                if (i12 >= 0) {
                    this.f57671d[i12] = 0;
                    iArr[i11] = -1;
                }
                if (i11 == i10) {
                    break;
                } else {
                    i11++;
                }
            }
        }
        A0.P(0, this.f57673f, this.f57668a);
        Object[] objArr = this.f57669b;
        if (objArr != null) {
            A0.P(0, this.f57673f, objArr);
        }
        this.f57676i = 0;
        this.f57673f = 0;
        this.f57675h++;
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return h(obj) >= 0;
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        return i(obj) >= 0;
    }

    public final void d(boolean z5) {
        int i10;
        Object[] objArr = this.f57669b;
        int i11 = 0;
        int i12 = 0;
        while (true) {
            i10 = this.f57673f;
            if (i11 >= i10) {
                break;
            }
            int[] iArr = this.f57670c;
            int i13 = iArr[i11];
            if (i13 >= 0) {
                Object[] objArr2 = this.f57668a;
                objArr2[i12] = objArr2[i11];
                if (objArr != null) {
                    objArr[i12] = objArr[i11];
                }
                if (z5) {
                    iArr[i12] = i13;
                    this.f57671d[i13] = i12 + 1;
                }
                i12++;
            }
            i11++;
        }
        A0.P(i12, i10, this.f57668a);
        if (objArr != null) {
            A0.P(i12, this.f57673f, objArr);
        }
        this.f57673f = i12;
    }

    public final boolean e(Collection m) {
        Intrinsics.d(m, "m");
        for (Object obj : m) {
            if (obj != null) {
                try {
                    if (!f((Map.Entry) obj)) {
                    }
                } catch (ClassCastException unused) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // java.util.Map
    public final Set entrySet() {
        C5223g c5223g = this.f57679l;
        if (c5223g != null) {
            return c5223g;
        }
        C5223g c5223g2 = new C5223g(this, 0);
        this.f57679l = c5223g2;
        return c5223g2;
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Map)) {
            return false;
        }
        Map map = (Map) obj;
        return this.f57676i == map.size() && e(map.entrySet());
    }

    public final boolean f(Map.Entry entry) {
        Intrinsics.d(entry, "entry");
        int h6 = h(entry.getKey());
        if (h6 < 0) {
            return false;
        }
        Object[] objArr = this.f57669b;
        Intrinsics.checkNotNull(objArr);
        return Intrinsics.areEqual(objArr[h6], entry.getValue());
    }

    public final void g(int i10) {
        Object[] objArr;
        Object[] objArr2 = this.f57668a;
        int length = objArr2.length;
        int i11 = this.f57673f;
        int i12 = length - i11;
        int i13 = i11 - this.f57676i;
        if (i12 < i10 && i12 + i13 >= i10 && i13 >= objArr2.length / 4) {
            d(true);
            return;
        }
        int i14 = i11 + i10;
        if (i14 < 0) {
            throw new OutOfMemoryError();
        }
        if (i14 > objArr2.length) {
            int length2 = objArr2.length;
            int i15 = length2 + (length2 >> 1);
            if (i15 - i14 < 0) {
                i15 = i14;
            }
            if (i15 - 2147483639 > 0) {
                i15 = i14 > 2147483639 ? Integer.MAX_VALUE : 2147483639;
            }
            Object[] copyOf = Arrays.copyOf(objArr2, i15);
            Intrinsics.c(copyOf, "copyOf(...)");
            this.f57668a = copyOf;
            Object[] objArr3 = this.f57669b;
            if (objArr3 != null) {
                objArr = Arrays.copyOf(objArr3, i15);
                Intrinsics.c(objArr, "copyOf(...)");
            } else {
                objArr = null;
            }
            this.f57669b = objArr;
            int[] copyOf2 = Arrays.copyOf(this.f57670c, i15);
            Intrinsics.c(copyOf2, "copyOf(...)");
            this.f57670c = copyOf2;
            int highestOneBit = Integer.highestOneBit((i15 >= 1 ? i15 : 1) * 3);
            if (highestOneBit > this.f57671d.length) {
                k(highestOneBit);
            }
        }
    }

    @Override // java.util.Map
    public final Object get(Object obj) {
        int h6 = h(obj);
        if (h6 < 0) {
            return null;
        }
        Object[] objArr = this.f57669b;
        Intrinsics.checkNotNull(objArr);
        return objArr[h6];
    }

    public final int h(Object obj) {
        int j10 = j(obj);
        int i10 = this.f57672e;
        while (true) {
            int i11 = this.f57671d[j10];
            if (i11 == 0) {
                return -1;
            }
            if (i11 > 0) {
                int i12 = i11 - 1;
                if (Intrinsics.areEqual(this.f57668a[i12], obj)) {
                    return i12;
                }
            }
            i10--;
            if (i10 < 0) {
                return -1;
            }
            j10 = j10 == 0 ? this.f57671d.length - 1 : j10 - 1;
        }
    }

    @Override // java.util.Map
    public final int hashCode() {
        int i10 = 0;
        C5219c c5219c = new C5219c(this, 0);
        while (c5219c.hasNext()) {
            i10 += c5219c.e();
        }
        return i10;
    }

    public final int i(Object obj) {
        int i10 = this.f57673f;
        while (true) {
            i10--;
            if (i10 < 0) {
                return -1;
            }
            if (this.f57670c[i10] >= 0) {
                Object[] objArr = this.f57669b;
                Intrinsics.checkNotNull(objArr);
                if (Intrinsics.areEqual(objArr[i10], obj)) {
                    return i10;
                }
            }
        }
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return this.f57676i == 0;
    }

    public final int j(Object obj) {
        return ((obj != null ? obj.hashCode() : 0) * (-1640531527)) >>> this.f57674g;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0032, code lost:
    
        r3[r0] = r6;
        r5.f57670c[r2] = r0;
        r2 = r6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void k(int r6) {
        /*
            r5 = this;
            int r0 = r5.f57675h
            int r0 = r0 + 1
            r5.f57675h = r0
            int r0 = r5.f57673f
            int r1 = r5.f57676i
            r2 = 0
            if (r0 <= r1) goto L10
            r5.d(r2)
        L10:
            int[] r0 = new int[r6]
            r5.f57671d = r0
            int r6 = java.lang.Integer.numberOfLeadingZeros(r6)
            int r6 = r6 + 1
            r5.f57674g = r6
        L1c:
            int r6 = r5.f57673f
            if (r2 >= r6) goto L50
            int r6 = r2 + 1
            java.lang.Object[] r0 = r5.f57668a
            r0 = r0[r2]
            int r0 = r5.j(r0)
            int r1 = r5.f57672e
        L2c:
            int[] r3 = r5.f57671d
            r4 = r3[r0]
            if (r4 != 0) goto L3a
            r3[r0] = r6
            int[] r1 = r5.f57670c
            r1[r2] = r0
            r2 = r6
            goto L1c
        L3a:
            int r1 = r1 + (-1)
            if (r1 < 0) goto L48
            int r4 = r0 + (-1)
            if (r0 != 0) goto L46
            int r0 = r3.length
            int r0 = r0 + (-1)
            goto L2c
        L46:
            r0 = r4
            goto L2c
        L48:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "This cannot happen with fixed magic multiplier and grow-only hash array. Have object hashCodes changed?"
            r6.<init>(r0)
            throw r6
        L50:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: xj.C5222f.k(int):void");
    }

    @Override // java.util.Map
    public final Set keySet() {
        C5223g c5223g = this.f57677j;
        if (c5223g != null) {
            return c5223g;
        }
        C5223g c5223g2 = new C5223g(this, 1);
        this.f57677j = c5223g2;
        return c5223g2;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0068 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:25:? A[LOOP:0: B:8:0x0024->B:25:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void l(int r12) {
        /*
            r11 = this;
            java.lang.Object[] r0 = r11.f57668a
            java.lang.String r1 = "<this>"
            kotlin.jvm.internal.Intrinsics.d(r0, r1)
            r1 = 0
            r0[r12] = r1
            java.lang.Object[] r0 = r11.f57669b
            if (r0 == 0) goto L10
            r0[r12] = r1
        L10:
            int[] r0 = r11.f57670c
            r0 = r0[r12]
            int r1 = r11.f57672e
            int r1 = r1 * 2
            int[] r2 = r11.f57671d
            int r2 = r2.length
            int r2 = r2 / 2
            if (r1 <= r2) goto L20
            r1 = r2
        L20:
            r2 = 0
            r3 = r1
            r4 = r2
            r1 = r0
        L24:
            int r5 = r0 + (-1)
            if (r0 != 0) goto L2e
            int[] r0 = r11.f57671d
            int r0 = r0.length
            int r0 = r0 + (-1)
            goto L2f
        L2e:
            r0 = r5
        L2f:
            int r4 = r4 + 1
            int r5 = r11.f57672e
            r6 = -1
            if (r4 <= r5) goto L3b
            int[] r0 = r11.f57671d
            r0[r1] = r2
            goto L6c
        L3b:
            int[] r5 = r11.f57671d
            r7 = r5[r0]
            if (r7 != 0) goto L44
            r5[r1] = r2
            goto L6c
        L44:
            if (r7 >= 0) goto L4b
            r5[r1] = r6
        L48:
            r1 = r0
            r4 = r2
            goto L65
        L4b:
            java.lang.Object[] r5 = r11.f57668a
            int r8 = r7 + (-1)
            r5 = r5[r8]
            int r5 = r11.j(r5)
            int r5 = r5 - r0
            int[] r9 = r11.f57671d
            int r10 = r9.length
            int r10 = r10 + (-1)
            r5 = r5 & r10
            if (r5 < r4) goto L65
            r9[r1] = r7
            int[] r4 = r11.f57670c
            r4[r8] = r1
            goto L48
        L65:
            int r3 = r3 + r6
            if (r3 >= 0) goto L24
            int[] r0 = r11.f57671d
            r0[r1] = r6
        L6c:
            int[] r0 = r11.f57670c
            r0[r12] = r6
            int r12 = r11.f57676i
            int r12 = r12 + r6
            r11.f57676i = r12
            int r12 = r11.f57675h
            int r12 = r12 + 1
            r11.f57675h = r12
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: xj.C5222f.l(int):void");
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        c();
        int a2 = a(obj);
        Object[] objArr = this.f57669b;
        if (objArr == null) {
            int length = this.f57668a.length;
            if (length < 0) {
                throw new IllegalArgumentException("capacity must be non-negative.");
            }
            objArr = new Object[length];
            this.f57669b = objArr;
        }
        if (a2 >= 0) {
            objArr[a2] = obj2;
            return null;
        }
        int i10 = (-a2) - 1;
        Object obj3 = objArr[i10];
        objArr[i10] = obj2;
        return obj3;
    }

    @Override // java.util.Map
    public final void putAll(Map from) {
        Intrinsics.d(from, "from");
        c();
        Set<Map.Entry> entrySet = from.entrySet();
        if (entrySet.isEmpty()) {
            return;
        }
        g(entrySet.size());
        for (Map.Entry entry : entrySet) {
            int a2 = a(entry.getKey());
            Object[] objArr = this.f57669b;
            if (objArr == null) {
                int length = this.f57668a.length;
                if (length < 0) {
                    throw new IllegalArgumentException("capacity must be non-negative.");
                }
                objArr = new Object[length];
                this.f57669b = objArr;
            }
            if (a2 >= 0) {
                objArr[a2] = entry.getValue();
            } else {
                int i10 = (-a2) - 1;
                if (!Intrinsics.areEqual(entry.getValue(), objArr[i10])) {
                    objArr[i10] = entry.getValue();
                }
            }
        }
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        c();
        int h6 = h(obj);
        if (h6 < 0) {
            return null;
        }
        Object[] objArr = this.f57669b;
        Intrinsics.checkNotNull(objArr);
        Object obj2 = objArr[h6];
        l(h6);
        return obj2;
    }

    @Override // java.util.Map
    public final int size() {
        return this.f57676i;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder((this.f57676i * 3) + 2);
        sb2.append("{");
        int i10 = 0;
        C5219c c5219c = new C5219c(this, 0);
        while (c5219c.hasNext()) {
            if (i10 > 0) {
                sb2.append(", ");
            }
            c5219c.d(sb2);
            i10++;
        }
        sb2.append("}");
        String sb3 = sb2.toString();
        Intrinsics.c(sb3, "toString(...)");
        return sb3;
    }

    @Override // java.util.Map
    public final Collection values() {
        C4186g c4186g = this.f57678k;
        if (c4186g != null) {
            return c4186g;
        }
        C4186g c4186g2 = new C4186g(1, this);
        this.f57678k = c4186g2;
        return c4186g2;
    }

    public C5222f(int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException("capacity must be non-negative.");
        }
        Object[] objArr = new Object[i10];
        int[] iArr = new int[i10];
        int highestOneBit = Integer.highestOneBit((i10 < 1 ? 1 : i10) * 3);
        this.f57668a = objArr;
        this.f57669b = null;
        this.f57670c = iArr;
        this.f57671d = new int[highestOneBit];
        this.f57672e = 2;
        this.f57673f = 0;
        this.f57674g = Integer.numberOfLeadingZeros(highestOneBit) + 1;
    }
}
