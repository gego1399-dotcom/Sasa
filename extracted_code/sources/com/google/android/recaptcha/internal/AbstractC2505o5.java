package com.google.android.recaptcha.internal;

import java.util.Arrays;
import java.util.Iterator;
import java.util.Objects;
import java.util.Set;

/* renamed from: com.google.android.recaptcha.internal.o5, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC2505o5 extends AbstractC2433g5 implements Set {

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f32571c = 0;

    /* renamed from: b, reason: collision with root package name */
    public transient AbstractC2469k5 f32572b;

    public static AbstractC2505o5 A(int i10, Object... objArr) {
        if (i10 == 0) {
            return C2603z5.f32851j;
        }
        if (i10 == 1) {
            Object obj = objArr[0];
            Objects.requireNonNull(obj);
            return new C2514p5(1, obj);
        }
        int x10 = x(i10);
        Object[] objArr2 = new Object[x10];
        int i11 = x10 - 1;
        int i12 = 0;
        int i13 = 0;
        for (int i14 = 0; i14 < i10; i14++) {
            Object obj2 = objArr[i14];
            AbstractC2550t6.i(i14, obj2);
            int hashCode = obj2.hashCode();
            int a2 = M6.a(hashCode);
            while (true) {
                int i15 = a2 & i11;
                Object obj3 = objArr2[i15];
                if (obj3 == null) {
                    objArr[i13] = obj2;
                    objArr2[i15] = obj2;
                    i12 += hashCode;
                    i13++;
                    break;
                }
                if (!obj3.equals(obj2)) {
                    a2++;
                }
            }
        }
        Arrays.fill(objArr, i13, i10, (Object) null);
        if (i13 == 1) {
            Object obj4 = objArr[0];
            Objects.requireNonNull(obj4);
            return new C2514p5(1, obj4);
        }
        if (x(i13) < x10 / 2) {
            return A(i13, objArr);
        }
        int length = objArr.length;
        if (i13 < (length >> 1) + (length >> 2)) {
            objArr = Arrays.copyOf(objArr, i13);
        }
        return new C2603z5(i12, i11, i13, objArr, objArr2);
    }

    public static int x(int i10) {
        int max = Math.max(i10, 2);
        if (max >= 751619276) {
            if (max < 1073741824) {
                return 1073741824;
            }
            throw new IllegalArgumentException("collection too large");
        }
        int highestOneBit = Integer.highestOneBit(max - 1);
        do {
            highestOneBit += highestOneBit;
        } while (highestOneBit * 0.7d < max);
        return highestOneBit;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof AbstractC2505o5) && (this instanceof C2603z5) && (((AbstractC2505o5) obj) instanceof C2603z5) && hashCode() != obj.hashCode()) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (obj instanceof Set) {
            Set set = (Set) obj;
            try {
                if (size() == set.size()) {
                    return containsAll(set);
                }
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        Iterator it = iterator();
        int i10 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            i10 += next != null ? next.hashCode() : 0;
        }
        return i10;
    }

    public final AbstractC2469k5 y() {
        AbstractC2469k5 abstractC2469k5 = this.f32572b;
        if (abstractC2469k5 != null) {
            return abstractC2469k5;
        }
        AbstractC2469k5 z5 = z();
        this.f32572b = z5;
        return z5;
    }

    public AbstractC2469k5 z() {
        Object[] array = toArray(AbstractC2433g5.f32343a);
        C2442h5 c2442h5 = AbstractC2469k5.f32476b;
        int length = array.length;
        return length == 0 ? C2549t5.f32662e : new C2549t5(length, array);
    }
}
