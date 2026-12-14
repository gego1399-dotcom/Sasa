package com.fingerprintjs.android.fpjs_pro;

import android.graphics.PointF;
import android.view.ViewConfiguration;
import com.fingerprintjs.android.fpjs_pro_internal.ae;
import com.fingerprintjs.android.fpjs_pro_internal.af;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import java.lang.reflect.Method;
import java.util.Map;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0018\u00002\u00020\u0001"}, d2 = {"Lcom/fingerprintjs/android/fpjs_pro/NotAvailableWithoutUA;", "Lcom/fingerprintjs/android/fpjs_pro/Error;"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class NotAvailableWithoutUA extends Error {

    /* renamed from: e, reason: collision with root package name */
    public static final int[] f26892e = {-348995869, -1834321236, 362044029, 1840052643, 254653734, -1673286340, -2040018744, -759469899, -639702193, -252704031, -2039365149, 322443922, -318617808, 806452735, 2058966526, 1795976118, -1057488490, -418336184};

    /* renamed from: f, reason: collision with root package name */
    public static int f26893f = 0;

    /* renamed from: g, reason: collision with root package name */
    public static int f26894g = 1;

    /* JADX WARN: Removed duplicated region for block: B:17:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0245  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void b(int[] r29, int r30, java.lang.Object[] r31) {
        /*
            Method dump skipped, instructions count: 592
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fingerprintjs.android.fpjs_pro.NotAvailableWithoutUA.b(int[], int, java.lang.Object[]):void");
    }

    public static void component5(long j10, long j11) {
        long j12 = j10 ^ (j11 << 32);
        af.class.getField("a").get(null);
        try {
            Object[] objArr = {Long.valueOf(j12)};
            Object[] objArr2 = new Object[1];
            b(new int[]{-679177993, 1848156499, 364814420, -1370346906}, (PointF.length(BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED) > BitmapDescriptorFactory.HUE_RED ? 1 : (PointF.length(BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED) == BitmapDescriptorFactory.HUE_RED ? 0 : -1)) + 7, objArr2);
            Method method = Long.class.getMethod((String) objArr2[0], Long.TYPE);
            method.setAccessible(true);
            Object invoke = method.invoke(null, objArr);
            Object obj = ae.class.getField("INSTANCE").get(null);
            Method method2 = ae.class.getMethod("D8871", null);
            method2.setAccessible(true);
            Object invoke2 = method2.invoke(obj, null);
            Object[] objArr3 = new Object[1];
            b(new int[]{497149385, 1421246256}, (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 3, objArr3);
            Object[] objArr4 = {(String) objArr3[0], invoke};
            Object[] objArr5 = new Object[1];
            b(new int[]{2093144461, 772259234}, 3 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), objArr5);
            Method method3 = Map.class.getMethod((String) objArr5[0], Object.class, Object.class);
            method3.setAccessible(true);
            method3.invoke(invoke2, objArr4);
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause == null) {
                throw th2;
            }
            throw cause;
        }
    }
}
