package l0;

import Cm.l;
import h0.AbstractC3491j0;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.ListIterator;
import kotlin.collections.AbstractC4078h;
import kotlin.collections.ArraysKt;
import kotlin.collections.C4073c;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Intrinsics;
import o0.C4463b;

/* renamed from: l0.f, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4125f extends AbstractC4078h implements Collection, Lj.b {

    /* renamed from: a, reason: collision with root package name */
    public AbstractC4122c f51167a;

    /* renamed from: b, reason: collision with root package name */
    public Object[] f51168b;

    /* renamed from: c, reason: collision with root package name */
    public Object[] f51169c;

    /* renamed from: d, reason: collision with root package name */
    public int f51170d;

    /* renamed from: e, reason: collision with root package name */
    public C4463b f51171e = new C4463b();

    /* renamed from: f, reason: collision with root package name */
    public Object[] f51172f;

    /* renamed from: g, reason: collision with root package name */
    public Object[] f51173g;

    /* renamed from: h, reason: collision with root package name */
    public int f51174h;

    public C4125f(AbstractC4122c abstractC4122c, Object[] objArr, Object[] objArr2, int i10) {
        this.f51167a = abstractC4122c;
        this.f51168b = objArr;
        this.f51169c = objArr2;
        this.f51170d = i10;
        this.f51172f = objArr;
        this.f51173g = objArr2;
        this.f51174h = abstractC4122c.f();
    }

    public static void s(Object[] objArr, int i10, Iterator it) {
        while (i10 < 32 && it.hasNext()) {
            objArr[i10] = it.next();
            i10++;
        }
    }

    public final AbstractC4120a A(int i10) {
        Object[] objArr = this.f51172f;
        if (objArr == null) {
            throw new IllegalStateException("Invalid root");
        }
        int U10 = U() >> 5;
        l.p(i10, U10);
        int i11 = this.f51170d;
        return i11 == 0 ? new C4123d(i10, objArr) : new j(objArr, i10, U10, i11 / 5);
    }

    public final Object[] B(Object[] objArr) {
        if (objArr == null) {
            return E();
        }
        if (z(objArr)) {
            return objArr;
        }
        Object[] E10 = E();
        int length = objArr.length;
        if (length > 32) {
            length = 32;
        }
        ArraysKt.y(0, length, 6, objArr, E10);
        return E10;
    }

    public final Object[] D(int i10, Object[] objArr) {
        if (z(objArr)) {
            ArraysKt.u(i10, 0, 32 - i10, objArr, objArr);
            return objArr;
        }
        Object[] E10 = E();
        ArraysKt.u(i10, 0, 32 - i10, objArr, E10);
        return E10;
    }

    public final Object[] E() {
        Object[] objArr = new Object[33];
        objArr[32] = this.f51171e;
        return objArr;
    }

    public final Object[] F(Object obj) {
        Object[] objArr = new Object[33];
        objArr[0] = obj;
        objArr[32] = this.f51171e;
        return objArr;
    }

    public final Object[] G(int i10, int i11, Object[] objArr) {
        if (i11 < 0) {
            AbstractC3491j0.a("shift should be positive");
        }
        if (i11 == 0) {
            return objArr;
        }
        int O6 = Ol.l.O(i10, i11);
        Object obj = objArr[O6];
        Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        Object G5 = G(i10, i11 - 5, (Object[]) obj);
        if (O6 < 31) {
            int i12 = O6 + 1;
            if (objArr[i12] != null) {
                if (z(objArr)) {
                    Arrays.fill(objArr, i12, 32, (Object) null);
                }
                Object[] E10 = E();
                ArraysKt.u(0, 0, i12, objArr, E10);
                objArr = E10;
            }
        }
        if (G5 == objArr[O6]) {
            return objArr;
        }
        Object[] B10 = B(objArr);
        B10[O6] = G5;
        return B10;
    }

    public final Object[] H(Object[] objArr, int i10, int i11, Vc.c cVar) {
        Object[] H4;
        int O6 = Ol.l.O(i11 - 1, i10);
        if (i10 == 5) {
            cVar.f17009a = objArr[O6];
            H4 = null;
        } else {
            Object obj = objArr[O6];
            Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            H4 = H((Object[]) obj, i10 - 5, i11, cVar);
        }
        if (H4 == null && O6 == 0) {
            return null;
        }
        Object[] B10 = B(objArr);
        B10[O6] = H4;
        return B10;
    }

    public final void I(int i10, int i11, Object[] objArr) {
        if (i11 == 0) {
            this.f51172f = null;
            if (objArr == null) {
                objArr = new Object[0];
            }
            this.f51173g = objArr;
            this.f51174h = i10;
            this.f51170d = i11;
            return;
        }
        Vc.c cVar = new Vc.c(null);
        Intrinsics.checkNotNull(objArr);
        Object[] H4 = H(objArr, i11, i10, cVar);
        Intrinsics.checkNotNull(H4);
        Object obj = cVar.f17009a;
        Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        this.f51173g = (Object[]) obj;
        this.f51174h = i10;
        if (H4[1] == null) {
            this.f51172f = (Object[]) H4[0];
            this.f51170d = i11 - 5;
        } else {
            this.f51172f = H4;
            this.f51170d = i11;
        }
    }

    public final Object[] J(Object[] objArr, int i10, int i11, Iterator it) {
        if (!it.hasNext()) {
            AbstractC3491j0.a("invalid buffersIterator");
        }
        if (!(i11 >= 0)) {
            AbstractC3491j0.a("negative shift");
        }
        if (i11 == 0) {
            return (Object[]) it.next();
        }
        Object[] B10 = B(objArr);
        int O6 = Ol.l.O(i10, i11);
        int i12 = i11 - 5;
        B10[O6] = J((Object[]) B10[O6], i10, i12, it);
        while (true) {
            O6++;
            if (O6 >= 32 || !it.hasNext()) {
                break;
            }
            B10[O6] = J((Object[]) B10[O6], 0, i12, it);
        }
        return B10;
    }

    public final Object[] K(Object[] objArr, int i10, Object[][] objArr2) {
        C4073c g8 = A.g(objArr2);
        int i11 = i10 >> 5;
        int i12 = this.f51170d;
        Object[] J10 = i11 < (1 << i12) ? J(objArr, i10, i12, g8) : B(objArr);
        while (g8.hasNext()) {
            this.f51170d += 5;
            J10 = F(J10);
            int i13 = this.f51170d;
            J(J10, 1 << i13, i13, g8);
        }
        return J10;
    }

    public final void L(Object[] objArr, Object[] objArr2, Object[] objArr3) {
        int i10 = this.f51174h;
        int i11 = i10 >> 5;
        int i12 = this.f51170d;
        if (i11 > (1 << i12)) {
            this.f51172f = M(this.f51170d + 5, F(objArr), objArr2);
            this.f51173g = objArr3;
            this.f51170d += 5;
            this.f51174h++;
            return;
        }
        if (objArr == null) {
            this.f51172f = objArr2;
            this.f51173g = objArr3;
            this.f51174h = i10 + 1;
        } else {
            this.f51172f = M(i12, objArr, objArr2);
            this.f51173g = objArr3;
            this.f51174h++;
        }
    }

    public final Object[] M(int i10, Object[] objArr, Object[] objArr2) {
        int O6 = Ol.l.O(f() - 1, i10);
        Object[] B10 = B(objArr);
        if (i10 == 5) {
            B10[O6] = objArr2;
            return B10;
        }
        B10[O6] = M(i10 - 5, (Object[]) B10[O6], objArr2);
        return B10;
    }

    public final int N(Function1 function1, Object[] objArr, int i10, int i11, Vc.c cVar, ArrayList arrayList, ArrayList arrayList2) {
        if (z(objArr)) {
            arrayList.add(objArr);
        }
        Object obj = cVar.f17009a;
        Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        Object[] objArr2 = (Object[]) obj;
        Object[] objArr3 = objArr2;
        for (int i12 = 0; i12 < i10; i12++) {
            Object obj2 = objArr[i12];
            if (!((Boolean) function1.invoke(obj2)).booleanValue()) {
                if (i11 == 32) {
                    objArr3 = !arrayList.isEmpty() ? (Object[]) arrayList.remove(arrayList.size() - 1) : E();
                    i11 = 0;
                }
                objArr3[i11] = obj2;
                i11++;
            }
        }
        cVar.f17009a = objArr3;
        if (objArr2 != objArr3) {
            arrayList2.add(objArr2);
        }
        return i11;
    }

    public final int O(Function1 function1, Object[] objArr, int i10, Vc.c cVar) {
        Object[] objArr2 = objArr;
        int i11 = i10;
        boolean z5 = false;
        for (int i12 = 0; i12 < i10; i12++) {
            Object obj = objArr[i12];
            if (((Boolean) function1.invoke(obj)).booleanValue()) {
                if (!z5) {
                    objArr2 = B(objArr);
                    z5 = true;
                    i11 = i12;
                }
            } else if (z5) {
                objArr2[i11] = obj;
                i11++;
            }
        }
        cVar.f17009a = objArr2;
        return i11;
    }

    public final int P(Function1 function1, int i10, Vc.c cVar) {
        int O6 = O(function1, this.f51173g, i10, cVar);
        if (O6 == i10) {
            return i10;
        }
        Object obj = cVar.f17009a;
        Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        Object[] objArr = (Object[]) obj;
        Arrays.fill(objArr, O6, i10, (Object) null);
        this.f51173g = objArr;
        this.f51174h -= i10 - O6;
        return O6;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0046, code lost:
    
        if (r0 != r8) goto L6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:4:0x0016, code lost:
    
        if (P(r1, r8, r5) != r8) goto L6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean Q(kotlin.jvm.functions.Function1 r16) {
        /*
            Method dump skipped, instructions count: 221
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: l0.C4125f.Q(kotlin.jvm.functions.Function1):boolean");
    }

    public final Object[] R(Object[] objArr, int i10, int i11, Vc.c cVar) {
        int O6 = Ol.l.O(i11, i10);
        if (i10 == 0) {
            Object obj = objArr[O6];
            Object[] B10 = B(objArr);
            ArraysKt.u(O6, O6 + 1, 32, objArr, B10);
            B10[31] = cVar.f17009a;
            cVar.f17009a = obj;
            return B10;
        }
        int O10 = objArr[31] == null ? Ol.l.O(U() - 1, i10) : 31;
        Object[] B11 = B(objArr);
        int i12 = i10 - 5;
        int i13 = O6 + 1;
        if (i13 <= O10) {
            while (true) {
                Object obj2 = B11[O10];
                Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
                B11[O10] = R((Object[]) obj2, i12, 0, cVar);
                if (O10 == i13) {
                    break;
                }
                O10--;
            }
        }
        Object obj3 = B11[O6];
        Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        B11[O6] = R((Object[]) obj3, i12, i11, cVar);
        return B11;
    }

    public final Object S(Object[] objArr, int i10, int i11, int i12) {
        int i13 = this.f51174h - i10;
        if (i13 == 1) {
            Object obj = this.f51173g[0];
            I(i10, i11, objArr);
            return obj;
        }
        Object[] objArr2 = this.f51173g;
        Object obj2 = objArr2[i12];
        Object[] B10 = B(objArr2);
        ArraysKt.u(i12, i12 + 1, i13, objArr2, B10);
        B10[i13 - 1] = null;
        this.f51172f = objArr;
        this.f51173g = B10;
        this.f51174h = (i10 + i13) - 1;
        this.f51170d = i11;
        return obj2;
    }

    public final int U() {
        int i10 = this.f51174h;
        if (i10 <= 32) {
            return 0;
        }
        return (i10 - 1) & (-32);
    }

    public final Object[] V(Object[] objArr, int i10, int i11, Object obj, Vc.c cVar) {
        int O6 = Ol.l.O(i11, i10);
        Object[] B10 = B(objArr);
        if (i10 != 0) {
            Object obj2 = B10[O6];
            Intrinsics.b(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            B10[O6] = V((Object[]) obj2, i10 - 5, i11, obj, cVar);
            return B10;
        }
        if (B10 != objArr) {
            ((AbstractList) this).modCount++;
        }
        cVar.f17009a = B10[O6];
        B10[O6] = obj;
        return B10;
    }

    public final void W(Collection collection, int i10, Object[] objArr, int i11, Object[][] objArr2, int i12, Object[] objArr3) {
        Object[] E10;
        if (i12 < 1) {
            AbstractC3491j0.a("requires at least one nullBuffer");
        }
        Object[] B10 = B(objArr);
        objArr2[0] = B10;
        int i13 = i10 & 31;
        int size = ((collection.size() + i10) - 1) & 31;
        int i14 = (i11 - i13) + size;
        if (i14 < 32) {
            ArraysKt.u(size + 1, i13, i11, B10, objArr3);
        } else {
            int i15 = i14 - 31;
            if (i12 == 1) {
                E10 = B10;
            } else {
                E10 = E();
                i12--;
                objArr2[i12] = E10;
            }
            int i16 = i11 - i15;
            ArraysKt.u(0, i16, i11, B10, objArr3);
            ArraysKt.u(size + 1, i13, i16, B10, E10);
            objArr3 = E10;
        }
        Iterator it = collection.iterator();
        s(B10, i13, it);
        for (int i17 = 1; i17 < i12; i17++) {
            Object[] E11 = E();
            s(E11, 0, it);
            objArr2[i17] = E11;
        }
        s(objArr3, 0, it);
    }

    public final int Y() {
        int i10 = this.f51174h;
        return i10 <= 32 ? i10 : i10 - ((i10 - 1) & (-32));
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i10, Object obj) {
        l.p(i10, f());
        if (i10 == f()) {
            add(obj);
            return;
        }
        ((AbstractList) this).modCount++;
        int U10 = U();
        if (i10 >= U10) {
            y(i10 - U10, obj, this.f51172f);
            return;
        }
        Vc.c cVar = new Vc.c(null);
        Object[] objArr = this.f51172f;
        Intrinsics.checkNotNull(objArr);
        y(0, cVar.f17009a, x(objArr, this.f51170d, i10, obj, cVar));
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i10, Collection collection) {
        Collection collection2;
        C4125f c4125f;
        Object[] E10;
        l.p(i10, this.f51174h);
        if (i10 == this.f51174h) {
            return addAll(collection);
        }
        if (collection.isEmpty()) {
            return false;
        }
        ((AbstractList) this).modCount++;
        int i11 = (i10 >> 5) << 5;
        int size = ((collection.size() + (this.f51174h - i11)) - 1) / 32;
        if (size == 0) {
            int i12 = i10 & 31;
            int size2 = ((collection.size() + i10) - 1) & 31;
            Object[] objArr = this.f51173g;
            Object[] B10 = B(objArr);
            ArraysKt.u(size2 + 1, i12, Y(), objArr, B10);
            s(B10, i12, collection.iterator());
            this.f51173g = B10;
            this.f51174h = collection.size() + this.f51174h;
            return true;
        }
        Object[][] objArr2 = new Object[size][];
        int Y10 = Y();
        int size3 = collection.size() + this.f51174h;
        if (size3 > 32) {
            size3 -= (size3 - 1) & (-32);
        }
        if (i10 >= U()) {
            E10 = E();
            collection2 = collection;
            W(collection2, i10, this.f51173g, Y10, objArr2, size, E10);
            c4125f = this;
            objArr2 = objArr2;
        } else {
            collection2 = collection;
            c4125f = this;
            if (size3 > Y10) {
                int i13 = size3 - Y10;
                Object[] D10 = D(i13, c4125f.f51173g);
                c4125f.w(collection2, i10, i13, objArr2, size, D10);
                objArr2 = objArr2;
                E10 = D10;
            } else {
                Object[] objArr3 = c4125f.f51173g;
                E10 = E();
                int i14 = Y10 - size3;
                ArraysKt.u(0, i14, Y10, objArr3, E10);
                int i15 = 32 - i14;
                Object[] D11 = D(i15, c4125f.f51173g);
                int i16 = size - 1;
                objArr2[i16] = D11;
                c4125f.w(collection2, i10, i15, objArr2, i16, D11);
                collection2 = collection2;
            }
        }
        c4125f.f51172f = K(c4125f.f51172f, i11, objArr2);
        c4125f.f51173g = E10;
        c4125f.f51174h = collection2.size() + c4125f.f51174h;
        return true;
    }

    @Override // kotlin.collections.AbstractC4078h
    public final int f() {
        return this.f51174h;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i10) {
        Object[] objArr;
        l.o(i10, f());
        if (U() <= i10) {
            objArr = this.f51173g;
        } else {
            objArr = this.f51172f;
            Intrinsics.checkNotNull(objArr);
            for (int i11 = this.f51170d; i11 > 0; i11 -= 5) {
                Object obj = objArr[Ol.l.O(i10, i11)];
                Intrinsics.b(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
                objArr = (Object[]) obj;
            }
        }
        return objArr[i10 & 31];
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i10) {
        l.p(i10, this.f51174h);
        return new C4127h(this, i10);
    }

    @Override // kotlin.collections.AbstractC4078h
    public final Object n(int i10) {
        l.o(i10, f());
        ((AbstractList) this).modCount++;
        int U10 = U();
        if (i10 >= U10) {
            return S(this.f51172f, U10, this.f51170d, i10 - U10);
        }
        Vc.c cVar = new Vc.c(this.f51173g[0]);
        Object[] objArr = this.f51172f;
        Intrinsics.checkNotNull(objArr);
        S(R(objArr, this.f51170d, i10, cVar), U10, this.f51170d, 0);
        return cVar.f17009a;
    }

    public final AbstractC4122c r() {
        AbstractC4122c c4124e;
        Object[] objArr = this.f51172f;
        if (objArr == this.f51168b && this.f51173g == this.f51169c) {
            c4124e = this.f51167a;
        } else {
            this.f51171e = new C4463b();
            this.f51168b = objArr;
            Object[] objArr2 = this.f51173g;
            this.f51169c = objArr2;
            if (objArr != null) {
                Intrinsics.checkNotNull(objArr);
                c4124e = new C4124e(this.f51174h, this.f51170d, objArr, this.f51173g);
            } else if (objArr2.length == 0) {
                c4124e = i.f51181b;
            } else {
                Object[] copyOf = Arrays.copyOf(objArr2, this.f51174h);
                Intrinsics.c(copyOf, "copyOf(...)");
                c4124e = new i(copyOf);
            }
        }
        this.f51167a = c4124e;
        return c4124e;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        return Q(new C4121b(1, collection));
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i10, Object obj) {
        l.o(i10, f());
        if (U() > i10) {
            Vc.c cVar = new Vc.c(null);
            Object[] objArr = this.f51172f;
            Intrinsics.checkNotNull(objArr);
            this.f51172f = V(objArr, this.f51170d, i10, obj, cVar);
            return cVar.f17009a;
        }
        Object[] B10 = B(this.f51173g);
        if (B10 != this.f51173g) {
            ((AbstractList) this).modCount++;
        }
        int i11 = i10 & 31;
        Object obj2 = B10[i11];
        B10[i11] = obj;
        this.f51173g = B10;
        return obj2;
    }

    public final int t() {
        return ((AbstractList) this).modCount;
    }

    public final void w(Collection collection, int i10, int i11, Object[][] objArr, int i12, Object[] objArr2) {
        if (this.f51172f == null) {
            throw new IllegalStateException("root is null");
        }
        int i13 = i10 >> 5;
        AbstractC4120a A9 = A(U() >> 5);
        int i14 = i12;
        Object[] objArr3 = objArr2;
        while (A9.f51157a - 1 != i13) {
            Object[] objArr4 = (Object[]) A9.previous();
            ArraysKt.u(0, 32 - i11, 32, objArr4, objArr3);
            objArr3 = D(i11, objArr4);
            i14--;
            objArr[i14] = objArr3;
        }
        Object[] objArr5 = (Object[]) A9.previous();
        int U10 = i12 - (((U() >> 5) - 1) - i13);
        if (U10 < i12) {
            objArr2 = objArr[U10];
            Intrinsics.checkNotNull(objArr2);
        }
        W(collection, i10, objArr5, 32, objArr, U10, objArr2);
    }

    public final Object[] x(Object[] objArr, int i10, int i11, Object obj, Vc.c cVar) {
        Object obj2;
        int O6 = Ol.l.O(i11, i10);
        if (i10 == 0) {
            cVar.f17009a = objArr[31];
            Object[] B10 = B(objArr);
            ArraysKt.u(O6 + 1, O6, 31, objArr, B10);
            B10[O6] = obj;
            return B10;
        }
        Object[] B11 = B(objArr);
        int i12 = i10 - 5;
        Object obj3 = B11[O6];
        Intrinsics.b(obj3, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        B11[O6] = x((Object[]) obj3, i12, i11, obj, cVar);
        while (true) {
            O6++;
            if (O6 >= 32 || (obj2 = B11[O6]) == null) {
                break;
            }
            B11[O6] = x((Object[]) obj2, i12, 0, cVar.f17009a, cVar);
        }
        return B11;
    }

    public final void y(int i10, Object obj, Object[] objArr) {
        int Y10 = Y();
        Object[] B10 = B(this.f51173g);
        if (Y10 >= 32) {
            Object[] objArr2 = this.f51173g;
            Object obj2 = objArr2[31];
            ArraysKt.u(i10 + 1, i10, 31, objArr2, B10);
            B10[i10] = obj;
            L(objArr, B10, F(obj2));
            return;
        }
        ArraysKt.u(i10 + 1, i10, Y10, this.f51173g, B10);
        B10[i10] = obj;
        this.f51172f = objArr;
        this.f51173g = B10;
        this.f51174h++;
    }

    public final boolean z(Object[] objArr) {
        return objArr.length == 33 && objArr[32] == this.f51171e;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        ((AbstractList) this).modCount++;
        int Y10 = Y();
        if (Y10 < 32) {
            Object[] B10 = B(this.f51173g);
            B10[Y10] = obj;
            this.f51173g = B10;
            this.f51174h = f() + 1;
        } else {
            L(this.f51172f, this.f51173g, F(obj));
        }
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        ((AbstractList) this).modCount++;
        int Y10 = Y();
        Iterator it = collection.iterator();
        if (32 - Y10 >= collection.size()) {
            Object[] B10 = B(this.f51173g);
            s(B10, Y10, it);
            this.f51173g = B10;
            this.f51174h = collection.size() + this.f51174h;
            return true;
        }
        int size = ((collection.size() + Y10) - 1) / 32;
        Object[][] objArr = new Object[size][];
        Object[] B11 = B(this.f51173g);
        s(B11, Y10, it);
        objArr[0] = B11;
        for (int i10 = 1; i10 < size; i10++) {
            Object[] E10 = E();
            s(E10, 0, it);
            objArr[i10] = E10;
        }
        this.f51172f = K(this.f51172f, U(), objArr);
        Object[] E11 = E();
        s(E11, 0, it);
        this.f51173g = E11;
        this.f51174h = collection.size() + this.f51174h;
        return true;
    }
}
