package com.fingerprintjs.android.fpjs_pro_internal;

import android.graphics.Color;
import android.location.Location;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import com.adjust.sdk.Constants;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* renamed from: com.fingerprintjs.android.fpjs_pro_internal.f1, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC1940f1 {

    /* renamed from: a, reason: collision with root package name */
    public static int f28056a = 0;

    /* renamed from: b, reason: collision with root package name */
    public static int f28057b = 0;

    /* renamed from: c, reason: collision with root package name */
    public static int f28058c = 0;

    /* renamed from: d, reason: collision with root package name */
    public static int f28059d = 1;

    /* renamed from: e, reason: collision with root package name */
    public static int f28060e = 0;

    /* renamed from: f, reason: collision with root package name */
    public static int f28061f = 1;

    public static final long a(List list) {
        Object next;
        long j10;
        long j11;
        Iterator it = list.iterator();
        Long l10 = null;
        if (it.hasNext()) {
            next = it.next();
            if (it.hasNext()) {
                Long l11 = ((N2) next).f27302j;
                if (l11 != null) {
                    int i10 = f28060e + 75;
                    f28061f = i10 % 128;
                    if (i10 % 2 == 0) {
                        j10 = l11.longValue();
                        int i11 = 40 / 0;
                    } else {
                        j10 = l11.longValue();
                    }
                } else {
                    f28061f = (f28060e + 83) % 128;
                    j10 = 0;
                }
                int i12 = f28060e;
                f28061f = (((i12 | 101) << 1) - (i12 ^ 101)) % 128;
                do {
                    Object next2 = it.next();
                    Long l12 = ((N2) next2).f27302j;
                    if (l12 != null) {
                        int i13 = f28061f + 115;
                        f28060e = i13 % 128;
                        if (i13 % 2 != 0) {
                            j11 = l12.longValue();
                            int i14 = 83 / 0;
                        } else {
                            j11 = l12.longValue();
                        }
                    } else {
                        j11 = 0;
                    }
                    if (j10 < j11) {
                        next = next2;
                        j10 = j11;
                    }
                } while (it.hasNext());
                int i15 = f28060e;
                f28061f = ((i15 & 23) + (i15 | 23)) % 128;
            } else {
                int i16 = f28060e;
                int i17 = (((i16 | 53) << 1) - (i16 ^ 53)) % 128;
                f28061f = i17;
                f28060e = (i17 + 25) % 128;
            }
        } else {
            int i18 = f28060e;
            int i19 = (i18 ^ 39) + ((i18 & 39) << 1);
            f28061f = i19 % 128;
            if (i19 % 2 == 0) {
                throw null;
            }
            next = null;
        }
        N2 n22 = (N2) next;
        if (n22 != null) {
            int i20 = f28061f;
            f28060e = (((i20 | 71) << 1) - (i20 ^ 71)) % 128;
            Long l13 = n22.f27302j;
            if (l13 != null) {
                long longValue = l13.longValue();
                Long l14 = n22.f27297e;
                if (l14 != null) {
                    f28060e = (f28061f + 109) % 128;
                    l10 = Long.valueOf(longValue - l14.longValue());
                } else {
                    f28060e = (f28061f + 21) % 128;
                }
            } else {
                int i21 = f28060e;
                f28061f = (((i21 | 19) << 1) - (i21 ^ 19)) % 128;
            }
            if (l10 != null) {
                return l10.longValue();
            }
        }
        return 0L;
    }

    public static final Long b(String str, JSONObject jSONObject) {
        Object m66constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            m66constructorimpl = Result.m66constructorimpl(Long.valueOf(jSONObject.getLong(str)));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            m66constructorimpl = Result.m66constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m72isFailureimpl(m66constructorimpl)) {
            m66constructorimpl = null;
        }
        return (Long) m66constructorimpl;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0087  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final int c(java.util.List r4) {
        /*
            int r0 = com.fingerprintjs.android.fpjs_pro_internal.AbstractC1940f1.f28060e
            r1 = r0 | 81
            int r1 = r1 << 1
            r0 = r0 ^ 81
            int r1 = r1 - r0
            int r0 = r1 % 128
            com.fingerprintjs.android.fpjs_pro_internal.AbstractC1940f1.f28061f = r0
            int r1 = r1 % 2
            r0 = 0
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            if (r1 == 0) goto L95
            boolean r1 = r4 instanceof java.util.Collection
            r2 = 0
            if (r1 == 0) goto L30
            r1 = r4
            java.util.Collection r1 = (java.util.Collection) r1
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L30
            int r4 = com.fingerprintjs.android.fpjs_pro_internal.AbstractC1940f1.f28060e
            r0 = r4 | 49
            int r0 = r0 << 1
            r4 = r4 ^ 49
            int r0 = r0 - r4
            int r0 = r0 % 128
            com.fingerprintjs.android.fpjs_pro_internal.AbstractC1940f1.f28061f = r0
            return r2
        L30:
            java.util.Iterator r4 = r4.iterator()
            int r1 = com.fingerprintjs.android.fpjs_pro_internal.AbstractC1940f1.f28061f
            int r1 = r1 + 19
            int r1 = r1 % 128
            com.fingerprintjs.android.fpjs_pro_internal.AbstractC1940f1.f28060e = r1
        L3c:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto L94
            int r1 = com.fingerprintjs.android.fpjs_pro_internal.AbstractC1940f1.f28061f
            r3 = r1 & 17
            r1 = r1 | 17
            int r3 = r3 + r1
            int r1 = r3 % 128
            com.fingerprintjs.android.fpjs_pro_internal.AbstractC1940f1.f28060e = r1
            int r3 = r3 % 2
            if (r3 != 0) goto L8b
            java.lang.Object r1 = r4.next()
            com.fingerprintjs.android.fpjs_pro_internal.N2 r1 = (com.fingerprintjs.android.fpjs_pro_internal.N2) r1
            java.lang.String r1 = r1.f27294b
            if (r1 == 0) goto L3c
            int r1 = com.fingerprintjs.android.fpjs_pro_internal.AbstractC1940f1.f28060e
            int r1 = r1 + 35
            int r3 = r1 % 128
            com.fingerprintjs.android.fpjs_pro_internal.AbstractC1940f1.f28061f = r3
            int r1 = r1 % 2
            if (r1 != 0) goto L72
            r1 = r2 | 35
            int r1 = r1 << 1
            r2 = r2 ^ 35
            int r2 = r1 - r2
            if (r2 >= 0) goto L3c
            goto L79
        L72:
            r1 = r2 & 1
            r2 = r2 | 1
            int r2 = r2 + r1
            if (r2 >= 0) goto L3c
        L79:
            int r3 = r3 + 85
            int r4 = r3 % 128
            com.fingerprintjs.android.fpjs_pro_internal.AbstractC1940f1.f28060e = r4
            int r3 = r3 % 2
            if (r3 == 0) goto L87
            kotlin.collections.CollectionsKt.B0()
            throw r0
        L87:
            kotlin.collections.CollectionsKt.B0()
            throw r0
        L8b:
            java.lang.Object r4 = r4.next()
            com.fingerprintjs.android.fpjs_pro_internal.N2 r4 = (com.fingerprintjs.android.fpjs_pro_internal.N2) r4
            java.lang.String r4 = r4.f27294b
            throw r0
        L94:
            return r2
        L95:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fingerprintjs.android.fpjs_pro_internal.AbstractC1940f1.c(java.util.List):int");
    }

    public static final Integer d(String str, JSONObject jSONObject) {
        Object m66constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            m66constructorimpl = Result.m66constructorimpl(Integer.valueOf(jSONObject.getInt(str)));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            m66constructorimpl = Result.m66constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m72isFailureimpl(m66constructorimpl)) {
            m66constructorimpl = null;
        }
        return (Integer) m66constructorimpl;
    }

    public static final Long e() {
        Object m66constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            m66constructorimpl = Result.m66constructorimpl(Long.valueOf(System.currentTimeMillis()));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            m66constructorimpl = Result.m66constructorimpl(ResultKt.createFailure(th2));
        }
        return (Long) component13.a(bk.component5(m66constructorimpl));
    }

    public static int f() {
        int i10 = f28056a;
        int i11 = i10 % 5629425;
        f28056a = i10 + 1;
        if (i11 != 0) {
            return f28057b;
        }
        int elapsedCpuTime = (int) Process.getElapsedCpuTime();
        f28057b = elapsedCpuTime;
        return elapsedCpuTime;
    }

    public static void g(int[] iArr) {
        for (int i10 = 0; i10 < iArr.length / 2; i10++) {
            int i11 = iArr[i10];
            iArr[i10] = iArr[(iArr.length - i10) - 1];
            iArr[(iArr.length - i10) - 1] = i11;
        }
    }

    public static long[] h(int i10, int i11) {
        long[] jArr = new long[4];
        jArr[0] = (i11 & 4294967295L) | ((i10 & 4294967295L) << 32);
        for (int i12 = 1; i12 < 4; i12++) {
            long j10 = jArr[i12 - 1];
            jArr[i12] = ((j10 ^ (j10 >> 30)) * 1812433253) + i12;
        }
        return jArr;
    }

    public static /* synthetic */ Number i(Object[] objArr, int i10, int i11, int i12, int i13, int i14, int i15) {
        long a2;
        int i16 = ~i14;
        int i17 = ~((~i11) | i16);
        int i18 = ~i10;
        int i19 = ~(i18 | i14);
        int i20 = ~(i16 | i10);
        int i21 = i17 | i19 | i20;
        int i22 = ((-617538080) * i21) + ((-1966771951) * i14) + (i10 * (-1966771951)) + 1000013824;
        int i23 = ~(i18 | i16 | i11);
        int i24 = (~(i11 | i16)) | i19 | i20;
        int i25 = ((-741212160) * i12) + (632946688 * i15) + (2019426304 * i13) + (308769040 * i24) + ((-926307120) * i23) + i22;
        int j10 = Re.j.j(i12, 1687666023, (2052055731 * i15) + i10 + i14 + i13);
        int i26 = i21 * (-800);
        int i27 = i23 * (-1200);
        int i28 = i24 * Constants.MINIMAL_ERROR_STATUS_CODE;
        int i29 = i13 * 1533266057;
        int i30 = i15 * 706030027;
        int i31 = i12 * 1023530015;
        if (Re.j.k(j10, -2088042496, i31 + i30 + i29 + i28 + i27 + i26 + (i14 * 1533266457) + (i10 * 1533266457) + 1248777597, 1434255360, (2121465856 * j10) + i25) != 1) {
            List list = (List) objArr[0];
            int i32 = f28060e;
            int i33 = (i32 & 47) + (i32 | 47);
            f28061f = i33 % 128;
            if (i33 % 2 != 0) {
                return Integer.valueOf(c(list));
            }
            c(list);
            throw null;
        }
        List list2 = (List) objArr[0];
        int i34 = f28060e + 91;
        f28061f = i34 % 128;
        if (i34 % 2 == 0) {
            a2 = a(list2);
            int i35 = 64 / 0;
        } else {
            a2 = a(list2);
        }
        return Long.valueOf(a2);
    }

    public static final String j(String str, JSONObject jSONObject) {
        Object m66constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            Object obj = jSONObject.get(str);
            m66constructorimpl = Result.m66constructorimpl(obj instanceof String ? (String) obj : null);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            m66constructorimpl = Result.m66constructorimpl(ResultKt.createFailure(th2));
        }
        return (String) (Result.m72isFailureimpl(m66constructorimpl) ? null : m66constructorimpl);
    }

    public static void k(int i10, int i11, boolean z5, int i12, int[] iArr, int[][] iArr2, int[] iArr3) {
        if (!z5) {
            g(iArr);
        }
        int i13 = 0;
        while (i13 < i12) {
            int i14 = i10 ^ iArr[i13];
            int i15 = i11 ^ ((iArr2[2][(i14 >>> 8) & 255] ^ (iArr2[0][i14 >>> 24] + iArr2[1][(i14 >>> 16) & 255])) + iArr2[3][i14 & 255]);
            i13++;
            i11 = i14;
            i10 = i15;
        }
        int i16 = i10 ^ iArr[iArr.length - 2];
        int i17 = i11 ^ iArr[iArr.length - 1];
        if (!z5) {
            g(iArr);
        }
        iArr3[0] = i17;
        iArr3[1] = i16;
    }

    public static final boolean l(Location location) {
        try {
            Object[] objArr = {0L, r0, r0, new C1935e1(location), 7, null};
            Boolean bool = Boolean.FALSE;
            Object e10 = am.e(-1815327613);
            if (e10 == null) {
                char alpha = (char) (40619 - Color.alpha(0));
                int trimmedLength = 52 - TextUtils.getTrimmedLength("");
                int i10 = (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) + 221;
                Class cls = Long.TYPE;
                Class cls2 = Boolean.TYPE;
                e10 = am.c(alpha, trimmedLength, i10, -1707113179, "setPivotYN16904", new Class[]{cls, cls2, cls2, Function1.class, Integer.TYPE, Object.class});
            }
            return ((Boolean) component13.vD14832N6715((N14263A23323) ((Method) e10).invoke(null, objArr), bool)).booleanValue();
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th2;
        }
    }

    public static final Boolean m(String str, JSONObject jSONObject) {
        Object m66constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            m66constructorimpl = Result.m66constructorimpl(Boolean.valueOf(jSONObject.getBoolean(str)));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            m66constructorimpl = Result.m66constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m72isFailureimpl(m66constructorimpl)) {
            m66constructorimpl = null;
        }
        return (Boolean) m66constructorimpl;
    }
}
