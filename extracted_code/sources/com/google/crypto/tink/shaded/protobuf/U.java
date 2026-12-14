package com.google.crypto.tink.shaded.protobuf;

import com.google.android.material.button.MaterialButton;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.oppwa.mobile.connect.BuildConfig;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.List;
import java.util.logging.Level;
import sun.misc.Unsafe;

/* loaded from: classes.dex */
public final class U implements e0 {

    /* renamed from: o, reason: collision with root package name */
    public static final int[] f32892o = new int[0];

    /* renamed from: p, reason: collision with root package name */
    public static final Unsafe f32893p = q0.j();

    /* renamed from: a, reason: collision with root package name */
    public final int[] f32894a;

    /* renamed from: b, reason: collision with root package name */
    public final Object[] f32895b;

    /* renamed from: c, reason: collision with root package name */
    public final int f32896c;

    /* renamed from: d, reason: collision with root package name */
    public final int f32897d;

    /* renamed from: e, reason: collision with root package name */
    public final AbstractC2606a f32898e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f32899f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f32900g;

    /* renamed from: h, reason: collision with root package name */
    public final int[] f32901h;

    /* renamed from: i, reason: collision with root package name */
    public final int f32902i;

    /* renamed from: j, reason: collision with root package name */
    public final int f32903j;

    /* renamed from: k, reason: collision with root package name */
    public final W f32904k;

    /* renamed from: l, reason: collision with root package name */
    public final L f32905l;
    public final h0 m;
    public final P n;

    public U(int[] iArr, Object[] objArr, int i10, int i11, AbstractC2606a abstractC2606a, boolean z5, int[] iArr2, int i12, int i13, W w6, L l10, h0 h0Var, AbstractC2623s abstractC2623s, P p10) {
        this.f32894a = iArr;
        this.f32895b = objArr;
        this.f32896c = i10;
        this.f32897d = i11;
        this.f32899f = abstractC2606a instanceof A;
        this.f32900g = z5;
        this.f32901h = iArr2;
        this.f32902i = i12;
        this.f32903j = i13;
        this.f32904k = w6;
        this.f32905l = l10;
        this.m = h0Var;
        this.f32898e = abstractC2606a;
        this.n = p10;
    }

    public static int A(long j10, Object obj) {
        return ((Integer) q0.f32967c.i(j10, obj)).intValue();
    }

    public static long B(long j10, Object obj) {
        return ((Long) q0.f32967c.i(j10, obj)).longValue();
    }

