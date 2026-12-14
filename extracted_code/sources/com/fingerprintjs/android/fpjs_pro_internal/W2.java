package com.fingerprintjs.android.fpjs_pro_internal;

import android.graphics.Color;
import android.media.AudioTrack;
import android.os.Process;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import java.lang.reflect.Method;

/* loaded from: classes3.dex */
public abstract class W2 {

    /* renamed from: a, reason: collision with root package name */
    public static final long f27828a;

    /* renamed from: b, reason: collision with root package name */
    public static final int f27829b;

    /* renamed from: c, reason: collision with root package name */
    public static final char f27830c;

    /* renamed from: d, reason: collision with root package name */
    public static final char f27831d;

    /* renamed from: e, reason: collision with root package name */
    public static final char f27832e;

    /* renamed from: f, reason: collision with root package name */
    public static final char f27833f;

    /* renamed from: g, reason: collision with root package name */
    public static final char f27834g;

    /* renamed from: h, reason: collision with root package name */
    public static int f27835h;

    /* renamed from: i, reason: collision with root package name */
    public static int f27836i;

    /* renamed from: j, reason: collision with root package name */
    public static final byte[] f27837j = null;

    /* renamed from: k, reason: collision with root package name */
    public static int f27838k;

    /* renamed from: l, reason: collision with root package name */
    public static int f27839l;
    public static final byte[] m = null;

