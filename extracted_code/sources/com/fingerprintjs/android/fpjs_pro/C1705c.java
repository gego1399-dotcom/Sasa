package com.fingerprintjs.android.fpjs_pro;

import android.graphics.Color;
import android.graphics.PointF;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.fingerprintjs.android.fpjs_pro_internal.cz;
import com.fingerprintjs.android.fpjs_pro_internal.dc;
import com.fingerprintjs.android.fpjs_pro_internal.uH18377;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import java.lang.reflect.Method;

/* renamed from: com.fingerprintjs.android.fpjs_pro.c, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1705c extends Error {

    /* renamed from: e, reason: collision with root package name */
    public static final char f26895e;

    /* renamed from: f, reason: collision with root package name */
    public static final char f26896f;

    /* renamed from: g, reason: collision with root package name */
    public static final char f26897g;

    /* renamed from: h, reason: collision with root package name */
    public static final char f26898h;

    /* renamed from: i, reason: collision with root package name */
    public static final int f26899i;

    /* renamed from: j, reason: collision with root package name */
    public static final int f26900j;

    /* renamed from: k, reason: collision with root package name */
    public static final int f26901k;

    /* renamed from: l, reason: collision with root package name */
    public static final byte[] f26902l;
    public static int m;
    public static int n;

    /* renamed from: o, reason: collision with root package name */
    public static final byte[] f26903o = null;

    /* renamed from: p, reason: collision with root package name */
    public static int f26904p;

    /* renamed from: q, reason: collision with root package name */
    public static int f26905q;

    /* renamed from: r, reason: collision with root package name */
    public static final byte[] f26906r = null;

    static {
        g();
        f26904p = 0;
        f26905q = 1;
        f();
        m = 0;
        n = 1;
        f26895e = (char) 28392;
        f26896f = (char) 53678;
        f26897g = (char) 17526;
        f26898h = (char) 19181;
        f26899i = -207575116;
        f26900j = -185414940;
        f26901k = 1076365079;
        f26902l = new byte[]{-86, -94, 82, -86, 72, 99, -100, -107, -108, 110, 107, -98, -58, 56, 54, -54, -38, -55, 48, 58, -52, -58, 63, -12, 113, -38, 37, -38, 62, 54, -55, -119, 116, 54, 18, -31, -22, 17, -21, 25, -8, 22, -22, -35, 84, 22, -106, 106, -106, -111, 126, 12, -13, 12, 0, -10, -9, 115, -121, 121, -122, 117, 33, -37, 37, 38, -126, -69, 66, -70, 72, 31, 12, -16, 28, 88, -89, 28, 23, -21, 28, 16, -24, 20, -27, 30, 51, -109, -100, 107, -109, 99, -99, 97, -106, -104, 98, 97, -98, 103, -115, 126, -105, -124, 120, -108, -54, -54, 39, 54, -55, 14, -89, 88, 74, -76, 88, 31, -30, 84, -78, 72, -84, 82, -94, 84, -73, -43, 50, -48, 42, 35, 35, -50, -33, 80, -95, 92, 83, -94, -81, 92, -85, 80, -96, 61, -57, 55, -49, -50, 60, 46, -63, -52, 63, -56, 51, -61, 60, -49, 61, 55, -58, 55, 8, -119, 61, 57, 59, -61, 57, -52, 122, -126, 51, 9, -126, -60, 56, 122, 40, -47, 33, -38, 38, 100, -12, 20, 45, 44, 41, 42, 23, -25, -43, 46, -39, 62, 25, -110, -48, 103, -102, -112, -100, 101, -99, 114, -102, -35, 83, 117, -101, -35, 34, -109, 99, -99, 53, -55, 55, -52, 53, -49, -71, 113, -124, -114, 121, 71, -76, -105, 105, -121, 79, -47, -28, 30, -11, 28, 24, 19, -32, 44, -38, 30, 28, 40, -39, 19, -22, 26, -31, 29, 95, 1, -59, -57, 42, -119, 11, 49, -124, 2, -56, 49, -63, 58, -58, -124, 15, -27, -51, 60, 20, 44, -45, -36, 37, 59, 9, -24, -42, 34, -38, 17, -30, -60, 58, -40, 55, 36, -40, 52, -103, -103, -103, -103, -103, -103, -103, -103, -103, -103, -103, -103, -103, -103, -103, -103, -103, -103, -103, -103, -103, -103, -103, -103, -103, -103, -103, -103, -103, -103, -103};
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0023 -> B:4:0x0028). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String b(short r7, short r8, short r9) {
        /*
            int r8 = r8 * 3
            int r8 = r8 + 1
            int r7 = r7 + 97
            int r9 = r9 * 2
            int r9 = r9 + 4
            byte[] r0 = new byte[r8]
            r1 = 0
            byte[] r2 = com.fingerprintjs.android.fpjs_pro.C1705c.f26906r
            if (r2 != 0) goto L15
            r3 = r8
            r7 = r9
            r5 = r1
            goto L28
        L15:
            r3 = r1
        L16:
            byte r4 = (byte) r7
            int r5 = r3 + 1
            r0[r3] = r4
            if (r5 != r8) goto L23
            java.lang.String r7 = new java.lang.String
            r7.<init>(r0, r1)
            return r7
        L23:
            r3 = r2[r9]
            r6 = r9
            r9 = r7
            r7 = r6
        L28:
            int r3 = -r3
            int r9 = r9 + r3
            int r7 = r7 + 1
            r3 = r9
            r9 = r7
            r7 = r3
            r3 = r5
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fingerprintjs.android.fpjs_pro.C1705c.b(short, short, short):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0026 -> B:4:0x0030). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void c(byte r6, byte r7, short r8, java.lang.Object[] r9) {
        /*
            int r7 = r7 * 3
            int r0 = 4 - r7
            int r8 = r8 + 4
            int r6 = r6 + 98
            byte[] r0 = new byte[r0]
            int r7 = 3 - r7
            byte[] r1 = com.fingerprintjs.android.fpjs_pro.C1705c.f26903o
            r2 = 0
            if (r1 != 0) goto L16
            r3 = r1
            r4 = r2
            r1 = r8
            r8 = r7
            goto L30
        L16:
            r3 = r2
        L17:
            int r8 = r8 + 1
            byte r4 = (byte) r6
            r0[r3] = r4
            if (r3 != r7) goto L26
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r2)
            r9[r2] = r6
            return
        L26:
            r4 = r1[r8]
            int r3 = r3 + 1
            r5 = r8
            r8 = r6
            r6 = r4
            r4 = r3
            r3 = r1
            r1 = r5
        L30:
            int r6 = -r6
            int r8 = r8 + r6
            int r6 = r8 + 6
            r8 = r1
            r1 = r3
            r3 = r4
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fingerprintjs.android.fpjs_pro.C1705c.c(byte, byte, short, java.lang.Object[]):void");
    }

    public static void d(int i10, String str, Object[] objArr) {
        int i11;
        int i12;
        char c2;
        int i13 = f26905q + 57;
        f26904p = i13 % 128;
        if (i13 % 2 != 0) {
            str.toCharArray();
            throw null;
        }
        char[] charArray = str.toCharArray();
        cz czVar = new cz();
        char[] cArr = new char[charArray.length];
        int i14 = 0;
        czVar.D8871 = 0;
        char[] cArr2 = new char[2];
        f26905q = (f26904p + 61) % 128;
        while (true) {
            int i15 = czVar.D8871;
            if (i15 >= charArray.length) {
                break;
            }
            cArr2[i14] = charArray[i15];
            char c4 = 1;
            cArr2[1] = charArray[i15 + 1];
            int i16 = 58224;
            int i17 = i14;
            while (i17 < 16) {
                f26905q = (f26904p + 51) % 128;
                char c10 = cArr2[c4];
                char c11 = cArr2[i14];
                char c12 = c4;
                cz czVar2 = czVar;
                int i18 = (c11 + i16) ^ ((c11 << 4) + ((char) (f26897g ^ (-6042376207359611928L))));
                int i19 = c11 >>> 5;
                try {
                    Object[] objArr2 = new Object[4];
                    objArr2[3] = Integer.valueOf(f26898h);
                    objArr2[2] = Integer.valueOf(i19);
                    objArr2[c12] = Integer.valueOf(i18);
                    objArr2[i14] = Integer.valueOf(c10);
                    Object D8871 = uH18377.D8871(329288861);
                    Class cls = Integer.TYPE;
                    if (D8871 == null) {
                        i11 = 329288861;
                        byte b7 = (byte) 2;
                        c2 = 3;
                        byte b8 = (byte) (b7 - 2);
                        i12 = i14;
                        D8871 = uH18377.setPivotYN16904(51 - KeyEvent.getDeadChar(i14, i14), Process.getGidForName("") + 2797, (char) ((ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 32778), -870633912, false, b(b7, b8, b8), new Class[]{cls, cls, cls, cls});
                    } else {
                        i11 = 329288861;
                        i12 = i14;
                        c2 = 3;
                    }
                    char charValue = ((Character) ((Method) D8871).invoke(null, objArr2)).charValue();
                    cArr2[c12] = charValue;
                    char c13 = cArr2[i12];
                    int i20 = (charValue + i16) ^ ((charValue << 4) + ((char) (f26895e ^ (-6042376207359611928L))));
                    int i21 = charValue >>> 5;
                    Object[] objArr3 = new Object[4];
                    objArr3[c2] = Integer.valueOf(f26896f);
                    objArr3[2] = Integer.valueOf(i21);
                    objArr3[c12] = Integer.valueOf(i20);
                    objArr3[i12] = Integer.valueOf(c13);
                    Object D88712 = uH18377.D8871(i11);
                    if (D88712 == null) {
                        byte b10 = (byte) 2;
                        byte b11 = (byte) (b10 - 2);
                        D88712 = uH18377.setPivotYN16904((PointF.length(BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED) > BitmapDescriptorFactory.HUE_RED ? 1 : (PointF.length(BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED) == BitmapDescriptorFactory.HUE_RED ? 0 : -1)) + 51, 2796 - (Process.myTid() >> 22), (char) (TextUtils.lastIndexOf("", '0') + 32780), -870633912, false, b(b10, b11, b11), new Class[]{cls, cls, cls, cls});
                    }
                    cArr2[i12] = ((Character) ((Method) D88712).invoke(null, objArr3)).charValue();
                    i16 -= 40503;
                    i17++;
                    c4 = c12;
                    czVar = czVar2;
                    i14 = i12;
                } catch (Throwable th2) {
                    Throwable cause = th2.getCause();
                    if (cause == null) {
                        throw th2;
                    }
                    throw cause;
                }
            }
            cz czVar3 = czVar;
            int i22 = i14;
            char c14 = c4;
            int i23 = czVar3.D8871;
            cArr[i23] = cArr2[i22];
            cArr[i23 + 1] = cArr2[c14];
            Object[] objArr4 = new Object[2];
            objArr4[c14] = czVar3;
            objArr4[i22] = czVar3;
            Object D88713 = uH18377.D8871(1372754349);
            if (D88713 == null) {
                D88713 = uH18377.setPivotYN16904((ViewConfiguration.getMinimumFlingVelocity() >> 16) + 52, KeyEvent.keyCodeFromString("") + 1003, (char) (View.MeasureSpec.getSize(i22) + 34236), -1905708168, false, "e", new Class[]{Object.class, Object.class});
            }
            ((Method) D88713).invoke(null, objArr4);
            czVar = czVar3;
            i14 = i22;
        }
        int i24 = i14;
        String str2 = new String(cArr, i24, i10);
        int i25 = f26905q + 19;
        f26904p = i25 % 128;
        if (i25 % 2 != 0) {
            throw null;
        }
        objArr[i24] = str2;
    }

    public static void e(int i10, int i11, int i12, short s6, byte b7, Object[] objArr) {
        int i13;
        int i14;
        long j10;
        byte[] bArr;
        int i15;
        int i16;
        byte[] bArr2;
        int i17;
        int i18;
        dc dcVar = new dc();
        StringBuilder sb2 = new StringBuilder();
        int i19 = f26900j;
        try {
            int i20 = 1;
            Object[] objArr2 = {Integer.valueOf(i11), Integer.valueOf(i19)};
            int i21 = 0;
            Object D8871 = uH18377.D8871(-744701904);
            Class cls = Integer.TYPE;
            if (D8871 == null) {
                D8871 = uH18377.setPivotYN16904(53 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)), ExpandableListView.getPackedPositionGroup(0L) + 899, (char) (ViewConfiguration.getDoubleTapTimeout() >> 16), 203907813, false, "b", new Class[]{cls, cls});
            }
            int intValue = ((Integer) ((Method) D8871).invoke(null, objArr2)).intValue();
            int i22 = intValue == -1 ? 1 : 0;
            int i23 = f26899i;
            int i24 = 3;
            byte[] bArr3 = f26902l;
            if (i22 != 0) {
                int i25 = f26904p + 109;
                j10 = 0;
                f26905q = i25 % 128;
                if (i25 % 2 == 0) {
                    throw null;
                }
                if (bArr3 != null) {
                    int length = bArr3.length;
                    bArr2 = new byte[length];
                    int i26 = 0;
                    while (i26 < length) {
                        int i27 = i20;
                        Object[] objArr3 = {Integer.valueOf(bArr3[i26])};
                        Object D88712 = uH18377.D8871(-1890361829);
                        if (D88712 == null) {
                            int normalizeMetaState = KeyEvent.normalizeMetaState(i21) + 52;
                            int i28 = (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 1362;
                            char combineMeasuredStates = (char) View.combineMeasuredStates(i21, i21);
                            i18 = i21;
                            byte b8 = (byte) i24;
                            i17 = i24;
                            byte b10 = (byte) (b8 - 3);
                            D88712 = uH18377.setPivotYN16904(normalizeMetaState, i28, combineMeasuredStates, 1357446350, false, b(b8, b10, b10), new Class[]{cls});
                        } else {
                            i17 = i24;
                            i18 = i21;
                        }
                        bArr2[i26] = ((Byte) ((Method) D88712).invoke(null, objArr3)).byteValue();
                        i26++;
                        i20 = i27;
                        i21 = i18;
                        i24 = i17;
                    }
                } else {
                    bArr2 = bArr3;
                }
                i13 = i24;
                i14 = i20;
                int i29 = i21;
                bArr2.getClass();
                Object[] objArr4 = new Object[2];
                objArr4[i14] = Integer.valueOf(i23);
                objArr4[i29] = Integer.valueOf(i12);
                Object D88713 = uH18377.D8871(-744701904);
                if (D88713 == null) {
                    D88713 = uH18377.setPivotYN16904(KeyEvent.getDeadChar(i29, i29) + 52, (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 899, (char) TextUtils.getOffsetAfter("", i29), 203907813, false, "b", new Class[]{cls, cls});
                }
                intValue = (byte) (((byte) (bArr3[((Integer) ((Method) D88713).invoke(null, objArr4)).intValue()] ^ (-2360518458473264487L))) + ((int) (i19 ^ (-2360518458473264487L))));
                f26905q = (f26904p + 75) % 128;
            } else {
                i13 = 3;
                i14 = 1;
                j10 = 0;
            }
            if (intValue > 0) {
                dcVar.setPivotYN16904 = ((i12 + intValue) - 2) + ((int) (i23 ^ (-2360518458473264487L))) + i22;
                int i30 = f26901k;
                Object[] objArr5 = new Object[4];
                objArr5[i13] = sb2;
                objArr5[2] = Integer.valueOf(i30);
                objArr5[i14] = Integer.valueOf(i10);
                objArr5[0] = dcVar;
                Object D88714 = uH18377.D8871(-1800594158);
                if (D88714 == null) {
                    byte b11 = (byte) 0;
                    byte b12 = b11;
                    D88714 = uH18377.setPivotYN16904((KeyEvent.getMaxKeyCode() >> 16) + 52, 2744 - Color.alpha(0), (char) ((SystemClock.uptimeMillis() > j10 ? 1 : (SystemClock.uptimeMillis() == j10 ? 0 : -1)) - 1), 1259782087, false, b(b11, b12, b12), new Class[]{Object.class, cls, cls, Object.class});
                }
                ((StringBuilder) ((Method) D88714).invoke(null, objArr5)).append(dcVar.component9);
                dcVar.vD14832N6715 = dcVar.component9;
                if (bArr3 != null) {
                    int length2 = bArr3.length;
                    bArr = new byte[length2];
                    f26905q = (f26904p + 115) % 128;
                    for (int i31 = 0; i31 < length2; i31++) {
                        bArr[i31] = (byte) (bArr3[i31] ^ (-2360518458473264487L));
                    }
                } else {
                    bArr = bArr3;
                }
                if (bArr != null) {
                    f26905q = (f26904p + 75) % 128;
                    i15 = i14;
                    i16 = i15;
                } else {
                    i15 = i14;
                    i16 = 0;
                }
                while (true) {
                    dcVar.D8871 = i15;
                    if (dcVar.D8871 >= intValue) {
                        break;
                    }
                    f26904p = (f26905q + 37) % 128;
                    if (i16 == 0) {
                        dcVar.setPivotYN16904--;
                        throw null;
                    }
                    dcVar.setPivotYN16904 = dcVar.setPivotYN16904 - 1;
                    char c2 = (char) (dcVar.vD14832N6715 + (((byte) (((byte) (bArr3[r0] ^ (-2360518458473264487L))) + s6)) ^ b7));
                    dcVar.component9 = c2;
                    sb2.append(c2);
                    dcVar.vD14832N6715 = dcVar.component9;
                    i15 = dcVar.D8871 + 1;
                }
            }
            objArr[0] = sb2.toString();
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause == null) {
                throw th2;
            }
            throw cause;
        }
    }

    public static void f() {
        f26903o = new byte[]{31, 64, 108, 58, -6, 5, -3};
    }

    public static void g() {
        f26906r = new byte[]{99, 95, -77, -10};
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x1834, code lost:
    
        r49 = 52 - android.text.TextUtils.indexOf(r6, r6, 0);
        r11 = android.text.TextUtils.getOffsetBefore(r6, 0) + 2951;
        r10 = (char) (android.view.ViewConfiguration.getMaximumDrawingCacheSize() >> 24);
        r12 = (byte) 1;
        r13 = (byte) (r12 - 1);
        r15 = new java.lang.Object[1];
        c(r12, r13, (byte) (r13 - 1), r15);
        r11 = com.fingerprintjs.android.fpjs_pro_internal.uH18377.setPivotYN16904(r49, r11, r10, -2097887455, false, (java.lang.String) r15[0], new java.lang.Class[]{r9});
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x186d, code lost:
    
        r10 = ((java.lang.Long) ((java.lang.reflect.Method) r11).invoke(null, r8)).longValue();
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x187a, code lost:
    
        r12 = 667748802;
        r34 = r6;
        r5 = (246 * r10) + ((-244) * r12);
        r14 = -245;
        r10 = r10 ^ r3;
        r7 = android.os.Process.myTid();
        r45 = ((((r10 | (r7 ^ r3)) ^ r3) | ((r10 | r12) ^ r3)) * r14) + r5;
        r5 = (r10 | r7) ^ r3;
        r7 = ((245 * (r5 | r12)) + ((r14 * r5) + r45)) + 287405100;
        r10 = ((((~((-469620940) | r78)) | 430725323) | (~((-967605472) | r78))) * (-880)) - 818885110;
        r6 = (~((-469620940) | r43)) | 967605471;
        r11 = ~(469620939 | r78);
        r5 = ((int) (r7 >> 32)) & ((r11 * 880) + (((r6 | r11) * (-880)) + r10));
        r6 = ((int) r7) & j0.f.c((~((int) android.os.Process.getElapsedCpuTime())) | 1710053163, -828, (((~(1710053163 | r7)) | 1147687722) * (-828)) - 1754753727, 1415187888);
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x190a, code lost:
    
        if (((r5 & r6) | (r5 ^ r6)) != 0) goto L151;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x190c, code lost:
    
        r5 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x190f, code lost:
    
        r6 = com.fingerprintjs.android.fpjs_pro_internal.Q2.component9();
        r7 = r5 * (-575);
        r8 = -(-(r3 * (-575)));
        r10 = (r7 ^ r8) + ((r7 & r8) << 1);
        r8 = ~r5;
        r11 = ~r3;
        r12 = ~((r8 ^ r11) | (r8 & r11));
        r11 = ~((r11 & r6) | (r11 ^ r6));
        r11 = ((r11 & r12) | (r12 ^ r11)) * 576;
        r12 = (r10 ^ r11) + ((r10 & r11) << 1);
        r10 = ~((r8 ^ r3) | (r8 & r3));
        r3 = ~r3;
        r6 = ~r6;
        r6 = (r6 & r3) | (r3 ^ r6);
        r5 = ~((r5 & r6) | (r6 ^ r5));
        r5 = -(-(((r5 & r10) | (r10 ^ r5)) * 576));
        r3 = ((~((r3 & r8) | (r8 ^ r3))) * 576) + ((r12 & r5) + (r5 | r12));
        r2 = r2 - 116;
        r2 = (r2 | 117) + (r2 & 117);
        r5 = com.fingerprintjs.android.fpjs_pro.C1705c.m;
        com.fingerprintjs.android.fpjs_pro.C1705c.n = (((r5 | 117) << 1) - (r5 ^ 117)) % 128;
        r6 = r34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x190e, code lost:
    
        r5 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x1977, code lost:
    
        r34 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x1981, code lost:
    
        if (r3 < 25.2d) goto L157;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x1983, code lost:
    
        r0 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:191:0x2453, code lost:
    
        if (((((int) (r7 >> 32)) & j0.f.c((~((~((int) java.lang.Runtime.getRuntime().totalMemory())) | (-2113541))) | (-2080307184), 576, (((~((-1759823568) | r2)) | 1757710027) * 576) - 1771464918, -1171306304)) | (((int) r7) & (((((~((-1537534355) | r5)) | (~(1537534354 | r78))) | (~(1320206531 | r78))) * 831) + (((~((-68157506) | r78)) * (-1662)) + ((((~((-1320206532) | r5)) | (~(1605691859 | r78))) * (-831)) - 1648020892))))) == 0) goto L241;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0676, code lost:
    
        if (((r2 & r7) | (r7 ^ r2)) != 477111747) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0679, code lost:
    
        r43 = r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x09b4, code lost:
    
        if (android.os.Build.VERSION.SDK_INT <= 33) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x09b6, code lost:
    
        r0 = -(-android.text.TextUtils.getOffsetBefore("", 0));
        r2 = (r0 ^ 28) + ((r0 & 28) << 1);
        r0 = new java.lang.Object[1];
        d(r2, "圄燇厓뚔楜蚨냥䋵\udf83\udc6f䣻೩\ud97f\u0e74쾌똤ƃ퇚ꛢ㘚怭鵔䨥\ueccd⋟\uf088ಓ칡", r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:491:0x1802, code lost:
    
        if (((((int) (r14 >> 32)) & (((~(r3 | (-472236029))) * 886) + ((((~(r3 | 1909462439)) | (-472236029)) * (-1772)) + (((r8 | (~((-203795033) | r3))) * 886) - 1707967884)))) | (((int) r14) & j0.f.c((-1711966723) | r43, -828, (((~(r43 | (-1711966723))) | 274740312) * (-828)) - 1754753727, 169238136))) == 477111747) goto L140;
     */
    /* JADX WARN: Code restructure failed: missing block: B:497:0x0aca, code lost:
    
        r0 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:498:0x0acd, code lost:
    
        r0 = android.os.Process.myTid() >> 22;
        r10 = ((r0 | 1260729060) << 1) - (r0 ^ 1260729060);
        r0 = -(android.view.ViewConfiguration.getGlobalActionKeyTimeout() > 0 ? 1 : (android.view.ViewConfiguration.getGlobalActionKeyTimeout() == 0 ? 0 : -1));
        r11 = ((r0 | (-111)) << 1) - (r0 ^ (-111));
        r0 = android.graphics.drawable.Drawable.resolveOpacity(0, 0);
        r2 = (r0 * (-559)) - 195097883;
        r3 = -(-((~((r3 ^ r0) | (r3 & r0))) * (-560)));
        r8 = (r2 ^ r3) + ((r2 & r3) << 1);
        r2 = (122842378 & r0) | (122842378 ^ r0);
        r2 = ((~((r2 & r78) | (r2 ^ r78))) * (-560)) + r8;
        r0 = ~r0;
        r0 = ~((r0 & (-122842379)) | (r0 ^ (-122842379)));
        r3 = ~(((-122842379) & r3) | (r3 ^ (-122842379)));
        r0 = ((r0 & r3) | (r0 ^ r3)) * 560;
        r15 = new java.lang.Object[1];
        e(r10, r11, (r2 & r0) + (r0 | r2), (short) ((android.os.Process.getThreadPriority(0) + 20) >> 6), (byte) (113 - (~(-(android.util.TypedValue.complexToFloat(0) > com.huawei.hms.maps.model.BitmapDescriptorFactory.HUE_RED ? 1 : (android.util.TypedValue.complexToFloat(0) == com.huawei.hms.maps.model.BitmapDescriptorFactory.HUE_RED ? 0 : -1))))), r15);
     */
    /* JADX WARN: Code restructure failed: missing block: B:499:0x0b4e, code lost:
    
        r0 = new java.lang.Object[]{(java.lang.String) r15[0]};
        r2 = com.fingerprintjs.android.fpjs_pro_internal.uH18377.D8871(-957097391);
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x09d0, code lost:
    
        r0 = new java.lang.Object[]{(java.lang.String) r0[0]};
        r2 = com.fingerprintjs.android.fpjs_pro_internal.uH18377.D8871(1565484532);
     */
    /* JADX WARN: Code restructure failed: missing block: B:500:0x0b56, code lost:
    
        if (r2 != null) goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:501:0x0b58, code lost:
    
        r49 = 52 - (android.view.ViewConfiguration.getLongPressTimeout() >> 16);
        r2 = 3157 - android.text.TextUtils.indexOf((java.lang.CharSequence) "", '0', 0, 0);
        r3 = (char) ((android.view.ViewConfiguration.getMaximumFlingVelocity() >> 16) + 58074);
        r5 = (byte) 1;
        r8 = r5;
        r11 = new java.lang.Object[1];
        c(r5, r8, (byte) (r8 + 1), r11);
        r2 = com.fingerprintjs.android.fpjs_pro_internal.uH18377.setPivotYN16904(r49, r2, r3, 424179844, false, (java.lang.String) r11[0], new java.lang.Class[]{r9});
     */
    /* JADX WARN: Code restructure failed: missing block: B:502:0x0b96, code lost:
    
        r0 = ((java.lang.reflect.Method) r2).invoke(null, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:503:0x0b9d, code lost:
    
        r10 = android.graphics.Color.alpha(0) + 1260728995;
        r11 = (-125) - (~(-(android.util.TypedValue.complexToFraction(0, com.huawei.hms.maps.model.BitmapDescriptorFactory.HUE_RED, com.huawei.hms.maps.model.BitmapDescriptorFactory.HUE_RED) > com.huawei.hms.maps.model.BitmapDescriptorFactory.HUE_RED ? 1 : (android.util.TypedValue.complexToFraction(0, com.huawei.hms.maps.model.BitmapDescriptorFactory.HUE_RED, com.huawei.hms.maps.model.BitmapDescriptorFactory.HUE_RED) == com.huawei.hms.maps.model.BitmapDescriptorFactory.HUE_RED ? 0 : -1))));
        r12 = (-122842367) - android.text.TextUtils.indexOf("", "", 0, 0);
        r3 = (byte) android.view.KeyEvent.getModifierMetaStateMask();
        r15 = new java.lang.Object[1];
        e(r10, r11, r12, (short) ((r3 & 1) + (r3 | 1)), (byte) ((android.view.ViewConfiguration.getFadingEdgeLength() >> 16) + 3), r15);
        r0 = r0.equals((java.lang.String) r15[0]);
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x09db, code lost:
    
        if (r2 != null) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:511:0x079c, code lost:
    
        if (((r2 & r7) | (r7 ^ r2)) != 477111747) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:519:0x089e, code lost:
    
        if (((r0 & r2) | (r0 ^ r2)) != (-1032769152)) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x09dd, code lost:
    
        r49 = (android.util.TypedValue.complexToFraction(0, com.huawei.hms.maps.model.BitmapDescriptorFactory.HUE_RED, com.huawei.hms.maps.model.BitmapDescriptorFactory.HUE_RED) > com.huawei.hms.maps.model.BitmapDescriptorFactory.HUE_RED ? 1 : (android.util.TypedValue.complexToFraction(0, com.huawei.hms.maps.model.BitmapDescriptorFactory.HUE_RED, com.huawei.hms.maps.model.BitmapDescriptorFactory.HUE_RED) == com.huawei.hms.maps.model.BitmapDescriptorFactory.HUE_RED ? 0 : -1)) + 52;
        r2 = (android.os.Process.myTid() >> 22) + 2951;
        r3 = (char) android.graphics.Color.blue(0);
        r5 = (byte) 1;
        r8 = (byte) (r5 - 1);
        r11 = new java.lang.Object[1];
        c(r5, r8, (byte) (r8 - 1), r11);
        r2 = com.fingerprintjs.android.fpjs_pro_internal.uH18377.setPivotYN16904(r49, r2, r3, -2097887455, false, (java.lang.String) r11[0], new java.lang.Class[]{r9});
     */
    /* JADX WARN: Code restructure failed: missing block: B:527:0x09ae, code lost:
    
        if (((r0 & r2) | (r0 ^ r2)) == 542074309) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0a19, code lost:
    
        r10 = ((java.lang.Long) ((java.lang.reflect.Method) r2).invoke(null, r0)).longValue();
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0a26, code lost:
    
        r12 = -794470924;
        r14 = 765;
        r44 = r12 ^ r3;
        r49 = r10 ^ r3;
        r51 = r44 | r49;
        r7 = (int) android.os.Process.getElapsedCpuTime();
        r53 = r7 ^ r3;
        r14 = ((r14 * (((r44 | r7) ^ r3) | (((r49 | r53) | r12) ^ r3))) + ((1530 * ((r51 ^ r3) | ((r44 | r53) ^ r3))) + ((((((r51 | r53) ^ r3) | (((r44 | r10) | r7) ^ r3)) | (((r49 | r12) | r7) ^ r3)) * r14) + (((-764) * r10) + ((-1529) * r12))))) + 1749624826;
        r0 = ((int) (r14 >> 32)) & ((((~(2138814335 | r78)) | 286261544) * 235) + ((((~(493924734 | r78)) | 1931151145) * (-470)) + ((((~(493924734 | r43)) | 1931151145) * (-235)) - 1562997925)));
        r2 = ((int) r14) & j0.f.c((~(1048943853 | r43)) | 18882576, 933, (((~(388282556 | r43)) | 1048943853) * (-933)) + 779440362, 1052797660);
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0ac5, code lost:
    
        if (((r0 & r2) | (r0 ^ r2)) != 1) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0ac7, code lost:
    
        r0 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0bde, code lost:
    
        if (r0 == false) goto L93;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0be0, code lost:
    
        com.fingerprintjs.android.fpjs_pro_internal.Q2.component9();
        com.fingerprintjs.android.fpjs_pro_internal.Q2.component9();
        r0 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x170d, code lost:
    
        if (((r2 & r3) | (r2 ^ r3)) != 477111747) goto L132;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x1804, code lost:
    
        r2 = 0;
        r3 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x1808, code lost:
    
        if (r2 >= 28) goto L531;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x180a, code lost:
    
        r8 = r0[r2];
        r12 = new java.lang.Object[1];
        d(android.view.View.MeasureSpec.getMode(0) + 12, "랠䗐녵䎭\ueedf酄煦쟹ꃲ炉\ue041쌣", r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x1827, code lost:
    
        r8 = new java.lang.Object[]{((java.lang.String) r12[0]).concat(java.lang.String.valueOf(r8))};
        r11 = com.fingerprintjs.android.fpjs_pro_internal.uH18377.D8871(1565484532);
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x1832, code lost:
    
        if (r11 != null) goto L147;
     */
    /* JADX WARN: Removed duplicated region for block: B:154:0x1f74  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x1fe3  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x25ff  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x266b  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x2ef3  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x2f06  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x2f72  */
    /* JADX WARN: Removed duplicated region for block: B:319:0x3c4d  */
    /* JADX WARN: Removed duplicated region for block: B:321:0x3cbc  */
    /* JADX WARN: Removed duplicated region for block: B:394:0x2f02  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object[] h(int r78, java.lang.Object r79) {
        /*
            Method dump skipped, instructions count: 16743
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fingerprintjs.android.fpjs_pro.C1705c.h(int, java.lang.Object):java.lang.Object[]");
    }
}
