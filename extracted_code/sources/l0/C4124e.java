package l0;

import Ol.l;
import h0.AbstractC3491j0;
import java.util.Arrays;
import java.util.ListIterator;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: l0.e, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4124e extends AbstractC4122c {

    /* renamed from: a, reason: collision with root package name */
    public final Object[] f51163a;

    /* renamed from: b, reason: collision with root package name */
    public final Object[] f51164b;

    /* renamed from: c, reason: collision with root package name */
    public final int f51165c;

    /* renamed from: d, reason: collision with root package name */
    public final int f51166d;

    public C4124e(int i10, int i11, Object[] objArr, Object[] objArr2) {
        this.f51163a = objArr;
        this.f51164b = objArr2;
        this.f51165c = i10;
        this.f51166d = i11;
        if (!(f() > 32)) {
            AbstractC3491j0.a("Trie-based persistent vector should have at least 33 elements, got " + f());
        }
        int length = objArr2.length;
    }

    public static Object[] B(Object[] objArr, int i10, int i11, Vc.c cVar) {
        Object[] B10;
        int O6 = l.O(i11, i10);
        if (i10 == 5) {
            cVar.f17009a = objArr[O6];
            B10 = null;
        } else {
            Object obj = objArr[O6];
            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            B10 = B((Object[]) obj, i10 - 5, i11, cVar);
        }
        if (B10 == null && O6 == 0) {
            return null;
        }
        Object[] copyOf = Arrays.copyOf(objArr, 32);
        Intrinsics.c(copyOf, "copyOf(...)");
        copyOf[O6] = B10;
        return copyOf;
    }

    public static Object[] I(int i10, int i11, Object obj, Object[] objArr) {
        int O6 = l.O(i11, i10);
        Object[] copyOf = Arrays.copyOf(objArr, 32);
        Intrinsics.c(copyOf, "copyOf(...)");
        if (i10 == 0) {
            copyOf[O6] = obj;
            return copyOf;
        }
        Object obj2 = copyOf[O6];
        Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        copyOf[O6] = I(i10 - 5, i11, obj, (Object[]) obj2);
        return copyOf;
    }

    public static Object[] z(Object[] objArr, int i10, int i11, Object obj, Vc.c cVar) {
        Object[] copyOf;
        int O6 = l.O(i11, i10);
        if (i10 == 0) {
            if (O6 == 0) {
                copyOf = new Object[32];
            } else {
                copyOf = Arrays.copyOf(objArr, 32);
                Intrinsics.c(copyOf, "copyOf(...)");
            }
            ArraysKt.u(O6 + 1, O6, 31, objArr, copyOf);
            cVar.f17009a = objArr[31];
            copyOf[O6] = obj;
            return copyOf;
        }
        Object[] copyOf2 = Arrays.copyOf(objArr, 32);
        Intrinsics.c(copyOf2, "copyOf(...)");
        int i12 = i10 - 5;
        Object obj2 = objArr[O6];
        Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        copyOf2[O6] = z((Object[]) obj2, i12, i11, obj, cVar);
        while (true) {
            O6++;
            if (O6 >= 32 || copyOf2[O6] == null) {
                break;
            }
            Object obj3 = objArr[O6];
            Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            copyOf2[O6] = z((Object[]) obj3, i12, 0, cVar.f17009a, cVar);
        }
        return copyOf2;
    }

    public final C4124e A(int i10, Object obj, Object[] objArr) {
        int H4 = H();
        int i11 = this.f51165c;
        int i12 = i11 - H4;
        Object[] objArr2 = this.f51164b;
        Object[] copyOf = Arrays.copyOf(objArr2, 32);
        Intrinsics.c(copyOf, "copyOf(...)");
        if (i12 < 32) {
            ArraysKt.u(i10 + 1, i10, i12, objArr2, copyOf);
            copyOf[i10] = obj;
            return new C4124e(i11 + 1, this.f51166d, objArr, copyOf);
        }
        Object obj2 = objArr2[31];
        ArraysKt.u(i10 + 1, i10, i12 - 1, objArr2, copyOf);
        copyOf[i10] = obj;
        Object[] objArr3 = new Object[32];
        objArr3[0] = obj2;
        return D(objArr, copyOf, objArr3);
    }

    public final C4124e D(Object[] objArr, Object[] objArr2, Object[] objArr3) {
        int i10 = this.f51165c;
        int i11 = i10 >> 5;
        int i12 = this.f51166d;
        if (i11 <= (1 << i12)) {
            return new C4124e(i10 + 1, i12, E(i12, objArr, objArr2), objArr3);
        }
        Object[] objArr4 = new Object[32];
        objArr4[0] = objArr;
        int i13 = i12 + 5;
        return new C4124e(i10 + 1, i13, E(i13, objArr4, objArr2), objArr3);
    }

    public final Object[] E(int i10, Object[] objArr, Object[] objArr2) {
        Object[] objArr3;
        int O6 = l.O(f() - 1, i10);
        if (objArr != null) {
            objArr3 = Arrays.copyOf(objArr, 32);
            Intrinsics.c(objArr3, "copyOf(...)");
        } else {
            objArr3 = new Object[32];
        }
        if (i10 == 5) {
            objArr3[O6] = objArr2;
            return objArr3;
        }
        objArr3[O6] = E(i10 - 5, (Object[]) objArr3[O6], objArr2);
        return objArr3;
    }

    public final Object[] F(Object[] objArr, int i10, int i11, Vc.c cVar) {
        Object[] copyOf;
        int O6 = l.O(i11, i10);
        if (i10 == 0) {
            if (O6 == 0) {
                copyOf = new Object[32];
            } else {
                copyOf = Arrays.copyOf(objArr, 32);
                Intrinsics.c(copyOf, "copyOf(...)");
            }
            ArraysKt.u(O6, O6 + 1, 32, objArr, copyOf);
            copyOf[31] = cVar.f17009a;
            cVar.f17009a = objArr[O6];
            return copyOf;
        }
        int O10 = objArr[31] == null ? l.O(H() - 1, i10) : 31;
        Object[] copyOf2 = Arrays.copyOf(objArr, 32);
        Intrinsics.c(copyOf2, "copyOf(...)");
        int i12 = i10 - 5;
        int i13 = O6 + 1;
        if (i13 <= O10) {
            while (true) {
                Object obj = copyOf2[O10];
                Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
                copyOf2[O10] = F((Object[]) obj, i12, 0, cVar);
                if (O10 == i13) {
                    break;
                }
                O10--;
            }
        }
        Object obj2 = copyOf2[O6];
        Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        copyOf2[O6] = F((Object[]) obj2, i12, i11, cVar);
        return copyOf2;
    }

    public final AbstractC4122c G(Object[] objArr, int i10, int i11, int i12) {
        int i13 = this.f51165c - i10;
        if (i13 != 1) {
            Object[] objArr2 = this.f51164b;
            Object[] copyOf = Arrays.copyOf(objArr2, 32);
            Intrinsics.c(copyOf, "copyOf(...)");
            int i14 = i13 - 1;
            if (i12 < i14) {
                ArraysKt.u(i12, i12 + 1, i13, objArr2, copyOf);
            }
            copyOf[i14] = null;
            return new C4124e((i10 + i13) - 1, i11, objArr, copyOf);
        }
        if (i11 == 0) {
            if (objArr.length == 33) {
                objArr = Arrays.copyOf(objArr, 32);
                Intrinsics.c(objArr, "copyOf(...)");
            }
            return new i(objArr);
        }
        Vc.c cVar = new Vc.c(null);
        Object[] B10 = B(objArr, i11, i10 - 1, cVar);
        Intrinsics.checkNotNull(B10);
        Object obj = cVar.f17009a;
        Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        Object[] objArr3 = (Object[]) obj;
        if (B10[1] != null) {
            return new C4124e(i10, i11, B10, objArr3);
        }
        Object obj2 = B10[0];
        Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        return new C4124e(i10, i11 - 5, (Object[]) obj2, objArr3);
    }

    public final int H() {
        return (this.f51165c - 1) & (-32);
    }

    @Override // kotlin.collections.AbstractC4071a
    public final int f() {
        return this.f51165c;
    }

    @Override // java.util.List
    public final Object get(int i10) {
        Object[] objArr;
        Cm.l.o(i10, f());
        if (H() <= i10) {
            objArr = this.f51164b;
        } else {
            objArr = this.f51163a;
            for (int i11 = this.f51166d; i11 > 0; i11 -= 5) {
                Object obj = objArr[l.O(i10, i11)];
                Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
                objArr = (Object[]) obj;
            }
        }
        return objArr[i10 & 31];
    }

    @Override // kotlin.collections.AbstractC4076f, java.util.List
    public final ListIterator listIterator(int i10) {
        Cm.l.p(i10, this.f51165c);
        return new C4126g(i10, this.f51165c, (this.f51166d / 5) + 1, this.f51163a, this.f51164b);
    }

    @Override // l0.AbstractC4122c
    public final AbstractC4122c n(int i10, Object obj) {
        int i11 = this.f51165c;
        Cm.l.p(i10, i11);
        if (i10 == i11) {
            return r(obj);
        }
        int H4 = H();
        Object[] objArr = this.f51163a;
        if (i10 >= H4) {
            return A(i10 - H4, obj, objArr);
        }
        Vc.c cVar = new Vc.c(null);
        return A(0, cVar.f17009a, z(objArr, this.f51166d, i10, obj, cVar));
    }

    @Override // l0.AbstractC4122c
    public final AbstractC4122c r(Object obj) {
        int H4 = H();
        int i10 = this.f51165c;
        int i11 = i10 - H4;
        Object[] objArr = this.f51163a;
        Object[] objArr2 = this.f51164b;
        if (i11 >= 32) {
            Object[] objArr3 = new Object[32];
            objArr3[0] = obj;
            return D(objArr, objArr2, objArr3);
        }
        Object[] copyOf = Arrays.copyOf(objArr2, 32);
        Intrinsics.c(copyOf, "copyOf(...)");
        copyOf[i11] = obj;
        return new C4124e(i10 + 1, this.f51166d, objArr, copyOf);
    }

    @Override // l0.AbstractC4122c
    public final C4125f t() {
        return new C4125f(this, this.f51163a, this.f51164b, this.f51166d);
    }

    @Override // l0.AbstractC4122c
    public final AbstractC4122c w(C4121b c4121b) {
        C4125f c4125f = new C4125f(this, this.f51163a, this.f51164b, this.f51166d);
        c4125f.Q(c4121b);
        return c4125f.r();
    }

    @Override // l0.AbstractC4122c
    public final AbstractC4122c x(int i10) {
        Cm.l.o(i10, this.f51165c);
        int H4 = H();
        Object[] objArr = this.f51163a;
        int i11 = this.f51166d;
        return i10 >= H4 ? G(objArr, H4, i11, i10 - H4) : G(F(objArr, i11, i10, new Vc.c(this.f51164b[0])), H4, i11, 0);
    }

    @Override // l0.AbstractC4122c
    public final AbstractC4122c y(int i10, Object obj) {
        int i11 = this.f51165c;
        Cm.l.o(i10, i11);
        int H4 = H();
        Object[] objArr = this.f51163a;
        Object[] objArr2 = this.f51164b;
        int i12 = this.f51166d;
        if (H4 > i10) {
            return new C4124e(i11, i12, I(i12, i10, obj, objArr), objArr2);
        }
        Object[] copyOf = Arrays.copyOf(objArr2, 32);
        Intrinsics.c(copyOf, "copyOf(...)");
        copyOf[i10 & 31] = obj;
        return new C4124e(i11, i12, objArr, copyOf);
    }
}
