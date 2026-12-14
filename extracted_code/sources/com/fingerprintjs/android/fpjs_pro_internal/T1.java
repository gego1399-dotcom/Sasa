package com.fingerprintjs.android.fpjs_pro_internal;

import android.app.ActivityManager;
import android.os.Process;
import android.os.StatFs;
import android.os.SystemClock;
import android.view.ViewConfiguration;
import java.lang.reflect.Method;
import kotlin.Result;
import kotlin.jvm.functions.Function0;

/* loaded from: classes3.dex */
public final class T1 {

    /* renamed from: c, reason: collision with root package name */
    public static int f27792c = 0;

    /* renamed from: d, reason: collision with root package name */
    public static int f27793d = 1;

    /* renamed from: a, reason: collision with root package name */
    public final ActivityManager f27794a;

    /* renamed from: b, reason: collision with root package name */
    public final StatFs f27795b;

    public T1(ActivityManager activityManager, StatFs statFs) {
        this.f27794a = activityManager;
        this.f27795b = statFs;
    }

    public static /* synthetic */ Object a(Object[] objArr, int i10, int i11, int i12, int i13, int i14, int i15) {
        Object obj = 0L;
        int i16 = ~i11;
        int i17 = (~(i16 | i15)) | i14;
        int i18 = (~(i16 | (~i15))) | (~((~i14) | i16)) | (~(i14 | i11 | i15));
        int i19 = ~(i15 | i14);
        int i20 = ((-366739456) * i12) + (1331953664 * i10) + (277610496 * i13) + ((-2022838664) * i19) + (2022838664 * i18) + ((-249289968) * i17) + ((-1745228167) * i11) + (526900465 * i14) + 74317824;
        int j10 = Re.j.j(i12, 135932771, ((-813770285) * i10) + i14 + i11 + i13);
        if (Re.j.k(j10, 460980224, ((-2006650391) * i12) + (i10 * 1918847289) + (1149713731 * i13) + (i19 * 360) + (i18 * (-360)) + (i17 * (-720)) + (i11 * 1149714091) + (i14 * 1149714451) + 247108311, -1418592256, ((-1308753920) * j10) + i20) != 1) {
            T1 t12 = (T1) objArr[0];
            int i21 = f27793d;
            int i22 = (i21 & 31) + (i21 | 31);
            int i23 = i22 % 128;
            f27792c = i23;
            int i24 = i22 % 2;
            StatFs statFs = t12.f27795b;
            if (i24 != 0) {
                throw null;
            }
            f27793d = ((i23 & 17) + (i23 | 17)) % 128;
            return statFs;
        }
        try {
            Object[] objArr2 = {obj, r14, r14, new R1((T1) objArr[0]), 7, null};
            Boolean bool = Boolean.FALSE;
            Object e10 = am.e(373658851);
            if (e10 == null) {
                char c2 = (char) (1 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)));
                int pressedStateDuration = 52 - (ViewConfiguration.getPressedStateDuration() >> 16);
                int i25 = 905 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1));
                Class cls = Long.TYPE;
                Class cls2 = Boolean.TYPE;
                e10 = am.c(c2, pressedStateDuration, i25, 532045125, "D8871", new Class[]{cls, cls2, cls2, Function0.class, Integer.TYPE, Object.class});
            }
            Object invoke = ((Method) e10).invoke(null, objArr2);
            if (Result.m72isFailureimpl(invoke)) {
                int i26 = f27793d;
                f27792c = ((i26 & 27) + (i26 | 27)) % 128;
            } else {
                int i27 = f27792c;
                f27793d = (((i27 | 15) << 1) - (i27 ^ 15)) % 128;
                obj = invoke;
            }
            return Long.valueOf(((Number) obj).longValue());
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th2;
        }
    }
}
