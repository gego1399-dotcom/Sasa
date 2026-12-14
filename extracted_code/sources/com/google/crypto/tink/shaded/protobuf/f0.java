package com.google.crypto.tink.shaded.protobuf;

import java.util.Arrays;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/* loaded from: classes.dex */
public abstract class f0 {

    /* renamed from: a, reason: collision with root package name */
    public static final Class f32929a;

    /* renamed from: b, reason: collision with root package name */
    public static final h0 f32930b;

    /* renamed from: c, reason: collision with root package name */
    public static final h0 f32931c;

    /* renamed from: d, reason: collision with root package name */
    public static final j0 f32932d;

    static {
        Class<?> cls;
        try {
            cls = Class.forName("com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3");
        } catch (Throwable unused) {
            cls = null;
        }
        f32929a = cls;
        f32930b = v(false);
        f32931c = v(true);
        f32932d = new j0();
    }

    public static void A(int i10, List list, C2620o c2620o, boolean z5) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C2618m c2618m = (C2618m) c2620o.f32962a;
        int i11 = 0;
        if (!z5) {
            while (i11 < list.size()) {
                double doubleValue = ((Double) list.get(i11)).doubleValue();
                c2618m.getClass();
                c2618m.l1(i10, Double.doubleToRawLongBits(doubleValue));
                i11++;
            }
            return;
        }
        c2618m.o1(i10, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            ((Double) list.get(i13)).getClass();
            Logger logger = C2618m.f32955g;
            i12 += 8;
        }
        c2618m.p1(i12);
        while (i11 < list.size()) {
            c2618m.m1(Double.doubleToRawLongBits(((Double) list.get(i11)).doubleValue()));
            i11++;
        }
    }

    public static void B(int i10, List list, C2620o c2620o, boolean z5) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C2618m c2618m = (C2618m) c2620o.f32962a;
        if (!z5) {
            for (int i11 = 0; i11 < list.size(); i11++) {
                int intValue = ((Integer) list.get(i11)).intValue();
                c2618m.o1(i10, 0);
                c2618m.n1(intValue);
            }
            return;
        }
        c2618m.o1(i10, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            i12 += C2618m.c1(((Integer) list.get(i13)).intValue());
        }
        c2618m.p1(i12);
        for (int i14 = 0; i14 < list.size(); i14++) {
            c2618m.n1(((Integer) list.get(i14)).intValue());
        }
    }

    public static void C(int i10, List list, C2620o c2620o, boolean z5) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C2618m c2618m = (C2618m) c2620o.f32962a;
        int i11 = 0;
        if (!z5) {
            while (i11 < list.size()) {
                c2618m.j1(i10, ((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        c2618m.o1(i10, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            ((Integer) list.get(i13)).getClass();
            Logger logger = C2618m.f32955g;
            i12 += 4;
        }
        c2618m.p1(i12);
        while (i11 < list.size()) {
            c2618m.k1(((Integer) list.get(i11)).intValue());
            i11++;
        }
    }

    public static void D(int i10, List list, C2620o c2620o, boolean z5) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C2618m c2618m = (C2618m) c2620o.f32962a;
        int i11 = 0;
        if (!z5) {
            while (i11 < list.size()) {
                c2618m.l1(i10, ((Long) list.get(i11)).longValue());
                i11++;
            }
            return;
        }
        c2618m.o1(i10, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            ((Long) list.get(i13)).getClass();
            Logger logger = C2618m.f32955g;
            i12 += 8;
        }
        c2618m.p1(i12);
        while (i11 < list.size()) {
            c2618m.m1(((Long) list.get(i11)).longValue());
            i11++;
        }
    }

    public static void E(int i10, List list, C2620o c2620o, boolean z5) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C2618m c2618m = (C2618m) c2620o.f32962a;
        int i11 = 0;
        if (!z5) {
            while (i11 < list.size()) {
                float floatValue = ((Float) list.get(i11)).floatValue();
                c2618m.getClass();
                c2618m.j1(i10, Float.floatToRawIntBits(floatValue));
                i11++;
            }
            return;
        }
        c2618m.o1(i10, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            ((Float) list.get(i13)).getClass();
            Logger logger = C2618m.f32955g;
            i12 += 4;
        }
        c2618m.p1(i12);
        while (i11 < list.size()) {
            c2618m.k1(Float.floatToRawIntBits(((Float) list.get(i11)).floatValue()));
            i11++;
        }
    }

    public static void F(int i10, List list, C2620o c2620o, e0 e0Var) {
        if (list == null || list.isEmpty()) {
            return;
        }
        c2620o.getClass();
        for (int i11 = 0; i11 < list.size(); i11++) {
            c2620o.b(i10, list.get(i11), e0Var);
        }
    }

    public static void G(int i10, List list, C2620o c2620o, boolean z5) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C2618m c2618m = (C2618m) c2620o.f32962a;
        if (!z5) {
            for (int i11 = 0; i11 < list.size(); i11++) {
                int intValue = ((Integer) list.get(i11)).intValue();
                c2618m.o1(i10, 0);
                c2618m.n1(intValue);
            }
            return;
        }
        c2618m.o1(i10, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            i12 += C2618m.c1(((Integer) list.get(i13)).intValue());
        }
        c2618m.p1(i12);
        for (int i14 = 0; i14 < list.size(); i14++) {
            c2618m.n1(((Integer) list.get(i14)).intValue());
        }
    }

    public static void H(int i10, List list, C2620o c2620o, boolean z5) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C2618m c2618m = (C2618m) c2620o.f32962a;
        int i11 = 0;
        if (!z5) {
            while (i11 < list.size()) {
                c2618m.q1(i10, ((Long) list.get(i11)).longValue());
                i11++;
            }
            return;
        }
        c2618m.o1(i10, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            i12 += C2618m.g1(((Long) list.get(i13)).longValue());
        }
        c2618m.p1(i12);
        while (i11 < list.size()) {
            c2618m.r1(((Long) list.get(i11)).longValue());
            i11++;
        }
    }

    public static void I(int i10, List list, C2620o c2620o, e0 e0Var) {
        if (list == null || list.isEmpty()) {
            return;
        }
        c2620o.getClass();
        for (int i11 = 0; i11 < list.size(); i11++) {
            c2620o.c(i10, list.get(i11), e0Var);
        }
    }

    public static void J(int i10, List list, C2620o c2620o, boolean z5) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C2618m c2618m = (C2618m) c2620o.f32962a;
        int i11 = 0;
        if (!z5) {
            while (i11 < list.size()) {
                c2618m.j1(i10, ((Integer) list.get(i11)).intValue());
                i11++;
            }
            return;
        }
        c2618m.o1(i10, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            ((Integer) list.get(i13)).getClass();
            Logger logger = C2618m.f32955g;
            i12 += 4;
        }
        c2618m.p1(i12);
        while (i11 < list.size()) {
            c2618m.k1(((Integer) list.get(i11)).intValue());
            i11++;
        }
    }

    public static void K(int i10, List list, C2620o c2620o, boolean z5) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C2618m c2618m = (C2618m) c2620o.f32962a;
        int i11 = 0;
        if (!z5) {
            while (i11 < list.size()) {
                c2618m.l1(i10, ((Long) list.get(i11)).longValue());
                i11++;
            }
            return;
        }
        c2618m.o1(i10, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            ((Long) list.get(i13)).getClass();
            Logger logger = C2618m.f32955g;
            i12 += 8;
        }
        c2618m.p1(i12);
        while (i11 < list.size()) {
            c2618m.m1(((Long) list.get(i11)).longValue());
            i11++;
        }
    }

    public static void L(int i10, List list, C2620o c2620o, boolean z5) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C2618m c2618m = (C2618m) c2620o.f32962a;
        if (!z5) {
            for (int i11 = 0; i11 < list.size(); i11++) {
                int intValue = ((Integer) list.get(i11)).intValue();
                c2618m.o1(i10, 0);
                c2618m.p1((intValue >> 31) ^ (intValue << 1));
            }
            return;
        }
        c2618m.o1(i10, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            int intValue2 = ((Integer) list.get(i13)).intValue();
            i12 += C2618m.f1((intValue2 >> 31) ^ (intValue2 << 1));
        }
        c2618m.p1(i12);
        for (int i14 = 0; i14 < list.size(); i14++) {
            int intValue3 = ((Integer) list.get(i14)).intValue();
            c2618m.p1((intValue3 >> 31) ^ (intValue3 << 1));
        }
    }

    public static void M(int i10, List list, C2620o c2620o, boolean z5) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C2618m c2618m = (C2618m) c2620o.f32962a;
        int i11 = 0;
        if (!z5) {
            while (i11 < list.size()) {
                long longValue = ((Long) list.get(i11)).longValue();
                c2618m.q1(i10, (longValue >> 63) ^ (longValue << 1));
                i11++;
            }
            return;
        }
        c2618m.o1(i10, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            long longValue2 = ((Long) list.get(i13)).longValue();
            i12 += C2618m.g1((longValue2 >> 63) ^ (longValue2 << 1));
        }
        c2618m.p1(i12);
        while (i11 < list.size()) {
            long longValue3 = ((Long) list.get(i11)).longValue();
            c2618m.r1((longValue3 >> 63) ^ (longValue3 << 1));
            i11++;
        }
    }

    public static void N(int i10, List list, C2620o c2620o) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C2618m c2618m = (C2618m) c2620o.f32962a;
        if (!(list instanceof I)) {
            for (int i11 = 0; i11 < list.size(); i11++) {
                String str = (String) list.get(i11);
                c2618m.o1(i10, 2);
                int i12 = c2618m.f32959e;
                byte[] bArr = c2618m.f32958d;
                int i13 = c2618m.f32960f;
                try {
                    int f12 = C2618m.f1(str.length() * 3);
                    int f13 = C2618m.f1(str.length());
                    if (f13 == f12) {
                        int i14 = i13 + f13;
                        c2618m.f32960f = i14;
                        int O6 = t0.f32975a.O(str, bArr, i14, i12 - i14);
                        c2618m.f32960f = i13;
                        c2618m.p1((O6 - i13) - f13);
                        c2618m.f32960f = O6;
                    } else {
                        c2618m.p1(t0.b(str));
                        int i15 = c2618m.f32960f;
                        c2618m.f32960f = t0.f32975a.O(str, bArr, i15, i12 - i15);
                    }
                } catch (s0 e10) {
                    c2618m.f32960f = i13;
                    C2618m.f32955g.log(Level.WARNING, "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) e10);
                    byte[] bytes = str.getBytes(E.f32870b);
                    try {
                        c2618m.p1(bytes.length);
                        c2618m.i1(bytes, 0, bytes.length);
                    } catch (C2619n e11) {
                        throw e11;
                    } catch (IndexOutOfBoundsException e12) {
                        throw new C2619n(e12);
                    }
                } catch (IndexOutOfBoundsException e13) {
                    throw new C2619n(e13);
                }
            }
            return;
        }
        I i16 = (I) list;
        for (int i17 = 0; i17 < list.size(); i17++) {
            Object j10 = i16.j(i17);
            if (j10 instanceof String) {
                String str2 = (String) j10;
                c2618m.o1(i10, 2);
                int i18 = c2618m.f32959e;
                byte[] bArr2 = c2618m.f32958d;
                int i19 = c2618m.f32960f;
                try {
                    int f14 = C2618m.f1(str2.length() * 3);
                    int f15 = C2618m.f1(str2.length());
                    if (f15 == f14) {
                        int i20 = i19 + f15;
                        c2618m.f32960f = i20;
                        int O10 = t0.f32975a.O(str2, bArr2, i20, i18 - i20);
                        c2618m.f32960f = i19;
                        c2618m.p1((O10 - i19) - f15);
                        c2618m.f32960f = O10;
                    } else {
                        c2618m.p1(t0.b(str2));
                        int i21 = c2618m.f32960f;
                        c2618m.f32960f = t0.f32975a.O(str2, bArr2, i21, i18 - i21);
                    }
                } catch (s0 e14) {
                    c2618m.f32960f = i19;
                    C2618m.f32955g.log(Level.WARNING, "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) e14);
                    byte[] bytes2 = str2.getBytes(E.f32870b);
                    try {
                        c2618m.p1(bytes2.length);
                        c2618m.i1(bytes2, 0, bytes2.length);
                    } catch (C2619n e15) {
                        throw e15;
                    } catch (IndexOutOfBoundsException e16) {
                        throw new C2619n(e16);
                    }
                } catch (IndexOutOfBoundsException e17) {
                    throw new C2619n(e17);
                }
            } else {
                AbstractC2615j abstractC2615j = (AbstractC2615j) j10;
                c2618m.o1(i10, 2);
                c2618m.p1(abstractC2615j.size());
                C2613h c2613h = (C2613h) abstractC2615j;
                c2618m.i1(c2613h.f32933d, c2613h.x(), c2613h.size());
            }
        }
    }

    public static void O(int i10, List list, C2620o c2620o, boolean z5) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C2618m c2618m = (C2618m) c2620o.f32962a;
        if (!z5) {
            for (int i11 = 0; i11 < list.size(); i11++) {
                int intValue = ((Integer) list.get(i11)).intValue();
                c2618m.o1(i10, 0);
                c2618m.p1(intValue);
            }
            return;
        }
        c2618m.o1(i10, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            i12 += C2618m.f1(((Integer) list.get(i13)).intValue());
        }
        c2618m.p1(i12);
        for (int i14 = 0; i14 < list.size(); i14++) {
            c2618m.p1(((Integer) list.get(i14)).intValue());
        }
    }

    public static void P(int i10, List list, C2620o c2620o, boolean z5) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C2618m c2618m = (C2618m) c2620o.f32962a;
        int i11 = 0;
        if (!z5) {
            while (i11 < list.size()) {
                c2618m.q1(i10, ((Long) list.get(i11)).longValue());
                i11++;
            }
            return;
        }
        c2618m.o1(i10, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            i12 += C2618m.g1(((Long) list.get(i13)).longValue());
        }
        c2618m.p1(i12);
        while (i11 < list.size()) {
            c2618m.r1(((Long) list.get(i11)).longValue());
            i11++;
        }
    }

    public static int a(int i10, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int e12 = C2618m.e1(i10) * size;
        for (int i11 = 0; i11 < list.size(); i11++) {
            e12 += C2618m.Y0((AbstractC2615j) list.get(i11));
        }
        return e12;
    }

    public static int b(int i10, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (C2618m.e1(i10) * size) + c(list);
    }

    public static int c(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof B)) {
            int i11 = 0;
            while (i10 < size) {
                i11 += C2618m.c1(((Integer) list.get(i10)).intValue());
                i10++;
            }
            return i11;
        }
        B b7 = (B) list;
        int i12 = 0;
        while (i10 < size) {
            i12 += C2618m.c1(b7.r(i10));
            i10++;
        }
        return i12;
    }

    public static int d(int i10, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return C2618m.Z0(i10) * size;
    }

    public static int e(List list) {
        return list.size() * 4;
    }

    public static int f(int i10, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return C2618m.a1(i10) * size;
    }

    public static int g(List list) {
        return list.size() * 8;
    }

    public static int h(int i10, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (C2618m.e1(i10) * size) + i(list);
    }

    public static int i(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof B)) {
            int i11 = 0;
            while (i10 < size) {
                i11 += C2618m.c1(((Integer) list.get(i10)).intValue());
                i10++;
            }
            return i11;
        }
        B b7 = (B) list;
        int i12 = 0;
        while (i10 < size) {
            i12 += C2618m.c1(b7.r(i10));
            i10++;
        }
        return i12;
    }

    public static int j(int i10, List list) {
        if (list.size() == 0) {
            return 0;
        }
        return (C2618m.e1(i10) * list.size()) + k(list);
    }

    public static int k(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof M)) {
            int i11 = 0;
            while (i10 < size) {
                i11 += C2618m.g1(((Long) list.get(i10)).longValue());
                i10++;
            }
            return i11;
        }
        M m = (M) list;
        int i12 = 0;
        while (i10 < size) {
            i12 += C2618m.g1(m.r(i10));
            i10++;
        }
        return i12;
    }

    public static int l(int i10, List list, e0 e0Var) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        int e12 = C2618m.e1(i10) * size;
        for (int i11 = 0; i11 < size; i11++) {
            AbstractC2606a abstractC2606a = (AbstractC2606a) list.get(i11);
            abstractC2606a.getClass();
            A a2 = (A) abstractC2606a;
            int i12 = a2.memoizedSerializedSize;
            if (i12 == -1) {
                i12 = e0Var.i(abstractC2606a);
                a2.memoizedSerializedSize = i12;
            }
            e12 += C2618m.f1(i12) + i12;
        }
        return e12;
    }

    public static int m(int i10, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (C2618m.e1(i10) * size) + n(list);
    }

    public static int n(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof B)) {
            int i11 = 0;
            while (i10 < size) {
                int intValue = ((Integer) list.get(i10)).intValue();
                i11 += C2618m.f1((intValue >> 31) ^ (intValue << 1));
                i10++;
            }
            return i11;
        }
        B b7 = (B) list;
        int i12 = 0;
        while (i10 < size) {
            int r5 = b7.r(i10);
            i12 += C2618m.f1((r5 >> 31) ^ (r5 << 1));
            i10++;
        }
        return i12;
    }

    public static int o(int i10, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (C2618m.e1(i10) * size) + p(list);
    }

    public static int p(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof M)) {
            int i11 = 0;
            while (i10 < size) {
                long longValue = ((Long) list.get(i10)).longValue();
                i11 += C2618m.g1((longValue >> 63) ^ (longValue << 1));
                i10++;
            }
            return i11;
        }
        M m = (M) list;
        int i12 = 0;
        while (i10 < size) {
            long r5 = m.r(i10);
            i12 += C2618m.g1((r5 >> 63) ^ (r5 << 1));
            i10++;
        }
        return i12;
    }

    public static int q(int i10, List list) {
        int size = list.size();
        int i11 = 0;
        if (size == 0) {
            return 0;
        }
        int e12 = C2618m.e1(i10) * size;
        if (!(list instanceof I)) {
            while (i11 < size) {
                Object obj = list.get(i11);
                if (obj instanceof AbstractC2615j) {
                    int size2 = ((AbstractC2615j) obj).size();
                    e12 = C2618m.f1(size2) + size2 + e12;
                } else {
                    e12 = C2618m.d1((String) obj) + e12;
                }
                i11++;
            }
            return e12;
        }
        I i12 = (I) list;
        while (i11 < size) {
            Object j10 = i12.j(i11);
            if (j10 instanceof AbstractC2615j) {
                int size3 = ((AbstractC2615j) j10).size();
                e12 = C2618m.f1(size3) + size3 + e12;
            } else {
                e12 = C2618m.d1((String) j10) + e12;
            }
            i11++;
        }
        return e12;
    }

    public static int r(int i10, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (C2618m.e1(i10) * size) + s(list);
    }

    public static int s(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof B)) {
            int i11 = 0;
            while (i10 < size) {
                i11 += C2618m.f1(((Integer) list.get(i10)).intValue());
                i10++;
            }
            return i11;
        }
        B b7 = (B) list;
        int i12 = 0;
        while (i10 < size) {
            i12 += C2618m.f1(b7.r(i10));
            i10++;
        }
        return i12;
    }

    public static int t(int i10, List list) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return (C2618m.e1(i10) * size) + u(list);
    }

    public static int u(List list) {
        int size = list.size();
        int i10 = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof M)) {
            int i11 = 0;
            while (i10 < size) {
                i11 += C2618m.g1(((Long) list.get(i10)).longValue());
                i10++;
            }
            return i11;
        }
        M m = (M) list;
        int i12 = 0;
        while (i10 < size) {
            i12 += C2618m.g1(m.r(i10));
            i10++;
        }
        return i12;
    }

    public static h0 v(boolean z5) {
        Class<?> cls;
        try {
            cls = Class.forName("com.google.crypto.tink.shaded.protobuf.UnknownFieldSetSchema");
        } catch (Throwable unused) {
            cls = null;
        }
        if (cls != null) {
            try {
                return (h0) cls.getConstructor(Boolean.TYPE).newInstance(Boolean.valueOf(z5));
            } catch (Throwable unused2) {
            }
        }
        return null;
    }

    public static void w(h0 h0Var, Object obj, Object obj2) {
        ((j0) h0Var).getClass();
        A a2 = (A) obj;
        i0 i0Var = a2.unknownFields;
        i0 i0Var2 = ((A) obj2).unknownFields;
        if (!i0Var2.equals(i0.f32934f)) {
            int i10 = i0Var.f32935a + i0Var2.f32935a;
            int[] copyOf = Arrays.copyOf(i0Var.f32936b, i10);
            System.arraycopy(i0Var2.f32936b, 0, copyOf, i0Var.f32935a, i0Var2.f32935a);
            Object[] copyOf2 = Arrays.copyOf(i0Var.f32937c, i10);
            System.arraycopy(i0Var2.f32937c, 0, copyOf2, i0Var.f32935a, i0Var2.f32935a);
            i0Var = new i0(i10, copyOf, copyOf2, true);
        }
        a2.unknownFields = i0Var;
    }

    public static boolean x(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static void y(int i10, List list, C2620o c2620o, boolean z5) {
        if (list == null || list.isEmpty()) {
            return;
        }
        C2618m c2618m = (C2618m) c2620o.f32962a;
        if (!z5) {
            for (int i11 = 0; i11 < list.size(); i11++) {
                boolean booleanValue = ((Boolean) list.get(i11)).booleanValue();
                c2618m.o1(i10, 0);
                c2618m.h1(booleanValue ? (byte) 1 : (byte) 0);
            }
            return;
        }
        c2618m.o1(i10, 2);
        int i12 = 0;
        for (int i13 = 0; i13 < list.size(); i13++) {
            ((Boolean) list.get(i13)).getClass();
            Logger logger = C2618m.f32955g;
            i12++;
        }
        c2618m.p1(i12);
        for (int i14 = 0; i14 < list.size(); i14++) {
            c2618m.h1(((Boolean) list.get(i14)).booleanValue() ? (byte) 1 : (byte) 0);
        }
    }

    public static void z(int i10, List list, C2620o c2620o) {
        if (list == null || list.isEmpty()) {
            return;
        }
        c2620o.getClass();
        for (int i11 = 0; i11 < list.size(); i11++) {
            C2618m c2618m = (C2618m) c2620o.f32962a;
            AbstractC2615j abstractC2615j = (AbstractC2615j) list.get(i11);
            c2618m.o1(i10, 2);
            c2618m.p1(abstractC2615j.size());
            C2613h c2613h = (C2613h) abstractC2615j;
            c2618m.i1(c2613h.f32933d, c2613h.x(), c2613h.size());
        }
    }
}
