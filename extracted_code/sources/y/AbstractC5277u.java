package y;

import java.lang.reflect.Array;
import java.util.ConcurrentModificationException;
import kotlin.jvm.internal.Intrinsics;
import z.AbstractC5362a;

/* renamed from: y.u, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC5277u {

    /* renamed from: a, reason: collision with root package name */
    public static final Object f57949a = new Object();

    /* renamed from: b, reason: collision with root package name */
    public static final long[] f57950b = new long[0];

    /* renamed from: c, reason: collision with root package name */
    public static final Object f57951c = new Object();

    public static final void a(V v10) {
        int i10 = v10.f57906d;
        int[] iArr = v10.f57904b;
        Object[] objArr = v10.f57905c;
        int i11 = 0;
        for (int i12 = 0; i12 < i10; i12++) {
            Object obj = objArr[i12];
            if (obj != f57951c) {
                if (i12 != i11) {
                    iArr[i11] = iArr[i12];
                    objArr[i11] = obj;
                    objArr[i12] = null;
                }
                i11++;
            }
        }
        v10.f57903a = false;
        v10.f57906d = i11;
    }

    public static final void b(C5264g c5264g, int i10) {
        c5264g.f57921a = new int[i10];
        c5264g.f57922b = new Object[i10];
    }

    public static final int c(C5264g c5264g, Object obj, int i10) {
        int i11 = c5264g.f57923c;
        if (i11 == 0) {
            return -1;
        }
        try {
            int a2 = AbstractC5362a.a(i11, i10, c5264g.f57921a);
            if (a2 < 0 || Intrinsics.areEqual(obj, c5264g.f57922b[a2])) {
                return a2;
            }
            int i12 = a2 + 1;
            while (i12 < i11 && c5264g.f57921a[i12] == i10) {
                if (Intrinsics.areEqual(obj, c5264g.f57922b[i12])) {
                    return i12;
                }
                i12++;
            }
            for (int i13 = a2 - 1; i13 >= 0 && c5264g.f57921a[i13] == i10; i13--) {
                if (Intrinsics.areEqual(obj, c5264g.f57922b[i13])) {
                    return i13;
                }
            }
            return ~i12;
        } catch (IndexOutOfBoundsException unused) {
            throw new ConcurrentModificationException();
        }
    }

    public static final int d(C5264g c5264g) {
        return c(c5264g, null, 0);
    }

    public static Object[] e(int i10, Object[] objArr) {
        if (objArr.length < i10) {
            return (Object[]) Array.newInstance(objArr.getClass().getComponentType(), i10);
        }
        if (objArr.length > i10) {
            objArr[i10] = null;
        }
        return objArr;
    }
}
