package com.google.android.gms.internal.measurement;

import com.fingerprintjs.android.fpjs_pro.AbstractC1704b;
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

/* loaded from: classes.dex */
public final class L0 implements T0 {

    /* renamed from: k, reason: collision with root package name */
    public static final int[] f29798k = new int[0];

    /* renamed from: l, reason: collision with root package name */
    public static final Unsafe f29799l = AbstractC2156e1.l();

    /* renamed from: a, reason: collision with root package name */
    public final int[] f29800a;

    /* renamed from: b, reason: collision with root package name */
    public final Object[] f29801b;

    /* renamed from: c, reason: collision with root package name */
    public final int f29802c;

    /* renamed from: d, reason: collision with root package name */
    public final int f29803d;

    /* renamed from: e, reason: collision with root package name */
    public final M f29804e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f29805f;

    /* renamed from: g, reason: collision with root package name */
    public final int[] f29806g;

    /* renamed from: h, reason: collision with root package name */
    public final int f29807h;

    /* renamed from: i, reason: collision with root package name */
    public final int f29808i;

    /* renamed from: j, reason: collision with root package name */
    public final C2215k0 f29809j;

    public L0(int[] iArr, Object[] objArr, int i10, int i11, M m, int[] iArr2, int i12, int i13, C2215k0 c2215k0, C2215k0 c2215k02) {
        this.f29800a = iArr;
        this.f29801b = objArr;
        this.f29802c = i10;
        this.f29803d = i11;
        this.f29805f = m instanceof AbstractC2245n0;
        this.f29806g = iArr2;
        this.f29807h = i12;
        this.f29808i = i13;
        this.f29809j = c2215k0;
        this.f29804e = m;
    }

