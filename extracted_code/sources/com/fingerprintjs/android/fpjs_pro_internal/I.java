package com.fingerprintjs.android.fpjs_pro_internal;

import android.graphics.Color;
import android.view.ViewConfiguration;
import java.lang.reflect.Method;
import java.util.List;
import kotlin.Result;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes3.dex */
public final class I {

    /* renamed from: a, reason: collision with root package name */
    public static int f27184a = 0;

    /* renamed from: b, reason: collision with root package name */
    public static int f27185b = 0;

    /* renamed from: c, reason: collision with root package name */
    public static int f27186c = 0;

    /* renamed from: d, reason: collision with root package name */
    public static int f27187d = 1;

    public static Object a(Object[] objArr, int i10, int i11, int i12, int i13, int i14, int i15) {
        int i16 = ~i12;
        int i17 = i10 | i13 | i16;
        int i18 = ~i10;
        int i19 = (~i13) | i16;
        int i20 = (~i19) | i18;
        int i21 = (~(i13 | i18 | i16)) | (~(i19 | i10));
        int i22 = 511705088 * i11;
        int i23 = ((-1639972864) * i14) + i22 + ((-1589641216) * i15) + ((-1203980746) * i21) + (i20 * (-1203980746)) + (1203980746 * i17) + (1501345335 * i10) + (((-385660469) * i12) - 1543503872);
        int j10 = Re.j.j(i14, -167119771, (2053704882 * i11) + i12 + i10 + i15);
        if (Re.j.k(j10, 1163984896, ((-1784727723) * i14) + (927583762 * i11) + ((-1228230607) * i15) + (i21 * 86) + (i20 * 86) + (i17 * (-86)) + (i10 * (-1228230521)) + ((i12 * (-1228230693)) - 288632672), 992935936, (1278279680 * j10) + i23) == 1) {
            int intValue = ((Number) objArr[0]).intValue();
            int i24 = f27186c;
            int i25 = i24 + 87;
            int i26 = i25 % 128;
            f27187d = i26;
            if (i25 % 2 == 0) {
                throw null;
            }
            if (intValue == 0) {
                return "back";
            }
            if (intValue != 1) {
                f27187d = (i24 + 47) % 128;
                return "";
            }
            int i27 = i26 + 71;
            f27186c = i27 % 128;
            if (i27 % 2 == 0) {
                return "front";
            }
            throw null;
        }
        try {
            Object[] objArr2 = {0L, r14, r14, new H(0), 7, null};
            Boolean bool = Boolean.FALSE;
            Object e10 = am.e(373658851);
            if (e10 == null) {
                char longPressTimeout = (char) (ViewConfiguration.getLongPressTimeout() >> 16);
                int alpha = Color.alpha(0) + 52;
                int alpha2 = 904 - Color.alpha(0);
                Class cls = Long.TYPE;
                Class cls2 = Boolean.TYPE;
                e10 = am.c(longPressTimeout, alpha, alpha2, 532045125, "D8871", new Class[]{cls, cls2, cls2, Function0.class, Integer.TYPE, Object.class});
            }
            Object invoke = ((Method) e10).invoke(null, objArr2);
            List emptyList = CollectionsKt.emptyList();
            if (Result.m72isFailureimpl(invoke)) {
                int i28 = f27187d;
                int i29 = (i28 ^ 69) + ((i28 & 69) << 1);
                f27186c = i29 % 128;
                if (i29 % 2 != 0) {
                    int i30 = 69 / 0;
                }
                invoke = emptyList;
            } else {
                int i31 = f27187d;
                f27186c = ((i31 ^ 55) + ((i31 & 55) << 1)) % 128;
            }
            List list = (List) invoke;
            f27187d = (f27186c + 1) % 128;
            return list;
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th2;
        }
    }

    public static int b() {
        int i10 = f27184a;
        int i11 = i10 % 7992873;
        f27184a = i10 + 1;
        if (i11 != 0) {
            return f27185b;
        }
        int freeMemory = (int) Runtime.getRuntime().freeMemory();
        f27185b = freeMemory;
        return freeMemory;
    }
}
