package com.google.android.recaptcha.internal;

import Ak.C0111h;
import R1.AbstractC0752d0;
import com.fingerprintjs.android.fpjs_pro.AbstractC1704b;
import com.google.android.material.button.MaterialButton;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.oppwa.mobile.connect.BuildConfig;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* renamed from: com.google.android.recaptcha.internal.n0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2491n0 implements InterfaceC2580x0 {

    /* renamed from: k, reason: collision with root package name */
    public static final int[] f32526k = new int[0];

    /* renamed from: l, reason: collision with root package name */
    public static final Unsafe f32527l = I0.h();

    /* renamed from: a, reason: collision with root package name */
    public final int[] f32528a;

    /* renamed from: b, reason: collision with root package name */
    public final Object[] f32529b;

    /* renamed from: c, reason: collision with root package name */
    public final int f32530c;

    /* renamed from: d, reason: collision with root package name */
    public final int f32531d;

    /* renamed from: e, reason: collision with root package name */
    public final AbstractC2552u f32532e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f32533f;

    /* renamed from: g, reason: collision with root package name */
    public final int[] f32534g;

    /* renamed from: h, reason: collision with root package name */
    public final int f32535h;

    /* renamed from: i, reason: collision with root package name */
    public final int f32536i;

    /* renamed from: j, reason: collision with root package name */
    public final P f32537j;

    public C2491n0(int[] iArr, Object[] objArr, int i10, int i11, AbstractC2552u abstractC2552u, int[] iArr2, int i12, int i13, P p10, P p11) {
        this.f32528a = iArr;
        this.f32529b = objArr;
        this.f32530c = i10;
        this.f32531d = i11;
        this.f32533f = abstractC2552u instanceof T;
        this.f32534g = iArr2;
        this.f32535h = i12;
        this.f32536i = i13;
        this.f32537j = p10;
        this.f32532e = abstractC2552u;
    }

    public static int l(int i10) {
        return (i10 >>> 20) & 255;
    }

    public static boolean m(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof T) {
            return ((T) obj).v();
        }
        return true;
    }

    public static void n(Object obj) {
        if (!m(obj)) {
            throw new IllegalArgumentException("Mutating immutable message: ".concat(String.valueOf(obj)));
        }
    }

    public static int o(long j10, Object obj) {
        return ((Integer) I0.f(j10, obj)).intValue();
    }

    public static long p(long j10, Object obj) {
        return ((Long) I0.f(j10, obj)).longValue();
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
    public static com.google.android.recaptcha.internal.C2491n0 y(com.google.android.recaptcha.internal.C2553u0 r35, com.google.android.recaptcha.internal.P r36, com.google.android.recaptcha.internal.P r37) {
        /*
            Method dump skipped, instructions count: 1042
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.recaptcha.internal.C2491n0.y(com.google.android.recaptcha.internal.u0, com.google.android.recaptcha.internal.P, com.google.android.recaptcha.internal.P):com.google.android.recaptcha.internal.n0");
    }

    public static Field z(String str, Class cls) {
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

    public final void A(int i10, Object obj, Object obj2) {
        if (s(i10, obj2)) {
            int k10 = k(i10) & 1048575;
            Unsafe unsafe = f32527l;
            long j10 = k10;
            Object object = unsafe.getObject(obj2, j10);
            if (object == null) {
                int i11 = this.f32528a[i10];
                String obj3 = obj2.toString();
                StringBuilder sb2 = new StringBuilder(String.valueOf(i11).length() + 38 + obj3.length());
                sb2.append("Source subfield ");
                sb2.append(i11);
                sb2.append(" is present but null: ");
                sb2.append(obj3);
                throw new IllegalStateException(sb2.toString());
            }
            InterfaceC2580x0 C9 = C(i10);
            if (!s(i10, obj)) {
                if (m(object)) {
                    T b7 = C9.b();
                    C9.a(b7, object);
                    unsafe.putObject(obj, j10, b7);
                } else {
                    unsafe.putObject(obj, j10, object);
                }
                t(i10, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, j10);
            if (!m(object2)) {
                T b8 = C9.b();
                C9.a(b8, object2);
                unsafe.putObject(obj, j10, b8);
                object2 = b8;
            }
            C9.a(object2, object);
        }
    }

    public final void B(int i10, Object obj, Object obj2) {
        int[] iArr = this.f32528a;
        int i11 = iArr[i10];
        if (u(i11, i10, obj2)) {
            int k10 = k(i10) & 1048575;
            Unsafe unsafe = f32527l;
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
            InterfaceC2580x0 C9 = C(i10);
            if (!u(i11, i10, obj)) {
                if (m(object)) {
                    T b7 = C9.b();
                    C9.a(b7, object);
                    unsafe.putObject(obj, j10, b7);
                } else {
                    unsafe.putObject(obj, j10, object);
                }
                v(i11, i10, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, j10);
            if (!m(object2)) {
                T b8 = C9.b();
                C9.a(b8, object2);
                unsafe.putObject(obj, j10, b8);
                object2 = b8;
            }
            C9.a(object2, object);
        }
    }

    public final InterfaceC2580x0 C(int i10) {
        int i11 = i10 / 3;
        int i12 = i11 + i11;
        Object[] objArr = this.f32529b;
        InterfaceC2580x0 interfaceC2580x0 = (InterfaceC2580x0) objArr[i12];
        if (interfaceC2580x0 != null) {
            return interfaceC2580x0;
        }
        InterfaceC2580x0 a2 = C2535s0.f32620c.a((Class) objArr[i12 + 1]);
        objArr[i12] = a2;
        return a2;
    }

    public final Object D(int i10) {
        int i11 = i10 / 3;
        return this.f32529b[i11 + i11];
    }

    public final U1 E(int i10) {
        int i11 = i10 / 3;
        return (U1) this.f32529b[i11 + i11 + 1];
    }

    public final Object F(int i10, Object obj) {
        InterfaceC2580x0 C9 = C(i10);
        int k10 = k(i10) & 1048575;
        if (!s(i10, obj)) {
            return C9.b();
        }
        Object object = f32527l.getObject(obj, k10);
        if (m(object)) {
            return object;
        }
        T b7 = C9.b();
        if (object != null) {
            C9.a(b7, object);
        }
        return b7;
    }

    public final void G(int i10, Object obj, Object obj2) {
        f32527l.putObject(obj, k(i10) & 1048575, obj2);
        t(i10, obj);
    }

    public final Object H(int i10, int i11, Object obj) {
        InterfaceC2580x0 C9 = C(i11);
        if (!u(i10, i11, obj)) {
            return C9.b();
        }
        Object object = f32527l.getObject(obj, k(i11) & 1048575);
        if (m(object)) {
            return object;
        }
        T b7 = C9.b();
        if (object != null) {
            C9.a(b7, object);
        }
        return b7;
    }

    public final void I(Object obj, int i10, Object obj2, int i11) {
        f32527l.putObject(obj, k(i11) & 1048575, obj2);
        v(i10, i11, obj);
    }

    public final void J(int i10, Object obj, Object obj2) {
        int i11 = this.f32528a[i10];
        Object f6 = I0.f(k(i10) & 1048575, obj);
        if (f6 == null || E(i10) == null) {
            return;
        }
        D(i10).getClass();
        throw new ClassCastException();
    }

    public final void K(int i10, Ac.h hVar, Object obj) {
        AbstractC0752d0 abstractC0752d0 = (AbstractC0752d0) hVar.f749e;
        long j10 = i10 & 1048575;
        if ((536870912 & i10) != 0) {
            hVar.z(2);
            I0.g(j10, obj, abstractC0752d0.A());
        } else if (!this.f32533f) {
            I0.g(j10, obj, hVar.G());
        } else {
            hVar.z(2);
            I0.g(j10, obj, abstractC0752d0.z());
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.google.android.recaptcha.internal.InterfaceC2580x0
    public final void a(Object obj, Object obj2) {
        Object obj3;
        n(obj);
        obj2.getClass();
        int i10 = 0;
        while (true) {
            int[] iArr = this.f32528a;
            if (i10 >= iArr.length) {
                AbstractC2589y0.b(obj, obj2);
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
                        H0 h02 = I0.f31775c;
                        obj3 = obj;
                        h02.f(obj3, j10, h02.e(j10, obj2));
                        t(i10, obj3);
                        break;
                    }
                    obj3 = obj;
                    break;
                case 1:
                    if (s(i10, obj2)) {
                        H0 h03 = I0.f31775c;
                        h03.d(obj, j10, h03.c(j10, obj2));
                        t(i10, obj);
                    }
                    obj3 = obj;
                    break;
                case 2:
                    if (s(i10, obj2)) {
                        I0.e(obj, j10, I0.d(j10, obj2));
                        t(i10, obj);
                    }
                    obj3 = obj;
                    break;
                case 3:
                    if (s(i10, obj2)) {
                        I0.e(obj, j10, I0.d(j10, obj2));
                        t(i10, obj);
                    }
                    obj3 = obj;
                    break;
                case 4:
                    if (s(i10, obj2)) {
                        I0.c(j10, I0.b(j10, obj2), obj);
                        t(i10, obj);
                    }
                    obj3 = obj;
                    break;
                case 5:
                    if (s(i10, obj2)) {
                        I0.e(obj, j10, I0.d(j10, obj2));
                        t(i10, obj);
                    }
                    obj3 = obj;
                    break;
                case 6:
                    if (s(i10, obj2)) {
                        I0.c(j10, I0.b(j10, obj2), obj);
                        t(i10, obj);
                    }
                    obj3 = obj;
                    break;
                case 7:
                    if (s(i10, obj2)) {
                        H0 h04 = I0.f31775c;
                        h04.b(obj, j10, h04.a(j10, obj2));
                        t(i10, obj);
                    }
                    obj3 = obj;
                    break;
                case 8:
                    if (s(i10, obj2)) {
                        I0.g(j10, obj, I0.f(j10, obj2));
                        t(i10, obj);
                    }
                    obj3 = obj;
                    break;
                case 9:
                    A(i10, obj, obj2);
                    obj3 = obj;
                    break;
                case 10:
                    if (s(i10, obj2)) {
                        I0.g(j10, obj, I0.f(j10, obj2));
                        t(i10, obj);
                    }
                    obj3 = obj;
                    break;
                case 11:
                    if (s(i10, obj2)) {
                        I0.c(j10, I0.b(j10, obj2), obj);
                        t(i10, obj);
                    }
                    obj3 = obj;
                    break;
                case 12:
                    if (s(i10, obj2)) {
                        I0.c(j10, I0.b(j10, obj2), obj);
                        t(i10, obj);
                    }
                    obj3 = obj;
                    break;
                case 13:
                    if (s(i10, obj2)) {
                        I0.c(j10, I0.b(j10, obj2), obj);
                        t(i10, obj);
                    }
                    obj3 = obj;
                    break;
                case 14:
                    if (s(i10, obj2)) {
                        I0.e(obj, j10, I0.d(j10, obj2));
                        t(i10, obj);
                    }
                    obj3 = obj;
                    break;
                case 15:
                    if (s(i10, obj2)) {
                        I0.c(j10, I0.b(j10, obj2), obj);
                        t(i10, obj);
                    }
                    obj3 = obj;
                    break;
                case 16:
                    if (s(i10, obj2)) {
                        I0.e(obj, j10, I0.d(j10, obj2));
                        t(i10, obj);
                    }
                    obj3 = obj;
                    break;
                case 17:
                    A(i10, obj, obj2);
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
                    Z z5 = (Z) I0.f(j10, obj);
                    Z z6 = (Z) I0.f(j10, obj2);
                    int size = z5.size();
                    int size2 = z6.size();
                    if (size > 0 && size2 > 0) {
                        if (!((AbstractC2561v) z5).f32686a) {
                            z5 = z5.h(size2 + size);
                        }
                        z5.addAll(z6);
                    }
                    if (size > 0) {
                        z6 = z5;
                    }
                    I0.g(j10, obj, z6);
                    obj3 = obj;
                    break;
                case 50:
                    P p10 = AbstractC2589y0.f32819a;
                    I0.g(j10, obj, P.n(I0.f(j10, obj), I0.f(j10, obj2)));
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
                        I0.g(j10, obj, I0.f(j10, obj2));
                        v(i12, i10, obj);
                    }
                    obj3 = obj;
                    break;
                case 60:
                    B(i10, obj, obj2);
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
                        I0.g(j10, obj, I0.f(j10, obj2));
                        v(i12, i10, obj);
                    }
                    obj3 = obj;
                    break;
                case 68:
                    B(i10, obj, obj2);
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

    @Override // com.google.android.recaptcha.internal.InterfaceC2580x0
    public final T b() {
        return ((T) this.f32532e).h();
    }

    @Override // com.google.android.recaptcha.internal.InterfaceC2580x0
    public final boolean c(Object obj) {
        int i10;
        int i11;
        int i12 = 0;
        int i13 = 0;
        int i14 = 1048575;
        while (i12 < this.f32535h) {
            int i15 = this.f32534g[i12];
            int k10 = k(i15);
            int[] iArr = this.f32528a;
            int i16 = iArr[i15 + 2];
            int i17 = i16 & 1048575;
            int i18 = 1 << (i16 >>> 20);
            if (i17 != i14) {
                if (i17 != 1048575) {
                    i13 = f32527l.getInt(obj, i17);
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
                    if (r(obj2, i15, i10, i11, i18) && !C(i15).c(I0.f(k10 & 1048575, obj2))) {
                    }
                    i12++;
                    obj = obj2;
                    i14 = i10;
                    i13 = i11;
                } else {
                    if (l10 != 27) {
                        if (l10 == 60 || l10 == 68) {
                            if (u(iArr[i15], i15, obj2) && !C(i15).c(I0.f(k10 & 1048575, obj2))) {
                            }
                        } else if (l10 != 49) {
                            if (l10 == 50 && !((C2455j0) I0.f(k10 & 1048575, obj2)).isEmpty()) {
                                D(i15).getClass();
                                throw new ClassCastException();
                            }
                        }
                        i12++;
                        obj = obj2;
                        i14 = i10;
                        i13 = i11;
                    }
                    List list = (List) I0.f(k10 & 1048575, obj2);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        InterfaceC2580x0 C9 = C(i15);
                        for (int i19 = 0; i19 < list.size(); i19++) {
                            if (C9.c(list.get(i19))) {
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

    @Override // com.google.android.recaptcha.internal.InterfaceC2580x0
    public final void d(Object obj) {
        if (!m(obj)) {
            return;
        }
        if (obj instanceof T) {
            T t9 = (T) obj;
            t9.k();
            t9.zzb = 0;
            t9.g();
        }
        int i10 = 0;
        while (true) {
            int[] iArr = this.f32528a;
            if (i10 >= iArr.length) {
                D0 d02 = ((T) obj).zzc;
                if (d02.f31583e) {
                    d02.f31583e = false;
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
                            AbstractC2561v abstractC2561v = (AbstractC2561v) ((Z) I0.f(j10, obj));
                            if (!abstractC2561v.f32686a) {
                                break;
                            } else {
                                abstractC2561v.f32686a = false;
                                break;
                            }
                        case 50:
                            Unsafe unsafe = f32527l;
                            Object object = unsafe.getObject(obj, j10);
                            if (object == null) {
                                break;
                            } else {
                                ((C2455j0) object).f32414a = false;
                                unsafe.putObject(obj, j10, object);
                                break;
                            }
                    }
                } else if (u(iArr[i10], i10, obj)) {
                    C(i10).d(f32527l.getObject(obj, j10));
                }
                i10 += 3;
            }
            if (s(i10, obj)) {
                C(i10).d(f32527l.getObject(obj, j10));
            }
            i10 += 3;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:153:0x01d1, code lost:
    
        continue;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x021d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x01d1 A[SYNTHETIC] */
    @Override // com.google.android.recaptcha.internal.InterfaceC2580x0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean e(com.google.android.recaptcha.internal.T r10, com.google.android.recaptcha.internal.T r11) {
        /*
            Method dump skipped, instructions count: 686
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.recaptcha.internal.C2491n0.e(com.google.android.recaptcha.internal.T, com.google.android.recaptcha.internal.T):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0710 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x071c  */
    /* JADX WARN: Removed duplicated region for block: B:35:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0702 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.google.android.recaptcha.internal.InterfaceC2580x0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void f(java.lang.Object r26, Ac.h r27, com.google.android.recaptcha.internal.M r28) {
        /*
            Method dump skipped, instructions count: 1990
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.recaptcha.internal.C2491n0.f(java.lang.Object, Ac.h, com.google.android.recaptcha.internal.M):void");
    }

    @Override // com.google.android.recaptcha.internal.InterfaceC2580x0
    public final int g(AbstractC2552u abstractC2552u) {
        int i10;
        int c0;
        int d02;
        int i11;
        int i12;
        int e10;
        int c02;
        int size;
        int t9;
        int c03;
        int c04;
        int c05;
        int i13;
        int c06;
        int d03;
        C2491n0 c2491n0 = this;
        AbstractC2552u abstractC2552u2 = abstractC2552u;
        Unsafe unsafe = f32527l;
        int i14 = 1048575;
        int i15 = 1048575;
        int i16 = 0;
        int i17 = 0;
        int i18 = 0;
        while (true) {
            int[] iArr = c2491n0.f32528a;
            if (i16 >= iArr.length) {
                return ((T) abstractC2552u).zzc.c() + i18;
            }
            int k10 = c2491n0.k(i16);
            int l10 = l(k10);
            int i19 = iArr[i16];
            int i20 = iArr[i16 + 2];
            int i21 = i20 & i14;
            if (l10 <= 17) {
                if (i21 != i15) {
                    i17 = i21 == i14 ? 0 : unsafe.getInt(abstractC2552u2, i21);
                    i15 = i21;
                }
                i10 = 1 << (i20 >>> 20);
            } else {
                i10 = 0;
            }
            int i22 = k10 & i14;
            if (l10 >= N.f31858b.f31862a) {
                N.f31859c.getClass();
            }
            long j10 = i22;
            switch (l10) {
                case 0:
                    if (c2491n0.r(abstractC2552u2, i16, i15, i17, i10)) {
                        i18 = AbstractC1704b.r(i19 << 3, 8, i18);
                    }
                    i16 += 3;
                    c2491n0 = this;
                    abstractC2552u2 = abstractC2552u;
                    i14 = 1048575;
                case 1:
                    if (c2491n0.r(abstractC2552u2, i16, i15, i17, i10)) {
                        i18 = AbstractC1704b.r(i19 << 3, 4, i18);
                    }
                    i16 += 3;
                    c2491n0 = this;
                    abstractC2552u2 = abstractC2552u;
                    i14 = 1048575;
                case 2:
                    if (c2491n0.r(abstractC2552u2, i16, i15, i17, i10)) {
                        long j11 = unsafe.getLong(abstractC2552u2, j10);
                        c0 = C0111h.c0(i19 << 3);
                        d02 = C0111h.d0(j11);
                        i11 = d02 + c0;
                        i18 += i11;
                        i16 += 3;
                        c2491n0 = this;
                        abstractC2552u2 = abstractC2552u;
                        i14 = 1048575;
                    } else {
                        i16 += 3;
                        c2491n0 = this;
                        abstractC2552u2 = abstractC2552u;
                        i14 = 1048575;
                    }
                case 3:
                    if (c2491n0.r(abstractC2552u2, i16, i15, i17, i10)) {
                        long j12 = unsafe.getLong(abstractC2552u2, j10);
                        c0 = C0111h.c0(i19 << 3);
                        d02 = C0111h.d0(j12);
                        i11 = d02 + c0;
                        i18 += i11;
                        i16 += 3;
                        c2491n0 = this;
                        abstractC2552u2 = abstractC2552u;
                        i14 = 1048575;
                    } else {
                        i16 += 3;
                        c2491n0 = this;
                        abstractC2552u2 = abstractC2552u;
                        i14 = 1048575;
                    }
                case 4:
                    if (c2491n0.r(abstractC2552u2, i16, i15, i17, i10)) {
                        long j13 = unsafe.getInt(abstractC2552u2, j10);
                        c0 = C0111h.c0(i19 << 3);
                        d02 = C0111h.d0(j13);
                        i11 = d02 + c0;
                        i18 += i11;
                        i16 += 3;
                        c2491n0 = this;
                        abstractC2552u2 = abstractC2552u;
                        i14 = 1048575;
                    } else {
                        i16 += 3;
                        c2491n0 = this;
                        abstractC2552u2 = abstractC2552u;
                        i14 = 1048575;
                    }
                case 5:
                    if (c2491n0.r(abstractC2552u2, i16, i15, i17, i10)) {
                        i18 = AbstractC1704b.r(i19 << 3, 8, i18);
                    }
                    i16 += 3;
                    c2491n0 = this;
                    abstractC2552u2 = abstractC2552u;
                    i14 = 1048575;
                case 6:
                    if (c2491n0.r(abstractC2552u2, i16, i15, i17, i10)) {
                        i18 = AbstractC1704b.r(i19 << 3, 4, i18);
                    }
                    i16 += 3;
                    c2491n0 = this;
                    abstractC2552u2 = abstractC2552u;
                    i14 = 1048575;
                case 7:
                    if (c2491n0.r(abstractC2552u2, i16, i15, i17, i10)) {
                        i18 = AbstractC1704b.r(i19 << 3, 1, i18);
                    }
                    i16 += 3;
                    c2491n0 = this;
                    abstractC2552u2 = abstractC2552u;
                    i14 = 1048575;
                case 8:
                    if (c2491n0.r(abstractC2552u2, i16, i15, i17, i10)) {
                        int i23 = i19 << 3;
                        Object object = unsafe.getObject(abstractC2552u2, j10);
                        if (object instanceof E) {
                            int c07 = C0111h.c0(i23);
                            int s6 = ((E) object).s();
                            i18 = AbstractC1704b.v(s6, s6, c07, i18);
                        } else {
                            int c08 = C0111h.c0(i23);
                            int i24 = K0.f31801a;
                            int k11 = M6.k((String) object);
                            i18 = AbstractC1704b.v(k11, k11, c08, i18);
                        }
                    }
                    i16 += 3;
                    c2491n0 = this;
                    abstractC2552u2 = abstractC2552u;
                    i14 = 1048575;
                case 9:
                    if (c2491n0.r(abstractC2552u2, i16, i15, i17, i10)) {
                        Object object2 = unsafe.getObject(abstractC2552u2, j10);
                        InterfaceC2580x0 C9 = c2491n0.C(i16);
                        P p10 = AbstractC2589y0.f32819a;
                        int c09 = C0111h.c0(i19 << 3);
                        int e11 = ((AbstractC2552u) object2).e(C9);
                        i18 = AbstractC1704b.v(e11, e11, c09, i18);
                    }
                    i16 += 3;
                    c2491n0 = this;
                    abstractC2552u2 = abstractC2552u;
                    i14 = 1048575;
                case 10:
                    if (c2491n0.r(abstractC2552u2, i16, i15, i17, i10)) {
                        E e12 = (E) unsafe.getObject(abstractC2552u2, j10);
                        int c010 = C0111h.c0(i19 << 3);
                        int s10 = e12.s();
                        i18 = AbstractC1704b.v(s10, s10, c010, i18);
                    }
                    i16 += 3;
                    c2491n0 = this;
                    abstractC2552u2 = abstractC2552u;
                    i14 = 1048575;
                case 11:
                    if (c2491n0.r(abstractC2552u2, i16, i15, i17, i10)) {
                        i18 = AbstractC1704b.r(unsafe.getInt(abstractC2552u2, j10), C0111h.c0(i19 << 3), i18);
                    }
                    i16 += 3;
                    c2491n0 = this;
                    abstractC2552u2 = abstractC2552u;
                    i14 = 1048575;
                case 12:
                    if (c2491n0.r(abstractC2552u2, i16, i15, i17, i10)) {
                        long j14 = unsafe.getInt(abstractC2552u2, j10);
                        c0 = C0111h.c0(i19 << 3);
                        d02 = C0111h.d0(j14);
                        i11 = d02 + c0;
                        i18 += i11;
                        i16 += 3;
                        c2491n0 = this;
                        abstractC2552u2 = abstractC2552u;
                        i14 = 1048575;
                    } else {
                        i16 += 3;
                        c2491n0 = this;
                        abstractC2552u2 = abstractC2552u;
                        i14 = 1048575;
                    }
                case 13:
                    if (c2491n0.r(abstractC2552u2, i16, i15, i17, i10)) {
                        i18 = AbstractC1704b.r(i19 << 3, 4, i18);
                    }
                    i16 += 3;
                    c2491n0 = this;
                    abstractC2552u2 = abstractC2552u;
                    i14 = 1048575;
                case 14:
                    if (c2491n0.r(abstractC2552u2, i16, i15, i17, i10)) {
                        i18 = AbstractC1704b.r(i19 << 3, 8, i18);
                    }
                    i16 += 3;
                    c2491n0 = this;
                    abstractC2552u2 = abstractC2552u;
                    i14 = 1048575;
                case 15:
                    if (c2491n0.r(abstractC2552u2, i16, i15, i17, i10)) {
                        int i25 = unsafe.getInt(abstractC2552u2, j10);
                        i18 = AbstractC1704b.r((i25 >> 31) ^ (i25 + i25), C0111h.c0(i19 << 3), i18);
                    }
                    i16 += 3;
                    c2491n0 = this;
                    abstractC2552u2 = abstractC2552u;
                    i14 = 1048575;
                case 16:
                    if (c2491n0.r(abstractC2552u2, i16, i15, i17, i10)) {
                        long j15 = unsafe.getLong(abstractC2552u2, j10);
                        c0 = C0111h.c0(i19 << 3);
                        d02 = C0111h.d0((j15 >> 63) ^ (j15 + j15));
                        i11 = d02 + c0;
                        i18 += i11;
                        i16 += 3;
                        c2491n0 = this;
                        abstractC2552u2 = abstractC2552u;
                        i14 = 1048575;
                    } else {
                        i16 += 3;
                        c2491n0 = this;
                        abstractC2552u2 = abstractC2552u;
                        i14 = 1048575;
                    }
                case 17:
                    if (c2491n0.r(abstractC2552u2, i16, i15, i17, i10)) {
                        AbstractC2552u abstractC2552u3 = (AbstractC2552u) unsafe.getObject(abstractC2552u2, j10);
                        InterfaceC2580x0 C10 = c2491n0.C(i16);
                        P p11 = AbstractC2589y0.f32819a;
                        int c011 = C0111h.c0(i19 << 3);
                        i12 = c011 + c011;
                        e10 = abstractC2552u3.e(C10);
                        i11 = e10 + i12;
                        i18 += i11;
                        i16 += 3;
                        c2491n0 = this;
                        abstractC2552u2 = abstractC2552u;
                        i14 = 1048575;
                    } else {
                        i16 += 3;
                        c2491n0 = this;
                        abstractC2552u2 = abstractC2552u;
                        i14 = 1048575;
                    }
                case 18:
                    i11 = AbstractC2589y0.A(i19, (List) unsafe.getObject(abstractC2552u2, j10));
                    i18 += i11;
                    i16 += 3;
                    c2491n0 = this;
                    abstractC2552u2 = abstractC2552u;
                    i14 = 1048575;
                case 19:
                    i11 = AbstractC2589y0.z(i19, (List) unsafe.getObject(abstractC2552u2, j10));
                    i18 += i11;
                    i16 += 3;
                    c2491n0 = this;
                    abstractC2552u2 = abstractC2552u;
                    i14 = 1048575;
                case 20:
                    List list = (List) unsafe.getObject(abstractC2552u2, j10);
                    P p12 = AbstractC2589y0.f32819a;
                    if (list.size() != 0) {
                        c02 = (C0111h.c0(i19 << 3) * list.size()) + AbstractC2589y0.s(list);
                        i18 += c02;
                        i16 += 3;
                        c2491n0 = this;
                        abstractC2552u2 = abstractC2552u;
                        i14 = 1048575;
                    }
                    c02 = 0;
                    i18 += c02;
                    i16 += 3;
                    c2491n0 = this;
                    abstractC2552u2 = abstractC2552u;
                    i14 = 1048575;
                case 21:
                    List list2 = (List) unsafe.getObject(abstractC2552u2, j10);
                    P p13 = AbstractC2589y0.f32819a;
                    size = list2.size();
                    if (size != 0) {
                        t9 = AbstractC2589y0.t(list2);
                        c03 = C0111h.c0(i19 << 3);
                        c04 = (c03 * size) + t9;
                        i18 += c04;
                        i16 += 3;
                        c2491n0 = this;
                        abstractC2552u2 = abstractC2552u;
                        i14 = 1048575;
                    }
                    c04 = 0;
                    i18 += c04;
                    i16 += 3;
                    c2491n0 = this;
                    abstractC2552u2 = abstractC2552u;
                    i14 = 1048575;
                case 22:
                    List list3 = (List) unsafe.getObject(abstractC2552u2, j10);
                    P p14 = AbstractC2589y0.f32819a;
                    size = list3.size();
                    if (size != 0) {
                        t9 = AbstractC2589y0.w(list3);
                        c03 = C0111h.c0(i19 << 3);
                        c04 = (c03 * size) + t9;
                        i18 += c04;
                        i16 += 3;
                        c2491n0 = this;
                        abstractC2552u2 = abstractC2552u;
                        i14 = 1048575;
                    }
                    c04 = 0;
                    i18 += c04;
                    i16 += 3;
                    c2491n0 = this;
                    abstractC2552u2 = abstractC2552u;
                    i14 = 1048575;
                case 23:
                    i11 = AbstractC2589y0.A(i19, (List) unsafe.getObject(abstractC2552u2, j10));
                    i18 += i11;
                    i16 += 3;
                    c2491n0 = this;
                    abstractC2552u2 = abstractC2552u;
                    i14 = 1048575;
                case BuildConfig.MIN_SDK_VERSION /* 24 */:
                    i11 = AbstractC2589y0.z(i19, (List) unsafe.getObject(abstractC2552u2, j10));
                    i18 += i11;
                    i16 += 3;
                    c2491n0 = this;
                    abstractC2552u2 = abstractC2552u;
                    i14 = 1048575;
                case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                    List list4 = (List) unsafe.getObject(abstractC2552u2, j10);
                    P p15 = AbstractC2589y0.f32819a;
                    int size2 = list4.size();
                    if (size2 != 0) {
                        c02 = (C0111h.c0(i19 << 3) + 1) * size2;
                        i18 += c02;
                        i16 += 3;
                        c2491n0 = this;
                        abstractC2552u2 = abstractC2552u;
                        i14 = 1048575;
                    }
                    c02 = 0;
                    i18 += c02;
                    i16 += 3;
                    c2491n0 = this;
                    abstractC2552u2 = abstractC2552u;
                    i14 = 1048575;
                case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                    List list5 = (List) unsafe.getObject(abstractC2552u2, j10);
                    P p16 = AbstractC2589y0.f32819a;
                    int size3 = list5.size();
                    if (size3 != 0) {
                        c04 = C0111h.c0(i19 << 3) * size3;
                        if (list5 instanceof InterfaceC2419f0) {
                            InterfaceC2419f0 interfaceC2419f0 = (InterfaceC2419f0) list5;
                            for (int i26 = 0; i26 < size3; i26++) {
                                Object c2 = interfaceC2419f0.c();
                                if (c2 instanceof E) {
                                    int s11 = ((E) c2).s();
                                    c04 = AbstractC1704b.r(s11, s11, c04);
                                } else {
                                    int i27 = K0.f31801a;
                                    int k12 = M6.k((String) c2);
                                    c04 = AbstractC1704b.r(k12, k12, c04);
                                }
                            }
                        } else {
                            for (int i28 = 0; i28 < size3; i28++) {
                                Object obj = list5.get(i28);
                                if (obj instanceof E) {
                                    int s12 = ((E) obj).s();
                                    c04 = AbstractC1704b.r(s12, s12, c04);
                                } else {
                                    int i29 = K0.f31801a;
                                    int k13 = M6.k((String) obj);
                                    c04 = AbstractC1704b.r(k13, k13, c04);
                                }
                            }
                        }
                        i18 += c04;
                        i16 += 3;
                        c2491n0 = this;
                        abstractC2552u2 = abstractC2552u;
                        i14 = 1048575;
                    }
                    c04 = 0;
                    i18 += c04;
                    i16 += 3;
                    c2491n0 = this;
                    abstractC2552u2 = abstractC2552u;
                    i14 = 1048575;
                case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                    List list6 = (List) unsafe.getObject(abstractC2552u2, j10);
                    InterfaceC2580x0 C11 = c2491n0.C(i16);
                    P p17 = AbstractC2589y0.f32819a;
                    int size4 = list6.size();
                    if (size4 == 0) {
                        c05 = 0;
                    } else {
                        c05 = C0111h.c0(i19 << 3) * size4;
                        for (int i30 = 0; i30 < size4; i30++) {
                            int e13 = ((AbstractC2552u) list6.get(i30)).e(C11);
                            c05 = AbstractC1704b.r(e13, e13, c05);
                        }
                    }
                    i18 += c05;
                    i16 += 3;
                    c2491n0 = this;
                    abstractC2552u2 = abstractC2552u;
                    i14 = 1048575;
                case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                    List list7 = (List) unsafe.getObject(abstractC2552u2, j10);
                    P p18 = AbstractC2589y0.f32819a;
                    int size5 = list7.size();
                    if (size5 != 0) {
                        c04 = C0111h.c0(i19 << 3) * size5;
                        for (int i31 = 0; i31 < list7.size(); i31++) {
                            int s13 = ((E) list7.get(i31)).s();
                            c04 = AbstractC1704b.r(s13, s13, c04);
                        }
                        i18 += c04;
                        i16 += 3;
                        c2491n0 = this;
                        abstractC2552u2 = abstractC2552u;
                        i14 = 1048575;
                    }
                    c04 = 0;
                    i18 += c04;
                    i16 += 3;
                    c2491n0 = this;
                    abstractC2552u2 = abstractC2552u;
                    i14 = 1048575;
                case AvailableCode.HMS_IS_SPOOF /* 29 */:
                    List list8 = (List) unsafe.getObject(abstractC2552u2, j10);
                    P p19 = AbstractC2589y0.f32819a;
                    size = list8.size();
                    if (size != 0) {
                        t9 = AbstractC2589y0.x(list8);
                        c03 = C0111h.c0(i19 << 3);
                        c04 = (c03 * size) + t9;
                        i18 += c04;
                        i16 += 3;
                        c2491n0 = this;
                        abstractC2552u2 = abstractC2552u;
                        i14 = 1048575;
                    }
                    c04 = 0;
                    i18 += c04;
                    i16 += 3;
                    c2491n0 = this;
                    abstractC2552u2 = abstractC2552u;
                    i14 = 1048575;
                case AvailableCode.USER_ALREADY_KNOWS_SERVICE_UNAVAILABLE /* 30 */:
                    List list9 = (List) unsafe.getObject(abstractC2552u2, j10);
                    P p20 = AbstractC2589y0.f32819a;
                    size = list9.size();
                    if (size != 0) {
                        t9 = AbstractC2589y0.v(list9);
                        c03 = C0111h.c0(i19 << 3);
                        c04 = (c03 * size) + t9;
                        i18 += c04;
                        i16 += 3;
                        c2491n0 = this;
                        abstractC2552u2 = abstractC2552u;
                        i14 = 1048575;
                    }
                    c04 = 0;
                    i18 += c04;
                    i16 += 3;
                    c2491n0 = this;
                    abstractC2552u2 = abstractC2552u;
                    i14 = 1048575;
                case AvailableCode.CURRENT_SHOWING_SERVICE_UNAVAILABLE /* 31 */:
                    i11 = AbstractC2589y0.z(i19, (List) unsafe.getObject(abstractC2552u2, j10));
                    i18 += i11;
                    i16 += 3;
                    c2491n0 = this;
                    abstractC2552u2 = abstractC2552u;
                    i14 = 1048575;
                case MaterialButton.ICON_GRAVITY_TEXT_TOP /* 32 */:
                    i11 = AbstractC2589y0.A(i19, (List) unsafe.getObject(abstractC2552u2, j10));
                    i18 += i11;
                    i16 += 3;
                    c2491n0 = this;
                    abstractC2552u2 = abstractC2552u;
                    i14 = 1048575;
                case BuildConfig.TARGET_SDK_VERSION /* 33 */:
                    List list10 = (List) unsafe.getObject(abstractC2552u2, j10);
                    P p21 = AbstractC2589y0.f32819a;
                    size = list10.size();
                    if (size != 0) {
                        t9 = AbstractC2589y0.y(list10);
                        c03 = C0111h.c0(i19 << 3);
                        c04 = (c03 * size) + t9;
                        i18 += c04;
                        i16 += 3;
                        c2491n0 = this;
                        abstractC2552u2 = abstractC2552u;
                        i14 = 1048575;
                    }
                    c04 = 0;
                    i18 += c04;
                    i16 += 3;
                    c2491n0 = this;
                    abstractC2552u2 = abstractC2552u;
                    i14 = 1048575;
                case 34:
                    List list11 = (List) unsafe.getObject(abstractC2552u2, j10);
                    P p22 = AbstractC2589y0.f32819a;
                    size = list11.size();
                    if (size != 0) {
                        t9 = AbstractC2589y0.u(list11);
                        c03 = C0111h.c0(i19 << 3);
                        c04 = (c03 * size) + t9;
                        i18 += c04;
                        i16 += 3;
                        c2491n0 = this;
                        abstractC2552u2 = abstractC2552u;
                        i14 = 1048575;
                    }
                    c04 = 0;
                    i18 += c04;
                    i16 += 3;
                    c2491n0 = this;
                    abstractC2552u2 = abstractC2552u;
                    i14 = 1048575;
                case 35:
                    List list12 = (List) unsafe.getObject(abstractC2552u2, j10);
                    P p23 = AbstractC2589y0.f32819a;
                    int size6 = list12.size() * 8;
                    if (size6 > 0) {
                        i18 = AbstractC1704b.v(size6, C0111h.c0(i19 << 3), size6, i18);
                    }
                    i16 += 3;
                    c2491n0 = this;
                    abstractC2552u2 = abstractC2552u;
                    i14 = 1048575;
                case 36:
                    List list13 = (List) unsafe.getObject(abstractC2552u2, j10);
                    P p24 = AbstractC2589y0.f32819a;
                    int size7 = list13.size() * 4;
                    if (size7 > 0) {
                        i18 = AbstractC1704b.v(size7, C0111h.c0(i19 << 3), size7, i18);
                    }
                    i16 += 3;
                    c2491n0 = this;
                    abstractC2552u2 = abstractC2552u;
                    i14 = 1048575;
                case 37:
                    int s14 = AbstractC2589y0.s((List) unsafe.getObject(abstractC2552u2, j10));
                    if (s14 > 0) {
                        i18 = AbstractC1704b.v(s14, C0111h.c0(i19 << 3), s14, i18);
                    }
                    i16 += 3;
                    c2491n0 = this;
                    abstractC2552u2 = abstractC2552u;
                    i14 = 1048575;
                case 38:
                    int t10 = AbstractC2589y0.t((List) unsafe.getObject(abstractC2552u2, j10));
                    if (t10 > 0) {
                        i18 = AbstractC1704b.v(t10, C0111h.c0(i19 << 3), t10, i18);
                    }
                    i16 += 3;
                    c2491n0 = this;
                    abstractC2552u2 = abstractC2552u;
                    i14 = 1048575;
                case 39:
                    int w6 = AbstractC2589y0.w((List) unsafe.getObject(abstractC2552u2, j10));
                    if (w6 > 0) {
                        i18 = AbstractC1704b.v(w6, C0111h.c0(i19 << 3), w6, i18);
                    }
                    i16 += 3;
                    c2491n0 = this;
                    abstractC2552u2 = abstractC2552u;
                    i14 = 1048575;
                case 40:
                    List list14 = (List) unsafe.getObject(abstractC2552u2, j10);
                    P p25 = AbstractC2589y0.f32819a;
                    int size8 = list14.size() * 8;
                    if (size8 > 0) {
                        i18 = AbstractC1704b.v(size8, C0111h.c0(i19 << 3), size8, i18);
                    }
                    i16 += 3;
                    c2491n0 = this;
                    abstractC2552u2 = abstractC2552u;
                    i14 = 1048575;
                case 41:
                    List list15 = (List) unsafe.getObject(abstractC2552u2, j10);
                    P p26 = AbstractC2589y0.f32819a;
                    int size9 = list15.size() * 4;
                    if (size9 > 0) {
                        i18 = AbstractC1704b.v(size9, C0111h.c0(i19 << 3), size9, i18);
                    }
                    i16 += 3;
                    c2491n0 = this;
                    abstractC2552u2 = abstractC2552u;
                    i14 = 1048575;
                case 42:
                    List list16 = (List) unsafe.getObject(abstractC2552u2, j10);
                    P p27 = AbstractC2589y0.f32819a;
                    int size10 = list16.size();
                    if (size10 > 0) {
                        i18 = AbstractC1704b.v(size10, C0111h.c0(i19 << 3), size10, i18);
                    }
                    i16 += 3;
                    c2491n0 = this;
                    abstractC2552u2 = abstractC2552u;
                    i14 = 1048575;
                case 43:
                    int x10 = AbstractC2589y0.x((List) unsafe.getObject(abstractC2552u2, j10));
                    if (x10 > 0) {
                        i18 = AbstractC1704b.v(x10, C0111h.c0(i19 << 3), x10, i18);
                    }
                    i16 += 3;
                    c2491n0 = this;
                    abstractC2552u2 = abstractC2552u;
                    i14 = 1048575;
                case 44:
                    int v10 = AbstractC2589y0.v((List) unsafe.getObject(abstractC2552u2, j10));
                    if (v10 > 0) {
                        i18 = AbstractC1704b.v(v10, C0111h.c0(i19 << 3), v10, i18);
                    }
                    i16 += 3;
                    c2491n0 = this;
                    abstractC2552u2 = abstractC2552u;
                    i14 = 1048575;
                case 45:
                    List list17 = (List) unsafe.getObject(abstractC2552u2, j10);
                    P p28 = AbstractC2589y0.f32819a;
                    int size11 = list17.size() * 4;
                    if (size11 > 0) {
                        i18 = AbstractC1704b.v(size11, C0111h.c0(i19 << 3), size11, i18);
                    }
                    i16 += 3;
                    c2491n0 = this;
                    abstractC2552u2 = abstractC2552u;
                    i14 = 1048575;
                case 46:
                    List list18 = (List) unsafe.getObject(abstractC2552u2, j10);
                    P p29 = AbstractC2589y0.f32819a;
                    int size12 = list18.size() * 8;
                    if (size12 > 0) {
                        i18 = AbstractC1704b.v(size12, C0111h.c0(i19 << 3), size12, i18);
                    }
                    i16 += 3;
                    c2491n0 = this;
                    abstractC2552u2 = abstractC2552u;
                    i14 = 1048575;
                case 47:
                    int y6 = AbstractC2589y0.y((List) unsafe.getObject(abstractC2552u2, j10));
                    if (y6 > 0) {
                        i18 = AbstractC1704b.v(y6, C0111h.c0(i19 << 3), y6, i18);
                    }
                    i16 += 3;
                    c2491n0 = this;
                    abstractC2552u2 = abstractC2552u;
                    i14 = 1048575;
                case 48:
                    int u = AbstractC2589y0.u((List) unsafe.getObject(abstractC2552u2, j10));
                    if (u > 0) {
                        i18 = AbstractC1704b.v(u, C0111h.c0(i19 << 3), u, i18);
                    }
                    i16 += 3;
                    c2491n0 = this;
                    abstractC2552u2 = abstractC2552u;
                    i14 = 1048575;
                case 49:
                    List list19 = (List) unsafe.getObject(abstractC2552u2, j10);
                    InterfaceC2580x0 C12 = c2491n0.C(i16);
                    P p30 = AbstractC2589y0.f32819a;
                    int size13 = list19.size();
                    if (size13 == 0) {
                        i13 = 0;
                    } else {
                        i13 = 0;
                        for (int i32 = 0; i32 < size13; i32++) {
                            AbstractC2552u abstractC2552u4 = (AbstractC2552u) list19.get(i32);
                            int c012 = C0111h.c0(i19 << 3);
                            i13 += abstractC2552u4.e(C12) + c012 + c012;
                        }
                    }
                    i18 += i13;
                    i16 += 3;
                    c2491n0 = this;
                    abstractC2552u2 = abstractC2552u;
                    i14 = 1048575;
                case 50:
                    C2455j0 c2455j0 = (C2455j0) unsafe.getObject(abstractC2552u2, j10);
                    if (c2491n0.D(i16) != null) {
                        throw new ClassCastException();
                    }
                    if (c2455j0.isEmpty()) {
                        continue;
                    } else {
                        Iterator it = c2455j0.entrySet().iterator();
                        if (it.hasNext()) {
                            Map.Entry entry = (Map.Entry) it.next();
                            entry.getKey();
                            entry.getValue();
                            throw null;
                        }
                    }
                    i16 += 3;
                    c2491n0 = this;
                    abstractC2552u2 = abstractC2552u;
                    i14 = 1048575;
                case 51:
                    if (c2491n0.u(i19, i16, abstractC2552u2)) {
                        i18 = AbstractC1704b.r(i19 << 3, 8, i18);
                    }
                    i16 += 3;
                    c2491n0 = this;
                    abstractC2552u2 = abstractC2552u;
                    i14 = 1048575;
                case 52:
                    if (c2491n0.u(i19, i16, abstractC2552u2)) {
                        i18 = AbstractC1704b.r(i19 << 3, 4, i18);
                    }
                    i16 += 3;
                    c2491n0 = this;
                    abstractC2552u2 = abstractC2552u;
                    i14 = 1048575;
                case 53:
                    if (c2491n0.u(i19, i16, abstractC2552u2)) {
                        long p31 = p(j10, abstractC2552u2);
                        c06 = C0111h.c0(i19 << 3);
                        d03 = C0111h.d0(p31);
                        i18 += d03 + c06;
                        i16 += 3;
                        c2491n0 = this;
                        abstractC2552u2 = abstractC2552u;
                        i14 = 1048575;
                    } else {
                        i16 += 3;
                        c2491n0 = this;
                        abstractC2552u2 = abstractC2552u;
                        i14 = 1048575;
                    }
                case 54:
                    if (c2491n0.u(i19, i16, abstractC2552u2)) {
                        long p32 = p(j10, abstractC2552u2);
                        c06 = C0111h.c0(i19 << 3);
                        d03 = C0111h.d0(p32);
                        i18 += d03 + c06;
                        i16 += 3;
                        c2491n0 = this;
                        abstractC2552u2 = abstractC2552u;
                        i14 = 1048575;
                    } else {
                        i16 += 3;
                        c2491n0 = this;
                        abstractC2552u2 = abstractC2552u;
                        i14 = 1048575;
                    }
                case 55:
                    if (c2491n0.u(i19, i16, abstractC2552u2)) {
                        long o3 = o(j10, abstractC2552u2);
                        c06 = C0111h.c0(i19 << 3);
                        d03 = C0111h.d0(o3);
                        i18 += d03 + c06;
                        i16 += 3;
                        c2491n0 = this;
                        abstractC2552u2 = abstractC2552u;
                        i14 = 1048575;
                    } else {
                        i16 += 3;
                        c2491n0 = this;
                        abstractC2552u2 = abstractC2552u;
                        i14 = 1048575;
                    }
                case 56:
                    if (c2491n0.u(i19, i16, abstractC2552u2)) {
                        i18 = AbstractC1704b.r(i19 << 3, 8, i18);
                    }
                    i16 += 3;
                    c2491n0 = this;
                    abstractC2552u2 = abstractC2552u;
                    i14 = 1048575;
                case 57:
                    if (c2491n0.u(i19, i16, abstractC2552u2)) {
                        i18 = AbstractC1704b.r(i19 << 3, 4, i18);
                    }
                    i16 += 3;
                    c2491n0 = this;
                    abstractC2552u2 = abstractC2552u;
                    i14 = 1048575;
                case 58:
                    if (c2491n0.u(i19, i16, abstractC2552u2)) {
                        i18 = AbstractC1704b.r(i19 << 3, 1, i18);
                    }
                    i16 += 3;
                    c2491n0 = this;
                    abstractC2552u2 = abstractC2552u;
                    i14 = 1048575;
                case 59:
                    if (c2491n0.u(i19, i16, abstractC2552u2)) {
                        int i33 = i19 << 3;
                        Object object3 = unsafe.getObject(abstractC2552u2, j10);
                        if (object3 instanceof E) {
                            int c013 = C0111h.c0(i33);
                            int s15 = ((E) object3).s();
                            i18 = AbstractC1704b.v(s15, s15, c013, i18);
                        } else {
                            int c014 = C0111h.c0(i33);
                            int i34 = K0.f31801a;
                            int k14 = M6.k((String) object3);
                            i18 = AbstractC1704b.v(k14, k14, c014, i18);
                        }
                    }
                    i16 += 3;
                    c2491n0 = this;
                    abstractC2552u2 = abstractC2552u;
                    i14 = 1048575;
                case 60:
                    if (c2491n0.u(i19, i16, abstractC2552u2)) {
                        Object object4 = unsafe.getObject(abstractC2552u2, j10);
                        InterfaceC2580x0 C13 = c2491n0.C(i16);
                        P p33 = AbstractC2589y0.f32819a;
                        int c015 = C0111h.c0(i19 << 3);
                        int e14 = ((AbstractC2552u) object4).e(C13);
                        i18 = AbstractC1704b.v(e14, e14, c015, i18);
                    }
                    i16 += 3;
                    c2491n0 = this;
                    abstractC2552u2 = abstractC2552u;
                    i14 = 1048575;
                case 61:
                    if (c2491n0.u(i19, i16, abstractC2552u2)) {
                        E e15 = (E) unsafe.getObject(abstractC2552u2, j10);
                        int c016 = C0111h.c0(i19 << 3);
                        int s16 = e15.s();
                        i18 = AbstractC1704b.v(s16, s16, c016, i18);
                    }
                    i16 += 3;
                    c2491n0 = this;
                    abstractC2552u2 = abstractC2552u;
                    i14 = 1048575;
                case 62:
                    if (c2491n0.u(i19, i16, abstractC2552u2)) {
                        i18 = AbstractC1704b.r(o(j10, abstractC2552u2), C0111h.c0(i19 << 3), i18);
                    }
                    i16 += 3;
                    c2491n0 = this;
                    abstractC2552u2 = abstractC2552u;
                    i14 = 1048575;
                case 63:
                    if (c2491n0.u(i19, i16, abstractC2552u2)) {
                        long o10 = o(j10, abstractC2552u2);
                        c06 = C0111h.c0(i19 << 3);
                        d03 = C0111h.d0(o10);
                        i18 += d03 + c06;
                        i16 += 3;
                        c2491n0 = this;
                        abstractC2552u2 = abstractC2552u;
                        i14 = 1048575;
                    } else {
                        i16 += 3;
                        c2491n0 = this;
                        abstractC2552u2 = abstractC2552u;
                        i14 = 1048575;
                    }
                case 64:
                    if (c2491n0.u(i19, i16, abstractC2552u2)) {
                        i18 = AbstractC1704b.r(i19 << 3, 4, i18);
                    }
                    i16 += 3;
                    c2491n0 = this;
                    abstractC2552u2 = abstractC2552u;
                    i14 = 1048575;
                case 65:
                    if (c2491n0.u(i19, i16, abstractC2552u2)) {
                        i18 = AbstractC1704b.r(i19 << 3, 8, i18);
                    }
                    i16 += 3;
                    c2491n0 = this;
                    abstractC2552u2 = abstractC2552u;
                    i14 = 1048575;
                case 66:
                    if (c2491n0.u(i19, i16, abstractC2552u2)) {
                        int o11 = o(j10, abstractC2552u2);
                        i18 = AbstractC1704b.r((o11 >> 31) ^ (o11 + o11), C0111h.c0(i19 << 3), i18);
                    }
                    i16 += 3;
                    c2491n0 = this;
                    abstractC2552u2 = abstractC2552u;
                    i14 = 1048575;
                case 67:
                    if (c2491n0.u(i19, i16, abstractC2552u2)) {
                        long p34 = p(j10, abstractC2552u2);
                        c06 = C0111h.c0(i19 << 3);
                        d03 = C0111h.d0((p34 >> 63) ^ (p34 + p34));
                        i18 += d03 + c06;
                        i16 += 3;
                        c2491n0 = this;
                        abstractC2552u2 = abstractC2552u;
                        i14 = 1048575;
                    } else {
                        i16 += 3;
                        c2491n0 = this;
                        abstractC2552u2 = abstractC2552u;
                        i14 = 1048575;
                    }
                case 68:
                    if (c2491n0.u(i19, i16, abstractC2552u2)) {
                        AbstractC2552u abstractC2552u5 = (AbstractC2552u) unsafe.getObject(abstractC2552u2, j10);
                        InterfaceC2580x0 C14 = c2491n0.C(i16);
                        P p35 = AbstractC2589y0.f32819a;
                        int c017 = C0111h.c0(i19 << 3);
                        i12 = c017 + c017;
                        e10 = abstractC2552u5.e(C14);
                        i11 = e10 + i12;
                        i18 += i11;
                        i16 += 3;
                        c2491n0 = this;
                        abstractC2552u2 = abstractC2552u;
                        i14 = 1048575;
                    } else {
                        i16 += 3;
                        c2491n0 = this;
                        abstractC2552u2 = abstractC2552u;
                        i14 = 1048575;
                    }
                default:
                    i16 += 3;
                    c2491n0 = this;
                    abstractC2552u2 = abstractC2552u;
                    i14 = 1048575;
            }
        }
    }

    @Override // com.google.android.recaptcha.internal.InterfaceC2580x0
    public final void h(Object obj, C2446i0 c2446i0) {
        int[] iArr;
        int i10;
        int i11;
        C2491n0 c2491n0 = this;
        C0111h c0111h = (C0111h) c2446i0.f32377a;
        Unsafe unsafe = f32527l;
        int i12 = 1048575;
        int i13 = 1048575;
        int i14 = 0;
        int i15 = 0;
        while (true) {
            int[] iArr2 = c2491n0.f32528a;
            if (i14 >= iArr2.length) {
                ((T) obj).zzc.b(c2446i0);
                return;
            }
            int k10 = c2491n0.k(i14);
            int l10 = l(k10);
            int i16 = iArr2[i14];
            if (l10 <= 17) {
                int i17 = iArr2[i14 + 2];
                int i18 = i17 & i12;
                if (i18 != i13) {
                    i15 = i18 == i12 ? 0 : unsafe.getInt(obj, i18);
                    i13 = i18;
                }
                iArr = iArr2;
                i10 = 1 << (i17 >>> 20);
            } else {
                iArr = iArr2;
                i10 = 0;
            }
            long j10 = k10 & i12;
            switch (l10) {
                case 0:
                    if (c2491n0.r(obj, i14, i13, i15, i10)) {
                        c0111h.T(i16, Double.doubleToRawLongBits(I0.f31775c.e(j10, obj)));
                        continue;
                    }
                    i14 += 3;
                    i12 = 1048575;
                    c2491n0 = this;
                case 1:
                    if (c2491n0.r(obj, i14, i13, i15, i10)) {
                        c0111h.R(i16, Float.floatToRawIntBits(I0.f31775c.c(j10, obj)));
                    } else {
                        continue;
                    }
                    i14 += 3;
                    i12 = 1048575;
                    c2491n0 = this;
                case 2:
                    if (c2491n0.r(obj, i14, i13, i15, i10)) {
                        c0111h.S(i16, unsafe.getLong(obj, j10));
                    } else {
                        continue;
                    }
                    i14 += 3;
                    i12 = 1048575;
                    c2491n0 = this;
                case 3:
                    if (c2491n0.r(obj, i14, i13, i15, i10)) {
                        c0111h.S(i16, unsafe.getLong(obj, j10));
                    } else {
                        continue;
                    }
                    i14 += 3;
                    i12 = 1048575;
                    c2491n0 = this;
                case 4:
                    if (c2491n0.r(obj, i14, i13, i15, i10)) {
                        c0111h.P(i16, unsafe.getInt(obj, j10));
                    } else {
                        continue;
                    }
                    i14 += 3;
                    i12 = 1048575;
                    c2491n0 = this;
                case 5:
                    if (c2491n0.r(obj, i14, i13, i15, i10)) {
                        c0111h.T(i16, unsafe.getLong(obj, j10));
                    } else {
                        continue;
                    }
                    i14 += 3;
                    i12 = 1048575;
                    c2491n0 = this;
                case 6:
                    if (c2491n0.r(obj, i14, i13, i15, i10)) {
                        c0111h.R(i16, unsafe.getInt(obj, j10));
                    } else {
                        continue;
                    }
                    i14 += 3;
                    i12 = 1048575;
                    c2491n0 = this;
                case 7:
                    if (c2491n0.r(obj, i14, i13, i15, i10)) {
                        byte a2 = I0.f31775c.a(j10, obj);
                        c0111h.X(i16 << 3);
                        int i19 = c0111h.f921c;
                        try {
                            i11 = i19 + 1;
                        } catch (IndexOutOfBoundsException e10) {
                            e = e10;
                        }
                        try {
                            ((byte[]) c0111h.f922d)[i19] = a2;
                            c0111h.f921c = i11;
                        } catch (IndexOutOfBoundsException e11) {
                            e = e11;
                            i19 = i11;
                            throw new H(i19, c0111h.f920b, 1, e);
                        }
                    } else {
                        continue;
                    }
                    i14 += 3;
                    i12 = 1048575;
                    c2491n0 = this;
                case 8:
                    if (c2491n0.r(obj, i14, i13, i15, i10)) {
                        Object object = unsafe.getObject(obj, j10);
                        if (object instanceof String) {
                            c0111h.U(i16, (String) object);
                        } else {
                            c0111h.V(i16, (E) object);
                        }
                    } else {
                        continue;
                    }
                    i14 += 3;
                    i12 = 1048575;
                    c2491n0 = this;
                case 9:
                    if (c2491n0.r(obj, i14, i13, i15, i10)) {
                        c2446i0.q(i16, unsafe.getObject(obj, j10), c2491n0.C(i14));
                    } else {
                        continue;
                    }
                    i14 += 3;
                    i12 = 1048575;
                    c2491n0 = this;
                case 10:
                    if (c2491n0.r(obj, i14, i13, i15, i10)) {
                        c0111h.V(i16, (E) unsafe.getObject(obj, j10));
                    } else {
                        continue;
                    }
                    i14 += 3;
                    i12 = 1048575;
                    c2491n0 = this;
                case 11:
                    if (c2491n0.r(obj, i14, i13, i15, i10)) {
                        c0111h.Q(i16, unsafe.getInt(obj, j10));
                    } else {
                        continue;
                    }
                    i14 += 3;
                    i12 = 1048575;
                    c2491n0 = this;
                case 12:
                    if (c2491n0.r(obj, i14, i13, i15, i10)) {
                        c0111h.P(i16, unsafe.getInt(obj, j10));
                    } else {
                        continue;
                    }
                    i14 += 3;
                    i12 = 1048575;
                    c2491n0 = this;
                case 13:
                    if (c2491n0.r(obj, i14, i13, i15, i10)) {
                        c0111h.R(i16, unsafe.getInt(obj, j10));
                    } else {
                        continue;
                    }
                    i14 += 3;
                    i12 = 1048575;
                    c2491n0 = this;
                case 14:
                    if (c2491n0.r(obj, i14, i13, i15, i10)) {
                        c0111h.T(i16, unsafe.getLong(obj, j10));
                    } else {
                        continue;
                    }
                    i14 += 3;
                    i12 = 1048575;
                    c2491n0 = this;
                case 15:
                    if (c2491n0.r(obj, i14, i13, i15, i10)) {
                        int i20 = unsafe.getInt(obj, j10);
                        c0111h.Q(i16, (i20 >> 31) ^ (i20 + i20));
                    } else {
                        continue;
                    }
                    i14 += 3;
                    i12 = 1048575;
                    c2491n0 = this;
                case 16:
                    if (c2491n0.r(obj, i14, i13, i15, i10)) {
                        long j11 = unsafe.getLong(obj, j10);
                        c0111h.S(i16, (j11 >> 63) ^ (j11 + j11));
                    } else {
                        continue;
                    }
                    i14 += 3;
                    i12 = 1048575;
                    c2491n0 = this;
                case 17:
                    if (c2491n0.r(obj, i14, i13, i15, i10)) {
                        Object object2 = unsafe.getObject(obj, j10);
                        c0111h.O(i16, 3);
                        c2491n0.C(i14).h((AbstractC2552u) object2, c2446i0);
                        c0111h.O(i16, 4);
                    } else {
                        continue;
                    }
                    i14 += 3;
                    i12 = 1048575;
                    c2491n0 = this;
                case 18:
                    AbstractC2589y0.e(iArr[i14], (List) unsafe.getObject(obj, j10), c2446i0, false);
                    continue;
                    i14 += 3;
                    i12 = 1048575;
                    c2491n0 = this;
                case 19:
                    AbstractC2589y0.f(iArr[i14], (List) unsafe.getObject(obj, j10), c2446i0, false);
                    continue;
                    i14 += 3;
                    i12 = 1048575;
                    c2491n0 = this;
                case 20:
                    AbstractC2589y0.g(iArr[i14], (List) unsafe.getObject(obj, j10), c2446i0, false);
                    continue;
                    i14 += 3;
                    i12 = 1048575;
                    c2491n0 = this;
                case 21:
                    AbstractC2589y0.h(iArr[i14], (List) unsafe.getObject(obj, j10), c2446i0, false);
                    continue;
                    i14 += 3;
                    i12 = 1048575;
                    c2491n0 = this;
                case 22:
                    AbstractC2589y0.l(iArr[i14], (List) unsafe.getObject(obj, j10), c2446i0, false);
                    continue;
                    i14 += 3;
                    i12 = 1048575;
                    c2491n0 = this;
                case 23:
                    AbstractC2589y0.j(iArr[i14], (List) unsafe.getObject(obj, j10), c2446i0, false);
                    continue;
                    i14 += 3;
                    i12 = 1048575;
                    c2491n0 = this;
                case BuildConfig.MIN_SDK_VERSION /* 24 */:
                    AbstractC2589y0.o(iArr[i14], (List) unsafe.getObject(obj, j10), c2446i0, false);
                    continue;
                    i14 += 3;
                    i12 = 1048575;
                    c2491n0 = this;
                case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                    AbstractC2589y0.r(iArr[i14], (List) unsafe.getObject(obj, j10), c2446i0, false);
                    continue;
                    i14 += 3;
                    i12 = 1048575;
                    c2491n0 = this;
                case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                    int i21 = iArr[i14];
                    List list = (List) unsafe.getObject(obj, j10);
                    P p10 = AbstractC2589y0.f32819a;
                    if (list != null && !list.isEmpty()) {
                        if (list instanceof InterfaceC2419f0) {
                            InterfaceC2419f0 interfaceC2419f0 = (InterfaceC2419f0) list;
                            for (int i22 = 0; i22 < list.size(); i22++) {
                                Object c2 = interfaceC2419f0.c();
                                if (c2 instanceof String) {
                                    c0111h.U(i21, (String) c2);
                                } else {
                                    c0111h.V(i21, (E) c2);
                                }
                            }
                            break;
                        } else {
                            for (int i23 = 0; i23 < list.size(); i23++) {
                                c0111h.U(i21, (String) list.get(i23));
                            }
                            break;
                        }
                    }
                    break;
                case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                    int i24 = iArr[i14];
                    List list2 = (List) unsafe.getObject(obj, j10);
                    InterfaceC2580x0 C9 = c2491n0.C(i14);
                    P p11 = AbstractC2589y0.f32819a;
                    if (list2 != null && !list2.isEmpty()) {
                        for (int i25 = 0; i25 < list2.size(); i25++) {
                            c2446i0.q(i24, list2.get(i25), C9);
                        }
                        break;
                    }
                    break;
                case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                    int i26 = iArr[i14];
                    List list3 = (List) unsafe.getObject(obj, j10);
                    P p12 = AbstractC2589y0.f32819a;
                    if (list3 != null && !list3.isEmpty()) {
                        for (int i27 = 0; i27 < list3.size(); i27++) {
                            c0111h.V(i26, (E) list3.get(i27));
                        }
                        break;
                    }
                    break;
                case AvailableCode.HMS_IS_SPOOF /* 29 */:
                    AbstractC2589y0.m(iArr[i14], (List) unsafe.getObject(obj, j10), c2446i0, false);
                    continue;
                    i14 += 3;
                    i12 = 1048575;
                    c2491n0 = this;
                case AvailableCode.USER_ALREADY_KNOWS_SERVICE_UNAVAILABLE /* 30 */:
                    AbstractC2589y0.q(iArr[i14], (List) unsafe.getObject(obj, j10), c2446i0, false);
                    continue;
                    i14 += 3;
                    i12 = 1048575;
                    c2491n0 = this;
                case AvailableCode.CURRENT_SHOWING_SERVICE_UNAVAILABLE /* 31 */:
                    AbstractC2589y0.p(iArr[i14], (List) unsafe.getObject(obj, j10), c2446i0, false);
                    continue;
                    i14 += 3;
                    i12 = 1048575;
                    c2491n0 = this;
                case MaterialButton.ICON_GRAVITY_TEXT_TOP /* 32 */:
                    AbstractC2589y0.k(iArr[i14], (List) unsafe.getObject(obj, j10), c2446i0, false);
                    continue;
                    i14 += 3;
                    i12 = 1048575;
                    c2491n0 = this;
                case BuildConfig.TARGET_SDK_VERSION /* 33 */:
                    AbstractC2589y0.n(iArr[i14], (List) unsafe.getObject(obj, j10), c2446i0, false);
                    continue;
                    i14 += 3;
                    i12 = 1048575;
                    c2491n0 = this;
                case 34:
                    AbstractC2589y0.i(iArr[i14], (List) unsafe.getObject(obj, j10), c2446i0, false);
                    continue;
                    i14 += 3;
                    i12 = 1048575;
                    c2491n0 = this;
                case 35:
                    AbstractC2589y0.e(iArr[i14], (List) unsafe.getObject(obj, j10), c2446i0, true);
                    break;
                case 36:
                    AbstractC2589y0.f(iArr[i14], (List) unsafe.getObject(obj, j10), c2446i0, true);
                    break;
                case 37:
                    AbstractC2589y0.g(iArr[i14], (List) unsafe.getObject(obj, j10), c2446i0, true);
                    break;
                case 38:
                    AbstractC2589y0.h(iArr[i14], (List) unsafe.getObject(obj, j10), c2446i0, true);
                    break;
                case 39:
                    AbstractC2589y0.l(iArr[i14], (List) unsafe.getObject(obj, j10), c2446i0, true);
                    break;
                case 40:
                    AbstractC2589y0.j(iArr[i14], (List) unsafe.getObject(obj, j10), c2446i0, true);
                    break;
                case 41:
                    AbstractC2589y0.o(iArr[i14], (List) unsafe.getObject(obj, j10), c2446i0, true);
                    break;
                case 42:
                    AbstractC2589y0.r(iArr[i14], (List) unsafe.getObject(obj, j10), c2446i0, true);
                    break;
                case 43:
                    AbstractC2589y0.m(iArr[i14], (List) unsafe.getObject(obj, j10), c2446i0, true);
                    break;
                case 44:
                    AbstractC2589y0.q(iArr[i14], (List) unsafe.getObject(obj, j10), c2446i0, true);
                    break;
                case 45:
                    AbstractC2589y0.p(iArr[i14], (List) unsafe.getObject(obj, j10), c2446i0, true);
                    break;
                case 46:
                    AbstractC2589y0.k(iArr[i14], (List) unsafe.getObject(obj, j10), c2446i0, true);
                    break;
                case 47:
                    AbstractC2589y0.n(iArr[i14], (List) unsafe.getObject(obj, j10), c2446i0, true);
                    break;
                case 48:
                    AbstractC2589y0.i(iArr[i14], (List) unsafe.getObject(obj, j10), c2446i0, true);
                    break;
                case 49:
                    int i28 = iArr[i14];
                    List list4 = (List) unsafe.getObject(obj, j10);
                    InterfaceC2580x0 C10 = c2491n0.C(i14);
                    P p13 = AbstractC2589y0.f32819a;
                    if (list4 != null && !list4.isEmpty()) {
                        for (int i29 = 0; i29 < list4.size(); i29++) {
                            AbstractC2552u abstractC2552u = (AbstractC2552u) list4.get(i29);
                            c0111h.O(i28, 3);
                            C10.h(abstractC2552u, c2446i0);
                            c0111h.O(i28, 4);
                        }
                        break;
                    }
                    break;
                case 50:
                    if (unsafe.getObject(obj, j10) != null) {
                        c2491n0.D(i14).getClass();
                        throw new ClassCastException();
                    }
                    break;
                case 51:
                    if (c2491n0.u(i16, i14, obj)) {
                        c0111h.T(i16, Double.doubleToRawLongBits(((Double) I0.f(j10, obj)).doubleValue()));
                        break;
                    }
                    break;
                case 52:
                    if (c2491n0.u(i16, i14, obj)) {
                        c0111h.R(i16, Float.floatToRawIntBits(((Float) I0.f(j10, obj)).floatValue()));
                        break;
                    }
                    break;
                case 53:
                    if (c2491n0.u(i16, i14, obj)) {
                        c0111h.S(i16, p(j10, obj));
                        break;
                    }
                    break;
                case 54:
                    if (c2491n0.u(i16, i14, obj)) {
                        c0111h.S(i16, p(j10, obj));
                        break;
                    }
                    break;
                case 55:
                    if (c2491n0.u(i16, i14, obj)) {
                        c0111h.P(i16, o(j10, obj));
                        break;
                    }
                    break;
                case 56:
                    if (c2491n0.u(i16, i14, obj)) {
                        c0111h.T(i16, p(j10, obj));
                        break;
                    }
                    break;
                case 57:
                    if (c2491n0.u(i16, i14, obj)) {
                        c0111h.R(i16, o(j10, obj));
                        break;
                    }
                    break;
                case 58:
                    if (c2491n0.u(i16, i14, obj)) {
                        byte booleanValue = ((Boolean) I0.f(j10, obj)).booleanValue();
                        c0111h.X(i16 << 3);
                        int i30 = c0111h.f921c;
                        try {
                            int i31 = i30 + 1;
                            try {
                                ((byte[]) c0111h.f922d)[i30] = booleanValue;
                                c0111h.f921c = i31;
                                break;
                            } catch (IndexOutOfBoundsException e12) {
                                e = e12;
                                i30 = i31;
                                throw new H(i30, c0111h.f920b, 1, e);
                            }
                        } catch (IndexOutOfBoundsException e13) {
                            e = e13;
                        }
                    }
                    break;
                case 59:
                    if (c2491n0.u(i16, i14, obj)) {
                        Object object3 = unsafe.getObject(obj, j10);
                        if (object3 instanceof String) {
                            c0111h.U(i16, (String) object3);
                            break;
                        } else {
                            c0111h.V(i16, (E) object3);
                            break;
                        }
                    }
                    break;
                case 60:
                    if (c2491n0.u(i16, i14, obj)) {
                        c2446i0.q(i16, unsafe.getObject(obj, j10), c2491n0.C(i14));
                        break;
                    }
                    break;
                case 61:
                    if (c2491n0.u(i16, i14, obj)) {
                        c0111h.V(i16, (E) unsafe.getObject(obj, j10));
                        break;
                    }
                    break;
                case 62:
                    if (c2491n0.u(i16, i14, obj)) {
                        c0111h.Q(i16, o(j10, obj));
                        break;
                    }
                    break;
                case 63:
                    if (c2491n0.u(i16, i14, obj)) {
                        c0111h.P(i16, o(j10, obj));
                        break;
                    }
                    break;
                case 64:
                    if (c2491n0.u(i16, i14, obj)) {
                        c0111h.R(i16, o(j10, obj));
                        break;
                    }
                    break;
                case 65:
                    if (c2491n0.u(i16, i14, obj)) {
                        c0111h.T(i16, p(j10, obj));
                        break;
                    }
                    break;
                case 66:
                    if (c2491n0.u(i16, i14, obj)) {
                        int o3 = o(j10, obj);
                        c0111h.Q(i16, (o3 >> 31) ^ (o3 + o3));
                        break;
                    }
                    break;
                case 67:
                    if (c2491n0.u(i16, i14, obj)) {
                        long p14 = p(j10, obj);
                        c0111h.S(i16, (p14 >> 63) ^ (p14 + p14));
                        break;
                    }
                    break;
                case 68:
                    if (c2491n0.u(i16, i14, obj)) {
                        Object object4 = unsafe.getObject(obj, j10);
                        c0111h.O(i16, 3);
                        c2491n0.C(i14).h((AbstractC2552u) object4, c2446i0);
                        c0111h.O(i16, 4);
                        break;
                    }
                    break;
            }
            i14 += 3;
            i12 = 1048575;
            c2491n0 = this;
        }
    }

    @Override // com.google.android.recaptcha.internal.InterfaceC2580x0
    public final int i(T t9) {
        int i10;
        long doubleToLongBits;
        int i11;
        int floatToIntBits;
        int i12;
        int i13;
        int i14 = 0;
        for (int i15 = 0; i15 < this.f32528a.length; i15 += 3) {
            int k10 = k(i15);
            int l10 = l(k10);
            if (l10 <= 50 || l10 >= 69) {
                long j10 = k10 & 1048575;
                int i16 = 37;
                switch (l10) {
                    case 0:
                        i10 = i14 * 53;
                        doubleToLongBits = Double.doubleToLongBits(I0.f31775c.e(j10, t9));
                        byte[] bArr = AbstractC2374a0.f32155a;
                        i12 = (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
                        i14 = i10 + i12;
                        break;
                    case 1:
                        i11 = i14 * 53;
                        floatToIntBits = Float.floatToIntBits(I0.f31775c.c(j10, t9));
                        i14 = i11 + floatToIntBits;
                        break;
                    case 2:
                        i10 = i14 * 53;
                        doubleToLongBits = I0.d(j10, t9);
                        byte[] bArr2 = AbstractC2374a0.f32155a;
                        i12 = (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
                        i14 = i10 + i12;
                        break;
                    case 3:
                        i10 = i14 * 53;
                        doubleToLongBits = I0.d(j10, t9);
                        byte[] bArr3 = AbstractC2374a0.f32155a;
                        i12 = (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
                        i14 = i10 + i12;
                        break;
                    case 4:
                        i11 = i14 * 53;
                        floatToIntBits = I0.b(j10, t9);
                        i14 = i11 + floatToIntBits;
                        break;
                    case 5:
                        i10 = i14 * 53;
                        doubleToLongBits = I0.d(j10, t9);
                        byte[] bArr4 = AbstractC2374a0.f32155a;
                        i12 = (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
                        i14 = i10 + i12;
                        break;
                    case 6:
                        i11 = i14 * 53;
                        floatToIntBits = I0.b(j10, t9);
                        i14 = i11 + floatToIntBits;
                        break;
                    case 7:
                        i10 = i14 * 53;
                        boolean a2 = I0.f31775c.a(j10, t9);
                        byte[] bArr5 = AbstractC2374a0.f32155a;
                        i12 = a2 ? 1231 : 1237;
                        i14 = i10 + i12;
                        break;
                    case 8:
                        i11 = i14 * 53;
                        floatToIntBits = ((String) I0.f(j10, t9)).hashCode();
                        i14 = i11 + floatToIntBits;
                        break;
                    case 9:
                        i13 = i14 * 53;
                        Object f6 = I0.f(j10, t9);
                        if (f6 != null) {
                            i16 = f6.hashCode();
                        }
                        i14 = i13 + i16;
                        break;
                    case 10:
                        i11 = i14 * 53;
                        floatToIntBits = I0.f(j10, t9).hashCode();
                        i14 = i11 + floatToIntBits;
                        break;
                    case 11:
                        i11 = i14 * 53;
                        floatToIntBits = I0.b(j10, t9);
                        i14 = i11 + floatToIntBits;
                        break;
                    case 12:
                        i11 = i14 * 53;
                        floatToIntBits = I0.b(j10, t9);
                        i14 = i11 + floatToIntBits;
                        break;
                    case 13:
                        i11 = i14 * 53;
                        floatToIntBits = I0.b(j10, t9);
                        i14 = i11 + floatToIntBits;
                        break;
                    case 14:
                        i10 = i14 * 53;
                        doubleToLongBits = I0.d(j10, t9);
                        byte[] bArr6 = AbstractC2374a0.f32155a;
                        i12 = (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
                        i14 = i10 + i12;
                        break;
                    case 15:
                        i11 = i14 * 53;
                        floatToIntBits = I0.b(j10, t9);
                        i14 = i11 + floatToIntBits;
                        break;
                    case 16:
                        i10 = i14 * 53;
                        doubleToLongBits = I0.d(j10, t9);
                        byte[] bArr7 = AbstractC2374a0.f32155a;
                        i12 = (int) (doubleToLongBits ^ (doubleToLongBits >>> 32));
                        i14 = i10 + i12;
                        break;
                    case 17:
                        i13 = i14 * 53;
                        Object f10 = I0.f(j10, t9);
                        if (f10 != null) {
                            i16 = f10.hashCode();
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
                        floatToIntBits = I0.f(j10, t9).hashCode();
                        i14 = i11 + floatToIntBits;
                        break;
                    case 50:
                        i11 = i14 * 53;
                        floatToIntBits = I0.f(j10, t9).hashCode();
                        i14 = i11 + floatToIntBits;
                        break;
                }
            }
        }
        int i17 = this.f32536i;
        while (true) {
            int[] iArr = this.f32534g;
            if (i17 >= iArr.length) {
                return t9.zzc.hashCode() + (i14 * 53);
            }
            if (!u(0, iArr[i17], t9)) {
                i14 = I0.f(k(r3) & 1048575, t9).hashCode() + (i14 * 53);
            }
            i17++;
        }
    }

    @Override // com.google.android.recaptcha.internal.InterfaceC2580x0
    public final void j(Object obj, byte[] bArr, int i10, int i11, com.google.android.gms.internal.measurement.P p10) {
        x(obj, bArr, i10, i11, 0, p10);
    }

    public final int k(int i10) {
        return this.f32528a[i10 + 1];
    }

    public final boolean q(T t9, T t10, int i10) {
        return s(i10, t9) == s(i10, t10);
    }

    public final boolean r(Object obj, int i10, int i11, int i12, int i13) {
        return i11 == 1048575 ? s(i10, obj) : (i12 & i13) != 0;
    }

    public final boolean s(int i10, Object obj) {
        int i11 = this.f32528a[i10 + 2];
        long j10 = i11 & 1048575;
        if (j10 == 1048575) {
            int k10 = k(i10);
            long j11 = k10 & 1048575;
            switch (l(k10)) {
                case 0:
                    if (Double.doubleToRawLongBits(I0.f31775c.e(j11, obj)) == 0) {
                        return false;
                    }
                    break;
                case 1:
                    if (Float.floatToRawIntBits(I0.f31775c.c(j11, obj)) == 0) {
                        return false;
                    }
                    break;
                case 2:
                    if (I0.d(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 3:
                    if (I0.d(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 4:
                    if (I0.b(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 5:
                    if (I0.d(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 6:
                    if (I0.b(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 7:
                    return I0.f31775c.a(j11, obj);
                case 8:
                    Object f6 = I0.f(j11, obj);
                    if (f6 instanceof String) {
                        if (((String) f6).isEmpty()) {
                            return false;
                        }
                    } else {
                        if (!(f6 instanceof E)) {
                            throw new IllegalArgumentException();
                        }
                        if (E.f31594b.equals(f6)) {
                            return false;
                        }
                    }
                    break;
                case 9:
                    if (I0.f(j11, obj) == null) {
                        return false;
                    }
                    break;
                case 10:
                    if (E.f31594b.equals(I0.f(j11, obj))) {
                        return false;
                    }
                    break;
                case 11:
                    if (I0.b(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 12:
                    if (I0.b(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 13:
                    if (I0.b(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 14:
                    if (I0.d(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 15:
                    if (I0.b(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 16:
                    if (I0.d(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 17:
                    if (I0.f(j11, obj) == null) {
                        return false;
                    }
                    break;
                default:
                    throw new IllegalArgumentException();
            }
        } else if (((1 << (i11 >>> 20)) & I0.b(j10, obj)) == 0) {
            return false;
        }
        return true;
    }

    public final void t(int i10, Object obj) {
        int i11 = this.f32528a[i10 + 2];
        long j10 = 1048575 & i11;
        if (j10 == 1048575) {
            return;
        }
        I0.c(j10, (1 << (i11 >>> 20)) | I0.b(j10, obj), obj);
    }

    public final boolean u(int i10, int i11, Object obj) {
        return I0.b((long) (this.f32528a[i11 + 2] & 1048575), obj) == i10;
    }

    public final void v(int i10, int i11, Object obj) {
        I0.c(this.f32528a[i11 + 2] & 1048575, i10, obj);
    }

    public final int w(int i10, int i11) {
        int[] iArr = this.f32528a;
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

    /* JADX WARN: Code restructure failed: missing block: B:43:0x0dda, code lost:
    
        if (r9 == 1048575) goto L588;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0ddc, code lost:
    
        r1.putInt(r13, r9, r14);
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0de0, code lost:
    
        r1 = r33.f32535h;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0de6, code lost:
    
        if (r1 >= r33.f32536i) goto L699;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0de8, code lost:
    
        J(r33.f32534g[r1], r13, null);
        r1 = r1 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0df5, code lost:
    
        if (r10 != 0) goto L598;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0df7, code lost:
    
        if (r4 != r5) goto L596;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0dff, code lost:
    
        throw new com.google.android.recaptcha.internal.C2392c0("Failed to parse the message.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0e04, code lost:
    
        return r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0e00, code lost:
    
        if (r4 > r5) goto L601;
     */
    /* JADX WARN: Code restructure failed: missing block: B:580:0x0306, code lost:
    
        r9 = r20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0e02, code lost:
    
        if (r15 != r10) goto L601;
     */
    /* JADX WARN: Code restructure failed: missing block: B:605:0x00db, code lost:
    
        r5 = r37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:606:0x00dd, code lost:
    
        r3 = r9;
        r9 = r10;
        r6 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:607:0x00e0, code lost:
    
        r8 = r12;
        r7 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0e0a, code lost:
    
        throw new com.google.android.recaptcha.internal.C2392c0("Failed to parse the message.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:621:0x014a, code lost:
    
        r3 = r2;
        r2 = r1;
        r1 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:673:0x0300, code lost:
    
        r3 = r10;
        r6 = r11;
        r8 = r12;
        r7 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:674:0x0304, code lost:
    
        r15 = r18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:690:0x037d, code lost:
    
        r3 = r10;
        r6 = r11;
        r8 = r12;
        r7 = r13;
        r1 = r15;
     */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0a75 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0a89 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0d7e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0d93 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int x(java.lang.Object r34, byte[] r35, int r36, int r37, int r38, com.google.android.gms.internal.measurement.P r39) {
        /*
            Method dump skipped, instructions count: 3740
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.recaptcha.internal.C2491n0.x(java.lang.Object, byte[], int, int, int, com.google.android.gms.internal.measurement.P):int");
    }
}
