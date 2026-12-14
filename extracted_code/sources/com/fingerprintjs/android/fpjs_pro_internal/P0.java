package com.fingerprintjs.android.fpjs_pro_internal;

import android.os.SystemClock;
import android.telephony.TelephonyManager;
import android.view.View;
import android.view.ViewConfiguration;
import java.lang.reflect.Method;
import kotlin.jvm.functions.Function0;

/* loaded from: classes3.dex */
public final class P0 {

    /* renamed from: b, reason: collision with root package name */
    public static int f27319b = 0;

    /* renamed from: c, reason: collision with root package name */
    public static int f27320c = 1;

    /* renamed from: a, reason: collision with root package name */
    public final TelephonyManager f27321a;

    public P0(TelephonyManager telephonyManager) {
        this.f27321a = telephonyManager;
    }

    public static /* synthetic */ Object b(Object[] objArr, int i10, int i11, int i12, int i13, int i14, int i15) {
        int i16 = ~i10;
        int i17 = i15 | i16 | (~i13);
        int i18 = ~i15;
        int i19 = (~(i13 | i16)) | (~(i16 | i18));
        int i20 = ((-742522880) * i14) + ((-1056047104) * i12) + ((-669908992) * i11) + ((-4778405) * i19) + (i18 * (-4778405)) + (4778405 * i17) + ((-674687396) * i15) + (((-665130586) * i10) - 357761024);
        int j10 = Re.j.j(i14, 1942122663, ((-92689393) * i12) + i10 + i15 + i11);
        if (Re.j.k(j10, 173867008, (i14 * (-1279783457)) + (i12 * 439444615) + (i11 * 1048061961) + (i19 * 307) + (i18 * 307) + (i17 * (-307)) + (i15 * 1048062268) + (i10 * 1048061654) + 1366922925, -1898250240, ((-592117760) * j10) + i20) == 1) {
            P0 p02 = (P0) objArr[0];
            int i21 = f27320c;
            f27319b = ((i21 ^ 35) + ((i21 & 35) << 1)) % 128;
            TelephonyManager telephonyManager = p02.f27321a;
            f27319b = ((i21 ^ 81) + ((i21 & 81) << 1)) % 128;
            return telephonyManager;
        }
        try {
            Object[] objArr2 = {0L, new L0((P0) objArr[0]), 1, null};
            Object e10 = am.e(853678683);
            if (e10 == null) {
                e10 = am.c((char) ((SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 40618), 52 - (ViewConfiguration.getFadingEdgeLength() >> 16), (ViewConfiguration.getWindowTouchSlop() >> 8) + 222, 991024125, "component5", new Class[]{Long.TYPE, Function0.class, Integer.TYPE, Object.class});
            }
            Object invoke = ((Method) e10).invoke(null, objArr2);
            int i22 = f27319b + 65;
            f27320c = i22 % 128;
            if (i22 % 2 == 0) {
                int i23 = 96 / 0;
            }
            return invoke;
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th2;
        }
    }

    public final N14263A23323 a() {
        try {
            Object[] objArr = {0L, new O0(this), 1, null};
            Object e10 = am.e(853678683);
            if (e10 == null) {
                e10 = am.c((char) (40619 - (ViewConfiguration.getDoubleTapTimeout() >> 16)), View.MeasureSpec.makeMeasureSpec(0, 0) + 52, 222 - (ViewConfiguration.getDoubleTapTimeout() >> 16), 991024125, "component5", new Class[]{Long.TYPE, Function0.class, Integer.TYPE, Object.class});
            }
            N14263A23323 n14263a23323 = (N14263A23323) ((Method) e10).invoke(null, objArr);
            int i10 = f27320c;
            int i11 = ((i10 | 123) << 1) - (i10 ^ 123);
            f27319b = i11 % 128;
            if (i11 % 2 == 0) {
                return n14263a23323;
            }
            throw null;
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th2;
        }
    }
}
