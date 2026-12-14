package com.google.android.gms.internal.auth;

import com.google.android.material.button.MaterialButton;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.oppwa.mobile.connect.BuildConfig;
import java.lang.reflect.Field;
import java.util.Arrays;
import sun.misc.Unsafe;

/* renamed from: com.google.android.gms.internal.auth.p0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2077p0 implements InterfaceC2092x0 {

    /* renamed from: k, reason: collision with root package name */
    public static final int[] f29422k = new int[0];

    /* renamed from: l, reason: collision with root package name */
    public static final Unsafe f29423l = J0.e();

    /* renamed from: a, reason: collision with root package name */
    public final int[] f29424a;

    /* renamed from: b, reason: collision with root package name */
    public final Object[] f29425b;

    /* renamed from: c, reason: collision with root package name */
    public final int f29426c;

    /* renamed from: d, reason: collision with root package name */
    public final int f29427d;

    /* renamed from: e, reason: collision with root package name */
    public final M f29428e;

    /* renamed from: f, reason: collision with root package name */
    public final int[] f29429f;

    /* renamed from: g, reason: collision with root package name */
    public final int f29430g;

    /* renamed from: h, reason: collision with root package name */
    public final int f29431h;

    /* renamed from: i, reason: collision with root package name */
    public final AbstractC2061h0 f29432i;

    /* renamed from: j, reason: collision with root package name */
    public final B0 f29433j;

    public C2077p0(int[] iArr, Object[] objArr, int i10, int i11, M m, int[] iArr2, int i12, int i13, AbstractC2061h0 abstractC2061h0, B0 b0) {
        this.f29424a = iArr;
        this.f29425b = objArr;
        this.f29426c = i10;
        this.f29427d = i11;
        this.f29429f = iArr2;
        this.f29430g = i12;
        this.f29431h = i13;
        this.f29432i = abstractC2061h0;
        this.f29433j = b0;
        this.f29428e = m;
    }

    public static boolean l(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof Y) {
            return ((Y) obj).g();
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x0325  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0380  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0277  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x025f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.google.android.gms.internal.auth.C2077p0 o(com.google.android.gms.internal.auth.C2090w0 r34, com.google.android.gms.internal.auth.AbstractC2061h0 r35, com.google.android.gms.internal.auth.B0 r36) {
        /*
            Method dump skipped, instructions count: 1003
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.auth.C2077p0.o(com.google.android.gms.internal.auth.w0, com.google.android.gms.internal.auth.h0, com.google.android.gms.internal.auth.B0):com.google.android.gms.internal.auth.p0");
    }

    public static int p(Y y6, long j10) {
        return ((Integer) J0.d(j10, y6)).intValue();
    }

    public static int r(int i10) {
        return (i10 >>> 20) & 255;
    }

    public static Field x(String str, Class cls) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            String name = cls.getName();
            String arrays = Arrays.toString(declaredFields);
            StringBuilder p10 = j0.f.p("Field ", str, " for ", name, " not found. Known fields are ");
            p10.append(arrays);
            throw new RuntimeException(p10.toString());
        }
    }

    public final void A(int i10, Object obj) {
        int i11 = this.f29424a[i10 + 2];
        long j10 = 1048575 & i11;
        if (j10 == 1048575) {
            return;
        }
        J0.h(j10, (1 << (i11 >>> 20)) | J0.a(j10, obj), obj);
    }

    @Override // com.google.android.gms.internal.auth.InterfaceC2092x0
    public final void a(Object obj) {
        if (l(obj)) {
            if (obj instanceof Y) {
                Y y6 = (Y) obj;
                y6.f();
                y6.zza = 0;
                y6.d();
            }
            int[] iArr = this.f29424a;
            int length = iArr.length;
            for (int i10 = 0; i10 < length; i10 += 3) {
                int s6 = s(i10);
                int i11 = 1048575 & s6;
                int r5 = r(s6);
                long j10 = i11;
                if (r5 != 9) {
                    if (r5 != 60 && r5 != 68) {
                        switch (r5) {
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
                                this.f29432i.a(j10, obj);
                                break;
                            case 50:
                                Unsafe unsafe = f29423l;
                                Object object = unsafe.getObject(obj, j10);
                                if (object != null) {
                                    ((C2067k0) object).f29415a = false;
                                    unsafe.putObject(obj, j10, object);
                                    break;
                                } else {
                                    break;
                                }
                        }
                    } else if (m(iArr[i10], i10, obj)) {
                        u(i10).a(f29423l.getObject(obj, j10));
                    }
                }
                if (k(i10, obj)) {
                    u(i10).a(f29423l.getObject(obj, j10));
                }
            }
            this.f29433j.getClass();
            A0 a02 = ((Y) obj).zzc;
            if (a02.f29338d) {
                a02.f29338d = false;
            }
        }
    }

    @Override // com.google.android.gms.internal.auth.InterfaceC2092x0
    public final boolean b(Y y6, Y y10) {
        boolean b7;
        int[] iArr = this.f29424a;
        int length = iArr.length;
        int i10 = 0;
        while (true) {
            if (i10 < length) {
                int s6 = s(i10);
                long j10 = s6 & 1048575;
                switch (r(s6)) {
                    case 0:
                        if (!j(y6, y10, i10)) {
                            break;
                        } else {
                            I0 i02 = J0.f29361c;
                            if (Double.doubleToLongBits(i02.a(j10, y6)) != Double.doubleToLongBits(i02.a(j10, y10))) {
                                break;
                            } else {
                                continue;
                                i10 += 3;
                            }
                        }
                    case 1:
                        if (!j(y6, y10, i10)) {
                            break;
                        } else {
                            I0 i03 = J0.f29361c;
                            if (Float.floatToIntBits(i03.b(j10, y6)) != Float.floatToIntBits(i03.b(j10, y10))) {
                                break;
                            } else {
                                continue;
                                i10 += 3;
                            }
                        }
                    case 2:
                        if (j(y6, y10, i10) && J0.b(j10, y6) == J0.b(j10, y10)) {
                            continue;
                            i10 += 3;
                        }
                        break;
                    case 3:
                        if (j(y6, y10, i10) && J0.b(j10, y6) == J0.b(j10, y10)) {
                            continue;
                            i10 += 3;
                        }
                        break;
                    case 4:
                        if (j(y6, y10, i10) && J0.a(j10, y6) == J0.a(j10, y10)) {
                            continue;
                            i10 += 3;
                        }
                        break;
                    case 5:
                        if (j(y6, y10, i10) && J0.b(j10, y6) == J0.b(j10, y10)) {
                            continue;
                            i10 += 3;
                        }
                        break;
                    case 6:
                        if (j(y6, y10, i10) && J0.a(j10, y6) == J0.a(j10, y10)) {
                            continue;
                            i10 += 3;
                        }
                        break;
                    case 7:
                        if (!j(y6, y10, i10)) {
                            break;
                        } else {
                            I0 i04 = J0.f29361c;
                            if (i04.f(j10, y6) != i04.f(j10, y10)) {
                                break;
                            } else {
                                continue;
                                i10 += 3;
                            }
                        }
                    case 8:
                        if (j(y6, y10, i10) && y0.b(J0.d(j10, y6), J0.d(j10, y10))) {
                            continue;
                            i10 += 3;
                        }
                        break;
                    case 9:
                        if (j(y6, y10, i10) && y0.b(J0.d(j10, y6), J0.d(j10, y10))) {
                            continue;
                            i10 += 3;
                        }
                        break;
                    case 10:
                        if (j(y6, y10, i10) && y0.b(J0.d(j10, y6), J0.d(j10, y10))) {
                            continue;
                            i10 += 3;
                        }
                        break;
                    case 11:
                        if (j(y6, y10, i10) && J0.a(j10, y6) == J0.a(j10, y10)) {
                            continue;
                            i10 += 3;
                        }
                        break;
                    case 12:
                        if (j(y6, y10, i10) && J0.a(j10, y6) == J0.a(j10, y10)) {
                            continue;
                            i10 += 3;
                        }
                        break;
                    case 13:
                        if (j(y6, y10, i10) && J0.a(j10, y6) == J0.a(j10, y10)) {
                            continue;
                            i10 += 3;
                        }
                        break;
                    case 14:
                        if (j(y6, y10, i10) && J0.b(j10, y6) == J0.b(j10, y10)) {
                            continue;
                            i10 += 3;
                        }
                        break;
                    case 15:
                        if (j(y6, y10, i10) && J0.a(j10, y6) == J0.a(j10, y10)) {
                            continue;
                            i10 += 3;
                        }
                        break;
                    case 16:
                        if (j(y6, y10, i10) && J0.b(j10, y6) == J0.b(j10, y10)) {
                            continue;
                            i10 += 3;
                        }
                        break;
                    case 17:
                        if (j(y6, y10, i10) && y0.b(J0.d(j10, y6), J0.d(j10, y10))) {
                            continue;
                            i10 += 3;
                        }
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
                        b7 = y0.b(J0.d(j10, y6), J0.d(j10, y10));
                        break;
                    case 50:
                        b7 = y0.b(J0.d(j10, y6), J0.d(j10, y10));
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
                    case 60:
                    case 61:
                    case 62:
                    case 63:
                    case 64:
                    case 65:
                    case 66:
                    case 67:
                    case 68:
                        long j11 = iArr[i10 + 2] & 1048575;
                        if (J0.a(j11, y6) == J0.a(j11, y10) && y0.b(J0.d(j10, y6), J0.d(j10, y10))) {
                            continue;
                            i10 += 3;
                        }
                        break;
                    default:
                        i10 += 3;
                }
                if (b7) {
                    i10 += 3;
                }
            } else {
                this.f29433j.getClass();
                if (y6.zzc.equals(y10.zzc)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:105:0x0207, code lost:
    
        if (r4 != false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00e6, code lost:
    
        if (r4 != false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00e8, code lost:
    
        r8 = 1231;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00e9, code lost:
    
        r3 = r8 + r3;
     */
    @Override // com.google.android.gms.internal.auth.InterfaceC2092x0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int c(com.google.android.gms.internal.auth.Y r13) {
        /*
            Method dump skipped, instructions count: 760
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.auth.C2077p0.c(com.google.android.gms.internal.auth.Y):int");
    }

    @Override // com.google.android.gms.internal.auth.InterfaceC2092x0
    public final void d(Object obj, byte[] bArr, int i10, int i11, P p10) {
        n(obj, bArr, i10, i11, 0, p10);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.google.android.gms.internal.auth.InterfaceC2092x0
    public final void e(Object obj, Object obj2) {
        Object obj3;
        if (!l(obj)) {
            throw new IllegalArgumentException("Mutating immutable message: ".concat(String.valueOf(obj)));
        }
        obj2.getClass();
        int i10 = 0;
        while (true) {
            int[] iArr = this.f29424a;
            if (i10 >= iArr.length) {
                y0.a(this.f29433j, obj, obj2);
                return;
            }
            int s6 = s(i10);
            int i11 = iArr[i10];
            long j10 = s6 & 1048575;
            switch (r(s6)) {
                case 0:
                    if (k(i10, obj2)) {
                        I0 i02 = J0.f29361c;
                        obj3 = obj;
                        i02.d(obj3, j10, i02.a(j10, obj2));
                        A(i10, obj3);
                        break;
                    }
                    obj3 = obj;
                    break;
                case 1:
                    if (k(i10, obj2)) {
                        I0 i03 = J0.f29361c;
                        i03.e(obj, j10, i03.b(j10, obj2));
                        A(i10, obj);
                    }
                    obj3 = obj;
                    break;
                case 2:
                    if (k(i10, obj2)) {
                        J0.i(obj, j10, J0.b(j10, obj2));
                        A(i10, obj);
                    }
                    obj3 = obj;
                    break;
                case 3:
                    if (k(i10, obj2)) {
                        J0.i(obj, j10, J0.b(j10, obj2));
                        A(i10, obj);
                    }
                    obj3 = obj;
                    break;
                case 4:
                    if (k(i10, obj2)) {
                        J0.h(j10, J0.a(j10, obj2), obj);
                        A(i10, obj);
                    }
                    obj3 = obj;
                    break;
                case 5:
                    if (k(i10, obj2)) {
                        J0.i(obj, j10, J0.b(j10, obj2));
                        A(i10, obj);
                    }
                    obj3 = obj;
                    break;
                case 6:
                    if (k(i10, obj2)) {
                        J0.h(j10, J0.a(j10, obj2), obj);
                        A(i10, obj);
                    }
                    obj3 = obj;
                    break;
                case 7:
                    if (k(i10, obj2)) {
                        I0 i04 = J0.f29361c;
                        i04.c(obj, j10, i04.f(j10, obj2));
                        A(i10, obj);
                    }
                    obj3 = obj;
                    break;
                case 8:
                    if (k(i10, obj2)) {
                        J0.j(j10, obj, J0.d(j10, obj2));
                        A(i10, obj);
                    }
                    obj3 = obj;
                    break;
                case 9:
                    y(i10, obj, obj2);
                    obj3 = obj;
                    break;
                case 10:
                    if (k(i10, obj2)) {
                        J0.j(j10, obj, J0.d(j10, obj2));
                        A(i10, obj);
                    }
                    obj3 = obj;
                    break;
                case 11:
                    if (k(i10, obj2)) {
                        J0.h(j10, J0.a(j10, obj2), obj);
                        A(i10, obj);
                    }
                    obj3 = obj;
                    break;
                case 12:
                    if (k(i10, obj2)) {
                        J0.h(j10, J0.a(j10, obj2), obj);
                        A(i10, obj);
                    }
                    obj3 = obj;
                    break;
                case 13:
                    if (k(i10, obj2)) {
                        J0.h(j10, J0.a(j10, obj2), obj);
                        A(i10, obj);
                    }
                    obj3 = obj;
                    break;
                case 14:
                    if (k(i10, obj2)) {
                        J0.i(obj, j10, J0.b(j10, obj2));
                        A(i10, obj);
                    }
                    obj3 = obj;
                    break;
                case 15:
                    if (k(i10, obj2)) {
                        J0.h(j10, J0.a(j10, obj2), obj);
                        A(i10, obj);
                    }
                    obj3 = obj;
                    break;
                case 16:
                    if (k(i10, obj2)) {
                        J0.i(obj, j10, J0.b(j10, obj2));
                        A(i10, obj);
                    }
                    obj3 = obj;
                    break;
                case 17:
                    y(i10, obj, obj2);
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
                    this.f29432i.b(j10, obj, obj2);
                    obj3 = obj;
                    break;
                case 50:
                    Class cls = y0.f29477a;
                    J0.j(j10, obj, C2069l0.a(J0.d(j10, obj), J0.d(j10, obj2)));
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
                    if (m(i11, i10, obj2)) {
                        J0.j(j10, obj, J0.d(j10, obj2));
                        J0.h(iArr[i10 + 2] & 1048575, i11, obj);
                    }
                    obj3 = obj;
                    break;
                case 60:
                    z(i10, obj, obj2);
                    obj3 = obj;
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (m(i11, i10, obj2)) {
                        J0.j(j10, obj, J0.d(j10, obj2));
                        J0.h(iArr[i10 + 2] & 1048575, i11, obj);
                    }
                    obj3 = obj;
                    break;
                case 68:
                    z(i10, obj, obj2);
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

    @Override // com.google.android.gms.internal.auth.InterfaceC2092x0
    public final Y f() {
        return ((Y) this.f29428e).b();
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x00e1, code lost:
    
        return false;
     */
    @Override // com.google.android.gms.internal.auth.InterfaceC2092x0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean g(java.lang.Object r13) {
        /*
            Method dump skipped, instructions count: 231
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.auth.C2077p0.g(java.lang.Object):boolean");
    }

    public final void h(int i10, Object obj, Object obj2) {
        f29423l.putObject(obj, s(i10) & 1048575, obj2);
        A(i10, obj);
    }

    public final void i(Object obj, int i10, Object obj2, int i11) {
        f29423l.putObject(obj, s(i11) & 1048575, obj2);
        J0.h(this.f29424a[i11 + 2] & 1048575, i10, obj);
    }

    public final boolean j(Y y6, Y y10, int i10) {
        return k(i10, y6) == k(i10, y10);
    }

    public final boolean k(int i10, Object obj) {
        int i11 = this.f29424a[i10 + 2];
        long j10 = i11 & 1048575;
        if (j10 == 1048575) {
            int s6 = s(i10);
            long j11 = s6 & 1048575;
            switch (r(s6)) {
                case 0:
                    if (Double.doubleToRawLongBits(J0.f29361c.a(j11, obj)) == 0) {
                        return false;
                    }
                    break;
                case 1:
                    if (Float.floatToRawIntBits(J0.f29361c.b(j11, obj)) == 0) {
                        return false;
                    }
                    break;
                case 2:
                    if (J0.b(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 3:
                    if (J0.b(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 4:
                    if (J0.a(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 5:
                    if (J0.b(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 6:
                    if (J0.a(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 7:
                    return J0.f29361c.f(j11, obj);
                case 8:
                    Object d7 = J0.d(j11, obj);
                    if (d7 instanceof String) {
                        if (((String) d7).isEmpty()) {
                            return false;
                        }
                    } else {
                        if (!(d7 instanceof T)) {
                            throw new IllegalArgumentException();
                        }
                        if (T.f29385c.equals(d7)) {
                            return false;
                        }
                    }
                    break;
                case 9:
                    if (J0.d(j11, obj) == null) {
                        return false;
                    }
                    break;
                case 10:
                    if (T.f29385c.equals(J0.d(j11, obj))) {
                        return false;
                    }
                    break;
                case 11:
                    if (J0.a(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 12:
                    if (J0.a(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 13:
                    if (J0.a(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 14:
                    if (J0.b(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 15:
                    if (J0.a(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 16:
                    if (J0.b(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 17:
                    if (J0.d(j11, obj) == null) {
                        return false;
                    }
                    break;
                default:
                    throw new IllegalArgumentException();
            }
        } else if (((1 << (i11 >>> 20)) & J0.a(j10, obj)) == 0) {
            return false;
        }
        return true;
    }

    public final boolean m(int i10, int i11, Object obj) {
        return J0.a((long) (this.f29424a[i11 + 2] & 1048575), obj) == i10;
    }

    /* JADX WARN: Code restructure failed: missing block: B:47:0x0cde, code lost:
    
        if (r9 == 1048575) goto L608;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0ce0, code lost:
    
        r1.putInt(r13, r9, r14);
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0ce4, code lost:
    
        r1 = r33.f29430g;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0ce8, code lost:
    
        if (r1 >= r33.f29431h) goto L762;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0cea, code lost:
    
        r2 = r33.f29429f[r1];
        r3 = r36[r2];
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0cfe, code lost:
    
        if (com.google.android.gms.internal.auth.J0.d(s(r2) & 1048575, r13) != null) goto L614;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0d01, code lost:
    
        t(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:560:0x00e8, code lost:
    
        r8 = r11;
        r6 = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0d04, code lost:
    
        r1 = r1 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:576:0x0429, code lost:
    
        r9 = r36;
        r5 = r37;
        r3 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:577:0x042e, code lost:
    
        r8 = r11;
        r6 = r12;
        r7 = r13;
        r15 = r20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0d09, code lost:
    
        if (r10 != 0) goto L622;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0d0b, code lost:
    
        if (r4 != r5) goto L620;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0d13, code lost:
    
        throw new com.google.android.gms.internal.auth.C2051c0("Failed to parse the message.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0d18, code lost:
    
        return r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0d14, code lost:
    
        if (r4 > r5) goto L625;
     */
    /* JADX WARN: Code restructure failed: missing block: B:672:0x02e2, code lost:
    
        throw com.google.android.gms.internal.auth.C2051c0.a();
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0d16, code lost:
    
        if (r15 != r10) goto L625;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0d1e, code lost:
    
        throw new com.google.android.gms.internal.auth.C2051c0("Failed to parse the message.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:704:0x0343, code lost:
    
        throw com.google.android.gms.internal.auth.C2051c0.a();
     */
    /* JADX WARN: Code restructure failed: missing block: B:720:0x028f, code lost:
    
        throw com.google.android.gms.internal.auth.C2051c0.a();
     */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0a1b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0a2e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0c7f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0c94 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:654:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0cb4  */
    /* JADX WARN: Removed duplicated region for block: B:773:0x005b A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int n(java.lang.Object r34, byte[] r35, int r36, int r37, int r38, com.google.android.gms.internal.auth.P r39) {
        /*
            Method dump skipped, instructions count: 3520
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.auth.C2077p0.n(java.lang.Object, byte[], int, int, int, com.google.android.gms.internal.auth.P):int");
    }

    public final int q(int i10, int i11) {
        int[] iArr = this.f29424a;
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

    public final int s(int i10) {
        return this.f29424a[i10 + 1];
    }

    public final void t(int i10) {
        int i11 = i10 / 3;
        if (this.f29425b[i11 + i11 + 1] != null) {
            throw new ClassCastException();
        }
    }

    public final InterfaceC2092x0 u(int i10) {
        int i11 = i10 / 3;
        int i12 = i11 + i11;
        Object[] objArr = this.f29425b;
        InterfaceC2092x0 interfaceC2092x0 = (InterfaceC2092x0) objArr[i12];
        if (interfaceC2092x0 != null) {
            return interfaceC2092x0;
        }
        InterfaceC2092x0 a2 = C2086u0.f29455c.a((Class) objArr[i12 + 1]);
        objArr[i12] = a2;
        return a2;
    }

    public final Object v(int i10, Object obj) {
        InterfaceC2092x0 u = u(i10);
        int s6 = s(i10) & 1048575;
        if (!k(i10, obj)) {
            return u.f();
        }
        Object object = f29423l.getObject(obj, s6);
        if (l(object)) {
            return object;
        }
        Y f6 = u.f();
        if (object != null) {
            u.e(f6, object);
        }
        return f6;
    }

    public final Object w(int i10, int i11, Object obj) {
        InterfaceC2092x0 u = u(i11);
        if (!m(i10, i11, obj)) {
            return u.f();
        }
        Object object = f29423l.getObject(obj, s(i11) & 1048575);
        if (l(object)) {
            return object;
        }
        Y f6 = u.f();
        if (object != null) {
            u.e(f6, object);
        }
        return f6;
    }

    public final void y(int i10, Object obj, Object obj2) {
        if (k(i10, obj2)) {
            int s6 = s(i10) & 1048575;
            Unsafe unsafe = f29423l;
            long j10 = s6;
            Object object = unsafe.getObject(obj2, j10);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.f29424a[i10] + " is present but null: " + obj2.toString());
            }
            InterfaceC2092x0 u = u(i10);
            if (!k(i10, obj)) {
                if (l(object)) {
                    Y f6 = u.f();
                    u.e(f6, object);
                    unsafe.putObject(obj, j10, f6);
                } else {
                    unsafe.putObject(obj, j10, object);
                }
                A(i10, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, j10);
            if (!l(object2)) {
                Y f10 = u.f();
                u.e(f10, object2);
                unsafe.putObject(obj, j10, f10);
                object2 = f10;
            }
            u.e(object2, object);
        }
    }

    public final void z(int i10, Object obj, Object obj2) {
        int[] iArr = this.f29424a;
        int i11 = iArr[i10];
        if (m(i11, i10, obj2)) {
            int s6 = s(i10) & 1048575;
            Unsafe unsafe = f29423l;
            long j10 = s6;
            Object object = unsafe.getObject(obj2, j10);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + iArr[i10] + " is present but null: " + obj2.toString());
            }
            InterfaceC2092x0 u = u(i10);
            if (!m(i11, i10, obj)) {
                if (l(object)) {
                    Y f6 = u.f();
                    u.e(f6, object);
                    unsafe.putObject(obj, j10, f6);
                } else {
                    unsafe.putObject(obj, j10, object);
                }
                J0.h(iArr[i10 + 2] & 1048575, i11, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, j10);
            if (!l(object2)) {
                Y f10 = u.f();
                u.e(f10, object2);
                unsafe.putObject(obj, j10, f10);
                object2 = f10;
            }
            u.e(object2, object);
        }
    }
}
