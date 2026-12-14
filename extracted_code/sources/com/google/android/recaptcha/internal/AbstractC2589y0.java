package com.google.android.recaptcha.internal;

import Ak.C0111h;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* renamed from: com.google.android.recaptcha.internal.y0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC2589y0 {

    /* renamed from: a, reason: collision with root package name */
    public static final P f32819a;

    static {
        int i10 = AbstractC2570w.f32705a;
        f32819a = new P(1);
    }

    public static int A(int i10, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (C0111h.c0(i10 << 3) + 8) * size;
    }

    public static boolean a(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static void b(Object obj, Object obj2) {
        T t9 = (T) obj;
        D0 d02 = t9.zzc;
        D0 d03 = ((T) obj2).zzc;
        D0 d04 = D0.f31578f;
        if (!d04.equals(d03)) {
            if (d04.equals(d02)) {
                int i10 = d02.f31579a + d03.f31579a;
                int[] copyOf = Arrays.copyOf(d02.f31580b, i10);
                System.arraycopy(d03.f31580b, 0, copyOf, d02.f31579a, d03.f31579a);
                Object[] copyOf2 = Arrays.copyOf(d02.f31581c, i10);
                System.arraycopy(d03.f31581c, 0, copyOf2, d02.f31579a, d03.f31579a);
                d02 = new D0(i10, copyOf, copyOf2, true);
            } else {
                d02.getClass();
                if (!d03.equals(d04)) {
                    if (!d02.f31583e) {
                        throw new UnsupportedOperationException();
                    }
                    int i11 = d02.f31579a + d03.f31579a;
                    d02.e(i11);
                    System.arraycopy(d03.f31580b, 0, d02.f31580b, d02.f31579a, d03.f31579a);
                    System.arraycopy(d03.f31581c, 0, d02.f31581c, d02.f31579a, d03.f31579a);
                    d02.f31579a = i11;
                }
            }
        }
        t9.zzc = d02;
    }

    public static Object c(Object obj, int i10, Z z5, U1 u12, Object obj2) {
        if (u12 == null) {
            return obj2;
        }
        if (z5 == null) {
            Iterator it = z5.iterator();
            while (it.hasNext()) {
                int intValue = ((Integer) it.next()).intValue();
                if (!u12.a(intValue)) {
                    obj2 = d(obj, i10, obj2, intValue);
                    it.remove();
                }
            }
            return obj2;
        }
        int size = z5.size();
        int i11 = 0;
        for (int i12 = 0; i12 < size; i12++) {
            Integer num = (Integer) z5.get(i12);
            int intValue2 = num.intValue();
            if (u12.a(intValue2)) {
                if (i12 != i11) {
                    z5.set(i11, num);
                }
                i11++;
            } else {
                obj2 = d(obj, i10, obj2, intValue2);
            }
        }
        if (i11 != size) {
            z5.subList(i11, size).clear();
        }
        return obj2;
    }

    public static Object d(Object obj, int i10, Object obj2, int i11) {
        if (obj2 == null) {
            obj2 = P.r(obj);
        }
        ((D0) obj2).d(i10 << 3, Long.valueOf(i11));
        return obj2;
    }

    public static void e(int i10, List list, C2446i0 c2446i0, boolean z5) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0111h c0111h = (C0111h) c2446i0.f32377a;
        if (list instanceof J) {
            throw new ClassCastException();
        }
        int i11 = 0;
        if (!z5) {
            while (i11 < list.size()) {
                c0111h.T(i10, Double.doubleToRawLongBits(((Double) list.get(i11)).doubleValue()));
                i11++;
            }
            return;
        }
        c0111h.O(i10, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            ((Double) list.get(i13)).getClass();
            i12 += 8;
        }
        c0111h.X(i12);
        while (i11 < list.size()) {
            c0111h.a0(Double.doubleToRawLongBits(((Double) list.get(i11)).doubleValue()));
            i11++;
        }
    }

    public static void f(int i10, List list, C2446i0 c2446i0, boolean z5) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0111h c0111h = (C0111h) c2446i0.f32377a;
        if (list instanceof O) {
            throw new ClassCastException();
        }
        int i11 = 0;
        if (!z5) {
            while (i11 < list.size()) {
                c0111h.R(i10, Float.floatToRawIntBits(((Float) list.get(i11)).floatValue()));
                i11++;
            }
            return;
        }
        c0111h.O(i10, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            ((Float) list.get(i13)).getClass();
            i12 += 4;
        }
        c0111h.X(i12);
        while (i11 < list.size()) {
            c0111h.Y(Float.floatToRawIntBits(((Float) list.get(i11)).floatValue()));
            i11++;
        }
    }

    public static void g(int i10, List list, C2446i0 c2446i0, boolean z5) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0111h c0111h = (C0111h) c2446i0.f32377a;
        int i11 = 0;
        if (!(list instanceof C2437h0)) {
            if (!z5) {
                while (i11 < list.size()) {
                    c0111h.S(i10, ((Long) list.get(i11)).longValue());
                    i11++;
                }
                return;
            }
            c0111h.O(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                i12 += C0111h.d0(((Long) list.get(i13)).longValue());
            }
            c0111h.X(i12);
            while (i11 < list.size()) {
                c0111h.Z(((Long) list.get(i11)).longValue());
                i11++;
            }
            return;
        }
        C2437h0 c2437h0 = (C2437h0) list;
        if (!z5) {
            while (i11 < c2437h0.f32363c) {
                c0111h.S(i10, c2437h0.n(i11));
                i11++;
            }
            return;
        }
        c0111h.O(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < c2437h0.f32363c; i15++) {
            i14 += C0111h.d0(c2437h0.n(i15));
        }
        c0111h.X(i14);
        while (i11 < c2437h0.f32363c) {
            c0111h.Z(c2437h0.n(i11));
            i11++;
        }
    }

    public static void h(int i10, List list, C2446i0 c2446i0, boolean z5) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0111h c0111h = (C0111h) c2446i0.f32377a;
        int i11 = 0;
        if (!(list instanceof C2437h0)) {
            if (!z5) {
                while (i11 < list.size()) {
                    c0111h.S(i10, ((Long) list.get(i11)).longValue());
                    i11++;
                }
                return;
            }
            c0111h.O(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                i12 += C0111h.d0(((Long) list.get(i13)).longValue());
            }
            c0111h.X(i12);
            while (i11 < list.size()) {
                c0111h.Z(((Long) list.get(i11)).longValue());
                i11++;
            }
            return;
        }
        C2437h0 c2437h0 = (C2437h0) list;
        if (!z5) {
            while (i11 < c2437h0.f32363c) {
                c0111h.S(i10, c2437h0.n(i11));
                i11++;
            }
            return;
        }
        c0111h.O(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < c2437h0.f32363c; i15++) {
            i14 += C0111h.d0(c2437h0.n(i15));
        }
        c0111h.X(i14);
        while (i11 < c2437h0.f32363c) {
            c0111h.Z(c2437h0.n(i11));
            i11++;
        }
    }

    public static void i(int i10, List list, C2446i0 c2446i0, boolean z5) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0111h c0111h = (C0111h) c2446i0.f32377a;
        int i11 = 0;
        if (!(list instanceof C2437h0)) {
            if (!z5) {
                while (i11 < list.size()) {
                    long longValue = ((Long) list.get(i11)).longValue();
                    c0111h.S(i10, (longValue >> 63) ^ (longValue + longValue));
                    i11++;
                }
                return;
            }
            c0111h.O(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                long longValue2 = ((Long) list.get(i13)).longValue();
                i12 += C0111h.d0((longValue2 >> 63) ^ (longValue2 + longValue2));
            }
            c0111h.X(i12);
            while (i11 < list.size()) {
                long longValue3 = ((Long) list.get(i11)).longValue();
                c0111h.Z((longValue3 >> 63) ^ (longValue3 + longValue3));
                i11++;
            }
            return;
        }
        C2437h0 c2437h0 = (C2437h0) list;
        if (!z5) {
            while (i11 < c2437h0.f32363c) {
                long n = c2437h0.n(i11);
                c0111h.S(i10, (n >> 63) ^ (n + n));
                i11++;
            }
            return;
        }
        c0111h.O(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < c2437h0.f32363c; i15++) {
            long n3 = c2437h0.n(i15);
            i14 += C0111h.d0((n3 >> 63) ^ (n3 + n3));
        }
        c0111h.X(i14);
        while (i11 < c2437h0.f32363c) {
            long n10 = c2437h0.n(i11);
            c0111h.Z((n10 >> 63) ^ (n10 + n10));
            i11++;
        }
    }

    public static void j(int i10, List list, C2446i0 c2446i0, boolean z5) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0111h c0111h = (C0111h) c2446i0.f32377a;
        int i11 = 0;
        if (!(list instanceof C2437h0)) {
            if (!z5) {
                while (i11 < list.size()) {
                    c0111h.T(i10, ((Long) list.get(i11)).longValue());
                    i11++;
                }
                return;
            }
            c0111h.O(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                ((Long) list.get(i13)).getClass();
                i12 += 8;
            }
            c0111h.X(i12);
            while (i11 < list.size()) {
                c0111h.a0(((Long) list.get(i11)).longValue());
                i11++;
            }
            return;
        }
        C2437h0 c2437h0 = (C2437h0) list;
        if (!z5) {
            while (i11 < c2437h0.f32363c) {
                c0111h.T(i10, c2437h0.n(i11));
                i11++;
            }
            return;
        }
        c0111h.O(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < c2437h0.f32363c; i15++) {
            c2437h0.n(i15);
            i14 += 8;
        }
        c0111h.X(i14);
        while (i11 < c2437h0.f32363c) {
            c0111h.a0(c2437h0.n(i11));
            i11++;
        }
    }

    public static void k(int i10, List list, C2446i0 c2446i0, boolean z5) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0111h c0111h = (C0111h) c2446i0.f32377a;
        int i11 = 0;
        if (!(list instanceof C2437h0)) {
            if (!z5) {
                while (i11 < list.size()) {
                    c0111h.T(i10, ((Long) list.get(i11)).longValue());
                    i11++;
                }
                return;
            }
            c0111h.O(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                ((Long) list.get(i13)).getClass();
                i12 += 8;
            }
            c0111h.X(i12);
            while (i11 < list.size()) {
                c0111h.a0(((Long) list.get(i11)).longValue());
                i11++;
            }
            return;
        }
        C2437h0 c2437h0 = (C2437h0) list;
        if (!z5) {
            while (i11 < c2437h0.f32363c) {
                c0111h.T(i10, c2437h0.n(i11));
                i11++;
            }
            return;
        }
        c0111h.O(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < c2437h0.f32363c; i15++) {
            c2437h0.n(i15);
            i14 += 8;
        }
        c0111h.X(i14);
        while (i11 < c2437h0.f32363c) {
            c0111h.a0(c2437h0.n(i11));
            i11++;
        }
    }

    public static void l(int i10, List list, C2446i0 c2446i0, boolean z5) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0111h c0111h = (C0111h) c2446i0.f32377a;
        int i11 = 0;
        if (!(list instanceof U)) {
            if (!z5) {
                while (i11 < list.size()) {
                    c0111h.P(i10, ((Integer) list.get(i11)).intValue());
                    i11++;
                }
                return;
            }
            c0111h.O(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                i12 += C0111h.d0(((Integer) list.get(i13)).intValue());
            }
            c0111h.X(i12);
            while (i11 < list.size()) {
                c0111h.W(((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        U u = (U) list;
        if (!z5) {
            while (i11 < u.f32043c) {
                c0111h.P(i10, u.r(i11));
                i11++;
            }
            return;
        }
        c0111h.O(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < u.f32043c; i15++) {
            i14 += C0111h.d0(u.r(i15));
        }
        c0111h.X(i14);
        while (i11 < u.f32043c) {
            c0111h.W(u.r(i11));
            i11++;
        }
    }

    public static void m(int i10, List list, C2446i0 c2446i0, boolean z5) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0111h c0111h = (C0111h) c2446i0.f32377a;
        int i11 = 0;
        if (!(list instanceof U)) {
            if (!z5) {
                while (i11 < list.size()) {
                    c0111h.Q(i10, ((Integer) list.get(i11)).intValue());
                    i11++;
                }
                return;
            }
            c0111h.O(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                i12 += C0111h.c0(((Integer) list.get(i13)).intValue());
            }
            c0111h.X(i12);
            while (i11 < list.size()) {
                c0111h.X(((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        U u = (U) list;
        if (!z5) {
            while (i11 < u.f32043c) {
                c0111h.Q(i10, u.r(i11));
                i11++;
            }
            return;
        }
        c0111h.O(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < u.f32043c; i15++) {
            i14 += C0111h.c0(u.r(i15));
        }
        c0111h.X(i14);
        while (i11 < u.f32043c) {
            c0111h.X(u.r(i11));
            i11++;
        }
    }

    public static void n(int i10, List list, C2446i0 c2446i0, boolean z5) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0111h c0111h = (C0111h) c2446i0.f32377a;
        int i11 = 0;
        if (!(list instanceof U)) {
            if (!z5) {
                while (i11 < list.size()) {
                    int intValue = ((Integer) list.get(i11)).intValue();
                    c0111h.Q(i10, (intValue >> 31) ^ (intValue + intValue));
                    i11++;
                }
                return;
            }
            c0111h.O(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                int intValue2 = ((Integer) list.get(i13)).intValue();
                i12 += C0111h.c0((intValue2 >> 31) ^ (intValue2 + intValue2));
            }
            c0111h.X(i12);
            while (i11 < list.size()) {
                int intValue3 = ((Integer) list.get(i11)).intValue();
                c0111h.X((intValue3 >> 31) ^ (intValue3 + intValue3));
                i11++;
            }
            return;
        }
        U u = (U) list;
        if (!z5) {
            while (i11 < u.f32043c) {
                int r5 = u.r(i11);
                c0111h.Q(i10, (r5 >> 31) ^ (r5 + r5));
                i11++;
            }
            return;
        }
        c0111h.O(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < u.f32043c; i15++) {
            int r6 = u.r(i15);
            i14 += C0111h.c0((r6 >> 31) ^ (r6 + r6));
        }
        c0111h.X(i14);
        while (i11 < u.f32043c) {
            int r7 = u.r(i11);
            c0111h.X((r7 >> 31) ^ (r7 + r7));
            i11++;
        }
    }

    public static void o(int i10, List list, C2446i0 c2446i0, boolean z5) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0111h c0111h = (C0111h) c2446i0.f32377a;
        int i11 = 0;
        if (!(list instanceof U)) {
            if (!z5) {
                while (i11 < list.size()) {
                    c0111h.R(i10, ((Integer) list.get(i11)).intValue());
                    i11++;
                }
                return;
            }
            c0111h.O(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                ((Integer) list.get(i13)).getClass();
                i12 += 4;
            }
            c0111h.X(i12);
            while (i11 < list.size()) {
                c0111h.Y(((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        U u = (U) list;
        if (!z5) {
            while (i11 < u.f32043c) {
                c0111h.R(i10, u.r(i11));
                i11++;
            }
            return;
        }
        c0111h.O(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < u.f32043c; i15++) {
            u.r(i15);
            i14 += 4;
        }
        c0111h.X(i14);
        while (i11 < u.f32043c) {
            c0111h.Y(u.r(i11));
            i11++;
        }
    }

    public static void p(int i10, List list, C2446i0 c2446i0, boolean z5) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0111h c0111h = (C0111h) c2446i0.f32377a;
        int i11 = 0;
        if (!(list instanceof U)) {
            if (!z5) {
                while (i11 < list.size()) {
                    c0111h.R(i10, ((Integer) list.get(i11)).intValue());
                    i11++;
                }
                return;
            }
            c0111h.O(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                ((Integer) list.get(i13)).getClass();
                i12 += 4;
            }
            c0111h.X(i12);
            while (i11 < list.size()) {
                c0111h.Y(((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        U u = (U) list;
        if (!z5) {
            while (i11 < u.f32043c) {
                c0111h.R(i10, u.r(i11));
                i11++;
            }
            return;
        }
        c0111h.O(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < u.f32043c; i15++) {
            u.r(i15);
            i14 += 4;
        }
        c0111h.X(i14);
        while (i11 < u.f32043c) {
            c0111h.Y(u.r(i11));
            i11++;
        }
    }

    public static void q(int i10, List list, C2446i0 c2446i0, boolean z5) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0111h c0111h = (C0111h) c2446i0.f32377a;
        int i11 = 0;
        if (!(list instanceof U)) {
            if (!z5) {
                while (i11 < list.size()) {
                    c0111h.P(i10, ((Integer) list.get(i11)).intValue());
                    i11++;
                }
                return;
            }
            c0111h.O(i10, 2);
            int i12 = 0;
            for (int i13 = 0; i13 < list.size(); i13++) {
                i12 += C0111h.d0(((Integer) list.get(i13)).intValue());
            }
            c0111h.X(i12);
            while (i11 < list.size()) {
                c0111h.W(((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        U u = (U) list;
        if (!z5) {
            while (i11 < u.f32043c) {
                c0111h.P(i10, u.r(i11));
                i11++;
            }
            return;
        }
        c0111h.O(i10, 2);
        int i14 = 0;
        for (int i15 = 0; i15 < u.f32043c; i15++) {
            i14 += C0111h.d0(u.r(i15));
        }
        c0111h.X(i14);
        while (i11 < u.f32043c) {
            c0111h.W(u.r(i11));
            i11++;
        }
    }

    public static void r(int i10, List list, C2446i0 c2446i0, boolean z5) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C0111h c0111h = (C0111h) c2446i0.f32377a;
        int i11 = c0111h.f920b;
        byte[] bArr = (byte[]) c0111h.f922d;
        if (list instanceof AbstractC2579x) {
            throw new ClassCastException();
        }
        int i12 = 0;
        if (!z5) {
            while (i12 < list.size()) {
                byte booleanValue = ((Boolean) list.get(i12)).booleanValue();
                c0111h.X(i10 << 3);
                int i13 = c0111h.f921c;
                int i14 = i13 + 1;
                try {
                    bArr[i13] = booleanValue;
                    c0111h.f921c = i14;
                    i12++;
                } catch (IndexOutOfBoundsException e10) {
                    throw new H(i14, i11, 1, e10);
                }
            }
            return;
        }
        c0111h.O(i10, 2);
        int i15 = 0;
        for (int i16 = 0; i16 < list.size(); i16++) {
            ((Boolean) list.get(i16)).getClass();
            i15++;
        }
        c0111h.X(i15);
        while (i12 < list.size()) {
            byte booleanValue2 = ((Boolean) list.get(i12)).booleanValue();
            int i17 = c0111h.f921c;
            int i18 = i17 + 1;
            try {
                bArr[i17] = booleanValue2;
                c0111h.f921c = i18;
                i12++;
            } catch (IndexOutOfBoundsException e11) {
                throw new H(i18, i11, 1, e11);
            }
        }
    }

    public static int s(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C2437h0)) {
            int i11 = 0;
            while (i10 < size) {
                i11 += C0111h.d0(((Long) list.get(i10)).longValue());
                i10++;
            }
            return i11;
        }
        C2437h0 c2437h0 = (C2437h0) list;
        int i12 = 0;
        while (i10 < size) {
            i12 += C0111h.d0(c2437h0.n(i10));
            i10++;
        }
        return i12;
    }

    public static int t(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C2437h0)) {
            int i11 = 0;
            while (i10 < size) {
                i11 += C0111h.d0(((Long) list.get(i10)).longValue());
                i10++;
            }
            return i11;
        }
        C2437h0 c2437h0 = (C2437h0) list;
        int i12 = 0;
        while (i10 < size) {
            i12 += C0111h.d0(c2437h0.n(i10));
            i10++;
        }
        return i12;
    }

    public static int u(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof C2437h0)) {
            int i11 = 0;
            while (i10 < size) {
                long longValue = ((Long) list.get(i10)).longValue();
                i11 += C0111h.d0((longValue >> 63) ^ (longValue + longValue));
                i10++;
            }
            return i11;
        }
        C2437h0 c2437h0 = (C2437h0) list;
        int i12 = 0;
        while (i10 < size) {
            long n = c2437h0.n(i10);
            i12 += C0111h.d0((n >> 63) ^ (n + n));
            i10++;
        }
        return i12;
    }

    public static int v(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof U)) {
            int i11 = 0;
            while (i10 < size) {
                i11 += C0111h.d0(((Integer) list.get(i10)).intValue());
                i10++;
            }
            return i11;
        }
        U u = (U) list;
        int i12 = 0;
        while (i10 < size) {
            i12 += C0111h.d0(u.r(i10));
            i10++;
        }
        return i12;
    }

    public static int w(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof U)) {
            int i11 = 0;
            while (i10 < size) {
                i11 += C0111h.d0(((Integer) list.get(i10)).intValue());
                i10++;
            }
            return i11;
        }
        U u = (U) list;
        int i12 = 0;
        while (i10 < size) {
            i12 += C0111h.d0(u.r(i10));
            i10++;
        }
        return i12;
    }

    public static int x(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof U)) {
            int i11 = 0;
            while (i10 < size) {
                i11 += C0111h.c0(((Integer) list.get(i10)).intValue());
                i10++;
            }
            return i11;
        }
        U u = (U) list;
        int i12 = 0;
        while (i10 < size) {
            i12 += C0111h.c0(u.r(i10));
            i10++;
        }
        return i12;
    }

    public static int y(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof U)) {
            int i11 = 0;
            while (i10 < size) {
                int intValue = ((Integer) list.get(i10)).intValue();
                i11 += C0111h.c0((intValue >> 31) ^ (intValue + intValue));
                i10++;
            }
            return i11;
        }
        U u = (U) list;
        int i12 = 0;
        while (i10 < size) {
            int r5 = u.r(i10);
            i12 += C0111h.c0((r5 >> 31) ^ (r5 + r5));
            i10++;
        }
        return i12;
    }

    public static int z(int i10, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (C0111h.c0(i10 << 3) + 4) * size;
    }
}
