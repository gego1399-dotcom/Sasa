package com.google.protobuf;

import com.fingerprintjs.android.fpjs_pro.AbstractC1704b;
import com.google.android.gms.internal.identity.C2111q;
import com.google.android.material.button.MaterialButton;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.oppwa.mobile.connect.BuildConfig;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* renamed from: com.google.protobuf.p0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2674p0 implements y0 {

    /* renamed from: o, reason: collision with root package name */
    public static final int[] f33496o = new int[0];

    /* renamed from: p, reason: collision with root package name */
    public static final Unsafe f33497p = N0.j();

    /* renamed from: a, reason: collision with root package name */
    public final int[] f33498a;

    /* renamed from: b, reason: collision with root package name */
    public final Object[] f33499b;

    /* renamed from: c, reason: collision with root package name */
    public final int f33500c;

    /* renamed from: d, reason: collision with root package name */
    public final int f33501d;

    /* renamed from: e, reason: collision with root package name */
    public final InterfaceC2668m0 f33502e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f33503f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f33504g;

    /* renamed from: h, reason: collision with root package name */
    public final int[] f33505h;

    /* renamed from: i, reason: collision with root package name */
    public final int f33506i;

    /* renamed from: j, reason: collision with root package name */
    public final int f33507j;

    /* renamed from: k, reason: collision with root package name */
    public final C2677r0 f33508k;

    /* renamed from: l, reason: collision with root package name */
    public final AbstractC2648c0 f33509l;
    public final E0 m;
    public final C2660i0 n;

    public C2674p0(int[] iArr, Object[] objArr, int i10, int i11, InterfaceC2668m0 interfaceC2668m0, boolean z5, int[] iArr2, int i12, int i13, C2677r0 c2677r0, AbstractC2648c0 abstractC2648c0, E0 e02, C2689y c2689y, C2660i0 c2660i0) {
        this.f33498a = iArr;
        this.f33499b = objArr;
        this.f33500c = i10;
        this.f33501d = i11;
        this.f33503f = interfaceC2668m0 instanceof J;
        this.f33504g = z5;
        this.f33505h = iArr2;
        this.f33506i = i12;
        this.f33507j = i13;
        this.f33508k = c2677r0;
        this.f33509l = abstractC2648c0;
        this.m = e02;
        this.f33502e = interfaceC2668m0;
        this.n = c2660i0;
    }

    public static C2674p0 D(x0 x0Var, C2677r0 c2677r0, AbstractC2648c0 abstractC2648c0, E0 e02, C2689y c2689y, C2660i0 c2660i0) {
        if (x0Var instanceof x0) {
            return E(x0Var, c2677r0, abstractC2648c0, e02, c2689y, c2660i0);
        }
        x0Var.getClass();
        throw new ClassCastException();
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x0359  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x03b6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.google.protobuf.C2674p0 E(com.google.protobuf.x0 r35, com.google.protobuf.C2677r0 r36, com.google.protobuf.AbstractC2648c0 r37, com.google.protobuf.E0 r38, com.google.protobuf.C2689y r39, com.google.protobuf.C2660i0 r40) {
        /*
            Method dump skipped, instructions count: 1054
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.C2674p0.E(com.google.protobuf.x0, com.google.protobuf.r0, com.google.protobuf.c0, com.google.protobuf.E0, com.google.protobuf.y, com.google.protobuf.i0):com.google.protobuf.p0");
    }

    public static long F(int i10) {
        return i10 & 1048575;
    }

    public static int G(long j10, Object obj) {
        return ((Integer) N0.f33398c.k(j10, obj)).intValue();
    }

    public static long H(long j10, Object obj) {
        return ((Long) N0.f33398c.k(j10, obj)).longValue();
    }

    public static Field R(String str, Class cls) {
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

    public static int X(int i10) {
        return (i10 & 267386880) >>> 20;
    }

    public static void a0(int i10, Object obj, C2111q c2111q) {
        if (obj instanceof String) {
            c2111q.f0(i10, (String) obj);
        } else {
            c2111q.A(i10, (AbstractC2663k) obj);
        }
    }

    public static void l(Object obj) {
        if (!v(obj)) {
            throw new IllegalArgumentException(Rh.C.m(obj, "Mutating immutable message: "));
        }
    }

    public static int m(byte[] bArr, int i10, int i11, V0 v02, Class cls, com.google.android.gms.internal.auth.P p10) {
        switch (v02.ordinal()) {
            case 0:
                p10.f29377c = Double.valueOf(B0.g(i10, bArr));
                return i10 + 8;
            case 1:
                p10.f29377c = Float.valueOf(B0.m(i10, bArr));
                return i10 + 4;
            case 2:
            case 3:
                int O6 = B0.O(bArr, i10, p10);
                p10.f29377c = Long.valueOf(p10.f29376b);
                return O6;
            case 4:
            case 12:
            case 13:
                int M8 = B0.M(bArr, i10, p10);
                p10.f29377c = Integer.valueOf(p10.f29375a);
                return M8;
            case 5:
            case 15:
                p10.f29377c = Long.valueOf(B0.k(i10, bArr));
                return i10 + 8;
            case 6:
            case 14:
                p10.f29377c = Integer.valueOf(B0.i(i10, bArr));
                return i10 + 4;
            case 7:
                int O10 = B0.O(bArr, i10, p10);
                p10.f29377c = Boolean.valueOf(p10.f29376b != 0);
                return O10;
            case 8:
                return B0.G(bArr, i10, p10);
            case 9:
            default:
                throw new RuntimeException("unsupported field type.");
            case 10:
                return B0.q(C2685v0.f33528c.a(cls), bArr, i10, i11, p10);
            case 11:
                return B0.e(bArr, i10, p10);
            case 16:
                int M10 = B0.M(bArr, i10, p10);
                p10.f29377c = Integer.valueOf(AbstractC2671o.b(p10.f29375a));
                return M10;
            case 17:
                int O11 = B0.O(bArr, i10, p10);
                p10.f29377c = Long.valueOf(AbstractC2671o.c(p10.f29376b));
                return O11;
        }
    }

    public static F0 r(Object obj) {
        J j10 = (J) obj;
        F0 f02 = j10.unknownFields;
        if (f02 != F0.f33373f) {
            return f02;
        }
        F0 f03 = new F0();
        j10.unknownFields = f03;
        return f03;
    }

    public static boolean v(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof J) {
            return ((J) obj).isMutable();
        }
        return true;
    }

    public static List x(J j10, long j11) {
        return (List) N0.f33398c.k(j11, j10);
    }

    public final void A(int i10, Object obj, Object obj2) {
        int[] iArr = this.f33498a;
        int i11 = iArr[i10];
        if (w(i11, i10, obj2)) {
            long Y10 = Y(i10) & 1048575;
            Unsafe unsafe = f33497p;
            Object object = unsafe.getObject(obj2, Y10);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + iArr[i10] + " is present but null: " + obj2);
            }
            y0 q5 = q(i10);
            if (!w(i11, i10, obj)) {
                if (v(object)) {
                    Object c2 = q5.c();
                    q5.d(c2, object);
                    unsafe.putObject(obj, Y10, c2);
                } else {
                    unsafe.putObject(obj, Y10, object);
                }
                T(i11, i10, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, Y10);
            if (!v(object2)) {
                Object c4 = q5.c();
                q5.d(c4, object2);
                unsafe.putObject(obj, Y10, c4);
                object2 = c4;
            }
            q5.d(object2, object);
        }
    }

    public final Object B(int i10, Object obj) {
        y0 q5 = q(i10);
        long Y10 = Y(i10) & 1048575;
        if (!u(i10, obj)) {
            return q5.c();
        }
        Object object = f33497p.getObject(obj, Y10);
        if (v(object)) {
            return object;
        }
        Object c2 = q5.c();
        if (object != null) {
            q5.d(c2, object);
        }
        return c2;
    }

    public final Object C(int i10, int i11, Object obj) {
        y0 q5 = q(i11);
        if (!w(i10, i11, obj)) {
            return q5.c();
        }
        Object object = f33497p.getObject(obj, Y(i11) & 1048575);
        if (v(object)) {
            return object;
        }
        Object c2 = q5.c();
        if (object != null) {
            q5.d(c2, object);
        }
        return c2;
    }

    public final int I(Object obj, byte[] bArr, int i10, int i11, int i12, long j10, com.google.android.gms.internal.auth.P p10) {
        int m;
        Unsafe unsafe = f33497p;
        Object p11 = p(i12);
        Object object = unsafe.getObject(obj, j10);
        this.n.getClass();
        if (!((C2658h0) object).f33459a) {
            C2658h0 c2 = C2658h0.f33458b.c();
            C2660i0.b(c2, object);
            unsafe.putObject(obj, j10, c2);
            object = c2;
        }
        Bd.o oVar = ((C2656g0) p11).f33456a;
        C2658h0 c2658h0 = (C2658h0) object;
        int M8 = B0.M(bArr, i10, p10);
        int i13 = p10.f29375a;
        if (i13 < 0 || i13 > i11 - M8) {
            throw W.g();
        }
        int i14 = M8 + i13;
        Object obj2 = oVar.f1975d;
        Object obj3 = "";
        Object obj4 = obj2;
        while (M8 < i14) {
            int i15 = M8 + 1;
            int i16 = bArr[M8];
            if (i16 < 0) {
                i15 = B0.L(i16, bArr, i15, p10);
                i16 = p10.f29375a;
            }
            int i17 = i16 >>> 3;
            int i18 = i16 & 7;
            if (i17 != 1) {
                if (i17 == 2) {
                    V0 v02 = (V0) oVar.f1974c;
                    if (i18 == v02.f33414b) {
                        m = m(bArr, i15, i11, v02, obj2.getClass(), p10);
                        obj4 = p10.f29377c;
                        M8 = m;
                    }
                }
                M8 = B0.a0(i16, bArr, i15, i11, p10);
            } else {
                V0 v03 = (V0) oVar.f1973b;
                if (i18 == v03.f33414b) {
                    m = m(bArr, i15, i11, v03, null, p10);
                    obj3 = p10.f29377c;
                    M8 = m;
                } else {
                    M8 = B0.a0(i16, bArr, i15, i11, p10);
                }
            }
        }
        if (M8 != i14) {
            throw W.f();
        }
        c2658h0.put(obj3, obj4);
        return i14;
    }

    public final int J(Object obj, byte[] bArr, int i10, int i11, int i12, int i13, int i14, int i15, int i16, long j10, int i17, com.google.android.gms.internal.auth.P p10) {
        Unsafe unsafe = f33497p;
        long j11 = this.f33498a[i17 + 2] & 1048575;
        switch (i16) {
            case 51:
                if (i14 != 1) {
                    return i10;
                }
                unsafe.putObject(obj, j10, Double.valueOf(B0.g(i10, bArr)));
                int i18 = i10 + 8;
                unsafe.putInt(obj, j11, i13);
                return i18;
            case 52:
                if (i14 != 5) {
                    return i10;
                }
                unsafe.putObject(obj, j10, Float.valueOf(B0.m(i10, bArr)));
                int i19 = i10 + 4;
                unsafe.putInt(obj, j11, i13);
                return i19;
            case 53:
            case 54:
                if (i14 != 0) {
                    return i10;
                }
                int O6 = B0.O(bArr, i10, p10);
                unsafe.putObject(obj, j10, Long.valueOf(p10.f29376b));
                unsafe.putInt(obj, j11, i13);
                return O6;
            case 55:
            case 62:
                if (i14 != 0) {
                    return i10;
                }
                int M8 = B0.M(bArr, i10, p10);
                unsafe.putObject(obj, j10, Integer.valueOf(p10.f29375a));
                unsafe.putInt(obj, j11, i13);
                return M8;
            case 56:
            case 65:
                if (i14 != 1) {
                    return i10;
                }
                unsafe.putObject(obj, j10, Long.valueOf(B0.k(i10, bArr)));
                int i20 = i10 + 8;
                unsafe.putInt(obj, j11, i13);
                return i20;
            case 57:
            case 64:
                if (i14 != 5) {
                    return i10;
                }
                unsafe.putObject(obj, j10, Integer.valueOf(B0.i(i10, bArr)));
                int i21 = i10 + 4;
                unsafe.putInt(obj, j11, i13);
                return i21;
            case 58:
                if (i14 != 0) {
                    return i10;
                }
                int O10 = B0.O(bArr, i10, p10);
                unsafe.putObject(obj, j10, Boolean.valueOf(p10.f29376b != 0));
                unsafe.putInt(obj, j11, i13);
                return O10;
            case 59:
                if (i14 != 2) {
                    return i10;
                }
                int M10 = B0.M(bArr, i10, p10);
                int i22 = p10.f29375a;
                if (i22 == 0) {
                    unsafe.putObject(obj, j10, "");
                } else {
                    if ((i15 & 536870912) != 0 && !Q0.f(M10, M10 + i22, bArr)) {
                        throw W.b();
                    }
                    unsafe.putObject(obj, j10, new String(bArr, M10, i22, V.f33406a));
                    M10 += i22;
                }
                unsafe.putInt(obj, j11, i13);
                return M10;
            case 60:
                if (i14 != 2) {
                    return i10;
                }
                Object C9 = C(i13, i17, obj);
                int Y10 = B0.Y(C9, q(i17), bArr, i10, i11, p10);
                W(obj, i13, C9, i17);
                return Y10;
            case 61:
                if (i14 != 2) {
                    return i10;
                }
                int e10 = B0.e(bArr, i10, p10);
                unsafe.putObject(obj, j10, p10.f29377c);
                unsafe.putInt(obj, j11, i13);
                return e10;
            case 63:
                if (i14 != 0) {
                    return i10;
                }
                int M11 = B0.M(bArr, i10, p10);
                int i23 = p10.f29375a;
                P o3 = o(i17);
                if (o3 != null && !o3.isInRange(i23)) {
                    r(obj).f(i12, Long.valueOf(i23));
                    return M11;
                }
                unsafe.putObject(obj, j10, Integer.valueOf(i23));
                unsafe.putInt(obj, j11, i13);
                return M11;
            case 66:
                if (i14 != 0) {
                    return i10;
                }
                int M12 = B0.M(bArr, i10, p10);
                unsafe.putObject(obj, j10, Integer.valueOf(AbstractC2671o.b(p10.f29375a)));
                unsafe.putInt(obj, j11, i13);
                return M12;
            case 67:
                if (i14 != 0) {
                    return i10;
                }
                int O11 = B0.O(bArr, i10, p10);
                unsafe.putObject(obj, j10, Long.valueOf(AbstractC2671o.c(p10.f29376b)));
                unsafe.putInt(obj, j11, i13);
                return O11;
            case 68:
                if (i14 == 3) {
                    Object C10 = C(i13, i17, obj);
                    int X10 = B0.X(C10, q(i17), bArr, i10, i11, (i12 & (-8)) | 4, p10);
                    W(obj, i13, C10, i17);
                    return X10;
                }
                break;
        }
        return i10;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:107:0x00a3. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    public final int K(Object obj, byte[] bArr, int i10, int i11, int i12, com.google.android.gms.internal.auth.P p10) {
        C2674p0 c2674p0;
        int i13;
        Unsafe unsafe;
        Object obj2;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        Unsafe unsafe2;
        int i21;
        int i22;
        com.google.android.gms.internal.auth.P p11;
        byte[] bArr2;
        com.google.android.gms.internal.auth.P p12;
        int i23;
        Object obj3;
        byte[] bArr3;
        int D10;
        Unsafe unsafe3;
        Unsafe unsafe4;
        int i24;
        int i25;
        int i26;
        int i27;
        C2674p0 c2674p02 = this;
        Object obj4 = obj;
        byte[] bArr4 = bArr;
        int i28 = i11;
        com.google.android.gms.internal.auth.P p13 = p10;
        l(obj4);
        Unsafe unsafe5 = f33497p;
        int i29 = i10;
        int i30 = -1;
        int i31 = 0;
        int i32 = 0;
        int i33 = 1048575;
        int i34 = 0;
        while (true) {
            if (i29 < i28) {
                int i35 = i29 + 1;
                int i36 = bArr4[i29];
                if (i36 < 0) {
                    i35 = B0.L(i36, bArr4, i35, p13);
                    i36 = p13.f29375a;
                }
                int i37 = i35;
                int i38 = i36;
                int i39 = i38 >>> 3;
                int i40 = i38 & 7;
                int i41 = c2674p02.f33501d;
                int i42 = c2674p02.f33500c;
                if (i39 > i30) {
                    i16 = (i39 < i42 || i39 > i41) ? -1 : c2674p02.U(i39, i31 / 3);
                    i15 = 0;
                } else if (i39 < i42 || i39 > i41) {
                    i15 = 0;
                    i16 = -1;
                } else {
                    i15 = 0;
                    i16 = c2674p02.U(i39, 0);
                }
                int i43 = i16;
                if (i43 == -1) {
                    c2674p0 = c2674p02;
                    i17 = i37;
                    unsafe = unsafe5;
                    i18 = i39;
                    i43 = i15;
                    i19 = i38;
                    obj2 = obj4;
                } else {
                    int[] iArr = c2674p02.f33498a;
                    int i44 = iArr[i43 + 1];
                    int i45 = i15;
                    int X10 = X(i44);
                    int i46 = i37;
                    long j10 = i44 & 1048575;
                    if (X10 <= 17) {
                        int i47 = iArr[i43 + 2];
                        int i48 = 1 << (i47 >>> 20);
                        int i49 = i47 & 1048575;
                        if (i49 != i33) {
                            i20 = i44;
                            if (i33 != 1048575) {
                                unsafe5.putInt(obj4, i33, i34);
                            }
                            i33 = i49;
                            i34 = unsafe5.getInt(obj4, i49);
                        } else {
                            i20 = i44;
                        }
                        switch (X10) {
                            case 0:
                                unsafe4 = unsafe5;
                                i21 = i38;
                                i22 = i46;
                                com.google.android.gms.internal.auth.P p14 = p13;
                                if (i40 != 1) {
                                    unsafe3 = unsafe4;
                                    i46 = i22;
                                    c2674p0 = c2674p02;
                                    obj2 = obj4;
                                    unsafe = unsafe3;
                                    i18 = i39;
                                    i19 = i21;
                                    i17 = i46;
                                    break;
                                } else {
                                    N0.f33398c.o(obj, j10, B0.g(i22, bArr));
                                    obj4 = obj;
                                    i29 = i22 + 8;
                                    i34 |= i48;
                                    i28 = i11;
                                    bArr4 = bArr;
                                    p13 = p14;
                                    i30 = i39;
                                    i31 = i43;
                                    unsafe5 = unsafe4;
                                    i32 = i21;
                                }
                            case 1:
                                unsafe4 = unsafe5;
                                i21 = i38;
                                i22 = i46;
                                com.google.android.gms.internal.auth.P p15 = p13;
                                if (i40 != 5) {
                                    unsafe3 = unsafe4;
                                    i46 = i22;
                                    c2674p0 = c2674p02;
                                    obj2 = obj4;
                                    unsafe = unsafe3;
                                    i18 = i39;
                                    i19 = i21;
                                    i17 = i46;
                                    break;
                                } else {
                                    N0.f33398c.p(obj4, j10, B0.m(i22, bArr));
                                    i29 = i22 + 4;
                                    i34 |= i48;
                                    i28 = i11;
                                    bArr4 = bArr;
                                    p13 = p15;
                                    i30 = i39;
                                    i32 = i21;
                                    i31 = i43;
                                    unsafe5 = unsafe4;
                                }
                            case 2:
                            case 3:
                                unsafe2 = unsafe5;
                                i21 = i38;
                                i22 = i46;
                                com.google.android.gms.internal.auth.P p16 = p13;
                                if (i40 != 0) {
                                    unsafe3 = unsafe2;
                                    i46 = i22;
                                    c2674p0 = c2674p02;
                                    obj2 = obj4;
                                    unsafe = unsafe3;
                                    i18 = i39;
                                    i19 = i21;
                                    i17 = i46;
                                    break;
                                } else {
                                    int O6 = B0.O(bArr, i22, p16);
                                    Object obj5 = obj4;
                                    unsafe2.putLong(obj5, j10, p16.f29376b);
                                    obj4 = obj5;
                                    i34 |= i48;
                                    i28 = i11;
                                    i29 = O6;
                                    bArr4 = bArr;
                                    p13 = p16;
                                    i32 = i21;
                                    i31 = i43;
                                    unsafe5 = unsafe2;
                                    i30 = i39;
                                }
                            case 4:
                            case 11:
                                unsafe2 = unsafe5;
                                i21 = i38;
                                i22 = i46;
                                p11 = p13;
                                bArr2 = bArr;
                                if (i40 != 0) {
                                    unsafe3 = unsafe2;
                                    i46 = i22;
                                    c2674p0 = c2674p02;
                                    obj2 = obj4;
                                    unsafe = unsafe3;
                                    i18 = i39;
                                    i19 = i21;
                                    i17 = i46;
                                    break;
                                } else {
                                    i29 = B0.M(bArr2, i22, p11);
                                    unsafe2.putInt(obj4, j10, p11.f29375a);
                                    i34 |= i48;
                                    com.google.android.gms.internal.auth.P p17 = p11;
                                    unsafe5 = unsafe2;
                                    bArr4 = bArr2;
                                    p13 = p17;
                                    i28 = i11;
                                    i30 = i39;
                                    i32 = i21;
                                    i31 = i43;
                                }
                            case 5:
                            case 14:
                                Object obj6 = obj4;
                                i21 = i38;
                                i22 = i46;
                                if (i40 != 1) {
                                    obj4 = obj6;
                                    unsafe2 = unsafe5;
                                    unsafe3 = unsafe2;
                                    i46 = i22;
                                    c2674p0 = c2674p02;
                                    obj2 = obj4;
                                    unsafe = unsafe3;
                                    i18 = i39;
                                    i19 = i21;
                                    i17 = i46;
                                    break;
                                } else {
                                    bArr2 = bArr;
                                    Unsafe unsafe6 = unsafe5;
                                    p11 = p10;
                                    unsafe6.putLong(obj6, j10, B0.k(i22, bArr));
                                    unsafe2 = unsafe6;
                                    obj4 = obj6;
                                    i29 = i22 + 8;
                                    i34 |= i48;
                                    com.google.android.gms.internal.auth.P p172 = p11;
                                    unsafe5 = unsafe2;
                                    bArr4 = bArr2;
                                    p13 = p172;
                                    i28 = i11;
                                    i30 = i39;
                                    i32 = i21;
                                    i31 = i43;
                                }
                            case 6:
                            case 13:
                                Object obj7 = obj4;
                                i21 = i38;
                                if (i40 != 5) {
                                    obj4 = obj7;
                                    i46 = i46;
                                    unsafe3 = unsafe5;
                                    c2674p0 = c2674p02;
                                    obj2 = obj4;
                                    unsafe = unsafe3;
                                    i18 = i39;
                                    i19 = i21;
                                    i17 = i46;
                                    break;
                                } else {
                                    unsafe5.putInt(obj7, j10, B0.i(i46, bArr));
                                    i29 = i46 + 4;
                                    i34 |= i48;
                                    i28 = i11;
                                    bArr4 = bArr;
                                    obj4 = obj7;
                                    i30 = i39;
                                    i32 = i21;
                                    i31 = i43;
                                    p13 = p10;
                                }
                            case 7:
                                com.google.android.gms.internal.auth.P p18 = p13;
                                i21 = i38;
                                Object obj8 = obj4;
                                if (i40 != 0) {
                                    obj4 = obj8;
                                    i46 = i46;
                                    unsafe3 = unsafe5;
                                    c2674p0 = c2674p02;
                                    obj2 = obj4;
                                    unsafe = unsafe3;
                                    i18 = i39;
                                    i19 = i21;
                                    i17 = i46;
                                    break;
                                } else {
                                    int O10 = B0.O(bArr, i46, p18);
                                    N0.f33398c.m(obj8, j10, p18.f29376b != 0 ? 1 : i45);
                                    i34 |= i48;
                                    i28 = i11;
                                    i29 = O10;
                                    i30 = i39;
                                    i32 = i21;
                                    i31 = i43;
                                    bArr4 = bArr;
                                    obj4 = obj8;
                                    p13 = p10;
                                }
                            case 8:
                                p12 = p13;
                                i21 = i38;
                                i23 = i46;
                                obj3 = obj4;
                                bArr3 = bArr;
                                if (i40 != 2) {
                                    obj4 = obj3;
                                    i46 = i23;
                                    unsafe3 = unsafe5;
                                    c2674p0 = c2674p02;
                                    obj2 = obj4;
                                    unsafe = unsafe3;
                                    i18 = i39;
                                    i19 = i21;
                                    i17 = i46;
                                    break;
                                } else {
                                    D10 = (i20 & 536870912) == 0 ? B0.D(bArr3, i23, p12) : B0.G(bArr3, i23, p12);
                                    unsafe5.putObject(obj3, j10, p12.f29377c);
                                    i34 |= i48;
                                    int i50 = D10;
                                    bArr4 = bArr3;
                                    obj4 = obj3;
                                    p13 = p12;
                                    i29 = i50;
                                    i28 = i11;
                                    i30 = i39;
                                    i32 = i21;
                                    i31 = i43;
                                }
                            case 9:
                                Unsafe unsafe7 = unsafe5;
                                i21 = i38;
                                com.google.android.gms.internal.auth.P p19 = p13;
                                if (i40 != 2) {
                                    obj3 = obj4;
                                    bArr3 = bArr;
                                    unsafe5 = unsafe7;
                                    i23 = i46;
                                    p12 = p19;
                                    obj4 = obj3;
                                    i46 = i23;
                                    unsafe3 = unsafe5;
                                    c2674p0 = c2674p02;
                                    obj2 = obj4;
                                    unsafe = unsafe3;
                                    i18 = i39;
                                    i19 = i21;
                                    i17 = i46;
                                    break;
                                } else {
                                    Object obj9 = obj4;
                                    Object B10 = c2674p02.B(i43, obj9);
                                    obj3 = obj9;
                                    unsafe5 = unsafe7;
                                    D10 = B0.Y(B10, c2674p02.q(i43), bArr, i46, i11, p19);
                                    bArr3 = bArr;
                                    p12 = p19;
                                    c2674p02.V(i43, obj3, B10);
                                    i34 |= i48;
                                    int i502 = D10;
                                    bArr4 = bArr3;
                                    obj4 = obj3;
                                    p13 = p12;
                                    i29 = i502;
                                    i28 = i11;
                                    i30 = i39;
                                    i32 = i21;
                                    i31 = i43;
                                }
                            case 10:
                                unsafe2 = unsafe5;
                                i21 = i38;
                                i22 = i46;
                                p11 = p13;
                                bArr2 = bArr;
                                if (i40 != 2) {
                                    unsafe3 = unsafe2;
                                    i46 = i22;
                                    c2674p0 = c2674p02;
                                    obj2 = obj4;
                                    unsafe = unsafe3;
                                    i18 = i39;
                                    i19 = i21;
                                    i17 = i46;
                                    break;
                                } else {
                                    i29 = B0.e(bArr2, i22, p11);
                                    unsafe2.putObject(obj4, j10, p11.f29377c);
                                    i34 |= i48;
                                    com.google.android.gms.internal.auth.P p1722 = p11;
                                    unsafe5 = unsafe2;
                                    bArr4 = bArr2;
                                    p13 = p1722;
                                    i28 = i11;
                                    i30 = i39;
                                    i32 = i21;
                                    i31 = i43;
                                }
                            case 12:
                                unsafe2 = unsafe5;
                                i21 = i38;
                                i22 = i46;
                                p11 = p13;
                                bArr2 = bArr;
                                if (i40 != 0) {
                                    unsafe3 = unsafe2;
                                    i46 = i22;
                                    c2674p0 = c2674p02;
                                    obj2 = obj4;
                                    unsafe = unsafe3;
                                    i18 = i39;
                                    i19 = i21;
                                    i17 = i46;
                                    break;
                                } else {
                                    i29 = B0.M(bArr2, i22, p11);
                                    int i51 = p11.f29375a;
                                    P o3 = c2674p02.o(i43);
                                    if (o3 == null || o3.isInRange(i51)) {
                                        unsafe2.putInt(obj4, j10, i51);
                                        i34 |= i48;
                                        com.google.android.gms.internal.auth.P p17222 = p11;
                                        unsafe5 = unsafe2;
                                        bArr4 = bArr2;
                                        p13 = p17222;
                                        i28 = i11;
                                        i30 = i39;
                                        i32 = i21;
                                        i31 = i43;
                                    } else {
                                        r(obj4).f(i21, Long.valueOf(i51));
                                        com.google.android.gms.internal.auth.P p172222 = p11;
                                        unsafe5 = unsafe2;
                                        bArr4 = bArr2;
                                        p13 = p172222;
                                        i28 = i11;
                                        i30 = i39;
                                        i32 = i21;
                                        i31 = i43;
                                    }
                                }
                                break;
                            case 15:
                                unsafe2 = unsafe5;
                                i21 = i38;
                                i22 = i46;
                                p11 = p13;
                                bArr2 = bArr;
                                if (i40 != 0) {
                                    unsafe3 = unsafe2;
                                    i46 = i22;
                                    c2674p0 = c2674p02;
                                    obj2 = obj4;
                                    unsafe = unsafe3;
                                    i18 = i39;
                                    i19 = i21;
                                    i17 = i46;
                                    break;
                                } else {
                                    i29 = B0.M(bArr2, i22, p11);
                                    unsafe2.putInt(obj4, j10, AbstractC2671o.b(p11.f29375a));
                                    i34 |= i48;
                                    com.google.android.gms.internal.auth.P p1722222 = p11;
                                    unsafe5 = unsafe2;
                                    bArr4 = bArr2;
                                    p13 = p1722222;
                                    i28 = i11;
                                    i30 = i39;
                                    i32 = i21;
                                    i31 = i43;
                                }
                            case 16:
                                com.google.android.gms.internal.auth.P p20 = p13;
                                i21 = i38;
                                i22 = i46;
                                if (i40 != 0) {
                                    unsafe2 = unsafe5;
                                    unsafe3 = unsafe2;
                                    i46 = i22;
                                    c2674p0 = c2674p02;
                                    obj2 = obj4;
                                    unsafe = unsafe3;
                                    i18 = i39;
                                    i19 = i21;
                                    i17 = i46;
                                    break;
                                } else {
                                    int O11 = B0.O(bArr, i22, p20);
                                    long c2 = AbstractC2671o.c(p20.f29376b);
                                    Object obj10 = obj4;
                                    Unsafe unsafe8 = unsafe5;
                                    unsafe8.putLong(obj10, j10, c2);
                                    obj4 = obj10;
                                    i34 |= i48;
                                    unsafe5 = unsafe8;
                                    bArr4 = bArr;
                                    p13 = p20;
                                    i28 = i11;
                                    i29 = O11;
                                    i30 = i39;
                                    i32 = i21;
                                    i31 = i43;
                                }
                            case 17:
                                if (i40 != 3) {
                                    i21 = i38;
                                    unsafe3 = unsafe5;
                                    c2674p0 = c2674p02;
                                    obj2 = obj4;
                                    unsafe = unsafe3;
                                    i18 = i39;
                                    i19 = i21;
                                    i17 = i46;
                                    break;
                                } else {
                                    Object B11 = c2674p02.B(i43, obj4);
                                    i21 = i38;
                                    i29 = B0.X(B11, c2674p02.q(i43), bArr, i46, i28, (i39 << 3) | 4, p13);
                                    c2674p02.V(i43, obj4, B11);
                                    i34 |= i48;
                                    p13 = p13;
                                    bArr4 = bArr;
                                    i28 = i11;
                                    i30 = i39;
                                    i32 = i21;
                                    i31 = i43;
                                }
                            default:
                                unsafe3 = unsafe5;
                                i21 = i38;
                                c2674p0 = c2674p02;
                                obj2 = obj4;
                                unsafe = unsafe3;
                                i18 = i39;
                                i19 = i21;
                                i17 = i46;
                                break;
                        }
                    } else {
                        Unsafe unsafe9 = unsafe5;
                        com.google.android.gms.internal.auth.P p21 = p13;
                        if (X10 != 27) {
                            if (X10 <= 49) {
                                unsafe = unsafe9;
                                i24 = i33;
                                i25 = i34;
                                int M8 = c2674p02.M(obj, bArr, i46, i11, i38, i39, i40, i43, i44, X10, j10, p10);
                                i26 = i38;
                                i43 = i43;
                                if (M8 != i46) {
                                    c2674p02 = this;
                                    obj4 = obj;
                                    bArr4 = bArr;
                                    i28 = i11;
                                    p13 = p10;
                                    i29 = M8;
                                    i30 = i39;
                                } else {
                                    c2674p0 = this;
                                    i17 = M8;
                                    i18 = i39;
                                    i19 = i26;
                                    i33 = i24;
                                    i34 = i25;
                                    obj2 = obj;
                                }
                            } else {
                                unsafe = unsafe9;
                                i25 = i34;
                                i27 = i46;
                                i26 = i38;
                                i24 = i33;
                                if (X10 != 50) {
                                    i18 = i39;
                                    i19 = i26;
                                    int J10 = J(obj, bArr, i27, i11, i19, i18, i40, i44, X10, j10, i43, p10);
                                    c2674p0 = this;
                                    obj2 = obj;
                                    if (J10 != i27) {
                                        bArr4 = bArr;
                                        i28 = i11;
                                        i29 = J10;
                                        c2674p02 = c2674p0;
                                        obj4 = obj2;
                                        i33 = i24;
                                        i34 = i25;
                                        unsafe5 = unsafe;
                                        p13 = p10;
                                        i32 = i19;
                                        i30 = i18;
                                        i31 = i43;
                                    } else {
                                        i17 = J10;
                                        i33 = i24;
                                        i34 = i25;
                                    }
                                } else if (i40 == 2) {
                                    int I10 = I(obj, bArr, i27, i11, i43, j10, p10);
                                    if (I10 != i27) {
                                        c2674p02 = this;
                                        obj4 = obj;
                                        bArr4 = bArr;
                                        i28 = i11;
                                        p13 = p10;
                                        i29 = I10;
                                        i30 = i39;
                                    } else {
                                        c2674p0 = this;
                                        obj2 = obj;
                                        i17 = I10;
                                    }
                                } else {
                                    c2674p0 = this;
                                    obj2 = obj;
                                    i17 = i27;
                                }
                            }
                            i32 = i26;
                            i31 = i43;
                            i33 = i24;
                            i34 = i25;
                            unsafe5 = unsafe;
                        } else if (i40 == 2) {
                            U u = (U) unsafe9.getObject(obj4, j10);
                            if (!((AbstractC2649d) u).f33442a) {
                                int size = u.size();
                                u = u.i(size == 0 ? 10 : size * 2);
                                unsafe9.putObject(obj4, j10, u);
                            }
                            unsafe5 = unsafe9;
                            bArr4 = bArr;
                            i28 = i11;
                            p13 = p10;
                            i29 = B0.r(c2674p02.q(i43), i38, bArr, i46, i11, u, p21);
                            i32 = i38;
                            i30 = i39;
                            i31 = i43;
                            obj4 = obj;
                        } else {
                            unsafe = unsafe9;
                            i26 = i38;
                            i24 = i33;
                            i25 = i34;
                            i27 = i46;
                            c2674p0 = this;
                            obj2 = obj;
                            i17 = i27;
                        }
                        i18 = i39;
                        i19 = i26;
                        i33 = i24;
                        i34 = i25;
                    }
                }
                if (i19 != i12 || i12 == 0) {
                    int i52 = i19;
                    int H4 = B0.H(i52, bArr, i17, i11, r(obj2), p10);
                    i28 = i11;
                    i32 = i52;
                    i30 = i18;
                    c2674p02 = c2674p0;
                    obj4 = obj2;
                    i31 = i43;
                    unsafe5 = unsafe;
                    p13 = p10;
                    i29 = H4;
                    bArr4 = bArr;
                } else {
                    i13 = i11;
                    i14 = i17;
                    i32 = i19;
                }
            } else {
                c2674p0 = c2674p02;
                i13 = i28;
                unsafe = unsafe5;
                obj2 = obj4;
                i14 = i29;
            }
        }
        if (i33 != 1048575) {
            unsafe.putInt(obj2, i33, i34);
        }
        F0 f02 = null;
        int i53 = c2674p0.f33506i;
        while (i53 < c2674p0.f33507j) {
            f02 = (F0) c2674p0.n(obj2, c2674p0.f33505h[i53], f02, c2674p0.m, obj);
            i53++;
            obj2 = obj;
        }
        C2674p0 c2674p03 = c2674p0;
        if (f02 != null) {
            ((G0) c2674p03.m).getClass();
            ((J) obj).unknownFields = f02;
        }
        if (i12 == 0) {
            if (i14 != i13) {
                throw W.f();
            }
        } else if (i14 > i13 || i32 != i12) {
            throw W.f();
        }
        return i14;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:76:0x009b. Please report as an issue. */
    public final void L(Object obj, byte[] bArr, int i10, int i11, com.google.android.gms.internal.auth.P p10) {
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
        Unsafe unsafe3;
        com.google.android.gms.internal.auth.P p11;
        byte[] bArr2;
        int i19;
        byte[] bArr3;
        int i20;
        Object obj4;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        C2674p0 c2674p0 = this;
        Object obj5 = obj;
        byte[] bArr4 = bArr;
        int i26 = i11;
        com.google.android.gms.internal.auth.P p12 = p10;
        l(obj5);
        Unsafe unsafe4 = f33497p;
        int i27 = i10;
        int i28 = -1;
        int i29 = 0;
        int i30 = 1048575;
        int i31 = 0;
        while (i27 < i26) {
            int i32 = i27 + 1;
            int i33 = bArr4[i27];
            if (i33 < 0) {
                i32 = B0.L(i33, bArr4, i32, p12);
                i33 = p12.f29375a;
            }
            int i34 = i33 >>> 3;
            int i35 = i33 & 7;
            int i36 = c2674p0.f33501d;
            int i37 = c2674p0.f33500c;
            if (i34 > i28) {
                i13 = (i34 < i37 || i34 > i36) ? -1 : c2674p0.U(i34, i29 / 3);
                i12 = 0;
            } else if (i34 < i37 || i34 > i36) {
                i12 = 0;
                i13 = -1;
            } else {
                i12 = 0;
                i13 = c2674p0.U(i34, 0);
            }
            int i38 = i13;
            if (i38 == -1) {
                unsafe = unsafe4;
                i14 = i33;
                i15 = i12;
                obj2 = obj5;
                i16 = i32;
                i17 = i34;
            } else {
                int[] iArr = c2674p0.f33498a;
                int i39 = iArr[i38 + 1];
                int X10 = X(i39);
                int i40 = i33;
                long j10 = i39 & 1048575;
                if (X10 <= 17) {
                    int i41 = iArr[i38 + 2];
                    int i42 = 1 << (i41 >>> 20);
                    int i43 = i41 & 1048575;
                    if (i43 != i30) {
                        int i44 = 1048575;
                        i18 = i39;
                        if (i30 != 1048575) {
                            unsafe4.putInt(obj5, i30, i31);
                            i44 = 1048575;
                        }
                        if (i43 != i44) {
                            i31 = unsafe4.getInt(obj5, i43);
                        }
                        i30 = i43;
                    } else {
                        i18 = i39;
                    }
                    switch (X10) {
                        case 0:
                            unsafe3 = unsafe4;
                            p11 = p12;
                            bArr2 = bArr4;
                            i19 = i32;
                            if (i35 != 1) {
                                obj3 = obj5;
                                i14 = i40;
                                obj2 = obj3;
                                i16 = i19;
                                unsafe = unsafe3;
                                i15 = i38;
                                i17 = i34;
                                break;
                            } else {
                                N0.f33398c.o(obj5, j10, B0.g(i19, bArr2));
                                i27 = i19 + 8;
                                i31 |= i42;
                                unsafe4 = unsafe3;
                                i29 = i38;
                                bArr4 = bArr2;
                                i28 = i34;
                                i26 = i11;
                                p12 = p11;
                                break;
                            }
                        case 1:
                            unsafe3 = unsafe4;
                            p11 = p12;
                            bArr2 = bArr4;
                            i19 = i32;
                            if (i35 != 5) {
                                obj3 = obj5;
                                i14 = i40;
                                obj2 = obj3;
                                i16 = i19;
                                unsafe = unsafe3;
                                i15 = i38;
                                i17 = i34;
                                break;
                            } else {
                                N0.f33398c.p(obj5, j10, B0.m(i19, bArr2));
                                i27 = i19 + 4;
                                i31 |= i42;
                                unsafe4 = unsafe3;
                                i29 = i38;
                                bArr4 = bArr2;
                                i28 = i34;
                                i26 = i11;
                                p12 = p11;
                                break;
                            }
                        case 2:
                        case 3:
                            p11 = p12;
                            bArr2 = bArr4;
                            i19 = i32;
                            if (i35 != 0) {
                                unsafe3 = unsafe4;
                                obj3 = obj5;
                                i14 = i40;
                                obj2 = obj3;
                                i16 = i19;
                                unsafe = unsafe3;
                                i15 = i38;
                                i17 = i34;
                                break;
                            } else {
                                int O6 = B0.O(bArr2, i19, p11);
                                unsafe4.putLong(obj5, j10, p11.f29376b);
                                i31 |= i42;
                                i27 = O6;
                                i29 = i38;
                                bArr4 = bArr2;
                                i28 = i34;
                                i26 = i11;
                                p12 = p11;
                                break;
                            }
                        case 4:
                        case 11:
                            p11 = p12;
                            bArr3 = bArr4;
                            i19 = i32;
                            if (i35 != 0) {
                                unsafe3 = unsafe4;
                                obj3 = obj5;
                                i14 = i40;
                                obj2 = obj3;
                                i16 = i19;
                                unsafe = unsafe3;
                                i15 = i38;
                                i17 = i34;
                                break;
                            } else {
                                int M8 = B0.M(bArr3, i19, p11);
                                unsafe4.putInt(obj5, j10, p11.f29375a);
                                i31 |= i42;
                                i26 = i11;
                                i27 = M8;
                                i29 = i38;
                                bArr4 = bArr3;
                                i28 = i34;
                                p12 = p11;
                                break;
                            }
                        case 5:
                        case 14:
                            unsafe3 = unsafe4;
                            int i45 = i32;
                            p11 = p12;
                            bArr3 = bArr4;
                            Object obj6 = obj5;
                            if (i35 != 1) {
                                obj5 = obj6;
                                i19 = i45;
                                obj3 = obj5;
                                i14 = i40;
                                obj2 = obj3;
                                i16 = i19;
                                unsafe = unsafe3;
                                i15 = i38;
                                i17 = i34;
                                break;
                            } else {
                                long k10 = B0.k(i45, bArr3);
                                obj5 = obj6;
                                unsafe4 = unsafe3;
                                unsafe4.putLong(obj5, j10, k10);
                                i27 = i45 + 8;
                                i31 |= i42;
                                i26 = i11;
                                i29 = i38;
                                bArr4 = bArr3;
                                i28 = i34;
                                p12 = p11;
                                break;
                            }
                        case 6:
                        case 13:
                            unsafe3 = unsafe4;
                            i20 = i32;
                            p11 = p12;
                            bArr2 = bArr4;
                            obj4 = obj5;
                            if (i35 != 5) {
                                Object obj7 = obj4;
                                i19 = i20;
                                obj3 = obj7;
                                i14 = i40;
                                obj2 = obj3;
                                i16 = i19;
                                unsafe = unsafe3;
                                i15 = i38;
                                i17 = i34;
                                break;
                            } else {
                                unsafe3.putInt(obj4, j10, B0.i(i20, bArr2));
                                i27 = i20 + 4;
                                i31 |= i42;
                                obj5 = obj4;
                                unsafe4 = unsafe3;
                                i29 = i38;
                                bArr4 = bArr2;
                                i28 = i34;
                                i26 = i11;
                                p12 = p11;
                                break;
                            }
                        case 7:
                            unsafe3 = unsafe4;
                            i20 = i32;
                            p11 = p12;
                            bArr2 = bArr4;
                            obj4 = obj5;
                            if (i35 != 0) {
                                Object obj72 = obj4;
                                i19 = i20;
                                obj3 = obj72;
                                i14 = i40;
                                obj2 = obj3;
                                i16 = i19;
                                unsafe = unsafe3;
                                i15 = i38;
                                i17 = i34;
                                break;
                            } else {
                                i27 = B0.O(bArr2, i20, p11);
                                N0.f33398c.m(obj4, j10, p11.f29376b != 0);
                                i31 |= i42;
                                obj5 = obj4;
                                unsafe4 = unsafe3;
                                i29 = i38;
                                bArr4 = bArr2;
                                i28 = i34;
                                i26 = i11;
                                p12 = p11;
                                break;
                            }
                        case 8:
                            unsafe3 = unsafe4;
                            i20 = i32;
                            p11 = p12;
                            bArr2 = bArr4;
                            obj4 = obj5;
                            if (i35 != 2) {
                                Object obj722 = obj4;
                                i19 = i20;
                                obj3 = obj722;
                                i14 = i40;
                                obj2 = obj3;
                                i16 = i19;
                                unsafe = unsafe3;
                                i15 = i38;
                                i17 = i34;
                                break;
                            } else {
                                i27 = (i18 & 536870912) == 0 ? B0.D(bArr2, i20, p11) : B0.G(bArr2, i20, p11);
                                unsafe3.putObject(obj4, j10, p11.f29377c);
                                i31 |= i42;
                                obj5 = obj4;
                                unsafe4 = unsafe3;
                                i29 = i38;
                                bArr4 = bArr2;
                                i28 = i34;
                                i26 = i11;
                                p12 = p11;
                                break;
                            }
                        case 9:
                            Object obj8 = obj5;
                            Unsafe unsafe5 = unsafe4;
                            obj3 = obj8;
                            if (i35 != 2) {
                                unsafe3 = unsafe5;
                                i19 = i32;
                                i14 = i40;
                                obj2 = obj3;
                                i16 = i19;
                                unsafe = unsafe3;
                                i15 = i38;
                                i17 = i34;
                                break;
                            } else {
                                Object B10 = c2674p0.B(i38, obj3);
                                byte[] bArr5 = bArr4;
                                obj4 = obj3;
                                int i46 = i26;
                                unsafe3 = unsafe5;
                                int i47 = i32;
                                com.google.android.gms.internal.auth.P p13 = p12;
                                int Y10 = B0.Y(B10, c2674p0.q(i38), bArr5, i47, i46, p13);
                                bArr2 = bArr5;
                                p11 = p13;
                                c2674p0.V(i38, obj4, B10);
                                i31 |= i42;
                                i27 = Y10;
                                obj5 = obj4;
                                unsafe4 = unsafe3;
                                i29 = i38;
                                bArr4 = bArr2;
                                i28 = i34;
                                i26 = i11;
                                p12 = p11;
                                break;
                            }
                        case 10:
                            Object obj9 = obj5;
                            unsafe2 = unsafe4;
                            obj3 = obj9;
                            if (i35 != 2) {
                                unsafe3 = unsafe2;
                                i19 = i32;
                                i14 = i40;
                                obj2 = obj3;
                                i16 = i19;
                                unsafe = unsafe3;
                                i15 = i38;
                                i17 = i34;
                                break;
                            } else {
                                i27 = B0.e(bArr4, i32, p12);
                                unsafe2.putObject(obj3, j10, p12.f29377c);
                                i31 |= i42;
                                Unsafe unsafe6 = unsafe2;
                                obj5 = obj3;
                                unsafe4 = unsafe6;
                                i29 = i38;
                                i28 = i34;
                                break;
                            }
                        case 12:
                            Object obj10 = obj5;
                            unsafe2 = unsafe4;
                            obj3 = obj10;
                            if (i35 != 0) {
                                unsafe3 = unsafe2;
                                i19 = i32;
                                i14 = i40;
                                obj2 = obj3;
                                i16 = i19;
                                unsafe = unsafe3;
                                i15 = i38;
                                i17 = i34;
                                break;
                            } else {
                                i27 = B0.M(bArr4, i32, p12);
                                unsafe2.putInt(obj3, j10, p12.f29375a);
                                i31 |= i42;
                                Unsafe unsafe62 = unsafe2;
                                obj5 = obj3;
                                unsafe4 = unsafe62;
                                i29 = i38;
                                i28 = i34;
                                break;
                            }
                        case 15:
                            Object obj11 = obj5;
                            unsafe2 = unsafe4;
                            obj3 = obj11;
                            if (i35 != 0) {
                                unsafe3 = unsafe2;
                                i19 = i32;
                                i14 = i40;
                                obj2 = obj3;
                                i16 = i19;
                                unsafe = unsafe3;
                                i15 = i38;
                                i17 = i34;
                                break;
                            } else {
                                i27 = B0.M(bArr4, i32, p12);
                                unsafe2.putInt(obj3, j10, AbstractC2671o.b(p12.f29375a));
                                i31 |= i42;
                                Unsafe unsafe622 = unsafe2;
                                obj5 = obj3;
                                unsafe4 = unsafe622;
                                i29 = i38;
                                i28 = i34;
                                break;
                            }
                        case 16:
                            if (i35 != 0) {
                                Object obj12 = obj5;
                                unsafe2 = unsafe4;
                                obj3 = obj12;
                                unsafe3 = unsafe2;
                                i19 = i32;
                                i14 = i40;
                                obj2 = obj3;
                                i16 = i19;
                                unsafe = unsafe3;
                                i15 = i38;
                                i17 = i34;
                                break;
                            } else {
                                int O10 = B0.O(bArr4, i32, p12);
                                unsafe4.putLong(obj5, j10, AbstractC2671o.c(p12.f29376b));
                                i31 |= i42;
                                obj5 = obj5;
                                unsafe4 = unsafe4;
                                i27 = O10;
                                i29 = i38;
                                i28 = i34;
                                break;
                            }
                        default:
                            unsafe3 = unsafe4;
                            obj3 = obj5;
                            i19 = i32;
                            i14 = i40;
                            obj2 = obj3;
                            i16 = i19;
                            unsafe = unsafe3;
                            i15 = i38;
                            i17 = i34;
                            break;
                    }
                } else {
                    Unsafe unsafe7 = unsafe4;
                    Object obj13 = obj5;
                    byte[] bArr6 = bArr4;
                    int i48 = i32;
                    if (X10 == 27) {
                        if (i35 == 2) {
                            U u = (U) unsafe7.getObject(obj13, j10);
                            if (!((AbstractC2649d) u).f33442a) {
                                int size = u.size();
                                u = u.i(size == 0 ? 10 : size * 2);
                                unsafe7.putObject(obj13, j10, u);
                            }
                            int r5 = B0.r(c2674p0.q(i38), i40, bArr6, i48, i11, u, p10);
                            obj5 = obj;
                            bArr4 = bArr;
                            p12 = p10;
                            i27 = r5;
                            unsafe4 = unsafe7;
                            i29 = i38;
                            i28 = i34;
                            i26 = i11;
                        } else {
                            i25 = i48;
                            unsafe = unsafe7;
                            i15 = i38;
                            i23 = i30;
                            i21 = i31;
                            i24 = i34;
                            i22 = i40;
                            i16 = i25;
                            i17 = i24;
                            i14 = i22;
                            i30 = i23;
                            i31 = i21;
                            obj2 = obj;
                        }
                    } else if (X10 <= 49) {
                        i15 = i38;
                        i23 = i30;
                        unsafe = unsafe7;
                        i21 = i31;
                        int M10 = c2674p0.M(obj, bArr, i48, i11, i40, i34, i35, i15, i39, X10, j10, p10);
                        i22 = i40;
                        i24 = i34;
                        if (M10 != i48) {
                            c2674p0 = this;
                            obj5 = obj;
                            p12 = p10;
                            i27 = M10;
                            i29 = i15;
                            i28 = i24;
                            i30 = i23;
                            i31 = i21;
                            unsafe4 = unsafe;
                            bArr4 = bArr;
                            i26 = i11;
                        } else {
                            i16 = M10;
                            i17 = i24;
                            i14 = i22;
                            i30 = i23;
                            i31 = i21;
                            obj2 = obj;
                        }
                    } else {
                        unsafe = unsafe7;
                        i15 = i38;
                        i21 = i31;
                        i22 = i40;
                        i23 = i30;
                        i24 = i34;
                        i25 = i48;
                        if (X10 != 50) {
                            i17 = i24;
                            i14 = i22;
                            int J10 = J(obj, bArr, i25, i11, i14, i17, i35, i39, X10, j10, i15, p10);
                            obj2 = obj;
                            i15 = i15;
                            if (J10 != i25) {
                                c2674p0 = this;
                                p12 = p10;
                                i28 = i17;
                                i27 = J10;
                                i29 = i15;
                                obj5 = obj2;
                                i30 = i23;
                                i31 = i21;
                                unsafe4 = unsafe;
                                bArr4 = bArr;
                                i26 = i11;
                            } else {
                                i16 = J10;
                                i30 = i23;
                                i31 = i21;
                            }
                        } else if (i35 == 2) {
                            int I10 = I(obj, bArr, i25, i11, i15, j10, p10);
                            i15 = i15;
                            if (I10 != i25) {
                                c2674p0 = this;
                                obj5 = obj;
                                bArr4 = bArr;
                                p12 = p10;
                                i27 = I10;
                                i29 = i15;
                                i28 = i24;
                                i30 = i23;
                                i31 = i21;
                                unsafe4 = unsafe;
                                i26 = i11;
                            } else {
                                i16 = I10;
                                i17 = i24;
                                i14 = i22;
                                i30 = i23;
                                i31 = i21;
                                obj2 = obj;
                            }
                        } else {
                            i16 = i25;
                            i17 = i24;
                            i14 = i22;
                            i30 = i23;
                            i31 = i21;
                            obj2 = obj;
                        }
                    }
                }
            }
            int H4 = B0.H(i14, bArr, i16, i11, r(obj2), p10);
            bArr4 = bArr;
            p12 = p10;
            i28 = i17;
            i29 = i15;
            obj5 = obj2;
            unsafe4 = unsafe;
            i26 = i11;
            i27 = H4;
            c2674p0 = this;
        }
        Unsafe unsafe8 = unsafe4;
        Object obj14 = obj5;
        int i49 = i26;
        int i50 = i30;
        int i51 = i31;
        if (i50 != 1048575) {
            unsafe8.putInt(obj14, i50, i51);
        }
        if (i27 != i49) {
            throw W.f();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final int M(Object obj, byte[] bArr, int i10, int i11, int i12, int i13, int i14, int i15, long j10, int i16, long j11, com.google.android.gms.internal.auth.P p10) {
        int N4;
        Unsafe unsafe = f33497p;
        U u = (U) unsafe.getObject(obj, j11);
        if (!((AbstractC2649d) u).f33442a) {
            int size = u.size();
            u = u.i(size == 0 ? 10 : size * 2);
            unsafe.putObject(obj, j11, u);
        }
        U u6 = u;
        switch (i16) {
            case 18:
            case 35:
                if (i14 == 2) {
                    return B0.t(bArr, i10, u6, p10);
                }
                if (i14 == 1) {
                    return B0.h(i12, bArr, i10, i11, u6, p10);
                }
                return i10;
            case 19:
            case 36:
                if (i14 == 2) {
                    return B0.w(bArr, i10, u6, p10);
                }
                if (i14 == 5) {
                    return B0.n(i12, bArr, i10, i11, u6, p10);
                }
                return i10;
            case 20:
            case 21:
            case 37:
            case 38:
                if (i14 == 2) {
                    return B0.A(bArr, i10, u6, p10);
                }
                if (i14 == 0) {
                    return B0.P(i12, bArr, i10, i11, u6, p10);
                }
                return i10;
            case 22:
            case AvailableCode.HMS_IS_SPOOF /* 29 */:
            case 39:
            case 43:
                if (i14 == 2) {
                    return B0.z(bArr, i10, u6, p10);
                }
                if (i14 == 0) {
                    return B0.N(i12, bArr, i10, i11, u6, p10);
                }
                return i10;
            case 23:
            case MaterialButton.ICON_GRAVITY_TEXT_TOP /* 32 */:
            case 40:
            case 46:
                if (i14 == 2) {
                    return B0.v(bArr, i10, u6, p10);
                }
                if (i14 == 1) {
                    return B0.l(i12, bArr, i10, i11, u6, p10);
                }
                return i10;
            case BuildConfig.MIN_SDK_VERSION /* 24 */:
            case AvailableCode.CURRENT_SHOWING_SERVICE_UNAVAILABLE /* 31 */:
            case 41:
            case 45:
                if (i14 == 2) {
                    return B0.u(bArr, i10, u6, p10);
                }
                if (i14 == 5) {
                    return B0.j(i12, bArr, i10, i11, u6, p10);
                }
                return i10;
            case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
            case 42:
                if (i14 == 2) {
                    return B0.s(bArr, i10, u6, p10);
                }
                if (i14 == 0) {
                    return B0.d(i12, bArr, i10, i11, u6, p10);
                }
                return i10;
            case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                if (i14 == 2) {
                    return (j10 & 536870912) == 0 ? B0.E(i12, bArr, i10, i11, u6, p10) : B0.F(i12, bArr, i10, i11, u6, p10);
                }
                return i10;
            case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                if (i14 == 2) {
                    return B0.r(q(i15), i12, bArr, i10, i11, u6, p10);
                }
                return i10;
            case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                if (i14 == 2) {
                    return B0.f(i12, bArr, i10, i11, u6, p10);
                }
                return i10;
            case AvailableCode.USER_ALREADY_KNOWS_SERVICE_UNAVAILABLE /* 30 */:
            case 44:
                if (i14 != 2) {
                    if (i14 == 0) {
                        N4 = B0.N(i12, bArr, i10, i11, u6, p10);
                    }
                    return i10;
                }
                N4 = B0.z(bArr, i10, u6, p10);
                z0.v(obj, i13, u6, o(i15), null, this.m);
                return N4;
            case BuildConfig.TARGET_SDK_VERSION /* 33 */:
            case 47:
                if (i14 == 2) {
                    return B0.x(bArr, i10, u6, p10);
                }
                if (i14 == 0) {
                    return B0.B(i12, bArr, i10, i11, u6, p10);
                }
                return i10;
            case 34:
            case 48:
                if (i14 == 2) {
                    return B0.y(bArr, i10, u6, p10);
                }
                if (i14 == 0) {
                    return B0.C(i12, bArr, i10, i11, u6, p10);
                }
                return i10;
            case 49:
                if (i14 == 3) {
                    return B0.p(q(i15), i12, bArr, i10, i11, u6, p10);
                }
                return i10;
            default:
                return i10;
        }
    }

    public final void N(Object obj, long j10, C2673p c2673p, y0 y0Var, C2688x c2688x) {
        int z5;
        List c2 = this.f33509l.c(j10, obj);
        AbstractC2671o abstractC2671o = c2673p.f33492a;
        if (B0.U(c2673p.f33493b) != 3) {
            throw W.c();
        }
        int i10 = c2673p.f33493b;
        do {
            Object c4 = y0Var.c();
            c2673p.b(c4, y0Var, c2688x);
            y0Var.a(c4);
            c2.add(c4);
            if (abstractC2671o.e() || c2673p.f33495d != 0) {
                return;
            } else {
                z5 = abstractC2671o.z();
            }
        } while (z5 == i10);
        c2673p.f33495d = z5;
    }

    public final void O(Object obj, int i10, C2673p c2673p, y0 y0Var, C2688x c2688x) {
        int z5;
        List c2 = this.f33509l.c(i10 & 1048575, obj);
        AbstractC2671o abstractC2671o = c2673p.f33492a;
        if (B0.U(c2673p.f33493b) != 2) {
            throw W.c();
        }
        int i11 = c2673p.f33493b;
        do {
            Object c4 = y0Var.c();
            c2673p.c(c4, y0Var, c2688x);
            y0Var.a(c4);
            c2.add(c4);
            if (abstractC2671o.e() || c2673p.f33495d != 0) {
                return;
            } else {
                z5 = abstractC2671o.z();
            }
        } while (z5 == i11);
        c2673p.f33495d = z5;
    }

    public final void P(Object obj, int i10, C2673p c2673p) {
        if ((536870912 & i10) != 0) {
            c2673p.w(2);
            N0.p(i10 & 1048575, obj, c2673p.f33492a.y());
        } else if (!this.f33503f) {
            N0.p(i10 & 1048575, obj, c2673p.e());
        } else {
            c2673p.w(2);
            N0.p(i10 & 1048575, obj, c2673p.f33492a.x());
        }
    }

    public final void Q(Object obj, int i10, C2673p c2673p) {
        int i11 = 536870912 & i10;
        AbstractC2648c0 abstractC2648c0 = this.f33509l;
        if (i11 != 0) {
            c2673p.s(abstractC2648c0.c(i10 & 1048575, obj), true);
        } else {
            c2673p.s(abstractC2648c0.c(i10 & 1048575, obj), false);
        }
    }

    public final void S(int i10, Object obj) {
        int i11 = this.f33498a[i10 + 2];
        long j10 = 1048575 & i11;
        if (j10 == 1048575) {
            return;
        }
        N0.n(j10, (1 << (i11 >>> 20)) | N0.f33398c.i(j10, obj), obj);
    }

    public final void T(int i10, int i11, Object obj) {
        N0.n(this.f33498a[i11 + 2] & 1048575, i10, obj);
    }

    public final int U(int i10, int i11) {
        int[] iArr = this.f33498a;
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

    public final void V(int i10, Object obj, Object obj2) {
        f33497p.putObject(obj, Y(i10) & 1048575, obj2);
        S(i10, obj);
    }

    public final void W(Object obj, int i10, Object obj2, int i11) {
        f33497p.putObject(obj, Y(i11) & 1048575, obj2);
        T(i10, i11, obj);
    }

    public final int Y(int i10) {
        return this.f33498a[i10 + 1];
    }

    public final void Z(Object obj, C2111q c2111q) {
        int i10;
        int i11;
        int i12;
        int[] iArr = this.f33498a;
        int length = iArr.length;
        Unsafe unsafe = f33497p;
        int i13 = 1048575;
        int i14 = 0;
        for (int i15 = 0; i15 < length; i15 = i12 + 3) {
            int Y10 = Y(i15);
            int i16 = iArr[i15];
            int X10 = X(Y10);
            if (X10 <= 17) {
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
            long j10 = Y10 & i10;
            switch (X10) {
                case 0:
                    i12 = i19;
                    if ((i11 & i14) == 0) {
                        break;
                    } else {
                        c2111q.C(i16, N0.f33398c.g(j10, obj));
                        continue;
                    }
                case 1:
                    i12 = i19;
                    if ((i11 & i14) != 0) {
                        c2111q.L(i16, N0.f33398c.h(j10, obj));
                        break;
                    } else {
                        continue;
                    }
                case 2:
                    i12 = i19;
                    if ((i11 & i14) != 0) {
                        c2111q.R(i16, unsafe.getLong(obj, j10));
                        break;
                    } else {
                        continue;
                    }
                case 3:
                    i12 = i19;
                    if ((i11 & i14) != 0) {
                        c2111q.j0(i16, unsafe.getLong(obj, j10));
                        break;
                    } else {
                        continue;
                    }
                case 4:
                    i12 = i19;
                    if ((i11 & i14) != 0) {
                        c2111q.P(i16, unsafe.getInt(obj, j10));
                        break;
                    } else {
                        continue;
                    }
                case 5:
                    i12 = i19;
                    if ((i11 & i14) != 0) {
                        c2111q.J(i16, unsafe.getLong(obj, j10));
                        break;
                    } else {
                        continue;
                    }
                case 6:
                    i12 = i19;
                    if ((i11 & i14) != 0) {
                        c2111q.H(i16, unsafe.getInt(obj, j10));
                        break;
                    } else {
                        continue;
                    }
                case 7:
                    i12 = i19;
                    if ((i11 & i14) != 0) {
                        c2111q.y(i16, N0.f33398c.d(j10, obj));
                        break;
                    } else {
                        continue;
                    }
                case 8:
                    i12 = i19;
                    if ((i11 & i14) != 0) {
                        a0(i16, unsafe.getObject(obj, j10), c2111q);
                        break;
                    } else {
                        continue;
                    }
                case 9:
                    i12 = i19;
                    if ((i11 & i14) != 0) {
                        c2111q.U(i16, unsafe.getObject(obj, j10), q(i12));
                        break;
                    } else {
                        continue;
                    }
                case 10:
                    i12 = i19;
                    if ((i11 & i14) != 0) {
                        c2111q.A(i16, (AbstractC2663k) unsafe.getObject(obj, j10));
                        break;
                    } else {
                        continue;
                    }
                case 11:
                    i12 = i19;
                    if ((i11 & i14) != 0) {
                        c2111q.h0(i16, unsafe.getInt(obj, j10));
                        break;
                    } else {
                        continue;
                    }
                case 12:
                    i12 = i19;
                    if ((i11 & i14) != 0) {
                        c2111q.F(i16, unsafe.getInt(obj, j10));
                        break;
                    } else {
                        continue;
                    }
                case 13:
                    i12 = i19;
                    if ((i11 & i14) != 0) {
                        c2111q.W(i16, unsafe.getInt(obj, j10));
                        break;
                    } else {
                        continue;
                    }
                case 14:
                    i12 = i19;
                    if ((i11 & i14) != 0) {
                        c2111q.Y(i16, unsafe.getLong(obj, j10));
                        break;
                    } else {
                        continue;
                    }
                case 15:
                    i12 = i19;
                    if ((i11 & i14) != 0) {
                        c2111q.a0(i16, unsafe.getInt(obj, j10));
                        break;
                    } else {
                        continue;
                    }
                case 16:
                    i12 = i19;
                    if ((i11 & i14) != 0) {
                        c2111q.c0(i16, unsafe.getLong(obj, j10));
                        break;
                    } else {
                        continue;
                    }
                case 17:
                    i12 = i19;
                    if ((i11 & i14) != 0) {
                        c2111q.N(i16, unsafe.getObject(obj, j10), q(i12));
                        break;
                    } else {
                        continue;
                    }
                case 18:
                    i12 = i19;
                    z0.B(iArr[i12], (List) unsafe.getObject(obj, j10), c2111q, false);
                    continue;
                case 19:
                    i12 = i19;
                    z0.E(iArr[i12], (List) unsafe.getObject(obj, j10), c2111q, false);
                    continue;
                case 20:
                    i12 = i19;
                    z0.G(iArr[i12], (List) unsafe.getObject(obj, j10), c2111q, false);
                    continue;
                case 21:
                    i12 = i19;
                    z0.M(iArr[i12], (List) unsafe.getObject(obj, j10), c2111q, false);
                    continue;
                case 22:
                    i12 = i19;
                    z0.F(iArr[i12], (List) unsafe.getObject(obj, j10), c2111q, false);
                    continue;
                case 23:
                    i12 = i19;
                    z0.D(iArr[i12], (List) unsafe.getObject(obj, j10), c2111q, false);
                    continue;
                case BuildConfig.MIN_SDK_VERSION /* 24 */:
                    i12 = i19;
                    z0.C(iArr[i12], (List) unsafe.getObject(obj, j10), c2111q, false);
                    continue;
                case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                    i12 = i19;
                    z0.A(iArr[i12], (List) unsafe.getObject(obj, j10), c2111q, false);
                    continue;
                case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                    i12 = i19;
                    int i20 = iArr[i12];
                    List list = (List) unsafe.getObject(obj, j10);
                    Class cls = z0.f33543a;
                    if (list != null && !list.isEmpty()) {
                        c2111q.g0(i20, list);
                        break;
                    }
                    break;
                case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                    i12 = i19;
                    int i21 = iArr[i12];
                    List list2 = (List) unsafe.getObject(obj, j10);
                    y0 q5 = q(i12);
                    Class cls2 = z0.f33543a;
                    if (list2 != null && !list2.isEmpty()) {
                        c2111q.V(i21, list2, q5);
                        break;
                    }
                    break;
                case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                    i12 = i19;
                    int i22 = iArr[i12];
                    List list3 = (List) unsafe.getObject(obj, j10);
                    Class cls3 = z0.f33543a;
                    if (list3 != null && !list3.isEmpty()) {
                        c2111q.B(i22, list3);
                        break;
                    }
                    break;
                case AvailableCode.HMS_IS_SPOOF /* 29 */:
                    i12 = i19;
                    z0.L(iArr[i12], (List) unsafe.getObject(obj, j10), c2111q, false);
                    break;
                case AvailableCode.USER_ALREADY_KNOWS_SERVICE_UNAVAILABLE /* 30 */:
                    i12 = i19;
                    int i23 = iArr[i12];
                    List list4 = (List) unsafe.getObject(obj, j10);
                    Class cls4 = z0.f33543a;
                    if (list4 != null) {
                        if (list4.isEmpty()) {
                            break;
                        } else {
                            c2111q.G(i23, list4, false);
                            break;
                        }
                    } else {
                        continue;
                    }
                case AvailableCode.CURRENT_SHOWING_SERVICE_UNAVAILABLE /* 31 */:
                    i12 = i19;
                    z0.H(iArr[i12], (List) unsafe.getObject(obj, j10), c2111q, false);
                    continue;
                case MaterialButton.ICON_GRAVITY_TEXT_TOP /* 32 */:
                    i12 = i19;
                    z0.I(iArr[i12], (List) unsafe.getObject(obj, j10), c2111q, false);
                    continue;
                case BuildConfig.TARGET_SDK_VERSION /* 33 */:
                    i12 = i19;
                    z0.J(iArr[i12], (List) unsafe.getObject(obj, j10), c2111q, false);
                    continue;
                case 34:
                    i12 = i19;
                    z0.K(iArr[i12], (List) unsafe.getObject(obj, j10), c2111q, false);
                    continue;
                case 35:
                    i12 = i19;
                    z0.B(iArr[i12], (List) unsafe.getObject(obj, j10), c2111q, true);
                    break;
                case 36:
                    i12 = i19;
                    z0.E(iArr[i12], (List) unsafe.getObject(obj, j10), c2111q, true);
                    break;
                case 37:
                    i12 = i19;
                    z0.G(iArr[i12], (List) unsafe.getObject(obj, j10), c2111q, true);
                    break;
                case 38:
                    i12 = i19;
                    z0.M(iArr[i12], (List) unsafe.getObject(obj, j10), c2111q, true);
                    break;
                case 39:
                    i12 = i19;
                    z0.F(iArr[i12], (List) unsafe.getObject(obj, j10), c2111q, true);
                    break;
                case 40:
                    i12 = i19;
                    z0.D(iArr[i12], (List) unsafe.getObject(obj, j10), c2111q, true);
                    break;
                case 41:
                    i12 = i19;
                    z0.C(iArr[i12], (List) unsafe.getObject(obj, j10), c2111q, true);
                    break;
                case 42:
                    i12 = i19;
                    z0.A(iArr[i12], (List) unsafe.getObject(obj, j10), c2111q, true);
                    break;
                case 43:
                    i12 = i19;
                    z0.L(iArr[i12], (List) unsafe.getObject(obj, j10), c2111q, true);
                    break;
                case 44:
                    i12 = i19;
                    int i24 = iArr[i12];
                    List list5 = (List) unsafe.getObject(obj, j10);
                    Class cls5 = z0.f33543a;
                    if (list5 != null && !list5.isEmpty()) {
                        c2111q.G(i24, list5, true);
                        break;
                    }
                    break;
                case 45:
                    i12 = i19;
                    z0.H(iArr[i12], (List) unsafe.getObject(obj, j10), c2111q, true);
                    break;
                case 46:
                    i12 = i19;
                    z0.I(iArr[i12], (List) unsafe.getObject(obj, j10), c2111q, true);
                    break;
                case 47:
                    i12 = i19;
                    z0.J(iArr[i12], (List) unsafe.getObject(obj, j10), c2111q, true);
                    break;
                case 48:
                    i12 = i19;
                    z0.K(iArr[i12], (List) unsafe.getObject(obj, j10), c2111q, true);
                    break;
                case 49:
                    i12 = i19;
                    int i25 = iArr[i12];
                    List list6 = (List) unsafe.getObject(obj, j10);
                    y0 q10 = q(i12);
                    Class cls6 = z0.f33543a;
                    if (list6 != null && !list6.isEmpty()) {
                        c2111q.O(i25, list6, q10);
                        break;
                    }
                    break;
                case 50:
                    i12 = i19;
                    Object object = unsafe.getObject(obj, j10);
                    if (object != null) {
                        Object p10 = p(i12);
                        this.n.getClass();
                        c2111q.T(i16, ((C2656g0) p10).f33456a, (C2658h0) object);
                        break;
                    }
                    break;
                case 51:
                    i12 = i19;
                    if (w(i16, i12, obj)) {
                        c2111q.C(i16, ((Double) N0.f33398c.k(j10, obj)).doubleValue());
                        break;
                    }
                    break;
                case 52:
                    i12 = i19;
                    if (w(i16, i12, obj)) {
                        c2111q.L(i16, ((Float) N0.f33398c.k(j10, obj)).floatValue());
                        break;
                    }
                    break;
                case 53:
                    i12 = i19;
                    if (w(i16, i12, obj)) {
                        c2111q.R(i16, H(j10, obj));
                        break;
                    }
                    break;
                case 54:
                    i12 = i19;
                    if (w(i16, i12, obj)) {
                        c2111q.j0(i16, H(j10, obj));
                        break;
                    }
                    break;
                case 55:
                    i12 = i19;
                    if (w(i16, i12, obj)) {
                        c2111q.P(i16, G(j10, obj));
                        break;
                    }
                    break;
                case 56:
                    i12 = i19;
                    if (w(i16, i12, obj)) {
                        c2111q.J(i16, H(j10, obj));
                        break;
                    }
                    break;
                case 57:
                    i12 = i19;
                    if (w(i16, i12, obj)) {
                        c2111q.H(i16, G(j10, obj));
                        break;
                    }
                    break;
                case 58:
                    i12 = i19;
                    if (w(i16, i12, obj)) {
                        c2111q.y(i16, ((Boolean) N0.f33398c.k(j10, obj)).booleanValue());
                        break;
                    }
                    break;
                case 59:
                    i12 = i19;
                    if (w(i16, i12, obj)) {
                        a0(i16, unsafe.getObject(obj, j10), c2111q);
                        break;
                    }
                    break;
                case 60:
                    i12 = i19;
                    if (w(i16, i12, obj)) {
                        c2111q.U(i16, unsafe.getObject(obj, j10), q(i12));
                        break;
                    }
                    break;
                case 61:
                    i12 = i19;
                    if (w(i16, i12, obj)) {
                        c2111q.A(i16, (AbstractC2663k) unsafe.getObject(obj, j10));
                        break;
                    }
                    break;
                case 62:
                    i12 = i19;
                    if (w(i16, i12, obj)) {
                        c2111q.h0(i16, G(j10, obj));
                        break;
                    }
                    break;
                case 63:
                    i12 = i19;
                    if (w(i16, i12, obj)) {
                        c2111q.F(i16, G(j10, obj));
                        break;
                    }
                    break;
                case 64:
                    i12 = i19;
                    if (w(i16, i12, obj)) {
                        c2111q.W(i16, G(j10, obj));
                        break;
                    }
                    break;
                case 65:
                    i12 = i19;
                    if (w(i16, i12, obj)) {
                        c2111q.Y(i16, H(j10, obj));
                        break;
                    }
                    break;
                case 66:
                    i12 = i19;
                    if (w(i16, i12, obj)) {
                        c2111q.a0(i16, G(j10, obj));
                        break;
                    }
                    break;
                case 67:
                    i12 = i19;
                    if (w(i16, i12, obj)) {
                        c2111q.c0(i16, H(j10, obj));
                        break;
                    }
                    break;
                case 68:
                    i12 = i19;
                    if (w(i16, i12, obj)) {
                        c2111q.N(i16, unsafe.getObject(obj, j10), q(i12));
                        break;
                    }
                    break;
                default:
                    i12 = i19;
                    break;
            }
        }
        ((G0) this.m).getClass();
        ((J) obj).unknownFields.g(c2111q);
    }

    @Override // com.google.protobuf.y0
    public final void a(Object obj) {
        if (v(obj)) {
            if (obj instanceof J) {
                J j10 = (J) obj;
                j10.clearMemoizedSerializedSize();
                j10.clearMemoizedHashCode();
                j10.markImmutable();
            }
            int[] iArr = this.f33498a;
            int length = iArr.length;
            for (int i10 = 0; i10 < length; i10 += 3) {
                int Y10 = Y(i10);
                long j11 = 1048575 & Y10;
                int X10 = X(Y10);
                if (X10 != 9) {
                    if (X10 != 60 && X10 != 68) {
                        switch (X10) {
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
                                this.f33509l.a(j11, obj);
                                break;
                            case 50:
                                Unsafe unsafe = f33497p;
                                Object object = unsafe.getObject(obj, j11);
                                if (object != null) {
                                    this.n.getClass();
                                    ((C2658h0) object).f33459a = false;
                                    unsafe.putObject(obj, j11, object);
                                    break;
                                } else {
                                    break;
                                }
                        }
                    } else if (w(iArr[i10], i10, obj)) {
                        q(i10).a(f33497p.getObject(obj, j11));
                    }
                }
                if (u(i10, obj)) {
                    q(i10).a(f33497p.getObject(obj, j11));
                }
            }
            ((G0) this.m).getClass();
            ((J) obj).unknownFields.f33378e = false;
        }
    }

    @Override // com.google.protobuf.y0
    public final boolean b(Object obj) {
        int i10 = 1048575;
        int i11 = 0;
        int i12 = 0;
        loop0: while (true) {
            boolean z5 = true;
            if (i11 >= this.f33506i) {
                return true;
            }
            int i13 = this.f33505h[i11];
            int[] iArr = this.f33498a;
            int i14 = iArr[i13];
            int Y10 = Y(i13);
            int i15 = iArr[i13 + 2];
            int i16 = i15 & 1048575;
            int i17 = 1 << (i15 >>> 20);
            if (i16 != i10) {
                if (i16 != 1048575) {
                    i12 = f33497p.getInt(obj, i16);
                }
                i10 = i16;
            }
            if ((268435456 & Y10) != 0) {
                if (!(i10 == 1048575 ? u(i13, obj) : (i12 & i17) != 0)) {
                    break;
                }
            }
            int X10 = X(Y10);
            if (X10 == 9 || X10 == 17) {
                if (i10 == 1048575) {
                    z5 = u(i13, obj);
                } else if ((i17 & i12) == 0) {
                    z5 = false;
                }
                if (z5) {
                    if (!q(i13).b(N0.f33398c.k(Y10 & 1048575, obj))) {
                        break;
                    }
                } else {
                    continue;
                }
                i11++;
            } else {
                if (X10 != 27) {
                    if (X10 == 60 || X10 == 68) {
                        if (w(i14, i13, obj)) {
                            if (!q(i13).b(N0.f33398c.k(Y10 & 1048575, obj))) {
                                break;
                            }
                        } else {
                            continue;
                        }
                        i11++;
                    } else if (X10 != 49) {
                        if (X10 == 50) {
                            Object k10 = N0.f33398c.k(Y10 & 1048575, obj);
                            this.n.getClass();
                            C2658h0 c2658h0 = (C2658h0) k10;
                            if (!c2658h0.isEmpty() && ((V0) ((C2656g0) p(i13)).f33456a.f1974c).f33413a == W0.f33424i) {
                                y0 y0Var = null;
                                for (Object obj2 : c2658h0.values()) {
                                    if (y0Var == null) {
                                        y0Var = C2685v0.f33528c.a(obj2.getClass());
                                    }
                                    if (!y0Var.b(obj2)) {
                                        break loop0;
                                    }
                                }
                            }
                        } else {
                            continue;
                        }
                        i11++;
                    }
                }
                List list = (List) N0.f33398c.k(Y10 & 1048575, obj);
                if (list.isEmpty()) {
                    continue;
                } else {
                    y0 q5 = q(i13);
                    for (int i18 = 0; i18 < list.size(); i18++) {
                        if (!q5.b(list.get(i18))) {
                            break loop0;
                        }
                    }
                }
                i11++;
            }
        }
        return false;
    }

    @Override // com.google.protobuf.y0
    public final Object c() {
        this.f33508k.getClass();
        return ((J) this.f33502e).newMutableInstance();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.google.protobuf.y0
    public final void d(Object obj, Object obj2) {
        Object obj3;
        l(obj);
        obj2.getClass();
        int i10 = 0;
        while (true) {
            int[] iArr = this.f33498a;
            if (i10 >= iArr.length) {
                z0.x(this.m, obj, obj2);
                return;
            }
            int Y10 = Y(i10);
            long j10 = 1048575 & Y10;
            int i11 = iArr[i10];
            switch (X(Y10)) {
                case 0:
                    if (u(i10, obj2)) {
                        M0 m02 = N0.f33398c;
                        obj3 = obj;
                        m02.o(obj3, j10, m02.g(j10, obj2));
                        S(i10, obj3);
                        break;
                    }
                    obj3 = obj;
                    break;
                case 1:
                    if (u(i10, obj2)) {
                        M0 m03 = N0.f33398c;
                        m03.p(obj, j10, m03.h(j10, obj2));
                        S(i10, obj);
                    }
                    obj3 = obj;
                    break;
                case 2:
                    if (u(i10, obj2)) {
                        N0.o(obj, j10, N0.f33398c.j(j10, obj2));
                        S(i10, obj);
                    }
                    obj3 = obj;
                    break;
                case 3:
                    if (u(i10, obj2)) {
                        N0.o(obj, j10, N0.f33398c.j(j10, obj2));
                        S(i10, obj);
                    }
                    obj3 = obj;
                    break;
                case 4:
                    if (u(i10, obj2)) {
                        N0.n(j10, N0.f33398c.i(j10, obj2), obj);
                        S(i10, obj);
                    }
                    obj3 = obj;
                    break;
                case 5:
                    if (u(i10, obj2)) {
                        N0.o(obj, j10, N0.f33398c.j(j10, obj2));
                        S(i10, obj);
                    }
                    obj3 = obj;
                    break;
                case 6:
                    if (u(i10, obj2)) {
                        N0.n(j10, N0.f33398c.i(j10, obj2), obj);
                        S(i10, obj);
                    }
                    obj3 = obj;
                    break;
                case 7:
                    if (u(i10, obj2)) {
                        M0 m04 = N0.f33398c;
                        m04.m(obj, j10, m04.d(j10, obj2));
                        S(i10, obj);
                    }
                    obj3 = obj;
                    break;
                case 8:
                    if (u(i10, obj2)) {
                        N0.p(j10, obj, N0.f33398c.k(j10, obj2));
                        S(i10, obj);
                    }
                    obj3 = obj;
                    break;
                case 9:
                    z(i10, obj, obj2);
                    obj3 = obj;
                    break;
                case 10:
                    if (u(i10, obj2)) {
                        N0.p(j10, obj, N0.f33398c.k(j10, obj2));
                        S(i10, obj);
                    }
                    obj3 = obj;
                    break;
                case 11:
                    if (u(i10, obj2)) {
                        N0.n(j10, N0.f33398c.i(j10, obj2), obj);
                        S(i10, obj);
                    }
                    obj3 = obj;
                    break;
                case 12:
                    if (u(i10, obj2)) {
                        N0.n(j10, N0.f33398c.i(j10, obj2), obj);
                        S(i10, obj);
                    }
                    obj3 = obj;
                    break;
                case 13:
                    if (u(i10, obj2)) {
                        N0.n(j10, N0.f33398c.i(j10, obj2), obj);
                        S(i10, obj);
                    }
                    obj3 = obj;
                    break;
                case 14:
                    if (u(i10, obj2)) {
                        N0.o(obj, j10, N0.f33398c.j(j10, obj2));
                        S(i10, obj);
                    }
                    obj3 = obj;
                    break;
                case 15:
                    if (u(i10, obj2)) {
                        N0.n(j10, N0.f33398c.i(j10, obj2), obj);
                        S(i10, obj);
                    }
                    obj3 = obj;
                    break;
                case 16:
                    if (u(i10, obj2)) {
                        N0.o(obj, j10, N0.f33398c.j(j10, obj2));
                        S(i10, obj);
                    }
                    obj3 = obj;
                    break;
                case 17:
                    z(i10, obj, obj2);
                    obj3 = obj;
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
                    this.f33509l.b(j10, obj, obj2);
                    obj3 = obj;
                    break;
                case 50:
                    Class cls = z0.f33543a;
                    M0 m05 = N0.f33398c;
                    Object k10 = m05.k(j10, obj);
                    Object k11 = m05.k(j10, obj2);
                    this.n.getClass();
                    N0.p(j10, obj, C2660i0.b(k10, k11));
                    obj3 = obj;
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
                    if (w(i11, i10, obj2)) {
                        N0.p(j10, obj, N0.f33398c.k(j10, obj2));
                        T(i11, i10, obj);
                    }
                    obj3 = obj;
                    break;
                case 60:
                    A(i10, obj, obj2);
                    obj3 = obj;
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (w(i11, i10, obj2)) {
                        N0.p(j10, obj, N0.f33398c.k(j10, obj2));
                        T(i11, i10, obj);
                    }
                    obj3 = obj;
                    break;
                case 68:
                    A(i10, obj, obj2);
                    obj3 = obj;
                    break;
                default:
                    obj3 = obj;
                    break;
            }
            i10 += 3;
            obj = obj3;
        }
    }

    @Override // com.google.protobuf.y0
    public final void e(Object obj, C2111q c2111q) {
        c2111q.getClass();
        if (!this.f33504g) {
            Z(obj, c2111q);
            return;
        }
        int[] iArr = this.f33498a;
        int length = iArr.length;
        for (int i10 = 0; i10 < length; i10 += 3) {
            int Y10 = Y(i10);
            int i11 = iArr[i10];
            switch (X(Y10)) {
                case 0:
                    if (u(i10, obj)) {
                        c2111q.C(i11, N0.f33398c.g(Y10 & 1048575, obj));
                        break;
                    } else {
                        break;
                    }
                case 1:
                    if (u(i10, obj)) {
                        c2111q.L(i11, N0.f33398c.h(Y10 & 1048575, obj));
                        break;
                    } else {
                        break;
                    }
                case 2:
                    if (u(i10, obj)) {
                        c2111q.R(i11, N0.f33398c.j(Y10 & 1048575, obj));
                        break;
                    } else {
                        break;
                    }
                case 3:
                    if (u(i10, obj)) {
                        c2111q.j0(i11, N0.f33398c.j(Y10 & 1048575, obj));
                        break;
                    } else {
                        break;
                    }
                case 4:
                    if (u(i10, obj)) {
                        c2111q.P(i11, N0.f33398c.i(Y10 & 1048575, obj));
                        break;
                    } else {
                        break;
                    }
                case 5:
                    if (u(i10, obj)) {
                        c2111q.J(i11, N0.f33398c.j(Y10 & 1048575, obj));
                        break;
                    } else {
                        break;
                    }
                case 6:
                    if (u(i10, obj)) {
                        c2111q.H(i11, N0.f33398c.i(Y10 & 1048575, obj));
                        break;
                    } else {
                        break;
                    }
                case 7:
                    if (u(i10, obj)) {
                        c2111q.y(i11, N0.f33398c.d(Y10 & 1048575, obj));
                        break;
                    } else {
                        break;
                    }
                case 8:
                    if (u(i10, obj)) {
                        a0(i11, N0.f33398c.k(Y10 & 1048575, obj), c2111q);
                        break;
                    } else {
                        break;
                    }
                case 9:
                    if (u(i10, obj)) {
                        c2111q.U(i11, N0.f33398c.k(Y10 & 1048575, obj), q(i10));
                        break;
                    } else {
                        break;
                    }
                case 10:
                    if (u(i10, obj)) {
                        c2111q.A(i11, (AbstractC2663k) N0.f33398c.k(Y10 & 1048575, obj));
                        break;
                    } else {
                        break;
                    }
                case 11:
                    if (u(i10, obj)) {
                        c2111q.h0(i11, N0.f33398c.i(Y10 & 1048575, obj));
                        break;
                    } else {
                        break;
                    }
                case 12:
                    if (u(i10, obj)) {
                        c2111q.F(i11, N0.f33398c.i(Y10 & 1048575, obj));
                        break;
                    } else {
                        break;
                    }
                case 13:
                    if (u(i10, obj)) {
                        c2111q.W(i11, N0.f33398c.i(Y10 & 1048575, obj));
                        break;
                    } else {
                        break;
                    }
                case 14:
                    if (u(i10, obj)) {
                        c2111q.Y(i11, N0.f33398c.j(Y10 & 1048575, obj));
                        break;
                    } else {
                        break;
                    }
                case 15:
                    if (u(i10, obj)) {
                        c2111q.a0(i11, N0.f33398c.i(Y10 & 1048575, obj));
                        break;
                    } else {
                        break;
                    }
                case 16:
                    if (u(i10, obj)) {
                        c2111q.c0(i11, N0.f33398c.j(Y10 & 1048575, obj));
                        break;
                    } else {
                        break;
                    }
                case 17:
                    if (u(i10, obj)) {
                        c2111q.N(i11, N0.f33398c.k(Y10 & 1048575, obj), q(i10));
                        break;
                    } else {
                        break;
                    }
                case 18:
                    z0.B(iArr[i10], (List) N0.f33398c.k(Y10 & 1048575, obj), c2111q, false);
                    break;
                case 19:
                    z0.E(iArr[i10], (List) N0.f33398c.k(Y10 & 1048575, obj), c2111q, false);
                    break;
                case 20:
                    z0.G(iArr[i10], (List) N0.f33398c.k(Y10 & 1048575, obj), c2111q, false);
                    break;
                case 21:
                    z0.M(iArr[i10], (List) N0.f33398c.k(Y10 & 1048575, obj), c2111q, false);
                    break;
                case 22:
                    z0.F(iArr[i10], (List) N0.f33398c.k(Y10 & 1048575, obj), c2111q, false);
                    break;
                case 23:
                    z0.D(iArr[i10], (List) N0.f33398c.k(Y10 & 1048575, obj), c2111q, false);
                    break;
                case BuildConfig.MIN_SDK_VERSION /* 24 */:
                    z0.C(iArr[i10], (List) N0.f33398c.k(Y10 & 1048575, obj), c2111q, false);
                    break;
                case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                    z0.A(iArr[i10], (List) N0.f33398c.k(Y10 & 1048575, obj), c2111q, false);
                    break;
                case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                    int i12 = iArr[i10];
                    List list = (List) N0.f33398c.k(Y10 & 1048575, obj);
                    Class cls = z0.f33543a;
                    if (list != null && !list.isEmpty()) {
                        c2111q.g0(i12, list);
                        break;
                    }
                    break;
                case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                    int i13 = iArr[i10];
                    List list2 = (List) N0.f33398c.k(Y10 & 1048575, obj);
                    y0 q5 = q(i10);
                    Class cls2 = z0.f33543a;
                    if (list2 != null && !list2.isEmpty()) {
                        c2111q.V(i13, list2, q5);
                        break;
                    }
                    break;
                case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                    int i14 = iArr[i10];
                    List list3 = (List) N0.f33398c.k(Y10 & 1048575, obj);
                    Class cls3 = z0.f33543a;
                    if (list3 != null && !list3.isEmpty()) {
                        c2111q.B(i14, list3);
                        break;
                    }
                    break;
                case AvailableCode.HMS_IS_SPOOF /* 29 */:
                    z0.L(iArr[i10], (List) N0.f33398c.k(Y10 & 1048575, obj), c2111q, false);
                    break;
                case AvailableCode.USER_ALREADY_KNOWS_SERVICE_UNAVAILABLE /* 30 */:
                    int i15 = iArr[i10];
                    List list4 = (List) N0.f33398c.k(Y10 & 1048575, obj);
                    Class cls4 = z0.f33543a;
                    if (list4 != null && !list4.isEmpty()) {
                        c2111q.G(i15, list4, false);
                        break;
                    }
                    break;
                case AvailableCode.CURRENT_SHOWING_SERVICE_UNAVAILABLE /* 31 */:
                    z0.H(iArr[i10], (List) N0.f33398c.k(Y10 & 1048575, obj), c2111q, false);
                    break;
                case MaterialButton.ICON_GRAVITY_TEXT_TOP /* 32 */:
                    z0.I(iArr[i10], (List) N0.f33398c.k(Y10 & 1048575, obj), c2111q, false);
                    break;
                case BuildConfig.TARGET_SDK_VERSION /* 33 */:
                    z0.J(iArr[i10], (List) N0.f33398c.k(Y10 & 1048575, obj), c2111q, false);
                    break;
                case 34:
                    z0.K(iArr[i10], (List) N0.f33398c.k(Y10 & 1048575, obj), c2111q, false);
                    break;
                case 35:
                    z0.B(iArr[i10], (List) N0.f33398c.k(Y10 & 1048575, obj), c2111q, true);
                    break;
                case 36:
                    z0.E(iArr[i10], (List) N0.f33398c.k(Y10 & 1048575, obj), c2111q, true);
                    break;
                case 37:
                    z0.G(iArr[i10], (List) N0.f33398c.k(Y10 & 1048575, obj), c2111q, true);
                    break;
                case 38:
                    z0.M(iArr[i10], (List) N0.f33398c.k(Y10 & 1048575, obj), c2111q, true);
                    break;
                case 39:
                    z0.F(iArr[i10], (List) N0.f33398c.k(Y10 & 1048575, obj), c2111q, true);
                    break;
                case 40:
                    z0.D(iArr[i10], (List) N0.f33398c.k(Y10 & 1048575, obj), c2111q, true);
                    break;
                case 41:
                    z0.C(iArr[i10], (List) N0.f33398c.k(Y10 & 1048575, obj), c2111q, true);
                    break;
                case 42:
                    z0.A(iArr[i10], (List) N0.f33398c.k(Y10 & 1048575, obj), c2111q, true);
                    break;
                case 43:
                    z0.L(iArr[i10], (List) N0.f33398c.k(Y10 & 1048575, obj), c2111q, true);
                    break;
                case 44:
                    int i16 = iArr[i10];
                    List list5 = (List) N0.f33398c.k(Y10 & 1048575, obj);
                    Class cls5 = z0.f33543a;
                    if (list5 != null && !list5.isEmpty()) {
                        c2111q.G(i16, list5, true);
                        break;
                    }
                    break;
                case 45:
                    z0.H(iArr[i10], (List) N0.f33398c.k(Y10 & 1048575, obj), c2111q, true);
                    break;
                case 46:
                    z0.I(iArr[i10], (List) N0.f33398c.k(Y10 & 1048575, obj), c2111q, true);
                    break;
                case 47:
                    z0.J(iArr[i10], (List) N0.f33398c.k(Y10 & 1048575, obj), c2111q, true);
                    break;
                case 48:
                    z0.K(iArr[i10], (List) N0.f33398c.k(Y10 & 1048575, obj), c2111q, true);
                    break;
                case 49:
                    int i17 = iArr[i10];
                    List list6 = (List) N0.f33398c.k(Y10 & 1048575, obj);
                    y0 q10 = q(i10);
                    Class cls6 = z0.f33543a;
                    if (list6 != null && !list6.isEmpty()) {
                        c2111q.O(i17, list6, q10);
                        break;
                    }
                    break;
                case 50:
                    Object k10 = N0.f33398c.k(Y10 & 1048575, obj);
                    if (k10 != null) {
                        Object p10 = p(i10);
                        this.n.getClass();
                        c2111q.T(i11, ((C2656g0) p10).f33456a, (C2658h0) k10);
                        break;
                    } else {
                        break;
                    }
                case 51:
                    if (w(i11, i10, obj)) {
                        c2111q.C(i11, ((Double) N0.f33398c.k(Y10 & 1048575, obj)).doubleValue());
                        break;
                    } else {
                        break;
                    }
                case 52:
                    if (w(i11, i10, obj)) {
                        c2111q.L(i11, ((Float) N0.f33398c.k(Y10 & 1048575, obj)).floatValue());
                        break;
                    } else {
                        break;
                    }
                case 53:
                    if (w(i11, i10, obj)) {
                        c2111q.R(i11, H(Y10 & 1048575, obj));
                        break;
                    } else {
                        break;
                    }
                case 54:
                    if (w(i11, i10, obj)) {
                        c2111q.j0(i11, H(Y10 & 1048575, obj));
                        break;
                    } else {
                        break;
                    }
                case 55:
                    if (w(i11, i10, obj)) {
                        c2111q.P(i11, G(Y10 & 1048575, obj));
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (w(i11, i10, obj)) {
                        c2111q.J(i11, H(Y10 & 1048575, obj));
                        break;
                    } else {
                        break;
                    }
                case 57:
                    if (w(i11, i10, obj)) {
                        c2111q.H(i11, G(Y10 & 1048575, obj));
                        break;
                    } else {
                        break;
                    }
                case 58:
                    if (w(i11, i10, obj)) {
                        c2111q.y(i11, ((Boolean) N0.f33398c.k(Y10 & 1048575, obj)).booleanValue());
                        break;
                    } else {
                        break;
                    }
                case 59:
                    if (w(i11, i10, obj)) {
                        a0(i11, N0.f33398c.k(Y10 & 1048575, obj), c2111q);
                        break;
                    } else {
                        break;
                    }
                case 60:
                    if (w(i11, i10, obj)) {
                        c2111q.U(i11, N0.f33398c.k(Y10 & 1048575, obj), q(i10));
                        break;
                    } else {
                        break;
                    }
                case 61:
                    if (w(i11, i10, obj)) {
                        c2111q.A(i11, (AbstractC2663k) N0.f33398c.k(Y10 & 1048575, obj));
                        break;
                    } else {
                        break;
                    }
                case 62:
                    if (w(i11, i10, obj)) {
                        c2111q.h0(i11, G(Y10 & 1048575, obj));
                        break;
                    } else {
                        break;
                    }
                case 63:
                    if (w(i11, i10, obj)) {
                        c2111q.F(i11, G(Y10 & 1048575, obj));
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (w(i11, i10, obj)) {
                        c2111q.W(i11, G(Y10 & 1048575, obj));
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (w(i11, i10, obj)) {
                        c2111q.Y(i11, H(Y10 & 1048575, obj));
                        break;
                    } else {
                        break;
                    }
                case 66:
                    if (w(i11, i10, obj)) {
                        c2111q.a0(i11, G(Y10 & 1048575, obj));
                        break;
                    } else {
                        break;
                    }
                case 67:
                    if (w(i11, i10, obj)) {
                        c2111q.c0(i11, H(Y10 & 1048575, obj));
                        break;
                    } else {
                        break;
                    }
                case 68:
                    if (w(i11, i10, obj)) {
                        c2111q.N(i11, N0.f33398c.k(Y10 & 1048575, obj), q(i10));
                        break;
                    } else {
                        break;
                    }
            }
        }
        ((G0) this.m).getClass();
        ((J) obj).unknownFields.g(c2111q);
    }

    @Override // com.google.protobuf.y0
    public final void f(Object obj, byte[] bArr, int i10, int i11, com.google.android.gms.internal.auth.P p10) {
        if (this.f33504g) {
            L(obj, bArr, i10, i11, p10);
        } else {
            K(obj, bArr, i10, i11, 0, p10);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x0089, code lost:
    
        r4 = (com.google.protobuf.F0) r4;
        r0 = (com.google.protobuf.J) r6;
     */
    /* JADX WARN: Removed duplicated region for block: B:46:0x077b A[LOOP:2: B:45:0x0779->B:46:0x077b, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x078c  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0746 A[Catch: all -> 0x00f8, TryCatch #8 {all -> 0x00f8, blocks: (B:53:0x00e3, B:57:0x0741, B:59:0x0746, B:60:0x074b, B:72:0x00ff, B:73:0x0117, B:74:0x012f, B:75:0x0148, B:76:0x0161, B:78:0x0171, B:81:0x0178, B:82:0x0181, B:83:0x018f, B:84:0x01a7, B:85:0x01b6, B:86:0x01cc, B:87:0x01d4, B:88:0x01ec, B:89:0x0206, B:90:0x0220, B:91:0x0239, B:92:0x0252, B:93:0x026b, B:94:0x0285, B:97:0x02a0, B:119:0x02e6, B:124:0x02f2, B:125:0x0301, B:126:0x0310, B:181:0x0459, B:184:0x0461, B:187:0x0475, B:200:0x0498, B:203:0x049d, B:204:0x04b0, B:205:0x04c3, B:206:0x04d6, B:207:0x04e9, B:208:0x04fc, B:209:0x050f, B:210:0x0522, B:211:0x0535, B:212:0x0550, B:213:0x056c, B:214:0x0588, B:215:0x05a5, B:216:0x05c2, B:218:0x05d9, B:221:0x05e0, B:222:0x05e6, B:223:0x05f2, B:224:0x060e, B:225:0x0625, B:226:0x0641, B:227:0x0650, B:228:0x066e, B:229:0x068b, B:230:0x06a8, B:231:0x06c4, B:232:0x06e0, B:233:0x06fb, B:234:0x0719, B:239:0x0737), top: B:52:0x00e3 }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0751 A[SYNTHETIC] */
    @Override // com.google.protobuf.y0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void g(java.lang.Object r19, com.google.protobuf.C2673p r20, com.google.protobuf.C2688x r21) {
        /*
            Method dump skipped, instructions count: 2090
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.C2674p0.g(java.lang.Object, com.google.protobuf.p, com.google.protobuf.x):void");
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
    @Override // com.google.protobuf.y0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int h(com.google.protobuf.J r12) {
        /*
            Method dump skipped, instructions count: 796
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.C2674p0.h(com.google.protobuf.J):int");
    }

    @Override // com.google.protobuf.y0
    public final int i(J j10) {
        return this.f33504g ? t(j10) : s(j10);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0074, code lost:
    
        if (com.google.protobuf.z0.y(r5.k(r7, r12), r5.k(r7, r13)) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x008a, code lost:
    
        if (r5.j(r7, r12) == r5.j(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x009e, code lost:
    
        if (r5.i(r7, r12) == r5.i(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00b4, code lost:
    
        if (r5.j(r7, r12) == r5.j(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00c8, code lost:
    
        if (r5.i(r7, r12) == r5.i(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00dc, code lost:
    
        if (r5.i(r7, r12) == r5.i(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00f0, code lost:
    
        if (r5.i(r7, r12) == r5.i(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0108, code lost:
    
        if (com.google.protobuf.z0.y(r5.k(r7, r12), r5.k(r7, r13)) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0120, code lost:
    
        if (com.google.protobuf.z0.y(r5.k(r7, r12), r5.k(r7, r13)) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0138, code lost:
    
        if (com.google.protobuf.z0.y(r5.k(r7, r12), r5.k(r7, r13)) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x014c, code lost:
    
        if (r5.d(r7, r12) == r5.d(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0160, code lost:
    
        if (r5.i(r7, r12) == r5.i(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0176, code lost:
    
        if (r5.j(r7, r12) == r5.j(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x018a, code lost:
    
        if (r5.i(r7, r12) == r5.i(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x019f, code lost:
    
        if (r5.j(r7, r12) == r5.j(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x01b4, code lost:
    
        if (r5.j(r7, r12) == r5.j(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x01cf, code lost:
    
        if (java.lang.Float.floatToIntBits(r5.h(r7, r12)) == java.lang.Float.floatToIntBits(r5.h(r7, r13))) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x01ec, code lost:
    
        if (java.lang.Double.doubleToLongBits(r5.g(r7, r12)) == java.lang.Double.doubleToLongBits(r5.g(r7, r13))) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0039, code lost:
    
        if (com.google.protobuf.z0.y(r9.k(r7, r12), r9.k(r7, r13)) != false) goto L105;
     */
    @Override // com.google.protobuf.y0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean j(com.google.protobuf.J r12, com.google.protobuf.J r13) {
        /*
            Method dump skipped, instructions count: 666
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.C2674p0.j(com.google.protobuf.J, com.google.protobuf.J):boolean");
    }

    public final boolean k(J j10, J j11, int i10) {
        return u(i10, j10) == u(i10, j11);
    }

    public final Object n(Object obj, int i10, Object obj2, E0 e02, Object obj3) {
        P o3;
        int i11 = this.f33498a[i10];
        Object k10 = N0.f33398c.k(Y(i10) & 1048575, obj);
        if (k10 == null || (o3 = o(i10)) == null) {
            return obj2;
        }
        this.n.getClass();
        Bd.o oVar = ((C2656g0) p(i10)).f33456a;
        Iterator it = ((C2658h0) k10).entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (!o3.isInRange(((Integer) entry.getValue()).intValue())) {
                if (obj2 == null) {
                    obj2 = e02.a(obj3);
                }
                V2.r rVar = new V2.r(C2656g0.a(oVar, entry.getKey(), entry.getValue()));
                C2675q l10 = rVar.l();
                try {
                    Object key = entry.getKey();
                    Object value = entry.getValue();
                    A.e(l10, (V0) oVar.f1973b, 1, key);
                    A.e(l10, (V0) oVar.f1974c, 2, value);
                    C2659i j10 = rVar.j();
                    ((G0) e02).getClass();
                    ((F0) obj2).f(B0.W(i11, 2), j10);
                    it.remove();
                } catch (IOException e10) {
                    throw new RuntimeException(e10);
                }
            }
        }
        return obj2;
    }

    public final P o(int i10) {
        return (P) this.f33499b[Rh.C.c(i10, 3, 2, 1)];
    }

    public final Object p(int i10) {
        return this.f33499b[(i10 / 3) * 2];
    }

    public final y0 q(int i10) {
        int i11 = (i10 / 3) * 2;
        Object[] objArr = this.f33499b;
        y0 y0Var = (y0) objArr[i11];
        if (y0Var != null) {
            return y0Var;
        }
        y0 a2 = C2685v0.f33528c.a((Class) objArr[i11 + 1]);
        objArr[i11] = a2;
        return a2;
    }

    public final int s(J j10) {
        int i10;
        int g02;
        int e02;
        int i11;
        Unsafe unsafe = f33497p;
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        int i15 = 1048575;
        while (true) {
            int[] iArr = this.f33498a;
            if (i12 >= iArr.length) {
                ((G0) this.m).getClass();
                return j10.unknownFields.c() + i13;
            }
            int Y10 = Y(i12);
            int i16 = iArr[i12];
            int X10 = X(Y10);
            if (X10 <= 17) {
                int i17 = iArr[i12 + 2];
                int i18 = i17 & 1048575;
                i10 = 1 << (i17 >>> 20);
                if (i18 != i15) {
                    i14 = unsafe.getInt(j10, i18);
                    i15 = i18;
                }
            } else {
                i10 = 0;
            }
            long j11 = Y10 & 1048575;
            switch (X10) {
                case 0:
                    if ((i10 & i14) != 0) {
                        g02 = AbstractC2680t.g0(i16);
                        i13 += g02;
                        break;
                    } else {
                        break;
                    }
                case 1:
                    if ((i10 & i14) != 0) {
                        g02 = AbstractC2680t.l0(i16);
                        i13 += g02;
                        break;
                    } else {
                        break;
                    }
                case 2:
                    if ((i10 & i14) != 0) {
                        g02 = AbstractC2680t.p0(i16, unsafe.getLong(j10, j11));
                        i13 += g02;
                        break;
                    } else {
                        break;
                    }
                case 3:
                    if ((i10 & i14) != 0) {
                        g02 = AbstractC2680t.G0(i16, unsafe.getLong(j10, j11));
                        i13 += g02;
                        break;
                    } else {
                        break;
                    }
                case 4:
                    if ((i10 & i14) != 0) {
                        g02 = AbstractC2680t.n0(i16, unsafe.getInt(j10, j11));
                        i13 += g02;
                        break;
                    } else {
                        break;
                    }
                case 5:
                    if ((i10 & i14) != 0) {
                        g02 = AbstractC2680t.k0(i16);
                        i13 += g02;
                        break;
                    } else {
                        break;
                    }
                case 6:
                    if ((i10 & i14) != 0) {
                        g02 = AbstractC2680t.j0(i16);
                        i13 += g02;
                        break;
                    } else {
                        break;
                    }
                case 7:
                    if ((i10 & i14) != 0) {
                        g02 = AbstractC2680t.d0(i16);
                        i13 += g02;
                        break;
                    } else {
                        break;
                    }
                case 8:
                    if ((i10 & i14) != 0) {
                        Object object = unsafe.getObject(j10, j11);
                        e02 = object instanceof AbstractC2663k ? AbstractC2680t.e0(i16, (AbstractC2663k) object) : AbstractC2680t.B0(i16, (String) object);
                        i13 = e02 + i13;
                        break;
                    } else {
                        break;
                    }
                case 9:
                    if ((i10 & i14) != 0) {
                        Object object2 = unsafe.getObject(j10, j11);
                        y0 q5 = q(i12);
                        Class cls = z0.f33543a;
                        g02 = AbstractC2680t.s0(i16, (InterfaceC2668m0) object2, q5);
                        i13 += g02;
                        break;
                    } else {
                        break;
                    }
                case 10:
                    if ((i10 & i14) != 0) {
                        g02 = AbstractC2680t.e0(i16, (AbstractC2663k) unsafe.getObject(j10, j11));
                        i13 += g02;
                        break;
                    } else {
                        break;
                    }
                case 11:
                    if ((i10 & i14) != 0) {
                        g02 = AbstractC2680t.E0(i16, unsafe.getInt(j10, j11));
                        i13 += g02;
                        break;
                    } else {
                        break;
                    }
                case 12:
                    if ((i10 & i14) != 0) {
                        g02 = AbstractC2680t.h0(i16, unsafe.getInt(j10, j11));
                        i13 += g02;
                        break;
                    } else {
                        break;
                    }
                case 13:
                    if ((i10 & i14) != 0) {
                        g02 = AbstractC2680t.v0(i16);
                        i13 += g02;
                        break;
                    } else {
                        break;
                    }
                case 14:
                    if ((i10 & i14) != 0) {
                        g02 = AbstractC2680t.w0(i16);
                        i13 += g02;
                        break;
                    } else {
                        break;
                    }
                case 15:
                    if ((i10 & i14) != 0) {
                        g02 = AbstractC2680t.x0(i16, unsafe.getInt(j10, j11));
                        i13 += g02;
                        break;
                    } else {
                        break;
                    }
                case 16:
                    if ((i10 & i14) != 0) {
                        g02 = AbstractC2680t.z0(i16, unsafe.getLong(j10, j11));
                        i13 += g02;
                        break;
                    } else {
                        break;
                    }
                case 17:
                    if ((i10 & i14) != 0) {
                        g02 = AbstractC2680t.m0(i16, (InterfaceC2668m0) unsafe.getObject(j10, j11), q(i12));
                        i13 += g02;
                        break;
                    } else {
                        break;
                    }
                case 18:
                    g02 = z0.f(i16, (List) unsafe.getObject(j10, j11));
                    i13 += g02;
                    break;
                case 19:
                    g02 = z0.d(i16, (List) unsafe.getObject(j10, j11));
                    i13 += g02;
                    break;
                case 20:
                    g02 = z0.j(i16, (List) unsafe.getObject(j10, j11));
                    i13 += g02;
                    break;
                case 21:
                    g02 = z0.t(i16, (List) unsafe.getObject(j10, j11));
                    i13 += g02;
                    break;
                case 22:
                    g02 = z0.h(i16, (List) unsafe.getObject(j10, j11));
                    i13 += g02;
                    break;
                case 23:
                    g02 = z0.f(i16, (List) unsafe.getObject(j10, j11));
                    i13 += g02;
                    break;
                case BuildConfig.MIN_SDK_VERSION /* 24 */:
                    g02 = z0.d(i16, (List) unsafe.getObject(j10, j11));
                    i13 += g02;
                    break;
                case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                    List list = (List) unsafe.getObject(j10, j11);
                    Class cls2 = z0.f33543a;
                    int size = list.size();
                    i13 += size == 0 ? 0 : AbstractC2680t.d0(i16) * size;
                    break;
                case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                    g02 = z0.q(i16, (List) unsafe.getObject(j10, j11));
                    i13 += g02;
                    break;
                case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                    g02 = z0.l(i16, (List) unsafe.getObject(j10, j11), q(i12));
                    i13 += g02;
                    break;
                case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                    g02 = z0.a(i16, (List) unsafe.getObject(j10, j11));
                    i13 += g02;
                    break;
                case AvailableCode.HMS_IS_SPOOF /* 29 */:
                    g02 = z0.r(i16, (List) unsafe.getObject(j10, j11));
                    i13 += g02;
                    break;
                case AvailableCode.USER_ALREADY_KNOWS_SERVICE_UNAVAILABLE /* 30 */:
                    g02 = z0.b(i16, (List) unsafe.getObject(j10, j11));
                    i13 += g02;
                    break;
                case AvailableCode.CURRENT_SHOWING_SERVICE_UNAVAILABLE /* 31 */:
                    g02 = z0.d(i16, (List) unsafe.getObject(j10, j11));
                    i13 += g02;
                    break;
                case MaterialButton.ICON_GRAVITY_TEXT_TOP /* 32 */:
                    g02 = z0.f(i16, (List) unsafe.getObject(j10, j11));
                    i13 += g02;
                    break;
                case BuildConfig.TARGET_SDK_VERSION /* 33 */:
                    g02 = z0.m(i16, (List) unsafe.getObject(j10, j11));
                    i13 += g02;
                    break;
                case 34:
                    g02 = z0.o(i16, (List) unsafe.getObject(j10, j11));
                    i13 += g02;
                    break;
                case 35:
                    int g8 = z0.g((List) unsafe.getObject(j10, j11));
                    if (g8 > 0) {
                        i13 = AbstractC1704b.w(g8, AbstractC2680t.D0(i16), g8, i13);
                        break;
                    } else {
                        break;
                    }
                case 36:
                    int e10 = z0.e((List) unsafe.getObject(j10, j11));
                    if (e10 > 0) {
                        i13 = AbstractC1704b.w(e10, AbstractC2680t.D0(i16), e10, i13);
                        break;
                    } else {
                        break;
                    }
                case 37:
                    int k10 = z0.k((List) unsafe.getObject(j10, j11));
                    if (k10 > 0) {
                        i13 = AbstractC1704b.w(k10, AbstractC2680t.D0(i16), k10, i13);
                        break;
                    } else {
                        break;
                    }
                case 38:
                    int u = z0.u((List) unsafe.getObject(j10, j11));
                    if (u > 0) {
                        i13 = AbstractC1704b.w(u, AbstractC2680t.D0(i16), u, i13);
                        break;
                    } else {
                        break;
                    }
                case 39:
                    int i19 = z0.i((List) unsafe.getObject(j10, j11));
                    if (i19 > 0) {
                        i13 = AbstractC1704b.w(i19, AbstractC2680t.D0(i16), i19, i13);
                        break;
                    } else {
                        break;
                    }
                case 40:
                    int g9 = z0.g((List) unsafe.getObject(j10, j11));
                    if (g9 > 0) {
                        i13 = AbstractC1704b.w(g9, AbstractC2680t.D0(i16), g9, i13);
                        break;
                    } else {
                        break;
                    }
                case 41:
                    int e11 = z0.e((List) unsafe.getObject(j10, j11));
                    if (e11 > 0) {
                        i13 = AbstractC1704b.w(e11, AbstractC2680t.D0(i16), e11, i13);
                        break;
                    } else {
                        break;
                    }
                case 42:
                    List list2 = (List) unsafe.getObject(j10, j11);
                    Class cls3 = z0.f33543a;
                    int size2 = list2.size();
                    if (size2 > 0) {
                        i13 = AbstractC1704b.w(size2, AbstractC2680t.D0(i16), size2, i13);
                        break;
                    } else {
                        break;
                    }
                case 43:
                    int s6 = z0.s((List) unsafe.getObject(j10, j11));
                    if (s6 > 0) {
                        i13 = AbstractC1704b.w(s6, AbstractC2680t.D0(i16), s6, i13);
                        break;
                    } else {
                        break;
                    }
                case 44:
                    int c2 = z0.c((List) unsafe.getObject(j10, j11));
                    if (c2 > 0) {
                        i13 = AbstractC1704b.w(c2, AbstractC2680t.D0(i16), c2, i13);
                        break;
                    } else {
                        break;
                    }
                case 45:
                    int e12 = z0.e((List) unsafe.getObject(j10, j11));
                    if (e12 > 0) {
                        i13 = AbstractC1704b.w(e12, AbstractC2680t.D0(i16), e12, i13);
                        break;
                    } else {
                        break;
                    }
                case 46:
                    int g10 = z0.g((List) unsafe.getObject(j10, j11));
                    if (g10 > 0) {
                        i13 = AbstractC1704b.w(g10, AbstractC2680t.D0(i16), g10, i13);
                        break;
                    } else {
                        break;
                    }
                case 47:
                    int n = z0.n((List) unsafe.getObject(j10, j11));
                    if (n > 0) {
                        i13 = AbstractC1704b.w(n, AbstractC2680t.D0(i16), n, i13);
                        break;
                    } else {
                        break;
                    }
                case 48:
                    int p10 = z0.p((List) unsafe.getObject(j10, j11));
                    if (p10 > 0) {
                        i13 = AbstractC1704b.w(p10, AbstractC2680t.D0(i16), p10, i13);
                        break;
                    } else {
                        break;
                    }
                case 49:
                    List list3 = (List) unsafe.getObject(j10, j11);
                    y0 q10 = q(i12);
                    Class cls4 = z0.f33543a;
                    int size3 = list3.size();
                    if (size3 == 0) {
                        i11 = 0;
                    } else {
                        i11 = 0;
                        for (int i20 = 0; i20 < size3; i20++) {
                            i11 += AbstractC2680t.m0(i16, (InterfaceC2668m0) list3.get(i20), q10);
                        }
                    }
                    i13 += i11;
                    break;
                case 50:
                    Object object3 = unsafe.getObject(j10, j11);
                    Object p11 = p(i12);
                    this.n.getClass();
                    g02 = C2660i0.a(i16, object3, p11);
                    i13 += g02;
                    break;
                case 51:
                    if (w(i16, i12, j10)) {
                        g02 = AbstractC2680t.g0(i16);
                        i13 += g02;
                        break;
                    } else {
                        break;
                    }
                case 52:
                    if (w(i16, i12, j10)) {
                        g02 = AbstractC2680t.l0(i16);
                        i13 += g02;
                        break;
                    } else {
                        break;
                    }
                case 53:
                    if (w(i16, i12, j10)) {
                        g02 = AbstractC2680t.p0(i16, H(j11, j10));
                        i13 += g02;
                        break;
                    } else {
                        break;
                    }
                case 54:
                    if (w(i16, i12, j10)) {
                        g02 = AbstractC2680t.G0(i16, H(j11, j10));
                        i13 += g02;
                        break;
                    } else {
                        break;
                    }
                case 55:
                    if (w(i16, i12, j10)) {
                        g02 = AbstractC2680t.n0(i16, G(j11, j10));
                        i13 += g02;
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (w(i16, i12, j10)) {
                        g02 = AbstractC2680t.k0(i16);
                        i13 += g02;
                        break;
                    } else {
                        break;
                    }
                case 57:
                    if (w(i16, i12, j10)) {
                        g02 = AbstractC2680t.j0(i16);
                        i13 += g02;
                        break;
                    } else {
                        break;
                    }
                case 58:
                    if (w(i16, i12, j10)) {
                        g02 = AbstractC2680t.d0(i16);
                        i13 += g02;
                        break;
                    } else {
                        break;
                    }
                case 59:
                    if (w(i16, i12, j10)) {
                        Object object4 = unsafe.getObject(j10, j11);
                        e02 = object4 instanceof AbstractC2663k ? AbstractC2680t.e0(i16, (AbstractC2663k) object4) : AbstractC2680t.B0(i16, (String) object4);
                        i13 = e02 + i13;
                        break;
                    } else {
                        break;
                    }
                case 60:
                    if (w(i16, i12, j10)) {
                        Object object5 = unsafe.getObject(j10, j11);
                        y0 q11 = q(i12);
                        Class cls5 = z0.f33543a;
                        g02 = AbstractC2680t.s0(i16, (InterfaceC2668m0) object5, q11);
                        i13 += g02;
                        break;
                    } else {
                        break;
                    }
                case 61:
                    if (w(i16, i12, j10)) {
                        g02 = AbstractC2680t.e0(i16, (AbstractC2663k) unsafe.getObject(j10, j11));
                        i13 += g02;
                        break;
                    } else {
                        break;
                    }
                case 62:
                    if (w(i16, i12, j10)) {
                        g02 = AbstractC2680t.E0(i16, G(j11, j10));
                        i13 += g02;
                        break;
                    } else {
                        break;
                    }
                case 63:
                    if (w(i16, i12, j10)) {
                        g02 = AbstractC2680t.h0(i16, G(j11, j10));
                        i13 += g02;
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (w(i16, i12, j10)) {
                        g02 = AbstractC2680t.v0(i16);
                        i13 += g02;
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (w(i16, i12, j10)) {
                        g02 = AbstractC2680t.w0(i16);
                        i13 += g02;
                        break;
                    } else {
                        break;
                    }
                case 66:
                    if (w(i16, i12, j10)) {
                        g02 = AbstractC2680t.x0(i16, G(j11, j10));
                        i13 += g02;
                        break;
                    } else {
                        break;
                    }
                case 67:
                    if (w(i16, i12, j10)) {
                        g02 = AbstractC2680t.z0(i16, H(j11, j10));
                        i13 += g02;
                        break;
                    } else {
                        break;
                    }
                case 68:
                    if (w(i16, i12, j10)) {
                        g02 = AbstractC2680t.m0(i16, (InterfaceC2668m0) unsafe.getObject(j10, j11), q(i12));
                        i13 += g02;
                        break;
                    } else {
                        break;
                    }
            }
            i12 += 3;
        }
    }

    public final int t(J j10) {
        int g02;
        int e02;
        int i10;
        Unsafe unsafe = f33497p;
        int i11 = 0;
        int i12 = 0;
        while (true) {
            int[] iArr = this.f33498a;
            if (i11 >= iArr.length) {
                ((G0) this.m).getClass();
                return j10.unknownFields.c() + i12;
            }
            int Y10 = Y(i11);
            int X10 = X(Y10);
            int i13 = iArr[i11];
            long j11 = Y10 & 1048575;
            if (X10 >= B.f33358b.a() && X10 <= B.f33359c.a()) {
                int i14 = iArr[i11 + 2];
            }
            switch (X10) {
                case 0:
                    if (u(i11, j10)) {
                        g02 = AbstractC2680t.g0(i13);
                        i12 += g02;
                        break;
                    } else {
                        break;
                    }
                case 1:
                    if (u(i11, j10)) {
                        g02 = AbstractC2680t.l0(i13);
                        i12 += g02;
                        break;
                    } else {
                        break;
                    }
                case 2:
                    if (u(i11, j10)) {
                        g02 = AbstractC2680t.p0(i13, N0.f33398c.j(j11, j10));
                        i12 += g02;
                        break;
                    } else {
                        break;
                    }
                case 3:
                    if (u(i11, j10)) {
                        g02 = AbstractC2680t.G0(i13, N0.f33398c.j(j11, j10));
                        i12 += g02;
                        break;
                    } else {
                        break;
                    }
                case 4:
                    if (u(i11, j10)) {
                        g02 = AbstractC2680t.n0(i13, N0.f33398c.i(j11, j10));
                        i12 += g02;
                        break;
                    } else {
                        break;
                    }
                case 5:
                    if (u(i11, j10)) {
                        g02 = AbstractC2680t.k0(i13);
                        i12 += g02;
                        break;
                    } else {
                        break;
                    }
                case 6:
                    if (u(i11, j10)) {
                        g02 = AbstractC2680t.j0(i13);
                        i12 += g02;
                        break;
                    } else {
                        break;
                    }
                case 7:
                    if (u(i11, j10)) {
                        g02 = AbstractC2680t.d0(i13);
                        i12 += g02;
                        break;
                    } else {
                        break;
                    }
                case 8:
                    if (u(i11, j10)) {
                        Object k10 = N0.f33398c.k(j11, j10);
                        e02 = k10 instanceof AbstractC2663k ? AbstractC2680t.e0(i13, (AbstractC2663k) k10) : AbstractC2680t.B0(i13, (String) k10);
                        i12 = e02 + i12;
                        break;
                    } else {
                        break;
                    }
                case 9:
                    if (u(i11, j10)) {
                        Object k11 = N0.f33398c.k(j11, j10);
                        y0 q5 = q(i11);
                        Class cls = z0.f33543a;
                        g02 = AbstractC2680t.s0(i13, (InterfaceC2668m0) k11, q5);
                        i12 += g02;
                        break;
                    } else {
                        break;
                    }
                case 10:
                    if (u(i11, j10)) {
                        g02 = AbstractC2680t.e0(i13, (AbstractC2663k) N0.f33398c.k(j11, j10));
                        i12 += g02;
                        break;
                    } else {
                        break;
                    }
                case 11:
                    if (u(i11, j10)) {
                        g02 = AbstractC2680t.E0(i13, N0.f33398c.i(j11, j10));
                        i12 += g02;
                        break;
                    } else {
                        break;
                    }
                case 12:
                    if (u(i11, j10)) {
                        g02 = AbstractC2680t.h0(i13, N0.f33398c.i(j11, j10));
                        i12 += g02;
                        break;
                    } else {
                        break;
                    }
                case 13:
                    if (u(i11, j10)) {
                        g02 = AbstractC2680t.v0(i13);
                        i12 += g02;
                        break;
                    } else {
                        break;
                    }
                case 14:
                    if (u(i11, j10)) {
                        g02 = AbstractC2680t.w0(i13);
                        i12 += g02;
                        break;
                    } else {
                        break;
                    }
                case 15:
                    if (u(i11, j10)) {
                        g02 = AbstractC2680t.x0(i13, N0.f33398c.i(j11, j10));
                        i12 += g02;
                        break;
                    } else {
                        break;
                    }
                case 16:
                    if (u(i11, j10)) {
                        g02 = AbstractC2680t.z0(i13, N0.f33398c.j(j11, j10));
                        i12 += g02;
                        break;
                    } else {
                        break;
                    }
                case 17:
                    if (u(i11, j10)) {
                        g02 = AbstractC2680t.m0(i13, (InterfaceC2668m0) N0.f33398c.k(j11, j10), q(i11));
                        i12 += g02;
                        break;
                    } else {
                        break;
                    }
                case 18:
                    g02 = z0.f(i13, x(j10, j11));
                    i12 += g02;
                    break;
                case 19:
                    g02 = z0.d(i13, x(j10, j11));
                    i12 += g02;
                    break;
                case 20:
                    g02 = z0.j(i13, x(j10, j11));
                    i12 += g02;
                    break;
                case 21:
                    g02 = z0.t(i13, x(j10, j11));
                    i12 += g02;
                    break;
                case 22:
                    g02 = z0.h(i13, x(j10, j11));
                    i12 += g02;
                    break;
                case 23:
                    g02 = z0.f(i13, x(j10, j11));
                    i12 += g02;
                    break;
                case BuildConfig.MIN_SDK_VERSION /* 24 */:
                    g02 = z0.d(i13, x(j10, j11));
                    i12 += g02;
                    break;
                case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                    List x10 = x(j10, j11);
                    Class cls2 = z0.f33543a;
                    int size = x10.size();
                    i12 += size == 0 ? 0 : AbstractC2680t.d0(i13) * size;
                    break;
                case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                    g02 = z0.q(i13, x(j10, j11));
                    i12 += g02;
                    break;
                case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                    g02 = z0.l(i13, x(j10, j11), q(i11));
                    i12 += g02;
                    break;
                case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                    g02 = z0.a(i13, x(j10, j11));
                    i12 += g02;
                    break;
                case AvailableCode.HMS_IS_SPOOF /* 29 */:
                    g02 = z0.r(i13, x(j10, j11));
                    i12 += g02;
                    break;
                case AvailableCode.USER_ALREADY_KNOWS_SERVICE_UNAVAILABLE /* 30 */:
                    g02 = z0.b(i13, x(j10, j11));
                    i12 += g02;
                    break;
                case AvailableCode.CURRENT_SHOWING_SERVICE_UNAVAILABLE /* 31 */:
                    g02 = z0.d(i13, x(j10, j11));
                    i12 += g02;
                    break;
                case MaterialButton.ICON_GRAVITY_TEXT_TOP /* 32 */:
                    g02 = z0.f(i13, x(j10, j11));
                    i12 += g02;
                    break;
                case BuildConfig.TARGET_SDK_VERSION /* 33 */:
                    g02 = z0.m(i13, x(j10, j11));
                    i12 += g02;
                    break;
                case 34:
                    g02 = z0.o(i13, x(j10, j11));
                    i12 += g02;
                    break;
                case 35:
                    int g8 = z0.g((List) unsafe.getObject(j10, j11));
                    if (g8 > 0) {
                        i12 = AbstractC1704b.w(g8, AbstractC2680t.D0(i13), g8, i12);
                        break;
                    } else {
                        break;
                    }
                case 36:
                    int e10 = z0.e((List) unsafe.getObject(j10, j11));
                    if (e10 > 0) {
                        i12 = AbstractC1704b.w(e10, AbstractC2680t.D0(i13), e10, i12);
                        break;
                    } else {
                        break;
                    }
                case 37:
                    int k12 = z0.k((List) unsafe.getObject(j10, j11));
                    if (k12 > 0) {
                        i12 = AbstractC1704b.w(k12, AbstractC2680t.D0(i13), k12, i12);
                        break;
                    } else {
                        break;
                    }
                case 38:
                    int u = z0.u((List) unsafe.getObject(j10, j11));
                    if (u > 0) {
                        i12 = AbstractC1704b.w(u, AbstractC2680t.D0(i13), u, i12);
                        break;
                    } else {
                        break;
                    }
                case 39:
                    int i15 = z0.i((List) unsafe.getObject(j10, j11));
                    if (i15 > 0) {
                        i12 = AbstractC1704b.w(i15, AbstractC2680t.D0(i13), i15, i12);
                        break;
                    } else {
                        break;
                    }
                case 40:
                    int g9 = z0.g((List) unsafe.getObject(j10, j11));
                    if (g9 > 0) {
                        i12 = AbstractC1704b.w(g9, AbstractC2680t.D0(i13), g9, i12);
                        break;
                    } else {
                        break;
                    }
                case 41:
                    int e11 = z0.e((List) unsafe.getObject(j10, j11));
                    if (e11 > 0) {
                        i12 = AbstractC1704b.w(e11, AbstractC2680t.D0(i13), e11, i12);
                        break;
                    } else {
                        break;
                    }
                case 42:
                    List list = (List) unsafe.getObject(j10, j11);
                    Class cls3 = z0.f33543a;
                    int size2 = list.size();
                    if (size2 > 0) {
                        i12 = AbstractC1704b.w(size2, AbstractC2680t.D0(i13), size2, i12);
                        break;
                    } else {
                        break;
                    }
                case 43:
                    int s6 = z0.s((List) unsafe.getObject(j10, j11));
                    if (s6 > 0) {
                        i12 = AbstractC1704b.w(s6, AbstractC2680t.D0(i13), s6, i12);
                        break;
                    } else {
                        break;
                    }
                case 44:
                    int c2 = z0.c((List) unsafe.getObject(j10, j11));
                    if (c2 > 0) {
                        i12 = AbstractC1704b.w(c2, AbstractC2680t.D0(i13), c2, i12);
                        break;
                    } else {
                        break;
                    }
                case 45:
                    int e12 = z0.e((List) unsafe.getObject(j10, j11));
                    if (e12 > 0) {
                        i12 = AbstractC1704b.w(e12, AbstractC2680t.D0(i13), e12, i12);
                        break;
                    } else {
                        break;
                    }
                case 46:
                    int g10 = z0.g((List) unsafe.getObject(j10, j11));
                    if (g10 > 0) {
                        i12 = AbstractC1704b.w(g10, AbstractC2680t.D0(i13), g10, i12);
                        break;
                    } else {
                        break;
                    }
                case 47:
                    int n = z0.n((List) unsafe.getObject(j10, j11));
                    if (n > 0) {
                        i12 = AbstractC1704b.w(n, AbstractC2680t.D0(i13), n, i12);
                        break;
                    } else {
                        break;
                    }
                case 48:
                    int p10 = z0.p((List) unsafe.getObject(j10, j11));
                    if (p10 > 0) {
                        i12 = AbstractC1704b.w(p10, AbstractC2680t.D0(i13), p10, i12);
                        break;
                    } else {
                        break;
                    }
                case 49:
                    List x11 = x(j10, j11);
                    y0 q10 = q(i11);
                    Class cls4 = z0.f33543a;
                    int size3 = x11.size();
                    if (size3 == 0) {
                        i10 = 0;
                    } else {
                        i10 = 0;
                        for (int i16 = 0; i16 < size3; i16++) {
                            i10 += AbstractC2680t.m0(i13, (InterfaceC2668m0) x11.get(i16), q10);
                        }
                    }
                    i12 += i10;
                    break;
                case 50:
                    Object k13 = N0.f33398c.k(j11, j10);
                    Object p11 = p(i11);
                    this.n.getClass();
                    g02 = C2660i0.a(i13, k13, p11);
                    i12 += g02;
                    break;
                case 51:
                    if (w(i13, i11, j10)) {
                        g02 = AbstractC2680t.g0(i13);
                        i12 += g02;
                        break;
                    } else {
                        break;
                    }
                case 52:
                    if (w(i13, i11, j10)) {
                        g02 = AbstractC2680t.l0(i13);
                        i12 += g02;
                        break;
                    } else {
                        break;
                    }
                case 53:
                    if (w(i13, i11, j10)) {
                        g02 = AbstractC2680t.p0(i13, H(j11, j10));
                        i12 += g02;
                        break;
                    } else {
                        break;
                    }
                case 54:
                    if (w(i13, i11, j10)) {
                        g02 = AbstractC2680t.G0(i13, H(j11, j10));
                        i12 += g02;
                        break;
                    } else {
                        break;
                    }
                case 55:
                    if (w(i13, i11, j10)) {
                        g02 = AbstractC2680t.n0(i13, G(j11, j10));
                        i12 += g02;
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (w(i13, i11, j10)) {
                        g02 = AbstractC2680t.k0(i13);
                        i12 += g02;
                        break;
                    } else {
                        break;
                    }
                case 57:
                    if (w(i13, i11, j10)) {
                        g02 = AbstractC2680t.j0(i13);
                        i12 += g02;
                        break;
                    } else {
                        break;
                    }
                case 58:
                    if (w(i13, i11, j10)) {
                        g02 = AbstractC2680t.d0(i13);
                        i12 += g02;
                        break;
                    } else {
                        break;
                    }
                case 59:
                    if (w(i13, i11, j10)) {
                        Object k14 = N0.f33398c.k(j11, j10);
                        e02 = k14 instanceof AbstractC2663k ? AbstractC2680t.e0(i13, (AbstractC2663k) k14) : AbstractC2680t.B0(i13, (String) k14);
                        i12 = e02 + i12;
                        break;
                    } else {
                        break;
                    }
                case 60:
                    if (w(i13, i11, j10)) {
                        Object k15 = N0.f33398c.k(j11, j10);
                        y0 q11 = q(i11);
                        Class cls5 = z0.f33543a;
                        g02 = AbstractC2680t.s0(i13, (InterfaceC2668m0) k15, q11);
                        i12 += g02;
                        break;
                    } else {
                        break;
                    }
                case 61:
                    if (w(i13, i11, j10)) {
                        g02 = AbstractC2680t.e0(i13, (AbstractC2663k) N0.f33398c.k(j11, j10));
                        i12 += g02;
                        break;
                    } else {
                        break;
                    }
                case 62:
                    if (w(i13, i11, j10)) {
                        g02 = AbstractC2680t.E0(i13, G(j11, j10));
                        i12 += g02;
                        break;
                    } else {
                        break;
                    }
                case 63:
                    if (w(i13, i11, j10)) {
                        g02 = AbstractC2680t.h0(i13, G(j11, j10));
                        i12 += g02;
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (w(i13, i11, j10)) {
                        g02 = AbstractC2680t.v0(i13);
                        i12 += g02;
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (w(i13, i11, j10)) {
                        g02 = AbstractC2680t.w0(i13);
                        i12 += g02;
                        break;
                    } else {
                        break;
                    }
                case 66:
                    if (w(i13, i11, j10)) {
                        g02 = AbstractC2680t.x0(i13, G(j11, j10));
                        i12 += g02;
                        break;
                    } else {
                        break;
                    }
                case 67:
                    if (w(i13, i11, j10)) {
                        g02 = AbstractC2680t.z0(i13, H(j11, j10));
                        i12 += g02;
                        break;
                    } else {
                        break;
                    }
                case 68:
                    if (w(i13, i11, j10)) {
                        g02 = AbstractC2680t.m0(i13, (InterfaceC2668m0) N0.f33398c.k(j11, j10), q(i11));
                        i12 += g02;
                        break;
                    } else {
                        break;
                    }
            }
            i11 += 3;
        }
    }

    public final boolean u(int i10, Object obj) {
        int i11 = this.f33498a[i10 + 2];
        long j10 = i11 & 1048575;
        if (j10 == 1048575) {
            int Y10 = Y(i10);
            long j11 = Y10 & 1048575;
            switch (X(Y10)) {
                case 0:
                    if (Double.doubleToRawLongBits(N0.f33398c.g(j11, obj)) == 0) {
                        return false;
                    }
                    break;
                case 1:
                    if (Float.floatToRawIntBits(N0.f33398c.h(j11, obj)) == 0) {
                        return false;
                    }
                    break;
                case 2:
                    if (N0.f33398c.j(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 3:
                    if (N0.f33398c.j(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 4:
                    if (N0.f33398c.i(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 5:
                    if (N0.f33398c.j(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 6:
                    if (N0.f33398c.i(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 7:
                    return N0.f33398c.d(j11, obj);
                case 8:
                    Object k10 = N0.f33398c.k(j11, obj);
                    if (k10 instanceof String) {
                        return !((String) k10).isEmpty();
                    }
                    if (k10 instanceof AbstractC2663k) {
                        return !AbstractC2663k.f33463b.equals(k10);
                    }
                    throw new IllegalArgumentException();
                case 9:
                    if (N0.f33398c.k(j11, obj) == null) {
                        return false;
                    }
                    break;
                case 10:
                    return !AbstractC2663k.f33463b.equals(N0.f33398c.k(j11, obj));
                case 11:
                    if (N0.f33398c.i(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 12:
                    if (N0.f33398c.i(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 13:
                    if (N0.f33398c.i(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 14:
                    if (N0.f33398c.j(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 15:
                    if (N0.f33398c.i(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 16:
                    if (N0.f33398c.j(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 17:
                    if (N0.f33398c.k(j11, obj) == null) {
                        return false;
                    }
                    break;
                default:
                    throw new IllegalArgumentException();
            }
        } else if (((1 << (i11 >>> 20)) & N0.f33398c.i(j10, obj)) == 0) {
            return false;
        }
        return true;
    }

    public final boolean w(int i10, int i11, Object obj) {
        return N0.f33398c.i((long) (this.f33498a[i11 + 2] & 1048575), obj) == i10;
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x009d, code lost:
    
        r10.put(r3, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00a0, code lost:
    
        r0.h(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00a3, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void y(java.lang.Object r9, int r10, java.lang.Object r11, com.google.protobuf.C2688x r12, com.google.protobuf.C2673p r13) {
        /*
            r8 = this;
            int r10 = r8.Y(r10)
            r0 = 1048575(0xfffff, float:1.469367E-39)
            r10 = r10 & r0
            long r0 = (long) r10
            com.google.protobuf.M0 r10 = com.google.protobuf.N0.f33398c
            java.lang.Object r10 = r10.k(r0, r9)
            com.google.protobuf.i0 r2 = r8.n
            if (r10 != 0) goto L20
            r2.getClass()
            com.google.protobuf.h0 r10 = com.google.protobuf.C2658h0.f33458b
            com.google.protobuf.h0 r10 = r10.c()
            com.google.protobuf.N0.p(r0, r9, r10)
            goto L37
        L20:
            r2.getClass()
            r3 = r10
            com.google.protobuf.h0 r3 = (com.google.protobuf.C2658h0) r3
            boolean r3 = r3.f33459a
            if (r3 != 0) goto L37
            com.google.protobuf.h0 r3 = com.google.protobuf.C2658h0.f33458b
            com.google.protobuf.h0 r3 = r3.c()
            com.google.protobuf.C2660i0.b(r3, r10)
            com.google.protobuf.N0.p(r0, r9, r3)
            r10 = r3
        L37:
            r2.getClass()
            com.google.protobuf.h0 r10 = (com.google.protobuf.C2658h0) r10
            com.google.protobuf.g0 r11 = (com.google.protobuf.C2656g0) r11
            Bd.o r9 = r11.f33456a
            r11 = 2
            r13.w(r11)
            com.google.protobuf.o r0 = r13.f33492a
            int r1 = r0.A()
            int r1 = r0.i(r1)
            java.lang.Object r2 = r9.f1975d
            java.lang.String r3 = ""
            r4 = r2
        L53:
            int r5 = r13.a()     // Catch: java.lang.Throwable -> L77
            r6 = 2147483647(0x7fffffff, float:NaN)
            if (r5 == r6) goto L9d
            boolean r6 = r0.e()     // Catch: java.lang.Throwable -> L77
            if (r6 == 0) goto L63
            goto L9d
        L63:
            r6 = 1
            java.lang.String r7 = "Unable to parse map entry."
            if (r5 == r6) goto L86
            if (r5 == r11) goto L79
            boolean r5 = r13.x()     // Catch: java.lang.Throwable -> L77 com.google.protobuf.W.a -> L90
            if (r5 == 0) goto L71
            goto L53
        L71:
            com.google.protobuf.W r5 = new com.google.protobuf.W     // Catch: java.lang.Throwable -> L77 com.google.protobuf.W.a -> L90
            r5.<init>(r7)     // Catch: java.lang.Throwable -> L77 com.google.protobuf.W.a -> L90
            throw r5     // Catch: java.lang.Throwable -> L77 com.google.protobuf.W.a -> L90
        L77:
            r9 = move-exception
            goto La4
        L79:
            java.lang.Object r5 = r9.f1974c     // Catch: java.lang.Throwable -> L77 com.google.protobuf.W.a -> L90
            com.google.protobuf.V0 r5 = (com.google.protobuf.V0) r5     // Catch: java.lang.Throwable -> L77 com.google.protobuf.W.a -> L90
            java.lang.Class r6 = r2.getClass()     // Catch: java.lang.Throwable -> L77 com.google.protobuf.W.a -> L90
            java.lang.Object r4 = r13.i(r5, r6, r12)     // Catch: java.lang.Throwable -> L77 com.google.protobuf.W.a -> L90
            goto L53
        L86:
            java.lang.Object r5 = r9.f1973b     // Catch: java.lang.Throwable -> L77 com.google.protobuf.W.a -> L90
            com.google.protobuf.V0 r5 = (com.google.protobuf.V0) r5     // Catch: java.lang.Throwable -> L77 com.google.protobuf.W.a -> L90
            r6 = 0
            java.lang.Object r3 = r13.i(r5, r6, r6)     // Catch: java.lang.Throwable -> L77 com.google.protobuf.W.a -> L90
            goto L53
        L90:
            boolean r5 = r13.x()     // Catch: java.lang.Throwable -> L77
            if (r5 == 0) goto L97
            goto L53
        L97:
            com.google.protobuf.W r9 = new com.google.protobuf.W     // Catch: java.lang.Throwable -> L77
            r9.<init>(r7)     // Catch: java.lang.Throwable -> L77
            throw r9     // Catch: java.lang.Throwable -> L77
        L9d:
            r10.put(r3, r4)     // Catch: java.lang.Throwable -> L77
            r0.h(r1)
            return
        La4:
            r0.h(r1)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.C2674p0.y(java.lang.Object, int, java.lang.Object, com.google.protobuf.x, com.google.protobuf.p):void");
    }

    public final void z(int i10, Object obj, Object obj2) {
        if (u(i10, obj2)) {
            long Y10 = Y(i10) & 1048575;
            Unsafe unsafe = f33497p;
            Object object = unsafe.getObject(obj2, Y10);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.f33498a[i10] + " is present but null: " + obj2);
            }
            y0 q5 = q(i10);
            if (!u(i10, obj)) {
                if (v(object)) {
                    Object c2 = q5.c();
                    q5.d(c2, object);
                    unsafe.putObject(obj, Y10, c2);
                } else {
                    unsafe.putObject(obj, Y10, object);
                }
                S(i10, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, Y10);
            if (!v(object2)) {
                Object c4 = q5.c();
                q5.d(c4, object2);
                unsafe.putObject(obj, Y10, c4);
                object2 = c4;
            }
            q5.d(object2, object);
        }
    }
}
