package androidx.datastore.preferences.protobuf;

import com.google.android.material.button.MaterialButton;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.oppwa.mobile.connect.BuildConfig;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.List;
import sun.misc.Unsafe;

/* loaded from: classes.dex */
public final class Q implements a0 {
    public static final int[] n = new int[0];

    /* renamed from: o, reason: collision with root package name */
    public static final Unsafe f21225o = n0.i();

    /* renamed from: a, reason: collision with root package name */
    public final int[] f21226a;

    /* renamed from: b, reason: collision with root package name */
    public final Object[] f21227b;

    /* renamed from: c, reason: collision with root package name */
    public final int f21228c;

    /* renamed from: d, reason: collision with root package name */
    public final int f21229d;

    /* renamed from: e, reason: collision with root package name */
    public final AbstractC1267a f21230e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f21231f;

    /* renamed from: g, reason: collision with root package name */
    public final int[] f21232g;

    /* renamed from: h, reason: collision with root package name */
    public final int f21233h;

    /* renamed from: i, reason: collision with root package name */
    public final int f21234i;

    /* renamed from: j, reason: collision with root package name */
    public final T f21235j;

    /* renamed from: k, reason: collision with root package name */
    public final F f21236k;

    /* renamed from: l, reason: collision with root package name */
    public final f0 f21237l;
    public final M m;

    public Q(int[] iArr, Object[] objArr, int i10, int i11, AbstractC1267a abstractC1267a, int[] iArr2, int i12, int i13, T t9, F f6, f0 f0Var, C1283q c1283q, M m) {
        this.f21226a = iArr;
        this.f21227b = objArr;
        this.f21228c = i10;
        this.f21229d = i11;
        this.f21231f = abstractC1267a instanceof AbstractC1290y;
        this.f21232g = iArr2;
        this.f21233h = i12;
        this.f21234i = i13;
        this.f21235j = t9;
        this.f21236k = f6;
        this.f21237l = f0Var;
        this.f21230e = abstractC1267a;
        this.m = m;
    }