    static {
        g();
        f27838k = 0;
        f27839l = 1;
        f();
        f27835h = 0;
        f27836i = 1;
        f27828a = 2988085957400289853L;
        f27829b = -1053990339;
        f27830c = (char) 951;
        f27831d = (char) 20971;
        f27832e = (char) 16124;
        f27833f = (char) 7555;
        f27834g = (char) 5492;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0024 -> B:4:0x002b). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String a(short r7, short r8, int r9) {
        /*
            int r8 = r8 * 3
            int r8 = 1 - r8
            int r7 = r7 * 4
            int r7 = r7 + 4
            int r9 = r9 + 99
            byte[] r0 = new byte[r8]
            byte[] r1 = com.fingerprintjs.android.fpjs_pro_internal.W2.m
            r2 = 0
            if (r1 != 0) goto L16
            r9 = r7
            r3 = r1
            r5 = r2
            r1 = r8
            goto L2b
        L16:
            r3 = r2
        L17:
            byte r4 = (byte) r9
            int r5 = r3 + 1
            r0[r3] = r4
            if (r5 != r8) goto L24
            java.lang.String r7 = new java.lang.String
            r7.<init>(r0, r2)
            return r7
        L24:
            r3 = r1[r7]
            r6 = r9
            r9 = r7
            r7 = r3
            r3 = r1
            r1 = r6
        L2b:
            int r7 = r7 + r1
            int r9 = r9 + 1
            r1 = r9
            r9 = r7
            r7 = r1
            r1 = r3
            r3 = r5
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fingerprintjs.android.fpjs_pro_internal.W2.a(short, short, int):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0020  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0028 -> B:4:0x002e). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void b(int r7, short r8, short r9, java.lang.Object[] r10) {
        /*
            int r8 = r8 * 3
            int r8 = r8 + 1
            int r9 = r9 * 3
            int r9 = r9 + 4
            int r7 = 99 - r7
            byte[] r0 = new byte[r8]
            byte[] r1 = com.fingerprintjs.android.fpjs_pro_internal.W2.f27837j
            r2 = 0
            if (r1 != 0) goto L15
            r3 = r1
            r4 = r2
            r1 = r9
            goto L2e
        L15:
            r3 = r9
            r9 = r7
            r7 = r3
            r3 = r2
        L19:
            int r4 = r3 + 1
            byte r5 = (byte) r9
            r0[r3] = r5
            if (r4 != r8) goto L28
            java.lang.String r7 = new java.lang.String
            r7.<init>(r0, r2)
            r10[r2] = r7
            return
        L28:
            r3 = r1[r7]
            r6 = r1
            r1 = r7
            r7 = r3
            r3 = r6
        L2e:
            int r7 = -r7
            int r9 = r9 + r7
            int r9 = r9 + 6
            int r7 = r1 + 1
            r1 = r3
            r3 = r4
            goto L19
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fingerprintjs.android.fpjs_pro_internal.W2.b(int, short, short, java.lang.Object[]):void");
    }

    public static void c(char c2, int i10, String str, String str2, Object[] objArr) {
        long j10;
        int i11;
        int i12;
        int i13;
        char c4;
        f27839l = (f27838k + 113) % 128;
        char[] charArray = str2.toCharArray();
        f27839l = (f27838k + 29) % 128;
        char[] charArray2 = str.toCharArray();
        f27839l = (f27838k + 71) % 128;
        char[] charArray3 = "\u0000\u0000\u0000\u0000".toCharArray();
        cs csVar = new cs();
        int length = charArray.length;
        char[] cArr = new char[length];
        int length2 = charArray3.length;
        char[] cArr2 = new char[length2];
        int i14 = 0;
        System.arraycopy(charArray, 0, cArr, 0, length);
        System.arraycopy(charArray3, 0, cArr2, 0, length2);
        cArr[0] = (char) (cArr[0] ^ c2);
        int i15 = 2;
        cArr2[2] = (char) (cArr2[2] + ((char) i10));
        int length3 = charArray2.length;
        char[] cArr3 = new char[length3];
        csVar.component5 = 0;
        while (csVar.component5 < length3) {
            f27838k = (f27839l + 107) % 128;
            try {
                Object[] objArr2 = {csVar};
                Object D8871 = uH18377.D8871(227711276);
                if (D8871 == null) {
                    byte b7 = (byte) i14;
                    j10 = 0;
                    byte b8 = b7;
                    D8871 = uH18377.setPivotYN16904(51 - TextUtils.indexOf((CharSequence) "", '0'), (ExpandableListView.getPackedPositionForChild(i14, i14) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(i14, i14) == 0L ? 0 : -1)) + 2641, (char) (23984 - (ViewConfiguration.getJumpTapTimeout() >> 16)), -769049607, false, a(b7, b8, (byte) (b8 | 21)), new Class[]{Object.class});
                } else {
                    j10 = 0;
                }
                int intValue = ((Integer) ((Method) D8871).invoke(null, objArr2)).intValue();
                Object[] objArr3 = {csVar};
                Object D88712 = uH18377.D8871(1974380961);
                if (D88712 == null) {
                    byte b10 = (byte) i14;
                    i11 = i15;
                    byte b11 = b10;
                    i12 = i14;
                    D88712 = uH18377.setPivotYN16904((ViewConfiguration.getEdgeSlop() >> 16) + 51, (ViewConfiguration.getPressedStateDuration() >> 16) + 3469, (char) (54087 - (ViewConfiguration.getEdgeSlop() >> 16)), -1441461388, false, a(b10, b11, (byte) (b11 | 22)), new Class[]{Object.class});
                } else {
                    i11 = i15;
                    i12 = i14;
                }
                int intValue2 = ((Integer) ((Method) D88712).invoke(null, objArr3)).intValue();
                int i16 = cArr[csVar.component5 % 4] * 32718;
                Object[] objArr4 = new Object[3];
                objArr4[i11] = Integer.valueOf(cArr2[intValue]);
                objArr4[1] = Integer.valueOf(i16);
                objArr4[i12] = csVar;
                Object D88713 = uH18377.D8871(-1713517298);
                Class cls = Integer.TYPE;
                if (D88713 == null) {
                    c4 = 1;
                    byte b12 = (byte) i12;
                    byte b13 = b12;
                    i13 = intValue2;
                    D88713 = uH18377.setPivotYN16904(51 - ExpandableListView.getPackedPositionChild(j10), 2227 - (ViewConfiguration.getJumpTapTimeout() >> 16), (char) (16952 - (TypedValue.complexToFloat(i12) > BitmapDescriptorFactory.HUE_RED ? 1 : (TypedValue.complexToFloat(i12) == BitmapDescriptorFactory.HUE_RED ? 0 : -1))), 1181118427, false, a(b12, b13, (byte) (b13 | 20)), new Class[]{Object.class, cls, cls});
                } else {
                    i13 = intValue2;
                    c4 = 1;
                }
                ((Method) D88713).invoke(null, objArr4);
                int i17 = cArr[i13] * 32718;
                int i18 = i11;
                Object[] objArr5 = new Object[i18];
                objArr5[c4] = Integer.valueOf(cArr2[intValue]);
                objArr5[0] = Integer.valueOf(i17);
                Object D88714 = uH18377.D8871(-510148489);
                if (D88714 == null) {
                    byte b14 = (byte) 0;
                    byte b15 = b14;
                    D88714 = uH18377.setPivotYN16904(View.combineMeasuredStates(0, 0) + 52, Gravity.getAbsoluteGravity(0, 0) + 3726, (char) (54864 - View.combineMeasuredStates(0, 0)), 1043096226, false, a(b14, b15, (byte) (b15 | 19)), new Class[]{cls, cls});
                }
                cArr2[i13] = ((Character) ((Method) D88714).invoke(null, objArr5)).charValue();
                cArr[i13] = csVar.component9;
                int i19 = csVar.component5;
                cArr3[i19] = (char) ((((r0 ^ charArray2[i19]) ^ (f27828a ^ 2988085957400289853L)) ^ ((int) (f27829b ^ 2988085957400289853L))) ^ ((char) (f27830c ^ 2988085957400289853L)));
                csVar.component5 = i19 + 1;
                i15 = i18;
                i14 = 0;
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

    public static void d(int i10, String str, Object[] objArr) {
        int i11;
        int i12;
        int i13;
        char[] charArray = str.toCharArray();
        f27839l = (f27838k + 33) % 128;
        char[] cArr = charArray;
        cz czVar = new cz();
        char[] cArr2 = new char[cArr.length];
        czVar.D8871 = 0;
        int i14 = 2;
        char[] cArr3 = new char[2];
        while (true) {
            int i15 = czVar.D8871;
            if (i15 >= cArr.length) {
                objArr[0] = new String(cArr2, 0, i10);
                return;
            }
            int i16 = f27838k + 61;
            f27839l = i16 % 128;
            int i17 = 58224;
            char c2 = 1;
            if (i16 % i14 == 0) {
                cArr3[0] = cArr[i15];
                cArr3[1] = cArr[i15];
                i11 = 1;
            } else {
                cArr3[0] = cArr[i15];
                cArr3[1] = cArr[i15 + 1];
                i11 = 0;
            }
            while (i11 < 16) {
                char c4 = cArr3[c2];
                char c10 = cArr3[0];
                char c11 = c2;
                int i18 = i14;
                char[] cArr4 = cArr3;
                int i19 = (c10 + i17) ^ ((c10 << 4) + ((char) (f27833f ^ (-6042376207359611928L))));
                int i20 = c10 >>> 5;
                try {
                    Object[] objArr2 = new Object[4];
                    objArr2[3] = Integer.valueOf(f27834g);
                    objArr2[i18] = Integer.valueOf(i20);
                    objArr2[c11] = Integer.valueOf(i19);
                    objArr2[0] = Integer.valueOf(c4);
                    Object D8871 = uH18377.D8871(329288861);
                    Class cls = Integer.TYPE;
                    if (D8871 == null) {
                        i12 = 329288861;
                        byte b7 = (byte) 0;
                        byte b8 = b7;
                        i13 = 32779;
                        D8871 = uH18377.setPivotYN16904(TextUtils.lastIndexOf("", '0') + 52, 2796 - Color.alpha(0), (char) (32779 - (Process.myTid() >> 22)), -870633912, false, a(b7, b8, b8), new Class[]{cls, cls, cls, cls});
                    } else {
                        i12 = 329288861;
                        i13 = 32779;
                    }
                    char charValue = ((Character) ((Method) D8871).invoke(null, objArr2)).charValue();
                    cArr4[c11] = charValue;
                    char c12 = cArr4[0];
                    int i21 = (charValue + i17) ^ ((charValue << 4) + ((char) (f27831d ^ (-6042376207359611928L))));
                    int i22 = charValue >>> 5;
                    Object[] objArr3 = new Object[4];
                    objArr3[3] = Integer.valueOf(f27832e);
                    objArr3[i18] = Integer.valueOf(i22);
                    objArr3[c11] = Integer.valueOf(i21);
                    objArr3[0] = Integer.valueOf(c12);
                    Object D88712 = uH18377.D8871(i12);
                    if (D88712 == null) {
                        byte b10 = (byte) 0;
                        byte b11 = b10;
                        D88712 = uH18377.setPivotYN16904(51 - (ViewConfiguration.getPressedStateDuration() >> 16), 2796 - View.combineMeasuredStates(0, 0), (char) (Color.alpha(0) + i13), -870633912, false, a(b10, b11, b11), new Class[]{cls, cls, cls, cls});
                    }
                    cArr4[0] = ((Character) ((Method) D88712).invoke(null, objArr3)).charValue();
                    i17 -= 40503;
                    i11++;
                    c2 = c11;
                    i14 = i18;
                    cArr3 = cArr4;
                } catch (Throwable th2) {
                    Throwable cause = th2.getCause();
                    if (cause == null) {
                        throw th2;
                    }
                    throw cause;
                }
            }
            int i23 = i14;
            char[] cArr5 = cArr3;
            char c13 = c2;
            int i24 = czVar.D8871;
            cArr2[i24] = cArr5[0];
            cArr2[i24 + 1] = cArr5[c13];
            i14 = i23;
            Object[] objArr4 = new Object[i14];
            objArr4[c13] = czVar;
            objArr4[0] = czVar;
            Object D88713 = uH18377.D8871(1372754349);
            if (D88713 == null) {
                D88713 = uH18377.setPivotYN16904((AudioTrack.getMaxVolume() > BitmapDescriptorFactory.HUE_RED ? 1 : (AudioTrack.getMaxVolume() == BitmapDescriptorFactory.HUE_RED ? 0 : -1)) + 51, TextUtils.getCapsMode("", 0, 0) + 1003, (char) ((ViewConfiguration.getScrollFriction() > BitmapDescriptorFactory.HUE_RED ? 1 : (ViewConfiguration.getScrollFriction() == BitmapDescriptorFactory.HUE_RED ? 0 : -1)) + 34235), -1905708168, false, "e", new Class[]{Object.class, Object.class});
            }
            ((Method) D88713).invoke(null, objArr4);
            cArr3 = cArr5;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:181:0x1d7d, code lost:
    
        if (((r0 & r2) | (r0 ^ r2)) == 0) goto L243;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x03de, code lost:
    
        if (((r2 & r5) | (r5 ^ r2)) != 477111747) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x06fa, code lost:
    
        if (android.os.Build.VERSION.SDK_INT <= 33) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x06fc, code lost:
    
        r0 = com.fingerprintjs.android.fpjs_pro_internal.W2.f27835h;
        com.fingerprintjs.android.fpjs_pro_internal.W2.f27836i = ((r0 & 95) + (r0 | 95)) % 128;
        r0 = (char) (6591 - android.text.TextUtils.lastIndexOf(r11, '0', 0, 0));
        r2 = -(-android.os.Process.getGidForName(r11));
        r3 = (r2 & 1) + (r2 | 1);
        r2 = new java.lang.Object[1];
        c(r0, r3, "咘䳽㿜⩹좆蜍᯽魻ό夦齓␤湝ἔﺂᖢ\uf48bꏼꍤ൭틦䢜ߧ⎃큏糍\udfe6뮉", "⸐ⷞ삙\u1719", r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x072a, code lost:
    
        r0 = new java.lang.Object[]{(java.lang.String) r2[0]};
        r2 = com.fingerprintjs.android.fpjs_pro_internal.uH18377.D8871(1565484532);
     */
    /* JADX WARN: Code restructure failed: missing block: B:486:0x115d, code lost:
    
        r2 = 0;
        r3 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:488:0x1161, code lost:
    
        if (r2 >= 28) goto L555;
     */
    /* JADX WARN: Code restructure failed: missing block: B:489:0x1163, code lost:
    
        r4 = com.fingerprintjs.android.fpjs_pro_internal.W2.f27836i;
        com.fingerprintjs.android.fpjs_pro_internal.W2.f27835h = ((r4 & 19) + (r4 | 19)) % 128;
        r4 = r0[r2];
        r8 = new java.lang.Object[1];
        c((char) (android.view.ViewConfiguration.getLongPressTimeout() >> 16), 0 - (~(-(android.view.ViewConfiguration.getGlobalActionKeyTimeout() > 0 ? 1 : (android.view.ViewConfiguration.getGlobalActionKeyTimeout() == 0 ? 0 : -1)))), "\uf68c卆踆ꉾ䚅҆ꭳ㓙\u2455蘓쫱ࢯ", "曷ﲆ\uef42ඹ", r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0735, code lost:
    
        if (r2 != null) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:490:0x1199, code lost:
    
        r4 = new java.lang.Object[]{((java.lang.String) r8[0]).concat(java.lang.String.valueOf(r4))};
        r5 = com.fingerprintjs.android.fpjs_pro_internal.uH18377.D8871(1565484532);
     */
    /* JADX WARN: Code restructure failed: missing block: B:491:0x11a4, code lost:
    
        if (r5 != null) goto L147;
     */
    /* JADX WARN: Code restructure failed: missing block: B:492:0x11a6, code lost:
    
        r52 = 52 - (android.os.Process.myPid() >> 22);
        r5 = android.text.TextUtils.getTrimmedLength(r11) + 2951;
        r6 = (char) android.graphics.Color.alpha(0);
        r8 = (byte) 1;
        r9 = (byte) (r8 - 1);
        r12 = new java.lang.Object[1];
        b(r9, r8, r9, r12);
        r5 = com.fingerprintjs.android.fpjs_pro_internal.uH18377.setPivotYN16904(r52, r5, r6, -2097887455, false, (java.lang.String) r12[0], new java.lang.Class[]{java.lang.String.class});
     */
    /* JADX WARN: Code restructure failed: missing block: B:493:0x11df, code lost:
    
        r4 = ((java.lang.Long) ((java.lang.reflect.Method) r5).invoke(null, r4)).longValue();
     */
    /* JADX WARN: Code restructure failed: missing block: B:494:0x11ec, code lost:
    
        r6 = 510787390;
        r8 = -560;
        r4 = ((560 * ((((r6 ^ r3) | r4) ^ r3) | ((r25 | r4) ^ r3))) + ((r8 * ((((r4 ^ r3) | r6) | r44) ^ r3)) + ((((r25 | r6) ^ r3) * r8) + ((561 * r4) + ((-559) * r6))))) + 444366512;
        r7 = (int) android.os.SystemClock.uptimeMillis();
     */
    /* JADX WARN: Code restructure failed: missing block: B:495:0x1275, code lost:
    
        if (((((int) r4) & ((((~(2033710046 | r81)) | (~(r13 | 596483636))) * 979) + (((596483636 | r81) * (-979)) + (((~(2033710046 | r13)) * 979) + 836978942)))) | (((int) (r4 >> 32)) & ((((~(r7 | (-474941411))) | (-962285001)) * 301) + ((((~((-962285001) | r7)) | (~((~r7) | 474941410))) * (-301)) + (((~(1029656554 | r7)) * (-301)) + 2098758936))))) != 0) goto L151;
     */
    /* JADX WARN: Code restructure failed: missing block: B:496:0x1277, code lost:
    
        r4 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:498:0x127a, code lost:
    
        r4 = -(-r4);
        r3 = (r3 | r4) + (r3 & r4);
        r2 = ((r2 | 1) << 1) - (r2 ^ 1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:499:0x1279, code lost:
    
        r4 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0737, code lost:
    
        r53 = 52 - android.view.View.getDefaultSize(0, 0);
        r2 = 2951 - (android.view.ViewConfiguration.getScrollDefaultDelay() >> 16);
        r3 = (char) (1 - (android.view.ViewConfiguration.getScrollFriction() > com.huawei.hms.maps.model.BitmapDescriptorFactory.HUE_RED ? 1 : (android.view.ViewConfiguration.getScrollFriction() == com.huawei.hms.maps.model.BitmapDescriptorFactory.HUE_RED ? 0 : -1)));
        r4 = (byte) 1;
        r5 = (byte) (r4 - 1);
        r8 = new java.lang.Object[1];
        b(r5, r4, r5, r8);
        r2 = com.fingerprintjs.android.fpjs_pro_internal.uH18377.setPivotYN16904(r53, r2, r3, -2097887455, false, (java.lang.String) r8[0], new java.lang.Class[]{java.lang.String.class});
     */
    /* JADX WARN: Code restructure failed: missing block: B:503:0x1294, code lost:
    
        if (r3 < 25.2d) goto L157;
     */
    /* JADX WARN: Code restructure failed: missing block: B:504:0x1296, code lost:
    
        r0 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:505:0x1064, code lost:
    
        r12 = r4;
        r14 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0774, code lost:
    
        r2 = ((java.lang.Long) ((java.lang.reflect.Method) r2).invoke(null, r0)).longValue();
     */
    /* JADX WARN: Code restructure failed: missing block: B:514:0x0829, code lost:
    
        r0 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:515:0x082c, code lost:
    
        r0 = -(-android.view.KeyEvent.getDeadChar(0, 0));
        r2 = ((r0 | 13) << 1) - (r0 ^ 13);
        r0 = new java.lang.Object[1];
        d(r2, "\u087f䜮ꚩ팫͚훠ㄿ짙↳᩺魤\ua7d8锵맋", r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:516:0x0845, code lost:
    
        r0 = new java.lang.Object[]{(java.lang.String) r0[0]};
        r2 = com.fingerprintjs.android.fpjs_pro_internal.uH18377.D8871(r20);
     */
    /* JADX WARN: Code restructure failed: missing block: B:517:0x084d, code lost:
    
        if (r2 != null) goto L84;
     */
    /* JADX WARN: Code restructure failed: missing block: B:518:0x084f, code lost:
    
        r53 = android.graphics.Color.blue(0) + 52;
        r2 = 3158 - android.widget.ExpandableListView.getPackedPositionType(0);
        r3 = (char) (android.view.View.getDefaultSize(0, 0) + r19);
        r4 = (byte) 0;
        r5 = (byte) (r4 + 1);
        r9 = new java.lang.Object[1];
        b((byte) (r5 - 1), r4, r5, r9);
        r2 = com.fingerprintjs.android.fpjs_pro_internal.uH18377.setPivotYN16904(r53, r2, r3, 424179844, false, (java.lang.String) r9[0], new java.lang.Class[]{java.lang.String.class});
     */
    /* JADX WARN: Code restructure failed: missing block: B:519:0x0886, code lost:
    
        r0 = ((java.lang.reflect.Method) r2).invoke(null, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0781, code lost:
    
        r4 = -627413637;
        r46 = r2 ^ r3;
        r6 = ((-988) * (r4 | r46)) + (((-493) * r2) + (495 * r4));
        r2 = 494;
        r8 = r4 ^ r3;
        r2 = ((r2 * (((r4 | r2) ^ r3) | (((r8 | r46) ^ r3) | ((r25 | r2) ^ r3)))) + ((((r2 | r8) | r25) * r2) + r6)) + 1582567539;
        r4 = ~((int) android.os.SystemClock.elapsedRealtime());
        r0 = ((int) (r2 >> 32)) & j0.f.c(((~((-1869347511) | r4)) | 1714051764) | (~(432121099 | r4)), 184, (((~(r4 | 2146172863)) | (~((-155295747) | r4))) * (-184)) - 1019427974, 603742416);
        r3 = (int) java.lang.Runtime.getRuntime().maxMemory();
        r2 = ((int) r2) & ((((~((~r3) | 495154516)) | 1932380926) * 168) + ((((~(495154516 | r3)) | 1647086250) * (-168)) + ((((~(1932380926 | r3)) | 209859840) * 336) - 501357939)));
     */
    /* JADX WARN: Code restructure failed: missing block: B:520:0x088d, code lost:
    
        r3 = new java.lang.Object[1];
        c((char) (34319 - (android.os.SystemClock.uptimeMillis() > 0 ? 1 : (android.os.SystemClock.uptimeMillis() == 0 ? 0 : -1))), (-598094771) - (~(-(-(android.os.Process.myTid() >> 22)))), "ቛ", "仫姌ໜⲆ", r3);
        r0 = r0.equals((java.lang.String) r3[0]);
     */
    /* JADX WARN: Code restructure failed: missing block: B:528:0x04ec, code lost:
    
        if (((r2 & r5) | (r5 ^ r2)) != 477111747) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0824, code lost:
    
        if (((r0 & r2) | (r0 ^ r2)) != 1) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:536:0x05e7, code lost:
    
        if (((((int) (r8 >> 32)) & ((((~(r3 | 1199358107)) | 1095778448) * 302) + (((~((-134288645) | r3)) * (-604)) + ((((~((~r3) | (-134288645))) | (~(1333646751 | r3))) * (-302)) - 1169885566)))) | (((int) r8) & ((((-1447069699) | r13) * 756) + ((((~((-1447069699) | r81)) | 9843288) * (-756)) + 477363985)))) != (-1032769152)) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0826, code lost:
    
        r0 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:544:0x06f4, code lost:
    
        if (((r0 & r2) | (r0 ^ r2)) == 542074309) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x08b9, code lost:
    
        if (r0 == false) goto L88;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x08bb, code lost:
    
        r7 = 1;
        r43 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0e67, code lost:
    
        if (r2 == false) goto L156;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0e69, code lost:
    
        r2 = -(-android.graphics.Color.red(0));
        r4 = (r2 ^ 23) + ((r2 & 23) << 1);
        r2 = new java.lang.Object[1];
        d(r4, "\u087f䜮뀓鈝\u087f䜮\u0c5d㕪⏰꼣\u001b뒴雧Ḽ畡썖虯ׁ\u0380餞ⵟ笹ꬕ\ue12f", r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0e85, code lost:
    
        r2 = new java.lang.Object[]{(java.lang.String) r2[0]};
        r4 = com.fingerprintjs.android.fpjs_pro_internal.uH18377.D8871(r20);
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0e8d, code lost:
    
        if (r4 != null) goto L119;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0e8f, code lost:
    
        r53 = (android.view.ViewConfiguration.getPressedStateDuration() >> 16) + 52;
        r4 = android.text.TextUtils.getCapsMode(r11, 0, 0) + 3158;
        r5 = (char) ((android.widget.ExpandableListView.getPackedPositionForChild(0, 0) > 0 ? 1 : (android.widget.ExpandableListView.getPackedPositionForChild(0, 0) == 0 ? 0 : -1)) + 58075);
        r6 = (byte) 0;
        r8 = (byte) (r6 + 1);
        r14 = new java.lang.Object[1];
        b((byte) (r8 - 1), r6, r8, r14);
        r4 = com.fingerprintjs.android.fpjs_pro_internal.uH18377.setPivotYN16904(r53, r4, r5, 424179844, false, (java.lang.String) r14[0], new java.lang.Class[]{java.lang.String.class});
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0ecd, code lost:
    
        r2 = ((java.lang.reflect.Method) r4).invoke(null, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0ed4, code lost:
    
        r4 = (android.util.TypedValue.complexToFloat(0) > com.huawei.hms.maps.model.BitmapDescriptorFactory.HUE_RED ? 1 : (android.util.TypedValue.complexToFloat(0) == com.huawei.hms.maps.model.BitmapDescriptorFactory.HUE_RED ? 0 : -1));
        r5 = -(-android.text.TextUtils.lastIndexOf(r11, '0', 0, 0));
        r6 = ((r5 | 1) << 1) - (r5 ^ 1);
        r5 = new java.lang.Object[1];
        c((char) (((r4 | 27809) << 1) - (r4 ^ 27809)), r6, "υꩉ紈틞轐쐦ꏻ襚귳ฏ뜈衏⼅芀曻䝣饻⩗鲑郍艖ᡣ\ue50fᚘ镋幑숝锭ૐ꠶", "켣搮ꅤ啬", r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0f00, code lost:
    
        r4 = new java.lang.Object[]{(java.lang.String) r5[0]};
        r5 = com.fingerprintjs.android.fpjs_pro_internal.uH18377.D8871(r20);
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0f08, code lost:
    
        if (r5 != null) goto L124;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0f0a, code lost:
    
        r53 = android.view.View.getDefaultSize(0, 0) + 52;
        r6 = (android.graphics.PointF.length(com.huawei.hms.maps.model.BitmapDescriptorFactory.HUE_RED, com.huawei.hms.maps.model.BitmapDescriptorFactory.HUE_RED) > com.huawei.hms.maps.model.BitmapDescriptorFactory.HUE_RED ? 1 : (android.graphics.PointF.length(com.huawei.hms.maps.model.BitmapDescriptorFactory.HUE_RED, com.huawei.hms.maps.model.BitmapDescriptorFactory.HUE_RED) == com.huawei.hms.maps.model.BitmapDescriptorFactory.HUE_RED ? 0 : -1)) + 3158;
        r5 = (char) (58075 - (android.os.SystemClock.uptimeMillis() > 0 ? 1 : (android.os.SystemClock.uptimeMillis() == 0 ? 0 : -1)));
        r8 = (byte) 0;
        r9 = (byte) (r8 + 1);
        r7 = new java.lang.Object[1];
        b((byte) (r9 - 1), r8, r9, r7);
        r5 = com.fingerprintjs.android.fpjs_pro_internal.uH18377.setPivotYN16904(r53, r6, r5, 424179844, false, (java.lang.String) r7[0], new java.lang.Class[]{java.lang.String.class});
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0f4b, code lost:
    
        r4 = ((java.lang.reflect.Method) r5).invoke(null, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x0f52, code lost:
    
        if (r2 == null) goto L132;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0f54, code lost:
    
        r6 = new java.lang.Object[]{r2, r52};
        r2 = com.fingerprintjs.android.fpjs_pro_internal.uH18377.D8871(2072770498);
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x0f63, code lost:
    
        if (r2 != null) goto L129;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0f65, code lost:
    
        r53 = 52 - (android.os.Process.getElapsedCpuTime() > 0 ? 1 : (android.os.Process.getElapsedCpuTime() == 0 ? 0 : -1));
        r2 = (android.view.ViewConfiguration.getKeyRepeatTimeout() >> 16) + 1209;
        r5 = (char) ((android.view.ViewConfiguration.getZoomControlsTimeout() > 0 ? 1 : (android.view.ViewConfiguration.getZoomControlsTimeout() == 0 ? 0 : -1)) + 44355);
        r8 = (byte) 1;
        r9 = (byte) (r8 - 1);
        r14 = new java.lang.Object[1];
        b(r9, r8, r9, r14);
        r2 = com.fingerprintjs.android.fpjs_pro_internal.uH18377.setPivotYN16904(r53, r2, r5, -1540336361, false, (java.lang.String) r14[0], new java.lang.Class[]{java.lang.String.class, r10});
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x0fa4, code lost:
    
        r5 = ((java.lang.Long) ((java.lang.reflect.Method) r2).invoke(null, r6)).longValue();
        r7 = 1592589748;
        r12 = r4;
        r3 = 868;
        r14 = r10;
        r47 = r7 ^ r3;
        r53 = r5 ^ r3;
        r49 = r47 | r53;
        r2 = (-1600034778) + ((867 * ((((r49 | r25) ^ r3) | (((r47 | r5) | r44) ^ r3)) | (((r53 | r7) | r44) ^ r3))) + (((-1734) * (((r49 ^ r3) | ((r47 | r44) ^ r3)) | ((r53 | r44) ^ r3))) + (((-867) * (((r47 | r25) ^ r3) | ((r53 | r25) ^ r3))) + ((r3 * r5) + (r3 * r7)))));
        r4 = ((int) (r2 >> 32)) & (((((~(1022271247 | r13)) | (-2112855888)) | (~((-744884998) | r81))) * 676) + ((((~((-1835469638) | r13)) | 1090584640) * 676) + ((((-1090584641) | r81) * (-676)) + 1470928658)));
        r2 = ((int) r2) & ((((~((-1864801704) | r13)) | 992939182) * 217) + ((((~((-992939183) | r81)) | 723913894) * 217) + ((((~((-992939183) | r13)) | (~((-1864801704) | r81))) * 217) + 483821770)));
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x1061, code lost:
    
        if (((r2 & r4) | (r4 ^ r2)) == 477111747) goto L140;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x1066, code lost:
    
        if (r12 == null) goto L157;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x1068, code lost:
    
        r2 = new java.lang.Object[]{r12, r52};
        r3 = com.fingerprintjs.android.fpjs_pro_internal.uH18377.D8871(2072770498);
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x1077, code lost:
    
        if (r3 != null) goto L137;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x1079, code lost:
    
        r52 = (android.media.AudioTrack.getMaxVolume() > com.huawei.hms.maps.model.BitmapDescriptorFactory.HUE_RED ? 1 : (android.media.AudioTrack.getMaxVolume() == com.huawei.hms.maps.model.BitmapDescriptorFactory.HUE_RED ? 0 : -1)) + 50;
        r3 = (android.os.SystemClock.elapsedRealtimeNanos() > 0 ? 1 : (android.os.SystemClock.elapsedRealtimeNanos() == 0 ? 0 : -1)) + 1208;
        r4 = (char) (android.text.TextUtils.indexOf(r11, r11, 0) + 44356);
        r5 = (byte) 1;
        r6 = (byte) (r5 - 1);
        r10 = new java.lang.Object[1];
        b(r6, r5, r6, r10);
        r3 = com.fingerprintjs.android.fpjs_pro_internal.uH18377.setPivotYN16904(r52, r3, r4, -1540336361, false, (java.lang.String) r10[0], new java.lang.Class[]{java.lang.String.class, r14});
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x10b7, code lost:
    
        r2 = ((java.lang.Long) ((java.lang.reflect.Method) r3).invoke(null, r2)).longValue();
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x10c4, code lost:
    
        r4 = 1573635742;
        r9 = 306;
        r9 = (r9 * r2) + ((r9 * r4) + 610);
        r7 = 305;
        r27 = (r4 | r2) ^ r3;
        r2 = com.fingerprintjs.android.fpjs_pro.AbstractC1704b.b();
        r7 = ((r7 * ((((r2 ^ r3) | r4) ^ r3) | (r2 ^ r3))) + (((r27 | ((r4 | r2) ^ r3)) * r7) + r9)) - 1581080772;
        r2 = ((int) (r7 >> 32)) & j0.f.c(~((-303056961) | r81), -1504, (((~((-1941786356) | r81)) | 1638729395) * 1504) - 1320242614, -875280448);
        r3 = (int) r7;
        r4 = Rh.C.a(711031717);
        r5 = ~r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x115b, code lost:
    
        if ((r2 | (r3 & ((((~(r4 | (-1076960677))) | (~(r5 | (-704938002)))) * 765) + ((((~((-1076960677) | r5)) | 1075842208) * 1530) + (((((~((-1075842209) | r5)) | (~((-1118469) | r4))) | (~((-704938002) | r4))) * 765) - 711846080))))) != 477111747) goto L157;
     */
    /* JADX WARN: Removed duplicated region for block: B:143:0x181a  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x18e7  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x1f2e  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x1f95  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x2f0c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:269:0x2f0d A[Catch: all -> 0x39af, TRY_ENTER, TryCatch #8 {all -> 0x39af, blocks: (B:3:0x000b, B:6:0x0016, B:7:0x0042, B:14:0x0159, B:17:0x016b, B:18:0x01b4, B:28:0x0239, B:30:0x0243, B:31:0x0280, B:33:0x02aa, B:35:0x02b4, B:36:0x02f7, B:38:0x0300, B:40:0x0310, B:41:0x034b, B:47:0x072a, B:49:0x0737, B:50:0x0774, B:60:0x0db1, B:62:0x0dbb, B:63:0x0df4, B:77:0x0e85, B:79:0x0e8f, B:80:0x0ecd, B:82:0x0f00, B:84:0x0f0a, B:85:0x0f4b, B:87:0x0f54, B:89:0x0f65, B:90:0x0fa4, B:94:0x1068, B:96:0x1079, B:97:0x10b7, B:105:0x1324, B:107:0x1331, B:108:0x136e, B:110:0x1437, B:112:0x1441, B:113:0x1478, B:125:0x15b2, B:127:0x15bc, B:128:0x15f6, B:130:0x1715, B:132:0x171f, B:133:0x175a, B:149:0x1a04, B:151:0x1a11, B:152:0x1a57, B:187:0x1fbb, B:189:0x1fc5, B:190:0x2002, B:205:0x2316, B:207:0x2323, B:208:0x236b, B:244:0x25d1, B:246:0x25f7, B:247:0x2637, B:255:0x2740, B:257:0x2746, B:258:0x2777, B:269:0x2f0d, B:271:0x2f1e, B:272:0x2f5f, B:278:0x3082, B:280:0x3088, B:281:0x30c6, B:287:0x3259, B:289:0x3280, B:290:0x32c1, B:300:0x34ac, B:302:0x34b9, B:303:0x34f6, B:311:0x35f2, B:313:0x35f8, B:314:0x3634, B:320:0x373e, B:322:0x3744, B:323:0x377b, B:329:0x388e, B:331:0x38b5, B:332:0x38fe, B:346:0x28cc, B:348:0x28d2, B:349:0x2910, B:356:0x2a50, B:358:0x2a56, B:359:0x2a97, B:365:0x2bdf, B:367:0x2be5, B:368:0x2c21, B:373:0x2d4d, B:375:0x2d53, B:376:0x2d8f, B:490:0x1199, B:492:0x11a6, B:493:0x11df, B:516:0x0845, B:518:0x084f, B:519:0x0886, B:523:0x03e6, B:525:0x03f6, B:526:0x0433, B:531:0x04f1, B:533:0x0500, B:534:0x053c, B:539:0x05ec, B:541:0x05fb, B:542:0x0638), top: B:2:0x000b }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object[] e(int r81, java.lang.Object r82) {
        /*
            Method dump skipped, instructions count: 14776
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fingerprintjs.android.fpjs_pro_internal.W2.e(int, java.lang.Object):java.lang.Object[]");
    }

    public static void f() {
        f27837j = new byte[]{42, -37, -68, -127, -6, 5, -3};
    }

    public static void g() {
        m = new byte[]{5, 53, -76, 43};
    }
}
