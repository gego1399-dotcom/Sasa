package com.fingerprintjs.android.fpjs_pro_internal;

import android.graphics.PointF;
import android.view.View;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import java.lang.reflect.Method;
import java.util.Map;

/* loaded from: classes3.dex */
public final class setOnLongClickListenerR17701 {

    /* renamed from: a, reason: collision with root package name */
    public static final long f28428a;

    /* renamed from: b, reason: collision with root package name */
    public static int f28429b;

    /* renamed from: c, reason: collision with root package name */
    public static int f28430c;

    /* renamed from: d, reason: collision with root package name */
    public static int f28431d;

    /* renamed from: e, reason: collision with root package name */
    public static int f28432e;

    /* renamed from: f, reason: collision with root package name */
    public static final byte[] f28433f = null;

    static {
        c();
        f28431d = 0;
        f28432e = 1;
        f28429b = 0;
        f28430c = 1;
        f28428a = 7445712581095233752L;
    }

    public static void D8871(long j10, long j11) {
        f28429b = (f28430c + 57) % 128;
        long j12 = j10 ^ (j11 << 32);
        af.class.getField("a").get(null);
        f28430c = (f28429b + 115) % 128;
        try {
            Object[] objArr = {Long.valueOf(j12)};
            Object[] objArr2 = new Object[1];
            b((PointF.length(BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED) > BitmapDescriptorFactory.HUE_RED ? 1 : (PointF.length(BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED) == BitmapDescriptorFactory.HUE_RED ? 0 : -1)) + 51631, "\uf6a0㼘旤ꮮ퀏۲䲪", objArr2);
            Method method = Long.class.getMethod((String) objArr2[0], Long.TYPE);
            method.setAccessible(true);
            Object invoke = method.invoke(null, objArr);
            Object obj = ae.class.getField("INSTANCE").get(null);
            Method method2 = ae.class.getMethod("D8871", null);
            method2.setAccessible(true);
            Object invoke2 = method2.invoke(obj, null);
            Object[] objArr3 = new Object[1];
            b((PointF.length(BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED) > BitmapDescriptorFactory.HUE_RED ? 1 : (PointF.length(BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED) == BitmapDescriptorFactory.HUE_RED ? 0 : -1)) + 16927, "\uf6e7듽狜", objArr3);
            Object[] objArr4 = {(String) objArr3[0], invoke};
            Object[] objArr5 = new Object[1];
            b(View.MeasureSpec.getSize(0) + 29153, "\uf6a6蝂ᕠ", objArr5);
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

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:4:0x0027). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String a(int r6, short r7, int r8) {
        /*
            int r7 = r7 * 4
            int r7 = 4 - r7
            int r8 = r8 * 2
            int r8 = 1 - r8
            int r6 = r6 * 4
            int r6 = r6 + 116
            byte[] r0 = new byte[r8]
            byte[] r1 = com.fingerprintjs.android.fpjs_pro_internal.setOnLongClickListenerR17701.f28433f
            r2 = 0
            if (r1 != 0) goto L17
            r3 = r6
            r6 = r8
            r5 = r2
            goto L27
        L17:
            r3 = r2
        L18:
            byte r4 = (byte) r6
            int r5 = r3 + 1
            r0[r3] = r4
            if (r5 != r8) goto L25
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r2)
            return r6
        L25:
            r3 = r1[r7]
        L27:
            int r6 = r6 + r3
            int r7 = r7 + 1
            r3 = r5
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fingerprintjs.android.fpjs_pro_internal.setOnLongClickListenerR17701.a(int, short, int):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0211  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void b(int r29, java.lang.String r30, java.lang.Object[] r31) {
        /*
            Method dump skipped, instructions count: 538
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fingerprintjs.android.fpjs_pro_internal.setOnLongClickListenerR17701.b(int, java.lang.String, java.lang.Object[]):void");
    }

    public static void c() {
        f28433f = new byte[]{46, -61, 83, 91};
    }
}
