package l0;

import Cm.l;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.ListIterator;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class i extends AbstractC4122c {

    /* renamed from: b, reason: collision with root package name */
    public static final i f51181b = new i(new Object[0]);

    /* renamed from: a, reason: collision with root package name */
    public final Object[] f51182a;

    public i(Object[] objArr) {
        this.f51182a = objArr;
    }

    @Override // kotlin.collections.AbstractC4071a
    public final int f() {
        return this.f51182a.length;
    }

    @Override // java.util.List
    public final Object get(int i10) {
        l.o(i10, f());
        return this.f51182a[i10];
    }

    @Override // kotlin.collections.AbstractC4076f, java.util.List
    public final int indexOf(Object obj) {
        return ArraysKt.P(this.f51182a, obj);
    }

    @Override // kotlin.collections.AbstractC4076f, java.util.List
    public final int lastIndexOf(Object obj) {
        Object[] objArr = this.f51182a;
        Intrinsics.d(objArr, "<this>");
        if (obj == null) {
            int length = objArr.length - 1;
            if (length >= 0) {
                while (true) {
                    int i10 = length - 1;
                    if (objArr[length] == null) {
                        return length;
                    }
                    if (i10 < 0) {
                        break;
                    }
                    length = i10;
                }
            }
        } else {
            int length2 = objArr.length - 1;
            if (length2 >= 0) {
                while (true) {
                    int i11 = length2 - 1;
                    if (Intrinsics.areEqual(obj, objArr[length2])) {
                        return length2;
                    }
                    if (i11 < 0) {
                        break;
                    }
                    length2 = i11;
                }
            }
        }
        return -1;
    }

    @Override // kotlin.collections.AbstractC4076f, java.util.List
    public final ListIterator listIterator(int i10) {
        Object[] objArr = this.f51182a;
        l.p(i10, objArr.length);
        return new C4123d(i10, objArr.length, objArr);
    }

    @Override // l0.AbstractC4122c
    public final AbstractC4122c n(int i10, Object obj) {
        Object[] objArr = this.f51182a;
        l.p(i10, objArr.length);
        if (i10 == objArr.length) {
            return r(obj);
        }
        if (objArr.length < 32) {
            Object[] objArr2 = new Object[objArr.length + 1];
            ArraysKt.y(0, i10, 6, objArr, objArr2);
            ArraysKt.u(i10 + 1, i10, objArr.length, objArr, objArr2);
            objArr2[i10] = obj;
            return new i(objArr2);
        }
        Object[] copyOf = Arrays.copyOf(objArr, objArr.length);
        Intrinsics.c(copyOf, "copyOf(...)");
        ArraysKt.u(i10 + 1, i10, objArr.length - 1, objArr, copyOf);
        copyOf[i10] = obj;
        Object[] objArr3 = new Object[32];
        objArr3[0] = objArr[31];
        return new C4124e(objArr.length + 1, 0, copyOf, objArr3);
    }

    @Override // l0.AbstractC4122c
    public final AbstractC4122c r(Object obj) {
        Object[] objArr = this.f51182a;
        if (objArr.length >= 32) {
            Object[] objArr2 = new Object[32];
            objArr2[0] = obj;
            return new C4124e(objArr.length + 1, 0, objArr, objArr2);
        }
        Object[] copyOf = Arrays.copyOf(objArr, objArr.length + 1);
        Intrinsics.c(copyOf, "copyOf(...)");
        copyOf[objArr.length] = obj;
        return new i(copyOf);
    }

    @Override // l0.AbstractC4122c
    public final AbstractC4122c s(Collection collection) {
        Object[] objArr = this.f51182a;
        if (collection.size() + objArr.length > 32) {
            C4125f t9 = t();
            t9.addAll(collection);
            return t9.r();
        }
        Object[] copyOf = Arrays.copyOf(objArr, collection.size() + objArr.length);
        Intrinsics.c(copyOf, "copyOf(...)");
        int length = objArr.length;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            copyOf[length] = it.next();
            length++;
        }
        return new i(copyOf);
    }

    @Override // l0.AbstractC4122c
    public final C4125f t() {
        return new C4125f(this, null, this.f51182a, 0);
    }

    @Override // l0.AbstractC4122c
    public final AbstractC4122c w(C4121b c4121b) {
        Object[] objArr = this.f51182a;
        int length = objArr.length;
        int length2 = objArr.length;
        Object[] objArr2 = objArr;
        boolean z5 = false;
        for (int i10 = 0; i10 < length2; i10++) {
            Object obj = objArr[i10];
            if (((Boolean) c4121b.invoke(obj)).booleanValue()) {
                if (!z5) {
                    objArr2 = Arrays.copyOf(objArr, objArr.length);
                    Intrinsics.c(objArr2, "copyOf(...)");
                    z5 = true;
                    length = i10;
                }
            } else if (z5) {
                objArr2[length] = obj;
                length++;
            }
        }
        return length == objArr.length ? this : length == 0 ? f51181b : new i(ArraysKt.A(0, length, objArr2));
    }

    @Override // l0.AbstractC4122c
    public final AbstractC4122c x(int i10) {
        Object[] objArr = this.f51182a;
        l.o(i10, objArr.length);
        if (objArr.length == 1) {
            return f51181b;
        }
        Object[] copyOf = Arrays.copyOf(objArr, objArr.length - 1);
        Intrinsics.c(copyOf, "copyOf(...)");
        ArraysKt.u(i10, i10 + 1, objArr.length, objArr, copyOf);
        return new i(copyOf);
    }

    @Override // l0.AbstractC4122c
    public final AbstractC4122c y(int i10, Object obj) {
        Object[] objArr = this.f51182a;
        l.o(i10, objArr.length);
        Object[] copyOf = Arrays.copyOf(objArr, objArr.length);
        Intrinsics.c(copyOf, "copyOf(...)");
        copyOf[i10] = obj;
        return new i(copyOf);
    }
}
