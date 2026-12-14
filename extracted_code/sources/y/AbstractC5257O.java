package y;

import kotlin.jvm.internal.Intrinsics;
import nk.C4449i;

/* renamed from: y.O, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC5257O {

    /* renamed from: a, reason: collision with root package name */
    public Object[] f57893a;

    /* renamed from: b, reason: collision with root package name */
    public int f57894b;

    public final Object a() {
        if (!d()) {
            return this.f57893a[0];
        }
        pj.c.i("ObjectList is empty.");
        throw null;
    }

    public final Object b(int i10) {
        if (i10 >= 0 && i10 < this.f57894b) {
            return this.f57893a[i10];
        }
        f(i10);
        throw null;
    }

    public final int c(Object obj) {
        int i10 = 0;
        if (obj == null) {
            Object[] objArr = this.f57893a;
            int i11 = this.f57894b;
            while (i10 < i11) {
                if (objArr[i10] == null) {
                    return i10;
                }
                i10++;
            }
            return -1;
        }
        Object[] objArr2 = this.f57893a;
        int i12 = this.f57894b;
        while (i10 < i12) {
            if (obj.equals(objArr2[i10])) {
                return i10;
            }
            i10++;
        }
        return -1;
    }

    public final boolean d() {
        return this.f57894b == 0;
    }

    public final boolean e() {
        return this.f57894b != 0;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof AbstractC5257O) {
            AbstractC5257O abstractC5257O = (AbstractC5257O) obj;
            int i10 = abstractC5257O.f57894b;
            int i11 = this.f57894b;
            if (i10 == i11) {
                Object[] objArr = this.f57893a;
                Object[] objArr2 = abstractC5257O.f57893a;
                Qj.g U12 = androidx.room.I.U1(0, i11);
                int i12 = U12.f12957a;
                int i13 = U12.f12958b;
                if (i12 > i13) {
                    return true;
                }
                while (Intrinsics.areEqual(objArr[i12], objArr2[i12])) {
                    if (i12 == i13) {
                        return true;
                    }
                    i12++;
                }
                return false;
            }
        }
        return false;
    }

    public final void f(int i10) {
        StringBuilder l10 = j0.f.l(i10, "Index ", " must be in 0..");
        l10.append(this.f57894b - 1);
        pj.c.h(l10.toString());
        throw null;
    }

    public final int hashCode() {
        Object[] objArr = this.f57893a;
        int i10 = this.f57894b;
        int i11 = 0;
        for (int i12 = 0; i12 < i10; i12++) {
            Object obj = objArr[i12];
            i11 += (obj != null ? obj.hashCode() : 0) * 31;
        }
        return i11;
    }

    public final String toString() {
        C4449i c4449i = new C4449i(11, this);
        StringBuilder sb2 = new StringBuilder("[");
        Object[] objArr = this.f57893a;
        int i10 = this.f57894b;
        int i11 = 0;
        while (true) {
            if (i11 >= i10) {
                sb2.append((CharSequence) "]");
                break;
            }
            Object obj = objArr[i11];
            if (i11 == -1) {
                sb2.append((CharSequence) "...");
                break;
            }
            if (i11 != 0) {
                sb2.append((CharSequence) ", ");
            }
            sb2.append((CharSequence) c4449i.invoke(obj));
            i11++;
        }
        String sb3 = sb2.toString();
        Intrinsics.c(sb3, "toString(...)");
        return sb3;
    }
}