    public static Field I(String str, Class cls) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            StringBuilder v10 = Rh.C.v("Field ", str, " for ");
            v10.append(cls.getName());
            v10.append(" not found. Known fields are ");
            v10.append(Arrays.toString(declaredFields));
            throw new RuntimeException(v10.toString());
        }
    }

    public static int M(int i10) {
        return (i10 & 267386880) >>> 20;
    }

    public static void P(int i10, Object obj, C2620o c2620o) {
        if (!(obj instanceof String)) {
            c2620o.a(i10, (AbstractC2615j) obj);
            return;
        }
        String str = (String) obj;
        C2618m c2618m = (C2618m) c2620o.f32962a;
        c2618m.o1(i10, 2);
        int i11 = c2618m.f32959e;
        byte[] bArr = c2618m.f32958d;
        int i12 = c2618m.f32960f;
        try {
            int f12 = C2618m.f1(str.length() * 3);
            int f13 = C2618m.f1(str.length());
            if (f13 != f12) {
                c2618m.p1(t0.b(str));
                int i13 = c2618m.f32960f;
                c2618m.f32960f = t0.f32975a.O(str, bArr, i13, i11 - i13);
                return;
            }
            int i14 = i12 + f13;
            c2618m.f32960f = i14;
            int O6 = t0.f32975a.O(str, bArr, i14, i11 - i14);
            c2618m.f32960f = i12;
            c2618m.p1((O6 - i12) - f13);
            c2618m.f32960f = O6;
        } catch (s0 e10) {
            c2618m.f32960f = i12;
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

    public static List t(long j10, Object obj) {
        return (List) q0.f32967c.i(j10, obj);
    }

    public static U x(c0 c0Var, W w6, L l10, h0 h0Var, AbstractC2623s abstractC2623s, P p10) {
        if (c0Var instanceof c0) {
            return y(c0Var, w6, l10, h0Var, abstractC2623s, p10);
        }
        c0Var.getClass();
        throw new ClassCastException();
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x0359  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x03b6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.google.crypto.tink.shaded.protobuf.U y(com.google.crypto.tink.shaded.protobuf.c0 r35, com.google.crypto.tink.shaded.protobuf.W r36, com.google.crypto.tink.shaded.protobuf.L r37, com.google.crypto.tink.shaded.protobuf.h0 r38, com.google.crypto.tink.shaded.protobuf.AbstractC2623s r39, com.google.crypto.tink.shaded.protobuf.P r40) {
        /*
            Method dump skipped, instructions count: 1054
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.crypto.tink.shaded.protobuf.U.y(com.google.crypto.tink.shaded.protobuf.c0, com.google.crypto.tink.shaded.protobuf.W, com.google.crypto.tink.shaded.protobuf.L, com.google.crypto.tink.shaded.protobuf.h0, com.google.crypto.tink.shaded.protobuf.s, com.google.crypto.tink.shaded.protobuf.P):com.google.crypto.tink.shaded.protobuf.U");
    }

    public static long z(int i10) {
        return i10 & 1048575;
    }

    public final void C(long j10, int i10, Object obj) {
        Unsafe unsafe = f32893p;
        Object n = n(i10);
        Object object = unsafe.getObject(obj, j10);
        this.n.getClass();
        if (!((O) object).d()) {
            O g8 = O.b().g();
            P.b(g8, object);
            unsafe.putObject(obj, j10, g8);
        }
        A.B.u(n);
        throw null;
    }

    public final int D(Object obj, byte[] bArr, int i10, int i11, int i12, int i13, int i14, int i15, int i16, long j10, int i17, C2609d c2609d) {
        Object object;
        Unsafe unsafe = f32893p;
        long j11 = this.f32894a[i17 + 2] & 1048575;
        switch (i16) {
            case 51:
                if (i14 != 1) {
                    return i10;
                }
                unsafe.putObject(obj, j10, Double.valueOf(Double.longBitsToDouble(androidx.room.I.D0(i10, bArr))));
                int i18 = i10 + 8;
                unsafe.putInt(obj, j11, i13);
                return i18;
            case 52:
                if (i14 != 5) {
                    return i10;
                }
                unsafe.putObject(obj, j10, Float.valueOf(Float.intBitsToFloat(androidx.room.I.C0(i10, bArr))));
                int i19 = i10 + 4;
                unsafe.putInt(obj, j11, i13);
                return i19;
            case 53:
            case 54:
                if (i14 != 0) {
                    return i10;
                }
                int Q02 = androidx.room.I.Q0(bArr, i10, c2609d);
                unsafe.putObject(obj, j10, Long.valueOf(c2609d.f32925b));
                unsafe.putInt(obj, j11, i13);
                return Q02;
            case 55:
            case 62:
                if (i14 != 0) {
                    return i10;
                }
                int O02 = androidx.room.I.O0(bArr, i10, c2609d);
                unsafe.putObject(obj, j10, Integer.valueOf(c2609d.f32924a));
                unsafe.putInt(obj, j11, i13);
                return O02;
            case 56:
            case 65:
                if (i14 != 1) {
                    return i10;
                }
                unsafe.putObject(obj, j10, Long.valueOf(androidx.room.I.D0(i10, bArr)));
                int i20 = i10 + 8;
                unsafe.putInt(obj, j11, i13);
                return i20;
            case 57:
            case 64:
                if (i14 != 5) {
                    return i10;
                }
                unsafe.putObject(obj, j10, Integer.valueOf(androidx.room.I.C0(i10, bArr)));
                int i21 = i10 + 4;
                unsafe.putInt(obj, j11, i13);
                return i21;
            case 58:
                if (i14 != 0) {
                    return i10;
                }
                int Q03 = androidx.room.I.Q0(bArr, i10, c2609d);
                unsafe.putObject(obj, j10, Boolean.valueOf(c2609d.f32925b != 0));
                unsafe.putInt(obj, j11, i13);
                return Q03;
            case 59:
                if (i14 != 2) {
                    return i10;
                }
                int O03 = androidx.room.I.O0(bArr, i10, c2609d);
                int i22 = c2609d.f32924a;
                if (i22 == 0) {
                    unsafe.putObject(obj, j10, "");
                } else {
                    if ((i15 & 536870912) != 0) {
                        if (!t0.f32975a.n0(O03, O03 + i22, bArr)) {
                            throw F.a();
                        }
                    }
                    unsafe.putObject(obj, j10, new String(bArr, O03, i22, E.f32870b));
                    O03 += i22;
                }
                unsafe.putInt(obj, j11, i13);
                return O03;
            case 60:
                if (i14 != 2) {
                    return i10;
                }
                int H02 = androidx.room.I.H0(o(i17), bArr, i10, i11, c2609d);
                object = unsafe.getInt(obj, j11) == i13 ? unsafe.getObject(obj, j10) : null;
                if (object == null) {
                    unsafe.putObject(obj, j10, c2609d.f32926c);
                } else {
                    unsafe.putObject(obj, j10, E.c(object, c2609d.f32926c));
                }
                unsafe.putInt(obj, j11, i13);
                return H02;
            case 61:
                if (i14 != 2) {
                    return i10;
                }
                int A02 = androidx.room.I.A0(bArr, i10, c2609d);
                unsafe.putObject(obj, j10, c2609d.f32926c);
                unsafe.putInt(obj, j11, i13);
                return A02;
            case 63:
                if (i14 != 0) {
                    return i10;
                }
                int O04 = androidx.room.I.O0(bArr, i10, c2609d);
                int i23 = c2609d.f32924a;
                m(i17);
                unsafe.putObject(obj, j10, Integer.valueOf(i23));
                unsafe.putInt(obj, j11, i13);
                return O04;
            case 66:
                if (i14 != 0) {
                    return i10;
                }
                int O05 = androidx.room.I.O0(bArr, i10, c2609d);
                unsafe.putObject(obj, j10, Integer.valueOf(com.google.android.gms.internal.measurement.Y.a(c2609d.f32924a)));
                unsafe.putInt(obj, j11, i13);
                return O05;
            case 67:
                if (i14 != 0) {
                    return i10;
                }
                int Q04 = androidx.room.I.Q0(bArr, i10, c2609d);
                unsafe.putObject(obj, j10, Long.valueOf(com.google.android.gms.internal.measurement.Y.b(c2609d.f32925b)));
                unsafe.putInt(obj, j11, i13);
                return Q04;
            case 68:
                if (i14 == 3) {
                    int E02 = androidx.room.I.E0(o(i17), bArr, i10, i11, (i12 & (-8)) | 4, c2609d);
                    object = unsafe.getInt(obj, j11) == i13 ? unsafe.getObject(obj, j10) : null;
                    if (object == null) {
                        unsafe.putObject(obj, j10, c2609d.f32926c);
                    } else {
                        unsafe.putObject(obj, j10, E.c(object, c2609d.f32926c));
                    }
                    unsafe.putInt(obj, j11, i13);
                    return E02;
                }
                break;
        }
        return i10;
    }

    public final int E(Object obj, byte[] bArr, int i10, int i11, int i12, C2609d c2609d) {
        U u;
        Object obj2;
        Unsafe unsafe;
        Object obj3;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        Object obj4;
        int i22;
        int i23;
        int i24;
        int i25;
        C2609d c2609d2;
        byte[] bArr2;
        int i26;
        Unsafe unsafe2;
        int i27;
        C2609d c2609d3;
        Unsafe unsafe3;
        int i28;
        U u6 = this;
        Object obj5 = obj;
        byte[] bArr3 = bArr;
        int i29 = i11;
        C2609d c2609d4 = c2609d;
        Unsafe unsafe4 = f32893p;
        int i30 = i10;
        int i31 = -1;
        int i32 = 0;
        int i33 = 0;
        int i34 = 1048575;
        int i35 = 0;
        while (true) {
            int i36 = 1048575;
            while (true) {
                if (i30 < i29) {
                    int i37 = i30 + 1;
                    int i38 = bArr3[i30];
                    if (i38 < 0) {
                        i37 = androidx.room.I.N0(i38, bArr3, i37, c2609d4);
                        i38 = c2609d4.f32924a;
                    }
                    int i39 = i38;
                    int i40 = i37;
                    int i41 = i39 >>> 3;
                    int i42 = i32;
                    int i43 = i39 & 7;
                    obj3 = null;
                    int i44 = u6.f32897d;
                    int i45 = u6.f32896c;
                    if (i41 > i31) {
                        i15 = (i41 < i45 || i41 > i44) ? -1 : u6.L(i41, i42 / 3);
                        i14 = 0;
                    } else if (i41 < i45 || i41 > i44) {
                        i14 = 0;
                        i15 = -1;
                    } else {
                        i14 = 0;
                        i15 = u6.L(i41, 0);
                    }
                    int i46 = i15;
                    if (i46 == -1) {
                        u = u6;
                        obj2 = obj5;
                        i16 = i40;
                        i17 = i41;
                        unsafe = unsafe4;
                        i18 = i39;
                        i13 = i12;
                        i19 = i35;
                        i20 = i14;
                    } else {
                        int[] iArr = u6.f32894a;
                        int i47 = iArr[i46 + 1];
                        int M8 = M(i47);
                        long j10 = i47 & i36;
                        if (M8 <= 17) {
                            int i48 = iArr[i46 + 2];
                            int i49 = 1 << (i48 >>> 20);
                            int i50 = i48 & i36;
                            if (i50 != i34) {
                                if (i34 != i36) {
                                    unsafe4.putInt(obj5, i34, i35);
                                }
                                i23 = unsafe4.getInt(obj5, i50);
                                i24 = i50;
                            } else {
                                i23 = i35;
                                i24 = i34;
                            }
                            switch (M8) {
                                case 0:
                                    i17 = i41;
                                    unsafe = unsafe4;
                                    i25 = i40;
                                    if (i43 != 1) {
                                        obj2 = obj5;
                                        u = u6;
                                        i16 = i25;
                                        i34 = i24;
                                        i20 = i46;
                                        i18 = i39;
                                        i19 = i23;
                                        i13 = i12;
                                        break;
                                    } else {
                                        q0.f32967c.m(obj5, j10, Double.longBitsToDouble(androidx.room.I.D0(i25, bArr)));
                                        i30 = i25 + 8;
                                        i29 = i11;
                                        i34 = i24;
                                        unsafe4 = unsafe;
                                        i32 = i46;
                                        i31 = i17;
                                        i36 = 1048575;
                                        i35 = i23 | i49;
                                        bArr3 = bArr;
                                        c2609d4 = c2609d;
                                        i33 = i39;
                                    }
                                case 1:
                                    c2609d2 = c2609d;
                                    i17 = i41;
                                    bArr2 = bArr;
                                    unsafe = unsafe4;
                                    i25 = i40;
                                    if (i43 != 5) {
                                        obj2 = obj5;
                                        u = u6;
                                        i16 = i25;
                                        i34 = i24;
                                        i20 = i46;
                                        i18 = i39;
                                        i19 = i23;
                                        i13 = i12;
                                        break;
                                    } else {
                                        q0.f32967c.n(obj5, j10, Float.intBitsToFloat(androidx.room.I.C0(i25, bArr2)));
                                        i30 = i25 + 4;
                                        i26 = i23 | i49;
                                        i29 = i11;
                                        c2609d4 = c2609d2;
                                        i34 = i24;
                                        unsafe4 = unsafe;
                                        i32 = i46;
                                        i31 = i17;
                                        i36 = 1048575;
                                        i35 = i26;
                                        bArr3 = bArr2;
                                        i33 = i39;
                                    }
                                case 2:
                                case 3:
                                    c2609d2 = c2609d;
                                    i17 = i41;
                                    unsafe2 = unsafe4;
                                    i25 = i40;
                                    bArr2 = bArr;
                                    if (i43 != 0) {
                                        unsafe = unsafe2;
                                        obj2 = obj5;
                                        u = u6;
                                        i16 = i25;
                                        i34 = i24;
                                        i20 = i46;
                                        i18 = i39;
                                        i19 = i23;
                                        i13 = i12;
                                        break;
                                    } else {
                                        int Q02 = androidx.room.I.Q0(bArr2, i25, c2609d2);
                                        unsafe2.putLong(obj5, j10, c2609d2.f32925b);
                                        unsafe = unsafe2;
                                        i26 = i23 | i49;
                                        i29 = i11;
                                        i30 = Q02;
                                        c2609d4 = c2609d2;
                                        i34 = i24;
                                        unsafe4 = unsafe;
                                        i32 = i46;
                                        i31 = i17;
                                        i36 = 1048575;
                                        i35 = i26;
                                        bArr3 = bArr2;
                                        i33 = i39;
                                    }
                                case 4:
                                case 11:
                                    i17 = i41;
                                    unsafe2 = unsafe4;
                                    i25 = i40;
                                    if (i43 != 0) {
                                        unsafe = unsafe2;
                                        obj2 = obj5;
                                        u = u6;
                                        i16 = i25;
                                        i34 = i24;
                                        i20 = i46;
                                        i18 = i39;
                                        i19 = i23;
                                        i13 = i12;
                                        break;
                                    } else {
                                        int O02 = androidx.room.I.O0(bArr, i25, c2609d);
                                        unsafe2.putInt(obj5, j10, c2609d.f32924a);
                                        unsafe4 = unsafe2;
                                        bArr3 = bArr;
                                        i29 = i11;
                                        c2609d4 = c2609d;
                                        i34 = i24;
                                        i32 = i46;
                                        i33 = i39;
                                        i36 = 1048575;
                                        i35 = i23 | i49;
                                        i30 = O02;
                                        i31 = i17;
                                    }
                                case 5:
                                case 14:
                                    i17 = i41;
                                    unsafe3 = unsafe4;
                                    if (i43 == 1) {
                                        unsafe3.putLong(obj5, j10, androidx.room.I.D0(i40, bArr));
                                        i30 = i40 + 8;
                                        int i51 = i24;
                                        i35 = i23 | i49;
                                        i29 = i11;
                                        i34 = i51;
                                        unsafe4 = unsafe3;
                                        bArr3 = bArr;
                                        c2609d4 = c2609d;
                                        i32 = i46;
                                        i33 = i39;
                                        break;
                                    } else {
                                        i25 = i40;
                                        obj2 = obj5;
                                        unsafe = unsafe3;
                                        u = u6;
                                        i16 = i25;
                                        i34 = i24;
                                        i20 = i46;
                                        i18 = i39;
                                        i19 = i23;
                                        i13 = i12;
                                        break;
                                    }
                                case 6:
                                case 13:
                                    i27 = i11;
                                    c2609d3 = c2609d;
                                    i17 = i41;
                                    unsafe3 = unsafe4;
                                    i28 = i40;
                                    bArr2 = bArr;
                                    if (i43 != 5) {
                                        obj2 = obj5;
                                        i25 = i28;
                                        unsafe = unsafe3;
                                        u = u6;
                                        i16 = i25;
                                        i34 = i24;
                                        i20 = i46;
                                        i18 = i39;
                                        i19 = i23;
                                        i13 = i12;
                                        break;
                                    } else {
                                        unsafe3.putInt(obj5, j10, androidx.room.I.C0(i28, bArr2));
                                        i30 = i28 + 4;
                                        i26 = i23 | i49;
                                        unsafe4 = unsafe3;
                                        i29 = i27;
                                        c2609d4 = c2609d3;
                                        i34 = i24;
                                        i32 = i46;
                                        i31 = i17;
                                        i36 = 1048575;
                                        i35 = i26;
                                        bArr3 = bArr2;
                                        i33 = i39;
                                    }
                                case 7:
                                    i27 = i11;
                                    c2609d3 = c2609d;
                                    i17 = i41;
                                    unsafe3 = unsafe4;
                                    i28 = i40;
                                    bArr2 = bArr;
                                    if (i43 != 0) {
                                        obj2 = obj5;
                                        i25 = i28;
                                        unsafe = unsafe3;
                                        u = u6;
                                        i16 = i25;
                                        i34 = i24;
                                        i20 = i46;
                                        i18 = i39;
                                        i19 = i23;
                                        i13 = i12;
                                        break;
                                    } else {
                                        i30 = androidx.room.I.Q0(bArr2, i28, c2609d3);
                                        q0.f32967c.k(obj5, j10, c2609d3.f32925b != 0);
                                        i26 = i23 | i49;
                                        unsafe4 = unsafe3;
                                        i29 = i27;
                                        c2609d4 = c2609d3;
                                        i34 = i24;
                                        i32 = i46;
                                        i31 = i17;
                                        i36 = 1048575;
                                        i35 = i26;
                                        bArr3 = bArr2;
                                        i33 = i39;
                                    }
                                case 8:
                                    i27 = i11;
                                    c2609d3 = c2609d;
                                    i17 = i41;
                                    unsafe3 = unsafe4;
                                    i28 = i40;
                                    bArr2 = bArr;
                                    if (i43 != 2) {
                                        obj2 = obj5;
                                        i25 = i28;
                                        unsafe = unsafe3;
                                        u = u6;
                                        i16 = i25;
                                        i34 = i24;
                                        i20 = i46;
                                        i18 = i39;
                                        i19 = i23;
                                        i13 = i12;
                                        break;
                                    } else {
                                        i30 = (536870912 & i47) == 0 ? androidx.room.I.J0(bArr2, i28, c2609d3) : androidx.room.I.K0(bArr2, i28, c2609d3);
                                        unsafe3.putObject(obj5, j10, c2609d3.f32926c);
                                        i26 = i23 | i49;
                                        unsafe4 = unsafe3;
                                        i29 = i27;
                                        c2609d4 = c2609d3;
                                        i34 = i24;
                                        i32 = i46;
                                        i31 = i17;
                                        i36 = 1048575;
                                        i35 = i26;
                                        bArr3 = bArr2;
                                        i33 = i39;
                                    }
                                case 9:
                                    i27 = i11;
                                    c2609d3 = c2609d;
                                    i17 = i41;
                                    unsafe3 = unsafe4;
                                    i28 = i40;
                                    bArr2 = bArr;
                                    if (i43 != 2) {
                                        obj2 = obj5;
                                        i25 = i28;
                                        unsafe = unsafe3;
                                        u = u6;
                                        i16 = i25;
                                        i34 = i24;
                                        i20 = i46;
                                        i18 = i39;
                                        i19 = i23;
                                        i13 = i12;
                                        break;
                                    } else {
                                        i30 = androidx.room.I.H0(u6.o(i46), bArr2, i28, i27, c2609d3);
                                        if ((i23 & i49) == 0) {
                                            unsafe3.putObject(obj5, j10, c2609d3.f32926c);
                                        } else {
                                            unsafe3.putObject(obj5, j10, E.c(unsafe3.getObject(obj5, j10), c2609d3.f32926c));
                                        }
                                        i26 = i23 | i49;
                                        unsafe4 = unsafe3;
                                        i29 = i27;
                                        c2609d4 = c2609d3;
                                        i34 = i24;
                                        i32 = i46;
                                        i31 = i17;
                                        i36 = 1048575;
                                        i35 = i26;
                                        bArr3 = bArr2;
                                        i33 = i39;
                                    }
                                case 10:
                                    i27 = i11;
                                    c2609d3 = c2609d;
                                    i17 = i41;
                                    unsafe3 = unsafe4;
                                    i28 = i40;
                                    bArr2 = bArr;
                                    if (i43 != 2) {
                                        obj2 = obj5;
                                        i25 = i28;
                                        unsafe = unsafe3;
                                        u = u6;
                                        i16 = i25;
                                        i34 = i24;
                                        i20 = i46;
                                        i18 = i39;
                                        i19 = i23;
                                        i13 = i12;
                                        break;
                                    } else {
                                        i30 = androidx.room.I.A0(bArr2, i28, c2609d3);
                                        unsafe3.putObject(obj5, j10, c2609d3.f32926c);
                                        i26 = i23 | i49;
                                        unsafe4 = unsafe3;
                                        i29 = i27;
                                        c2609d4 = c2609d3;
                                        i34 = i24;
                                        i32 = i46;
                                        i31 = i17;
                                        i36 = 1048575;
                                        i35 = i26;
                                        bArr3 = bArr2;
                                        i33 = i39;
                                    }
                                case 12:
                                    i27 = i11;
                                    c2609d3 = c2609d;
                                    i17 = i41;
                                    unsafe3 = unsafe4;
                                    i28 = i40;
                                    bArr2 = bArr;
                                    if (i43 != 0) {
                                        obj2 = obj5;
                                        i25 = i28;
                                        unsafe = unsafe3;
                                        u = u6;
                                        i16 = i25;
                                        i34 = i24;
                                        i20 = i46;
                                        i18 = i39;
                                        i19 = i23;
                                        i13 = i12;
                                        break;
                                    } else {
                                        i30 = androidx.room.I.O0(bArr2, i28, c2609d3);
                                        int i52 = c2609d3.f32924a;
                                        u6.m(i46);
                                        unsafe3.putInt(obj5, j10, i52);
                                        i26 = i23 | i49;
                                        unsafe4 = unsafe3;
                                        i29 = i27;
                                        c2609d4 = c2609d3;
                                        i34 = i24;
                                        i32 = i46;
                                        i31 = i17;
                                        i36 = 1048575;
                                        i35 = i26;
                                        bArr3 = bArr2;
                                        i33 = i39;
                                    }
                                case 15:
                                    i27 = i11;
                                    c2609d3 = c2609d;
                                    i17 = i41;
                                    unsafe3 = unsafe4;
                                    i28 = i40;
                                    bArr2 = bArr;
                                    if (i43 != 0) {
                                        obj2 = obj5;
                                        i25 = i28;
                                        unsafe = unsafe3;
                                        u = u6;
                                        i16 = i25;
                                        i34 = i24;
                                        i20 = i46;
                                        i18 = i39;
                                        i19 = i23;
                                        i13 = i12;
                                        break;
                                    } else {
                                        i30 = androidx.room.I.O0(bArr2, i28, c2609d3);
                                        unsafe3.putInt(obj5, j10, com.google.android.gms.internal.measurement.Y.a(c2609d3.f32924a));
                                        i26 = i23 | i49;
                                        unsafe4 = unsafe3;
                                        i29 = i27;
                                        c2609d4 = c2609d3;
                                        i34 = i24;
                                        i32 = i46;
                                        i31 = i17;
                                        i36 = 1048575;
                                        i35 = i26;
                                        bArr3 = bArr2;
                                        i33 = i39;
                                    }
                                case 16:
                                    i17 = i41;
                                    bArr2 = bArr;
                                    if (i43 != 0) {
                                        obj2 = obj5;
                                        unsafe = unsafe4;
                                        i25 = i40;
                                        u = u6;
                                        i16 = i25;
                                        i34 = i24;
                                        i20 = i46;
                                        i18 = i39;
                                        i19 = i23;
                                        i13 = i12;
                                        break;
                                    } else {
                                        int Q03 = androidx.room.I.Q0(bArr2, i40, c2609d);
                                        Unsafe unsafe5 = unsafe4;
                                        unsafe5.putLong(obj5, j10, com.google.android.gms.internal.measurement.Y.b(c2609d.f32925b));
                                        i26 = i23 | i49;
                                        unsafe4 = unsafe5;
                                        i29 = i11;
                                        c2609d4 = c2609d;
                                        i30 = Q03;
                                        i34 = i24;
                                        i32 = i46;
                                        i31 = i17;
                                        i36 = 1048575;
                                        i35 = i26;
                                        bArr3 = bArr2;
                                        i33 = i39;
                                    }
                                case 17:
                                    if (i43 != 3) {
                                        i17 = i41;
                                        obj2 = obj5;
                                        unsafe = unsafe4;
                                        i25 = i40;
                                        u = u6;
                                        i16 = i25;
                                        i34 = i24;
                                        i20 = i46;
                                        i18 = i39;
                                        i19 = i23;
                                        i13 = i12;
                                        break;
                                    } else {
                                        i17 = i41;
                                        i30 = androidx.room.I.E0(u6.o(i46), bArr, i40, i11, (i41 << 3) | 4, c2609d);
                                        bArr2 = bArr;
                                        c2609d3 = c2609d;
                                        i27 = i11;
                                        if ((i23 & i49) == 0) {
                                            unsafe4.putObject(obj5, j10, c2609d3.f32926c);
                                        } else {
                                            unsafe4.putObject(obj5, j10, E.c(unsafe4.getObject(obj5, j10), c2609d3.f32926c));
                                        }
                                        i26 = i23 | i49;
                                        i29 = i27;
                                        c2609d4 = c2609d3;
                                        i34 = i24;
                                        i32 = i46;
                                        i31 = i17;
                                        i36 = 1048575;
                                        i35 = i26;
                                        bArr3 = bArr2;
                                        i33 = i39;
                                    }
                                default:
                                    obj2 = obj5;
                                    i17 = i41;
                                    unsafe = unsafe4;
                                    i25 = i40;
                                    u = u6;
                                    i16 = i25;
                                    i34 = i24;
                                    i20 = i46;
                                    i18 = i39;
                                    i19 = i23;
                                    i13 = i12;
                                    break;
                            }
                        } else {
                            i17 = i41;
                            Object obj6 = obj5;
                            unsafe = unsafe4;
                            if (M8 != 27) {
                                i18 = i39;
                                if (M8 <= 49) {
                                    int i53 = i34;
                                    i19 = i35;
                                    int G5 = u6.G(obj6, bArr, i40, i11, i18, i43, i46, i47, M8, j10, c2609d);
                                    obj5 = obj6;
                                    i20 = i46;
                                    if (G5 != i40) {
                                        bArr3 = bArr;
                                        i29 = i11;
                                        c2609d4 = c2609d;
                                        i33 = i18;
                                        i30 = G5;
                                        i32 = i20;
                                        unsafe4 = unsafe;
                                        i34 = i53;
                                        i35 = i19;
                                    } else {
                                        i13 = i12;
                                        obj2 = obj5;
                                        i16 = G5;
                                        i34 = i53;
                                        u = u6;
                                    }
                                } else {
                                    i19 = i35;
                                    obj4 = obj6;
                                    i20 = i46;
                                    i22 = i34;
                                    i21 = i40;
                                    if (M8 != 50) {
                                        int D10 = u6.D(obj4, bArr, i21, i11, i18, i17, i43, i47, M8, j10, i20, c2609d);
                                        obj2 = obj4;
                                        u = u6;
                                        if (D10 != i21) {
                                            bArr3 = bArr;
                                            i29 = i11;
                                            u6 = u;
                                            i30 = D10;
                                            i32 = i20;
                                            obj5 = obj2;
                                            unsafe4 = unsafe;
                                            i34 = i22;
                                            i35 = i19;
                                            i36 = 1048575;
                                            c2609d4 = c2609d;
                                            i33 = i18;
                                            i31 = i17;
                                        } else {
                                            i13 = i12;
                                            i16 = D10;
                                            i34 = i22;
                                        }
                                    } else if (i43 == 2) {
                                        u6.C(j10, i20, obj4);
                                        throw null;
                                    }
                                }
                            } else if (i43 == 2) {
                                D d7 = (D) unsafe.getObject(obj6, j10);
                                if (!((AbstractC2607b) d7).f32914a) {
                                    int size = d7.size();
                                    d7 = d7.i(size == 0 ? 10 : size * 2);
                                    unsafe.putObject(obj6, j10, d7);
                                }
                                i29 = i11;
                                i30 = androidx.room.I.I0(u6.o(i46), i39, bArr, i40, i11, d7, c2609d);
                                i33 = i39;
                                obj5 = obj6;
                                unsafe4 = unsafe;
                                i32 = i46;
                                i31 = i17;
                                i36 = 1048575;
                                bArr3 = bArr;
                                c2609d4 = c2609d;
                            } else {
                                i21 = i40;
                                obj4 = obj6;
                                i18 = i39;
                                i19 = i35;
                                i20 = i46;
                                i22 = i34;
                            }
                            i13 = i12;
                            u = u6;
                            obj2 = obj4;
                            i16 = i21;
                            i34 = i22;
                        }
                    }
                    if (i18 != i13 || i13 == 0) {
                        A a2 = (A) obj2;
                        i0 i0Var = a2.unknownFields;
                        if (i0Var == i0.f32934f) {
                            i0Var = i0.b();
                            a2.unknownFields = i0Var;
                        }
                        int i54 = i18;
                        int L02 = androidx.room.I.L0(i54, bArr, i16, i11, i0Var, c2609d);
                        bArr3 = bArr;
                        i29 = i11;
                        i33 = i54;
                        u6 = u;
                        i32 = i20;
                        unsafe4 = unsafe;
                        i35 = i19;
                        i31 = i17;
                        i36 = 1048575;
                        i30 = L02;
                        obj5 = obj2;
                        c2609d4 = c2609d;
                    } else {
                        i29 = i11;
                        i30 = i16;
                        i33 = i18;
                        i35 = i19;
                    }
                } else {
                    u = u6;
                    obj2 = obj5;
                    unsafe = unsafe4;
                    obj3 = null;
                    i13 = i12;
                }
            }
            i31 = i17;
        }
        if (i34 != 1048575) {
            unsafe.putInt(obj2, i34, i35);
        }
        for (int i55 = u.f32902i; i55 < u.f32903j; i55++) {
            u.l(u.f32901h[i55], obj2, obj3);
        }
        if (i13 == 0) {
            if (i30 != i29) {
                throw F.e();
            }
        } else if (i30 > i29 || i33 != i13) {
            throw F.e();
        }
        return i30;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:81:0x0098. Please report as an issue. */
    public final void F(Object obj, byte[] bArr, int i10, int i11, C2609d c2609d) {
        int i12;
        int i13;
        Unsafe unsafe;
        int i14;
        int i15;
        Object obj2;
        int i16;
        int i17;
        int i18;
        Unsafe unsafe2;
        Object obj3;
        int Q02;
        int i19;
        int i20;
        int i21;
        Object obj4;
        U u = this;
        Object obj5 = obj;
        byte[] bArr2 = bArr;
        int i22 = i11;
        C2609d c2609d2 = c2609d;
        Unsafe unsafe3 = f32893p;
        int i23 = i10;
        int i24 = -1;
        int i25 = 0;
        int i26 = 1048575;
        int i27 = 0;
        while (i23 < i22) {
            int i28 = i23 + 1;
            int i29 = bArr2[i23];
            if (i29 < 0) {
                i28 = androidx.room.I.N0(i29, bArr2, i28, c2609d2);
                i29 = c2609d2.f32924a;
            }
            int i30 = i28;
            int i31 = i29 >>> 3;
            int i32 = i29 & 7;
            int i33 = u.f32897d;
            int i34 = u.f32896c;
            if (i31 > i24) {
                i13 = (i31 < i34 || i31 > i33) ? -1 : u.L(i31, i25 / 3);
                i12 = 0;
            } else if (i31 < i34 || i31 > i33) {
                i12 = 0;
                i13 = -1;
            } else {
                i12 = 0;
                i13 = u.L(i31, 0);
            }
            int i35 = i13;
            if (i35 == -1) {
                unsafe = unsafe3;
                i14 = i29;
                i15 = i31;
                obj2 = obj5;
                i16 = i30;
                i17 = i12;
            } else {
                int[] iArr = u.f32894a;
                int i36 = iArr[i35 + 1];
                int M8 = M(i36);
                int i37 = i29;
                long j10 = i36 & 1048575;
                if (M8 <= 17) {
                    int i38 = iArr[i35 + 2];
                    int i39 = 1 << (i38 >>> 20);
                    int i40 = i38 & 1048575;
                    if (i40 != i26) {
                        int i41 = 1048575;
                        i18 = i36;
                        if (i26 != 1048575) {
                            unsafe3.putInt(obj5, i26, i27);
                            i41 = 1048575;
                        }
                        if (i40 != i41) {
                            i27 = unsafe3.getInt(obj5, i40);
                        }
                        i26 = i40;
                    } else {
                        i18 = i36;
                    }
                    switch (M8) {
                        case 0:
                            unsafe2 = unsafe3;
                            i15 = i31;
                            if (i32 != 1) {
                                obj3 = obj5;
                                i14 = i37;
                                obj2 = obj3;
                                i16 = i30;
                                unsafe = unsafe2;
                                i17 = i35;
                                break;
                            } else {
                                q0.f32967c.m(obj5, j10, Double.longBitsToDouble(androidx.room.I.D0(i30, bArr2)));
                                i23 = i30 + 8;
                                i27 |= i39;
                                i25 = i35;
                                unsafe3 = unsafe2;
                                i24 = i15;
                                break;
                            }
                        case 1:
                            unsafe2 = unsafe3;
                            i15 = i31;
                            if (i32 != 5) {
                                obj3 = obj5;
                                i14 = i37;
                                obj2 = obj3;
                                i16 = i30;
                                unsafe = unsafe2;
                                i17 = i35;
                                break;
                            } else {
                                q0.f32967c.n(obj5, j10, Float.intBitsToFloat(androidx.room.I.C0(i30, bArr2)));
                                i23 = i30 + 4;
                                i27 |= i39;
                                i25 = i35;
                                unsafe3 = unsafe2;
                                i24 = i15;
                                break;
                            }
                        case 2:
                        case 3:
                            i15 = i31;
                            if (i32 != 0) {
                                unsafe2 = unsafe3;
                                obj3 = obj5;
                                i14 = i37;
                                obj2 = obj3;
                                i16 = i30;
                                unsafe = unsafe2;
                                i17 = i35;
                                break;
                            } else {
                                Q02 = androidx.room.I.Q0(bArr2, i30, c2609d2);
                                unsafe3.putLong(obj5, j10, c2609d2.f32925b);
                                i27 |= i39;
                                i25 = i35;
                                i23 = Q02;
                                i24 = i15;
                                break;
                            }
                        case 4:
                        case 11:
                            i15 = i31;
                            if (i32 != 0) {
                                unsafe2 = unsafe3;
                                obj3 = obj5;
                                i14 = i37;
                                obj2 = obj3;
                                i16 = i30;
                                unsafe = unsafe2;
                                i17 = i35;
                                break;
                            } else {
                                int O02 = androidx.room.I.O0(bArr2, i30, c2609d2);
                                unsafe3.putInt(obj5, j10, c2609d2.f32924a);
                                i27 |= i39;
                                i23 = O02;
                                i25 = i35;
                                i24 = i15;
                                break;
                            }
                        case 5:
                        case 14:
                            i15 = i31;
                            if (i32 != 1) {
                                unsafe2 = unsafe3;
                                obj3 = obj5;
                                i14 = i37;
                                obj2 = obj3;
                                i16 = i30;
                                unsafe = unsafe2;
                                i17 = i35;
                                break;
                            } else {
                                unsafe3.putLong(obj5, j10, androidx.room.I.D0(i30, bArr2));
                                i23 = i30 + 8;
                                i27 |= i39;
                                i25 = i35;
                                i24 = i15;
                                break;
                            }
                        case 6:
                        case 13:
                            i15 = i31;
                            if (i32 != 5) {
                                unsafe2 = unsafe3;
                                obj3 = obj5;
                                i14 = i37;
                                obj2 = obj3;
                                i16 = i30;
                                unsafe = unsafe2;
                                i17 = i35;
                                break;
                            } else {
                                unsafe3.putInt(obj5, j10, androidx.room.I.C0(i30, bArr2));
                                i23 = i30 + 4;
                                i27 |= i39;
                                i25 = i35;
                                i24 = i15;
                                break;
                            }
                        case 7:
                            i15 = i31;
                            if (i32 != 0) {
                                unsafe2 = unsafe3;
                                obj3 = obj5;
                                i14 = i37;
                                obj2 = obj3;
                                i16 = i30;
                                unsafe = unsafe2;
                                i17 = i35;
                                break;
                            } else {
                                i23 = androidx.room.I.Q0(bArr2, i30, c2609d2);
                                q0.f32967c.k(obj5, j10, c2609d2.f32925b != 0);
                                i27 |= i39;
                                i25 = i35;
                                i24 = i15;
                                break;
                            }
                        case 8:
                            i15 = i31;
                            if (i32 != 2) {
                                unsafe2 = unsafe3;
                                obj3 = obj5;
                                i14 = i37;
                                obj2 = obj3;
                                i16 = i30;
                                unsafe = unsafe2;
                                i17 = i35;
                                break;
                            } else {
                                i23 = (i18 & 536870912) == 0 ? androidx.room.I.J0(bArr2, i30, c2609d2) : androidx.room.I.K0(bArr2, i30, c2609d2);
                                unsafe3.putObject(obj5, j10, c2609d2.f32926c);
                                i27 |= i39;
                                i25 = i35;
                                i24 = i15;
                                break;
                            }
                        case 9:
                            i15 = i31;
                            if (i32 != 2) {
                                unsafe2 = unsafe3;
                                obj3 = obj5;
                                i14 = i37;
                                obj2 = obj3;
                                i16 = i30;
                                unsafe = unsafe2;
                                i17 = i35;
                                break;
                            } else {
                                i23 = androidx.room.I.H0(u.o(i35), bArr2, i30, i22, c2609d2);
                                Object object = unsafe3.getObject(obj5, j10);
                                if (object == null) {
                                    unsafe3.putObject(obj5, j10, c2609d2.f32926c);
                                } else {
                                    unsafe3.putObject(obj5, j10, E.c(object, c2609d2.f32926c));
                                }
                                i27 |= i39;
                                i25 = i35;
                                i24 = i15;
                                break;
                            }
                        case 10:
                            i15 = i31;
                            if (i32 != 2) {
                                unsafe2 = unsafe3;
                                obj3 = obj5;
                                i14 = i37;
                                obj2 = obj3;
                                i16 = i30;
                                unsafe = unsafe2;
                                i17 = i35;
                                break;
                            } else {
                                i23 = androidx.room.I.A0(bArr2, i30, c2609d2);
                                unsafe3.putObject(obj5, j10, c2609d2.f32926c);
                                i27 |= i39;
                                i25 = i35;
                                i24 = i15;
                                break;
                            }
                        case 12:
                            i15 = i31;
                            if (i32 != 0) {
                                unsafe2 = unsafe3;
                                obj3 = obj5;
                                i14 = i37;
                                obj2 = obj3;
                                i16 = i30;
                                unsafe = unsafe2;
                                i17 = i35;
                                break;
                            } else {
                                i23 = androidx.room.I.O0(bArr2, i30, c2609d2);
                                unsafe3.putInt(obj5, j10, c2609d2.f32924a);
                                i27 |= i39;
                                i25 = i35;
                                i24 = i15;
                                break;
                            }
                        case 15:
                            i15 = i31;
                            if (i32 != 0) {
                                unsafe2 = unsafe3;
                                obj3 = obj5;
                                i14 = i37;
                                obj2 = obj3;
                                i16 = i30;
                                unsafe = unsafe2;
                                i17 = i35;
                                break;
                            } else {
                                i23 = androidx.room.I.O0(bArr2, i30, c2609d2);
                                unsafe3.putInt(obj5, j10, com.google.android.gms.internal.measurement.Y.a(c2609d2.f32924a));
                                i27 |= i39;
                                i25 = i35;
                                i24 = i15;
                                break;
                            }
                        case 16:
                            if (i32 != 0) {
                                i15 = i31;
                                unsafe2 = unsafe3;
                                obj3 = obj5;
                                i14 = i37;
                                obj2 = obj3;
                                i16 = i30;
                                unsafe = unsafe2;
                                i17 = i35;
                                break;
                            } else {
                                Q02 = androidx.room.I.Q0(bArr2, i30, c2609d2);
                                i15 = i31;
                                unsafe3.putLong(obj5, j10, com.google.android.gms.internal.measurement.Y.b(c2609d2.f32925b));
                                i27 |= i39;
                                i25 = i35;
                                i23 = Q02;
                                i24 = i15;
                                break;
                            }
                        default:
                            unsafe2 = unsafe3;
                            obj3 = obj5;
                            i15 = i31;
                            i14 = i37;
                            obj2 = obj3;
                            i16 = i30;
                            unsafe = unsafe2;
                            i17 = i35;
                            break;
                    }
                } else {
                    Object obj6 = obj5;
                    Unsafe unsafe4 = unsafe3;
                    i15 = i31;
                    if (M8 != 27) {
                        i14 = i37;
                        if (M8 <= 49) {
                            unsafe = unsafe4;
                            i19 = i26;
                            i20 = i27;
                            int G5 = u.G(obj, bArr, i30, i11, i14, i32, i35, i36, M8, j10, c2609d);
                            obj5 = obj;
                            i17 = i35;
                            if (G5 != i30) {
                                bArr2 = bArr;
                                i22 = i11;
                                c2609d2 = c2609d;
                                i23 = G5;
                                i25 = i17;
                                i26 = i19;
                                i27 = i20;
                                i24 = i15;
                                unsafe3 = unsafe;
                            } else {
                                obj2 = obj5;
                                i16 = G5;
                            }
                        } else {
                            obj4 = obj;
                            unsafe = unsafe4;
                            i17 = i35;
                            i21 = i30;
                            i19 = i26;
                            i20 = i27;
                            if (M8 == 50) {
                                if (i32 == 2) {
                                    u.C(j10, i17, obj4);
                                    throw null;
                                }
                                obj2 = obj4;
                                i16 = i21;
                            } else {
                                int D10 = u.D(obj4, bArr, i21, i11, i14, i15, i32, i36, M8, j10, i17, c2609d);
                                obj2 = obj4;
                                if (D10 != i21) {
                                    u = this;
                                    i22 = i11;
                                    c2609d2 = c2609d;
                                    obj5 = obj2;
                                    i23 = D10;
                                    i25 = i17;
                                    i26 = i19;
                                    i27 = i20;
                                    i24 = i15;
                                    unsafe3 = unsafe;
                                    bArr2 = bArr;
                                } else {
                                    i16 = D10;
                                }
                            }
                        }
                    } else if (i32 == 2) {
                        D d7 = (D) unsafe4.getObject(obj6, j10);
                        if (!((AbstractC2607b) d7).f32914a) {
                            int size = d7.size();
                            d7 = d7.i(size == 0 ? 10 : size * 2);
                            unsafe4.putObject(obj6, j10, d7);
                        }
                        int I02 = androidx.room.I.I0(u.o(i35), i37, bArr2, i30, i22, d7, c2609d2);
                        obj5 = obj;
                        bArr2 = bArr;
                        c2609d2 = c2609d;
                        i23 = I02;
                        unsafe3 = unsafe4;
                        i25 = i35;
                        i24 = i15;
                        i22 = i11;
                    } else {
                        i14 = i37;
                        unsafe = unsafe4;
                        i19 = i26;
                        i20 = i27;
                        i21 = i30;
                        obj4 = obj;
                        i17 = i35;
                        obj2 = obj4;
                        i16 = i21;
                    }
                    i26 = i19;
                    i27 = i20;
                }
            }
            A a2 = (A) obj2;
            i0 i0Var = a2.unknownFields;
            if (i0Var == i0.f32934f) {
                i0Var = i0.b();
                a2.unknownFields = i0Var;
            }
            int L02 = androidx.room.I.L0(i14, bArr, i16, i11, i0Var, c2609d);
            bArr2 = bArr;
            c2609d2 = c2609d;
            i22 = i11;
            obj5 = obj2;
            i25 = i17;
            i24 = i15;
            unsafe3 = unsafe;
            i23 = L02;
            u = this;
        }
        Unsafe unsafe5 = unsafe3;
        Object obj7 = obj5;
        int i42 = i22;
        int i43 = i26;
        int i44 = i27;
        if (i43 != 1048575) {
            unsafe5.putInt(obj7, i43, i44);
        }
        if (i23 != i42) {
            throw F.e();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final int G(Object obj, byte[] bArr, int i10, int i11, int i12, int i13, int i14, long j10, int i15, long j11, C2609d c2609d) {
        int P02;
        Unsafe unsafe = f32893p;
        D d7 = (D) unsafe.getObject(obj, j11);
        if (!((AbstractC2607b) d7).f32914a) {
            int size = d7.size();
            d7 = d7.i(size == 0 ? 10 : size * 2);
            unsafe.putObject(obj, j11, d7);
        }
        D d8 = d7;
        switch (i15) {
            case 18:
            case 35:
                if (i13 == 2) {
                    AbstractC2621p abstractC2621p = (AbstractC2621p) d8;
                    int O02 = androidx.room.I.O0(bArr, i10, c2609d);
                    int i16 = c2609d.f32924a + O02;
                    while (O02 < i16) {
                        abstractC2621p.n(Double.longBitsToDouble(androidx.room.I.D0(O02, bArr)));
                        O02 += 8;
                    }
                    if (O02 == i16) {
                        return O02;
                    }
                    throw F.f();
                }
                if (i13 == 1) {
                    AbstractC2621p abstractC2621p2 = (AbstractC2621p) d8;
                    abstractC2621p2.n(Double.longBitsToDouble(androidx.room.I.D0(i10, bArr)));
                    int i17 = i10 + 8;
                    while (i17 < i11) {
                        int O03 = androidx.room.I.O0(bArr, i17, c2609d);
                        if (i12 != c2609d.f32924a) {
                            return i17;
                        }
                        abstractC2621p2.n(Double.longBitsToDouble(androidx.room.I.D0(O03, bArr)));
                        i17 = O03 + 8;
                    }
                    return i17;
                }
                return i10;
            case 19:
            case 36:
                if (i13 == 2) {
                    AbstractC2627w abstractC2627w = (AbstractC2627w) d8;
                    int O04 = androidx.room.I.O0(bArr, i10, c2609d);
                    int i18 = c2609d.f32924a + O04;
                    while (O04 < i18) {
                        abstractC2627w.n(Float.intBitsToFloat(androidx.room.I.C0(O04, bArr)));
                        O04 += 4;
                    }
                    if (O04 == i18) {
                        return O04;
                    }
                    throw F.f();
                }
                if (i13 == 5) {
                    AbstractC2627w abstractC2627w2 = (AbstractC2627w) d8;
                    abstractC2627w2.n(Float.intBitsToFloat(androidx.room.I.C0(i10, bArr)));
                    int i19 = i10 + 4;
                    while (i19 < i11) {
                        int O05 = androidx.room.I.O0(bArr, i19, c2609d);
                        if (i12 != c2609d.f32924a) {
                            return i19;
                        }
                        abstractC2627w2.n(Float.intBitsToFloat(androidx.room.I.C0(O05, bArr)));
                        i19 = O05 + 4;
                    }
                    return i19;
                }
                return i10;
            case 20:
            case 21:
            case 37:
            case 38:
                if (i13 == 2) {
                    M m = (M) d8;
                    int O06 = androidx.room.I.O0(bArr, i10, c2609d);
                    int i20 = c2609d.f32924a + O06;
                    while (O06 < i20) {
                        O06 = androidx.room.I.Q0(bArr, O06, c2609d);
                        m.n(c2609d.f32925b);
                    }
                    if (O06 == i20) {
                        return O06;
                    }
                    throw F.f();
                }
                if (i13 == 0) {
                    M m6 = (M) d8;
                    int Q02 = androidx.room.I.Q0(bArr, i10, c2609d);
                    m6.n(c2609d.f32925b);
                    while (Q02 < i11) {
                        int O07 = androidx.room.I.O0(bArr, Q02, c2609d);
                        if (i12 != c2609d.f32924a) {
                            return Q02;
                        }
                        Q02 = androidx.room.I.Q0(bArr, O07, c2609d);
                        m6.n(c2609d.f32925b);
                    }
                    return Q02;
                }
                return i10;
            case 22:
            case AvailableCode.HMS_IS_SPOOF /* 29 */:
            case 39:
            case 43:
                if (i13 != 2) {
                    if (i13 == 0) {
                        return androidx.room.I.P0(i12, bArr, i10, i11, d8, c2609d);
                    }
                    return i10;
                }
                B b7 = (B) d8;
                int O08 = androidx.room.I.O0(bArr, i10, c2609d);
                int i21 = c2609d.f32924a + O08;
                while (O08 < i21) {
                    O08 = androidx.room.I.O0(bArr, O08, c2609d);
                    b7.n(c2609d.f32924a);
                }
                if (O08 == i21) {
                    return O08;
                }
                throw F.f();
            case 23:
            case MaterialButton.ICON_GRAVITY_TEXT_TOP /* 32 */:
            case 40:
            case 46:
                if (i13 == 2) {
                    M m8 = (M) d8;
                    int O09 = androidx.room.I.O0(bArr, i10, c2609d);
                    int i22 = c2609d.f32924a + O09;
                    while (O09 < i22) {
                        m8.n(androidx.room.I.D0(O09, bArr));
                        O09 += 8;
                    }
                    if (O09 == i22) {
                        return O09;
                    }
                    throw F.f();
                }
                if (i13 == 1) {
                    M m10 = (M) d8;
                    m10.n(androidx.room.I.D0(i10, bArr));
                    int i23 = i10 + 8;
                    while (i23 < i11) {
                        int O010 = androidx.room.I.O0(bArr, i23, c2609d);
                        if (i12 != c2609d.f32924a) {
                            return i23;
                        }
                        m10.n(androidx.room.I.D0(O010, bArr));
                        i23 = O010 + 8;
                    }
                    return i23;
                }
                return i10;
            case BuildConfig.MIN_SDK_VERSION /* 24 */:
            case AvailableCode.CURRENT_SHOWING_SERVICE_UNAVAILABLE /* 31 */:
            case 41:
            case 45:
                if (i13 == 2) {
                    B b8 = (B) d8;
                    int O011 = androidx.room.I.O0(bArr, i10, c2609d);
                    int i24 = c2609d.f32924a + O011;
                    while (O011 < i24) {
                        b8.n(androidx.room.I.C0(O011, bArr));
                        O011 += 4;
                    }
                    if (O011 == i24) {
                        return O011;
                    }
                    throw F.f();
                }
                if (i13 == 5) {
                    B b10 = (B) d8;
                    b10.n(androidx.room.I.C0(i10, bArr));
                    int i25 = i10 + 4;
                    while (i25 < i11) {
                        int O012 = androidx.room.I.O0(bArr, i25, c2609d);
                        if (i12 != c2609d.f32924a) {
                            return i25;
                        }
                        b10.n(androidx.room.I.C0(O012, bArr));
                        i25 = O012 + 4;
                    }
                    return i25;
                }
                return i10;
            case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
            case 42:
                if (i13 == 2) {
                    AbstractC2610e abstractC2610e = (AbstractC2610e) d8;
                    int O013 = androidx.room.I.O0(bArr, i10, c2609d);
                    int i26 = c2609d.f32924a + O013;
                    while (O013 < i26) {
                        O013 = androidx.room.I.Q0(bArr, O013, c2609d);
                        abstractC2610e.n(c2609d.f32925b != 0);
                    }
                    if (O013 == i26) {
                        return O013;
                    }
                    throw F.f();
                }
                if (i13 == 0) {
                    AbstractC2610e abstractC2610e2 = (AbstractC2610e) d8;
                    int Q03 = androidx.room.I.Q0(bArr, i10, c2609d);
                    abstractC2610e2.n(c2609d.f32925b != 0);
                    while (Q03 < i11) {
                        int O014 = androidx.room.I.O0(bArr, Q03, c2609d);
                        if (i12 != c2609d.f32924a) {
                            return Q03;
                        }
                        Q03 = androidx.room.I.Q0(bArr, O014, c2609d);
                        abstractC2610e2.n(c2609d.f32925b != 0);
                    }
                    return Q03;
                }
                return i10;
            case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                if (i13 == 2) {
                    if ((j10 & 536870912) == 0) {
                        int O015 = androidx.room.I.O0(bArr, i10, c2609d);
                        int i27 = c2609d.f32924a;
                        if (i27 < 0) {
                            throw F.d();
                        }
                        if (i27 == 0) {
                            d8.add("");
                        } else {
                            d8.add(new String(bArr, O015, i27, E.f32870b));
                            O015 += i27;
                        }
                        while (O015 < i11) {
                            int O016 = androidx.room.I.O0(bArr, O015, c2609d);
                            if (i12 != c2609d.f32924a) {
                                return O015;
                            }
                            O015 = androidx.room.I.O0(bArr, O016, c2609d);
                            int i28 = c2609d.f32924a;
                            if (i28 < 0) {
                                throw F.d();
                            }
                            if (i28 == 0) {
                                d8.add("");
                            } else {
                                d8.add(new String(bArr, O015, i28, E.f32870b));
                                O015 += i28;
                            }
                        }
                        return O015;
                    }
                    int O017 = androidx.room.I.O0(bArr, i10, c2609d);
                    int i29 = c2609d.f32924a;
                    if (i29 < 0) {
                        throw F.d();
                    }
                    if (i29 == 0) {
                        d8.add("");
                    } else {
                        int i30 = O017 + i29;
                        if (!t0.f32975a.n0(O017, i30, bArr)) {
                            throw F.a();
                        }
                        d8.add(new String(bArr, O017, i29, E.f32870b));
                        O017 = i30;
                    }
                    while (O017 < i11) {
                        int O018 = androidx.room.I.O0(bArr, O017, c2609d);
                        if (i12 != c2609d.f32924a) {
                            return O017;
                        }
                        O017 = androidx.room.I.O0(bArr, O018, c2609d);
                        int i31 = c2609d.f32924a;
                        if (i31 < 0) {
                            throw F.d();
                        }
                        if (i31 == 0) {
                            d8.add("");
                        } else {
                            int i32 = O017 + i31;
                            if (!t0.f32975a.n0(O017, i32, bArr)) {
                                throw F.a();
                            }
                            d8.add(new String(bArr, O017, i31, E.f32870b));
                            O017 = i32;
                        }
                    }
                    return O017;
                }
                return i10;
            case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                if (i13 == 2) {
                    return androidx.room.I.I0(o(i14), i12, bArr, i10, i11, d8, c2609d);
                }
                return i10;
            case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                if (i13 == 2) {
                    int O019 = androidx.room.I.O0(bArr, i10, c2609d);
                    int i33 = c2609d.f32924a;
                    if (i33 < 0) {
                        throw F.d();
                    }
                    if (i33 > bArr.length - O019) {
                        throw F.f();
                    }
                    if (i33 == 0) {
                        d8.add(AbstractC2615j.f32940b);
                    } else {
                        d8.add(AbstractC2615j.r(O019, i33, bArr));
                        O019 += i33;
                    }
                    while (O019 < i11) {
                        int O020 = androidx.room.I.O0(bArr, O019, c2609d);
                        if (i12 != c2609d.f32924a) {
                            return O019;
                        }
                        O019 = androidx.room.I.O0(bArr, O020, c2609d);
                        int i34 = c2609d.f32924a;
                        if (i34 < 0) {
                            throw F.d();
                        }
                        if (i34 > bArr.length - O019) {
                            throw F.f();
                        }
                        if (i34 == 0) {
                            d8.add(AbstractC2615j.f32940b);
                        } else {
                            d8.add(AbstractC2615j.r(O019, i34, bArr));
                            O019 += i34;
                        }
                    }
                    return O019;
                }
                return i10;
            case AvailableCode.USER_ALREADY_KNOWS_SERVICE_UNAVAILABLE /* 30 */:
            case 44:
                if (i13 != 2) {
                    if (i13 == 0) {
                        P02 = androidx.room.I.P0(i12, bArr, i10, i11, d8, c2609d);
                    }
                    return i10;
                }
                B b11 = (B) d8;
                P02 = androidx.room.I.O0(bArr, i10, c2609d);
                int i35 = c2609d.f32924a + P02;
                while (P02 < i35) {
                    P02 = androidx.room.I.O0(bArr, P02, c2609d);
                    b11.n(c2609d.f32924a);
                }
                if (P02 != i35) {
                    throw F.f();
                }
                A a2 = (A) obj;
                i0 i0Var = a2.unknownFields;
                if (i0Var == i0.f32934f) {
                    i0Var = null;
                }
                m(i14);
                Class cls = f0.f32929a;
                if (i0Var != null) {
                    a2.unknownFields = i0Var;
                }
                return P02;
            case BuildConfig.TARGET_SDK_VERSION /* 33 */:
            case 47:
                if (i13 == 2) {
                    B b12 = (B) d8;
                    int O021 = androidx.room.I.O0(bArr, i10, c2609d);
                    int i36 = c2609d.f32924a + O021;
                    while (O021 < i36) {
                        O021 = androidx.room.I.O0(bArr, O021, c2609d);
                        b12.n(com.google.android.gms.internal.measurement.Y.a(c2609d.f32924a));
                    }
                    if (O021 == i36) {
                        return O021;
                    }
                    throw F.f();
                }
                if (i13 == 0) {
                    B b13 = (B) d8;
                    int O022 = androidx.room.I.O0(bArr, i10, c2609d);
                    b13.n(com.google.android.gms.internal.measurement.Y.a(c2609d.f32924a));
                    while (O022 < i11) {
                        int O023 = androidx.room.I.O0(bArr, O022, c2609d);
                        if (i12 != c2609d.f32924a) {
                            return O022;
                        }
                        O022 = androidx.room.I.O0(bArr, O023, c2609d);
                        b13.n(com.google.android.gms.internal.measurement.Y.a(c2609d.f32924a));
                    }
                    return O022;
                }
                return i10;
            case 34:
            case 48:
                if (i13 == 2) {
                    M m11 = (M) d8;
                    int O024 = androidx.room.I.O0(bArr, i10, c2609d);
                    int i37 = c2609d.f32924a + O024;
                    while (O024 < i37) {
                        O024 = androidx.room.I.Q0(bArr, O024, c2609d);
                        m11.n(com.google.android.gms.internal.measurement.Y.b(c2609d.f32925b));
                    }
                    if (O024 == i37) {
                        return O024;
                    }
                    throw F.f();
                }
                if (i13 == 0) {
                    M m12 = (M) d8;
                    int Q04 = androidx.room.I.Q0(bArr, i10, c2609d);
                    m12.n(com.google.android.gms.internal.measurement.Y.b(c2609d.f32925b));
                    while (Q04 < i11) {
                        int O025 = androidx.room.I.O0(bArr, Q04, c2609d);
                        if (i12 != c2609d.f32924a) {
                            return Q04;
                        }
                        Q04 = androidx.room.I.Q0(bArr, O025, c2609d);
                        m12.n(com.google.android.gms.internal.measurement.Y.b(c2609d.f32925b));
                    }
                    return Q04;
                }
                return i10;
            case 49:
                if (i13 == 3) {
                    e0 o3 = o(i14);
                    int i38 = (i12 & (-8)) | 4;
                    int E02 = androidx.room.I.E0(o3, bArr, i10, i11, i38, c2609d);
                    e0 e0Var = o3;
                    d8.add(c2609d.f32926c);
                    while (E02 < i11) {
                        int O026 = androidx.room.I.O0(bArr, E02, c2609d);
                        if (i12 != c2609d.f32924a) {
                            return E02;
                        }
                        e0 e0Var2 = e0Var;
                        E02 = androidx.room.I.E0(e0Var2, bArr, O026, i11, i38, c2609d);
                        d8.add(c2609d.f32926c);
                        e0Var = e0Var2;
                    }
                    return E02;
                }
                return i10;
            default:
                return i10;
        }
    }

    public final void H(Object obj, int i10, d0 d0Var) {
        if ((536870912 & i10) != 0) {
            q0.p(i10 & 1048575, obj, d0Var.K());
        } else if (this.f32899f) {
            q0.p(i10 & 1048575, obj, d0Var.B());
        } else {
            q0.p(i10 & 1048575, obj, d0Var.o());
        }
    }

    public final void J(int i10, Object obj) {
        int i11 = this.f32894a[i10 + 2];
        long j10 = 1048575 & i11;
        if (j10 == 1048575) {
            return;
        }
        q0.n(j10, (1 << (i11 >>> 20)) | q0.f32967c.g(j10, obj), obj);
    }

    public final void K(int i10, int i11, Object obj) {
        q0.n(this.f32894a[i11 + 2] & 1048575, i10, obj);
    }

    public final int L(int i10, int i11) {
        int[] iArr = this.f32894a;
        int length = (iArr.length / 3) - 1;
        while (i11 <= length) {
            int i12 = (length + i11) >>> 1;
            int i13 = i12 * 3;
            int i14 = iArr[i13];
            if (i10 == i14) {
                return i13;
            }
            if (i10 < i14) {
                length = i12 - 1;
            } else {
                i11 = i12 + 1;
            }
        }
        return -1;
    }

    public final int N(int i10) {
        return this.f32894a[i10 + 1];
    }

    public final void O(Object obj, C2620o c2620o) {
        int i10;
        int i11;
        int i12;
        int[] iArr = this.f32894a;
        int length = iArr.length;
        Unsafe unsafe = f32893p;
        int i13 = 1048575;
        int i14 = 0;
        for (int i15 = 0; i15 < length; i15 = i12 + 3) {
            int N4 = N(i15);
            int i16 = iArr[i15];
            int M8 = M(N4);
            if (M8 <= 17) {
                int i17 = iArr[i15 + 2];
                i10 = 1048575;
                int i18 = i17 & 1048575;
                if (i18 != i13) {
                    i14 = unsafe.getInt(obj, i18);
                    i13 = i18;
                }
                i11 = 1 << (i17 >>> 20);
            } else {
                i10 = 1048575;
                i11 = 0;
            }
            int i19 = i15;
            long j10 = N4 & i10;
            switch (M8) {
                case 0:
                    i12 = i19;
                    if ((i11 & i14) != 0) {
                        double e10 = q0.f32967c.e(j10, obj);
                        C2618m c2618m = (C2618m) c2620o.f32962a;
                        c2618m.getClass();
                        c2618m.l1(i16, Double.doubleToRawLongBits(e10));
                        continue;
                    }
                case 1:
                    i12 = i19;
                    if ((i11 & i14) != 0) {
                        float f6 = q0.f32967c.f(j10, obj);
                        C2618m c2618m2 = (C2618m) c2620o.f32962a;
                        c2618m2.getClass();
                        c2618m2.j1(i16, Float.floatToRawIntBits(f6));
                    } else {
                        continue;
                    }
                case 2:
                    i12 = i19;
                    if ((i11 & i14) != 0) {
                        ((C2618m) c2620o.f32962a).q1(i16, unsafe.getLong(obj, j10));
                    } else {
                        continue;
                    }
                case 3:
                    i12 = i19;
                    if ((i11 & i14) != 0) {
                        ((C2618m) c2620o.f32962a).q1(i16, unsafe.getLong(obj, j10));
                    } else {
                        continue;
                    }
                case 4:
                    i12 = i19;
                    if ((i11 & i14) != 0) {
                        int i20 = unsafe.getInt(obj, j10);
                        C2618m c2618m3 = (C2618m) c2620o.f32962a;
                        c2618m3.o1(i16, 0);
                        c2618m3.n1(i20);
                    }
                    break;
                case 5:
                    i12 = i19;
                    if ((i11 & i14) != 0) {
                        ((C2618m) c2620o.f32962a).l1(i16, unsafe.getLong(obj, j10));
                        break;
                    }
                    break;
                case 6:
                    i12 = i19;
                    if ((i11 & i14) != 0) {
                        ((C2618m) c2620o.f32962a).j1(i16, unsafe.getInt(obj, j10));
                        break;
                    }
                    break;
                case 7:
                    i12 = i19;
                    if ((i11 & i14) != 0) {
                        boolean c2 = q0.f32967c.c(j10, obj);
                        C2618m c2618m4 = (C2618m) c2620o.f32962a;
                        c2618m4.o1(i16, 0);
                        c2618m4.h1(c2 ? (byte) 1 : (byte) 0);
                        break;
                    }
                    break;
                case 8:
                    i12 = i19;
                    if ((i11 & i14) != 0) {
                        P(i16, unsafe.getObject(obj, j10), c2620o);
                        break;
                    }
                    break;
                case 9:
                    i12 = i19;
                    if ((i11 & i14) != 0) {
                        c2620o.c(i16, unsafe.getObject(obj, j10), o(i12));
                        break;
                    }
                    break;
                case 10:
                    i12 = i19;
                    if ((i11 & i14) != 0) {
                        c2620o.a(i16, (AbstractC2615j) unsafe.getObject(obj, j10));
                        break;
                    }
                    break;
                case 11:
                    i12 = i19;
                    if ((i11 & i14) != 0) {
                        int i21 = unsafe.getInt(obj, j10);
                        C2618m c2618m5 = (C2618m) c2620o.f32962a;
                        c2618m5.o1(i16, 0);
                        c2618m5.p1(i21);
                        break;
                    }
                    break;
                case 12:
                    i12 = i19;
                    if ((i11 & i14) != 0) {
                        int i22 = unsafe.getInt(obj, j10);
                        C2618m c2618m6 = (C2618m) c2620o.f32962a;
                        c2618m6.o1(i16, 0);
                        c2618m6.n1(i22);
                    }
                    break;
                case 13:
                    i12 = i19;
                    if ((i11 & i14) != 0) {
                        ((C2618m) c2620o.f32962a).j1(i16, unsafe.getInt(obj, j10));
                        break;
                    }
                    break;
                case 14:
                    i12 = i19;
                    if ((i11 & i14) != 0) {
                        ((C2618m) c2620o.f32962a).l1(i16, unsafe.getLong(obj, j10));
                        break;
                    }
                    break;
                case 15:
                    i12 = i19;
                    if ((i11 & i14) != 0) {
                        int i23 = unsafe.getInt(obj, j10);
                        C2618m c2618m7 = (C2618m) c2620o.f32962a;
                        c2618m7.o1(i16, 0);
                        c2618m7.p1((i23 >> 31) ^ (i23 << 1));
                        break;
                    }
                    break;
                case 16:
                    i12 = i19;
                    if ((i11 & i14) != 0) {
                        long j11 = unsafe.getLong(obj, j10);
                        ((C2618m) c2620o.f32962a).q1(i16, (j11 << 1) ^ (j11 >> 63));
                        break;
                    }
                    break;
                case 17:
                    i12 = i19;
                    if ((i11 & i14) != 0) {
                        c2620o.b(i16, unsafe.getObject(obj, j10), o(i12));
                        break;
                    }
                    break;
                case 18:
                    i12 = i19;
                    f0.A(iArr[i12], (List) unsafe.getObject(obj, j10), c2620o, false);
                    break;
                case 19:
                    i12 = i19;
                    f0.E(iArr[i12], (List) unsafe.getObject(obj, j10), c2620o, false);
                    continue;
                case 20:
                    i12 = i19;
                    f0.H(iArr[i12], (List) unsafe.getObject(obj, j10), c2620o, false);
                    continue;
                case 21:
                    i12 = i19;
                    f0.P(iArr[i12], (List) unsafe.getObject(obj, j10), c2620o, false);
                    continue;
                case 22:
                    i12 = i19;
                    f0.G(iArr[i12], (List) unsafe.getObject(obj, j10), c2620o, false);
                    continue;
                case 23:
                    i12 = i19;
                    f0.D(iArr[i12], (List) unsafe.getObject(obj, j10), c2620o, false);
                    continue;
                case BuildConfig.MIN_SDK_VERSION /* 24 */:
                    i12 = i19;
                    f0.C(iArr[i12], (List) unsafe.getObject(obj, j10), c2620o, false);
                    continue;
                case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                    i12 = i19;
                    f0.y(iArr[i12], (List) unsafe.getObject(obj, j10), c2620o, false);
                    continue;
                case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                    i12 = i19;
                    f0.N(iArr[i12], (List) unsafe.getObject(obj, j10), c2620o);
                    break;
                case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                    i12 = i19;
                    f0.I(iArr[i12], (List) unsafe.getObject(obj, j10), c2620o, o(i12));
                    break;
                case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                    i12 = i19;
                    f0.z(iArr[i12], (List) unsafe.getObject(obj, j10), c2620o);
                    break;
                case AvailableCode.HMS_IS_SPOOF /* 29 */:
                    i12 = i19;
                    f0.O(iArr[i12], (List) unsafe.getObject(obj, j10), c2620o, false);
                    break;
                case AvailableCode.USER_ALREADY_KNOWS_SERVICE_UNAVAILABLE /* 30 */:
                    i12 = i19;
                    f0.B(iArr[i12], (List) unsafe.getObject(obj, j10), c2620o, false);
                    continue;
                case AvailableCode.CURRENT_SHOWING_SERVICE_UNAVAILABLE /* 31 */:
                    i12 = i19;
                    f0.J(iArr[i12], (List) unsafe.getObject(obj, j10), c2620o, false);
                    continue;
                case MaterialButton.ICON_GRAVITY_TEXT_TOP /* 32 */:
                    i12 = i19;
                    f0.K(iArr[i12], (List) unsafe.getObject(obj, j10), c2620o, false);
                    continue;
                case BuildConfig.TARGET_SDK_VERSION /* 33 */:
                    i12 = i19;
                    f0.L(iArr[i12], (List) unsafe.getObject(obj, j10), c2620o, false);
                    continue;
                case 34:
                    i12 = i19;
                    f0.M(iArr[i12], (List) unsafe.getObject(obj, j10), c2620o, false);
                    continue;
                case 35:
                    i12 = i19;
                    f0.A(iArr[i12], (List) unsafe.getObject(obj, j10), c2620o, true);
                    break;
                case 36:
                    i12 = i19;
                    f0.E(iArr[i12], (List) unsafe.getObject(obj, j10), c2620o, true);
                    break;
                case 37:
                    i12 = i19;
                    f0.H(iArr[i12], (List) unsafe.getObject(obj, j10), c2620o, true);
                    break;
                case 38:
                    i12 = i19;
                    f0.P(iArr[i12], (List) unsafe.getObject(obj, j10), c2620o, true);
                    break;
                case 39:
                    i12 = i19;
                    f0.G(iArr[i12], (List) unsafe.getObject(obj, j10), c2620o, true);
                    break;
                case 40:
                    i12 = i19;
                    f0.D(iArr[i12], (List) unsafe.getObject(obj, j10), c2620o, true);
                    break;
                case 41:
                    i12 = i19;
                    f0.C(iArr[i12], (List) unsafe.getObject(obj, j10), c2620o, true);
                    break;
                case 42:
                    i12 = i19;
                    f0.y(iArr[i12], (List) unsafe.getObject(obj, j10), c2620o, true);
                    break;
                case 43:
                    i12 = i19;
                    f0.O(iArr[i12], (List) unsafe.getObject(obj, j10), c2620o, true);
                    break;
                case 44:
                    i12 = i19;
                    f0.B(iArr[i12], (List) unsafe.getObject(obj, j10), c2620o, true);
                    break;
                case 45:
                    i12 = i19;
                    f0.J(iArr[i12], (List) unsafe.getObject(obj, j10), c2620o, true);
                    break;
                case 46:
                    i12 = i19;
                    f0.K(iArr[i12], (List) unsafe.getObject(obj, j10), c2620o, true);
                    break;
                case 47:
                    i12 = i19;
                    f0.L(iArr[i12], (List) unsafe.getObject(obj, j10), c2620o, true);
                    break;
                case 48:
                    i12 = i19;
                    f0.M(iArr[i12], (List) unsafe.getObject(obj, j10), c2620o, true);
                    break;
                case 49:
                    i12 = i19;
                    f0.F(iArr[i12], (List) unsafe.getObject(obj, j10), c2620o, o(i12));
                    break;
                case 50:
                    i12 = i19;
                    if (unsafe.getObject(obj, j10) != null) {
                        Object n = n(i12);
                        this.n.getClass();
                        A.B.u(n);
                        throw null;
                    }
                    break;
                case 51:
                    i12 = i19;
                    if (s(i16, i12, obj)) {
                        double doubleValue = ((Double) q0.f32967c.i(j10, obj)).doubleValue();
                        C2618m c2618m8 = (C2618m) c2620o.f32962a;
                        c2618m8.getClass();
                        c2618m8.l1(i16, Double.doubleToRawLongBits(doubleValue));
                        break;
                    }
                    break;
                case 52:
                    i12 = i19;
                    if (s(i16, i12, obj)) {
                        float floatValue = ((Float) q0.f32967c.i(j10, obj)).floatValue();
                        C2618m c2618m9 = (C2618m) c2620o.f32962a;
                        c2618m9.getClass();
                        c2618m9.j1(i16, Float.floatToRawIntBits(floatValue));
                        break;
                    }
                    break;
                case 53:
                    i12 = i19;
                    if (s(i16, i12, obj)) {
                        ((C2618m) c2620o.f32962a).q1(i16, B(j10, obj));
                        break;
                    }
                    break;
                case 54:
                    i12 = i19;
                    if (s(i16, i12, obj)) {
                        ((C2618m) c2620o.f32962a).q1(i16, B(j10, obj));
                        break;
                    }
                    break;
                case 55:
                    i12 = i19;
                    if (s(i16, i12, obj)) {
                        int A9 = A(j10, obj);
                        C2618m c2618m10 = (C2618m) c2620o.f32962a;
                        c2618m10.o1(i16, 0);
                        c2618m10.n1(A9);
                        break;
                    }
                    break;
                case 56:
                    i12 = i19;
                    if (s(i16, i12, obj)) {
                        ((C2618m) c2620o.f32962a).l1(i16, B(j10, obj));
                        break;
                    }
                    break;
                case 57:
                    i12 = i19;
                    if (s(i16, i12, obj)) {
                        ((C2618m) c2620o.f32962a).j1(i16, A(j10, obj));
                        break;
                    }
                    break;
                case 58:
                    i12 = i19;
                    if (s(i16, i12, obj)) {
                        boolean booleanValue = ((Boolean) q0.f32967c.i(j10, obj)).booleanValue();
                        C2618m c2618m11 = (C2618m) c2620o.f32962a;
                        c2618m11.o1(i16, 0);
                        c2618m11.h1(booleanValue ? (byte) 1 : (byte) 0);
                        break;
                    }
                    break;
                case 59:
                    i12 = i19;
                    if (s(i16, i12, obj)) {
                        P(i16, unsafe.getObject(obj, j10), c2620o);
                        break;
                    }
                    break;
                case 60:
                    i12 = i19;
                    if (s(i16, i12, obj)) {
                        c2620o.c(i16, unsafe.getObject(obj, j10), o(i12));
                        break;
                    }
                    break;
                case 61:
                    i12 = i19;
                    if (s(i16, i12, obj)) {
                        c2620o.a(i16, (AbstractC2615j) unsafe.getObject(obj, j10));
                        break;
                    }
                    break;
                case 62:
                    i12 = i19;
                    if (s(i16, i12, obj)) {
                        int A10 = A(j10, obj);
                        C2618m c2618m12 = (C2618m) c2620o.f32962a;
                        c2618m12.o1(i16, 0);
                        c2618m12.p1(A10);
                        break;
                    }
                    break;
                case 63:
                    i12 = i19;
                    if (s(i16, i12, obj)) {
                        int A11 = A(j10, obj);
                        C2618m c2618m13 = (C2618m) c2620o.f32962a;
                        c2618m13.o1(i16, 0);
                        c2618m13.n1(A11);
                    }
                    break;
                case 64:
                    i12 = i19;
                    if (s(i16, i12, obj)) {
                        ((C2618m) c2620o.f32962a).j1(i16, A(j10, obj));
                        break;
                    }
                    break;
                case 65:
                    i12 = i19;
                    if (s(i16, i12, obj)) {
                        ((C2618m) c2620o.f32962a).l1(i16, B(j10, obj));
                        break;
                    }
                    break;
                case 66:
                    i12 = i19;
                    if (s(i16, i12, obj)) {
                        int A12 = A(j10, obj);
                        C2618m c2618m14 = (C2618m) c2620o.f32962a;
                        c2618m14.o1(i16, 0);
                        c2618m14.p1((A12 >> 31) ^ (A12 << 1));
                        break;
                    }
                    break;
                case 67:
                    i12 = i19;
                    if (s(i16, i12, obj)) {
                        long B10 = B(j10, obj);
                        ((C2618m) c2620o.f32962a).q1(i16, (B10 << 1) ^ (B10 >> 63));
                        break;
                    }
                    break;
                case 68:
                    i12 = i19;
                    if (s(i16, i12, obj)) {
                        c2620o.b(i16, unsafe.getObject(obj, j10), o(i12));
                        break;
                    }
                    break;
                default:
                    i12 = i19;
                    break;
            }
        }
        ((j0) this.m).getClass();
        ((A) obj).unknownFields.d(c2620o);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.e0
    public final void a(Object obj) {
        int[] iArr;
        int i10;
        int i11 = this.f32902i;
        while (true) {
            iArr = this.f32901h;
            i10 = this.f32903j;
            if (i11 >= i10) {
                break;
            }
            long N4 = N(iArr[i11]) & 1048575;
            Object i12 = q0.f32967c.i(N4, obj);
            if (i12 != null) {
                this.n.getClass();
                ((O) i12).e();
                q0.p(N4, obj, i12);
            }
            i11++;
        }
        int length = iArr.length;
        while (i10 < length) {
            this.f32905l.a(iArr[i10], obj);
            i10++;
        }
        ((j0) this.m).getClass();
        ((A) obj).unknownFields.f32939e = false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x00ee, code lost:
    
        return false;
     */
    @Override // com.google.crypto.tink.shaded.protobuf.e0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean b(java.lang.Object r14) {
        /*
            Method dump skipped, instructions count: 244
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.crypto.tink.shaded.protobuf.U.b(java.lang.Object):boolean");
    }

    @Override // com.google.crypto.tink.shaded.protobuf.e0
    public final Object c() {
        this.f32904k.getClass();
        return ((A) this.f32898e).f(4);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.e0
    public final void d(Object obj, C2620o c2620o) {
        c2620o.getClass();
        C2618m c2618m = (C2618m) c2620o.f32962a;
        if (!this.f32900g) {
            O(obj, c2620o);
            return;
        }
        int[] iArr = this.f32894a;
        int length = iArr.length;
        for (int i10 = 0; i10 < length; i10 += 3) {
            int N4 = N(i10);
            int i11 = iArr[i10];
            switch (M(N4)) {
                case 0:
                    if (r(i10, obj)) {
                        double e10 = q0.f32967c.e(N4 & 1048575, obj);
                        c2618m.getClass();
                        c2618m.l1(i11, Double.doubleToRawLongBits(e10));
                        break;
                    } else {
                        break;
                    }
                case 1:
                    if (r(i10, obj)) {
                        float f6 = q0.f32967c.f(N4 & 1048575, obj);
                        c2618m.getClass();
                        c2618m.j1(i11, Float.floatToRawIntBits(f6));
                        break;
                    } else {
                        break;
                    }
                case 2:
                    if (r(i10, obj)) {
                        c2618m.q1(i11, q0.f32967c.h(N4 & 1048575, obj));
                        break;
                    } else {
                        break;
                    }
                case 3:
                    if (r(i10, obj)) {
                        c2618m.q1(i11, q0.f32967c.h(N4 & 1048575, obj));
                        break;
                    } else {
                        break;
                    }
                case 4:
                    if (r(i10, obj)) {
                        int g8 = q0.f32967c.g(N4 & 1048575, obj);
                        c2618m.o1(i11, 0);
                        c2618m.n1(g8);
                        break;
                    } else {
                        break;
                    }
                case 5:
                    if (r(i10, obj)) {
                        c2618m.l1(i11, q0.f32967c.h(N4 & 1048575, obj));
                        break;
                    } else {
                        break;
                    }
                case 6:
                    if (r(i10, obj)) {
                        c2618m.j1(i11, q0.f32967c.g(N4 & 1048575, obj));
                        break;
                    } else {
                        break;
                    }
                case 7:
                    if (r(i10, obj)) {
                        boolean c2 = q0.f32967c.c(N4 & 1048575, obj);
                        c2618m.o1(i11, 0);
                        c2618m.h1(c2 ? (byte) 1 : (byte) 0);
                        break;
                    } else {
                        break;
                    }
                case 8:
                    if (r(i10, obj)) {
                        P(i11, q0.f32967c.i(N4 & 1048575, obj), c2620o);
                        break;
                    } else {
                        break;
                    }
                case 9:
                    if (r(i10, obj)) {
                        c2620o.c(i11, q0.f32967c.i(N4 & 1048575, obj), o(i10));
                        break;
                    } else {
                        break;
                    }
                case 10:
                    if (r(i10, obj)) {
                        c2620o.a(i11, (AbstractC2615j) q0.f32967c.i(N4 & 1048575, obj));
                        break;
                    } else {
                        break;
                    }
                case 11:
                    if (r(i10, obj)) {
                        int g9 = q0.f32967c.g(N4 & 1048575, obj);
                        c2618m.o1(i11, 0);
                        c2618m.p1(g9);
                        break;
                    } else {
                        break;
                    }
                case 12:
                    if (r(i10, obj)) {
                        int g10 = q0.f32967c.g(N4 & 1048575, obj);
                        c2618m.o1(i11, 0);
                        c2618m.n1(g10);
                        break;
                    } else {
                        break;
                    }
                case 13:
                    if (r(i10, obj)) {
                        c2618m.j1(i11, q0.f32967c.g(N4 & 1048575, obj));
                        break;
                    } else {
                        break;
                    }
                case 14:
                    if (r(i10, obj)) {
                        c2618m.l1(i11, q0.f32967c.h(N4 & 1048575, obj));
                        break;
                    } else {
                        break;
                    }
                case 15:
                    if (r(i10, obj)) {
                        int g11 = q0.f32967c.g(N4 & 1048575, obj);
                        c2618m.o1(i11, 0);
                        c2618m.p1((g11 >> 31) ^ (g11 << 1));
                        break;
                    } else {
                        break;
                    }
                case 16:
                    if (r(i10, obj)) {
                        long h6 = q0.f32967c.h(N4 & 1048575, obj);
                        c2618m.q1(i11, (h6 >> 63) ^ (h6 << 1));
                        break;
                    } else {
                        break;
                    }
                case 17:
                    if (r(i10, obj)) {
                        c2620o.b(i11, q0.f32967c.i(N4 & 1048575, obj), o(i10));
                        break;
                    } else {
                        break;
                    }
                case 18:
                    f0.A(iArr[i10], (List) q0.f32967c.i(N4 & 1048575, obj), c2620o, false);
                    break;
                case 19:
                    f0.E(iArr[i10], (List) q0.f32967c.i(N4 & 1048575, obj), c2620o, false);
                    break;
                case 20:
                    f0.H(iArr[i10], (List) q0.f32967c.i(N4 & 1048575, obj), c2620o, false);
                    break;
                case 21:
                    f0.P(iArr[i10], (List) q0.f32967c.i(N4 & 1048575, obj), c2620o, false);
                    break;
                case 22:
                    f0.G(iArr[i10], (List) q0.f32967c.i(N4 & 1048575, obj), c2620o, false);
                    break;
                case 23:
                    f0.D(iArr[i10], (List) q0.f32967c.i(N4 & 1048575, obj), c2620o, false);
                    break;
                case BuildConfig.MIN_SDK_VERSION /* 24 */:
                    f0.C(iArr[i10], (List) q0.f32967c.i(N4 & 1048575, obj), c2620o, false);
                    break;
                case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                    f0.y(iArr[i10], (List) q0.f32967c.i(N4 & 1048575, obj), c2620o, false);
                    break;
                case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                    f0.N(iArr[i10], (List) q0.f32967c.i(N4 & 1048575, obj), c2620o);
                    break;
                case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                    f0.I(iArr[i10], (List) q0.f32967c.i(N4 & 1048575, obj), c2620o, o(i10));
                    break;
                case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                    f0.z(iArr[i10], (List) q0.f32967c.i(N4 & 1048575, obj), c2620o);
                    break;
                case AvailableCode.HMS_IS_SPOOF /* 29 */:
                    f0.O(iArr[i10], (List) q0.f32967c.i(N4 & 1048575, obj), c2620o, false);
                    break;
                case AvailableCode.USER_ALREADY_KNOWS_SERVICE_UNAVAILABLE /* 30 */:
                    f0.B(iArr[i10], (List) q0.f32967c.i(N4 & 1048575, obj), c2620o, false);
                    break;
                case AvailableCode.CURRENT_SHOWING_SERVICE_UNAVAILABLE /* 31 */:
                    f0.J(iArr[i10], (List) q0.f32967c.i(N4 & 1048575, obj), c2620o, false);
                    break;
                case MaterialButton.ICON_GRAVITY_TEXT_TOP /* 32 */:
                    f0.K(iArr[i10], (List) q0.f32967c.i(N4 & 1048575, obj), c2620o, false);
                    break;
                case BuildConfig.TARGET_SDK_VERSION /* 33 */:
                    f0.L(iArr[i10], (List) q0.f32967c.i(N4 & 1048575, obj), c2620o, false);
                    break;
                case 34:
                    f0.M(iArr[i10], (List) q0.f32967c.i(N4 & 1048575, obj), c2620o, false);
                    break;
                case 35:
                    f0.A(iArr[i10], (List) q0.f32967c.i(N4 & 1048575, obj), c2620o, true);
                    break;
                case 36:
                    f0.E(iArr[i10], (List) q0.f32967c.i(N4 & 1048575, obj), c2620o, true);
                    break;
                case 37:
                    f0.H(iArr[i10], (List) q0.f32967c.i(N4 & 1048575, obj), c2620o, true);
                    break;
                case 38:
                    f0.P(iArr[i10], (List) q0.f32967c.i(N4 & 1048575, obj), c2620o, true);
                    break;
                case 39:
                    f0.G(iArr[i10], (List) q0.f32967c.i(N4 & 1048575, obj), c2620o, true);
                    break;
                case 40:
                    f0.D(iArr[i10], (List) q0.f32967c.i(N4 & 1048575, obj), c2620o, true);
                    break;
                case 41:
                    f0.C(iArr[i10], (List) q0.f32967c.i(N4 & 1048575, obj), c2620o, true);
                    break;
                case 42:
                    f0.y(iArr[i10], (List) q0.f32967c.i(N4 & 1048575, obj), c2620o, true);
                    break;
                case 43:
                    f0.O(iArr[i10], (List) q0.f32967c.i(N4 & 1048575, obj), c2620o, true);
                    break;
                case 44:
                    f0.B(iArr[i10], (List) q0.f32967c.i(N4 & 1048575, obj), c2620o, true);
                    break;
                case 45:
                    f0.J(iArr[i10], (List) q0.f32967c.i(N4 & 1048575, obj), c2620o, true);
                    break;
                case 46:
                    f0.K(iArr[i10], (List) q0.f32967c.i(N4 & 1048575, obj), c2620o, true);
                    break;
                case 47:
                    f0.L(iArr[i10], (List) q0.f32967c.i(N4 & 1048575, obj), c2620o, true);
                    break;
                case 48:
                    f0.M(iArr[i10], (List) q0.f32967c.i(N4 & 1048575, obj), c2620o, true);
                    break;
                case 49:
                    f0.F(iArr[i10], (List) q0.f32967c.i(N4 & 1048575, obj), c2620o, o(i10));
                    break;
                case 50:
                    if (q0.f32967c.i(N4 & 1048575, obj) != null) {
                        Object n = n(i10);
                        this.n.getClass();
                        A.B.u(n);
                        throw null;
                    }
                    break;
                case 51:
                    if (s(i11, i10, obj)) {
                        double doubleValue = ((Double) q0.f32967c.i(N4 & 1048575, obj)).doubleValue();
                        c2618m.getClass();
                        c2618m.l1(i11, Double.doubleToRawLongBits(doubleValue));
                        break;
                    } else {
                        break;
                    }
                case 52:
                    if (s(i11, i10, obj)) {
                        float floatValue = ((Float) q0.f32967c.i(N4 & 1048575, obj)).floatValue();
                        c2618m.getClass();
                        c2618m.j1(i11, Float.floatToRawIntBits(floatValue));
                        break;
                    } else {
                        break;
                    }
                case 53:
                    if (s(i11, i10, obj)) {
                        c2618m.q1(i11, B(N4 & 1048575, obj));
                        break;
                    } else {
                        break;
                    }
                case 54:
                    if (s(i11, i10, obj)) {
                        c2618m.q1(i11, B(N4 & 1048575, obj));
                        break;
                    } else {
                        break;
                    }
                case 55:
                    if (s(i11, i10, obj)) {
                        int A9 = A(N4 & 1048575, obj);
                        c2618m.o1(i11, 0);
                        c2618m.n1(A9);
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (s(i11, i10, obj)) {
                        c2618m.l1(i11, B(N4 & 1048575, obj));
                        break;
                    } else {
                        break;
                    }
                case 57:
                    if (s(i11, i10, obj)) {
                        c2618m.j1(i11, A(N4 & 1048575, obj));
                        break;
                    } else {
                        break;
                    }
                case 58:
                    if (s(i11, i10, obj)) {
                        boolean booleanValue = ((Boolean) q0.f32967c.i(N4 & 1048575, obj)).booleanValue();
                        c2618m.o1(i11, 0);
                        c2618m.h1(booleanValue ? (byte) 1 : (byte) 0);
                        break;
                    } else {
                        break;
                    }
                case 59:
                    if (s(i11, i10, obj)) {
                        P(i11, q0.f32967c.i(N4 & 1048575, obj), c2620o);
                        break;
                    } else {
                        break;
                    }
                case 60:
                    if (s(i11, i10, obj)) {
                        c2620o.c(i11, q0.f32967c.i(N4 & 1048575, obj), o(i10));
                        break;
                    } else {
                        break;
                    }
                case 61:
                    if (s(i11, i10, obj)) {
                        c2620o.a(i11, (AbstractC2615j) q0.f32967c.i(N4 & 1048575, obj));
                        break;
                    } else {
                        break;
                    }
                case 62:
                    if (s(i11, i10, obj)) {
                        int A10 = A(N4 & 1048575, obj);
                        c2618m.o1(i11, 0);
                        c2618m.p1(A10);
                        break;
                    } else {
                        break;
                    }
                case 63:
                    if (s(i11, i10, obj)) {
                        int A11 = A(N4 & 1048575, obj);
                        c2618m.o1(i11, 0);
                        c2618m.n1(A11);
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (s(i11, i10, obj)) {
                        c2618m.j1(i11, A(N4 & 1048575, obj));
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (s(i11, i10, obj)) {
                        c2618m.l1(i11, B(N4 & 1048575, obj));
                        break;
                    } else {
                        break;
                    }
                case 66:
                    if (s(i11, i10, obj)) {
                        int A12 = A(N4 & 1048575, obj);
                        c2618m.o1(i11, 0);
                        c2618m.p1((A12 >> 31) ^ (A12 << 1));
                        break;
                    } else {
                        break;
                    }
                case 67:
                    if (s(i11, i10, obj)) {
                        long B10 = B(N4 & 1048575, obj);
                        c2618m.q1(i11, (B10 >> 63) ^ (B10 << 1));
                        break;
                    } else {
                        break;
                    }
                case 68:
                    if (s(i11, i10, obj)) {
                        c2620o.b(i11, q0.f32967c.i(N4 & 1048575, obj), o(i10));
                        break;
                    } else {
                        break;
                    }
            }
        }
        ((j0) this.m).getClass();
        ((A) obj).unknownFields.d(c2620o);
    }

    @Override // com.google.crypto.tink.shaded.protobuf.e0
    public final void e(Object obj, byte[] bArr, int i10, int i11, C2609d c2609d) {
        if (this.f32900g) {
            F(obj, bArr, i10, i11, c2609d);
        } else {
            E(obj, bArr, i10, i11, 0, c2609d);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x065e A[Catch: all -> 0x005c, TryCatch #8 {all -> 0x005c, blocks: (B:246:0x0048, B:248:0x004d, B:250:0x0054, B:252:0x0060, B:239:0x0086, B:226:0x0096, B:30:0x0659, B:32:0x065e, B:34:0x0665, B:36:0x066c, B:61:0x00b4, B:64:0x00c8, B:66:0x00da, B:68:0x00ec, B:70:0x00fe), top: B:245:0x0048 }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0672 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0014 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0686 A[LOOP:2: B:51:0x0684->B:52:0x0686, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0690  */
    @Override // com.google.crypto.tink.shaded.protobuf.e0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void f(java.lang.Object r20, com.google.crypto.tink.shaded.protobuf.d0 r21, com.google.crypto.tink.shaded.protobuf.r r22) {
        /*
            Method dump skipped, instructions count: 1834
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.crypto.tink.shaded.protobuf.U.f(java.lang.Object, com.google.crypto.tink.shaded.protobuf.d0, com.google.crypto.tink.shaded.protobuf.r):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0074, code lost:
    
        if (com.google.crypto.tink.shaded.protobuf.f0.x(r5.i(r7, r12), r5.i(r7, r13)) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x008a, code lost:
    
        if (r5.h(r7, r12) == r5.h(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x009e, code lost:
    
        if (r5.g(r7, r12) == r5.g(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00b4, code lost:
    
        if (r5.h(r7, r12) == r5.h(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00c8, code lost:
    
        if (r5.g(r7, r12) == r5.g(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00dc, code lost:
    
        if (r5.g(r7, r12) == r5.g(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00f0, code lost:
    
        if (r5.g(r7, r12) == r5.g(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0108, code lost:
    
        if (com.google.crypto.tink.shaded.protobuf.f0.x(r5.i(r7, r12), r5.i(r7, r13)) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0120, code lost:
    
        if (com.google.crypto.tink.shaded.protobuf.f0.x(r5.i(r7, r12), r5.i(r7, r13)) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0138, code lost:
    
        if (com.google.crypto.tink.shaded.protobuf.f0.x(r5.i(r7, r12), r5.i(r7, r13)) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x014c, code lost:
    
        if (r5.c(r7, r12) == r5.c(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0160, code lost:
    
        if (r5.g(r7, r12) == r5.g(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0176, code lost:
    
        if (r5.h(r7, r12) == r5.h(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x018a, code lost:
    
        if (r5.g(r7, r12) == r5.g(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x019f, code lost:
    
        if (r5.h(r7, r12) == r5.h(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x01b4, code lost:
    
        if (r5.h(r7, r12) == r5.h(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x01cf, code lost:
    
        if (java.lang.Float.floatToIntBits(r5.f(r7, r12)) == java.lang.Float.floatToIntBits(r5.f(r7, r13))) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x01ec, code lost:
    
        if (java.lang.Double.doubleToLongBits(r5.e(r7, r12)) == java.lang.Double.doubleToLongBits(r5.e(r7, r13))) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0039, code lost:
    
        if (com.google.crypto.tink.shaded.protobuf.f0.x(r9.i(r7, r12), r9.i(r7, r13)) != false) goto L105;
     */
    @Override // com.google.crypto.tink.shaded.protobuf.e0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean g(com.google.crypto.tink.shaded.protobuf.A r12, com.google.crypto.tink.shaded.protobuf.A r13) {
        /*
            Method dump skipped, instructions count: 666
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.crypto.tink.shaded.protobuf.U.g(com.google.crypto.tink.shaded.protobuf.A, com.google.crypto.tink.shaded.protobuf.A):boolean");
    }

    /* JADX WARN: Code restructure failed: missing block: B:103:0x0216, code lost:
    
        if (r4 != false) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00df, code lost:
    
        if (r4 != false) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00e1, code lost:
    
        r8 = 1231;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00e2, code lost:
    
        r3 = r8 + r3;
     */
    @Override // com.google.crypto.tink.shaded.protobuf.e0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int h(com.google.crypto.tink.shaded.protobuf.A r12) {
        /*
            Method dump skipped, instructions count: 796
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.crypto.tink.shaded.protobuf.U.h(com.google.crypto.tink.shaded.protobuf.A):int");
    }

    @Override // com.google.crypto.tink.shaded.protobuf.e0
    public final int i(AbstractC2606a abstractC2606a) {
        return this.f32900g ? q(abstractC2606a) : p(abstractC2606a);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.google.crypto.tink.shaded.protobuf.e0
    public final void j(A a2, A a10) {
        A a11;
        a10.getClass();
        int i10 = 0;
        while (true) {
            int[] iArr = this.f32894a;
            if (i10 >= iArr.length) {
                f0.w(this.m, a2, a10);
                return;
            }
            int N4 = N(i10);
            long j10 = 1048575 & N4;
            int i11 = iArr[i10];
            switch (M(N4)) {
                case 0:
                    if (r(i10, a10)) {
                        p0 p0Var = q0.f32967c;
                        a11 = a2;
                        p0Var.m(a11, j10, p0Var.e(j10, a10));
                        J(i10, a11);
                        break;
                    }
                    a11 = a2;
                    break;
                case 1:
                    if (r(i10, a10)) {
                        p0 p0Var2 = q0.f32967c;
                        p0Var2.n(a2, j10, p0Var2.f(j10, a10));
                        J(i10, a2);
                    }
                    a11 = a2;
                    break;
                case 2:
                    if (r(i10, a10)) {
                        q0.o(a2, j10, q0.f32967c.h(j10, a10));
                        J(i10, a2);
                    }
                    a11 = a2;
                    break;
                case 3:
                    if (r(i10, a10)) {
                        q0.o(a2, j10, q0.f32967c.h(j10, a10));
                        J(i10, a2);
                    }
                    a11 = a2;
                    break;
                case 4:
                    if (r(i10, a10)) {
                        q0.n(j10, q0.f32967c.g(j10, a10), a2);
                        J(i10, a2);
                    }
                    a11 = a2;
                    break;
                case 5:
                    if (r(i10, a10)) {
                        q0.o(a2, j10, q0.f32967c.h(j10, a10));
                        J(i10, a2);
                    }
                    a11 = a2;
                    break;
                case 6:
                    if (r(i10, a10)) {
                        q0.n(j10, q0.f32967c.g(j10, a10), a2);
                        J(i10, a2);
                    }
                    a11 = a2;
                    break;
                case 7:
                    if (r(i10, a10)) {
                        p0 p0Var3 = q0.f32967c;
                        p0Var3.k(a2, j10, p0Var3.c(j10, a10));
                        J(i10, a2);
                    }
                    a11 = a2;
                    break;
                case 8:
                    if (r(i10, a10)) {
                        q0.p(j10, a2, q0.f32967c.i(j10, a10));
                        J(i10, a2);
                    }
                    a11 = a2;
                    break;
                case 9:
                    v(i10, a2, a10);
                    a11 = a2;
                    break;
                case 10:
                    if (r(i10, a10)) {
                        q0.p(j10, a2, q0.f32967c.i(j10, a10));
                        J(i10, a2);
                    }
                    a11 = a2;
                    break;
                case 11:
                    if (r(i10, a10)) {
                        q0.n(j10, q0.f32967c.g(j10, a10), a2);
                        J(i10, a2);
                    }
                    a11 = a2;
                    break;
                case 12:
                    if (r(i10, a10)) {
                        q0.n(j10, q0.f32967c.g(j10, a10), a2);
                        J(i10, a2);
                    }
                    a11 = a2;
                    break;
                case 13:
                    if (r(i10, a10)) {
                        q0.n(j10, q0.f32967c.g(j10, a10), a2);
                        J(i10, a2);
                    }
                    a11 = a2;
                    break;
                case 14:
                    if (r(i10, a10)) {
                        q0.o(a2, j10, q0.f32967c.h(j10, a10));
                        J(i10, a2);
                    }
                    a11 = a2;
                    break;
                case 15:
                    if (r(i10, a10)) {
                        q0.n(j10, q0.f32967c.g(j10, a10), a2);
                        J(i10, a2);
                    }
                    a11 = a2;
                    break;
                case 16:
                    if (r(i10, a10)) {
                        q0.o(a2, j10, q0.f32967c.h(j10, a10));
                        J(i10, a2);
                    }
                    a11 = a2;
                    break;
                case 17:
                    v(i10, a2, a10);
                    a11 = a2;
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case BuildConfig.MIN_SDK_VERSION /* 24 */:
                case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                case AvailableCode.HMS_IS_SPOOF /* 29 */:
                case AvailableCode.USER_ALREADY_KNOWS_SERVICE_UNAVAILABLE /* 30 */:
                case AvailableCode.CURRENT_SHOWING_SERVICE_UNAVAILABLE /* 31 */:
                case MaterialButton.ICON_GRAVITY_TEXT_TOP /* 32 */:
                case BuildConfig.TARGET_SDK_VERSION /* 33 */:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case 49:
                    this.f32905l.b(j10, a2, a10);
                    a11 = a2;
                    break;
                case 50:
                    Class cls = f0.f32929a;
                    p0 p0Var4 = q0.f32967c;
                    Object i12 = p0Var4.i(j10, a2);
                    Object i13 = p0Var4.i(j10, a10);
                    this.n.getClass();
                    q0.p(j10, a2, P.b(i12, i13));
                    a11 = a2;
                    break;
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case 57:
                case 58:
                case 59:
                    if (s(i11, i10, a10)) {
                        q0.p(j10, a2, q0.f32967c.i(j10, a10));
                        K(i11, i10, a2);
                    }
                    a11 = a2;
                    break;
                case 60:
                    w(i10, a2, a10);
                    a11 = a2;
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (s(i11, i10, a10)) {
                        q0.p(j10, a2, q0.f32967c.i(j10, a10));
                        K(i11, i10, a2);
                    }
                    a11 = a2;
                    break;
                case 68:
                    w(i10, a2, a10);
                    a11 = a2;
                    break;
                default:
                    a11 = a2;
                    break;
            }
            i10 += 3;
            a2 = a11;
        }
    }

    public final boolean k(A a2, A a10, int i10) {
        return r(i10, a2) == r(i10, a10);
    }

    public final void l(int i10, Object obj, Object obj2) {
        int i11 = this.f32894a[i10];
        if (q0.f32967c.i(N(i10) & 1048575, obj) == null) {
            return;
        }
        m(i10);
    }

    public final void m(int i10) {
        A.B.u(this.f32895b[Rh.C.c(i10, 3, 2, 1)]);
    }

    public final Object n(int i10) {
        return this.f32895b[(i10 / 3) * 2];
    }

    public final e0 o(int i10) {
        int i11 = (i10 / 3) * 2;
        Object[] objArr = this.f32895b;
        e0 e0Var = (e0) objArr[i11];
        if (e0Var != null) {
            return e0Var;
        }
        e0 a2 = a0.f32911c.a((Class) objArr[i11 + 1]);
        objArr[i11] = a2;
        return a2;
    }

    public final int p(Object obj) {
        int i10;
        int e12;
        int g12;
        int e13;
        int c12;
        int a12;
        int e14;
        int d12;
        int B10;
        int i11;
        Unsafe unsafe = f32893p;
        int i12 = 1048575;
        int i13 = 1048575;
        int i14 = 0;
        int i15 = 0;
        int i16 = 0;
        while (true) {
            int[] iArr = this.f32894a;
            if (i14 >= iArr.length) {
                ((j0) this.m).getClass();
                return ((A) obj).unknownFields.a() + i15;
            }
            int N4 = N(i14);
            int i17 = iArr[i14];
            int M8 = M(N4);
            if (M8 <= 17) {
                int i18 = iArr[i14 + 2];
                int i19 = i18 & i12;
                i10 = 1 << (i18 >>> 20);
                if (i19 != i13) {
                    i16 = unsafe.getInt(obj, i19);
                    i13 = i19;
                }
            } else {
                i10 = 0;
            }
            long j10 = N4 & i12;
            switch (M8) {
                case 0:
                    if ((i16 & i10) != 0) {
                        i15 = Rh.C.b(i17, 8, i15);
                        break;
                    } else {
                        break;
                    }
                case 1:
                    if ((i16 & i10) != 0) {
                        i15 = Rh.C.b(i17, 4, i15);
                        break;
                    } else {
                        break;
                    }
                case 2:
                    if ((i10 & i16) != 0) {
                        long j11 = unsafe.getLong(obj, j10);
                        e12 = C2618m.e1(i17);
                        g12 = C2618m.g1(j11);
                        a12 = g12 + e12;
                        i15 += a12;
                        break;
                    } else {
                        break;
                    }
                case 3:
                    if ((i10 & i16) != 0) {
                        long j12 = unsafe.getLong(obj, j10);
                        e12 = C2618m.e1(i17);
                        g12 = C2618m.g1(j12);
                        a12 = g12 + e12;
                        i15 += a12;
                        break;
                    } else {
                        break;
                    }
                case 4:
                    if ((i10 & i16) != 0) {
                        int i20 = unsafe.getInt(obj, j10);
                        e13 = C2618m.e1(i17);
                        c12 = C2618m.c1(i20);
                        a12 = c12 + e13;
                        i15 += a12;
                        break;
                    } else {
                        break;
                    }
                case 5:
                    if ((i16 & i10) != 0) {
                        a12 = C2618m.a1(i17);
                        i15 += a12;
                        break;
                    } else {
                        break;
                    }
                case 6:
                    if ((i16 & i10) != 0) {
                        a12 = C2618m.Z0(i17);
                        i15 += a12;
                        break;
                    } else {
                        break;
                    }
                case 7:
                    if ((i16 & i10) != 0) {
                        i15 = Rh.C.b(i17, 1, i15);
                        break;
                    } else {
                        break;
                    }
                case 8:
                    if ((i10 & i16) == 0) {
                        break;
                    } else {
                        Object object = unsafe.getObject(obj, j10);
                        if (object instanceof AbstractC2615j) {
                            int e15 = C2618m.e1(i17);
                            int size = ((AbstractC2615j) object).size();
                            B10 = Rh.C.B(size, size, e15, i15);
                            i15 = B10;
                            break;
                        } else {
                            e14 = C2618m.e1(i17);
                            d12 = C2618m.d1((String) object);
                            B10 = d12 + e14 + i15;
                            i15 = B10;
                        }
                    }
                case 9:
                    if ((i10 & i16) != 0) {
                        Object object2 = unsafe.getObject(obj, j10);
                        e0 o3 = o(i14);
                        Class cls = f0.f32929a;
                        AbstractC2606a abstractC2606a = (AbstractC2606a) object2;
                        int e16 = C2618m.e1(i17);
                        abstractC2606a.getClass();
                        A a2 = (A) abstractC2606a;
                        int i21 = a2.memoizedSerializedSize;
                        if (i21 == -1) {
                            i21 = o3.i(abstractC2606a);
                            a2.memoizedSerializedSize = i21;
                        }
                        i15 = Rh.C.B(i21, i21, e16, i15);
                        break;
                    } else {
                        break;
                    }
                case 10:
                    if ((i10 & i16) != 0) {
                        a12 = C2618m.X0(i17, (AbstractC2615j) unsafe.getObject(obj, j10));
                        i15 += a12;
                        break;
                    } else {
                        break;
                    }
                case 11:
                    if ((i10 & i16) != 0) {
                        int i22 = unsafe.getInt(obj, j10);
                        e13 = C2618m.e1(i17);
                        c12 = C2618m.f1(i22);
                        a12 = c12 + e13;
                        i15 += a12;
                        break;
                    } else {
                        break;
                    }
                case 12:
                    if ((i10 & i16) != 0) {
                        int i23 = unsafe.getInt(obj, j10);
                        e13 = C2618m.e1(i17);
                        c12 = C2618m.c1(i23);
                        a12 = c12 + e13;
                        i15 += a12;
                        break;
                    } else {
                        break;
                    }
                case 13:
                    if ((i16 & i10) != 0) {
                        i15 = Rh.C.b(i17, 4, i15);
                        break;
                    } else {
                        break;
                    }
                case 14:
                    if ((i16 & i10) != 0) {
                        i15 = Rh.C.b(i17, 8, i15);
                        break;
                    } else {
                        break;
                    }
                case 15:
                    if ((i10 & i16) != 0) {
                        int i24 = unsafe.getInt(obj, j10);
                        e13 = C2618m.e1(i17);
                        c12 = C2618m.f1((i24 >> 31) ^ (i24 << 1));
                        a12 = c12 + e13;
                        i15 += a12;
                        break;
                    } else {
                        break;
                    }
                case 16:
                    if ((i10 & i16) != 0) {
                        long j13 = unsafe.getLong(obj, j10);
                        e12 = C2618m.e1(i17);
                        g12 = C2618m.g1((j13 >> 63) ^ (j13 << 1));
                        a12 = g12 + e12;
                        i15 += a12;
                        break;
                    } else {
                        break;
                    }
                case 17:
                    if ((i10 & i16) != 0) {
                        a12 = C2618m.b1(i17, (AbstractC2606a) unsafe.getObject(obj, j10), o(i14));
                        i15 += a12;
                        break;
                    } else {
                        break;
                    }
                case 18:
                    a12 = f0.f(i17, (List) unsafe.getObject(obj, j10));
                    i15 += a12;
                    break;
                case 19:
                    a12 = f0.d(i17, (List) unsafe.getObject(obj, j10));
                    i15 += a12;
                    break;
                case 20:
                    a12 = f0.j(i17, (List) unsafe.getObject(obj, j10));
                    i15 += a12;
                    break;
                case 21:
                    a12 = f0.t(i17, (List) unsafe.getObject(obj, j10));
                    i15 += a12;
                    break;
                case 22:
                    a12 = f0.h(i17, (List) unsafe.getObject(obj, j10));
                    i15 += a12;
                    break;
                case 23:
                    a12 = f0.f(i17, (List) unsafe.getObject(obj, j10));
                    i15 += a12;
                    break;
                case BuildConfig.MIN_SDK_VERSION /* 24 */:
                    a12 = f0.d(i17, (List) unsafe.getObject(obj, j10));
                    i15 += a12;
                    break;
                case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                    List list = (List) unsafe.getObject(obj, j10);
                    Class cls2 = f0.f32929a;
                    int size2 = list.size();
                    i15 += size2 == 0 ? 0 : (C2618m.e1(i17) + 1) * size2;
                    break;
                case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                    a12 = f0.q(i17, (List) unsafe.getObject(obj, j10));
                    i15 += a12;
                    break;
                case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                    a12 = f0.l(i17, (List) unsafe.getObject(obj, j10), o(i14));
                    i15 += a12;
                    break;
                case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                    a12 = f0.a(i17, (List) unsafe.getObject(obj, j10));
                    i15 += a12;
                    break;
                case AvailableCode.HMS_IS_SPOOF /* 29 */:
                    a12 = f0.r(i17, (List) unsafe.getObject(obj, j10));
                    i15 += a12;
                    break;
                case AvailableCode.USER_ALREADY_KNOWS_SERVICE_UNAVAILABLE /* 30 */:
                    a12 = f0.b(i17, (List) unsafe.getObject(obj, j10));
                    i15 += a12;
                    break;
                case AvailableCode.CURRENT_SHOWING_SERVICE_UNAVAILABLE /* 31 */:
                    a12 = f0.d(i17, (List) unsafe.getObject(obj, j10));
                    i15 += a12;
                    break;
                case MaterialButton.ICON_GRAVITY_TEXT_TOP /* 32 */:
                    a12 = f0.f(i17, (List) unsafe.getObject(obj, j10));
                    i15 += a12;
                    break;
                case BuildConfig.TARGET_SDK_VERSION /* 33 */:
                    a12 = f0.m(i17, (List) unsafe.getObject(obj, j10));
                    i15 += a12;
                    break;
                case 34:
                    a12 = f0.o(i17, (List) unsafe.getObject(obj, j10));
                    i15 += a12;
                    break;
                case 35:
                    int g8 = f0.g((List) unsafe.getObject(obj, j10));
                    if (g8 > 0) {
                        i15 = Rh.C.B(g8, C2618m.e1(i17), g8, i15);
                        break;
                    } else {
                        break;
                    }
                case 36:
                    int e10 = f0.e((List) unsafe.getObject(obj, j10));
                    if (e10 > 0) {
                        i15 = Rh.C.B(e10, C2618m.e1(i17), e10, i15);
                        break;
                    } else {
                        break;
                    }
                case 37:
                    int k10 = f0.k((List) unsafe.getObject(obj, j10));
                    if (k10 > 0) {
                        i15 = Rh.C.B(k10, C2618m.e1(i17), k10, i15);
                        break;
                    } else {
                        break;
                    }
                case 38:
                    int u = f0.u((List) unsafe.getObject(obj, j10));
                    if (u > 0) {
                        i15 = Rh.C.B(u, C2618m.e1(i17), u, i15);
                        break;
                    } else {
                        break;
                    }
                case 39:
                    int i25 = f0.i((List) unsafe.getObject(obj, j10));
                    if (i25 > 0) {
                        i15 = Rh.C.B(i25, C2618m.e1(i17), i25, i15);
                        break;
                    } else {
                        break;
                    }
                case 40:
                    int g9 = f0.g((List) unsafe.getObject(obj, j10));
                    if (g9 > 0) {
                        i15 = Rh.C.B(g9, C2618m.e1(i17), g9, i15);
                        break;
                    } else {
                        break;
                    }
                case 41:
                    int e11 = f0.e((List) unsafe.getObject(obj, j10));
                    if (e11 > 0) {
                        i15 = Rh.C.B(e11, C2618m.e1(i17), e11, i15);
                        break;
                    } else {
                        break;
                    }
                case 42:
                    List list2 = (List) unsafe.getObject(obj, j10);
                    Class cls3 = f0.f32929a;
                    int size3 = list2.size();
                    if (size3 > 0) {
                        i15 = Rh.C.B(size3, C2618m.e1(i17), size3, i15);
                        break;
                    } else {
                        break;
                    }
                case 43:
                    int s6 = f0.s((List) unsafe.getObject(obj, j10));
                    if (s6 > 0) {
                        i15 = Rh.C.B(s6, C2618m.e1(i17), s6, i15);
                        break;
                    } else {
                        break;
                    }
                case 44:
                    int c2 = f0.c((List) unsafe.getObject(obj, j10));
                    if (c2 > 0) {
                        i15 = Rh.C.B(c2, C2618m.e1(i17), c2, i15);
                        break;
                    } else {
                        break;
                    }
                case 45:
                    int e17 = f0.e((List) unsafe.getObject(obj, j10));
                    if (e17 > 0) {
                        i15 = Rh.C.B(e17, C2618m.e1(i17), e17, i15);
                        break;
                    } else {
                        break;
                    }
                case 46:
                    int g10 = f0.g((List) unsafe.getObject(obj, j10));
                    if (g10 > 0) {
                        i15 = Rh.C.B(g10, C2618m.e1(i17), g10, i15);
                        break;
                    } else {
                        break;
                    }
                case 47:
                    int n = f0.n((List) unsafe.getObject(obj, j10));
                    if (n > 0) {
                        i15 = Rh.C.B(n, C2618m.e1(i17), n, i15);
                        break;
                    } else {
                        break;
                    }
                case 48:
                    int p10 = f0.p((List) unsafe.getObject(obj, j10));
                    if (p10 > 0) {
                        i15 = Rh.C.B(p10, C2618m.e1(i17), p10, i15);
                        break;
                    } else {
                        break;
                    }
                case 49:
                    List list3 = (List) unsafe.getObject(obj, j10);
                    e0 o10 = o(i14);
                    Class cls4 = f0.f32929a;
                    int size4 = list3.size();
                    if (size4 == 0) {
                        i11 = 0;
                    } else {
                        i11 = 0;
                        for (int i26 = 0; i26 < size4; i26++) {
                            i11 += C2618m.b1(i17, (AbstractC2606a) list3.get(i26), o10);
                        }
                    }
                    i15 += i11;
                    break;
                case 50:
                    Object object3 = unsafe.getObject(obj, j10);
                    Object n3 = n(i14);
                    this.n.getClass();
                    P.a(object3, n3);
                    break;
                case 51:
                    if (s(i17, i14, obj)) {
                        i15 = Rh.C.b(i17, 8, i15);
                        break;
                    } else {
                        break;
                    }
                case 52:
                    if (s(i17, i14, obj)) {
                        i15 = Rh.C.b(i17, 4, i15);
                        break;
                    } else {
                        break;
                    }
                case 53:
                    if (s(i17, i14, obj)) {
                        long B11 = B(j10, obj);
                        e12 = C2618m.e1(i17);
                        g12 = C2618m.g1(B11);
                        a12 = g12 + e12;
                        i15 += a12;
                        break;
                    } else {
                        break;
                    }
                case 54:
                    if (s(i17, i14, obj)) {
                        long B12 = B(j10, obj);
                        e12 = C2618m.e1(i17);
                        g12 = C2618m.g1(B12);
                        a12 = g12 + e12;
                        i15 += a12;
                        break;
                    } else {
                        break;
                    }
                case 55:
                    if (s(i17, i14, obj)) {
                        int A9 = A(j10, obj);
                        e13 = C2618m.e1(i17);
                        c12 = C2618m.c1(A9);
                        a12 = c12 + e13;
                        i15 += a12;
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (s(i17, i14, obj)) {
                        a12 = C2618m.a1(i17);
                        i15 += a12;
                        break;
                    } else {
                        break;
                    }
                case 57:
                    if (s(i17, i14, obj)) {
                        a12 = C2618m.Z0(i17);
                        i15 += a12;
                        break;
                    } else {
                        break;
                    }
                case 58:
                    if (s(i17, i14, obj)) {
                        i15 = Rh.C.b(i17, 1, i15);
                        break;
                    } else {
                        break;
                    }
                case 59:
                    if (!s(i17, i14, obj)) {
                        break;
                    } else {
                        Object object4 = unsafe.getObject(obj, j10);
                        if (object4 instanceof AbstractC2615j) {
                            int e18 = C2618m.e1(i17);
                            int size5 = ((AbstractC2615j) object4).size();
                            B10 = Rh.C.B(size5, size5, e18, i15);
                            i15 = B10;
                            break;
                        } else {
                            e14 = C2618m.e1(i17);
                            d12 = C2618m.d1((String) object4);
                            B10 = d12 + e14 + i15;
                            i15 = B10;
                        }
                    }
                case 60:
                    if (s(i17, i14, obj)) {
                        Object object5 = unsafe.getObject(obj, j10);
                        e0 o11 = o(i14);
                        Class cls5 = f0.f32929a;
                        AbstractC2606a abstractC2606a2 = (AbstractC2606a) object5;
                        int e19 = C2618m.e1(i17);
                        abstractC2606a2.getClass();
                        A a10 = (A) abstractC2606a2;
                        int i27 = a10.memoizedSerializedSize;
                        if (i27 == -1) {
                            i27 = o11.i(abstractC2606a2);
                            a10.memoizedSerializedSize = i27;
                        }
                        i15 = Rh.C.B(i27, i27, e19, i15);
                        break;
                    } else {
                        break;
                    }
                case 61:
                    if (s(i17, i14, obj)) {
                        a12 = C2618m.X0(i17, (AbstractC2615j) unsafe.getObject(obj, j10));
                        i15 += a12;
                        break;
                    } else {
                        break;
                    }
                case 62:
                    if (s(i17, i14, obj)) {
                        int A10 = A(j10, obj);
                        e13 = C2618m.e1(i17);
                        c12 = C2618m.f1(A10);
                        a12 = c12 + e13;
                        i15 += a12;
                        break;
                    } else {
                        break;
                    }
                case 63:
                    if (s(i17, i14, obj)) {
                        int A11 = A(j10, obj);
                        e13 = C2618m.e1(i17);
                        c12 = C2618m.c1(A11);
                        a12 = c12 + e13;
                        i15 += a12;
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (s(i17, i14, obj)) {
                        i15 = Rh.C.b(i17, 4, i15);
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (s(i17, i14, obj)) {
                        i15 = Rh.C.b(i17, 8, i15);
                        break;
                    } else {
                        break;
                    }
                case 66:
                    if (s(i17, i14, obj)) {
                        int A12 = A(j10, obj);
                        e13 = C2618m.e1(i17);
                        c12 = C2618m.f1((A12 >> 31) ^ (A12 << 1));
                        a12 = c12 + e13;
                        i15 += a12;
                        break;
                    } else {
                        break;
                    }
                case 67:
                    if (s(i17, i14, obj)) {
                        long B13 = B(j10, obj);
                        e12 = C2618m.e1(i17);
                        g12 = C2618m.g1((B13 >> 63) ^ (B13 << 1));
                        a12 = g12 + e12;
                        i15 += a12;
                        break;
                    } else {
                        break;
                    }
                case 68:
                    if (s(i17, i14, obj)) {
                        a12 = C2618m.b1(i17, (AbstractC2606a) unsafe.getObject(obj, j10), o(i14));
                        i15 += a12;
                        break;
                    } else {
                        break;
                    }
            }
            i14 += 3;
            i12 = 1048575;
        }
    }

    public final int q(Object obj) {
        int e12;
        int g12;
        int e13;
        int c12;
        int a12;
        int e14;
        int d12;
        int e15;
        int g13;
        int e16;
        int i10;
        Unsafe unsafe = f32893p;
        int i11 = 0;
        int i12 = 0;
        while (true) {
            int[] iArr = this.f32894a;
            if (i11 >= iArr.length) {
                ((j0) this.m).getClass();
                return ((A) obj).unknownFields.a() + i12;
            }
            int N4 = N(i11);
            int M8 = M(N4);
            int i13 = iArr[i11];
            long j10 = N4 & 1048575;
            if (M8 >= EnumC2626v.f32978b.f32982a && M8 <= EnumC2626v.f32979c.f32982a) {
                int i14 = iArr[i11 + 2];
            }
            switch (M8) {
                case 0:
                    if (r(i11, obj)) {
                        i12 = Rh.C.b(i13, 8, i12);
                        break;
                    } else {
                        break;
                    }
                case 1:
                    if (r(i11, obj)) {
                        i12 = Rh.C.b(i13, 4, i12);
                        break;
                    } else {
                        break;
                    }
                case 2:
                    if (r(i11, obj)) {
                        long h6 = q0.f32967c.h(j10, obj);
                        e12 = C2618m.e1(i13);
                        g12 = C2618m.g1(h6);
                        a12 = g12 + e12;
                        i12 += a12;
                        break;
                    } else {
                        break;
                    }
                case 3:
                    if (r(i11, obj)) {
                        long h10 = q0.f32967c.h(j10, obj);
                        e12 = C2618m.e1(i13);
                        g12 = C2618m.g1(h10);
                        a12 = g12 + e12;
                        i12 += a12;
                        break;
                    } else {
                        break;
                    }
                case 4:
                    if (r(i11, obj)) {
                        int g8 = q0.f32967c.g(j10, obj);
                        e13 = C2618m.e1(i13);
                        c12 = C2618m.c1(g8);
                        a12 = c12 + e13;
                        i12 += a12;
                        break;
                    } else {
                        break;
                    }
                case 5:
                    if (r(i11, obj)) {
                        a12 = C2618m.a1(i13);
                        i12 += a12;
                        break;
                    } else {
                        break;
                    }
                case 6:
                    if (r(i11, obj)) {
                        a12 = C2618m.Z0(i13);
                        i12 += a12;
                        break;
                    } else {
                        break;
                    }
                case 7:
                    if (r(i11, obj)) {
                        i12 = Rh.C.b(i13, 1, i12);
                        break;
                    } else {
                        break;
                    }
                case 8:
                    if (r(i11, obj)) {
                        Object i15 = q0.f32967c.i(j10, obj);
                        if (i15 instanceof AbstractC2615j) {
                            int e17 = C2618m.e1(i13);
                            int size = ((AbstractC2615j) i15).size();
                            i12 = Rh.C.B(size, size, e17, i12);
                            break;
                        } else {
                            e14 = C2618m.e1(i13);
                            d12 = C2618m.d1((String) i15);
                            i12 = d12 + e14 + i12;
                            break;
                        }
                    } else {
                        break;
                    }
                case 9:
                    if (r(i11, obj)) {
                        Object i16 = q0.f32967c.i(j10, obj);
                        e0 o3 = o(i11);
                        Class cls = f0.f32929a;
                        AbstractC2606a abstractC2606a = (AbstractC2606a) i16;
                        int e18 = C2618m.e1(i13);
                        abstractC2606a.getClass();
                        A a2 = (A) abstractC2606a;
                        int i17 = a2.memoizedSerializedSize;
                        if (i17 == -1) {
                            i17 = o3.i(abstractC2606a);
                            a2.memoizedSerializedSize = i17;
                        }
                        i12 = Rh.C.B(i17, i17, e18, i12);
                        break;
                    } else {
                        break;
                    }
                case 10:
                    if (r(i11, obj)) {
                        a12 = C2618m.X0(i13, (AbstractC2615j) q0.f32967c.i(j10, obj));
                        i12 += a12;
                        break;
                    } else {
                        break;
                    }
                case 11:
                    if (r(i11, obj)) {
                        int g9 = q0.f32967c.g(j10, obj);
                        e13 = C2618m.e1(i13);
                        c12 = C2618m.f1(g9);
                        a12 = c12 + e13;
                        i12 += a12;
                        break;
                    } else {
                        break;
                    }
                case 12:
                    if (r(i11, obj)) {
                        int g10 = q0.f32967c.g(j10, obj);
                        e13 = C2618m.e1(i13);
                        c12 = C2618m.c1(g10);
                        a12 = c12 + e13;
                        i12 += a12;
                        break;
                    } else {
                        break;
                    }
                case 13:
                    if (r(i11, obj)) {
                        i12 = Rh.C.b(i13, 4, i12);
                        break;
                    } else {
                        break;
                    }
                case 14:
                    if (r(i11, obj)) {
                        i12 = Rh.C.b(i13, 8, i12);
                        break;
                    } else {
                        break;
                    }
                case 15:
                    if (r(i11, obj)) {
                        int g11 = q0.f32967c.g(j10, obj);
                        e13 = C2618m.e1(i13);
                        c12 = C2618m.f1((g11 >> 31) ^ (g11 << 1));
                        a12 = c12 + e13;
                        i12 += a12;
                        break;
                    } else {
                        break;
                    }
                case 16:
                    if (r(i11, obj)) {
                        long h11 = q0.f32967c.h(j10, obj);
                        e15 = C2618m.e1(i13);
                        g13 = C2618m.g1((h11 << 1) ^ (h11 >> 63));
                        e16 = g13 + e15;
                        i12 += e16;
                        break;
                    } else {
                        break;
                    }
                case 17:
                    if (r(i11, obj)) {
                        a12 = C2618m.b1(i13, (AbstractC2606a) q0.f32967c.i(j10, obj), o(i11));
                        i12 += a12;
                        break;
                    } else {
                        break;
                    }
                case 18:
                    a12 = f0.f(i13, t(j10, obj));
                    i12 += a12;
                    break;
                case 19:
                    a12 = f0.d(i13, t(j10, obj));
                    i12 += a12;
                    break;
                case 20:
                    a12 = f0.j(i13, t(j10, obj));
                    i12 += a12;
                    break;
                case 21:
                    a12 = f0.t(i13, t(j10, obj));
                    i12 += a12;
                    break;
                case 22:
                    a12 = f0.h(i13, t(j10, obj));
                    i12 += a12;
                    break;
                case 23:
                    a12 = f0.f(i13, t(j10, obj));
                    i12 += a12;
                    break;
                case BuildConfig.MIN_SDK_VERSION /* 24 */:
                    a12 = f0.d(i13, t(j10, obj));
                    i12 += a12;
                    break;
                case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                    List t9 = t(j10, obj);
                    Class cls2 = f0.f32929a;
                    int size2 = t9.size();
                    e16 = size2 == 0 ? 0 : (C2618m.e1(i13) + 1) * size2;
                    i12 += e16;
                    break;
                case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                    a12 = f0.q(i13, t(j10, obj));
                    i12 += a12;
                    break;
                case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                    a12 = f0.l(i13, t(j10, obj), o(i11));
                    i12 += a12;
                    break;
                case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                    a12 = f0.a(i13, t(j10, obj));
                    i12 += a12;
                    break;
                case AvailableCode.HMS_IS_SPOOF /* 29 */:
                    a12 = f0.r(i13, t(j10, obj));
                    i12 += a12;
                    break;
                case AvailableCode.USER_ALREADY_KNOWS_SERVICE_UNAVAILABLE /* 30 */:
                    a12 = f0.b(i13, t(j10, obj));
                    i12 += a12;
                    break;
                case AvailableCode.CURRENT_SHOWING_SERVICE_UNAVAILABLE /* 31 */:
                    a12 = f0.d(i13, t(j10, obj));
                    i12 += a12;
                    break;
                case MaterialButton.ICON_GRAVITY_TEXT_TOP /* 32 */:
                    a12 = f0.f(i13, t(j10, obj));
                    i12 += a12;
                    break;
                case BuildConfig.TARGET_SDK_VERSION /* 33 */:
                    a12 = f0.m(i13, t(j10, obj));
                    i12 += a12;
                    break;
                case 34:
                    a12 = f0.o(i13, t(j10, obj));
                    i12 += a12;
                    break;
                case 35:
                    int g14 = f0.g((List) unsafe.getObject(obj, j10));
                    if (g14 > 0) {
                        i12 = Rh.C.B(g14, C2618m.e1(i13), g14, i12);
                        break;
                    } else {
                        break;
                    }
                case 36:
                    int e10 = f0.e((List) unsafe.getObject(obj, j10));
                    if (e10 > 0) {
                        i12 = Rh.C.B(e10, C2618m.e1(i13), e10, i12);
                        break;
                    } else {
                        break;
                    }
                case 37:
                    int k10 = f0.k((List) unsafe.getObject(obj, j10));
                    if (k10 > 0) {
                        i12 = Rh.C.B(k10, C2618m.e1(i13), k10, i12);
                        break;
                    } else {
                        break;
                    }
                case 38:
                    int u = f0.u((List) unsafe.getObject(obj, j10));
                    if (u > 0) {
                        i12 = Rh.C.B(u, C2618m.e1(i13), u, i12);
                        break;
                    } else {
                        break;
                    }
                case 39:
                    int i18 = f0.i((List) unsafe.getObject(obj, j10));
                    if (i18 > 0) {
                        i12 = Rh.C.B(i18, C2618m.e1(i13), i18, i12);
                        break;
                    } else {
                        break;
                    }
                case 40:
                    int g15 = f0.g((List) unsafe.getObject(obj, j10));
                    if (g15 > 0) {
                        i12 = Rh.C.B(g15, C2618m.e1(i13), g15, i12);
                        break;
                    } else {
                        break;
                    }
                case 41:
                    int e11 = f0.e((List) unsafe.getObject(obj, j10));
                    if (e11 > 0) {
                        i12 = Rh.C.B(e11, C2618m.e1(i13), e11, i12);
                        break;
                    } else {
                        break;
                    }
                case 42:
                    List list = (List) unsafe.getObject(obj, j10);
                    Class cls3 = f0.f32929a;
                    int size3 = list.size();
                    if (size3 > 0) {
                        i12 = Rh.C.B(size3, C2618m.e1(i13), size3, i12);
                        break;
                    } else {
                        break;
                    }
                case 43:
                    int s6 = f0.s((List) unsafe.getObject(obj, j10));
                    if (s6 > 0) {
                        i12 = Rh.C.B(s6, C2618m.e1(i13), s6, i12);
                        break;
                    } else {
                        break;
                    }
                case 44:
                    int c2 = f0.c((List) unsafe.getObject(obj, j10));
                    if (c2 > 0) {
                        i12 = Rh.C.B(c2, C2618m.e1(i13), c2, i12);
                        break;
                    } else {
                        break;
                    }
                case 45:
                    int e19 = f0.e((List) unsafe.getObject(obj, j10));
                    if (e19 > 0) {
                        i12 = Rh.C.B(e19, C2618m.e1(i13), e19, i12);
                        break;
                    } else {
                        break;
                    }
                case 46:
                    int g16 = f0.g((List) unsafe.getObject(obj, j10));
                    if (g16 > 0) {
                        i12 = Rh.C.B(g16, C2618m.e1(i13), g16, i12);
                        break;
                    } else {
                        break;
                    }
                case 47:
                    int n = f0.n((List) unsafe.getObject(obj, j10));
                    if (n > 0) {
                        i12 = Rh.C.B(n, C2618m.e1(i13), n, i12);
                        break;
                    } else {
                        break;
                    }
                case 48:
                    int p10 = f0.p((List) unsafe.getObject(obj, j10));
                    if (p10 > 0) {
                        i12 = Rh.C.B(p10, C2618m.e1(i13), p10, i12);
                        break;
                    } else {
                        break;
                    }
                case 49:
                    List t10 = t(j10, obj);
                    e0 o10 = o(i11);
                    Class cls4 = f0.f32929a;
                    int size4 = t10.size();
                    if (size4 == 0) {
                        i10 = 0;
                    } else {
                        i10 = 0;
                        for (int i19 = 0; i19 < size4; i19++) {
                            i10 += C2618m.b1(i13, (AbstractC2606a) t10.get(i19), o10);
                        }
                    }
                    i12 += i10;
                    break;
                case 50:
                    Object i20 = q0.f32967c.i(j10, obj);
                    Object n3 = n(i11);
                    this.n.getClass();
                    P.a(i20, n3);
                    break;
                case 51:
                    if (s(i13, i11, obj)) {
                        i12 = Rh.C.b(i13, 8, i12);
                        break;
                    } else {
                        break;
                    }
                case 52:
                    if (s(i13, i11, obj)) {
                        i12 = Rh.C.b(i13, 4, i12);
                        break;
                    } else {
                        break;
                    }
                case 53:
                    if (s(i13, i11, obj)) {
                        long B10 = B(j10, obj);
                        e12 = C2618m.e1(i13);
                        g12 = C2618m.g1(B10);
                        a12 = g12 + e12;
                        i12 += a12;
                        break;
                    } else {
                        break;
                    }
                case 54:
                    if (s(i13, i11, obj)) {
                        long B11 = B(j10, obj);
                        e12 = C2618m.e1(i13);
                        g12 = C2618m.g1(B11);
                        a12 = g12 + e12;
                        i12 += a12;
                        break;
                    } else {
                        break;
                    }
                case 55:
                    if (s(i13, i11, obj)) {
                        int A9 = A(j10, obj);
                        e13 = C2618m.e1(i13);
                        c12 = C2618m.c1(A9);
                        a12 = c12 + e13;
                        i12 += a12;
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (s(i13, i11, obj)) {
                        a12 = C2618m.a1(i13);
                        i12 += a12;
                        break;
                    } else {
                        break;
                    }
                case 57:
                    if (s(i13, i11, obj)) {
                        a12 = C2618m.Z0(i13);
                        i12 += a12;
                        break;
                    } else {
                        break;
                    }
                case 58:
                    if (s(i13, i11, obj)) {
                        i12 = Rh.C.b(i13, 1, i12);
                        break;
                    } else {
                        break;
                    }
                case 59:
                    if (s(i13, i11, obj)) {
                        Object i21 = q0.f32967c.i(j10, obj);
                        if (i21 instanceof AbstractC2615j) {
                            int e110 = C2618m.e1(i13);
                            int size5 = ((AbstractC2615j) i21).size();
                            i12 = Rh.C.B(size5, size5, e110, i12);
                            break;
                        } else {
                            e14 = C2618m.e1(i13);
                            d12 = C2618m.d1((String) i21);
                            i12 = d12 + e14 + i12;
                            break;
                        }
                    } else {
                        break;
                    }
                case 60:
                    if (s(i13, i11, obj)) {
                        Object i22 = q0.f32967c.i(j10, obj);
                        e0 o11 = o(i11);
                        Class cls5 = f0.f32929a;
                        AbstractC2606a abstractC2606a2 = (AbstractC2606a) i22;
                        int e111 = C2618m.e1(i13);
                        abstractC2606a2.getClass();
                        A a10 = (A) abstractC2606a2;
                        int i23 = a10.memoizedSerializedSize;
                        if (i23 == -1) {
                            i23 = o11.i(abstractC2606a2);
                            a10.memoizedSerializedSize = i23;
                        }
                        i12 = Rh.C.B(i23, i23, e111, i12);
                        break;
                    } else {
                        break;
                    }
                case 61:
                    if (s(i13, i11, obj)) {
                        a12 = C2618m.X0(i13, (AbstractC2615j) q0.f32967c.i(j10, obj));
                        i12 += a12;
                        break;
                    } else {
                        break;
                    }
                case 62:
                    if (s(i13, i11, obj)) {
                        int A10 = A(j10, obj);
                        e13 = C2618m.e1(i13);
                        c12 = C2618m.f1(A10);
                        a12 = c12 + e13;
                        i12 += a12;
                        break;
                    } else {
                        break;
                    }
                case 63:
                    if (s(i13, i11, obj)) {
                        int A11 = A(j10, obj);
                        e13 = C2618m.e1(i13);
                        c12 = C2618m.c1(A11);
                        a12 = c12 + e13;
                        i12 += a12;
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (s(i13, i11, obj)) {
                        i12 = Rh.C.b(i13, 4, i12);
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (s(i13, i11, obj)) {
                        i12 = Rh.C.b(i13, 8, i12);
                        break;
                    } else {
                        break;
                    }
                case 66:
                    if (s(i13, i11, obj)) {
                        int A12 = A(j10, obj);
                        e13 = C2618m.e1(i13);
                        c12 = C2618m.f1((A12 >> 31) ^ (A12 << 1));
                        a12 = c12 + e13;
                        i12 += a12;
                        break;
                    } else {
                        break;
                    }
                case 67:
                    if (s(i13, i11, obj)) {
                        long B12 = B(j10, obj);
                        e15 = C2618m.e1(i13);
                        g13 = C2618m.g1((B12 << 1) ^ (B12 >> 63));
                        e16 = g13 + e15;
                        i12 += e16;
                        break;
                    } else {
                        break;
                    }
                case 68:
                    if (s(i13, i11, obj)) {
                        a12 = C2618m.b1(i13, (AbstractC2606a) q0.f32967c.i(j10, obj), o(i11));
                        i12 += a12;
                        break;
                    } else {
                        break;
                    }
            }
            i11 += 3;
        }
    }

    public final boolean r(int i10, Object obj) {
        int i11 = this.f32894a[i10 + 2];
        long j10 = i11 & 1048575;
        if (j10 == 1048575) {
            int N4 = N(i10);
            long j11 = N4 & 1048575;
            switch (M(N4)) {
                case 0:
                    if (Double.doubleToRawLongBits(q0.f32967c.e(j11, obj)) == 0) {
                        return false;
                    }
                    break;
                case 1:
                    if (Float.floatToRawIntBits(q0.f32967c.f(j11, obj)) == 0) {
                        return false;
                    }
                    break;
                case 2:
                    if (q0.f32967c.h(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 3:
                    if (q0.f32967c.h(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 4:
                    if (q0.f32967c.g(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 5:
                    if (q0.f32967c.h(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 6:
                    if (q0.f32967c.g(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 7:
                    return q0.f32967c.c(j11, obj);
                case 8:
                    Object i12 = q0.f32967c.i(j11, obj);
                    if (i12 instanceof String) {
                        return !((String) i12).isEmpty();
                    }
                    if (i12 instanceof AbstractC2615j) {
                        return !AbstractC2615j.f32940b.equals(i12);
                    }
                    throw new IllegalArgumentException();
                case 9:
                    if (q0.f32967c.i(j11, obj) == null) {
                        return false;
                    }
                    break;
                case 10:
                    return !AbstractC2615j.f32940b.equals(q0.f32967c.i(j11, obj));
                case 11:
                    if (q0.f32967c.g(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 12:
                    if (q0.f32967c.g(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 13:
                    if (q0.f32967c.g(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 14:
                    if (q0.f32967c.h(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 15:
                    if (q0.f32967c.g(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 16:
                    if (q0.f32967c.h(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 17:
                    if (q0.f32967c.i(j11, obj) == null) {
                        return false;
                    }
                    break;
                default:
                    throw new IllegalArgumentException();
            }
        } else if (((1 << (i11 >>> 20)) & q0.f32967c.g(j10, obj)) == 0) {
            return false;
        }
        return true;
    }

    public final boolean s(int i10, int i11, Object obj) {
        return q0.f32967c.g((long) (this.f32894a[i11 + 2] & 1048575), obj) == i10;
    }

    public final void u(int i10, Object obj, Object obj2) {
        long N4 = N(i10) & 1048575;
        Object i11 = q0.f32967c.i(N4, obj);
        P p10 = this.n;
        if (i11 != null) {
            p10.getClass();
            if (!((O) i11).d()) {
                O g8 = O.b().g();
                P.b(g8, i11);
                q0.p(N4, obj, g8);
                i11 = g8;
            }
        } else {
            p10.getClass();
            i11 = O.b().g();
            q0.p(N4, obj, i11);
        }
        p10.getClass();
        A.B.u(obj2);
        throw null;
    }

    public final void v(int i10, Object obj, Object obj2) {
        long N4 = N(i10) & 1048575;
        if (r(i10, obj2)) {
            p0 p0Var = q0.f32967c;
            Object i11 = p0Var.i(N4, obj);
            Object i12 = p0Var.i(N4, obj2);
            if (i11 != null && i12 != null) {
                q0.p(N4, obj, E.c(i11, i12));
                J(i10, obj);
            } else if (i12 != null) {
                q0.p(N4, obj, i12);
                J(i10, obj);
            }
        }
    }

    public final void w(int i10, Object obj, Object obj2) {
        int N4 = N(i10);
        int i11 = this.f32894a[i10];
        long j10 = N4 & 1048575;
        if (s(i11, i10, obj2)) {
            Object i12 = s(i11, i10, obj) ? q0.f32967c.i(j10, obj) : null;
            Object i13 = q0.f32967c.i(j10, obj2);
            if (i12 != null && i13 != null) {
                q0.p(j10, obj, E.c(i12, i13));
                K(i11, i10, obj);
            } else if (i13 != null) {
                q0.p(j10, obj, i13);
                K(i11, i10, obj);
            }
        }
    }
}
