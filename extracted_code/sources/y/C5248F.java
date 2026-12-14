package y;

import j0.C3901b;
import java.util.List;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: y.F, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C5248F extends AbstractC5257O {

    /* renamed from: c, reason: collision with root package name */
    public C3901b f57853c;

    public C5248F(int i10) {
        this.f57893a = i10 == 0 ? P.f57895a : new Object[i10];
    }

    public final void g(Object obj) {
        int i10 = this.f57894b + 1;
        Object[] objArr = this.f57893a;
        if (objArr.length < i10) {
            m(i10, objArr);
        }
        Object[] objArr2 = this.f57893a;
        int i11 = this.f57894b;
        objArr2[i11] = obj;
        this.f57894b = i11 + 1;
    }

    public final void h(List elements) {
        Intrinsics.d(elements, "elements");
        if (elements.isEmpty()) {
            return;
        }
        int i10 = this.f57894b;
        int size = elements.size() + i10;
        Object[] objArr = this.f57893a;
        if (objArr.length < size) {
            m(size, objArr);
        }
        Object[] objArr2 = this.f57893a;
        int size2 = elements.size();
        for (int i11 = 0; i11 < size2; i11++) {
            objArr2[i11 + i10] = elements.get(i11);
        }
        this.f57894b = elements.size() + this.f57894b;
    }

    public final void i() {
        ArraysKt.E(0, this.f57894b, null, this.f57893a);
        this.f57894b = 0;
    }

    public final boolean j(Object obj) {
        int c2 = c(obj);
        if (c2 < 0) {
            return false;
        }
        k(c2);
        return true;
    }

    public final Object k(int i10) {
        int i11;
        if (i10 < 0 || i10 >= (i11 = this.f57894b)) {
            f(i10);
            throw null;
        }
        Object[] objArr = this.f57893a;
        Object obj = objArr[i10];
        if (i10 != i11 - 1) {
            ArraysKt.u(i10, i10 + 1, i11, objArr, objArr);
        }
        int i12 = this.f57894b - 1;
        this.f57894b = i12;
        objArr[i12] = null;
        return obj;
    }

    public final void l(int i10, int i11) {
        int i12;
        if (i10 < 0 || i10 > (i12 = this.f57894b) || i11 < 0 || i11 > i12) {
            StringBuilder k10 = j0.f.k(i10, i11, "Start (", ") and end (", ") must be in 0..");
            k10.append(this.f57894b);
            pj.c.h(k10.toString());
            throw null;
        }
        if (i11 < i10) {
            pj.c.f("Start (" + i10 + ") is more than end (" + i11 + ')');
            throw null;
        }
        if (i11 != i10) {
            if (i11 < i12) {
                Object[] objArr = this.f57893a;
                ArraysKt.u(i10, i11, i12, objArr, objArr);
            }
            int i13 = this.f57894b;
            int i14 = i13 - (i11 - i10);
            ArraysKt.E(i14, i13, null, this.f57893a);
            this.f57894b = i14;
        }
    }

    public final void m(int i10, Object[] oldContent) {
        Intrinsics.d(oldContent, "oldContent");
        int length = oldContent.length;
        Object[] objArr = new Object[Math.max(i10, (length * 3) / 2)];
        ArraysKt.u(0, 0, length, oldContent, objArr);
        this.f57893a = objArr;
    }

    public /* synthetic */ C5248F() {
        this(16);
    }
}
