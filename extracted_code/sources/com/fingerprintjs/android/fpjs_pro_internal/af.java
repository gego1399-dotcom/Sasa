package com.fingerprintjs.android.fpjs_pro_internal;

import android.os.SystemClock;
import android.text.TextUtils;
import android.widget.ExpandableListView;
import java.lang.reflect.Method;
import java.util.Map;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0000\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lcom/fingerprintjs/android/fpjs_pro_internal/af;", "", "<init>", "()V", "a"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class af {

    /* renamed from: b, reason: collision with root package name */
    public static long f27897b;

    /* renamed from: c, reason: collision with root package name */
    public static int f27898c;

    /* renamed from: d, reason: collision with root package name */
    public static int f27899d;

    /* renamed from: e, reason: collision with root package name */
    public static final byte[] f27900e = null;

    static {
        c();
        f27898c = 0;
        f27899d = 1;
        d();
        INSTANCE = new Companion(null);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0022  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0028 -> B:4:0x002e). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String a(byte r7, int r8, int r9) {
        /*
            int r9 = r9 * 2
            int r9 = 1 - r9
            int r7 = r7 + 4
            int r8 = r8 * 2
            int r8 = r8 + 116
            byte[] r0 = new byte[r9]
            r1 = 0
            byte[] r2 = com.fingerprintjs.android.fpjs_pro_internal.af.f27900e
            if (r2 != 0) goto L15
            r5 = r1
            r3 = r2
            r2 = r7
            goto L2e
        L15:
            r3 = r8
            r8 = r7
            r7 = r3
            r3 = r1
        L19:
            byte r4 = (byte) r7
            int r8 = r8 + 1
            int r5 = r3 + 1
            r0[r3] = r4
            if (r5 != r9) goto L28
            java.lang.String r7 = new java.lang.String
            r7.<init>(r0, r1)
            return r7
        L28:
            r3 = r2[r8]
            r6 = r2
            r2 = r8
            r8 = r3
            r3 = r6
        L2e:
            int r8 = -r8
            int r7 = r7 + r8
            r8 = r2
            r2 = r3
            r3 = r5
            goto L19
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fingerprintjs.android.fpjs_pro_internal.af.a(byte, int, int):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x012c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void b(int r23, java.lang.String r24, java.lang.Object[] r25) {
        /*
            Method dump skipped, instructions count: 311
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fingerprintjs.android.fpjs_pro_internal.af.b(int, java.lang.String, java.lang.Object[]):void");
    }

    public static void c() {
        f27900e = new byte[]{65, 38, 81, 30};
    }

    private static void component5(long j10, long j11) {
        long j12 = j10 ^ (j11 << 32);
        f27898c = (f27899d + 123) % 128;
        try {
            Object[] objArr = {Long.valueOf(j12)};
            Object[] objArr2 = new Object[1];
            b(TextUtils.indexOf((CharSequence) "", '0', 0) + 8838, "➝ԏ抍䀑궚謽\ue893", objArr2);
            Method method = Long.class.getMethod((String) objArr2[0], Long.TYPE);
            method.setAccessible(true);
            Object invoke = method.invoke(null, objArr);
            Object obj = ae.class.getField("INSTANCE").get(null);
            Method method2 = ae.class.getMethod("D8871", null);
            method2.setAccessible(true);
            Object invoke2 = method2.invoke(obj, null);
            Object[] objArr3 = new Object[1];
            b(46381 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), "⟚鋲䶅", objArr3);
            Object[] objArr4 = {(String) objArr3[0], invoke};
            Object[] objArr5 = new Object[1];
            b((ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 30323, "➛凭쭹", objArr5);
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

    public static void d() {
        f27897b = 3732891823389886949L;
    }

    private static void vD14832N6715(long j10, long j11) {
        long j12 = j10 ^ (j11 << 32);
        f27899d = (f27898c + 41) % 128;
        try {
            Object[] objArr = {Long.valueOf(j12)};
            Object[] objArr2 = new Object[1];
            b(TextUtils.getTrimmedLength("") + 8837, "➝ԏ抍䀑궚謽\ue893", objArr2);
            Method method = Long.class.getMethod((String) objArr2[0], Long.TYPE);
            method.setAccessible(true);
            Object invoke = method.invoke(null, objArr);
            Object obj = ae.class.getField("INSTANCE").get(null);
            Method method2 = ae.class.getMethod("D8871", null);
            method2.setAccessible(true);
            Object invoke2 = method2.invoke(obj, null);
            Object[] objArr3 = new Object[1];
            b(18398 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)), "⟙怂ꡨ", objArr3);
            Object[] objArr4 = {(String) objArr3[0], invoke};
            Object[] objArr5 = new Object[1];
            b(30322 - TextUtils.indexOf((CharSequence) "", '0', 0), "➛凭쭹", objArr5);
            Method method3 = Map.class.getMethod((String) objArr5[0], Object.class, Object.class);
            method3.setAccessible(true);
            method3.invoke(invoke2, objArr4);
            f27899d = (f27898c + 121) % 128;
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause == null) {
                throw th2;
            }
            throw cause;
        }
    }
}
