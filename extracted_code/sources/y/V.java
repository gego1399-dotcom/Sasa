package y;

import java.util.Arrays;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import z.AbstractC5362a;

/* loaded from: classes3.dex */
public final class V implements Cloneable {

    /* renamed from: a, reason: collision with root package name */
    public /* synthetic */ boolean f57903a;

    /* renamed from: b, reason: collision with root package name */
    public /* synthetic */ int[] f57904b;

    /* renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object[] f57905c;

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ int f57906d;

    public V(int i10) {
        int i11;
        int i12 = 4;
        while (true) {
            i11 = 40;
            if (i12 >= 32) {
                break;
            }
            int i13 = (1 << i12) - 12;
            if (40 <= i13) {
                i11 = i13;
                break;
            }
            i12++;
        }
        int i14 = i11 / 4;
        this.f57904b = new int[i14];
        this.f57905c = new Object[i14];
    }

    public final void a(int i10, Object obj) {
        int i11 = this.f57906d;
        if (i11 != 0 && i10 <= this.f57904b[i11 - 1]) {
            e(i10, obj);
            return;
        }
        if (this.f57903a && i11 >= this.f57904b.length) {
            AbstractC5277u.a(this);
        }
        int i12 = this.f57906d;
        if (i12 >= this.f57904b.length) {
            int i13 = (i12 + 1) * 4;
            int i14 = 4;
            while (true) {
                if (i14 >= 32) {
                    break;
                }
                int i15 = (1 << i14) - 12;
                if (i13 <= i15) {
                    i13 = i15;
                    break;
                }
                i14++;
            }
            int i16 = i13 / 4;
            int[] copyOf = Arrays.copyOf(this.f57904b, i16);
            Intrinsics.c(copyOf, "copyOf(...)");
            this.f57904b = copyOf;
            Object[] copyOf2 = Arrays.copyOf(this.f57905c, i16);
            Intrinsics.c(copyOf2, "copyOf(...)");
            this.f57905c = copyOf2;
        }
        this.f57904b[i12] = i10;
        this.f57905c[i12] = obj;
        this.f57906d = i12 + 1;
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final V clone() {
        Object clone = super.clone();
        Intrinsics.b(clone, "null cannot be cast to non-null type androidx.collection.SparseArrayCompat<E of androidx.collection.SparseArrayCompat>");
        V v10 = (V) clone;
        v10.f57904b = (int[]) this.f57904b.clone();
        v10.f57905c = (Object[]) this.f57905c.clone();
        return v10;
    }

    public final Object c(int i10) {
        Object obj;
        int a2 = AbstractC5362a.a(this.f57906d, i10, this.f57904b);
        if (a2 < 0 || (obj = this.f57905c[a2]) == AbstractC5277u.f57951c) {
            return null;
        }
        return obj;
    }

    public final int d(int i10) {
        if (this.f57903a) {
            AbstractC5277u.a(this);
        }
        return this.f57904b[i10];
    }

    public final void e(int i10, Object obj) {
        int a2 = AbstractC5362a.a(this.f57906d, i10, this.f57904b);
        if (a2 >= 0) {
            this.f57905c[a2] = obj;
            return;
        }
        int i11 = ~a2;
        int i12 = this.f57906d;
        if (i11 < i12) {
            Object[] objArr = this.f57905c;
            if (objArr[i11] == AbstractC5277u.f57951c) {
                this.f57904b[i11] = i10;
                objArr[i11] = obj;
                return;
            }
        }
        if (this.f57903a && i12 >= this.f57904b.length) {
            AbstractC5277u.a(this);
            i11 = ~AbstractC5362a.a(this.f57906d, i10, this.f57904b);
        }
        int i13 = this.f57906d;
        if (i13 >= this.f57904b.length) {
            int i14 = (i13 + 1) * 4;
            int i15 = 4;
            while (true) {
                if (i15 >= 32) {
                    break;
                }
                int i16 = (1 << i15) - 12;
                if (i14 <= i16) {
                    i14 = i16;
                    break;
                }
                i15++;
            }
            int i17 = i14 / 4;
            int[] copyOf = Arrays.copyOf(this.f57904b, i17);
            Intrinsics.c(copyOf, "copyOf(...)");
            this.f57904b = copyOf;
            Object[] copyOf2 = Arrays.copyOf(this.f57905c, i17);
            Intrinsics.c(copyOf2, "copyOf(...)");
            this.f57905c = copyOf2;
        }
        int i18 = this.f57906d;
        if (i18 - i11 != 0) {
            int[] iArr = this.f57904b;
            int i19 = i11 + 1;
            ArraysKt.v(i19, i11, iArr, iArr, i18);
            Object[] objArr2 = this.f57905c;
            ArraysKt.u(i19, i11, this.f57906d, objArr2, objArr2);
        }
        this.f57904b[i11] = i10;
        this.f57905c[i11] = obj;
        this.f57906d++;
    }

    public final int f() {
        if (this.f57903a) {
            AbstractC5277u.a(this);
        }
        return this.f57906d;
    }

    public final Object g(int i10) {
        if (this.f57903a) {
            AbstractC5277u.a(this);
        }
        Object[] objArr = this.f57905c;
        if (i10 < objArr.length) {
            return objArr[i10];
        }
        throw new ArrayIndexOutOfBoundsException();
    }

    public final String toString() {
        if (f() <= 0) {
            return "{}";
        }
        StringBuilder sb2 = new StringBuilder(this.f57906d * 28);
        sb2.append('{');
        int i10 = this.f57906d;
        for (int i11 = 0; i11 < i10; i11++) {
            if (i11 > 0) {
                sb2.append(", ");
            }
            sb2.append(d(i11));
            sb2.append('=');
            Object g8 = g(i11);
            if (g8 != this) {
                sb2.append(g8);
            } else {
                sb2.append("(this Map)");
            }
        }
        sb2.append('}');
        String sb3 = sb2.toString();
        Intrinsics.c(sb3, "toString(...)");
        return sb3;
    }
}
