package com.google.android.recaptcha.internal;

import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* renamed from: com.google.android.recaptcha.internal.e5, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2415e5 extends AbstractMap implements Serializable {

    /* renamed from: j, reason: collision with root package name */
    public static final Object f32284j = new Object();

    /* renamed from: a, reason: collision with root package name */
    public transient Object f32285a;

    /* renamed from: b, reason: collision with root package name */
    public transient int[] f32286b;

    /* renamed from: c, reason: collision with root package name */
    public transient Object[] f32287c;

    /* renamed from: d, reason: collision with root package name */
    public transient Object[] f32288d;

    /* renamed from: e, reason: collision with root package name */
    public transient int f32289e = Math.min(Math.max(3, 1), 1073741823);

    /* renamed from: f, reason: collision with root package name */
    public transient int f32290f;

    /* renamed from: g, reason: collision with root package name */
    public transient C2379a5 f32291g;

    /* renamed from: h, reason: collision with root package name */
    public transient C2379a5 f32292h;

    /* renamed from: i, reason: collision with root package name */
    public transient C2406d5 f32293i;

    public final Object[] a() {
        Object[] objArr = this.f32287c;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    public final Object[] b() {
        Object[] objArr = this.f32288d;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    public final boolean c() {
        return this.f32285a == null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        if (c()) {
            return;
        }
        this.f32289e += 32;
        Map d7 = d();
        if (d7 != null) {
            this.f32289e = Math.min(Math.max(size(), 3), 1073741823);
            d7.clear();
            this.f32285a = null;
            this.f32290f = 0;
            return;
        }
        Arrays.fill(a(), 0, this.f32290f, (Object) null);
        Arrays.fill(b(), 0, this.f32290f, (Object) null);
        Object obj = this.f32285a;
        Objects.requireNonNull(obj);
        if (obj instanceof byte[]) {
            Arrays.fill((byte[]) obj, (byte) 0);
        } else if (obj instanceof short[]) {
            Arrays.fill((short[]) obj, (short) 0);
        } else {
            Arrays.fill((int[]) obj, 0);
        }
        Arrays.fill(j(), 0, this.f32290f, 0);
        this.f32290f = 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Map d7 = d();
        return d7 != null ? d7.containsKey(obj) : h(obj) != -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsValue(Object obj) {
        Map d7 = d();
        if (d7 != null) {
            return d7.containsValue(obj);
        }
        for (int i10 = 0; i10 < this.f32290f; i10++) {
            if (Objects.equals(obj, b()[i10])) {
                return true;
            }
        }
        return false;
    }

    public final Map d() {
        Object obj = this.f32285a;
        if (obj instanceof Map) {
            return (Map) obj;
        }
        return null;
    }

    public final void e(int i10, int i11) {
        Object obj = this.f32285a;
        Objects.requireNonNull(obj);
        int[] j10 = j();
        Object[] a2 = a();
        Object[] b7 = b();
        int size = size();
        int i12 = size - 1;
        if (i10 >= i12) {
            a2[i10] = null;
            b7[i10] = null;
            j10[i10] = 0;
            return;
        }
        int i13 = i10 + 1;
        Object obj2 = a2[i12];
        a2[i10] = obj2;
        b7[i10] = b7[i12];
        a2[i12] = null;
        b7[i12] = null;
        j10[i10] = j10[i12];
        j10[i12] = 0;
        int j11 = M6.j(obj2) & i11;
        int n = AbstractC2550t6.n(j11, obj);
        if (n == size) {
            AbstractC2550t6.u(j11, i13, obj);
            return;
        }
        while (true) {
            int i14 = n - 1;
            int i15 = j10[i14];
            int i16 = i15 & i11;
            if (i16 == size) {
                j10[i14] = (i15 & (~i11)) | (i11 & i13);
                return;
            }
            n = i16;
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        C2379a5 c2379a5 = this.f32292h;
        if (c2379a5 != null) {
            return c2379a5;
        }
        C2379a5 c2379a52 = new C2379a5(this, 0);
        this.f32292h = c2379a52;
        return c2379a52;
    }

    public final int f() {
        return (1 << (this.f32289e & 31)) - 1;
    }

    public final int g(int i10, int i11, int i12, int i13) {
        int i14 = i11 - 1;
        Object d7 = AbstractC2550t6.d(i11);
        if (i13 != 0) {
            AbstractC2550t6.u(i12 & i14, i13 + 1, d7);
        }
        Object obj = this.f32285a;
        Objects.requireNonNull(obj);
        int[] j10 = j();
        for (int i15 = 0; i15 <= i10; i15++) {
            int n = AbstractC2550t6.n(i15, obj);
            while (n != 0) {
                int i16 = n - 1;
                int i17 = j10[i16];
                int i18 = ((~i10) & i17) | i15;
                int i19 = i18 & i14;
                int n3 = AbstractC2550t6.n(i19, d7);
                AbstractC2550t6.u(i19, n, d7);
                j10[i16] = ((~i14) & i18) | (n3 & i14);
                n = i17 & i10;
            }
        }
        this.f32285a = d7;
        this.f32289e = ((32 - Integer.numberOfLeadingZeros(i14)) & 31) | (this.f32289e & (-32));
        return i14;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Map d7 = d();
        if (d7 != null) {
            return d7.get(obj);
        }
        int h6 = h(obj);
        if (h6 == -1) {
            return null;
        }
        return b()[h6];
    }

    public final int h(Object obj) {
        if (c()) {
            return -1;
        }
        int j10 = M6.j(obj);
        int f6 = f();
        Object obj2 = this.f32285a;
        Objects.requireNonNull(obj2);
        int n = AbstractC2550t6.n(j10 & f6, obj2);
        if (n != 0) {
            int i10 = ~f6;
            int i11 = j10 & i10;
            do {
                int i12 = n - 1;
                int i13 = j()[i12];
                if ((i13 & i10) == i11 && Objects.equals(obj, a()[i12])) {
                    return i12;
                }
                n = i13 & f6;
            } while (n != 0);
        }
        return -1;
    }

    public final Object i(Object obj) {
        if (!c()) {
            int f6 = f();
            Object obj2 = this.f32285a;
            Objects.requireNonNull(obj2);
            int z5 = AbstractC2550t6.z(obj, null, f6, obj2, j(), a(), null);
            if (z5 != -1) {
                Object obj3 = b()[z5];
                e(z5, f6);
                this.f32290f--;
                this.f32289e += 32;
                return obj3;
            }
        }
        return f32284j;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean isEmpty() {
        return size() == 0;
    }

    public final int[] j() {
        int[] iArr = this.f32286b;
        Objects.requireNonNull(iArr);
        return iArr;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        C2379a5 c2379a5 = this.f32291g;
        if (c2379a5 != null) {
            return c2379a5;
        }
        C2379a5 c2379a52 = new C2379a5(this, 1);
        this.f32291g = c2379a52;
        return c2379a52;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        int i10;
        int i11 = 32;
        if (c()) {
            M6.r("Arrays already allocated", c());
            int i12 = this.f32289e;
            int max = Math.max(i12 + 1, 2);
            int highestOneBit = Integer.highestOneBit(max);
            if (max > highestOneBit && (highestOneBit = highestOneBit + highestOneBit) <= 0) {
                highestOneBit = 1073741824;
            }
            int max2 = Math.max(4, highestOneBit);
            this.f32285a = AbstractC2550t6.d(max2);
            this.f32289e = ((32 - Integer.numberOfLeadingZeros(max2 - 1)) & 31) | (this.f32289e & (-32));
            this.f32286b = new int[i12];
            this.f32287c = new Object[i12];
            this.f32288d = new Object[i12];
        }
        Map d7 = d();
        if (d7 != null) {
            return d7.put(obj, obj2);
        }
        int[] j10 = j();
        Object[] a2 = a();
        Object[] b7 = b();
        int i13 = this.f32290f;
        int i14 = i13 + 1;
        int j11 = M6.j(obj);
        int f6 = f();
        int i15 = j11 & f6;
        Object obj3 = this.f32285a;
        Objects.requireNonNull(obj3);
        int n = AbstractC2550t6.n(i15, obj3);
        if (n == 0) {
            if (i14 > f6) {
                f6 = g(f6, (f6 + 1) * (f6 < 32 ? 4 : 2), j11, i13);
            } else {
                Object obj4 = this.f32285a;
                Objects.requireNonNull(obj4);
                AbstractC2550t6.u(i15, i14, obj4);
            }
            i10 = 1;
        } else {
            int i16 = ~f6;
            int i17 = j11 & i16;
            int i18 = 0;
            while (true) {
                int i19 = n - 1;
                int i20 = j10[i19];
                i10 = 1;
                int i21 = i20 & i16;
                int i22 = i11;
                if (i21 == i17 && Objects.equals(obj, a2[i19])) {
                    Object obj5 = b7[i19];
                    b7[i19] = obj2;
                    return obj5;
                }
                int i23 = i20 & f6;
                int i24 = i18 + 1;
                if (i23 != 0) {
                    i18 = i24;
                    n = i23;
                    i11 = i22;
                } else {
                    if (i24 >= 9) {
                        LinkedHashMap linkedHashMap = new LinkedHashMap(f() + 1, 1.0f);
                        int i25 = isEmpty() ? -1 : 0;
                        while (i25 >= 0) {
                            linkedHashMap.put(a()[i25], b()[i25]);
                            int i26 = i25 + 1;
                            i25 = i26 < this.f32290f ? i26 : -1;
                        }
                        this.f32285a = linkedHashMap;
                        this.f32286b = null;
                        this.f32287c = null;
                        this.f32288d = null;
                        this.f32289e += 32;
                        return linkedHashMap.put(obj, obj2);
                    }
                    if (i14 > f6) {
                        f6 = g(f6, (f6 + 1) * (f6 < i22 ? 4 : 2), j11, i13);
                    } else {
                        j10[i19] = (i14 & f6) | i21;
                    }
                }
            }
        }
        int length = j().length;
        if (i14 > length) {
            int i27 = i10;
            int min = Math.min(1073741823, (Math.max(i27, length >>> 1) + length) | i27);
            if (min != length) {
                this.f32286b = Arrays.copyOf(j(), min);
                this.f32287c = Arrays.copyOf(a(), min);
                this.f32288d = Arrays.copyOf(b(), min);
            }
        }
        j()[i13] = (~f6) & j11;
        a()[i13] = obj;
        b()[i13] = obj2;
        this.f32290f = i14;
        this.f32289e += 32;
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        Map d7 = d();
        if (d7 != null) {
            return d7.remove(obj);
        }
        Object i10 = i(obj);
        if (i10 == f32284j) {
            return null;
        }
        return i10;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        Map d7 = d();
        return d7 != null ? d7.size() : this.f32290f;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection values() {
        C2406d5 c2406d5 = this.f32293i;
        if (c2406d5 != null) {
            return c2406d5;
        }
        C2406d5 c2406d52 = new C2406d5(0, this);
        this.f32293i = c2406d52;
        return c2406d52;
    }
}
