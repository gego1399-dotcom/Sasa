package com.fingerprintjs.android.fpjs_pro_internal;

import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.ViewConfiguration;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class B0 {

    /* renamed from: c, reason: collision with root package name */
    public static final long f26963c;

    /* renamed from: d, reason: collision with root package name */
    public static final int f26964d;

    /* renamed from: e, reason: collision with root package name */
    public static final char f26965e;

    /* renamed from: f, reason: collision with root package name */
    public static final int f26966f;

    /* renamed from: g, reason: collision with root package name */
    public static final int f26967g;

    /* renamed from: h, reason: collision with root package name */
    public static final int f26968h;

    /* renamed from: i, reason: collision with root package name */
    public static final byte[] f26969i;

    /* renamed from: j, reason: collision with root package name */
    public static int f26970j;

    /* renamed from: k, reason: collision with root package name */
    public static int f26971k;

    /* renamed from: l, reason: collision with root package name */
    public static final byte[] f26972l = null;
    public static final int m = 0;
    public static int n;

    /* renamed from: o, reason: collision with root package name */
    public static int f26973o;

    /* renamed from: p, reason: collision with root package name */
    public static final byte[] f26974p = null;

    /* renamed from: q, reason: collision with root package name */
    public static final int f26975q = 0;

    /* renamed from: a, reason: collision with root package name */
    public final PackageManager f26976a;

    /* renamed from: b, reason: collision with root package name */
    public final String f26977b;

    static {
        g();
        n = 0;
        f26973o = 1;
        f();
        f26970j = 0;
        f26971k = 1;
        f26963c = 2988085957400289853L;
        f26964d = -1053990339;
        f26965e = (char) 39580;
        f26966f = -907769473;
        f26967g = -185414996;
        f26968h = 880459952;
        f26969i = new byte[]{-65, -121, -105, -65, -111, 113, 100, 111, 108, 114, 105, 98, 100, 122, 116, 104, -104, 107, 114, 120, 110, 100, 125, -74, 40, 97, 120, 104, 115, 111, -84, 51, -104, 71, -104, 124, 116, 107, -85, 54, 116, -72, -19, 96, -80, -93, -88, -77, -87, -69, -38, -76, -88, -2, 96, -80, -74, -87, -12, 114, -94, -78, -84, -13, 101, -122, -90, -1, -118, -67, -126, -115, -125, -107, -76, -114, -126, -55, 64, -114, 44, 86, 44, 94, 33, 32, 39, -55, -59, -55, -52, -15, 27, 23, -27, 20, 25, 31, -27, 21, -9, 23, -22, -27, 24, Byte.MIN_VALUE, -85, -119, -85, -122, -125, -72, -121, -76, -121, -127, -121, -70, 31, -32, 31, 27, 17, -22, 77, -33, -73, -88, -38, -124, -88, -17, 114, -92, -126, -40, -68, -94, -78, -92, -121, 120, -103, 71, 97, 118, 118, 69, 114, 52, 84, 66, 123, 64, 112, 71, 71, 82, 67, -9, -60, -13, -10, -60, -2, -63, -31, -7, -62, -13, -50, -9, -57, -1, -59, -11, -51, -54, -4, -22, -61, -52, -3, -56, -15, -63, 38, -102, -100, -88, 89, -97, 118, 102, 97, -99, -37, 94, 47, 81, 87, 36, 87, 98, -27, 81, 85, 83, 91, 85, 46, -112, 24, 75, 101, 24, 38, 82, -112, 49, 8, 56, 3, 63, 125, -12, -10, 2, -77, -23, -64, -16, -5, -9, 53, -69, -67, -98, -1, 70, -68, -105, -121, -114, -70, -8, -110, -108, -96, 90, -112, -120, 101, -106, 108, -44, -7, -5, -45, 6, -105, -73, -52, 120, 125, 126, -125, 51, 65, 122, 77, 106, -115, 6, 68, -103, -108, -109, -115, -112, -102, -107, -127, 106, -72, -86, -81, -91, -95, -88, -96, -121, -81, -32, 102, -72, -82, -32, 119, -90, -74, -96, -10, -28, -24, -10, -24, -24, -61, -19, -10, -11, 42, -77, -16, -20, 45, -80, -23, -32, -4, -23, -27, -3, 81, -119, -102, 96, -111, -37, 74, 107, -127, -101, -93, 96, -92, -90, -66, -27, -69, -6, -29, 7, -1, -79, -11, -9, 3, -80, -10, -63, -15, -8, -12, 50, 116, -69, -79, -120, -77, -65, -78, -121, -61, 125, -79, -77, -49, 124, -78, -115, -67, -124, -80, -2, 17, 85, 87, 40, -119, 11, 33, -110, 16, 86, 33, 81, 88, 84, -110, 112, -76, -74, -117, -24, 115, -87, Byte.MIN_VALUE, -80, -69, -73, -11, 87, -117, -115, -39, 94, -106, -56, 24, 17, -30, 17, 29, 89, -46, -27, 16, -19, 95, -41, -17, -26, 29, 90, -47, 7, 31, -18, -42, 106, -126, -67, -80, -15, 58, 44, 52, 0, 51, 111, -3, 37, 53, 121, 63, 6, 15, 52, 46, 80, -13, 5, 41, 1, 120, -23, 23, 33, 3, -103, -103, -103, -103, -103, -103, -103, -103, -103, -103, -103, -103, -103, -103, -103, -103, -103, -103, -103, -103, -103, -103, -103, -103, -103, -103, -103, -103, -103, -103, -103, -103, -103, -103, -103, -103, -103, -103, -103, -103, -103, -103, -103, -103};
    }

    public B0(PackageManager packageManager, String str) {
        this.f26976a = packageManager;
        this.f26977b = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0020  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001a  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0020 -> B:4:0x0026). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String a(byte r5, short r6, short r7) {
        /*
            int r6 = r6 * 2
            int r0 = r6 + 1
            int r7 = r7 * 4
            int r7 = 3 - r7
            int r5 = r5 + 97
            byte[] r0 = new byte[r0]
            byte[] r1 = com.fingerprintjs.android.fpjs_pro_internal.B0.f26974p
            r2 = 0
            if (r1 != 0) goto L14
            r4 = r6
            r3 = r2
            goto L26
        L14:
            r3 = r2
        L15:
            byte r4 = (byte) r5
            r0[r3] = r4
            if (r3 != r6) goto L20
            java.lang.String r5 = new java.lang.String
            r5.<init>(r0, r2)
            return r5
        L20:
            int r3 = r3 + 1
            int r7 = r7 + 1
            r4 = r1[r7]
        L26:
            int r4 = -r4
            int r5 = r5 + r4
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fingerprintjs.android.fpjs_pro_internal.B0.a(byte, short, short):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0026 -> B:4:0x0028). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void b(byte r5, short r6, int r7, java.lang.Object[] r8) {
        /*
            int r7 = r7 * 3
            int r7 = r7 + 4
            int r5 = r5 * 3
            int r0 = 4 - r5
            int r6 = 99 - r6
            byte[] r0 = new byte[r0]
            int r5 = 3 - r5
            byte[] r1 = com.fingerprintjs.android.fpjs_pro_internal.B0.f26972l
            r2 = 0
            if (r1 != 0) goto L16
            r3 = r5
            r4 = r2
            goto L28
        L16:
            r3 = r2
        L17:
            byte r4 = (byte) r6
            r0[r3] = r4
            int r4 = r3 + 1
            if (r3 != r5) goto L26
            java.lang.String r5 = new java.lang.String
            r5.<init>(r0, r2)
            r8[r2] = r5
            return
        L26:
            r3 = r1[r7]
        L28:
            int r3 = -r3
            int r6 = r6 + r3
            int r6 = r6 + 6
            int r7 = r7 + 1
            r3 = r4
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fingerprintjs.android.fpjs_pro_internal.B0.b(byte, short, int, java.lang.Object[]):void");
    }

    public static void c(char c2, int i10, String str, String str2, Object[] objArr) {
        char[] charArray;
        int i11;
        int i12;
        int i13;
        char c4;
        long j10;
        f26973o = (n + 59) % 128;
        char[] charArray2 = str2.toCharArray();
        int i14 = n + 87;
        f26973o = i14 % 128;
        int i15 = 2;
        int i16 = 0;
        if (i14 % 2 == 0) {
            charArray = str.toCharArray();
            int i17 = 55 / 0;
        } else {
            charArray = str.toCharArray();
        }
        f26973o = (n + 67) % 128;
        char[] charArray3 = "\u0000\u0000\u0000\u0000".toCharArray();
        cs csVar = new cs();
        int length = charArray2.length;
        char[] cArr = new char[length];
        int length2 = charArray3.length;
        char[] cArr2 = new char[length2];
        System.arraycopy(charArray2, 0, cArr, 0, length);
        System.arraycopy(charArray3, 0, cArr2, 0, length2);
        cArr[0] = (char) (cArr[0] ^ c2);
        cArr2[2] = (char) (cArr2[2] + ((char) i10));
        int length3 = charArray.length;
        char[] cArr3 = new char[length3];
        csVar.component5 = 0;
        f26973o = (n + 117) % 128;
        while (csVar.component5 < length3) {
            f26973o = (n + 43) % 128;
            try {
                Object[] objArr2 = {csVar};
                Object D8871 = uH18377.D8871(227711276);
                if (D8871 == null) {
                    byte b7 = (byte) i16;
                    i11 = i15;
                    D8871 = uH18377.setPivotYN16904(52 - (ViewConfiguration.getScrollDefaultDelay() >> 16), TextUtils.indexOf("", "") + 2640, (char) ((ViewConfiguration.getEdgeSlop() >> 16) + 23984), -769049607, false, a((byte) 23, b7, b7), new Class[]{Object.class});
                } else {
                    i11 = i15;
                }
                int intValue = ((Integer) ((Method) D8871).invoke(null, objArr2)).intValue();
                Object[] objArr3 = {csVar};
                Object D88712 = uH18377.D8871(1974380961);
                if (D88712 == null) {
                    byte b8 = (byte) i16;
                    i12 = i16;
                    D88712 = uH18377.setPivotYN16904(50 - TextUtils.lastIndexOf("", '0', i16, i16), TextUtils.getCapsMode("", i16, i16) + 3469, (char) (54087 - Color.blue(i16)), -1441461388, false, a((byte) (f26975q & 28), b8, b8), new Class[]{Object.class});
                } else {
                    i12 = i16;
                }
                int intValue2 = ((Integer) ((Method) D88712).invoke(null, objArr3)).intValue();
                int i18 = cArr[csVar.component5 % 4] * 32718;
                Object[] objArr4 = new Object[3];
                objArr4[i11] = Integer.valueOf(cArr2[intValue]);
                objArr4[1] = Integer.valueOf(i18);
                objArr4[i12] = csVar;
                Object D88713 = uH18377.D8871(-1713517298);
                Class cls = Integer.TYPE;
                if (D88713 == null) {
                    c4 = 1;
                    j10 = 0;
                    i13 = length3;
                    byte b10 = (byte) i12;
                    D88713 = uH18377.setPivotYN16904((SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 51, 2228 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)), (char) (16952 - Color.green(i12)), 1181118427, false, a((byte) 22, b10, b10), new Class[]{Object.class, cls, cls});
                } else {
                    i13 = length3;
                    c4 = 1;
                    j10 = 0;
                }
                ((Method) D88713).invoke(null, objArr4);
                int i19 = cArr[intValue2] * 32718;
                char c10 = cArr2[intValue];
                int i20 = i11;
                Object[] objArr5 = new Object[i20];
                objArr5[c4] = Integer.valueOf(c10);
                objArr5[0] = Integer.valueOf(i19);
                Object D88714 = uH18377.D8871(-510148489);
                if (D88714 == null) {
                    byte b11 = (byte) 0;
                    D88714 = uH18377.setPivotYN16904(TextUtils.getCapsMode("", 0, 0) + 52, (SystemClock.elapsedRealtimeNanos() > j10 ? 1 : (SystemClock.elapsedRealtimeNanos() == j10 ? 0 : -1)) + 3725, (char) (54864 - TextUtils.indexOf("", "", 0, 0)), 1043096226, false, a((byte) 21, b11, b11), new Class[]{cls, cls});
                }
                cArr2[intValue2] = ((Character) ((Method) D88714).invoke(null, objArr5)).charValue();
                cArr[intValue2] = csVar.component9;
                int i21 = csVar.component5;
                cArr3[i21] = (char) ((((r0 ^ r1[i21]) ^ (f26963c ^ 2988085957400289853L)) ^ ((int) (f26964d ^ 2988085957400289853L))) ^ ((char) (f26965e ^ 2988085957400289853L)));
                csVar.component5 = i21 + 1;
                i15 = i20;
                length3 = i13;
                i16 = 0;
            } catch (Throwable th2) {
                Throwable cause = th2.getCause();
                if (cause == null) {
                    throw th2;
                }
                throw cause;
            }
        }
        objArr[0] = new String(cArr3);
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x0187, code lost:
    
        if (r13 != false) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x01a0, code lost:
    
        r4 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0197, code lost:
    
        com.fingerprintjs.android.fpjs_pro_internal.B0.f26973o = (r4 + 107) % 128;
        r4 = r20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0195, code lost:
    
        if (r13 != false) goto L45;
     */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0270  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void d(int r32, int r33, int r34, short r35, byte r36, java.lang.Object[] r37) {
        /*
            Method dump skipped, instructions count: 691
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fingerprintjs.android.fpjs_pro_internal.B0.d(int, int, int, short, byte, java.lang.Object[]):void");
    }

    public static void f() {
        f26972l = new byte[]{97, -26, -89, -18, -6, 5, -3};
        m = 4;
    }

    public static void g() {
        f26974p = new byte[]{77, -120, -45, -44};
        f26975q = 251;
    }

    /* JADX WARN: Code restructure failed: missing block: B:190:0x291c, code lost:
    
        if (r0 != false) goto L261;
     */
    /* JADX WARN: Code restructure failed: missing block: B:191:0x291e, code lost:
    
        r0 = com.fingerprintjs.android.fpjs_pro_internal.B0.f26970j + 33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x053d, code lost:
    
        if (((r0 & r2) | (r0 ^ r2)) != 477111747) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x09f5, code lost:
    
        if (android.os.Build.VERSION.SDK_INT <= 33) goto L90;
     */
    /* JADX WARN: Code restructure failed: missing block: B:464:0x2aac, code lost:
    
        if (r0 != 0) goto L292;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x09f7, code lost:
    
        r0 = com.fingerprintjs.android.fpjs_pro_internal.B0.f26970j;
        com.fingerprintjs.android.fpjs_pro_internal.B0.f26971k = (((r0 | 55) << 1) - (r0 ^ 55)) % 128;
        r0 = -(-android.graphics.Color.red(0));
        r55 = ((r0 | 1064826374) << 1) - (r0 ^ 1064826374);
        r0 = -android.view.View.getDefaultSize(0, 0);
        r2 = com.fingerprintjs.android.fpjs_pro_internal.D1.a();
        r3 = r0 * (-317);
        r4 = (r3 & (-7975)) + (r3 | (-7975));
        r3 = ~r0;
        r6 = (r3 ^ 24) | (r3 & 24);
        r6 = ~((r6 & r2) | (r6 ^ r2));
        r9 = (~r2) | r0;
        r9 = ~((r9 & (-25)) | (r9 ^ (-25)));
        r6 = (((r6 & r9) | (r6 ^ r9)) * (-318)) + r4;
        r4 = ~((24 ^ r0) | (24 & r0));
        r0 = ~((r0 & r2) | (r0 ^ r2));
        r0 = (((r0 & r4) | (r4 ^ r0)) * (-318)) + r6;
        r2 = ~((r2 & r3) | (r3 ^ r2));
        r2 = ((24 & r2) | (24 ^ r2)) * 318;
        r56 = (r0 & r2) + (r0 | r2);
        r0 = -(android.view.KeyEvent.getMaxKeyCode() >> 16);
        r57 = (r0 ^ (-1024869309)) + ((r0 & (-1024869309)) << 1);
        r0 = -android.view.MotionEvent.axisFromString("");
        r2 = com.fingerprintjs.android.fpjs_pro_internal.D1.a();
        r4 = r0 * 398;
        r6 = (r4 & 19404) + (r4 | 19404);
        r4 = ~r0;
        r9 = ~r2;
        r10 = ~((r4 ^ r9) | (r4 & r9));
        r4 = ~((r4 & (-49)) | (r4 ^ (-49)));
        r10 = r10 | r4;
        r9 = ~((r9 & (-49)) | (r9 ^ (-49)));
        r9 = -(-(((r9 & r10) | (r10 ^ r9)) * (-397)));
        r6 = (r4 * (-397)) + ((r6 ^ r9) + ((r6 & r9) << 1));
        r2 = r2 | r4;
        r0 = ~((48 & r0) | (48 ^ r0));
        r4 = new java.lang.Object[1];
        d(r55, r56, r57, (short) ((((r0 & r2) | (r2 ^ r0)) * 397) + r6), (byte) (android.os.Process.myTid() >> 22), r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:470:0x2ab5, code lost:
    
        if (r0 != 0) goto L292;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0adc, code lost:
    
        r0 = new java.lang.Object[]{(java.lang.String) r4[0]};
        r2 = com.fingerprintjs.android.fpjs_pro_internal.uH18377.D8871(1565484532);
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0ae7, code lost:
    
        if (r2 != null) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0ae9, code lost:
    
        r55 = android.widget.ExpandableListView.getPackedPositionChild(0) + 53;
        r2 = 2951 - (android.os.Process.myTid() >> 22);
        r4 = (char) (android.graphics.Color.rgb(0, 0, 0) + 16777216);
        r6 = (byte) (r4 - 4);
        r9 = r6;
        r11 = new java.lang.Object[1];
        b(r6, r9, r9, r11);
        r2 = com.fingerprintjs.android.fpjs_pro_internal.uH18377.setPivotYN16904(r55, r2, r4, -2097887455, false, (java.lang.String) r11[0], new java.lang.Class[]{java.lang.String.class});
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0b24, code lost:
    
        r9 = ((java.lang.Long) ((java.lang.reflect.Method) r2).invoke(null, r0)).longValue();
     */
    /* JADX WARN: Code restructure failed: missing block: B:516:0x0bcd, code lost:
    
        r0 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:517:0x0bd0, code lost:
    
        r55 = 1064826439 - (~(-android.text.TextUtils.lastIndexOf("", '0', 0, 0)));
        r0 = -android.graphics.Color.green(0);
        r3 = new java.lang.Object[1];
        d(r55, (r0 ^ (-40)) + ((r0 & (-40)) << 1), android.text.TextUtils.getOffsetBefore("", 0) - 1024869282, (short) ((-28) - (~(-android.text.TextUtils.lastIndexOf("", '0')))), (byte) (0 - (~((byte) android.view.KeyEvent.getModifierMetaStateMask()))), r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:518:0x0c1a, code lost:
    
        r0 = new java.lang.Object[]{(java.lang.String) r3[0]};
        r2 = com.fingerprintjs.android.fpjs_pro_internal.uH18377.D8871(r24);
     */
    /* JADX WARN: Code restructure failed: missing block: B:519:0x0c22, code lost:
    
        if (r2 != null) goto L94;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0b31, code lost:
    
        r11 = 781488375;
        r3 = r40;
        r2 = r88 ^ r9;
        r57 = r2 | r11;
        r61 = r9 ^ r9;
        r2 = ((-52) * ((((r61 | r2) ^ r9) | ((r61 | r11) ^ r9)) | (r57 ^ r9))) + ((((r57 | r9) ^ r9) * r3) + ((r41 * r9) + ((-51) * r11)));
        r11 = r11 ^ r9;
        r9 = (((((r11 | r2) ^ r9) | ((r9 | r11) ^ r9)) * r3) + r2) + 173665527;
        r0 = ((int) (r9 >> r22)) & ((((~(((int) java.lang.Runtime.getRuntime().maxMemory()) | 1995034956)) | (-2013264878)) * 658) + ((((-1473686254) | r2) * (-658)) - 2324566));
        r2 = ((int) r9) & ((((~(1995731853 | r88)) | (~(r5 | 558505443))) * 979) + (((558505443 | r88) * (-979)) + (((~(1995731853 | r5)) * 979) - 509878920)));
     */
    /* JADX WARN: Code restructure failed: missing block: B:520:0x0c24, code lost:
    
        r55 = android.text.TextUtils.getTrimmedLength("") + 52;
        r2 = 3158 - (android.os.Process.myPid() >> 22);
        r3 = (char) (58075 - (android.view.ViewConfiguration.getZoomControlsTimeout() > 0 ? 1 : (android.view.ViewConfiguration.getZoomControlsTimeout() == 0 ? 0 : -1)));
        r4 = (byte) (r4 - 3);
        r6 = (byte) (r4 - 1);
        r10 = new java.lang.Object[1];
        b(r4, r6, (byte) (r6 + 1), r10);
        r2 = com.fingerprintjs.android.fpjs_pro_internal.uH18377.setPivotYN16904(r55, r2, r3, 424179844, false, (java.lang.String) r10[0], new java.lang.Class[]{java.lang.String.class});
     */
    /* JADX WARN: Code restructure failed: missing block: B:521:0x0c67, code lost:
    
        r0 = ((java.lang.reflect.Method) r2).invoke(null, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:522:0x0c6e, code lost:
    
        r2 = android.view.View.MeasureSpec.makeMeasureSpec(0, 0);
        r55 = (r2 & 1064826376) + (r2 | 1064826376);
        r2 = android.text.TextUtils.lastIndexOf("", '0', 0);
        r56 = (r2 & (-51)) + (r2 | (-51));
        r57 = android.graphics.ImageFormat.getBitsPerPixel(0) - 1024869269;
        r2 = android.view.ViewConfiguration.getMinimumFlingVelocity() >> 16;
        r4 = new java.lang.Object[1];
        d(r55, r56, r57, (short) (((r2 | (-92)) << 1) - (r2 ^ (-92))), (byte) android.graphics.Color.red(0), r4);
        r0 = r0.equals((java.lang.String) r4[0]);
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0bc8, code lost:
    
        if (((r0 & r2) | (r0 ^ r2)) != 1) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:530:0x063c, code lost:
    
        if (((r0 & r2) | (r0 ^ r2)) != 477111747) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:539:0x07f6, code lost:
    
        if (((r0 & r2) | (r0 ^ r2)) != (-1032769152)) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0bca, code lost:
    
        r0 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:545:0x08f9, code lost:
    
        if (((r0 & r2) | (r0 ^ r2)) != (-1032769152)) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0cb8, code lost:
    
        if (r0 == false) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:553:0x09ef, code lost:
    
        if (((r0 & r2) | (r0 ^ r2)) == 542074309) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0cba, code lost:
    
        r15 = 1;
        r26 = true;
     */
    /* JADX WARN: Removed duplicated region for block: B:110:0x1c44  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x1c5a  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x1ccd  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x1f77  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x1fdb  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x2296  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x2308  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x2add  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x2b34  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x3490  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x3495  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x34f4  */
    /* JADX WARN: Removed duplicated region for block: B:395:0x3492  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0cea  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0d48  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x1a9f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object[] h(int r88, java.lang.Object r89) {
        /*
            Method dump skipped, instructions count: 18148
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fingerprintjs.android.fpjs_pro_internal.B0.h(int, java.lang.Object):java.lang.Object[]");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final N14263A23323 e() {
        Object m66constructorimpl;
        String[] strArr;
        int[] iArr;
        int i10 = f26970j;
        f26971k = ((i10 ^ 9) + ((i10 & 9) << 1)) % 128;
        PackageManager packageManager = this.f26976a;
        if (packageManager != null) {
            int identityHashCode = System.identityHashCode(this);
            int i11 = ((1823861972 | identityHashCode) * (-859)) + 720147340;
            int i12 = ~identityHashCode;
            int i13 = -(-(((~((identityHashCode & (-77662417)) | ((-77662417) ^ identityHashCode))) | (~((1823861972 & i12) | (i12 ^ 1823861972)))) * 859));
            int i14 = (i11 & i13) + (i13 | i11);
            int i15 = ~((1746859557 & i12) | (1746859557 ^ i12));
            int i16 = (i14 - (~(((i15 & (-1824521974)) | (i15 ^ (-1824521974))) * 859))) - 1;
            int i17 = ~D1.a();
            int i18 = ~((i17 & (-1449302411)) | (i17 ^ (-1449302411)));
            int i19 = (((9978885 & i18) | (9978885 ^ i18)) * (-970)) + 1873695479;
            if (i16 <= (((i19 ^ (-158204416)) + ((i19 & (-158204416)) << 1)) - (~(-(-(((i18 & (-1459281296)) | ((-1459281296) ^ i18)) * 970))))) - 1) {
                throw null;
            }
            String str = this.f26977b;
            if (str != null) {
                try {
                    Result.Companion companion = Result.INSTANCE;
                    PackageInfo packageInfo = packageManager.getPackageInfo(str, 4096);
                    Intrinsics.checkNotNull(packageInfo);
                    strArr = packageInfo.requestedPermissions;
                    Intrinsics.checkNotNull(strArr);
                    iArr = packageInfo.requestedPermissionsFlags;
                    Intrinsics.checkNotNull(iArr);
                } catch (Throwable th2) {
                    Result.Companion companion2 = Result.INSTANCE;
                    m66constructorimpl = Result.m66constructorimpl(ResultKt.createFailure(th2));
                }
                if (strArr.length != iArr.length) {
                    throw new IllegalStateException();
                }
                ArrayList O02 = CollectionsKt.O0(ArraysKt.k0(strArr), ArraysKt.i0(iArr));
                ArrayList arrayList = new ArrayList();
                Iterator it = O02.iterator();
                while (it.hasNext()) {
                    int i20 = f26971k;
                    f26970j = ((i20 ^ 3) + ((i20 & 3) << 1)) % 128;
                    Object next = it.next();
                    if (((Pair) next).getFirst() != null) {
                        int i21 = f26970j + 9;
                        f26971k = i21 % 128;
                        if (i21 % 2 == 0) {
                            arrayList.add(next);
                            throw null;
                        }
                        arrayList.add(next);
                    }
                }
                m66constructorimpl = Result.m66constructorimpl(kotlin.collections.y.x(arrayList));
                N14263A23323 component5 = bk.component5(m66constructorimpl);
                if (component5 instanceof component8) {
                    f26971k = (f26970j + 39) % 128;
                    return component5;
                }
                if (!(component5 instanceof setTopP6481)) {
                    throw new NoWhenBranchMatchedException();
                }
                setTopP6481 settopp6481 = new setTopP6481(Unit.INSTANCE);
                int i22 = f26970j + 17;
                f26971k = i22 % 128;
                if (i22 % 2 != 0) {
                    return settopp6481;
                }
                throw null;
            }
        }
        return new setTopP6481(Unit.INSTANCE);
    }
}