    public static Field A(String str, Class cls) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException e10) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            String name = cls.getName();
            String arrays = Arrays.toString(declaredFields);
            StringBuilder sb2 = new StringBuilder(Rh.C.f(11, str) + name.length() + 29 + String.valueOf(arrays).length());
            A.B.z(sb2, "Field ", str, " for ", name);
            throw new RuntimeException(A.B.q(sb2, " not found. Known fields are ", arrays), e10);
        }
    }

    public static int l(int i10) {
        return (i10 >>> 20) & 255;
    }

    public static boolean m(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof AbstractC2245n0) {
            return ((AbstractC2245n0) obj).e();
        }
        return true;
    }

    public static void n(Object obj) {
        if (!m(obj)) {
            throw new IllegalArgumentException("Mutating immutable message: ".concat(String.valueOf(obj)));
        }
    }

    public static int o(long j10, Object obj) {
        return ((Integer) AbstractC2156e1.i(j10, obj)).intValue();
    }

    public static long p(long j10, Object obj) {
        return ((Long) AbstractC2156e1.i(j10, obj)).longValue();
    }

    public static final int x(byte[] bArr, int i10, int i11, EnumC2186h1 enumC2186h1, Class cls, P p10) {
        EnumC2186h1 enumC2186h12 = EnumC2186h1.f30227c;
        switch (enumC2186h1.ordinal()) {
            case 0:
                int i12 = i10 + 8;
                p10.f29858c = Double.valueOf(Double.longBitsToDouble(kc.d.c0(i10, bArr)));
                return i12;
            case 1:
                int i13 = i10 + 4;
                p10.f29858c = Float.valueOf(Float.intBitsToFloat(kc.d.b0(i10, bArr)));
                return i13;
            case 2:
            case 3:
                int Z10 = kc.d.Z(bArr, i10, p10);
                p10.f29858c = Long.valueOf(p10.f29857b);
                return Z10;
            case 4:
            case 12:
            case 13:
                int V10 = kc.d.V(bArr, i10, p10);
                p10.f29858c = Integer.valueOf(p10.f29856a);
                return V10;
            case 5:
            case 15:
                int i14 = i10 + 8;
                p10.f29858c = Long.valueOf(kc.d.c0(i10, bArr));
                return i14;
            case 6:
            case 14:
                int i15 = i10 + 4;
                p10.f29858c = Integer.valueOf(kc.d.b0(i10, bArr));
                return i15;
            case 7:
                int Z11 = kc.d.Z(bArr, i10, p10);
                p10.f29858c = Boolean.valueOf(p10.f29857b != 0);
                return Z11;
            case 8:
                return kc.d.d0(bArr, i10, p10);
            case 9:
            default:
                throw new RuntimeException("unsupported field type.");
            case 10:
                return kc.d.f0(Q0.f29935c.a(cls), bArr, i10, i11, p10);
            case 11:
                return kc.d.e0(bArr, i10, p10);
            case 16:
                int V11 = kc.d.V(bArr, i10, p10);
                p10.f29858c = Integer.valueOf(Y.l(p10.f29856a));
                return V11;
            case 17:
                int Z12 = kc.d.Z(bArr, i10, p10);
                p10.f29858c = Long.valueOf(Y.m(p10.f29857b));
                return Z12;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0354  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0284  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0287  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0265  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.google.android.gms.internal.measurement.L0 z(com.google.android.gms.internal.measurement.S0 r35, com.google.android.gms.internal.measurement.C2215k0 r36, com.google.android.gms.internal.measurement.C2215k0 r37) {
        /*
            Method dump skipped, instructions count: 1042
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.L0.z(com.google.android.gms.internal.measurement.S0, com.google.android.gms.internal.measurement.k0, com.google.android.gms.internal.measurement.k0):com.google.android.gms.internal.measurement.L0");
    }

    public final void B(int i10, Object obj, Object obj2) {
        if (s(i10, obj2)) {
            int k10 = k(i10) & 1048575;
            Unsafe unsafe = f29799l;
            long j10 = k10;
            Object object = unsafe.getObject(obj2, j10);
            if (object == null) {
                int i11 = this.f29800a[i10];
                String obj3 = obj2.toString();
                StringBuilder sb2 = new StringBuilder(String.valueOf(i11).length() + 38 + obj3.length());
                sb2.append("Source subfield ");
                sb2.append(i11);
                sb2.append(" is present but null: ");
                sb2.append(obj3);
                throw new IllegalStateException(sb2.toString());
            }
            T0 D10 = D(i10);
            if (!s(i10, obj)) {
                if (m(object)) {
                    AbstractC2245n0 b7 = D10.b();
                    D10.a(b7, object);
                    unsafe.putObject(obj, j10, b7);
                } else {
                    unsafe.putObject(obj, j10, object);
                }
                t(i10, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, j10);
            if (!m(object2)) {
                AbstractC2245n0 b8 = D10.b();
                D10.a(b8, object2);
                unsafe.putObject(obj, j10, b8);
                object2 = b8;
            }
            D10.a(object2, object);
        }
    }

    public final void C(int i10, Object obj, Object obj2) {
        int[] iArr = this.f29800a;
        int i11 = iArr[i10];
        if (u(i11, i10, obj2)) {
            int k10 = k(i10) & 1048575;
            Unsafe unsafe = f29799l;
            long j10 = k10;
            Object object = unsafe.getObject(obj2, j10);
            if (object == null) {
                int i12 = iArr[i10];
                String obj3 = obj2.toString();
                StringBuilder sb2 = new StringBuilder(String.valueOf(i12).length() + 38 + obj3.length());
                sb2.append("Source subfield ");
                sb2.append(i12);
                sb2.append(" is present but null: ");
                sb2.append(obj3);
                throw new IllegalStateException(sb2.toString());
            }
            T0 D10 = D(i10);
            if (!u(i11, i10, obj)) {
                if (m(object)) {
                    AbstractC2245n0 b7 = D10.b();
                    D10.a(b7, object);
                    unsafe.putObject(obj, j10, b7);
                } else {
                    unsafe.putObject(obj, j10, object);
                }
                v(i11, i10, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, j10);
            if (!m(object2)) {
                AbstractC2245n0 b8 = D10.b();
                D10.a(b8, object2);
                unsafe.putObject(obj, j10, b8);
                object2 = b8;
            }
            D10.a(object2, object);
        }
    }

    public final T0 D(int i10) {
        int i11 = i10 / 3;
        int i12 = i11 + i11;
        Object[] objArr = this.f29801b;
        T0 t02 = (T0) objArr[i12];
        if (t02 != null) {
            return t02;
        }
        T0 a2 = Q0.f29935c.a((Class) objArr[i12 + 1]);
        objArr[i12] = a2;
        return a2;
    }

    public final Object E(int i10) {
        int i11 = i10 / 3;
        return this.f29801b[i11 + i11];
    }

    public final InterfaceC2275q0 F(int i10) {
        int i11 = i10 / 3;
        return (InterfaceC2275q0) this.f29801b[i11 + i11 + 1];
    }

    public final Object G(int i10, Object obj) {
        T0 D10 = D(i10);
        int k10 = k(i10) & 1048575;
        if (!s(i10, obj)) {
            return D10.b();
        }
        Object object = f29799l.getObject(obj, k10);
        if (m(object)) {
            return object;
        }
        AbstractC2245n0 b7 = D10.b();
        if (object != null) {
            D10.a(b7, object);
        }
        return b7;
    }

    public final void H(int i10, Object obj, Object obj2) {
        f29799l.putObject(obj, k(i10) & 1048575, obj2);
        t(i10, obj);
    }

    public final Object I(int i10, int i11, Object obj) {
        T0 D10 = D(i11);
        if (!u(i10, i11, obj)) {
            return D10.b();
        }
        Object object = f29799l.getObject(obj, k(i11) & 1048575);
        if (m(object)) {
            return object;
        }
        AbstractC2245n0 b7 = D10.b();
        if (object != null) {
            D10.a(b7, object);
        }
        return b7;
    }

    public final void J(Object obj, int i10, Object obj2, int i11) {
        f29799l.putObject(obj, k(i11) & 1048575, obj2);
        v(i10, i11, obj);
    }

    public final Object K(Object obj, int i10, Object obj2, C2215k0 c2215k0, Object obj3) {
        InterfaceC2275q0 F5;
        int i11 = this.f29800a[i10];
        Object i12 = AbstractC2156e1.i(k(i10) & 1048575, obj);
        if (i12 == null || (F5 = F(i10)) == null) {
            return obj2;
        }
        com.google.android.gms.auth.api.signin.internal.i d7 = ((F0) E(i10)).d();
        Iterator it = ((G0) i12).entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (!F5.a(((Integer) entry.getValue()).intValue())) {
                if (obj2 == null) {
                    c2215k0.getClass();
                    obj2 = C2215k0.e(obj3);
                }
                int b7 = F0.b(d7, entry.getKey(), entry.getValue());
                U u = V.f30011b;
                byte[] bArr = new byte[b7];
                boolean z5 = AbstractC2135c0.f30164b;
                Z z6 = new Z(b7, bArr);
                try {
                    F0.a(z6, d7, entry.getKey(), entry.getValue());
                    U a02 = kotlin.jvm.internal.k.a0(z6, bArr);
                    c2215k0.getClass();
                    ((Z0) obj2).d((i11 << 3) | 2, a02);
                    it.remove();
                } catch (IOException e10) {
                    throw new RuntimeException(e10);
                }
            }
        }
        return obj2;
    }

    public final void L(int i10, C2.x xVar, Object obj) {
        Y y6 = (Y) xVar.f2391b;
        long j10 = i10 & 1048575;
        if ((536870912 & i10) != 0) {
            xVar.L(2);
            AbstractC2156e1.j(j10, obj, y6.z());
        } else if (!this.f29805f) {
            AbstractC2156e1.j(j10, obj, xVar.T());
        } else {
            xVar.L(2);
            AbstractC2156e1.j(j10, obj, y6.y());
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.google.android.gms.internal.measurement.T0
    public final void a(Object obj, Object obj2) {
        Object obj3;
        n(obj);
        obj2.getClass();
        int i10 = 0;
        while (true) {
            int[] iArr = this.f29800a;
            if (i10 >= iArr.length) {
                U0.b(obj, obj2);
                return;
            }
            int k10 = k(i10);
            int i11 = 1048575 & k10;
            int l10 = l(k10);
            int i12 = iArr[i10];
            long j10 = i11;
            switch (l10) {
                case 0:
                    if (s(i10, obj2)) {
                        AbstractC2146d1 abstractC2146d1 = AbstractC2156e1.f30193c;
                        obj3 = obj;
                        abstractC2146d1.j(obj3, j10, abstractC2146d1.i(j10, obj2));
                        t(i10, obj3);
                        break;
                    }
                    obj3 = obj;
                    break;
                case 1:
                    if (s(i10, obj2)) {
                        AbstractC2146d1 abstractC2146d12 = AbstractC2156e1.f30193c;
                        abstractC2146d12.h(obj, j10, abstractC2146d12.f(j10, obj2));
                        t(i10, obj);
                    }
                    obj3 = obj;
                    break;
                case 2:
                    if (s(i10, obj2)) {
                        AbstractC2156e1.h(obj, j10, AbstractC2156e1.g(j10, obj2));
                        t(i10, obj);
                    }
                    obj3 = obj;
                    break;
                case 3:
                    if (s(i10, obj2)) {
                        AbstractC2156e1.h(obj, j10, AbstractC2156e1.g(j10, obj2));
                        t(i10, obj);
                    }
                    obj3 = obj;
                    break;
                case 4:
                    if (s(i10, obj2)) {
                        AbstractC2156e1.f(j10, AbstractC2156e1.e(j10, obj2), obj);
                        t(i10, obj);
                    }
                    obj3 = obj;
                    break;
                case 5:
                    if (s(i10, obj2)) {
                        AbstractC2156e1.h(obj, j10, AbstractC2156e1.g(j10, obj2));
                        t(i10, obj);
                    }
                    obj3 = obj;
                    break;
                case 6:
                    if (s(i10, obj2)) {
                        AbstractC2156e1.f(j10, AbstractC2156e1.e(j10, obj2), obj);
                        t(i10, obj);
                    }
                    obj3 = obj;
                    break;
                case 7:
                    if (s(i10, obj2)) {
                        AbstractC2146d1 abstractC2146d13 = AbstractC2156e1.f30193c;
                        abstractC2146d13.e(obj, j10, abstractC2146d13.b(j10, obj2));
                        t(i10, obj);
                    }
                    obj3 = obj;
                    break;
                case 8:
                    if (s(i10, obj2)) {
                        AbstractC2156e1.j(j10, obj, AbstractC2156e1.i(j10, obj2));
                        t(i10, obj);
                    }
                    obj3 = obj;
                    break;
                case 9:
                    B(i10, obj, obj2);
                    obj3 = obj;
                    break;
                case 10:
                    if (s(i10, obj2)) {
                        AbstractC2156e1.j(j10, obj, AbstractC2156e1.i(j10, obj2));
                        t(i10, obj);
                    }
                    obj3 = obj;
                    break;
                case 11:
                    if (s(i10, obj2)) {
                        AbstractC2156e1.f(j10, AbstractC2156e1.e(j10, obj2), obj);
                        t(i10, obj);
                    }
                    obj3 = obj;
                    break;
                case 12:
                    if (s(i10, obj2)) {
                        AbstractC2156e1.f(j10, AbstractC2156e1.e(j10, obj2), obj);
                        t(i10, obj);
                    }
                    obj3 = obj;
                    break;
                case 13:
                    if (s(i10, obj2)) {
                        AbstractC2156e1.f(j10, AbstractC2156e1.e(j10, obj2), obj);
                        t(i10, obj);
                    }
                    obj3 = obj;
                    break;
                case 14:
                    if (s(i10, obj2)) {
                        AbstractC2156e1.h(obj, j10, AbstractC2156e1.g(j10, obj2));
                        t(i10, obj);
                    }
                    obj3 = obj;
                    break;
                case 15:
                    if (s(i10, obj2)) {
                        AbstractC2156e1.f(j10, AbstractC2156e1.e(j10, obj2), obj);
                        t(i10, obj);
                    }
                    obj3 = obj;
                    break;
                case 16:
                    if (s(i10, obj2)) {
                        AbstractC2156e1.h(obj, j10, AbstractC2156e1.g(j10, obj2));
                        t(i10, obj);
                    }
                    obj3 = obj;
                    break;
                case 17:
                    B(i10, obj, obj2);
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
                    InterfaceC2344x0 interfaceC2344x0 = (InterfaceC2344x0) AbstractC2156e1.i(j10, obj);
                    InterfaceC2344x0 interfaceC2344x02 = (InterfaceC2344x0) AbstractC2156e1.i(j10, obj2);
                    int size = interfaceC2344x0.size();
                    int size2 = interfaceC2344x02.size();
                    if (size > 0 && size2 > 0) {
                        if (!((N) interfaceC2344x0).f29837a) {
                            interfaceC2344x0 = interfaceC2344x0.h(size2 + size);
                        }
                        interfaceC2344x0.addAll(interfaceC2344x02);
                    }
                    if (size > 0) {
                        interfaceC2344x02 = interfaceC2344x0;
                    }
                    AbstractC2156e1.j(j10, obj, interfaceC2344x02);
                    obj3 = obj;
                    break;
                case 50:
                    C2215k0 c2215k0 = U0.f29989a;
                    AbstractC2156e1.j(j10, obj, C2215k0.d(AbstractC2156e1.i(j10, obj), AbstractC2156e1.i(j10, obj2)));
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
                    if (u(i12, i10, obj2)) {
                        AbstractC2156e1.j(j10, obj, AbstractC2156e1.i(j10, obj2));
                        v(i12, i10, obj);
                    }
                    obj3 = obj;
                    break;
                case 60:
                    C(i10, obj, obj2);
                    obj3 = obj;
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (u(i12, i10, obj2)) {
                        AbstractC2156e1.j(j10, obj, AbstractC2156e1.i(j10, obj2));
                        v(i12, i10, obj);
                    }
                    obj3 = obj;
                    break;
                case 68:
                    C(i10, obj, obj2);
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

    @Override // com.google.android.gms.internal.measurement.T0
    public final AbstractC2245n0 b() {
        return ((AbstractC2245n0) this.f29804e).g();
    }

    @Override // com.google.android.gms.internal.measurement.T0
    public final boolean c(Object obj) {
        int i10;
        int i11;
        int i12 = 0;
        int i13 = 0;
        int i14 = 1048575;
        while (i12 < this.f29807h) {
            int i15 = this.f29806g[i12];
            int k10 = k(i15);
            int[] iArr = this.f29800a;
            int i16 = iArr[i15 + 2];
            int i17 = i16 & 1048575;
            int i18 = 1 << (i16 >>> 20);
            if (i17 != i14) {
                if (i17 != 1048575) {
                    i13 = f29799l.getInt(obj, i17);
                }
                i11 = i13;
                i10 = i17;
            } else {
                i10 = i14;
                i11 = i13;
            }
            Object obj2 = obj;
            if ((268435456 & k10) == 0 || r(obj2, i15, i10, i11, i18)) {
                int l10 = l(k10);
                if (l10 == 9 || l10 == 17) {
                    if (r(obj2, i15, i10, i11, i18) && !D(i15).c(AbstractC2156e1.i(k10 & 1048575, obj2))) {
                    }
                    i12++;
                    obj = obj2;
                    i14 = i10;
                    i13 = i11;
                } else {
                    if (l10 != 27) {
                        if (l10 == 60 || l10 == 68) {
                            if (u(iArr[i15], i15, obj2) && !D(i15).c(AbstractC2156e1.i(k10 & 1048575, obj2))) {
                            }
                            i12++;
                            obj = obj2;
                            i14 = i10;
                            i13 = i11;
                        } else if (l10 != 49) {
                            if (l10 != 50) {
                                continue;
                            } else {
                                G0 g02 = (G0) AbstractC2156e1.i(k10 & 1048575, obj2);
                                if (!g02.isEmpty() && ((EnumC2186h1) ((F0) E(i15)).d().f28678c).a() == EnumC2196i1.f30247i) {
                                    T0 t02 = null;
                                    for (Object obj3 : g02.values()) {
                                        if (t02 == null) {
                                            t02 = Q0.f29935c.a(obj3.getClass());
                                        }
                                        if (!t02.c(obj3)) {
                                        }
                                    }
                                }
                            }
                            i12++;
                            obj = obj2;
                            i14 = i10;
                            i13 = i11;
                        }
                    }
                    List list = (List) AbstractC2156e1.i(k10 & 1048575, obj2);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        T0 D10 = D(i15);
                        for (int i19 = 0; i19 < list.size(); i19++) {
                            if (D10.c(list.get(i19))) {
                            }
                        }
                    }
                    i12++;
                    obj = obj2;
                    i14 = i10;
                    i13 = i11;
                }
            }
            return false;
        }
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.T0
    public final void d(Object obj) {
        if (!m(obj)) {
            return;
        }
        if (obj instanceof AbstractC2245n0) {
            AbstractC2245n0 abstractC2245n0 = (AbstractC2245n0) obj;
            abstractC2245n0.k();
            abstractC2245n0.zza = 0;
            abstractC2245n0.f();
        }
        int i10 = 0;
        while (true) {
            int[] iArr = this.f29800a;
            if (i10 >= iArr.length) {
                this.f29809j.getClass();
                Z0 z02 = ((AbstractC2245n0) obj).zzc;
                if (z02.f30113e) {
                    z02.f30113e = false;
                    return;
                }
                return;
            }
            int k10 = k(i10);
            int i11 = 1048575 & k10;
            int l10 = l(k10);
            long j10 = i11;
            if (l10 != 9) {
                if (l10 != 60 && l10 != 68) {
                    switch (l10) {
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
                            N n = (N) ((InterfaceC2344x0) AbstractC2156e1.i(j10, obj));
                            if (!n.f29837a) {
                                break;
                            } else {
                                n.f29837a = false;
                                break;
                            }
                        case 50:
                            Unsafe unsafe = f29799l;
                            Object object = unsafe.getObject(obj, j10);
                            if (object == null) {
                                break;
                            } else {
                                ((G0) object).d();
                                unsafe.putObject(obj, j10, object);
                                break;
                            }
                    }
                } else if (u(iArr[i10], i10, obj)) {
                    D(i10).d(f29799l.getObject(obj, j10));
                }
                i10 += 3;
            }
            if (s(i10, obj)) {
                D(i10).d(f29799l.getObject(obj, j10));
            }
            i10 += 3;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:167:0x07f9 A[LOOP:1: B:166:0x07f7->B:167:0x07f9, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:170:0x080a  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x07e1  */
    /* JADX WARN: Removed duplicated region for block: B:193:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:200:0x07ed  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x07c9 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:209:0x07b8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.google.android.gms.internal.measurement.T0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void e(java.lang.Object r22, C2.x r23, com.google.android.gms.internal.measurement.C2155e0 r24) {
        /*
            Method dump skipped, instructions count: 2212
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.L0.e(java.lang.Object, C2.x, com.google.android.gms.internal.measurement.e0):void");
    }

    @Override // com.google.android.gms.internal.measurement.T0
    public final void f(Object obj, byte[] bArr, int i10, int i11, P p10) {
        y(obj, bArr, i10, i11, 0, p10);
    }

    @Override // com.google.android.gms.internal.measurement.T0
    public final void g(Object obj, V2 v22) {
        int i10;
        L0 l02 = this;
        Unsafe unsafe = f29799l;
        int i11 = 1048575;
        int i12 = 0;
        int i13 = 0;
        int i14 = 1048575;
        while (true) {
            int[] iArr = l02.f29800a;
            if (i12 >= iArr.length) {
                ((AbstractC2245n0) obj).zzc.b(v22);
                return;
            }
            int k10 = l02.k(i12);
            int l10 = l(k10);
            int i15 = iArr[i12];
            if (l10 <= 17) {
                int i16 = iArr[i12 + 2];
                int i17 = i16 & i11;
                if (i17 != i14) {
                    i13 = i17 == i11 ? 0 : unsafe.getInt(obj, i17);
                    i14 = i17;
                }
                i10 = 1 << (i16 >>> 20);
            } else {
                i10 = 0;
            }
            long j10 = k10 & i11;
            switch (l10) {
                case 0:
                    if (l02.r(obj, i12, i14, i13, i10)) {
                        v22.u(i15, AbstractC2156e1.f30193c.i(j10, obj));
                        break;
                    } else {
                        break;
                    }
                case 1:
                    if (l02.r(obj, i12, i14, i13, i10)) {
                        v22.t(AbstractC2156e1.f30193c.f(j10, obj), i15);
                        break;
                    } else {
                        break;
                    }
                case 2:
                    if (l02.r(obj, i12, i14, i13, i10)) {
                        v22.r(i15, unsafe.getLong(obj, j10));
                        break;
                    } else {
                        break;
                    }
                case 3:
                    if (l02.r(obj, i12, i14, i13, i10)) {
                        v22.w(i15, unsafe.getLong(obj, j10));
                        break;
                    } else {
                        break;
                    }
                case 4:
                    if (l02.r(obj, i12, i14, i13, i10)) {
                        v22.x(i15, unsafe.getInt(obj, j10));
                        break;
                    } else {
                        break;
                    }
                case 5:
                    if (l02.r(obj, i12, i14, i13, i10)) {
                        v22.y(i15, unsafe.getLong(obj, j10));
                        break;
                    } else {
                        break;
                    }
                case 6:
                    if (l02.r(obj, i12, i14, i13, i10)) {
                        v22.z(i15, unsafe.getInt(obj, j10));
                        break;
                    } else {
                        break;
                    }
                case 7:
                    if (l02.r(obj, i12, i14, i13, i10)) {
                        v22.A(i15, AbstractC2156e1.f30193c.b(j10, obj));
                        break;
                    } else {
                        break;
                    }
                case 8:
                    if (l02.r(obj, i12, i14, i13, i10)) {
                        Object object = unsafe.getObject(obj, j10);
                        if (object instanceof String) {
                            v22.B(i15, (String) object);
                            break;
                        } else {
                            v22.C(i15, (V) object);
                            break;
                        }
                    } else {
                        break;
                    }
                case 9:
                    if (l02.r(obj, i12, i14, i13, i10)) {
                        v22.G(i15, unsafe.getObject(obj, j10), l02.D(i12));
                        break;
                    } else {
                        break;
                    }
                case 10:
                    if (l02.r(obj, i12, i14, i13, i10)) {
                        v22.C(i15, (V) unsafe.getObject(obj, j10));
                        break;
                    } else {
                        break;
                    }
                case 11:
                    if (l02.r(obj, i12, i14, i13, i10)) {
                        v22.D(i15, unsafe.getInt(obj, j10));
                        break;
                    } else {
                        break;
                    }
                case 12:
                    if (l02.r(obj, i12, i14, i13, i10)) {
                        v22.v(i15, unsafe.getInt(obj, j10));
                        break;
                    } else {
                        break;
                    }
                case 13:
                    if (l02.r(obj, i12, i14, i13, i10)) {
                        v22.p(i15, unsafe.getInt(obj, j10));
                        break;
                    } else {
                        break;
                    }
                case 14:
                    if (l02.r(obj, i12, i14, i13, i10)) {
                        v22.s(i15, unsafe.getLong(obj, j10));
                        break;
                    } else {
                        break;
                    }
                case 15:
                    if (l02.r(obj, i12, i14, i13, i10)) {
                        v22.E(i15, unsafe.getInt(obj, j10));
                        break;
                    } else {
                        break;
                    }
                case 16:
                    if (l02.r(obj, i12, i14, i13, i10)) {
                        v22.F(i15, unsafe.getLong(obj, j10));
                        break;
                    } else {
                        break;
                    }
                case 17:
                    if (l02.r(obj, i12, i14, i13, i10)) {
                        v22.H(i15, unsafe.getObject(obj, j10), l02.D(i12));
                        break;
                    } else {
                        break;
                    }
                case 18:
                    int i18 = iArr[i12];
                    List list = (List) unsafe.getObject(obj, j10);
                    C2215k0 c2215k0 = U0.f29989a;
                    if (list != null && !list.isEmpty()) {
                        v22.c(i18, list, false);
                        break;
                    }
                    break;
                case 19:
                    int i19 = iArr[i12];
                    List list2 = (List) unsafe.getObject(obj, j10);
                    C2215k0 c2215k02 = U0.f29989a;
                    if (list2 != null && !list2.isEmpty()) {
                        v22.b(i19, list2, false);
                        break;
                    }
                    break;
                case 20:
                    int i20 = iArr[i12];
                    List list3 = (List) unsafe.getObject(obj, j10);
                    C2215k0 c2215k03 = U0.f29989a;
                    if (list3 != null && !list3.isEmpty()) {
                        v22.M(i20, list3, false);
                        break;
                    }
                    break;
                case 21:
                    int i21 = iArr[i12];
                    List list4 = (List) unsafe.getObject(obj, j10);
                    C2215k0 c2215k04 = U0.f29989a;
                    if (list4 != null && !list4.isEmpty()) {
                        v22.N(i21, list4, false);
                        break;
                    }
                    break;
                case 22:
                    int i22 = iArr[i12];
                    List list5 = (List) unsafe.getObject(obj, j10);
                    C2215k0 c2215k05 = U0.f29989a;
                    if (list5 != null && !list5.isEmpty()) {
                        v22.K(i22, list5, false);
                        break;
                    }
                    break;
                case 23:
                    int i23 = iArr[i12];
                    List list6 = (List) unsafe.getObject(obj, j10);
                    C2215k0 c2215k06 = U0.f29989a;
                    if (list6 != null && !list6.isEmpty()) {
                        v22.a(i23, list6, false);
                        break;
                    }
                    break;
                case BuildConfig.MIN_SDK_VERSION /* 24 */:
                    int i24 = iArr[i12];
                    List list7 = (List) unsafe.getObject(obj, j10);
                    C2215k0 c2215k07 = U0.f29989a;
                    if (list7 != null && !list7.isEmpty()) {
                        v22.L(i24, list7, false);
                        break;
                    }
                    break;
                case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                    int i25 = iArr[i12];
                    List list8 = (List) unsafe.getObject(obj, j10);
                    C2215k0 c2215k08 = U0.f29989a;
                    if (list8 != null && !list8.isEmpty()) {
                        v22.e(i25, list8, false);
                        break;
                    }
                    break;
                case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                    int i26 = iArr[i12];
                    List list9 = (List) unsafe.getObject(obj, j10);
                    C2215k0 c2215k09 = U0.f29989a;
                    if (list9 != null && !list9.isEmpty()) {
                        v22.f(i26, list9);
                        break;
                    }
                    break;
                case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                    int i27 = iArr[i12];
                    List list10 = (List) unsafe.getObject(obj, j10);
                    T0 D10 = l02.D(i12);
                    C2215k0 c2215k010 = U0.f29989a;
                    if (list10 != null && !list10.isEmpty()) {
                        for (int i28 = 0; i28 < list10.size(); i28++) {
                            v22.G(i27, list10.get(i28), D10);
                        }
                        break;
                    }
                    break;
                case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                    int i29 = iArr[i12];
                    List list11 = (List) unsafe.getObject(obj, j10);
                    C2215k0 c2215k011 = U0.f29989a;
                    if (list11 != null && !list11.isEmpty()) {
                        v22.g(i29, list11);
                        break;
                    }
                    break;
                case AvailableCode.HMS_IS_SPOOF /* 29 */:
                    int i30 = iArr[i12];
                    List list12 = (List) unsafe.getObject(obj, j10);
                    C2215k0 c2215k012 = U0.f29989a;
                    if (list12 != null && !list12.isEmpty()) {
                        v22.h(i30, list12, false);
                        break;
                    }
                    break;
                case AvailableCode.USER_ALREADY_KNOWS_SERVICE_UNAVAILABLE /* 30 */:
                    int i31 = iArr[i12];
                    List list13 = (List) unsafe.getObject(obj, j10);
                    C2215k0 c2215k013 = U0.f29989a;
                    if (list13 != null && !list13.isEmpty()) {
                        v22.d(i31, list13, false);
                        break;
                    }
                    break;
                case AvailableCode.CURRENT_SHOWING_SERVICE_UNAVAILABLE /* 31 */:
                    int i32 = iArr[i12];
                    List list14 = (List) unsafe.getObject(obj, j10);
                    C2215k0 c2215k014 = U0.f29989a;
                    if (list14 != null && !list14.isEmpty()) {
                        v22.i(i32, list14, false);
                        break;
                    }
                    break;
                case MaterialButton.ICON_GRAVITY_TEXT_TOP /* 32 */:
                    int i33 = iArr[i12];
                    List list15 = (List) unsafe.getObject(obj, j10);
                    C2215k0 c2215k015 = U0.f29989a;
                    if (list15 != null && !list15.isEmpty()) {
                        v22.j(i33, list15, false);
                        break;
                    }
                    break;
                case BuildConfig.TARGET_SDK_VERSION /* 33 */:
                    int i34 = iArr[i12];
                    List list16 = (List) unsafe.getObject(obj, j10);
                    C2215k0 c2215k016 = U0.f29989a;
                    if (list16 != null && !list16.isEmpty()) {
                        v22.k(i34, list16, false);
                        break;
                    }
                    break;
                case 34:
                    int i35 = iArr[i12];
                    List list17 = (List) unsafe.getObject(obj, j10);
                    C2215k0 c2215k017 = U0.f29989a;
                    if (list17 != null && !list17.isEmpty()) {
                        v22.l(i35, list17, false);
                        break;
                    }
                    break;
                case 35:
                    int i36 = iArr[i12];
                    List list18 = (List) unsafe.getObject(obj, j10);
                    C2215k0 c2215k018 = U0.f29989a;
                    if (list18 != null && !list18.isEmpty()) {
                        v22.c(i36, list18, true);
                        break;
                    }
                    break;
                case 36:
                    int i37 = iArr[i12];
                    List list19 = (List) unsafe.getObject(obj, j10);
                    C2215k0 c2215k019 = U0.f29989a;
                    if (list19 != null && !list19.isEmpty()) {
                        v22.b(i37, list19, true);
                        break;
                    }
                    break;
                case 37:
                    int i38 = iArr[i12];
                    List list20 = (List) unsafe.getObject(obj, j10);
                    C2215k0 c2215k020 = U0.f29989a;
                    if (list20 != null && !list20.isEmpty()) {
                        v22.M(i38, list20, true);
                        break;
                    }
                    break;
                case 38:
                    int i39 = iArr[i12];
                    List list21 = (List) unsafe.getObject(obj, j10);
                    C2215k0 c2215k021 = U0.f29989a;
                    if (list21 != null && !list21.isEmpty()) {
                        v22.N(i39, list21, true);
                        break;
                    }
                    break;
                case 39:
                    int i40 = iArr[i12];
                    List list22 = (List) unsafe.getObject(obj, j10);
                    C2215k0 c2215k022 = U0.f29989a;
                    if (list22 != null && !list22.isEmpty()) {
                        v22.K(i40, list22, true);
                        break;
                    }
                    break;
                case 40:
                    int i41 = iArr[i12];
                    List list23 = (List) unsafe.getObject(obj, j10);
                    C2215k0 c2215k023 = U0.f29989a;
                    if (list23 != null && !list23.isEmpty()) {
                        v22.a(i41, list23, true);
                        break;
                    }
                    break;
                case 41:
                    int i42 = iArr[i12];
                    List list24 = (List) unsafe.getObject(obj, j10);
                    C2215k0 c2215k024 = U0.f29989a;
                    if (list24 != null && !list24.isEmpty()) {
                        v22.L(i42, list24, true);
                        break;
                    }
                    break;
                case 42:
                    int i43 = iArr[i12];
                    List list25 = (List) unsafe.getObject(obj, j10);
                    C2215k0 c2215k025 = U0.f29989a;
                    if (list25 != null && !list25.isEmpty()) {
                        v22.e(i43, list25, true);
                        break;
                    }
                    break;
                case 43:
                    int i44 = iArr[i12];
                    List list26 = (List) unsafe.getObject(obj, j10);
                    C2215k0 c2215k026 = U0.f29989a;
                    if (list26 != null && !list26.isEmpty()) {
                        v22.h(i44, list26, true);
                        break;
                    }
                    break;
                case 44:
                    int i45 = iArr[i12];
                    List list27 = (List) unsafe.getObject(obj, j10);
                    C2215k0 c2215k027 = U0.f29989a;
                    if (list27 != null && !list27.isEmpty()) {
                        v22.d(i45, list27, true);
                        break;
                    }
                    break;
                case 45:
                    int i46 = iArr[i12];
                    List list28 = (List) unsafe.getObject(obj, j10);
                    C2215k0 c2215k028 = U0.f29989a;
                    if (list28 != null && !list28.isEmpty()) {
                        v22.i(i46, list28, true);
                        break;
                    }
                    break;
                case 46:
                    int i47 = iArr[i12];
                    List list29 = (List) unsafe.getObject(obj, j10);
                    C2215k0 c2215k029 = U0.f29989a;
                    if (list29 != null && !list29.isEmpty()) {
                        v22.j(i47, list29, true);
                        break;
                    }
                    break;
                case 47:
                    int i48 = iArr[i12];
                    List list30 = (List) unsafe.getObject(obj, j10);
                    C2215k0 c2215k030 = U0.f29989a;
                    if (list30 != null && !list30.isEmpty()) {
                        v22.k(i48, list30, true);
                        break;
                    }
                    break;
                case 48:
                    int i49 = iArr[i12];
                    List list31 = (List) unsafe.getObject(obj, j10);
                    C2215k0 c2215k031 = U0.f29989a;
                    if (list31 != null && !list31.isEmpty()) {
                        v22.l(i49, list31, true);
                        break;
                    }
                    break;
                case 49:
                    int i50 = iArr[i12];
                    List list32 = (List) unsafe.getObject(obj, j10);
                    T0 D11 = l02.D(i12);
                    C2215k0 c2215k032 = U0.f29989a;
                    if (list32 != null && !list32.isEmpty()) {
                        for (int i51 = 0; i51 < list32.size(); i51++) {
                            v22.H(i50, list32.get(i51), D11);
                        }
                        break;
                    }
                    break;
                case 50:
                    Object object2 = unsafe.getObject(obj, j10);
                    if (object2 != null) {
                        v22.m(i15, ((F0) l02.E(i12)).d(), (G0) object2);
                        break;
                    } else {
                        break;
                    }
                case 51:
                    if (l02.u(i15, i12, obj)) {
                        v22.u(i15, ((Double) AbstractC2156e1.i(j10, obj)).doubleValue());
                        break;
                    } else {
                        break;
                    }
                case 52:
                    if (l02.u(i15, i12, obj)) {
                        v22.t(((Float) AbstractC2156e1.i(j10, obj)).floatValue(), i15);
                        break;
                    } else {
                        break;
                    }
                case 53:
                    if (l02.u(i15, i12, obj)) {
                        v22.r(i15, p(j10, obj));
                        break;
                    } else {
                        break;
                    }
                case 54:
                    if (l02.u(i15, i12, obj)) {
                        v22.w(i15, p(j10, obj));
                        break;
                    } else {
                        break;
                    }
                case 55:
                    if (l02.u(i15, i12, obj)) {
                        v22.x(i15, o(j10, obj));
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (l02.u(i15, i12, obj)) {
                        v22.y(i15, p(j10, obj));
                        break;
                    } else {
                        break;
                    }
                case 57:
                    if (l02.u(i15, i12, obj)) {
                        v22.z(i15, o(j10, obj));
                        break;
                    } else {
                        break;
                    }
                case 58:
                    if (l02.u(i15, i12, obj)) {
                        v22.A(i15, ((Boolean) AbstractC2156e1.i(j10, obj)).booleanValue());
                        break;
                    } else {
                        break;
                    }
                case 59:
                    if (l02.u(i15, i12, obj)) {
                        Object object3 = unsafe.getObject(obj, j10);
                        if (object3 instanceof String) {
                            v22.B(i15, (String) object3);
                            break;
                        } else {
                            v22.C(i15, (V) object3);
                            break;
                        }
                    } else {
                        break;
                    }
                case 60:
                    if (l02.u(i15, i12, obj)) {
                        v22.G(i15, unsafe.getObject(obj, j10), l02.D(i12));
                        break;
                    } else {
                        break;
                    }
                case 61:
                    if (l02.u(i15, i12, obj)) {
                        v22.C(i15, (V) unsafe.getObject(obj, j10));
                        break;
                    } else {
                        break;
                    }
                case 62:
                    if (l02.u(i15, i12, obj)) {
                        v22.D(i15, o(j10, obj));
                        break;
                    } else {
                        break;
                    }
                case 63:
                    if (l02.u(i15, i12, obj)) {
                        v22.v(i15, o(j10, obj));
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (l02.u(i15, i12, obj)) {
                        v22.p(i15, o(j10, obj));
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (l02.u(i15, i12, obj)) {
                        v22.s(i15, p(j10, obj));
                        break;
                    } else {
                        break;
                    }
                case 66:
                    if (l02.u(i15, i12, obj)) {
                        v22.E(i15, o(j10, obj));
                        break;
                    } else {
                        break;
                    }
                case 67:
                    if (l02.u(i15, i12, obj)) {
                        v22.F(i15, p(j10, obj));
                        break;
                    } else {
                        break;
                    }
                case 68:
                    if (l02.u(i15, i12, obj)) {
                        v22.H(i15, unsafe.getObject(obj, j10), l02.D(i12));
                        break;
                    } else {
                        break;
                    }
            }
            i12 += 3;
            i11 = 1048575;
            l02 = this;
        }
    }

    @Override // com.google.android.gms.internal.measurement.T0
    public final int h(AbstractC2245n0 abstractC2245n0) {
        int i10;
        long doubleToLongBits;
        int i11;
        int floatToIntBits;
        int i12;
        int i13;
        int i14 = 0;
        for (int i15 = 0; i15 < this.f29800a.length; i15 += 3) {
            int k10 = k(i15);
            int l10 = l(k10);
            if (l10 <= 50 || l10 >= 69) {
                long j10 = k10 & 1048575;
                int i16 = 37;
                switch (l10) {
                    case 0:
                        i10 = i14 * 53;
                        doubleToLongBits = Double.doubleToLongBits(AbstractC2156e1.f30193c.i(j10, abstractC2245n0));
                        byte[] bArr = AbstractC2324v0.f30464a;
                        i12 = (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
                        i14 = i10 + i12;
                        break;
                    case 1:
                        i11 = i14 * 53;
                        floatToIntBits = Float.floatToIntBits(AbstractC2156e1.f30193c.f(j10, abstractC2245n0));
                        i14 = i11 + floatToIntBits;
                        break;
                    case 2:
                        i10 = i14 * 53;
                        doubleToLongBits = AbstractC2156e1.g(j10, abstractC2245n0);
                        byte[] bArr2 = AbstractC2324v0.f30464a;
                        i12 = (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
                        i14 = i10 + i12;
                        break;
                    case 3:
                        i10 = i14 * 53;
                        doubleToLongBits = AbstractC2156e1.g(j10, abstractC2245n0);
                        byte[] bArr3 = AbstractC2324v0.f30464a;
                        i12 = (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
                        i14 = i10 + i12;
                        break;
                    case 4:
                        i11 = i14 * 53;
                        floatToIntBits = AbstractC2156e1.e(j10, abstractC2245n0);
                        i14 = i11 + floatToIntBits;
                        break;
                    case 5:
                        i10 = i14 * 53;
                        doubleToLongBits = AbstractC2156e1.g(j10, abstractC2245n0);
                        byte[] bArr4 = AbstractC2324v0.f30464a;
                        i12 = (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
                        i14 = i10 + i12;
                        break;
                    case 6:
                        i11 = i14 * 53;
                        floatToIntBits = AbstractC2156e1.e(j10, abstractC2245n0);
                        i14 = i11 + floatToIntBits;
                        break;
                    case 7:
                        i10 = i14 * 53;
                        boolean b7 = AbstractC2156e1.f30193c.b(j10, abstractC2245n0);
                        byte[] bArr5 = AbstractC2324v0.f30464a;
                        i12 = b7 ? 1231 : 1237;
                        i14 = i10 + i12;
                        break;
                    case 8:
                        i11 = i14 * 53;
                        floatToIntBits = ((String) AbstractC2156e1.i(j10, abstractC2245n0)).hashCode();
                        i14 = i11 + floatToIntBits;
                        break;
                    case 9:
                        i13 = i14 * 53;
                        Object i17 = AbstractC2156e1.i(j10, abstractC2245n0);
                        if (i17 != null) {
                            i16 = i17.hashCode();
                        }
                        i14 = i13 + i16;
                        break;
                    case 10:
                        i11 = i14 * 53;
                        floatToIntBits = AbstractC2156e1.i(j10, abstractC2245n0).hashCode();
                        i14 = i11 + floatToIntBits;
                        break;
                    case 11:
                        i11 = i14 * 53;
                        floatToIntBits = AbstractC2156e1.e(j10, abstractC2245n0);
                        i14 = i11 + floatToIntBits;
                        break;
                    case 12:
                        i11 = i14 * 53;
                        floatToIntBits = AbstractC2156e1.e(j10, abstractC2245n0);
                        i14 = i11 + floatToIntBits;
                        break;
                    case 13:
                        i11 = i14 * 53;
                        floatToIntBits = AbstractC2156e1.e(j10, abstractC2245n0);
                        i14 = i11 + floatToIntBits;
                        break;
                    case 14:
                        i10 = i14 * 53;
                        doubleToLongBits = AbstractC2156e1.g(j10, abstractC2245n0);
                        byte[] bArr6 = AbstractC2324v0.f30464a;
                        i12 = (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
                        i14 = i10 + i12;
                        break;
                    case 15:
                        i11 = i14 * 53;
                        floatToIntBits = AbstractC2156e1.e(j10, abstractC2245n0);
                        i14 = i11 + floatToIntBits;
                        break;
                    case 16:
                        i10 = i14 * 53;
                        doubleToLongBits = AbstractC2156e1.g(j10, abstractC2245n0);
                        byte[] bArr7 = AbstractC2324v0.f30464a;
                        i12 = (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
                        i14 = i10 + i12;
                        break;
                    case 17:
                        i13 = i14 * 53;
                        Object i18 = AbstractC2156e1.i(j10, abstractC2245n0);
                        if (i18 != null) {
                            i16 = i18.hashCode();
                        }
                        i14 = i13 + i16;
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
                        i11 = i14 * 53;
                        floatToIntBits = AbstractC2156e1.i(j10, abstractC2245n0).hashCode();
                        i14 = i11 + floatToIntBits;
                        break;
                    case 50:
                        i11 = i14 * 53;
                        floatToIntBits = AbstractC2156e1.i(j10, abstractC2245n0).hashCode();
                        i14 = i11 + floatToIntBits;
                        break;
                }
            }
        }
        int i19 = this.f29808i;
        while (true) {
            int[] iArr = this.f29806g;
            if (i19 >= iArr.length) {
                return abstractC2245n0.zzc.hashCode() + (i14 * 53);
            }
            if (!u(0, iArr[i19], abstractC2245n0)) {
                i14 = AbstractC2156e1.i(k(r3) & 1048575, abstractC2245n0).hashCode() + (i14 * 53);
            }
            i19++;
        }
    }

    @Override // com.google.android.gms.internal.measurement.T0
    public final int i(M m) {
        int i10;
        int n02;
        int o02;
        int i11;
        int i12;
        int b7;
        int n03;
        int size;
        int e10;
        int n04;
        int n05;
        int n06;
        int i13;
        int n07;
        int o03;
        L0 l02 = this;
        M m6 = m;
        Unsafe unsafe = f29799l;
        int i14 = 1048575;
        int i15 = 1048575;
        int i16 = 0;
        int i17 = 0;
        int i18 = 0;
        while (true) {
            int[] iArr = l02.f29800a;
            if (i16 >= iArr.length) {
                return ((AbstractC2245n0) m).zzc.c() + i18;
            }
            int k10 = l02.k(i16);
            int l10 = l(k10);
            int i19 = iArr[i16];
            int i20 = iArr[i16 + 2];
            int i21 = i20 & i14;
            if (l10 <= 17) {
                if (i21 != i15) {
                    i17 = i21 == i14 ? 0 : unsafe.getInt(m6, i21);
                    i15 = i21;
                }
                i10 = 1 << (i20 >>> 20);
            } else {
                i10 = 0;
            }
            int i22 = k10 & i14;
            if (l10 >= EnumC2185h0.f30222b.a()) {
                EnumC2185h0.f30223c.getClass();
            }
            long j10 = i22;
            switch (l10) {
                case 0:
                    if (l02.r(m6, i16, i15, i17, i10)) {
                        i18 = AbstractC1704b.c(i19 << 3, 8, i18);
                        break;
                    } else {
                        break;
                    }
                case 1:
                    if (l02.r(m6, i16, i15, i17, i10)) {
                        i18 = AbstractC1704b.c(i19 << 3, 4, i18);
                        break;
                    } else {
                        break;
                    }
                case 2:
                    if (l02.r(m6, i16, i15, i17, i10)) {
                        long j11 = unsafe.getLong(m6, j10);
                        n02 = AbstractC2135c0.n0(i19 << 3);
                        o02 = AbstractC2135c0.o0(j11);
                        i11 = o02 + n02;
                        i18 += i11;
                        break;
                    } else {
                        break;
                    }
                case 3:
                    if (l02.r(m6, i16, i15, i17, i10)) {
                        long j12 = unsafe.getLong(m6, j10);
                        n02 = AbstractC2135c0.n0(i19 << 3);
                        o02 = AbstractC2135c0.o0(j12);
                        i11 = o02 + n02;
                        i18 += i11;
                        break;
                    } else {
                        break;
                    }
                case 4:
                    if (l02.r(m6, i16, i15, i17, i10)) {
                        long j13 = unsafe.getInt(m6, j10);
                        n02 = AbstractC2135c0.n0(i19 << 3);
                        o02 = AbstractC2135c0.o0(j13);
                        i11 = o02 + n02;
                        i18 += i11;
                        break;
                    } else {
                        break;
                    }
                case 5:
                    if (l02.r(m6, i16, i15, i17, i10)) {
                        i18 = AbstractC1704b.c(i19 << 3, 8, i18);
                        break;
                    } else {
                        break;
                    }
                case 6:
                    if (l02.r(m6, i16, i15, i17, i10)) {
                        i18 = AbstractC1704b.c(i19 << 3, 4, i18);
                        break;
                    } else {
                        break;
                    }
                case 7:
                    if (l02.r(m6, i16, i15, i17, i10)) {
                        i18 = AbstractC1704b.c(i19 << 3, 1, i18);
                        break;
                    } else {
                        break;
                    }
                case 8:
                    if (l02.r(m6, i16, i15, i17, i10)) {
                        int i23 = i19 << 3;
                        Object object = unsafe.getObject(m6, j10);
                        if (object instanceof V) {
                            int n08 = AbstractC2135c0.n0(i23);
                            int n = ((V) object).n();
                            i18 = AbstractC1704b.s(n, n, n08, i18);
                            break;
                        } else {
                            int n09 = AbstractC2135c0.n0(i23);
                            int b8 = AbstractC2176g1.b((String) object);
                            i18 = AbstractC1704b.s(b8, b8, n09, i18);
                            break;
                        }
                    } else {
                        break;
                    }
                case 9:
                    if (l02.r(m6, i16, i15, i17, i10)) {
                        Object object2 = unsafe.getObject(m6, j10);
                        T0 D10 = l02.D(i16);
                        C2215k0 c2215k0 = U0.f29989a;
                        int n010 = AbstractC2135c0.n0(i19 << 3);
                        int b10 = ((M) object2).b(D10);
                        i18 = AbstractC1704b.s(b10, b10, n010, i18);
                        break;
                    } else {
                        break;
                    }
                case 10:
                    if (l02.r(m6, i16, i15, i17, i10)) {
                        V v10 = (V) unsafe.getObject(m6, j10);
                        int n011 = AbstractC2135c0.n0(i19 << 3);
                        int n3 = v10.n();
                        i18 = AbstractC1704b.s(n3, n3, n011, i18);
                        break;
                    } else {
                        break;
                    }
                case 11:
                    if (l02.r(m6, i16, i15, i17, i10)) {
                        i18 = AbstractC1704b.c(unsafe.getInt(m6, j10), AbstractC2135c0.n0(i19 << 3), i18);
                        break;
                    } else {
                        break;
                    }
                case 12:
                    if (l02.r(m6, i16, i15, i17, i10)) {
                        long j14 = unsafe.getInt(m6, j10);
                        n02 = AbstractC2135c0.n0(i19 << 3);
                        o02 = AbstractC2135c0.o0(j14);
                        i11 = o02 + n02;
                        i18 += i11;
                        break;
                    } else {
                        break;
                    }
                case 13:
                    if (l02.r(m6, i16, i15, i17, i10)) {
                        i18 = AbstractC1704b.c(i19 << 3, 4, i18);
                        break;
                    } else {
                        break;
                    }
                case 14:
                    if (l02.r(m6, i16, i15, i17, i10)) {
                        i18 = AbstractC1704b.c(i19 << 3, 8, i18);
                        break;
                    } else {
                        break;
                    }
                case 15:
                    if (l02.r(m6, i16, i15, i17, i10)) {
                        int i24 = unsafe.getInt(m6, j10);
                        i18 = AbstractC1704b.c((i24 >> 31) ^ (i24 + i24), AbstractC2135c0.n0(i19 << 3), i18);
                        break;
                    } else {
                        break;
                    }
                case 16:
                    if (l02.r(m6, i16, i15, i17, i10)) {
                        long j15 = unsafe.getLong(m6, j10);
                        n02 = AbstractC2135c0.n0(i19 << 3);
                        o02 = AbstractC2135c0.o0((j15 >> 63) ^ (j15 + j15));
                        i11 = o02 + n02;
                        i18 += i11;
                        break;
                    } else {
                        break;
                    }
                case 17:
                    if (l02.r(m6, i16, i15, i17, i10)) {
                        M m8 = (M) unsafe.getObject(m6, j10);
                        T0 D11 = l02.D(i16);
                        C2215k0 c2215k02 = U0.f29989a;
                        int n012 = AbstractC2135c0.n0(i19 << 3);
                        i12 = n012 + n012;
                        b7 = m8.b(D11);
                        i11 = b7 + i12;
                        i18 += i11;
                        break;
                    } else {
                        break;
                    }
                case 18:
                    i11 = U0.l(i19, (List) unsafe.getObject(m6, j10));
                    i18 += i11;
                    break;
                case 19:
                    i11 = U0.k(i19, (List) unsafe.getObject(m6, j10));
                    i18 += i11;
                    break;
                case 20:
                    List list = (List) unsafe.getObject(m6, j10);
                    C2215k0 c2215k03 = U0.f29989a;
                    if (list.size() != 0) {
                        n03 = (AbstractC2135c0.n0(i19 << 3) * list.size()) + U0.d(list);
                        i18 += n03;
                        break;
                    }
                    n03 = 0;
                    i18 += n03;
                case 21:
                    List list2 = (List) unsafe.getObject(m6, j10);
                    C2215k0 c2215k04 = U0.f29989a;
                    size = list2.size();
                    if (size != 0) {
                        e10 = U0.e(list2);
                        n04 = AbstractC2135c0.n0(i19 << 3);
                        n05 = (n04 * size) + e10;
                        i18 += n05;
                        break;
                    }
                    n05 = 0;
                    i18 += n05;
                case 22:
                    List list3 = (List) unsafe.getObject(m6, j10);
                    C2215k0 c2215k05 = U0.f29989a;
                    size = list3.size();
                    if (size != 0) {
                        e10 = U0.h(list3);
                        n04 = AbstractC2135c0.n0(i19 << 3);
                        n05 = (n04 * size) + e10;
                        i18 += n05;
                        break;
                    }
                    n05 = 0;
                    i18 += n05;
                case 23:
                    i11 = U0.l(i19, (List) unsafe.getObject(m6, j10));
                    i18 += i11;
                    break;
                case BuildConfig.MIN_SDK_VERSION /* 24 */:
                    i11 = U0.k(i19, (List) unsafe.getObject(m6, j10));
                    i18 += i11;
                    break;
                case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                    List list4 = (List) unsafe.getObject(m6, j10);
                    C2215k0 c2215k06 = U0.f29989a;
                    int size2 = list4.size();
                    if (size2 != 0) {
                        n03 = (AbstractC2135c0.n0(i19 << 3) + 1) * size2;
                        i18 += n03;
                        break;
                    }
                    n03 = 0;
                    i18 += n03;
                case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                    List list5 = (List) unsafe.getObject(m6, j10);
                    C2215k0 c2215k07 = U0.f29989a;
                    int size3 = list5.size();
                    if (size3 != 0) {
                        n05 = AbstractC2135c0.n0(i19 << 3) * size3;
                        if (list5 instanceof B0) {
                            B0 b0 = (B0) list5;
                            for (int i25 = 0; i25 < size3; i25++) {
                                Object c2 = b0.c();
                                if (c2 instanceof V) {
                                    int n10 = ((V) c2).n();
                                    n05 = AbstractC1704b.c(n10, n10, n05);
                                } else {
                                    int b11 = AbstractC2176g1.b((String) c2);
                                    n05 = AbstractC1704b.c(b11, b11, n05);
                                }
                            }
                        } else {
                            for (int i26 = 0; i26 < size3; i26++) {
                                Object obj = list5.get(i26);
                                if (obj instanceof V) {
                                    int n11 = ((V) obj).n();
                                    n05 = AbstractC1704b.c(n11, n11, n05);
                                } else {
                                    int b12 = AbstractC2176g1.b((String) obj);
                                    n05 = AbstractC1704b.c(b12, b12, n05);
                                }
                            }
                        }
                        i18 += n05;
                        break;
                    }
                    n05 = 0;
                    i18 += n05;
                case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                    List list6 = (List) unsafe.getObject(m6, j10);
                    T0 D12 = l02.D(i16);
                    C2215k0 c2215k08 = U0.f29989a;
                    int size4 = list6.size();
                    if (size4 == 0) {
                        n06 = 0;
                    } else {
                        n06 = AbstractC2135c0.n0(i19 << 3) * size4;
                        for (int i27 = 0; i27 < size4; i27++) {
                            int b13 = ((M) list6.get(i27)).b(D12);
                            n06 = AbstractC1704b.c(b13, b13, n06);
                        }
                    }
                    i18 += n06;
                    break;
                case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                    List list7 = (List) unsafe.getObject(m6, j10);
                    C2215k0 c2215k09 = U0.f29989a;
                    int size5 = list7.size();
                    if (size5 != 0) {
                        n05 = AbstractC2135c0.n0(i19 << 3) * size5;
                        for (int i28 = 0; i28 < list7.size(); i28++) {
                            int n12 = ((V) list7.get(i28)).n();
                            n05 = AbstractC1704b.c(n12, n12, n05);
                        }
                        i18 += n05;
                        break;
                    }
                    n05 = 0;
                    i18 += n05;
                case AvailableCode.HMS_IS_SPOOF /* 29 */:
                    List list8 = (List) unsafe.getObject(m6, j10);
                    C2215k0 c2215k010 = U0.f29989a;
                    size = list8.size();
                    if (size != 0) {
                        e10 = U0.i(list8);
                        n04 = AbstractC2135c0.n0(i19 << 3);
                        n05 = (n04 * size) + e10;
                        i18 += n05;
                        break;
                    }
                    n05 = 0;
                    i18 += n05;
                case AvailableCode.USER_ALREADY_KNOWS_SERVICE_UNAVAILABLE /* 30 */:
                    List list9 = (List) unsafe.getObject(m6, j10);
                    C2215k0 c2215k011 = U0.f29989a;
                    size = list9.size();
                    if (size != 0) {
                        e10 = U0.g(list9);
                        n04 = AbstractC2135c0.n0(i19 << 3);
                        n05 = (n04 * size) + e10;
                        i18 += n05;
                        break;
                    }
                    n05 = 0;
                    i18 += n05;
                case AvailableCode.CURRENT_SHOWING_SERVICE_UNAVAILABLE /* 31 */:
                    i11 = U0.k(i19, (List) unsafe.getObject(m6, j10));
                    i18 += i11;
                    break;
                case MaterialButton.ICON_GRAVITY_TEXT_TOP /* 32 */:
                    i11 = U0.l(i19, (List) unsafe.getObject(m6, j10));
                    i18 += i11;
                    break;
                case BuildConfig.TARGET_SDK_VERSION /* 33 */:
                    List list10 = (List) unsafe.getObject(m6, j10);
                    C2215k0 c2215k012 = U0.f29989a;
                    size = list10.size();
                    if (size != 0) {
                        e10 = U0.j(list10);
                        n04 = AbstractC2135c0.n0(i19 << 3);
                        n05 = (n04 * size) + e10;
                        i18 += n05;
                        break;
                    }
                    n05 = 0;
                    i18 += n05;
                case 34:
                    List list11 = (List) unsafe.getObject(m6, j10);
                    C2215k0 c2215k013 = U0.f29989a;
                    size = list11.size();
                    if (size != 0) {
                        e10 = U0.f(list11);
                        n04 = AbstractC2135c0.n0(i19 << 3);
                        n05 = (n04 * size) + e10;
                        i18 += n05;
                        break;
                    }
                    n05 = 0;
                    i18 += n05;
                case 35:
                    List list12 = (List) unsafe.getObject(m6, j10);
                    C2215k0 c2215k014 = U0.f29989a;
                    int size6 = list12.size() * 8;
                    if (size6 > 0) {
                        i18 = AbstractC1704b.s(size6, AbstractC2135c0.n0(i19 << 3), size6, i18);
                        break;
                    } else {
                        break;
                    }
                case 36:
                    List list13 = (List) unsafe.getObject(m6, j10);
                    C2215k0 c2215k015 = U0.f29989a;
                    int size7 = list13.size() * 4;
                    if (size7 > 0) {
                        i18 = AbstractC1704b.s(size7, AbstractC2135c0.n0(i19 << 3), size7, i18);
                        break;
                    } else {
                        break;
                    }
                case 37:
                    int d7 = U0.d((List) unsafe.getObject(m6, j10));
                    if (d7 > 0) {
                        i18 = AbstractC1704b.s(d7, AbstractC2135c0.n0(i19 << 3), d7, i18);
                        break;
                    } else {
                        break;
                    }
                case 38:
                    int e11 = U0.e((List) unsafe.getObject(m6, j10));
                    if (e11 > 0) {
                        i18 = AbstractC1704b.s(e11, AbstractC2135c0.n0(i19 << 3), e11, i18);
                        break;
                    } else {
                        break;
                    }
                case 39:
                    int h6 = U0.h((List) unsafe.getObject(m6, j10));
                    if (h6 > 0) {
                        i18 = AbstractC1704b.s(h6, AbstractC2135c0.n0(i19 << 3), h6, i18);
                        break;
                    } else {
                        break;
                    }
                case 40:
                    List list14 = (List) unsafe.getObject(m6, j10);
                    C2215k0 c2215k016 = U0.f29989a;
                    int size8 = list14.size() * 8;
                    if (size8 > 0) {
                        i18 = AbstractC1704b.s(size8, AbstractC2135c0.n0(i19 << 3), size8, i18);
                        break;
                    } else {
                        break;
                    }
                case 41:
                    List list15 = (List) unsafe.getObject(m6, j10);
                    C2215k0 c2215k017 = U0.f29989a;
                    int size9 = list15.size() * 4;
                    if (size9 > 0) {
                        i18 = AbstractC1704b.s(size9, AbstractC2135c0.n0(i19 << 3), size9, i18);
                        break;
                    } else {
                        break;
                    }
                case 42:
                    List list16 = (List) unsafe.getObject(m6, j10);
                    C2215k0 c2215k018 = U0.f29989a;
                    int size10 = list16.size();
                    if (size10 > 0) {
                        i18 = AbstractC1704b.s(size10, AbstractC2135c0.n0(i19 << 3), size10, i18);
                        break;
                    } else {
                        break;
                    }
                case 43:
                    int i29 = U0.i((List) unsafe.getObject(m6, j10));
                    if (i29 > 0) {
                        i18 = AbstractC1704b.s(i29, AbstractC2135c0.n0(i19 << 3), i29, i18);
                        break;
                    } else {
                        break;
                    }
                case 44:
                    int g8 = U0.g((List) unsafe.getObject(m6, j10));
                    if (g8 > 0) {
                        i18 = AbstractC1704b.s(g8, AbstractC2135c0.n0(i19 << 3), g8, i18);
                        break;
                    } else {
                        break;
                    }
                case 45:
                    List list17 = (List) unsafe.getObject(m6, j10);
                    C2215k0 c2215k019 = U0.f29989a;
                    int size11 = list17.size() * 4;
                    if (size11 > 0) {
                        i18 = AbstractC1704b.s(size11, AbstractC2135c0.n0(i19 << 3), size11, i18);
                        break;
                    } else {
                        break;
                    }
                case 46:
                    List list18 = (List) unsafe.getObject(m6, j10);
                    C2215k0 c2215k020 = U0.f29989a;
                    int size12 = list18.size() * 8;
                    if (size12 > 0) {
                        i18 = AbstractC1704b.s(size12, AbstractC2135c0.n0(i19 << 3), size12, i18);
                        break;
                    } else {
                        break;
                    }
                case 47:
                    int j16 = U0.j((List) unsafe.getObject(m6, j10));
                    if (j16 > 0) {
                        i18 = AbstractC1704b.s(j16, AbstractC2135c0.n0(i19 << 3), j16, i18);
                        break;
                    } else {
                        break;
                    }
                case 48:
                    int f6 = U0.f((List) unsafe.getObject(m6, j10));
                    if (f6 > 0) {
                        i18 = AbstractC1704b.s(f6, AbstractC2135c0.n0(i19 << 3), f6, i18);
                        break;
                    } else {
                        break;
                    }
                case 49:
                    List list19 = (List) unsafe.getObject(m6, j10);
                    T0 D13 = l02.D(i16);
                    C2215k0 c2215k021 = U0.f29989a;
                    int size13 = list19.size();
                    if (size13 == 0) {
                        i13 = 0;
                    } else {
                        i13 = 0;
                        for (int i30 = 0; i30 < size13; i30++) {
                            M m10 = (M) list19.get(i30);
                            int n013 = AbstractC2135c0.n0(i19 << 3);
                            i13 += m10.b(D13) + n013 + n013;
                        }
                    }
                    i18 += i13;
                    break;
                case 50:
                    G0 g02 = (G0) unsafe.getObject(m6, j10);
                    F0 f02 = (F0) l02.E(i16);
                    if (!g02.isEmpty()) {
                        n05 = 0;
                        for (Map.Entry entry : g02.entrySet()) {
                            n05 += f02.c(i19, entry.getKey(), entry.getValue());
                        }
                        i18 += n05;
                        break;
                    }
                    n05 = 0;
                    i18 += n05;
                case 51:
                    if (l02.u(i19, i16, m6)) {
                        i18 = AbstractC1704b.c(i19 << 3, 8, i18);
                        break;
                    } else {
                        break;
                    }
                case 52:
                    if (l02.u(i19, i16, m6)) {
                        i18 = AbstractC1704b.c(i19 << 3, 4, i18);
                        break;
                    } else {
                        break;
                    }
                case 53:
                    if (l02.u(i19, i16, m6)) {
                        long p10 = p(j10, m6);
                        n07 = AbstractC2135c0.n0(i19 << 3);
                        o03 = AbstractC2135c0.o0(p10);
                        i18 += o03 + n07;
                        break;
                    } else {
                        break;
                    }
                case 54:
                    if (l02.u(i19, i16, m6)) {
                        long p11 = p(j10, m6);
                        n07 = AbstractC2135c0.n0(i19 << 3);
                        o03 = AbstractC2135c0.o0(p11);
                        i18 += o03 + n07;
                        break;
                    } else {
                        break;
                    }
                case 55:
                    if (l02.u(i19, i16, m6)) {
                        long o3 = o(j10, m6);
                        n07 = AbstractC2135c0.n0(i19 << 3);
                        o03 = AbstractC2135c0.o0(o3);
                        i18 += o03 + n07;
                        break;
                    } else {
                        break;
                    }
                case 56:
                    if (l02.u(i19, i16, m6)) {
                        i18 = AbstractC1704b.c(i19 << 3, 8, i18);
                        break;
                    } else {
                        break;
                    }
                case 57:
                    if (l02.u(i19, i16, m6)) {
                        i18 = AbstractC1704b.c(i19 << 3, 4, i18);
                        break;
                    } else {
                        break;
                    }
                case 58:
                    if (l02.u(i19, i16, m6)) {
                        i18 = AbstractC1704b.c(i19 << 3, 1, i18);
                        break;
                    } else {
                        break;
                    }
                case 59:
                    if (l02.u(i19, i16, m6)) {
                        int i31 = i19 << 3;
                        Object object3 = unsafe.getObject(m6, j10);
                        if (object3 instanceof V) {
                            int n014 = AbstractC2135c0.n0(i31);
                            int n13 = ((V) object3).n();
                            i18 = AbstractC1704b.s(n13, n13, n014, i18);
                            break;
                        } else {
                            int n015 = AbstractC2135c0.n0(i31);
                            int b14 = AbstractC2176g1.b((String) object3);
                            i18 = AbstractC1704b.s(b14, b14, n015, i18);
                            break;
                        }
                    } else {
                        break;
                    }
                case 60:
                    if (l02.u(i19, i16, m6)) {
                        Object object4 = unsafe.getObject(m6, j10);
                        T0 D14 = l02.D(i16);
                        C2215k0 c2215k022 = U0.f29989a;
                        int n016 = AbstractC2135c0.n0(i19 << 3);
                        int b15 = ((M) object4).b(D14);
                        i18 = AbstractC1704b.s(b15, b15, n016, i18);
                        break;
                    } else {
                        break;
                    }
                case 61:
                    if (l02.u(i19, i16, m6)) {
                        V v11 = (V) unsafe.getObject(m6, j10);
                        int n017 = AbstractC2135c0.n0(i19 << 3);
                        int n14 = v11.n();
                        i18 = AbstractC1704b.s(n14, n14, n017, i18);
                        break;
                    } else {
                        break;
                    }
                case 62:
                    if (l02.u(i19, i16, m6)) {
                        i18 = AbstractC1704b.c(o(j10, m6), AbstractC2135c0.n0(i19 << 3), i18);
                        break;
                    } else {
                        break;
                    }
                case 63:
                    if (l02.u(i19, i16, m6)) {
                        long o10 = o(j10, m6);
                        n07 = AbstractC2135c0.n0(i19 << 3);
                        o03 = AbstractC2135c0.o0(o10);
                        i18 += o03 + n07;
                        break;
                    } else {
                        break;
                    }
                case 64:
                    if (l02.u(i19, i16, m6)) {
                        i18 = AbstractC1704b.c(i19 << 3, 4, i18);
                        break;
                    } else {
                        break;
                    }
                case 65:
                    if (l02.u(i19, i16, m6)) {
                        i18 = AbstractC1704b.c(i19 << 3, 8, i18);
                        break;
                    } else {
                        break;
                    }
                case 66:
                    if (l02.u(i19, i16, m6)) {
                        int o11 = o(j10, m6);
                        i18 = AbstractC1704b.c((o11 >> 31) ^ (o11 + o11), AbstractC2135c0.n0(i19 << 3), i18);
                        break;
                    } else {
                        break;
                    }
                case 67:
                    if (l02.u(i19, i16, m6)) {
                        long p12 = p(j10, m6);
                        n07 = AbstractC2135c0.n0(i19 << 3);
                        o03 = AbstractC2135c0.o0((p12 >> 63) ^ (p12 + p12));
                        i18 += o03 + n07;
                        break;
                    } else {
                        break;
                    }
                case 68:
                    if (l02.u(i19, i16, m6)) {
                        M m11 = (M) unsafe.getObject(m6, j10);
                        T0 D15 = l02.D(i16);
                        C2215k0 c2215k023 = U0.f29989a;
                        int n018 = AbstractC2135c0.n0(i19 << 3);
                        i12 = n018 + n018;
                        b7 = m11.b(D15);
                        i11 = b7 + i12;
                        i18 += i11;
                        break;
                    } else {
                        break;
                    }
            }
            i16 += 3;
            l02 = this;
            m6 = m;
            i14 = 1048575;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:153:0x01d1, code lost:
    
        continue;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x021d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x01d1 A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.measurement.T0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean j(com.google.android.gms.internal.measurement.AbstractC2245n0 r10, com.google.android.gms.internal.measurement.AbstractC2245n0 r11) {
        /*
            Method dump skipped, instructions count: 686
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.L0.j(com.google.android.gms.internal.measurement.n0, com.google.android.gms.internal.measurement.n0):boolean");
    }

    public final int k(int i10) {
        return this.f29800a[i10 + 1];
    }

    public final boolean q(AbstractC2245n0 abstractC2245n0, AbstractC2245n0 abstractC2245n02, int i10) {
        return s(i10, abstractC2245n0) == s(i10, abstractC2245n02);
    }

    public final boolean r(Object obj, int i10, int i11, int i12, int i13) {
        return i11 == 1048575 ? s(i10, obj) : (i12 & i13) != 0;
    }

    public final boolean s(int i10, Object obj) {
        int i11 = this.f29800a[i10 + 2];
        long j10 = i11 & 1048575;
        if (j10 == 1048575) {
            int k10 = k(i10);
            long j11 = k10 & 1048575;
            switch (l(k10)) {
                case 0:
                    if (Double.doubleToRawLongBits(AbstractC2156e1.f30193c.i(j11, obj)) == 0) {
                        return false;
                    }
                    break;
                case 1:
                    if (Float.floatToRawIntBits(AbstractC2156e1.f30193c.f(j11, obj)) == 0) {
                        return false;
                    }
                    break;
                case 2:
                    if (AbstractC2156e1.g(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 3:
                    if (AbstractC2156e1.g(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 4:
                    if (AbstractC2156e1.e(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 5:
                    if (AbstractC2156e1.g(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 6:
                    if (AbstractC2156e1.e(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 7:
                    return AbstractC2156e1.f30193c.b(j11, obj);
                case 8:
                    Object i12 = AbstractC2156e1.i(j11, obj);
                    if (i12 instanceof String) {
                        if (((String) i12).isEmpty()) {
                            return false;
                        }
                    } else {
                        if (!(i12 instanceof V)) {
                            throw new IllegalArgumentException();
                        }
                        if (V.f30011b.equals(i12)) {
                            return false;
                        }
                    }
                    break;
                case 9:
                    if (AbstractC2156e1.i(j11, obj) == null) {
                        return false;
                    }
                    break;
                case 10:
                    if (V.f30011b.equals(AbstractC2156e1.i(j11, obj))) {
                        return false;
                    }
                    break;
                case 11:
                    if (AbstractC2156e1.e(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 12:
                    if (AbstractC2156e1.e(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 13:
                    if (AbstractC2156e1.e(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 14:
                    if (AbstractC2156e1.g(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 15:
                    if (AbstractC2156e1.e(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 16:
                    if (AbstractC2156e1.g(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 17:
                    if (AbstractC2156e1.i(j11, obj) == null) {
                        return false;
                    }
                    break;
                default:
                    throw new IllegalArgumentException();
            }
        } else if (((1 << (i11 >>> 20)) & AbstractC2156e1.e(j10, obj)) == 0) {
            return false;
        }
        return true;
    }

    public final void t(int i10, Object obj) {
        int i11 = this.f29800a[i10 + 2];
        long j10 = 1048575 & i11;
        if (j10 == 1048575) {
            return;
        }
        AbstractC2156e1.f(j10, (1 << (i11 >>> 20)) | AbstractC2156e1.e(j10, obj), obj);
    }

    public final boolean u(int i10, int i11, Object obj) {
        return AbstractC2156e1.e((long) (this.f29800a[i11 + 2] & 1048575), obj) == i10;
    }

    public final void v(int i10, int i11, Object obj) {
        AbstractC2156e1.f(this.f29800a[i11 + 2] & 1048575, i10, obj);
    }

    public final int w(int i10, int i11) {
        int[] iArr = this.f29800a;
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

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    public final int y(java.lang.Object r37, byte[] r38, int r39, int r40, int r41, com.google.android.gms.internal.measurement.P r42) {
        /*
            Method dump skipped, instructions count: 3712
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.L0.y(java.lang.Object, byte[], int, int, int, com.google.android.gms.internal.measurement.P):int");
    }
}
