package com.fingerprintjs.android.fpjs_pro_internal;

import android.content.ContentResolver;
import android.graphics.Color;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.View;
import android.view.ViewConfiguration;
import com.google.android.gms.location.LocationRequest;
import java.lang.reflect.Method;
import java.util.Map;
import kotlin.jvm.functions.Function0;

/* loaded from: classes3.dex */
public final class sB6055 implements InterfaceC1944g0 {

    /* renamed from: b, reason: collision with root package name */
    public static final int f28421b;

    /* renamed from: c, reason: collision with root package name */
    public static int f28422c;

    /* renamed from: d, reason: collision with root package name */
    public static int f28423d;

    /* renamed from: e, reason: collision with root package name */
    public static int f28424e;

    /* renamed from: f, reason: collision with root package name */
    public static int f28425f;

    /* renamed from: g, reason: collision with root package name */
    public static final byte[] f28426g = null;

    /* renamed from: a, reason: collision with root package name */
    public final ContentResolver f28427a;

    static {
        b();
        f28424e = 0;
        f28425f = 1;
        f28422c = 0;
        f28423d = 1;
        f28421b = -98253901;
    }

    public sB6055(ContentResolver contentResolver) {
        this.f28427a = contentResolver;
    }

    public static void D8871(long j10, long j11) {
        long j12 = j10 ^ (j11 << 32);
        af.class.getField("a").get(null);
        int i10 = (f28423d + LocationRequest.PRIORITY_NO_POWER) % 128;
        f28422c = i10;
        f28423d = (i10 + 1) % 128;
        try {
            Object[] objArr = {Long.valueOf(j12)};
            Object[] objArr2 = new Object[1];
            a(6 - (ViewConfiguration.getJumpTapTimeout() >> 16), 229 - (ViewConfiguration.getLongPressTimeout() >> 16), (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 6, "\ufffa\u0005\u000e\ufffe￨\uffff\u000f", false, objArr2);
            Method method = Long.class.getMethod((String) objArr2[0], Long.TYPE);
            method.setAccessible(true);
            Object invoke = method.invoke(null, objArr);
            Object obj = ae.class.getField("INSTANCE").get(null);
            Method method2 = ae.class.getMethod("D8871", null);
            method2.setAccessible(true);
            Object invoke2 = method2.invoke(obj, null);
            Object[] objArr3 = new Object[1];
            a((ViewConfiguration.getJumpTapTimeout() >> 16) + 2, TextUtils.getOffsetBefore("", 0) + 177, 2 - TextUtils.lastIndexOf("", '0', 0), "\u0001\u0001\ufffe", false, objArr3);
            Object[] objArr4 = {(String) objArr3[0], invoke};
            Object[] objArr5 = new Object[1];
            a(Color.red(0) + 2, Gravity.getAbsoluteGravity(0, 0) + 241, View.resolveSizeAndState(0, 0, 0) + 3, "\u0002�\u0001", true, objArr5);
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

    /* JADX WARN: Removed duplicated region for block: B:16:0x008c A[Catch: all -> 0x0181, TryCatch #0 {all -> 0x0181, blocks: (B:8:0x0034, B:10:0x004d, B:13:0x00b3, B:14:0x0083, B:16:0x008c, B:17:0x00c1, B:19:0x00d1, B:21:0x00df, B:22:0x0106, B:24:0x00a8, B:42:0x014a, B:44:0x0157, B:46:0x017a), top: B:7:0x0034 }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00a8 A[Catch: all -> 0x0181, TryCatch #0 {all -> 0x0181, blocks: (B:8:0x0034, B:10:0x004d, B:13:0x00b3, B:14:0x0083, B:16:0x008c, B:17:0x00c1, B:19:0x00d1, B:21:0x00df, B:22:0x0106, B:24:0x00a8, B:42:0x014a, B:44:0x0157, B:46:0x017a), top: B:7:0x0034 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0189  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x00a8 -> B:13:0x00b3). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void a(int r29, int r30, int r31, java.lang.String r32, boolean r33, java.lang.Object[] r34) {
        /*
            Method dump skipped, instructions count: 416
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fingerprintjs.android.fpjs_pro_internal.sB6055.a(int, int, int, java.lang.String, boolean, java.lang.Object[]):void");
    }

    public static void b() {
        f28426g = new byte[]{4, -70, -50, -120};
    }

    public final N14263A23323 c() {
        try {
            Object[] objArr = {0L, new C1927c3(this), 1, null};
            Object e10 = am.e(853678683);
            if (e10 == null) {
                e10 = am.c((char) (View.combineMeasuredStates(0, 0) + 40619), View.getDefaultSize(0, 0) + 52, View.resolveSizeAndState(0, 0, 0) + 222, 991024125, "component5", new Class[]{Long.TYPE, Function0.class, Integer.TYPE, Object.class});
            }
            N14263A23323 n14263a23323 = (N14263A23323) ((Method) e10).invoke(null, objArr);
            int i10 = f28423d + 111;
            f28422c = i10 % 128;
            if (i10 % 2 == 0) {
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