    public static Field F(String str, Class cls) {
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

    public static int K(int i10) {
        return (i10 & 267386880) >>> 20;
    }

    public static boolean p(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof AbstractC1290y) {
            return ((AbstractC1290y) obj).g();
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x035a  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x03bb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static androidx.datastore.preferences.protobuf.Q w(androidx.datastore.preferences.protobuf.Z r36, androidx.datastore.preferences.protobuf.T r37, androidx.datastore.preferences.protobuf.F r38, androidx.datastore.preferences.protobuf.f0 r39, androidx.datastore.preferences.protobuf.C1283q r40, androidx.datastore.preferences.protobuf.M r41) {
        /*
            Method dump skipped, instructions count: 1058
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.Q.w(androidx.datastore.preferences.protobuf.Z, androidx.datastore.preferences.protobuf.T, androidx.datastore.preferences.protobuf.F, androidx.datastore.preferences.protobuf.f0, androidx.datastore.preferences.protobuf.q, androidx.datastore.preferences.protobuf.M):androidx.datastore.preferences.protobuf.Q");
    }

    public static long x(int i10) {
        return i10 & 1048575;
    }

    public static int y(long j10, Object obj) {
        return ((Integer) n0.f21309c.h(j10, obj)).intValue();
    }

    public static long z(long j10, Object obj) {
        return ((Long) n0.f21309c.h(j10, obj)).longValue();
    }

    public final int A(int i10) {
        if (i10 >= this.f21228c && i10 <= this.f21229d) {
            int[] iArr = this.f21226a;
            int length = (iArr.length / 3) - 1;
            int i11 = 0;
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
        }
        return -1;
    }

    public final void B(Object obj, long j10, C1277k c1277k, a0 a0Var, C1282p c1282p) {
        int u;
        this.f21236k.getClass();
        A a2 = F.a(j10, obj);
        Bd.f fVar = c1277k.f21295a;
        int i10 = c1277k.f21296b;
        if ((i10 & 7) != 3) {
            throw C.b();
        }
        do {
            AbstractC1290y c2 = a0Var.c();
            c1277k.b(c2, a0Var, c1282p);
            a0Var.a(c2);
            a2.add(c2);
            if (fVar.c() || c1277k.f21298d != 0) {
                return;
            } else {
                u = fVar.u();
            }
        } while (u == i10);
        c1277k.f21298d = u;
    }

    public final void C(Object obj, int i10, C1277k c1277k, a0 a0Var, C1282p c1282p) {
        int u;
        this.f21236k.getClass();
        A a2 = F.a(i10 & 1048575, obj);
        Bd.f fVar = c1277k.f21295a;
        int i11 = c1277k.f21296b;
        if ((i11 & 7) != 2) {
            throw C.b();
        }
        do {
            AbstractC1290y c2 = a0Var.c();
            c1277k.c(c2, a0Var, c1282p);
            a0Var.a(c2);
            a2.add(c2);
            if (fVar.c() || c1277k.f21298d != 0) {
                return;
            } else {
                u = fVar.u();
            }
        } while (u == i11);
        c1277k.f21298d = u;
    }

    public final void D(int i10, C1277k c1277k, Object obj) {
        if ((536870912 & i10) != 0) {
            c1277k.w(2);
            n0.o(i10 & 1048575, obj, c1277k.f21295a.t());
        } else if (!this.f21231f) {
            n0.o(i10 & 1048575, obj, c1277k.e());
        } else {
            c1277k.w(2);
            n0.o(i10 & 1048575, obj, c1277k.f21295a.s());
        }
    }

    public final void E(int i10, C1277k c1277k, Object obj) {
        int i11 = 536870912 & i10;
        F f6 = this.f21236k;
        if (i11 != 0) {
            f6.getClass();
            c1277k.s(F.a(i10 & 1048575, obj), true);
        } else {
            f6.getClass();
            c1277k.s(F.a(i10 & 1048575, obj), false);
        }
    }

    public final void G(int i10, Object obj) {
        int i11 = this.f21226a[i10 + 2];
        long j10 = 1048575 & i11;
        if (j10 == 1048575) {
            return;
        }
        n0.m(j10, (1 << (i11 >>> 20)) | n0.f21309c.f(j10, obj), obj);
    }

    public final void H(int i10, int i11, Object obj) {
        n0.m(this.f21226a[i11 + 2] & 1048575, i10, obj);
    }

    public final void I(Object obj, int i10, AbstractC1267a abstractC1267a) {
        f21225o.putObject(obj, L(i10) & 1048575, abstractC1267a);
        G(i10, obj);
    }

    public final void J(Object obj, int i10, int i11, AbstractC1267a abstractC1267a) {
        f21225o.putObject(obj, L(i11) & 1048575, abstractC1267a);
        H(i10, i11, obj);
    }

    public final int L(int i10) {
        return this.f21226a[i10 + 1];
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0376  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x037f  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x038c  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0398  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x03b1  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x03bf  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x03c9  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x03df  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x03e7  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x03ed  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x03f4  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0400  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x040b  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0416  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x041d  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0344 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x033b  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x034a  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x035c  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x036d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void M(java.lang.Object r34, androidx.datastore.preferences.protobuf.J r35) {
        /*
            Method dump skipped, instructions count: 2544
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.Q.M(java.lang.Object, androidx.datastore.preferences.protobuf.J):void");
    }

    @Override // androidx.datastore.preferences.protobuf.a0
    public final void a(Object obj) {
        if (p(obj)) {
            if (obj instanceof AbstractC1290y) {
                AbstractC1290y abstractC1290y = (AbstractC1290y) obj;
                abstractC1290y.k(Integer.MAX_VALUE);
                abstractC1290y.memoizedHashCode = 0;
                abstractC1290y.h();
            }
            int[] iArr = this.f21226a;
            int length = iArr.length;
            for (int i10 = 0; i10 < length; i10 += 3) {
                int L10 = L(i10);
                long j10 = 1048575 & L10;
                int K5 = K(L10);
                if (K5 != 9) {
                    if (K5 != 60 && K5 != 68) {
                        switch (K5) {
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
                                this.f21236k.getClass();
                                AbstractC1268b abstractC1268b = (AbstractC1268b) ((A) n0.f21309c.h(j10, obj));
                                if (abstractC1268b.f21253a) {
                                    abstractC1268b.f21253a = false;
                                    break;
                                } else {
                                    break;
                                }
                            case 50:
                                Unsafe unsafe = f21225o;
                                Object object = unsafe.getObject(obj, j10);
                                if (object != null) {
                                    this.m.getClass();
                                    ((L) object).f21221a = false;
                                    unsafe.putObject(obj, j10, object);
                                    break;
                                } else {
                                    break;
                                }
                        }
                    } else if (q(iArr[i10], i10, obj)) {
                        m(i10).a(f21225o.getObject(obj, j10));
                    }
                }
                if (n(i10, obj)) {
                    m(i10).a(f21225o.getObject(obj, j10));
                }
            }
            ((h0) this.f21237l).getClass();
            g0 g0Var = ((AbstractC1290y) obj).unknownFields;
            if (g0Var.f21279e) {
                g0Var.f21279e = false;
            }
        }
    }

    @Override // androidx.datastore.preferences.protobuf.a0
    public final boolean b(Object obj) {
        int i10;
        int i11;
        int i12;
        int i13 = 1048575;
        int i14 = 0;
        int i15 = 0;
        while (i15 < this.f21233h) {
            int i16 = this.f21232g[i15];
            int[] iArr = this.f21226a;
            int i17 = iArr[i16];
            int L10 = L(i16);
            int i18 = iArr[i16 + 2];
            int i19 = i18 & 1048575;
            int i20 = 1 << (i18 >>> 20);
            if (i19 != i13) {
                if (i19 != 1048575) {
                    i14 = f21225o.getInt(obj, i19);
                }
                i11 = i16;
                i12 = i14;
                i10 = i19;
            } else {
                int i21 = i14;
                i10 = i13;
                i11 = i16;
                i12 = i21;
            }
            if ((268435456 & L10) == 0 || o(obj, i11, i10, i12, i20)) {
                int K5 = K(L10);
                if (K5 == 9 || K5 == 17) {
                    if (o(obj, i11, i10, i12, i20)) {
                        if (!m(i11).b(n0.f21309c.h(L10 & 1048575, obj))) {
                        }
                    } else {
                        continue;
                    }
                    i15++;
                    i13 = i10;
                    i14 = i12;
                } else {
                    if (K5 != 27) {
                        if (K5 == 60 || K5 == 68) {
                            if (q(i17, i11, obj)) {
                                if (!m(i11).b(n0.f21309c.h(L10 & 1048575, obj))) {
                                }
                            } else {
                                continue;
                            }
                            i15++;
                            i13 = i10;
                            i14 = i12;
                        } else if (K5 != 49) {
                            if (K5 != 50) {
                                continue;
                            } else {
                                Object h6 = n0.f21309c.h(L10 & 1048575, obj);
                                this.m.getClass();
                                L l10 = (L) h6;
                                if (l10.isEmpty()) {
                                    continue;
                                } else {
                                    if (((v0) ((K) this.f21227b[(i11 / 3) * 2]).f21219a.f1974c).f21335a != w0.f21347i) {
                                        continue;
                                    } else {
                                        a0 a0Var = null;
                                        for (Object obj2 : l10.values()) {
                                            if (a0Var == null) {
                                                a0Var = X.f21243c.a(obj2.getClass());
                                            }
                                            if (!a0Var.b(obj2)) {
                                            }
                                        }
                                    }
                                }
                            }
                            i15++;
                            i13 = i10;
                            i14 = i12;
                        }
                    }
                    List list = (List) n0.f21309c.h(L10 & 1048575, obj);
                    if (list.isEmpty()) {
                        continue;
                    } else {
                        a0 m = m(i11);
                        for (int i22 = 0; i22 < list.size(); i22++) {
                            if (m.b(list.get(i22))) {
                            }
                        }
                    }
                    i15++;
                    i13 = i10;
                    i14 = i12;
                }
            }
            return false;
        }
        return true;
    }

    @Override // androidx.datastore.preferences.protobuf.a0
    public final AbstractC1290y c() {
        this.f21235j.getClass();
        return ((AbstractC1290y) this.f21230e).i();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // androidx.datastore.preferences.protobuf.a0
    public final void d(Object obj, Object obj2) {
        Object obj3;
        if (!p(obj)) {
            throw new IllegalArgumentException(Rh.C.m(obj, "Mutating immutable message: "));
        }
        obj2.getClass();
        int i10 = 0;
        while (true) {
            int[] iArr = this.f21226a;
            if (i10 >= iArr.length) {
                b0.k(this.f21237l, obj, obj2);
                return;
            }
            int L10 = L(i10);
            long j10 = 1048575 & L10;
            int i11 = iArr[i10];
            switch (K(L10)) {
                case 0:
                    if (n(i10, obj2)) {
                        m0 m0Var = n0.f21309c;
                        obj3 = obj;
                        m0Var.l(obj3, j10, m0Var.d(j10, obj2));
                        G(i10, obj3);
                        break;
                    }
                    obj3 = obj;
                    break;
                case 1:
                    if (n(i10, obj2)) {
                        m0 m0Var2 = n0.f21309c;
                        m0Var2.m(obj, j10, m0Var2.e(j10, obj2));
                        G(i10, obj);
                    }
                    obj3 = obj;
                    break;
                case 2:
                    if (n(i10, obj2)) {
                        n0.n(obj, j10, n0.f21309c.g(j10, obj2));
                        G(i10, obj);
                    }
                    obj3 = obj;
                    break;
                case 3:
                    if (n(i10, obj2)) {
                        n0.n(obj, j10, n0.f21309c.g(j10, obj2));
                        G(i10, obj);
                    }
                    obj3 = obj;
                    break;
                case 4:
                    if (n(i10, obj2)) {
                        n0.m(j10, n0.f21309c.f(j10, obj2), obj);
                        G(i10, obj);
                    }
                    obj3 = obj;
                    break;
                case 5:
                    if (n(i10, obj2)) {
                        n0.n(obj, j10, n0.f21309c.g(j10, obj2));
                        G(i10, obj);
                    }
                    obj3 = obj;
                    break;
                case 6:
                    if (n(i10, obj2)) {
                        n0.m(j10, n0.f21309c.f(j10, obj2), obj);
                        G(i10, obj);
                    }
                    obj3 = obj;
                    break;
                case 7:
                    if (n(i10, obj2)) {
                        m0 m0Var3 = n0.f21309c;
                        m0Var3.j(obj, j10, m0Var3.c(j10, obj2));
                        G(i10, obj);
                    }
                    obj3 = obj;
                    break;
                case 8:
                    if (n(i10, obj2)) {
                        n0.o(j10, obj, n0.f21309c.h(j10, obj2));
                        G(i10, obj);
                    }
                    obj3 = obj;
                    break;
                case 9:
                    s(i10, obj, obj2);
                    obj3 = obj;
                    break;
                case 10:
                    if (n(i10, obj2)) {
                        n0.o(j10, obj, n0.f21309c.h(j10, obj2));
                        G(i10, obj);
                    }
                    obj3 = obj;
                    break;
                case 11:
                    if (n(i10, obj2)) {
                        n0.m(j10, n0.f21309c.f(j10, obj2), obj);
                        G(i10, obj);
                    }
                    obj3 = obj;
                    break;
                case 12:
                    if (n(i10, obj2)) {
                        n0.m(j10, n0.f21309c.f(j10, obj2), obj);
                        G(i10, obj);
                    }
                    obj3 = obj;
                    break;
                case 13:
                    if (n(i10, obj2)) {
                        n0.m(j10, n0.f21309c.f(j10, obj2), obj);
                        G(i10, obj);
                    }
                    obj3 = obj;
                    break;
                case 14:
                    if (n(i10, obj2)) {
                        n0.n(obj, j10, n0.f21309c.g(j10, obj2));
                        G(i10, obj);
                    }
                    obj3 = obj;
                    break;
                case 15:
                    if (n(i10, obj2)) {
                        n0.m(j10, n0.f21309c.f(j10, obj2), obj);
                        G(i10, obj);
                    }
                    obj3 = obj;
                    break;
                case 16:
                    if (n(i10, obj2)) {
                        n0.n(obj, j10, n0.f21309c.g(j10, obj2));
                        G(i10, obj);
                    }
                    obj3 = obj;
                    break;
                case 17:
                    s(i10, obj, obj2);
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
                    this.f21236k.getClass();
                    m0 m0Var4 = n0.f21309c;
                    A a2 = (A) m0Var4.h(j10, obj);
                    A a10 = (A) m0Var4.h(j10, obj2);
                    int size = a2.size();
                    int size2 = a10.size();
                    if (size > 0 && size2 > 0) {
                        if (!((AbstractC1268b) a2).f21253a) {
                            a2 = ((Y) a2).r(size2 + size);
                        }
                        a2.addAll(a10);
                    }
                    if (size > 0) {
                        a10 = a2;
                    }
                    n0.o(j10, obj, a10);
                    obj3 = obj;
                    break;
                case 50:
                    Class cls = b0.f21254a;
                    m0 m0Var5 = n0.f21309c;
                    Object h6 = m0Var5.h(j10, obj);
                    Object h10 = m0Var5.h(j10, obj2);
                    this.m.getClass();
                    n0.o(j10, obj, M.a(h6, h10));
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
                    if (q(i11, i10, obj2)) {
                        n0.o(j10, obj, n0.f21309c.h(j10, obj2));
                        H(i11, i10, obj);
                    }
                    obj3 = obj;
                    break;
                case 60:
                    t(i10, obj, obj2);
                    obj3 = obj;
                    break;
                case 61:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (q(i11, i10, obj2)) {
                        n0.o(j10, obj, n0.f21309c.h(j10, obj2));
                        H(i11, i10, obj);
                    }
                    obj3 = obj;
                    break;
                case 68:
                    t(i10, obj, obj2);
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

    @Override // androidx.datastore.preferences.protobuf.a0
    public final void e(Object obj, J j10) {
        j10.getClass();
        M(obj, j10);
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    @Override // androidx.datastore.preferences.protobuf.a0
    public final void f(java.lang.Object r19, androidx.datastore.preferences.protobuf.C1277k r20, androidx.datastore.preferences.protobuf.C1282p r21) {
        /*
            Method dump skipped, instructions count: 1874
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.Q.f(java.lang.Object, androidx.datastore.preferences.protobuf.k, androidx.datastore.preferences.protobuf.p):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:122:0x0321  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0330  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0341  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0352  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x035b  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0364  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0371  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x037d  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0396  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x03a4  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x03ae  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x03c4  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x03cc  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x03d2  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x03d9  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x03e5  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x03f0  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x03fb  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0402  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x032a A[SYNTHETIC] */
    @Override // androidx.datastore.preferences.protobuf.a0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int g(androidx.datastore.preferences.protobuf.AbstractC1290y r30) {
        /*
            Method dump skipped, instructions count: 2670
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.Q.g(androidx.datastore.preferences.protobuf.y):int");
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
    @Override // androidx.datastore.preferences.protobuf.a0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int h(androidx.datastore.preferences.protobuf.AbstractC1290y r12) {
        /*
            Method dump skipped, instructions count: 796
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.Q.h(androidx.datastore.preferences.protobuf.y):int");
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0074, code lost:
    
        if (androidx.datastore.preferences.protobuf.b0.l(r5.h(r7, r12), r5.h(r7, r13)) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x008a, code lost:
    
        if (r5.g(r7, r12) == r5.g(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x009e, code lost:
    
        if (r5.f(r7, r12) == r5.f(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00b4, code lost:
    
        if (r5.g(r7, r12) == r5.g(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00c8, code lost:
    
        if (r5.f(r7, r12) == r5.f(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00dc, code lost:
    
        if (r5.f(r7, r12) == r5.f(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00f0, code lost:
    
        if (r5.f(r7, r12) == r5.f(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0108, code lost:
    
        if (androidx.datastore.preferences.protobuf.b0.l(r5.h(r7, r12), r5.h(r7, r13)) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0120, code lost:
    
        if (androidx.datastore.preferences.protobuf.b0.l(r5.h(r7, r12), r5.h(r7, r13)) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0138, code lost:
    
        if (androidx.datastore.preferences.protobuf.b0.l(r5.h(r7, r12), r5.h(r7, r13)) != false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x014c, code lost:
    
        if (r5.c(r7, r12) == r5.c(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0160, code lost:
    
        if (r5.f(r7, r12) == r5.f(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0176, code lost:
    
        if (r5.g(r7, r12) == r5.g(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x018a, code lost:
    
        if (r5.f(r7, r12) == r5.f(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x019f, code lost:
    
        if (r5.g(r7, r12) == r5.g(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x01b4, code lost:
    
        if (r5.g(r7, r12) == r5.g(r7, r13)) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x01cf, code lost:
    
        if (java.lang.Float.floatToIntBits(r5.e(r7, r12)) == java.lang.Float.floatToIntBits(r5.e(r7, r13))) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x01ec, code lost:
    
        if (java.lang.Double.doubleToLongBits(r5.d(r7, r12)) == java.lang.Double.doubleToLongBits(r5.d(r7, r13))) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0039, code lost:
    
        if (androidx.datastore.preferences.protobuf.b0.l(r9.h(r7, r12), r9.h(r7, r13)) != false) goto L105;
     */
    @Override // androidx.datastore.preferences.protobuf.a0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean i(androidx.datastore.preferences.protobuf.AbstractC1290y r12, androidx.datastore.preferences.protobuf.AbstractC1290y r13) {
        /*
            Method dump skipped, instructions count: 666
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.Q.i(androidx.datastore.preferences.protobuf.y, androidx.datastore.preferences.protobuf.y):boolean");
    }

    public final boolean j(AbstractC1290y abstractC1290y, AbstractC1290y abstractC1290y2, int i10) {
        return n(i10, abstractC1290y) == n(i10, abstractC1290y2);
    }

    public final void k(int i10, Object obj, Object obj2) {
        int i11 = this.f21226a[i10];
        if (n0.f21309c.h(L(i10) & 1048575, obj) == null) {
            return;
        }
        l(i10);
    }

    public final void l(int i10) {
        if (this.f21227b[Rh.C.c(i10, 3, 2, 1)] != null) {
            throw new ClassCastException();
        }
    }

    public final a0 m(int i10) {
        int i11 = (i10 / 3) * 2;
        Object[] objArr = this.f21227b;
        a0 a0Var = (a0) objArr[i11];
        if (a0Var != null) {
            return a0Var;
        }
        a0 a2 = X.f21243c.a((Class) objArr[i11 + 1]);
        objArr[i11] = a2;
        return a2;
    }

    public final boolean n(int i10, Object obj) {
        int i11 = this.f21226a[i10 + 2];
        long j10 = i11 & 1048575;
        if (j10 == 1048575) {
            int L10 = L(i10);
            long j11 = L10 & 1048575;
            switch (K(L10)) {
                case 0:
                    if (Double.doubleToRawLongBits(n0.f21309c.d(j11, obj)) == 0) {
                        return false;
                    }
                    break;
                case 1:
                    if (Float.floatToRawIntBits(n0.f21309c.e(j11, obj)) == 0) {
                        return false;
                    }
                    break;
                case 2:
                    if (n0.f21309c.g(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 3:
                    if (n0.f21309c.g(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 4:
                    if (n0.f21309c.f(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 5:
                    if (n0.f21309c.g(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 6:
                    if (n0.f21309c.f(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 7:
                    return n0.f21309c.c(j11, obj);
                case 8:
                    Object h6 = n0.f21309c.h(j11, obj);
                    if (h6 instanceof String) {
                        return !((String) h6).isEmpty();
                    }
                    if (h6 instanceof C1273g) {
                        return !C1273g.f21270c.equals(h6);
                    }
                    throw new IllegalArgumentException();
                case 9:
                    if (n0.f21309c.h(j11, obj) == null) {
                        return false;
                    }
                    break;
                case 10:
                    return !C1273g.f21270c.equals(n0.f21309c.h(j11, obj));
                case 11:
                    if (n0.f21309c.f(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 12:
                    if (n0.f21309c.f(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 13:
                    if (n0.f21309c.f(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 14:
                    if (n0.f21309c.g(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 15:
                    if (n0.f21309c.f(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 16:
                    if (n0.f21309c.g(j11, obj) == 0) {
                        return false;
                    }
                    break;
                case 17:
                    if (n0.f21309c.h(j11, obj) == null) {
                        return false;
                    }
                    break;
                default:
                    throw new IllegalArgumentException();
            }
        } else if (((1 << (i11 >>> 20)) & n0.f21309c.f(j10, obj)) == 0) {
            return false;
        }
        return true;
    }

    public final boolean o(Object obj, int i10, int i11, int i12, int i13) {
        return i11 == 1048575 ? n(i10, obj) : (i12 & i13) != 0;
    }

    public final boolean q(int i10, int i11, Object obj) {
        return n0.f21309c.f((long) (this.f21226a[i11 + 2] & 1048575), obj) == i10;
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x009d, code lost:
    
        r10.put(r3, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00a0, code lost:
    
        r0.d(r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00a3, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void r(java.lang.Object r9, int r10, java.lang.Object r11, androidx.datastore.preferences.protobuf.C1282p r12, androidx.datastore.preferences.protobuf.C1277k r13) {
        /*
            r8 = this;
            int r10 = r8.L(r10)
            r0 = 1048575(0xfffff, float:1.469367E-39)
            r10 = r10 & r0
            long r0 = (long) r10
            androidx.datastore.preferences.protobuf.m0 r10 = androidx.datastore.preferences.protobuf.n0.f21309c
            java.lang.Object r10 = r10.h(r0, r9)
            androidx.datastore.preferences.protobuf.M r2 = r8.m
            if (r10 != 0) goto L20
            r2.getClass()
            androidx.datastore.preferences.protobuf.L r10 = androidx.datastore.preferences.protobuf.L.f21220b
            androidx.datastore.preferences.protobuf.L r10 = r10.b()
            androidx.datastore.preferences.protobuf.n0.o(r0, r9, r10)
            goto L37
        L20:
            r2.getClass()
            r3 = r10
            androidx.datastore.preferences.protobuf.L r3 = (androidx.datastore.preferences.protobuf.L) r3
            boolean r3 = r3.f21221a
            if (r3 != 0) goto L37
            androidx.datastore.preferences.protobuf.L r3 = androidx.datastore.preferences.protobuf.L.f21220b
            androidx.datastore.preferences.protobuf.L r3 = r3.b()
            androidx.datastore.preferences.protobuf.M.a(r3, r10)
            androidx.datastore.preferences.protobuf.n0.o(r0, r9, r3)
            r10 = r3
        L37:
            r2.getClass()
            androidx.datastore.preferences.protobuf.L r10 = (androidx.datastore.preferences.protobuf.L) r10
            androidx.datastore.preferences.protobuf.K r11 = (androidx.datastore.preferences.protobuf.K) r11
            Bd.o r9 = r11.f21219a
            r11 = 2
            r13.w(r11)
            Bd.f r0 = r13.f21295a
            int r1 = r0.v()
            int r1 = r0.e(r1)
            java.lang.Object r2 = r9.f1975d
            java.lang.String r3 = ""
            r4 = r2
        L53:
            int r5 = r13.a()     // Catch: java.lang.Throwable -> L77
            r6 = 2147483647(0x7fffffff, float:NaN)
            if (r5 == r6) goto L9d
            boolean r6 = r0.c()     // Catch: java.lang.Throwable -> L77
            if (r6 == 0) goto L63
            goto L9d
        L63:
            r6 = 1
            java.lang.String r7 = "Unable to parse map entry."
            if (r5 == r6) goto L86
            if (r5 == r11) goto L79
            boolean r5 = r13.x()     // Catch: java.lang.Throwable -> L77 androidx.datastore.preferences.protobuf.C.a -> L90
            if (r5 == 0) goto L71
            goto L53
        L71:
            androidx.datastore.preferences.protobuf.C r5 = new androidx.datastore.preferences.protobuf.C     // Catch: java.lang.Throwable -> L77 androidx.datastore.preferences.protobuf.C.a -> L90
            r5.<init>(r7)     // Catch: java.lang.Throwable -> L77 androidx.datastore.preferences.protobuf.C.a -> L90
            throw r5     // Catch: java.lang.Throwable -> L77 androidx.datastore.preferences.protobuf.C.a -> L90
        L77:
            r9 = move-exception
            goto La4
        L79:
            java.lang.Object r5 = r9.f1974c     // Catch: java.lang.Throwable -> L77 androidx.datastore.preferences.protobuf.C.a -> L90
            androidx.datastore.preferences.protobuf.v0 r5 = (androidx.datastore.preferences.protobuf.v0) r5     // Catch: java.lang.Throwable -> L77 androidx.datastore.preferences.protobuf.C.a -> L90
            java.lang.Class r6 = r2.getClass()     // Catch: java.lang.Throwable -> L77 androidx.datastore.preferences.protobuf.C.a -> L90
            java.lang.Object r4 = r13.i(r5, r6, r12)     // Catch: java.lang.Throwable -> L77 androidx.datastore.preferences.protobuf.C.a -> L90
            goto L53
        L86:
            java.lang.Object r5 = r9.f1973b     // Catch: java.lang.Throwable -> L77 androidx.datastore.preferences.protobuf.C.a -> L90
            androidx.datastore.preferences.protobuf.v0 r5 = (androidx.datastore.preferences.protobuf.v0) r5     // Catch: java.lang.Throwable -> L77 androidx.datastore.preferences.protobuf.C.a -> L90
            r6 = 0
            java.lang.Object r3 = r13.i(r5, r6, r6)     // Catch: java.lang.Throwable -> L77 androidx.datastore.preferences.protobuf.C.a -> L90
            goto L53
        L90:
            boolean r5 = r13.x()     // Catch: java.lang.Throwable -> L77
            if (r5 == 0) goto L97
            goto L53
        L97:
            androidx.datastore.preferences.protobuf.C r9 = new androidx.datastore.preferences.protobuf.C     // Catch: java.lang.Throwable -> L77
            r9.<init>(r7)     // Catch: java.lang.Throwable -> L77
            throw r9     // Catch: java.lang.Throwable -> L77
        L9d:
            r10.put(r3, r4)     // Catch: java.lang.Throwable -> L77
            r0.d(r1)
            return
        La4:
            r0.d(r1)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.datastore.preferences.protobuf.Q.r(java.lang.Object, int, java.lang.Object, androidx.datastore.preferences.protobuf.p, androidx.datastore.preferences.protobuf.k):void");
    }

    public final void s(int i10, Object obj, Object obj2) {
        if (n(i10, obj2)) {
            long L10 = L(i10) & 1048575;
            Unsafe unsafe = f21225o;
            Object object = unsafe.getObject(obj2, L10);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.f21226a[i10] + " is present but null: " + obj2);
            }
            a0 m = m(i10);
            if (!n(i10, obj)) {
                if (p(object)) {
                    AbstractC1290y c2 = m.c();
                    m.d(c2, object);
                    unsafe.putObject(obj, L10, c2);
                } else {
                    unsafe.putObject(obj, L10, object);
                }
                G(i10, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, L10);
            if (!p(object2)) {
                AbstractC1290y c4 = m.c();
                m.d(c4, object2);
                unsafe.putObject(obj, L10, c4);
                object2 = c4;
            }
            m.d(object2, object);
        }
    }

    public final void t(int i10, Object obj, Object obj2) {
        int[] iArr = this.f21226a;
        int i11 = iArr[i10];
        if (q(i11, i10, obj2)) {
            long L10 = L(i10) & 1048575;
            Unsafe unsafe = f21225o;
            Object object = unsafe.getObject(obj2, L10);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + iArr[i10] + " is present but null: " + obj2);
            }
            a0 m = m(i10);
            if (!q(i11, i10, obj)) {
                if (p(object)) {
                    AbstractC1290y c2 = m.c();
                    m.d(c2, object);
                    unsafe.putObject(obj, L10, c2);
                } else {
                    unsafe.putObject(obj, L10, object);
                }
                H(i11, i10, obj);
                return;
            }
            Object object2 = unsafe.getObject(obj, L10);
            if (!p(object2)) {
                AbstractC1290y c4 = m.c();
                m.d(c4, object2);
                unsafe.putObject(obj, L10, c4);
                object2 = c4;
            }
            m.d(object2, object);
        }
    }

    public final Object u(int i10, Object obj) {
        a0 m = m(i10);
        long L10 = L(i10) & 1048575;
        if (!n(i10, obj)) {
            return m.c();
        }
        Object object = f21225o.getObject(obj, L10);
        if (p(object)) {
            return object;
        }
        AbstractC1290y c2 = m.c();
        if (object != null) {
            m.d(c2, object);
        }
        return c2;
    }

    public final Object v(int i10, int i11, Object obj) {
        a0 m = m(i11);
        if (!q(i10, i11, obj)) {
            return m.c();
        }
        Object object = f21225o.getObject(obj, L(i11) & 1048575);
        if (p(object)) {
            return object;
        }
        AbstractC1290y c2 = m.c();
        if (object != null) {
            m.d(c2, object);
        }
        return c2;
    }
}
