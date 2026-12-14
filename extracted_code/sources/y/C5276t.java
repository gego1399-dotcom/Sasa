package y;

import java.util.Arrays;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import z.AbstractC5362a;

/* renamed from: y.t, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C5276t implements Cloneable {

    /* renamed from: a, reason: collision with root package name */
    public /* synthetic */ boolean f57945a;

    /* renamed from: b, reason: collision with root package name */
    public /* synthetic */ long[] f57946b;

    /* renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object[] f57947c;

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ int f57948d;

    public C5276t(int i10) {
        if (i10 == 0) {
            this.f57946b = AbstractC5362a.f58652b;
            this.f57947c = AbstractC5362a.f58653c;
            return;
        }
        int i11 = i10 * 8;
        int i12 = 4;
        while (true) {
            if (i12 >= 32) {
                break;
            }
            int i13 = (1 << i12) - 12;
            if (i11 <= i13) {
                i11 = i13;
                break;
            }
            i12++;
        }
        int i14 = i11 / 8;
        this.f57946b = new long[i14];
        this.f57947c = new Object[i14];
    }

    public final void a() {
        int i10 = this.f57948d;
        Object[] objArr = this.f57947c;
        for (int i11 = 0; i11 < i10; i11++) {
            objArr[i11] = null;
        }
        this.f57948d = 0;
        this.f57945a = false;
    }

    public final Object b(long j10) {
        Object obj;
        int b7 = AbstractC5362a.b(this.f57946b, this.f57948d, j10);
        if (b7 < 0 || (obj = this.f57947c[b7]) == AbstractC5277u.f57949a) {
            return null;
        }
        return obj;
    }

    public final int c(long j10) {
        if (this.f57945a) {
            int i10 = this.f57948d;
            long[] jArr = this.f57946b;
            Object[] objArr = this.f57947c;
            int i11 = 0;
            for (int i12 = 0; i12 < i10; i12++) {
                Object obj = objArr[i12];
                if (obj != AbstractC5277u.f57949a) {
                    if (i12 != i11) {
                        jArr[i11] = jArr[i12];
                        objArr[i11] = obj;
                        objArr[i12] = null;
                    }
                    i11++;
                }
            }
            this.f57945a = false;
            this.f57948d = i11;
        }
        return AbstractC5362a.b(this.f57946b, this.f57948d, j10);
    }

    public final Object clone() {
        Object clone = super.clone();
        Intrinsics.b(clone, "null cannot be cast to non-null type androidx.collection.LongSparseArray<E of androidx.collection.LongSparseArray>");
        C5276t c5276t = (C5276t) clone;
        c5276t.f57946b = (long[]) this.f57946b.clone();
        c5276t.f57947c = (Object[]) this.f57947c.clone();
        return c5276t;
    }

    public final long d(int i10) {
        int i11;
        if (i10 < 0 || i10 >= (i11 = this.f57948d)) {
            pj.c.f("Expected index to be within 0..size()-1, but was " + i10);
            throw null;
        }
        if (this.f57945a) {
            long[] jArr = this.f57946b;
            Object[] objArr = this.f57947c;
            int i12 = 0;
            for (int i13 = 0; i13 < i11; i13++) {
                Object obj = objArr[i13];
                if (obj != AbstractC5277u.f57949a) {
                    if (i13 != i12) {
                        jArr[i12] = jArr[i13];
                        objArr[i12] = obj;
                        objArr[i13] = null;
                    }
                    i12++;
                }
            }
            this.f57945a = false;
            this.f57948d = i12;
        }
        return this.f57946b[i10];
    }

    public final void e(long j10, Object obj) {
        Object obj2 = AbstractC5277u.f57949a;
        int b7 = AbstractC5362a.b(this.f57946b, this.f57948d, j10);
        if (b7 >= 0) {
            this.f57947c[b7] = obj;
            return;
        }
        int i10 = ~b7;
        int i11 = this.f57948d;
        if (i10 < i11) {
            Object[] objArr = this.f57947c;
            if (objArr[i10] == obj2) {
                this.f57946b[i10] = j10;
                objArr[i10] = obj;
                return;
            }
        }
        if (this.f57945a) {
            long[] jArr = this.f57946b;
            if (i11 >= jArr.length) {
                Object[] objArr2 = this.f57947c;
                int i12 = 0;
                for (int i13 = 0; i13 < i11; i13++) {
                    Object obj3 = objArr2[i13];
                    if (obj3 != obj2) {
                        if (i13 != i12) {
                            jArr[i12] = jArr[i13];
                            objArr2[i12] = obj3;
                            objArr2[i13] = null;
                        }
                        i12++;
                    }
                }
                this.f57945a = false;
                this.f57948d = i12;
                i10 = ~AbstractC5362a.b(this.f57946b, i12, j10);
            }
        }
        int i14 = this.f57948d;
        if (i14 >= this.f57946b.length) {
            int i15 = (i14 + 1) * 8;
            int i16 = 4;
            while (true) {
                if (i16 >= 32) {
                    break;
                }
                int i17 = (1 << i16) - 12;
                if (i15 <= i17) {
                    i15 = i17;
                    break;
                }
                i16++;
            }
            int i18 = i15 / 8;
            long[] copyOf = Arrays.copyOf(this.f57946b, i18);
            Intrinsics.c(copyOf, "copyOf(...)");
            this.f57946b = copyOf;
            Object[] copyOf2 = Arrays.copyOf(this.f57947c, i18);
            Intrinsics.c(copyOf2, "copyOf(...)");
            this.f57947c = copyOf2;
        }
        int i19 = this.f57948d;
        if (i19 - i10 != 0) {
            long[] jArr2 = this.f57946b;
            int i20 = i10 + 1;
            ArraysKt.x(jArr2, jArr2, i20, i10, i19);
            Object[] objArr3 = this.f57947c;
            ArraysKt.u(i20, i10, this.f57948d, objArr3, objArr3);
        }
        this.f57946b[i10] = j10;
        this.f57947c[i10] = obj;
        this.f57948d++;
    }

    public final void f(long j10) {
        int b7 = AbstractC5362a.b(this.f57946b, this.f57948d, j10);
        if (b7 >= 0) {
            Object[] objArr = this.f57947c;
            Object obj = objArr[b7];
            Object obj2 = AbstractC5277u.f57949a;
            if (obj != obj2) {
                objArr[b7] = obj2;
                this.f57945a = true;
            }
        }
    }

    public final int g() {
        if (this.f57945a) {
            int i10 = this.f57948d;
            long[] jArr = this.f57946b;
            Object[] objArr = this.f57947c;
            int i11 = 0;
            for (int i12 = 0; i12 < i10; i12++) {
                Object obj = objArr[i12];
                if (obj != AbstractC5277u.f57949a) {
                    if (i12 != i11) {
                        jArr[i11] = jArr[i12];
                        objArr[i11] = obj;
                        objArr[i12] = null;
                    }
                    i11++;
                }
            }
            this.f57945a = false;
            this.f57948d = i11;
        }
        return this.f57948d;
    }

    public final Object h(int i10) {
        int i11;
        if (i10 < 0 || i10 >= (i11 = this.f57948d)) {
            pj.c.f("Expected index to be within 0..size()-1, but was " + i10);
            throw null;
        }
        if (this.f57945a) {
            long[] jArr = this.f57946b;
            Object[] objArr = this.f57947c;
            int i12 = 0;
            for (int i13 = 0; i13 < i11; i13++) {
                Object obj = objArr[i13];
                if (obj != AbstractC5277u.f57949a) {
                    if (i13 != i12) {
                        jArr[i12] = jArr[i13];
                        objArr[i12] = obj;
                        objArr[i13] = null;
                    }
                    i12++;
                }
            }
            this.f57945a = false;
            this.f57948d = i12;
        }
        return this.f57947c[i10];
    }

    public final String toString() {
        if (g() <= 0) {
            return "{}";
        }
        StringBuilder sb2 = new StringBuilder(this.f57948d * 28);
        sb2.append('{');
        int i10 = this.f57948d;
        for (int i11 = 0; i11 < i10; i11++) {
            if (i11 > 0) {
                sb2.append(", ");
            }
            sb2.append(d(i11));
            sb2.append('=');
            Object h6 = h(i11);
            if (h6 != sb2) {
                sb2.append(h6);
            } else {
                sb2.append("(this Map)");
            }
        }
        sb2.append('}');
        String sb3 = sb2.toString();
        Intrinsics.c(sb3, "toString(...)");
        return sb3;
    }

    public /* synthetic */ C5276t(Object obj) {
        this(10);
    }
}
