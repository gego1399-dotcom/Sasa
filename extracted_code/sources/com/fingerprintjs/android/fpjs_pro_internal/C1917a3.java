package com.fingerprintjs.android.fpjs_pro_internal;

import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.fingerprintjs.android.fpjs_pro.AbstractC1704b;
import com.fingerprintjs.android.fpjs_pro.C1705c;
import com.fingerprintjs.android.fpjs_pro.FingerprintJSProResponse;
import com.fingerprintjs.android.fpjs_pro_internal.fO27287;
import com.google.android.gms.location.LocationRequest;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import dl.C3056n;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: com.fingerprintjs.android.fpjs_pro_internal.a3, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1917a3 {

    /* renamed from: c, reason: collision with root package name */
    public static final long f27880c;

    /* renamed from: d, reason: collision with root package name */
    public static int f27881d;

    /* renamed from: e, reason: collision with root package name */
    public static int f27882e;

    /* renamed from: f, reason: collision with root package name */
    public static final byte[] f27883f = null;

    /* renamed from: g, reason: collision with root package name */
    public static final byte[] f27884g = null;

    /* renamed from: h, reason: collision with root package name */
    public static final int f27885h = 0;

    /* renamed from: i, reason: collision with root package name */
    public static int f27886i;

    /* renamed from: j, reason: collision with root package name */
    public static int f27887j;

    /* renamed from: k, reason: collision with root package name */
    public static final byte[] f27888k = null;

    /* renamed from: a, reason: collision with root package name */
    public final fO27287.AnonymousClass2 f27889a;

    /* renamed from: b, reason: collision with root package name */
    public final Lazy f27890b = LazyKt.lazy(new X2(this));

    static {
        l();
        f27886i = 0;
        f27887j = 1;
        k();
        j();
        f27881d = 0;
        f27882e = 1;
        f27880c = -2058298903565937161L;
    }

    public C1917a3(fO27287.AnonymousClass2 anonymousClass2) {
        this.f27889a = anonymousClass2;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0020  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0026 -> B:4:0x0028). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String a(byte r6, short r7, short r8) {
        /*
            int r7 = r7 * 4
            int r7 = 1 - r7
            int r6 = r6 * 2
            int r6 = 116 - r6
            int r8 = r8 * 3
            int r8 = 3 - r8
            byte[] r0 = new byte[r7]
            r1 = 0
            byte[] r2 = com.fingerprintjs.android.fpjs_pro_internal.C1917a3.f27888k
            if (r2 != 0) goto L16
            r3 = r7
            r5 = r1
            goto L28
        L16:
            r3 = r1
        L17:
            byte r4 = (byte) r6
            int r5 = r3 + 1
            r0[r3] = r4
            int r8 = r8 + 1
            if (r5 != r7) goto L26
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r1)
            return r6
        L26:
            r3 = r2[r8]
        L28:
            int r6 = r6 + r3
            r3 = r5
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fingerprintjs.android.fpjs_pro_internal.C1917a3.a(byte, short, short):java.lang.String");
    }

    public static /* synthetic */ void b(Object[] objArr) {
        int i10;
        int i11;
        int i12;
        char c2;
        char c4;
        char c10;
        char c11;
        char c12;
        int i13;
        Function1 function1;
        Object[] objArr2;
        char c13;
        Object[] objArr3;
        char c14;
        int i14;
        long j10;
        int i15;
        int i16;
        Object[] objArr4;
        C1917a3 c1917a3 = (C1917a3) objArr[0];
        Map map = (Map) objArr[1];
        Function1 function12 = (Function1) objArr[2];
        Function1 function13 = (Function1) objArr[3];
        System.identityHashCode(c1917a3);
        System.identityHashCode(c1917a3);
        Object D8871 = uH18377.D8871(-1032283660);
        byte[] bArr = f27883f;
        if (D8871 == null) {
            int absoluteGravity = Gravity.getAbsoluteGravity(0, 0) + 51;
            int rgb = (-16776110) - Color.rgb(0, 0, 0);
            char indexOf = (char) (24632 - TextUtils.indexOf("", "", 0));
            i10 = 3;
            byte b7 = (byte) (-bArr[47]);
            i11 = -1032283660;
            c2 = 27;
            i12 = -16776110;
            Object[] objArr5 = new Object[1];
            c(b7, (byte) (b7 | 26), bArr[27], objArr5);
            D8871 = uH18377.setPivotYN16904(absoluteGravity, rgb, indexOf, 499333921, false, (String) objArr5[0], null);
        } else {
            i10 = 3;
            i11 = -1032283660;
            i12 = -16776110;
            c2 = 27;
        }
        long j11 = ((Field) D8871).getLong(null);
        int i17 = -ExpandableListView.getPackedPositionGroup(0L);
        int identityHashCode = System.identityHashCode(c1917a3);
        int i18 = i17 * 677;
        int i19 = (i18 & (-38850975)) + (i18 | (-38850975));
        int i20 = i17 & identityHashCode;
        int i21 = (~i20) & (i17 | identityHashCode);
        int i22 = ~identityHashCode;
        int i23 = (i21 ^ i20) | (i20 & i21);
        int i24 = -(-(((i23 ^ (-57558)) | (i23 & (-57558))) * (-676)));
        int i25 = i19 ^ i24;
        int i26 = (i19 & i24) << 1;
        int i27 = (i25 & i26) + (i25 | i26);
        int i28 = ~i17;
        int i29 = i17 & 57557;
        int i30 = ((-57558) & i28) | i29;
        int i31 = (-57558) & i17;
        int i32 = ~((i30 ^ i31) | (i30 & i31));
        int i33 = ~((i22 ^ i17) | (i22 & i17));
        int i34 = -(-(((i32 ^ i33) | (i33 & i32)) * 676));
        int i35 = ((~i34) & i27) | ((~i27) & i34);
        int i36 = (i34 & i27) << 1;
        int i37 = (i35 ^ i36) + ((i36 & i35) << 1);
        int i38 = (i28 | i17) & i28;
        int i39 = ~((i38 & (-57558)) | (i38 ^ (-57558)));
        int i40 = ~(((-57558) ^ i22) | ((-57558) & i22));
        int i41 = i39 & i40;
        int i42 = ((i39 | i40) & (~i41)) | i41;
        int i43 = (i17 ^ 57557) | i29;
        int i44 = (i43 & i22) | ((~i43) & identityHashCode);
        int i45 = i43 & identityHashCode;
        int i46 = (i45 & i44) | (i44 ^ i45);
        int i47 = ~i46;
        int i48 = (i46 | i47) & i47;
        int i49 = i42 & i48;
        int i50 = (i42 | i48) & (~i49);
        Object[] objArr6 = new Object[1];
        d((((i50 & i49) | (i50 ^ i49)) * 676) + i37, "㮘\udb42嘆駴룂徹罣Ḅ㴾\udcf7\uf385銍뉼兛瀫៧㛄햟\uf56f鑙ꬾ䫫", objArr6);
        Class<?> cls = Class.forName((String) objArr6[0]);
        int i51 = (AudioTrack.getMinVolume() > BitmapDescriptorFactory.HUE_RED ? 1 : (AudioTrack.getMinVolume() == BitmapDescriptorFactory.HUE_RED ? 0 : -1));
        int identityHashCode2 = System.identityHashCode(c1917a3);
        int i52 = i51 * 673;
        int i53 = i52 & (-67347421);
        int i54 = ((i52 ^ (-67347421)) | i53) << 1;
        int i55 = -((~i53) & (i52 | (-67347421)));
        int i56 = (i54 & i55) + (i55 | i54);
        int i57 = ~identityHashCode2;
        int i58 = ~i51;
        int i59 = (i51 & i57) | (identityHashCode2 & i58);
        int i60 = i51 & identityHashCode2;
        int i61 = ~((i59 ^ i60) | (i59 & i60));
        int i62 = ((~i61) & 50147) | (i61 & (-50148));
        int i63 = i61 & 50147;
        int i64 = -(-(((i62 ^ i63) | (i62 & i63)) * 672));
        int i65 = ((i56 ^ i64) | (i56 & i64)) << 1;
        int i66 = -((i64 & (~i56)) | ((~i64) & i56));
        int i67 = (i65 ^ i66) + ((i66 & i65) << 1);
        int i68 = i58 ^ i57;
        int i69 = i58 & i57;
        int i70 = ~((i68 & i69) | (i68 ^ i69));
        int i71 = ~((identityHashCode2 & 50147) | (i57 & 50147) | (identityHashCode2 & (-50148)));
        int i72 = (i67 - (~(-(-(((i70 & i71) | (i70 ^ i71)) * (-672)))))) - 1;
        int i73 = (-50148) & i57;
        int i74 = ((-50148) | i57) & (~i73);
        int i75 = ((~((i73 & i74) | (i74 ^ i73))) | (~(((-50148) & i51) | ((-50148) ^ i51)))) * 672;
        int i76 = (i72 ^ i75) + ((i75 & i72) << 1);
        Object[] objArr7 = new Object[1];
        d(i76, "㮜\uf876뱞瀠㐆\ue8f3곏悞⒄\ud963鵋兌ᔴ줓跶", objArr7);
        long longValue = ((Long) cls.getDeclaredMethod((String) objArr7[0], null).invoke(null, null)).longValue();
        Object D88712 = uH18377.D8871(302164976);
        if (D88712 == null) {
            int axisFromString = MotionEvent.axisFromString("") + 52;
            int rgb2 = i12 - Color.rgb(0, 0, 0);
            char red = (char) (24632 - Color.red(0));
            c4 = '\f';
            c10 = '4';
            Object[] objArr8 = new Object[1];
            c(bArr[20], (byte) 0, bArr[12], objArr8);
            D88712 = uH18377.setPivotYN16904(axisFromString, rgb2, red, -843511515, false, (String) objArr8[0], null);
        } else {
            c4 = '\f';
            c10 = '4';
        }
        long j12 = (longValue - ((((Field) D88712).getLong(null) << c10) >>> c10)) >> c4;
        byte[] bArr2 = f27884g;
        if (j11 == j12) {
            int i77 = f27881d;
            int i78 = i77 & 9;
            int i79 = -(-((i77 ^ 9) | i78));
            f27882e = ((i78 ^ i79) + ((i79 & i78) << 1)) % 128;
            Object D88713 = uH18377.D8871(-1242515371);
            if (D88713 == null) {
                int resolveSizeAndState = 51 - View.resolveSizeAndState(0, 0, 0);
                int argb = Color.argb(0, 0, 0, 0) + 1106;
                c12 = 192;
                char offsetBefore = (char) (24632 - TextUtils.getOffsetBefore("", 0));
                c11 = '\t';
                byte b8 = (byte) 0;
                i13 = -1;
                Object[] objArr9 = new Object[1];
                c(b8, (byte) (b8 | 47), (byte) (-bArr[9]), objArr9);
                D88713 = uH18377.setPivotYN16904(resolveSizeAndState, argb, offsetBefore, 1783306880, false, (String) objArr9[0], null);
            } else {
                c11 = '\t';
                c12 = 192;
                i13 = -1;
            }
            Object[] objArr10 = (Object[]) ((Field) D88713).get(null);
            objArr3 = new Object[4];
            objArr3[0] = new int[]{r12};
            objArr3[1] = new int[]{r10};
            objArr3[2] = new int[1];
            int i80 = ((int[]) objArr10[1])[0];
            int i81 = ((int[]) objArr10[0])[0];
            objArr3[i10] = (String[]) objArr10[i10];
            int myPid = Process.myPid();
            int i82 = ~(377726521 | myPid);
            int i83 = (((~(myPid | (-10557992))) | (~((-377726522) | myPid)) | 8454689) * 407) + ((i82 | (~((~myPid) | 10557991)) | 8454689) * 407) + (((-379829824) | i82) * (-814)) + 2133290299;
            int identityHashCode3 = System.identityHashCode(c1917a3);
            int i84 = i83 * (-300);
            int i85 = i84 & (-1331163800);
            int i86 = -(-((i84 ^ (-1331163800)) | i85));
            int i87 = (i85 & i86) + (i86 | i85);
            int i88 = ~i83;
            int i89 = (i83 & (-1232884077)) | (i88 & 1232884076);
            int i90 = i83 & 1232884076;
            int i91 = (i89 ^ i90) | (i89 & i90);
            int i92 = i91 & identityHashCode3;
            int i93 = (~i92) & (i91 | identityHashCode3);
            int i94 = ~identityHashCode3;
            int i95 = (~((i93 ^ i92) | (i93 & i92))) * (-301);
            int i96 = ((i87 | i95) << 1) - (i95 ^ i87);
            int i97 = (-1232884077) & identityHashCode3;
            int i98 = ~(i97 | ((~i97) & ((-1232884077) | identityHashCode3)));
            int i99 = (i94 | identityHashCode3) & i94;
            int i100 = (i83 & (~i99)) | (i99 & i88);
            int i101 = i99 & i83;
            int i102 = ~((i100 & i101) | (i100 ^ i101));
            int i103 = i98 & i102;
            int i104 = (i102 | i98) & (~i103);
            int i105 = (((i104 & i103) | (i104 ^ i103)) * (-301)) + i96;
            int i106 = (i88 | i83) & i88;
            int i107 = ~((identityHashCode3 & i106) | (i106 ^ identityHashCode3));
            int i108 = (-1232884077) ^ i107;
            int i109 = (-1232884077) & i107;
            int i110 = -(-(((i109 & i108) | (i108 ^ i109)) * 301));
            int i111 = i105 & i110;
            int i112 = ((i105 | i110) & (~i111)) + (i111 << 1);
            int i113 = i112 << 13;
            int i114 = (~i113) & i112;
            int i115 = (~i112) & i113;
            int i116 = (i115 & i114) | (i114 ^ i115);
            int i117 = i116 >>> 17;
            int i118 = (~i117) & i116;
            int i119 = (~i116) & i117;
            int i120 = (i119 & i118) | (i118 ^ i119);
            int i121 = i120 << 5;
            ((int[]) objArr3[2])[0] = ((~i120) & i121) | ((~i121) & i120);
            int i122 = f27882e;
            f27881d = (((i122 ^ 98) + ((i122 & 98) << 1)) - 1) % 128;
            function1 = function12;
            c13 = 1;
        } else {
            c11 = '\t';
            c12 = 192;
            i13 = -1;
            int i123 = (TypedValue.complexToFloat(0) > BitmapDescriptorFactory.HUE_RED ? 1 : (TypedValue.complexToFloat(0) == BitmapDescriptorFactory.HUE_RED ? 0 : -1));
            int component9 = H3.component9();
            int i124 = i123 * (-721);
            int i125 = ((i124 & (-5398126)) + (i124 | (-5398126))) - 1;
            int i126 = ~component9;
            int i127 = ~i123;
            int i128 = i127 & 7487;
            int i129 = ((~i127) & (-7488)) | i128;
            int i130 = i127 & (-7488);
            int i131 = ~((i129 ^ i130) | (i129 & i130));
            function1 = function12;
            int i132 = ((~i126) & i131) | ((~i131) & i126);
            int i133 = i126 & i131;
            int i134 = (i132 & i133) | (i132 ^ i133);
            int i135 = i123 & 7487;
            int i136 = ~((i123 ^ 7487) | i135);
            int i137 = ((i134 & i136) | (i134 ^ i136)) * 1444;
            int i138 = i125 & i137;
            int i139 = -(-((i137 ^ i125) | i138));
            int i140 = ((i138 | i139) << 1) - (i139 ^ i138);
            int i141 = (~i135) & (i123 | 7487);
            int i142 = ~((i141 & i135) | (i141 ^ i135));
            int i143 = ~(i123 | component9);
            int i144 = i142 ^ i143;
            int i145 = i142 & i143;
            int i146 = (i145 & i144) | (i144 ^ i145);
            int i147 = component9 ^ 7487;
            int i148 = component9 & 7487;
            int i149 = ~((i148 & i147) | (i147 ^ i148));
            int i150 = i146 ^ i149;
            int i151 = i149 & i146;
            int i152 = ((i151 & i150) | (i150 ^ i151)) * (-1444);
            int i153 = (i140 ^ i152) + ((i152 & i140) << 1);
            int i154 = ~((i127 ^ 7487) | i128);
            int i155 = (-7488) ^ i123;
            int i156 = i123 & (-7488);
            int i157 = ~((i156 & i155) | (i155 ^ i156));
            int i158 = i154 ^ i157;
            int i159 = i157 & i154;
            int i160 = -(~(((i159 & i158) | (i158 ^ i159)) * 722));
            int i161 = ((i153 | i160) << 1) - (i160 ^ i153);
            int i162 = (i161 ^ (-1)) + (i161 << 1);
            Object[] objArr11 = new Object[1];
            d(i162, "㮘⚨ǣ氶佪ꦫ铧\uf76e퉠㲾\u1fff穢敌䞩ꋿ贡\ue87f쪿㗣ိ獁嶺룡鬵虰\ue0ba", objArr11);
            Class<?> cls2 = Class.forName((String) objArr11[0]);
            int i163 = -View.resolveSizeAndState(0, 0, 0);
            int i164 = i163 & 6637;
            int i165 = ((i163 ^ 6637) | i164) << 1;
            int i166 = -((i163 | 6637) & (~i164));
            int i167 = (i165 & i166) + (i166 | i165);
            Object[] objArr12 = new Object[1];
            d(i167, "㮚≡ࡑ癌尨먶ꀃ軃\uf4e1틜㣗⚿ಆ檑养뽳ꕆ茪", objArr12);
            Context context = (Context) cls2.getMethod((String) objArr12[0], null).invoke(null, null);
            if (context != null) {
                int identityHashCode4 = System.identityHashCode(c1917a3);
                int i168 = (-403706017) ^ identityHashCode4;
                int i169 = ~identityHashCode4;
                int i170 = (-403706017) & identityHashCode4;
                int i171 = ~((i170 & i168) | (i168 ^ i170));
                int i172 = 114238743 & i169;
                int i173 = ((114238743 | i169) & (~i172)) | i172;
                int i174 = i173 ^ 483407010;
                int i175 = i173 & 483407010;
                int i176 = ~((i175 & i174) | (i174 ^ i175));
                int i177 = ((i171 & i176) | (i171 ^ i176)) * 497;
                int i178 = 354560832 & i177;
                int i179 = ((i177 | 354560832) & (~i178)) + (i178 << 1);
                int i180 = ~(((-483407011) & i169) | ((-483407011) ^ i169));
                int i181 = i180 & 79700994;
                int i182 = (i180 | 79700994) & (~i181);
                int i183 = (i182 & i181) | (i182 ^ i181);
                int i184 = (i169 & 517944759) | ((-517944760) & identityHashCode4);
                int i185 = identityHashCode4 & 517944759;
                int i186 = ~((i185 & i184) | (i184 ^ i185));
                int i187 = (((i186 & i183) | (i183 ^ i186)) * 497) + i179;
                int component92 = H3.component9();
                int i188 = ~component92;
                int i189 = (1129976922 & i188) | ((-1129976923) & component92);
                int i190 = 1129976922 & component92;
                int i191 = (i190 & i189) | (i189 ^ i190);
                int i192 = ~i191;
                int i193 = (i191 | i192) & i192;
                int i194 = ((i193 & (-944753144)) | ((-944753144) ^ i193)) * 672;
                int i195 = ((2053377186 | i194) << 1) - (i194 ^ 2053377186);
                int i196 = (i188 | component92) & i188;
                int i197 = ~(((-1129976923) & i196) | ((-1129976923) ^ i196));
                int i198 = (i188 & (-944753144)) | (944753143 & component92);
                int i199 = component92 & (-944753144);
                int i200 = ~((i199 & i198) | (i198 ^ i199));
                int i201 = i197 ^ i200;
                int i202 = i200 & i197;
                int i203 = ((i202 & i201) | (i201 ^ i202)) * (-672);
                int i204 = i195 & i203;
                int i205 = ((i195 ^ i203) | i204) << 1;
                int i206 = -((i203 | i195) & (~i204));
                int i207 = (i205 ^ i206) + ((i206 & i205) << 1);
                int i208 = 944753143 & i196;
                int i209 = (944753143 | i196) & (~i208);
                int i210 = ~((i209 & i208) | (i209 ^ i208));
                int i211 = i210 & (-2069880320);
                int i212 = (i210 | (-2069880320)) & (~i211);
                int i213 = ((i212 & i211) | (i212 ^ i211)) * 672;
                if (i187 <= ((((~i213) & i207) | ((~i207) & i213)) - (~((i213 & i207) << 1))) - 1) {
                    throw null;
                }
                if (context instanceof ContextWrapper) {
                    f27881d = (f27882e + 53) % 128;
                    if (((ContextWrapper) context).getBaseContext() == null) {
                        int i214 = f27882e;
                        int i215 = (i214 & (-48)) | ((~i214) & 47);
                        int i216 = (i214 & 47) << 1;
                        f27881d = (((i215 | i216) << 1) - (i216 ^ i215)) % 128;
                        context = null;
                    }
                }
                context = context.getApplicationContext();
                int i217 = f27881d;
                int i218 = i217 & 109;
                f27882e = (i218 + ((i217 ^ 109) | i218)) % 128;
            }
            int deadChar = KeyEvent.getDeadChar(0, 0);
            int component93 = H3.component9();
            int i219 = deadChar * (-661);
            int i220 = (i219 | (-22832923)) << 1;
            int i221 = -(((~i219) & (-22832923)) | (22832922 & i219));
            int i222 = (i220 & i221) + (i221 | i220);
            int i223 = ~component93;
            int i224 = ~deadChar;
            int i225 = (i224 | deadChar) & i224;
            int i226 = ~((i225 & (-34544)) | ((-34544) & (~i225)) | (i225 & 34543));
            int i227 = ((~i226) & i223) | ((~i223) & i226);
            int i228 = i226 & i223;
            int i229 = -(-(((i228 & i227) | (i227 ^ i228)) * 1324));
            int i230 = (i222 | i229) << 1;
            int i231 = -(((~i222) & i229) | ((~i229) & i222));
            int i232 = (i230 ^ i231) + ((i231 & i230) << 1);
            int i233 = ~((deadChar ^ component93) | (deadChar & component93));
            int i234 = (i223 & 34543) | (component93 & (-34544));
            int i235 = component93 & 34543;
            int i236 = ~((i235 & i234) | (i234 ^ i235));
            int i237 = i233 & i236;
            int i238 = (i236 | i233) & (~i237);
            int i239 = -(-(((i238 & i237) | (i238 ^ i237)) * (-1324)));
            int i240 = (i232 ^ i239) + ((i239 & i232) << 1);
            int i241 = i224 & (-34544);
            int i242 = ((~i224) & 34543) | i241 | (i224 & 34543);
            int i243 = ~i242;
            int i244 = (i242 | i243) & i243;
            int i245 = i241 | (deadChar & 34543);
            int i246 = (-34544) & deadChar;
            int i247 = ~((i246 & i245) | (i245 ^ i246));
            int i248 = i244 ^ i247;
            int i249 = i247 & i244;
            int i250 = ((i249 & i248) | (i248 ^ i249)) * 662;
            int i251 = i240 ^ i250;
            int i252 = ((i250 & i240) | i251) << 1;
            int i253 = -i251;
            int i254 = ((i252 | i253) << 1) - (i252 ^ i253);
            Object[] objArr13 = new Object[1];
            d(i254, "㮓뵷㙑꽕\u206b餾ሂ謞೦薰综\uf7c5梾\ue1ae媎펕", objArr13);
            Class<?> cls3 = Class.forName((String) objArr13[0]);
            int keyCodeFromString = KeyEvent.keyCodeFromString("");
            int i255 = ((((~keyCodeFromString) & 769) | (keyCodeFromString & (-770))) - (~(-(-((keyCodeFromString & 769) << 1))))) - 1;
            Object[] objArr14 = new Object[1];
            d(i255, "㮐㢜㶞㊔㞉㒕⦋⺇⎹ₑ▀\u1a9aᾶᲛᆓᚓ", objArr14);
            int intValue = ((Integer) cls3.getMethod((String) objArr14[0], Object.class).invoke(null, c1917a3)).intValue();
            try {
                Object[] objArr15 = new Object[4];
                objArr15[i10] = 1232884076;
                objArr15[2] = 0;
                objArr15[1] = Integer.valueOf(intValue);
                objArr15[0] = context;
                Object D88714 = uH18377.D8871(1221386136);
                if (D88714 == null) {
                    int keyCodeFromString2 = KeyEvent.keyCodeFromString("") + 52;
                    int windowTouchSlop = (ViewConfiguration.getWindowTouchSlop() >> 8) + 640;
                    char capsMode = (char) (TextUtils.getCapsMode("", 0, 0) + 43559);
                    Object[] objArr16 = new Object[1];
                    e(bArr2[656], bArr2[192], (short) 709, objArr16);
                    String str = (String) objArr16[0];
                    Class cls4 = Integer.TYPE;
                    D88714 = uH18377.setPivotYN16904(keyCodeFromString2, windowTouchSlop, capsMode, -1753776819, false, str, new Class[]{Context.class, cls4, cls4, cls4});
                }
                Object[] objArr17 = (Object[]) ((Method) D88714).invoke(null, objArr15);
                Object D88715 = uH18377.D8871(-1242515371);
                if (D88715 == null) {
                    int size = 51 - View.MeasureSpec.getSize(0);
                    int jumpTapTimeout = 1106 - (ViewConfiguration.getJumpTapTimeout() >> 16);
                    char packedPositionType = (char) (ExpandableListView.getPackedPositionType(0L) + 24632);
                    byte b10 = (byte) 0;
                    Object[] objArr18 = new Object[1];
                    c(b10, (byte) (b10 | 47), (byte) (-bArr[9]), objArr18);
                    D88715 = uH18377.setPivotYN16904(size, jumpTapTimeout, packedPositionType, 1783306880, false, (String) objArr18[0], null);
                }
                ((Field) D88715).set(null, objArr17);
                try {
                    Object[] objArr19 = new Object[1];
                    d(57556 - (~(-(AudioTrack.getMinVolume() > BitmapDescriptorFactory.HUE_RED ? 1 : (AudioTrack.getMinVolume() == BitmapDescriptorFactory.HUE_RED ? 0 : -1)))), "㮘\udb42嘆駴룂徹罣Ḅ㴾\udcf7\uf385銍뉼兛瀫៧㛄햟\uf56f鑙ꬾ䫫", objArr19);
                    Class<?> cls5 = Class.forName((String) objArr19[0]);
                    int i256 = -(-ExpandableListView.getPackedPositionChild(0L));
                    int i257 = i256 & 50148;
                    int i258 = -(-((i256 ^ 50148) | i257));
                    int i259 = (i257 ^ i258) + ((i258 & i257) << 1);
                    Object[] objArr20 = new Object[1];
                    d(i259, "㮜\uf876뱞瀠㐆\ue8f3곏悞⒄\ud963鵋兌ᔴ줓跶", objArr20);
                    long longValue2 = ((Long) cls5.getDeclaredMethod((String) objArr20[0], null).invoke(null, null)).longValue();
                    Long valueOf = Long.valueOf(longValue2);
                    Object D88716 = uH18377.D8871(302164976);
                    if (D88716 == null) {
                        int lastIndexOf = 50 - TextUtils.lastIndexOf("", '0', 0, 0);
                        int maxKeyCode = 1106 - (KeyEvent.getMaxKeyCode() >> 16);
                        char absoluteGravity2 = (char) (24632 - Gravity.getAbsoluteGravity(0, 0));
                        objArr2 = objArr17;
                        Object[] objArr21 = new Object[1];
                        c(bArr[20], (byte) 0, bArr[c4], objArr21);
                        D88716 = uH18377.setPivotYN16904(lastIndexOf, maxKeyCode, absoluteGravity2, -843511515, false, (String) objArr21[0], null);
                    } else {
                        objArr2 = objArr17;
                    }
                    ((Field) D88716).set(null, valueOf);
                    Long valueOf2 = Long.valueOf(longValue2 >> c4);
                    Object D88717 = uH18377.D8871(i11);
                    if (D88717 == null) {
                        int scrollBarFadeDuration = (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 51;
                        int jumpTapTimeout2 = (ViewConfiguration.getJumpTapTimeout() >> 16) + 1106;
                        char jumpTapTimeout3 = (char) ((ViewConfiguration.getJumpTapTimeout() >> 16) + 24632);
                        byte b11 = (byte) (-bArr[47]);
                        Object[] objArr22 = new Object[1];
                        c(b11, (byte) (b11 | 26), bArr[c2], objArr22);
                        D88717 = uH18377.setPivotYN16904(scrollBarFadeDuration, jumpTapTimeout2, jumpTapTimeout3, 499333921, false, (String) objArr22[0], null);
                    }
                    ((Field) D88717).set(null, valueOf2);
                    int i260 = f27881d;
                    int i261 = i260 & 39;
                    c13 = 1;
                    f27882e = (((i260 | 39) & (~i261)) + (i261 << 1)) % 128;
                    objArr3 = objArr2;
                } catch (Exception unused) {
                    throw new RuntimeException();
                }
            } catch (Throwable th2) {
                Throwable cause = th2.getCause();
                if (cause == null) {
                    throw th2;
                }
                throw cause;
            }
        }
        Object obj = objArr3[0];
        int i262 = ((int[]) obj)[0];
        Object obj2 = objArr3[c13];
        if (((int[]) obj2)[0] == i262) {
            int i263 = f27882e;
            int i264 = i263 & 35;
            int i265 = -(-((i263 ^ 35) | i264));
            f27881d = (((i264 | i265) << 1) - (i265 ^ i264)) % 128;
            int i266 = ((int[]) objArr3[2])[0];
            int i267 = ((int[]) obj2)[0];
            Object[] objArr23 = {new int[]{((int[]) obj)[0]}, new int[]{i267}, new int[1], (String[]) objArr3[i10]};
            int myTid = Process.myTid();
            int i268 = (~(690118396 | myTid)) | 369402114;
            int i269 = ~myTid;
            int i270 = ((~(i269 | 1057286926)) * 886) + (((~(i269 | (-690118397))) | 1057286926) * (-1772)) + (((i268 | (~((-2233585) | i269))) * 886) - 1461563241);
            int identityHashCode5 = System.identityHashCode(c1917a3);
            int i271 = i270 * (-445);
            int i272 = (i271 << 1) - i271;
            int i273 = ~i270;
            int i274 = ~i273;
            int i275 = (i274 ^ i273) | (i274 & i273);
            c14 = '\r';
            int i276 = ~i275;
            int i277 = i273 & (i273 | i270);
            int i278 = ~identityHashCode5;
            int i279 = i277 & i278;
            int i280 = ~(i279 | ((~i279) & (i277 | i278)));
            int i281 = i276 & i280;
            int i282 = (~i281) & (i276 | i280);
            int i283 = ((i282 ^ i281) | (i282 & i281)) * 446;
            int i284 = i272 ^ i283;
            int i285 = (((i283 & i272) | i284) << 1) - i284;
            int i286 = ~((i273 ^ i270) | (i270 & i273));
            int i287 = (i273 & i278) | (identityHashCode5 & i274);
            int i288 = i273 & identityHashCode5;
            int i289 = ~((i287 & i288) | (i287 ^ i288));
            int i290 = ((~i289) & i286) | ((~i286) & i289);
            int i291 = i286 & i289;
            int i292 = -(-(((i291 & i290) | (i290 ^ i291)) * 446));
            int i293 = i285 & i292;
            int i294 = (i285 ^ i292) | i293;
            int i295 = (i293 ^ i294) + ((i294 & i293) << 1);
            int i296 = -(~(((i276 | i275) & i276) * 446));
            int i297 = (((i295 ^ i296) + ((i296 & i295) << 1)) - 1) + i266;
            int i298 = (i297 << 13) ^ i297;
            int i299 = i298 >>> 17;
            int i300 = ((~i298) & i299) | ((~i299) & i298);
            int i301 = i300 << 5;
            int i302 = i300 & i301;
            ((int[]) objArr23[2])[0] = ((i300 ^ i301) | i302) & (~i302);
            int i303 = f27882e;
            int i304 = i303 ^ 83;
            f27881d = AbstractC1704b.d(((i303 & 83) | i304) << 1, ~(-i304), 1, 128);
        } else {
            c14 = '\r';
            ArrayList arrayList = new ArrayList();
            String[] strArr = (String[]) objArr3[i10];
            if (strArr != null) {
                int i305 = f27881d;
                int i306 = i305 & 99;
                int d7 = AbstractC1704b.d(i306, ~(-(-((i305 ^ 99) | i306))), 1, 128);
                f27882e = d7;
                f27881d = ((-2) - (((d7 ^ 16) + ((d7 & 16) << 1)) ^ (-1))) % 128;
                int i307 = 0;
                while (i307 < strArr.length) {
                    int i308 = f27881d;
                    f27882e = ((i308 ^ 45) + ((i308 & 45) << 1)) % 128;
                    arrayList.add(strArr[i307]);
                    i307 = (((i307 | 2) << 1) - (i307 ^ 2)) - 1;
                    int i309 = f27882e;
                    int i310 = i309 & 77;
                    f27881d = AbstractC1704b.d((i309 | 77) & (~i310), ~(i310 << 1), 1, 128);
                    arrayList = arrayList;
                }
            }
            long j13 = (((~(i262 & r9)) & (i262 | r9)) & 4294967295L) ^ (-5969366734501576704L);
            int i311 = f27882e;
            int i312 = (i311 & (-4)) | (i10 & (~i311));
            int i313 = (i311 & 3) << 1;
            int i314 = ((i312 ^ i313) + ((i313 & i312) << 1)) % 128;
            f27881d = i314;
            f27882e = (((i314 & (-14)) | (13 & (~i314))) + ((i314 & 13) << 1)) % 128;
            try {
                Object[] objArr24 = {Long.valueOf(j13), -1389851491L};
                Object[] objArr25 = new Object[1];
                e((byte) (bArr2[435] - 1), bArr2[c12], (short) 334, objArr25);
                Class<?> cls6 = Class.forName((String) objArr25[0]);
                Object[] objArr26 = new Object[1];
                e((byte) (-bArr2[46]), (byte) (-bArr2[491]), (short) 116, objArr26);
                String str2 = (String) objArr26[0];
                Class cls7 = Long.TYPE;
                cls6.getMethod(str2, cls7, cls7).invoke(null, objArr24);
                int i315 = ((int[]) objArr3[2])[0];
                int i316 = ((int[]) objArr3[1])[0];
                Object[] objArr27 = {new int[]{((int[]) objArr3[0])[0]}, new int[]{i316}, new int[1], (String[]) objArr3[i10]};
                int b12 = AbstractC1704b.b();
                int i317 = ~b12;
                int i318 = (((~((-878196541) | i317)) | 537400340 | (~(511028010 | i317)) | (~((-170231811) | b12))) * (-84)) + 1144553893;
                int i319 = (~(b12 | 511028010)) | 878196540;
                int i320 = ~(i317 | (-511028011));
                int i321 = ((i320 | 170231810) * 84) + ((i319 | i320) * (-84)) + i318;
                int i322 = i321 << 1;
                int i323 = -i321;
                int i324 = (i322 & i323) + (i322 | i323);
                int component94 = H3.component9();
                int i325 = (-2) - (((i324 * 677) - (~(i315 * (-675)))) ^ (-1));
                int i326 = ~component94;
                int i327 = i324 & i326;
                int i328 = ~i324;
                int i329 = (component94 & i328) | i327 | (i324 & component94);
                int i330 = ~i315;
                int i331 = i330 & (i330 | i315);
                int i332 = (i331 & (~i329)) | ((~i331) & i329);
                int i333 = i329 & i331;
                int i334 = ((i332 & i333) | (i332 ^ i333)) * (-676);
                int i335 = (i325 & i334) + (i334 | i325);
                int i336 = i331 & i324;
                int i337 = (~i336) & (i331 | i324);
                int i338 = ~((i336 & i337) | (i337 ^ i336));
                int i339 = (i326 ^ i324) | i327;
                int i340 = ~i339;
                int i341 = (i339 | i340) & i340;
                int i342 = -(-(((i338 & i341) | ((~i341) & i338) | ((~i338) & i341)) * 676));
                int i343 = (((i335 ^ i342) | (i335 & i342)) << 1) - ((i342 & (~i335)) | ((~i342) & i335));
                int i344 = (i328 | i324) & i328;
                int i345 = i344 ^ i331;
                int i346 = i344 & i331;
                int i347 = ~((i346 & i345) | (i345 ^ i346));
                int i348 = i330 | i326;
                int i349 = ~i348;
                int i350 = (i348 | i349) & i349;
                int i351 = i347 & i350;
                int i352 = (i347 | i350) & (~i351);
                int i353 = (i352 & i351) | (i352 ^ i351);
                int i354 = i324 | i315;
                int i355 = i354 & component94;
                int i356 = (i354 | component94) & (~i355);
                int i357 = ~((i356 & i355) | (i356 ^ i355));
                int i358 = ((i353 & i357) | (i353 ^ i357)) * 676;
                int i359 = ((i343 ^ i358) | (i343 & i358)) << 1;
                int i360 = -((i358 & (~i343)) | ((~i358) & i343));
                int i361 = (i359 & i360) + (i360 | i359);
                int i362 = i361 << 13;
                int i363 = i361 & i362;
                int i364 = ((i362 ^ i361) | i363) & (~i363);
                int i365 = i364 >>> 17;
                int i366 = (~i365) & i364;
                int i367 = (~i364) & i365;
                int i368 = (i367 & i366) | (i366 ^ i367);
                int i369 = i368 << 5;
                int i370 = i368 & i369;
                ((int[]) objArr27[2])[0] = ((i368 ^ i369) | i370) & (~i370);
                System.identityHashCode(c1917a3);
                H3.component9();
            } catch (Throwable th3) {
                Throwable cause2 = th3.getCause();
                if (cause2 == null) {
                    throw th3;
                }
                throw cause2;
            }
        }
        Object D88718 = uH18377.D8871(-620579543);
        if (D88718 == null) {
            int i371 = (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 51;
            int myPid2 = (Process.myPid() >> 22) + 1622;
            char myTid2 = (char) (Process.myTid() >> 22);
            byte b13 = (byte) (-bArr[47]);
            Object[] objArr28 = new Object[1];
            c(b13, (byte) (b13 | 26), (byte) i13, objArr28);
            i14 = 0;
            D88718 = uH18377.setPivotYN16904(i371, myPid2, myTid2, 79239164, false, (String) objArr28[0], null);
        } else {
            i14 = 0;
        }
        long j14 = ((Field) D88718).getLong(null);
        int i372 = -KeyEvent.normalizeMetaState(i14);
        int i373 = i372 & 57557;
        int i374 = (i373 - (~((i372 ^ 57557) | i373))) - 1;
        Object[] objArr29 = new Object[1];
        d(i374, "㮘\udb42嘆駴룂徹罣Ḅ㴾\udcf7\uf385銍뉼兛瀫៧㛄햟\uf56f鑙ꬾ䫫", objArr29);
        Class<?> cls8 = Class.forName((String) objArr29[i14]);
        int i375 = -Color.rgb(i14, i14, i14);
        int component95 = H3.component9();
        int i376 = i375 * (-55);
        int i377 = ((-919988796) & i376) | ((~i376) & 919988795);
        int i378 = -(-((i376 & 919988795) << 1));
        int i379 = ((i377 | i378) << 1) - (i378 ^ i377);
        int i380 = ~((i375 ^ component95) | (i375 & component95));
        int i381 = i380 ^ (-16727069);
        int i382 = i380 & (-16727069);
        int i383 = ((i381 ^ i382) | (i382 & i381)) * 56;
        int i384 = (((~i379) & i383) | ((~i383) & i379)) + ((i383 & i379) << 1);
        int i385 = i375 & (-16727069);
        int i386 = (~i385) & (i375 | (-16727069));
        int i387 = (i385 & i386) | (i386 ^ i385);
        int i388 = ~i387;
        int i389 = -(-(((i387 | i388) & i388) * (-56)));
        int i390 = i384 & i389;
        int i391 = (i389 | i384) & (~i390);
        int i392 = i390 << 1;
        int i393 = (i391 & i392) + (i391 | i392);
        int i394 = ~component95;
        int i395 = ~((i394 & (-16727069)) | (i394 ^ (-16727069)));
        int i396 = i375 ^ i395;
        int i397 = i375 & i395;
        Object[] objArr30 = new Object[1];
        d((((i397 & i396) | (i396 ^ i397)) * 56) + i393, "㮜\uf876뱞瀠㐆\ue8f3곏悞⒄\ud963鵋兌ᔴ줓跶", objArr30);
        long longValue3 = ((Long) cls8.getDeclaredMethod((String) objArr30[0], null).invoke(null, null)).longValue();
        Object D88719 = uH18377.D8871(-3501628);
        if (D88719 == null) {
            int i398 = (AudioTrack.getMinVolume() > BitmapDescriptorFactory.HUE_RED ? 1 : (AudioTrack.getMinVolume() == BitmapDescriptorFactory.HUE_RED ? 0 : -1)) + 52;
            int indexOf2 = TextUtils.indexOf((CharSequence) "", '0') + 1623;
            char indexOf3 = (char) TextUtils.indexOf("", "", 0);
            byte b14 = (byte) 0;
            j10 = longValue3;
            Object[] objArr31 = new Object[1];
            c(b14, (byte) (b14 | 47), (byte) (-bArr[c11]), objArr31);
            D88719 = uH18377.setPivotYN16904(i398, indexOf2, indexOf3, 544289553, false, (String) objArr31[0], null);
        } else {
            j10 = longValue3;
        }
        if (j14 == ((j10 - ((((Field) D88719).getLong(null) << c10) >>> c10)) >> c4)) {
            f27882e = (f27881d + 111) % 128;
            Object D887110 = uH18377.D8871(-881784774);
            if (D887110 == null) {
                int i399 = 53 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1));
                int green = Color.green(0) + 1622;
                char keyRepeatTimeout = (char) (ViewConfiguration.getKeyRepeatTimeout() >> 16);
                Object[] objArr32 = new Object[1];
                c((byte) (-bArr[c14]), (byte) (bArr[1] - 1), (byte) (-bArr[19]), objArr32);
                D887110 = uH18377.setPivotYN16904(i399, green, keyRepeatTimeout, 348826351, false, (String) objArr32[0], null);
            }
            Object[] objArr33 = (Object[]) ((Field) D887110).get(null);
            objArr4 = new Object[4];
            objArr4[0] = new int[1];
            objArr4[1] = new int[]{r8};
            objArr4[2] = new int[]{r6};
            int i400 = ((int[]) objArr33[2])[0];
            int i401 = ((int[]) objArr33[1])[0];
            objArr4[i10] = (String[]) objArr33[i10];
            int maxMemory = (int) Runtime.getRuntime().maxMemory();
            int i402 = (~(114594267 | maxMemory)) | 553780224;
            int i403 = ~maxMemory;
            int i404 = ((~(i403 | 625116171)) * 886) + (((~(i403 | (-114594268))) | 625116171) * (-1772)) + (((i402 | (~((-43258321) | i403))) * 886) - 1433879109);
            int identityHashCode6 = System.identityHashCode(c1917a3);
            int i405 = i404 * 989;
            int i406 = i405 << 1;
            int i407 = -i405;
            int i408 = (i406 ^ i407) + ((i407 & i406) << 1);
            int i409 = ~i404;
            int i410 = ~((i409 ^ i404) | (i409 & i404));
            int i411 = identityHashCode6 & i410;
            int i412 = -(~(-(-((((i410 | identityHashCode6) & (~i411)) | i411) * 988))));
            int i413 = ((i408 & i412) + (i412 | i408)) - 1;
            int i414 = ~((i409 | i404) & i409);
            int i415 = ~identityHashCode6;
            int i416 = i415 & (i415 | identityHashCode6);
            int i417 = ~i416;
            int i418 = i417 & (i417 | i416);
            int i419 = ((i414 & i418) | (i414 ^ i418)) * (-1976);
            int i420 = ((i413 ^ i419) - (~((i419 & i413) << 1))) - 1;
            int i421 = ~(((-1) ^ i404) | i404);
            int i422 = i409 & identityHashCode6;
            int i423 = ~(((identityHashCode6 | i409) & (~i422)) | i422);
            int i424 = i421 & i423;
            int i425 = ((i423 | i421) & (~i424)) | i424;
            int i426 = i416 & i404;
            int i427 = ((i404 | i416) & (~i426)) | i426;
            int i428 = ~i427;
            int i429 = (i427 | i428) & i428;
            int i430 = i425 & i429;
            int i431 = -(-((((i425 | i429) & (~i430)) | i430) * 988));
            int i432 = i420 & i431;
            int i433 = (i431 ^ i420) | i432;
            int i434 = ((i432 | i433) << 1) - (i433 ^ i432);
            int component96 = H3.component9();
            int i435 = i434 * 483;
            int i436 = i435 & 1175957676;
            int i437 = (i435 | 1175957676) & (~i436);
            int i438 = i436 << 1;
            int i439 = ((i437 | i438) << 1) - (i437 ^ i438);
            int i440 = ~i434;
            int i441 = 1406935430 & i440;
            int i442 = ((~i440) & (-1406935431)) | i441;
            int i443 = i440 & (-1406935431);
            int i444 = ~((i442 & i443) | (i442 ^ i443));
            int i445 = ~component96;
            int i446 = i440 ^ i445;
            int i447 = i440 & i445;
            int i448 = ~((i446 & i447) | (i446 ^ i447));
            int i449 = ((i444 & i448) | (i444 ^ i448)) * (-241);
            int i450 = (i439 ^ i449) + ((i439 & i449) << 1);
            int i451 = (-1406935431) & i434;
            int i452 = -(-((i441 | i451 | (i434 & 1406935430)) * (-482)));
            int i453 = (i450 ^ i452) + ((i452 & i450) << 1);
            int i454 = i434 ^ (-1406935431);
            int i455 = (i454 & i451) | (i454 ^ i451);
            int i456 = ~i455;
            int i457 = (i455 | i456) & i456;
            int i458 = (component96 | i445) & i445;
            int i459 = i440 & i458;
            int i460 = (i458 | i440) & (~i459);
            int i461 = (i460 & i459) | (i460 ^ i459);
            int i462 = i461 & 1406935430;
            int i463 = ~(((i461 | 1406935430) & (~i462)) | i462);
            int i464 = i457 ^ i463;
            int i465 = i463 & i457;
            int i466 = -(-(((i465 & i464) | (i464 ^ i465)) * 241));
            int i467 = ((((~i466) & i453) | ((~i453) & i466)) - (~(-(-((i466 & i453) << 1))))) - 1;
            int i468 = i467 << 13;
            int i469 = (i468 & (~i467)) | ((~i468) & i467);
            int i470 = i469 ^ (i469 >>> 17);
            int i471 = i470 << 5;
            ((int[]) objArr4[0])[0] = ((~i470) & i471) | ((~i471) & i470);
            int i472 = f27881d;
            int i473 = i472 & 107;
            f27882e = ((((i472 ^ 107) | i473) << 1) - ((i472 | 107) & (~i473))) % 128;
            i16 = 1;
        } else {
            Object[] objArr34 = new Object[1];
            d(34542 - (~(-ExpandableListView.getPackedPositionGroup(0L))), "㮓뵷㙑꽕\u206b餾ሂ謞೦薰综\uf7c5梾\ue1ae媎펕", objArr34);
            Class<?> cls9 = Class.forName((String) objArr34[0]);
            int indexOf4 = TextUtils.indexOf((CharSequence) "", '0');
            int component97 = H3.component9();
            int i474 = indexOf4 * (-518);
            int i475 = ((((i474 ^ (-398860)) | (i474 & (-398860))) << 1) - (~(-(((~i474) & (-398860)) | (398859 & i474))))) - 1;
            int i476 = ~indexOf4;
            int i477 = ~component97;
            int i478 = i476 ^ i477;
            int i479 = i476 & i477;
            int i480 = (i479 & i478) | (i478 ^ i479);
            int i481 = ~i480;
            int i482 = ((~i481) & 770) | (i481 & (-771));
            int i483 = i481 & 770;
            int i484 = -(-((i482 | i483) * 519));
            int i485 = (i475 ^ i484) + ((i475 & i484) << 1);
            int i486 = i483 | (i480 & (-771));
            int i487 = i480 & 770;
            int i488 = ~((i487 & i486) | (i486 ^ i487));
            int i489 = indexOf4 & 770;
            int i490 = (~i489) & (indexOf4 | 770);
            int i491 = (i489 & i490) | (i490 ^ i489);
            int i492 = i491 ^ component97;
            int i493 = i491 & component97;
            int i494 = (i493 & i492) | (i492 ^ i493);
            int i495 = ~i494;
            int i496 = (i494 | i495) & i495;
            int i497 = -(-(((i488 & i496) | ((~i496) & i488) | ((~i488) & i496)) * (-519)));
            int i498 = i485 & i497;
            int i499 = (i498 - (~((i497 ^ i485) | i498))) - 1;
            int i500 = ~((component97 & 770) | (component97 ^ 770));
            int i501 = indexOf4 ^ i500;
            int i502 = indexOf4 & i500;
            int i503 = -(-(((i502 & i501) | (i501 ^ i502)) * 519));
            int i504 = i499 & i503;
            int i505 = (i504 - (~(-(-((i503 ^ i499) | i504))))) - 1;
            Object[] objArr35 = new Object[1];
            d(i505, "㮐㢜㶞㊔㞉㒕⦋⺇⎹ₑ▀\u1a9aᾶᲛᆓᚓ", objArr35);
            int intValue2 = ((Integer) cls9.getMethod((String) objArr35[0], Object.class).invoke(null, c1917a3)).intValue();
            Object[] objArr36 = {1170334536};
            Object D887111 = uH18377.D8871(187486525);
            if (D887111 == null) {
                D887111 = uH18377.setPivotYN16904(View.resolveSize(0, 0) + 51, 1570 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)), (char) (TextUtils.lastIndexOf("", '0', 0, 0) + 27580), -728271896, false, null, new Class[]{Integer.TYPE});
            }
            Object[] h6 = B0.h(intValue2, ((Constructor) D887111).newInstance(objArr36));
            Object D887112 = uH18377.D8871(-881784774);
            if (D887112 == null) {
                int jumpTapTimeout4 = (ViewConfiguration.getJumpTapTimeout() >> 16) + 52;
                int green2 = Color.green(0) + 1622;
                char c15 = (char) ((-1) - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)));
                Object[] objArr37 = new Object[1];
                c((byte) (-bArr[c14]), (byte) (bArr[1] - 1), (byte) (-bArr[19]), objArr37);
                i15 = 0;
                D887112 = uH18377.setPivotYN16904(jumpTapTimeout4, green2, c15, 348826351, false, (String) objArr37[0], null);
            } else {
                i15 = 0;
            }
            ((Field) D887112).set(null, h6);
            try {
                int i506 = -(~(-TextUtils.indexOf((CharSequence) "", '0', i15, i15)));
                int i507 = (i506 & 57556) + (i506 | 57556);
                Object[] objArr38 = new Object[1];
                d((i507 ^ (-1)) + (i507 << 1), "㮘\udb42嘆駴룂徹罣Ḅ㴾\udcf7\uf385銍뉼兛瀫៧㛄햟\uf56f鑙ꬾ䫫", objArr38);
                Class<?> cls10 = Class.forName((String) objArr38[0]);
                int i508 = -(-Gravity.getAbsoluteGravity(0, 0));
                int i509 = (i508 | 50147) << 1;
                int i510 = -(i508 ^ 50147);
                int i511 = (i509 ^ i510) + ((i510 & i509) << 1);
                Object[] objArr39 = new Object[1];
                d(i511, "㮜\uf876뱞瀠㐆\ue8f3곏悞⒄\ud963鵋兌ᔴ줓跶", objArr39);
                long longValue4 = ((Long) cls10.getDeclaredMethod((String) objArr39[0], null).invoke(null, null)).longValue();
                Long valueOf3 = Long.valueOf(longValue4);
                Object D887113 = uH18377.D8871(-3501628);
                if (D887113 == null) {
                    int i512 = 53 - (ViewConfiguration.getScrollFriction() > BitmapDescriptorFactory.HUE_RED ? 1 : (ViewConfiguration.getScrollFriction() == BitmapDescriptorFactory.HUE_RED ? 0 : -1));
                    int indexOf5 = 1622 - TextUtils.indexOf("", "", 0, 0);
                    char lastIndexOf2 = (char) ((-1) - TextUtils.lastIndexOf("", '0'));
                    byte b15 = (byte) 0;
                    Object[] objArr40 = new Object[1];
                    c(b15, (byte) (b15 | 47), (byte) (-bArr[c11]), objArr40);
                    D887113 = uH18377.setPivotYN16904(i512, indexOf5, lastIndexOf2, 544289553, false, (String) objArr40[0], null);
                }
                ((Field) D887113).set(null, valueOf3);
                Long valueOf4 = Long.valueOf(longValue4 >> c4);
                Object D887114 = uH18377.D8871(-620579543);
                if (D887114 == null) {
                    int i513 = 52 - (AudioTrack.getMinVolume() > BitmapDescriptorFactory.HUE_RED ? 1 : (AudioTrack.getMinVolume() == BitmapDescriptorFactory.HUE_RED ? 0 : -1));
                    int i514 = (AudioTrack.getMaxVolume() > BitmapDescriptorFactory.HUE_RED ? 1 : (AudioTrack.getMaxVolume() == BitmapDescriptorFactory.HUE_RED ? 0 : -1)) + 1621;
                    char lastIndexOf3 = (char) (TextUtils.lastIndexOf("", '0') + 1);
                    byte b16 = (byte) (-bArr[47]);
                    Object[] objArr41 = new Object[1];
                    c(b16, (byte) (b16 | 26), (byte) (-1), objArr41);
                    D887114 = uH18377.setPivotYN16904(i513, i514, lastIndexOf3, 79239164, false, (String) objArr41[0], null);
                }
                ((Field) D887114).set(null, valueOf4);
                int i515 = f27881d;
                int i516 = i515 & 39;
                i16 = 1;
                f27882e = AbstractC1704b.d(i516, ~((i515 ^ 39) | i516), 1, 128);
                objArr4 = h6;
            } catch (Exception unused2) {
                throw new RuntimeException();
            }
        }
        Object obj3 = objArr4[i16];
        int i517 = ((int[]) obj3)[0];
        Object obj4 = objArr4[2];
        if (((int[]) obj4)[0] == i517) {
            int i518 = f27882e;
            f27881d = (((i518 | 33) << i16) - (i518 ^ 33)) % 128;
            int[] iArr = new int[i16];
            int[] iArr2 = new int[i16];
            int i519 = ((int[]) objArr4[0])[0];
            int i520 = ((int[]) obj4)[0];
            int i521 = ((int[]) obj3)[0];
            String[] strArr2 = (String[]) objArr4[i10];
            iArr2[0] = i520;
            iArr[0] = i521;
            Object[] objArr42 = {new int[i16], iArr, iArr2, strArr2};
            int myPid3 = Process.myPid();
            int i522 = (((~(myPid3 | 1014558600)) | (~((~myPid3) | (-504036697)))) * 627) + (((~(504036696 | myPid3)) | 1014558600) * (-627)) + ((((-470347017) | myPid3) * (-627)) - 1514792116);
            int identityHashCode7 = System.identityHashCode(c1917a3);
            int i523 = i522 * (-958);
            int i524 = i519 * (-958);
            int i525 = (i523 ^ i524) + ((i523 & i524) << 1);
            int i526 = ~i519;
            int i527 = (i526 | i519) & i526;
            int i528 = ~identityHashCode7;
            int i529 = i527 & i528;
            int i530 = (i527 | i528) & (~i529);
            int i531 = ~((i530 & i529) | (i530 ^ i529));
            int i532 = ~i522;
            int i533 = (i532 | i522) & i532;
            int i534 = i533 & i528;
            int i535 = ((~i533) & identityHashCode7) | i534;
            int i536 = i533 & identityHashCode7;
            int i537 = ~((i535 & i536) | (i535 ^ i536));
            int i538 = (i531 & i537) | (i531 ^ i537);
            int i539 = i528 & i522;
            int i540 = (i528 & i532) | ((~i528) & i522) | i539;
            int i541 = ~i540;
            int i542 = (i540 | i541) & i541;
            int i543 = ((~i538) & i542) | ((~i542) & i538);
            int i544 = i538 & i542;
            int i545 = ((i543 & i544) | (i543 ^ i544)) * 959;
            int i546 = (i525 & i545) + (i545 | i525);
            int i547 = (i522 & i526) | (i519 & i532);
            int i548 = i522 & i519;
            int i549 = (i547 & i548) | (i547 ^ i548);
            int i550 = ~i549;
            int i551 = ((i549 | i550) & i550) * (-959);
            int i552 = i546 & i551;
            int i553 = ((i551 | i546) & (~i552)) + (i552 << 1);
            int i554 = ~(((~i534) & (i533 | i528)) | i534);
            int i555 = ~((i526 & identityHashCode7) | (i526 & i528) | ((~i526) & identityHashCode7));
            int i556 = ((~i555) & i554) | ((~i554) & i555);
            int i557 = i555 & i554;
            int i558 = (i557 & i556) | (i556 ^ i557);
            int i559 = (identityHashCode7 & i532) | i539;
            int i560 = i522 & identityHashCode7;
            int i561 = (i560 & i559) | (i559 ^ i560);
            int i562 = ~i561;
            int i563 = (i561 | i562) & i562;
            int i564 = (((i563 & i558) | (i558 ^ i563)) * 959) + i553;
            int i565 = i564 << 13;
            int i566 = (~i565) & i564;
            int i567 = i565 & (~i564);
            int i568 = (i567 & i566) | (i566 ^ i567);
            int i569 = i568 ^ (i568 >>> 17);
            int i570 = i569 << 5;
            int i571 = i569 & i570;
            ((int[]) objArr42[0])[0] = ((i569 ^ i570) | i571) & (~i571);
            H3.component9();
            H3.component9();
        } else {
            ArrayList arrayList2 = new ArrayList();
            String[] strArr3 = (String[]) objArr4[i10];
            if (strArr3 != null) {
                int i572 = f27882e;
                int i573 = i572 & 63;
                int i574 = (i572 ^ 63) | i573;
                int i575 = ((i573 ^ i574) + ((i574 & i573) << 1)) % 128;
                f27881d = i575;
                f27882e = AbstractC1704b.d(((i575 ^ 17) | (i575 & 17)) << 1, ~(-((i575 & (-18)) | ((~i575) & 17))), 1, 128);
                int i576 = 0;
                while (i576 < strArr3.length) {
                    int i577 = f27882e;
                    int i578 = i577 & 13;
                    int i579 = (i577 ^ 13) | i578;
                    f27881d = ((i578 & i579) + (i579 | i578)) % 128;
                    arrayList2.add(strArr3[i576]);
                    int i580 = i576 & (-48);
                    int i581 = (i580 - (~(-(-((i576 ^ (-48)) | i580))))) - 1;
                    int i582 = i581 & 49;
                    i576 = i582 + ((i581 ^ 49) | i582);
                    int i583 = f27881d;
                    f27882e = AbstractC1704b.d((i583 | 96) << 1, i583 ^ 96, 1, 128);
                }
            }
            Object[] objArr43 = {Long.valueOf((((~(i517 & r6)) & (i517 | r6)) & 4294967295L) ^ (-6419312894319525888L)), -1494612755L};
            Object[] objArr44 = new Object[1];
            e(bArr2[48], bArr2[c12], (short) 662, objArr44);
            Class<?> cls11 = Class.forName((String) objArr44[0]);
            Object[] objArr45 = new Object[1];
            e((byte) (-bArr2[46]), (byte) (-bArr2[491]), (short) 116, objArr45);
            String str3 = (String) objArr45[0];
            Class cls12 = Long.TYPE;
            cls11.getMethod(str3, cls12, cls12).invoke(null, objArr43);
            int i584 = ((int[]) objArr4[0])[0];
            int i585 = ((int[]) objArr4[2])[0];
            Object[] objArr46 = {new int[1], new int[]{((int[]) objArr4[1])[0]}, new int[]{i585}, (String[]) objArr4[i10]};
            int myUid = Process.myUid();
            int i586 = ~myUid;
            int i587 = (((~(myUid | (-11534913))) | (~(i586 | 481822699)) | (~(28699204 | i586))) * 568) + (((~((-28699205) | myUid)) | (~((-481822700) | myUid)) | (~(498986991 | i586))) * (-568)) + (((((~((-28699205) | i586)) | 11534912) | (~((-481822700) | i586))) * (-1136)) - 1570813321);
            int identityHashCode8 = System.identityHashCode(c1917a3);
            int i588 = -(-(i587 * (-494)));
            int i589 = ((i588 << 1) - (~(-i588))) - 1;
            int i590 = ~i587;
            int i591 = ((i587 | i590) & i590) * (-495);
            int i592 = (((i589 | i591) << 1) - (~(-(i591 ^ i589)))) - 1;
            int i593 = ~identityHashCode8;
            int i594 = ((identityHashCode8 | i593) & i593) * 495;
            int i595 = (i592 ^ i594) + ((i594 & i592) << 1);
            int i596 = (~i590) | i590;
            int i597 = ~i596;
            int i598 = (i596 | i597) & i597;
            int i599 = ~i593;
            int i600 = (i593 | i599) & i599;
            int i601 = ((~i600) & i598) | ((~i598) & i600);
            int i602 = i600 & i598;
            int i603 = ((i602 & i601) | (i601 ^ i602)) * 495;
            int i604 = -(-((i595 ^ i603) + ((i603 & i595) << 1)));
            int i605 = (i584 & i604) + (i604 | i584);
            int i606 = i605 << 13;
            int i607 = i605 & i606;
            int i608 = ((i606 ^ i605) | i607) & (~i607);
            int i609 = i608 >>> 17;
            int i610 = (i608 | i609) & (~(i608 & i609));
            int i611 = i610 << 5;
            ((int[]) objArr46[0])[0] = (i610 | i611) & (~(i610 & i611));
            System.identityHashCode(c1917a3);
            System.identityHashCode(c1917a3);
        }
        g(c1917a3, function1, null, map, null, function13, 10);
        int i612 = f27881d;
        int i613 = ((i612 | 51) << 1) - (i612 ^ 51);
        f27882e = i613 % 128;
        if (i613 % 2 == 0) {
            throw null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0023 -> B:4:0x0028). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void c(short r6, byte r7, short r8, java.lang.Object[] r9) {
        /*
            int r6 = 15 - r6
            int r8 = r8 + 4
            int r7 = r7 + 68
            byte[] r0 = new byte[r6]
            r1 = 0
            byte[] r2 = com.fingerprintjs.android.fpjs_pro_internal.C1917a3.f27883f
            if (r2 != 0) goto L11
            r4 = r6
            r7 = r8
            r3 = r1
            goto L28
        L11:
            r3 = r1
        L12:
            int r8 = r8 + 1
            byte r4 = (byte) r7
            r0[r3] = r4
            int r3 = r3 + 1
            if (r3 != r6) goto L23
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r1)
            r9[r1] = r6
            return
        L23:
            r4 = r2[r8]
            r5 = r8
            r8 = r7
            r7 = r5
        L28:
            int r4 = -r4
            int r8 = r8 + r4
            int r8 = r8 + (-17)
            r5 = r8
            r8 = r7
            r7 = r5
            goto L12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fingerprintjs.android.fpjs_pro_internal.C1917a3.c(short, byte, short, java.lang.Object[]):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x01c1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void d(int r26, java.lang.String r27, java.lang.Object[] r28) {
        /*
            Method dump skipped, instructions count: 467
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fingerprintjs.android.fpjs_pro_internal.C1917a3.d(int, java.lang.String, java.lang.Object[]):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0021 -> B:4:0x0026). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void e(short r7, byte r8, short r9, java.lang.Object[] r10) {
        /*
            int r8 = r8 + 68
            int r9 = r9 + 4
            int r7 = 75 - r7
            byte[] r0 = new byte[r7]
            r1 = 0
            byte[] r2 = com.fingerprintjs.android.fpjs_pro_internal.C1917a3.f27884g
            if (r2 != 0) goto L11
            r3 = r7
            r8 = r9
            r4 = r1
            goto L26
        L11:
            r3 = r1
        L12:
            int r4 = r3 + 1
            byte r5 = (byte) r8
            r0[r3] = r5
            if (r4 != r7) goto L21
            java.lang.String r7 = new java.lang.String
            r7.<init>(r0, r1)
            r10[r1] = r7
            return
        L21:
            r3 = r2[r9]
            r6 = r9
            r9 = r8
            r8 = r6
        L26:
            int r9 = r9 + r3
            int r8 = r8 + 1
            int r9 = r9 + (-2)
            r3 = r9
            r9 = r8
            r8 = r3
            r3 = r4
            goto L12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fingerprintjs.android.fpjs_pro_internal.C1917a3.e(short, byte, short, java.lang.Object[]):void");
    }

    public static final /* synthetic */ Function0 f(C1917a3 c1917a3) {
        int i10 = f27882e;
        int i11 = i10 & 63;
        int i12 = -(-(i10 | 63));
        int i13 = ((i11 & i12) + (i12 | i11)) % 128;
        f27881d = i13;
        fO27287.AnonymousClass2 anonymousClass2 = c1917a3.f27889a;
        int i14 = i13 ^ LocationRequest.PRIORITY_NO_POWER;
        int i15 = i13 & LocationRequest.PRIORITY_NO_POWER;
        int i16 = (((i14 | i15) << 1) - (~(-((~i15) & (i13 | LocationRequest.PRIORITY_NO_POWER))))) - 1;
        f27882e = i16 % 128;
        if (i16 % 2 != 0) {
            return anonymousClass2;
        }
        throw null;
    }

    public static /* synthetic */ void g(C1917a3 c1917a3, Function1 function1, Integer num, Map map, String str, Function1 function12, int i10) {
        Integer num2;
        Map map2;
        String str2;
        int i11 = f27882e;
        int i12 = i11 ^ 115;
        int i13 = -(-((i11 & 115) << 1));
        int i14 = (i12 ^ i13) + ((i12 & i13) << 1);
        f27881d = i14 % 128;
        if (i14 % 2 == 0 ? (i10 & 2) == 0 : (i10 & 5) == 0) {
            num2 = num;
        } else {
            f27881d = ((i11 ^ 117) + ((i11 & 117) << 1)) % 128;
            num2 = null;
        }
        if ((i10 & 4) != 0) {
            int i15 = (f27881d + 109) % 128;
            f27882e = i15;
            int i16 = (i15 & 76) + (i15 | 76);
            f27881d = ((i16 ^ (-1)) + (i16 << 1)) % 128;
            map2 = kotlin.collections.t.f50853a;
        } else {
            map2 = map;
        }
        if ((i10 & 8) != 0) {
            int i17 = f27881d;
            int i18 = (i17 & (-44)) | ((~i17) & 43);
            int i19 = -(-((i17 & 43) << 1));
            int i20 = (i18 ^ i19) + ((i19 & i18) << 1);
            int i21 = i20 % 128;
            f27882e = i21;
            if (i20 % 2 == 0) {
                throw null;
            }
            f27881d = (i21 + 39) % 128;
            str2 = "";
        } else {
            str2 = str;
        }
        n(new Object[]{c1917a3, function1, num2, map2, str2, function12}, H3.component9(), H3.component9(), H3.component9(), H3.component9(), -1370639029, 1370639035);
        int i22 = f27882e + 23;
        f27881d = i22 % 128;
        if (i22 % 2 != 0) {
            int i23 = 10 / 0;
        }
    }

    public static /* synthetic */ void h(Object[] objArr) {
        char c2;
        float f6;
        char c4;
        C1917a3 c1917a3;
        Function1 function1;
        char c10;
        char c11;
        int i10;
        char c12;
        Object[] h6;
        int i11;
        char c13;
        char c14;
        int i12;
        Object[] objArr2;
        C1917a3 c1917a32 = (C1917a3) objArr[0];
        Function1 function12 = (Function1) objArr[1];
        Function1 function13 = (Function1) objArr[2];
        int i13 = f27882e;
        int i14 = i13 ^ 109;
        int i15 = ((i13 & 109) | i14) << 1;
        int i16 = -i14;
        f27881d = ((i15 & i16) + (i15 | i16)) % 128;
        Object D8871 = uH18377.D8871(-620579543);
        byte[] bArr = f27883f;
        if (D8871 == null) {
            int maxKeyCode = (KeyEvent.getMaxKeyCode() >> 16) + 52;
            int rgb = (-16775594) - Color.rgb(0, 0, 0);
            char c15 = (char) (1 - (AudioTrack.getMaxVolume() > BitmapDescriptorFactory.HUE_RED ? 1 : (AudioTrack.getMaxVolume() == BitmapDescriptorFactory.HUE_RED ? 0 : -1)));
            byte b7 = (byte) (-bArr[47]);
            c2 = '/';
            c4 = '4';
            f6 = 0.0f;
            Object[] objArr3 = new Object[1];
            c(b7, (byte) (b7 | 26), (byte) (-1), objArr3);
            D8871 = uH18377.setPivotYN16904(maxKeyCode, rgb, c15, 79239164, false, (String) objArr3[0], null);
        } else {
            c2 = '/';
            f6 = 0.0f;
            c4 = '4';
        }
        long j10 = ((Field) D8871).getLong(null);
        int i17 = -(~(-(-(SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)))));
        Object[] objArr4 = new Object[1];
        d((-2) - (((i17 ^ 57556) + ((i17 & 57556) << 1)) ^ (-1)), "㮘\udb42嘆駴룂徹罣Ḅ㴾\udcf7\uf385銍뉼兛瀫៧㛄햟\uf56f鑙ꬾ䫫", objArr4);
        Class<?> cls = Class.forName((String) objArr4[0]);
        int i18 = -MotionEvent.axisFromString("");
        int identityHashCode = System.identityHashCode(c1917a32);
        int i19 = (i18 * (-520)) + 26176212;
        int i20 = ~i18;
        int i21 = i20 | 50146;
        int i22 = ~identityHashCode;
        int i23 = (i21 & i22) | ((~i21) & identityHashCode);
        int i24 = i21 & identityHashCode;
        int i25 = (i24 & i23) | (i23 ^ i24);
        int i26 = ~i25;
        int i27 = ((i25 | i26) & i26) * 521;
        int i28 = ((i19 ^ i27) - (~(-(-((i27 & i19) << 1))))) - 1;
        int i29 = (-50147) & i18;
        int i30 = (~i29) & ((-50147) | i18);
        int i31 = (i30 ^ i29) | (i30 & i29);
        int i32 = ~i31;
        int i33 = (i32 & (i31 | i32)) * (-1042);
        int i34 = i28 & i33;
        int i35 = i34 + ((i33 ^ i28) | i34);
        int i36 = ((-50147) & i20) | (50146 & i18);
        int i37 = ~((i36 & i29) | (i36 ^ i29));
        int i38 = i20 ^ i22;
        int i39 = i20 & i22;
        int i40 = (i38 & i39) | (i38 ^ i39);
        int i41 = ~((i40 & 50146) | (i40 & (-50147)) | ((~i40) & 50146));
        int i42 = i37 & i41;
        int i43 = i35 - (~(-(-((((i37 | i41) & (~i42)) | i42) * 521))));
        Object[] objArr5 = new Object[1];
        d((i43 ^ (-1)) + (i43 << 1), "㮜\uf876뱞瀠㐆\ue8f3곏悞⒄\ud963鵋兌ᔴ줓跶", objArr5);
        long longValue = ((Long) cls.getDeclaredMethod((String) objArr5[0], null).invoke(null, null)).longValue();
        Object D88712 = uH18377.D8871(-3501628);
        if (D88712 == null) {
            int maxKeyCode2 = 52 - (KeyEvent.getMaxKeyCode() >> 16);
            int capsMode = 1622 - TextUtils.getCapsMode("", 0, 0);
            char packedPositionChild = (char) ((-1) - ExpandableListView.getPackedPositionChild(0L));
            byte b8 = (byte) 0;
            c10 = '\t';
            c1917a3 = c1917a32;
            function1 = function12;
            Object[] objArr6 = new Object[1];
            c(b8, (byte) (b8 | 47), (byte) (-bArr[9]), objArr6);
            D88712 = uH18377.setPivotYN16904(maxKeyCode2, capsMode, packedPositionChild, 544289553, false, (String) objArr6[0], null);
        } else {
            c1917a3 = c1917a32;
            function1 = function12;
            c10 = '\t';
        }
        if (j10 == ((longValue - ((((Field) D88712).getLong(null) << c4) >>> c4)) >> 12)) {
            int i44 = f27881d;
            int i45 = ((i44 ^ 103) | (i44 & 103)) << 1;
            int i46 = -(((~i44) & 103) | (i44 & (-104)));
            f27882e = ((i45 ^ i46) + ((i46 & i45) << 1)) % 128;
            Object D88713 = uH18377.D8871(-881784774);
            if (D88713 == null) {
                int axisFromString = MotionEvent.axisFromString("") + 53;
                int lastIndexOf = 1621 - TextUtils.lastIndexOf("", '0', 0, 0);
                char capsMode2 = (char) TextUtils.getCapsMode("", 0, 0);
                c11 = '\f';
                Object[] objArr7 = new Object[1];
                c((byte) (-bArr[13]), (byte) (bArr[1] - 1), (byte) (-bArr[19]), objArr7);
                D88713 = uH18377.setPivotYN16904(axisFromString, lastIndexOf, capsMode2, 348826351, false, (String) objArr7[0], null);
            } else {
                c11 = '\f';
            }
            Object[] objArr8 = (Object[]) ((Field) D88713).get(null);
            int i47 = ((int[]) objArr8[2])[0];
            h6 = new Object[]{new int[1], new int[]{((int[]) objArr8[1])[0]}, new int[]{i47}, (String[]) objArr8[3]};
            int b10 = AbstractC1704b.b();
            int i48 = ~b10;
            int i49 = -(-((((~(b10 | 546447619)) | (-582365140) | (~(i48 | (-8196)))) * 369) + (((~((-546447620) | i48)) | (-35925716)) * (-369)) + ((((-35917521) | i48) * (-369)) - 85456914)));
            int i50 = i49 & 666910677;
            int i51 = -(-((i49 ^ 666910677) | i50));
            int i52 = ((i50 | i51) << 1) - (i51 ^ i50);
            int i53 = i52 << 13;
            int i54 = (i53 & (~i52)) | ((~i53) & i52);
            int i55 = i54 >>> 17;
            int i56 = ((~i54) & i55) | ((~i55) & i54);
            int i57 = i56 << 5;
            int i58 = i56 & i57;
            ((int[]) h6[0])[0] = ((i56 ^ i57) | i58) & (~i58);
            H3.component9();
            H3.component9();
            i11 = 4;
            c12 = 3;
            c13 = 1;
            i10 = -57558;
        } else {
            c11 = '\f';
            int indexOf = TextUtils.indexOf((CharSequence) "", '0');
            int component9 = H3.component9();
            int i59 = indexOf * (-501);
            int i60 = (((i59 | 17375633) << 1) - (i59 ^ 17375633)) - 1;
            int i61 = (-34545) ^ component9;
            int i62 = (-34545) & component9;
            int i63 = ~((i61 ^ i62) | (i61 & i62));
            i10 = -57558;
            int i64 = ~indexOf;
            int i65 = (indexOf & (-34545)) | (i64 & 34544);
            int i66 = indexOf & 34544;
            int i67 = ~((i65 ^ i66) | (i65 & i66));
            c12 = 3;
            int i68 = ((~i67) & i63) | ((~i63) & i67);
            int i69 = i63 & i67;
            int i70 = -(-(((i68 & i69) | (i68 ^ i69)) * (-502)));
            int i71 = i60 & i70;
            int i72 = ((i60 ^ i70) | i71) << 1;
            int i73 = -((i70 | i60) & (~i71));
            int i74 = (i72 ^ i73) + ((i73 & i72) << 1);
            int i75 = ~component9;
            int i76 = i75 & (i75 | component9);
            int i77 = (i76 & (-34545)) | ((-34545) ^ i76);
            int i78 = i77 ^ indexOf;
            int i79 = indexOf & i77;
            int i80 = -(-((~((i79 & i78) | (i78 ^ i79))) * (-502)));
            int i81 = ((~i80) & i74) | ((~i74) & i80);
            int i82 = -(-((i80 & i74) << 1));
            int i83 = (i81 ^ i82) + ((i82 & i81) << 1);
            int i84 = i64 ^ component9;
            int i85 = component9 & i64;
            int i86 = ~((i84 & i85) | (i84 ^ i85));
            int i87 = ((i86 & (-34545)) | ((-34545) ^ i86)) * 502;
            int i88 = i83 ^ i87;
            int i89 = (((i87 & i83) | i88) << 1) - i88;
            Object[] objArr9 = new Object[1];
            d(i89, "㮓뵷㙑꽕\u206b餾ሂ謞೦薰综\uf7c5梾\ue1ae媎펕", objArr9);
            Class<?> cls2 = Class.forName((String) objArr9[0]);
            int capsMode3 = TextUtils.getCapsMode("", 0, 0);
            int i90 = ((capsMode3 ^ 769) | (capsMode3 & 769)) << 1;
            int i91 = -((capsMode3 & (-770)) | ((~capsMode3) & 769));
            int i92 = (i90 & i91) + (i90 | i91);
            Object[] objArr10 = new Object[1];
            d(i92, "㮐㢜㶞㊔㞉㒕⦋⺇⎹ₑ▀\u1a9aᾶᲛᆓᚓ", objArr10);
            int intValue = ((Integer) cls2.getMethod((String) objArr10[0], Object.class).invoke(null, c1917a3)).intValue();
            try {
                Object[] objArr11 = {544582373};
                Object D88714 = uH18377.D8871(187486525);
                if (D88714 == null) {
                    D88714 = uH18377.setPivotYN16904(TextUtils.indexOf("", "", 0) + 51, Color.rgb(0, 0, 0) + 16778787, (char) ((ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 27578), -728271896, false, null, new Class[]{Integer.TYPE});
                }
                h6 = C1705c.h(intValue, ((Constructor) D88714).newInstance(objArr11));
                Object D88715 = uH18377.D8871(-881784774);
                if (D88715 == null) {
                    Object[] objArr12 = new Object[1];
                    c((byte) (-bArr[13]), (byte) (bArr[1] - 1), (byte) (-bArr[19]), objArr12);
                    D88715 = uH18377.setPivotYN16904(52 - Color.blue(0), Color.alpha(0) + 1622, (char) (AndroidCharacter.getMirror('0') - '0'), 348826351, false, (String) objArr12[0], null);
                }
                ((Field) D88715).set(null, h6);
                try {
                    int i93 = -(ViewConfiguration.getMaximumFlingVelocity() >> 16);
                    int component92 = H3.component9();
                    int i94 = i93 * 70;
                    int i95 = i94 & (-3913876);
                    int i96 = ((i94 | (-3913876)) & (~i95)) + (i95 << 1);
                    int i97 = ~i93;
                    int i98 = (i97 | i93) & i97;
                    int i99 = i98 & (-57558);
                    int i100 = (~i99) & (i98 | (-57558));
                    int i101 = (i99 & i100) | (i100 ^ i99);
                    int i102 = i101 & component92;
                    int i103 = (i101 | component92) & (~i102);
                    int i104 = ~((i103 & i102) | (i103 ^ i102));
                    int i105 = i93 & (-57558);
                    int i106 = i97 & 57557;
                    int i107 = i105 | i106;
                    int i108 = i93 & 57557;
                    int i109 = (i107 ^ i108) | (i107 & i108);
                    int i110 = ~((i109 ^ component92) | (i109 & component92));
                    int i111 = i104 ^ i110;
                    int i112 = i104 & i110;
                    int i113 = ((i111 & i112) | (i111 ^ i112)) * 69;
                    int i114 = ((((~i96) & i113) | ((~i113) & i96)) - (~((i96 & i113) << 1))) - 1;
                    int i115 = (i97 & (-57558)) | ((~i97) & 57557);
                    int i116 = (i115 & i106) | (i115 ^ i106);
                    int i117 = ~i116;
                    int i118 = (i116 | i117) & i117;
                    int i119 = (i98 ^ component92) | (i98 & component92);
                    int i120 = ~i119;
                    int i121 = (i119 | i120) & i120;
                    int i122 = i118 ^ i121;
                    int i123 = i118 & i121;
                    int i124 = (i123 & i122) | (i122 ^ i123);
                    int i125 = component92 & 57557;
                    int i126 = (component92 | 57557) & (~i125);
                    int i127 = ~((i126 & i125) | (i126 ^ i125));
                    int i128 = ((~i127) & i124) | ((~i124) & i127);
                    int i129 = i127 & i124;
                    int i130 = ((i129 & i128) | (i128 ^ i129)) * (-69);
                    int i131 = i114 & i130;
                    int i132 = i131 + ((i130 ^ i114) | i131);
                    int i133 = (~(((-57558) ^ i93) | i105)) * 69;
                    int i134 = i132 & i133;
                    int i135 = ((i132 ^ i133) | i134) << 1;
                    int i136 = -((i133 | i132) & (~i134));
                    int i137 = (i135 & i136) + (i136 | i135);
                    Object[] objArr13 = new Object[1];
                    d(i137, "㮘\udb42嘆駴룂徹罣Ḅ㴾\udcf7\uf385銍뉼兛瀫៧㛄햟\uf56f鑙ꬾ䫫", objArr13);
                    Class<?> cls3 = Class.forName((String) objArr13[0]);
                    int offsetBefore = TextUtils.getOffsetBefore("", 0);
                    int identityHashCode2 = System.identityHashCode(c1917a3);
                    int i138 = offsetBefore * 615;
                    int i139 = i138 ^ (-30740111);
                    int i140 = -(-((i138 & (-30740111)) << 1));
                    int i141 = (i139 ^ i140) + ((i140 & i139) << 1);
                    int i142 = ~offsetBefore;
                    int i143 = (i142 | offsetBefore) & i142;
                    int i144 = i143 ^ 50147;
                    int i145 = i143 & 50147;
                    int i146 = (i145 & i144) | (i144 ^ i145);
                    int i147 = ~i146;
                    int i148 = (i146 | i147) & i147;
                    int i149 = identityHashCode2 & i148;
                    int i150 = (i148 | identityHashCode2) & (~i149);
                    int i151 = (i150 & i149) | (i150 ^ i149);
                    int i152 = ((-50148) ^ offsetBefore) | ((-50148) & offsetBefore);
                    int i153 = ~i152;
                    int i154 = i153 & (i152 | i153);
                    int i155 = i151 & i154;
                    int i156 = (i151 | i154) & (~i155);
                    int i157 = -(-(((i156 & i155) | (i156 ^ i155)) * 614));
                    int i158 = (i141 ^ i157) + ((i141 & i157) << 1);
                    int i159 = ~identityHashCode2;
                    int i160 = (identityHashCode2 | i159) & i159;
                    int i161 = (i142 ^ i160) | (i142 & i160);
                    int i162 = ~i161;
                    int i163 = (i161 | i162) & i162;
                    int i164 = i142 & (-50148);
                    int i165 = ((~i142) & 50147) | i164;
                    int i166 = i142 & 50147;
                    int i167 = (i165 ^ i166) | (i165 & i166);
                    i11 = 4;
                    int i168 = ~i167;
                    int i169 = i168 & (i167 | i168);
                    int i170 = (i169 & i163) | (i163 ^ i169);
                    int i171 = (i159 & (-50148)) | ((~i159) & 50147);
                    int i172 = i159 & 50147;
                    int i173 = ~((i172 & i171) | (i171 ^ i172));
                    int i174 = i170 & i173;
                    int i175 = (((i170 | i173) & (~i174)) | i174) * (-1228);
                    int i176 = i158 & i175;
                    int i177 = ((i158 ^ i175) | i176) << 1;
                    int i178 = -((i175 | i158) & (~i176));
                    int i179 = (i177 ^ i178) + ((i178 & i177) << 1);
                    int i180 = (i142 ^ (-50148)) | i164;
                    int i181 = i180 ^ i160;
                    int i182 = i180 & i160;
                    int i183 = ~((i182 & i181) | (i181 ^ i182));
                    int i184 = i160 & offsetBefore;
                    int i185 = (offsetBefore | i160) & (~i184);
                    int i186 = (i185 & i184) | (i185 ^ i184);
                    int i187 = i186 & 50147;
                    int i188 = (i186 | 50147) & (~i187);
                    int i189 = ~((i188 & i187) | (i188 ^ i187));
                    int i190 = ((i189 & i183) | (i183 ^ i189)) * 614;
                    int i191 = (i179 & i190) + (i190 | i179);
                    Object[] objArr14 = new Object[1];
                    d(i191, "㮜\uf876뱞瀠㐆\ue8f3곏悞⒄\ud963鵋兌ᔴ줓跶", objArr14);
                    long longValue2 = ((Long) cls3.getDeclaredMethod((String) objArr14[0], null).invoke(null, null)).longValue();
                    Long valueOf = Long.valueOf(longValue2);
                    Object D88716 = uH18377.D8871(-3501628);
                    if (D88716 == null) {
                        int resolveOpacity = 52 - Drawable.resolveOpacity(0, 0);
                        int myTid = 1622 - (Process.myTid() >> 22);
                        char axisFromString2 = (char) ((-1) - MotionEvent.axisFromString(""));
                        byte b11 = (byte) 0;
                        Object[] objArr15 = new Object[1];
                        c(b11, (byte) (b11 | 47), (byte) (-bArr[c10]), objArr15);
                        D88716 = uH18377.setPivotYN16904(resolveOpacity, myTid, axisFromString2, 544289553, false, (String) objArr15[0], null);
                    }
                    ((Field) D88716).set(null, valueOf);
                    Long valueOf2 = Long.valueOf(longValue2 >> 12);
                    Object D88717 = uH18377.D8871(-620579543);
                    if (D88717 == null) {
                        int i192 = (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 51;
                        int argb = 1622 - Color.argb(0, 0, 0, 0);
                        char indexOf2 = (char) TextUtils.indexOf("", "", 0, 0);
                        byte b12 = (byte) (-bArr[c2]);
                        Object[] objArr16 = new Object[1];
                        c(b12, (byte) (b12 | 26), (byte) (-1), objArr16);
                        D88717 = uH18377.setPivotYN16904(i192, argb, indexOf2, 79239164, false, (String) objArr16[0], null);
                    }
                    ((Field) D88717).set(null, valueOf2);
                    int i193 = f27882e;
                    c13 = 1;
                    f27881d = (((i193 & (-104)) | ((~i193) & 103)) + ((i193 & 103) << 1)) % 128;
                } catch (Exception unused) {
                    throw new RuntimeException();
                }
            } catch (Throwable th2) {
                Throwable cause = th2.getCause();
                if (cause == null) {
                    throw th2;
                }
                throw cause;
            }
        }
        Object obj = h6[c13];
        int i194 = ((int[]) obj)[0];
        Object obj2 = h6[2];
        int i195 = ((int[]) obj2)[0];
        byte[] bArr2 = f27884g;
        if (i195 == i194) {
            int i196 = f27881d;
            int i197 = i196 & 49;
            int i198 = (i196 | 49) & (~i197);
            int i199 = i197 << 1;
            f27882e = (((i198 | i199) << 1) - (i198 ^ i199)) % 128;
            int i200 = ((int[]) h6[0])[0];
            int i201 = ((int[]) obj2)[0];
            Object[] objArr17 = {new int[1], new int[]{((int[]) obj)[0]}, new int[]{i201}, (String[]) h6[c12]};
            int c16 = j0.f.c(~(Process.myUid() | (-819246)), -1504, (((~((-247247918) | r2)) | 246428672) * 1504) - 1149859809, 398846480);
            int i202 = (i200 - (~(((c16 ^ 1) + ((c16 & 1) << 1)) - 1))) - 1;
            int i203 = i202 << 13;
            int i204 = i202 & i203;
            int i205 = ((i203 ^ i202) | i204) & (~i204);
            int i206 = i205 >>> 17;
            int i207 = i205 & i206;
            int i208 = ((i205 ^ i206) | i207) & (~i207);
            int i209 = i208 << 5;
            int i210 = (~i209) & i208;
            int i211 = (~i208) & i209;
            ((int[]) objArr17[0])[0] = (i211 & i210) | (i210 ^ i211);
            int i212 = f27882e;
            int i213 = i212 & 29;
            int i214 = (i212 ^ 29) | i213;
            f27881d = ((i213 ^ i214) + ((i214 & i213) << 1)) % 128;
        } else {
            ArrayList arrayList = new ArrayList();
            String[] strArr = (String[]) h6[c12];
            if (strArr != null) {
                int i215 = f27882e;
                int i216 = ((-2) - (((i215 ^ 10) + ((i215 & 10) << 1)) ^ (-1))) % 128;
                f27881d = i216;
                f27882e = ((i216 & 125) + (i216 | 125)) % 128;
                int i217 = 0;
                while (i217 < strArr.length) {
                    int i218 = f27881d;
                    int i219 = i218 & 11;
                    int i220 = i218 | 11;
                    int i221 = ((i219 | i220) << 1) - (i220 ^ i219);
                    f27882e = i221 % 128;
                    if (i221 % 2 == 0) {
                        arrayList.add(strArr[i217]);
                        int i222 = (i217 & (-76)) | ((~i217) & 75);
                        int i223 = (i217 & 75) << 1;
                        int i224 = ((i222 | i223) << 1) - (i223 ^ i222);
                        i217 = ((i224 & 30) + (i224 | 30)) - 1;
                    } else {
                        arrayList.add(strArr[i217]);
                        i217 = ((((i217 ^ 11) | (i217 & 11)) << 1) - (~(-(((~i217) & 11) | (i217 & (-12)))))) - 11;
                    }
                    int i225 = f27881d;
                    int i226 = i225 ^ 33;
                    int i227 = -(-((i225 & 33) << 1));
                    f27882e = (((i226 | i227) << 1) - (i227 ^ i226)) % 128;
                }
            }
            int i228 = i194 & i195;
            long j11 = (((i228 | (i194 ^ i195)) & (~i228)) & 4294967295L) ^ 6650119218421301248L;
            int i229 = f27882e;
            int i230 = ((i229 ^ 65) + ((i229 & 65) << 1)) % 128;
            f27881d = i230;
            f27882e = (((i230 | 123) << 1) - (i230 ^ 123)) % 128;
            try {
                Object[] objArr18 = {Long.valueOf(j11), 1548351536L};
                Object[] objArr19 = new Object[1];
                e(bArr2[24], bArr2[192], bArr2[5], objArr19);
                Class<?> cls4 = Class.forName((String) objArr19[0]);
                Object[] objArr20 = new Object[1];
                e((byte) (bArr2[177] - 1), bArr2[5], bArr2[7], objArr20);
                String str = (String) objArr20[0];
                Class cls5 = Long.TYPE;
                cls4.getMethod(str, cls5, cls5).invoke(null, objArr18);
                int i231 = ((int[]) h6[0])[0];
                int i232 = ((int[]) h6[2])[0];
                Object[] objArr21 = {new int[1], new int[]{((int[]) h6[1])[0]}, new int[]{i232}, (String[]) h6[c12]};
                int i233 = (((~((~((int) SystemClock.uptimeMillis())) | 671126260)) | 563229232) * 184) + (((697479924 | r2) * 184) - 44441497);
                int identityHashCode3 = System.identityHashCode(c1917a3);
                int i234 = -(-(i233 * (-159)));
                int i235 = (i234 << 1) - i234;
                int i236 = ~i233;
                int i237 = i233 | i236;
                int i238 = i237 * 160;
                int i239 = ((((~i238) & i235) | ((~i235) & i238)) - (~(-(-((i235 & i238) << 1))))) - 1;
                int i240 = ~identityHashCode3;
                int i241 = ~i240;
                int i242 = ((i241 & (i241 | i240)) | i236) * (-160);
                int i243 = i239 & i242;
                int i244 = (i242 | i239) & (~i243);
                int i245 = i243 << 1;
                int i246 = ((i244 | i245) << 1) - (i244 ^ i245);
                int i247 = -(~((~((i237 & i236) | i240)) * 160));
                int i248 = (i231 - (~(((i246 & i247) + (i247 | i246)) - 1))) - 1;
                int i249 = i248 << 13;
                int i250 = (~i249) & i248;
                int i251 = i249 & (~i248);
                int i252 = (i251 & i250) | (i250 ^ i251);
                int i253 = i252 >>> 17;
                int i254 = (~i253) & i252;
                int i255 = (~i252) & i253;
                int i256 = (i255 & i254) | (i254 ^ i255);
                int i257 = i256 << 5;
                ((int[]) objArr21[0])[0] = ((~i256) & i257) | ((~i257) & i256);
                int i258 = f27882e;
                f27881d = (((i258 & (-34)) | ((~i258) & 33)) + ((i258 & 33) << 1)) % 128;
            } catch (Throwable th3) {
                Throwable cause2 = th3.getCause();
                if (cause2 == null) {
                    throw th3;
                }
                throw cause2;
            }
        }
        Object D88718 = uH18377.D8871(-1032283660);
        if (D88718 == null) {
            int myTid2 = (Process.myTid() >> 22) + 51;
            int bitsPerPixel = 1105 - ImageFormat.getBitsPerPixel(0);
            char minimumFlingVelocity = (char) ((ViewConfiguration.getMinimumFlingVelocity() >> 16) + 24632);
            byte b13 = (byte) (-bArr[c2]);
            Object[] objArr22 = new Object[1];
            c(b13, (byte) (b13 | 26), bArr[27], objArr22);
            D88718 = uH18377.setPivotYN16904(myTid2, bitsPerPixel, minimumFlingVelocity, 499333921, false, (String) objArr22[0], null);
        }
        long j12 = ((Field) D88718).getLong(null);
        int minimumFlingVelocity2 = ViewConfiguration.getMinimumFlingVelocity() >> 16;
        int identityHashCode4 = System.identityHashCode(c1917a3);
        int i259 = minimumFlingVelocity2 * 51;
        int i260 = (i259 ^ (-2820293)) + ((i259 & (-2820293)) << 1);
        int i261 = minimumFlingVelocity2 ^ identityHashCode4;
        int i262 = ~identityHashCode4;
        int i263 = minimumFlingVelocity2 & identityHashCode4;
        int i264 = -(-(((i261 & i263) | (i261 ^ i263)) * (-50)));
        int i265 = (i260 | i264) << 1;
        int i266 = -(i264 ^ i260);
        int i267 = (i265 ^ i266) + ((i266 & i265) << 1);
        int i268 = ~minimumFlingVelocity2;
        int i269 = (i268 | minimumFlingVelocity2) & i268;
        int i270 = i269 & i10;
        int i271 = (~i270) & (i269 | i10);
        int i272 = (i271 & i270) | (i271 ^ i270);
        int i273 = i272 & identityHashCode4;
        int i274 = (i272 | identityHashCode4) & (~i273);
        int i275 = ~((i274 & i273) | (i274 ^ i273));
        int i276 = i10 & i262;
        int i277 = (~i276) & (i10 | i262);
        int i278 = (i277 & i276) | (i277 ^ i276);
        int i279 = (minimumFlingVelocity2 & (~i278)) | (i278 & i268);
        int i280 = i278 & minimumFlingVelocity2;
        int i281 = ~((i279 & i280) | (i279 ^ i280));
        int i282 = ((~i281) & i275) | ((~i275) & i281);
        int i283 = i281 & i275;
        int i284 = (i267 - (~(-(~(((i283 & i282) | (i282 ^ i283)) * 50))))) - 1;
        int i285 = (i284 ^ (-1)) + (i284 << 1);
        int i286 = ~((i10 ^ i262) | i276);
        int i287 = i10 & minimumFlingVelocity2;
        int i288 = (~i287) & (i10 | minimumFlingVelocity2);
        int i289 = ~((i287 & i288) | (i288 ^ i287));
        int i290 = i286 & i289;
        int i291 = (i286 | i289) & (~i290);
        int i292 = (i291 & i290) | (i291 ^ i290);
        int i293 = (i262 & i268) | (minimumFlingVelocity2 & (~i262));
        int i294 = i262 & minimumFlingVelocity2;
        int i295 = ~((i293 & i294) | (i293 ^ i294));
        int i296 = i292 & i295;
        int i297 = (i292 | i295) & (~i296);
        int i298 = -(-(((i297 & i296) | (i297 ^ i296)) * 50));
        int i299 = ((i285 | i298) << 1) - (i285 ^ i298);
        Object[] objArr23 = new Object[1];
        d(i299, "㮘\udb42嘆駴룂徹罣Ḅ㴾\udcf7\uf385銍뉼兛瀫៧㛄햟\uf56f鑙ꬾ䫫", objArr23);
        Class<?> cls6 = Class.forName((String) objArr23[0]);
        int i300 = -View.resolveSize(0, 0);
        int i301 = i300 & 50147;
        int i302 = i300 | 50147;
        int i303 = ((i301 | i302) << 1) - (i302 ^ i301);
        Object[] objArr24 = new Object[1];
        d(i303, "㮜\uf876뱞瀠㐆\ue8f3곏悞⒄\ud963鵋兌ᔴ줓跶", objArr24);
        long longValue3 = ((Long) cls6.getDeclaredMethod((String) objArr24[0], null).invoke(null, null)).longValue();
        Object D88719 = uH18377.D8871(302164976);
        if (D88719 == null) {
            int axisFromString3 = 50 - MotionEvent.axisFromString("");
            int keyCodeFromString = 1106 - KeyEvent.keyCodeFromString("");
            char c17 = (char) (24633 - (ViewConfiguration.getScrollFriction() > f6 ? 1 : (ViewConfiguration.getScrollFriction() == f6 ? 0 : -1)));
            c14 = 20;
            Object[] objArr25 = new Object[1];
            c(bArr[20], (byte) 0, bArr[c11], objArr25);
            D88719 = uH18377.setPivotYN16904(axisFromString3, keyCodeFromString, c17, -843511515, false, (String) objArr25[0], null);
        } else {
            c14 = 20;
        }
        if (j12 == ((longValue3 - ((((Field) D88719).getLong(null) << c4) >>> c4)) >> c11)) {
            int i304 = f27881d;
            f27882e = (((i304 & 4) + (i304 | 4)) - 1) % 128;
            Object D887110 = uH18377.D8871(-1242515371);
            if (D887110 == null) {
                float f10 = f6;
                int i305 = (PointF.length(f10, f10) > f10 ? 1 : (PointF.length(f10, f10) == f10 ? 0 : -1)) + 51;
                int modifierMetaStateMask = ((byte) KeyEvent.getModifierMetaStateMask()) + 1107;
                char indexOf3 = (char) (24632 - TextUtils.indexOf("", "", 0));
                byte b14 = (byte) 0;
                Object[] objArr26 = new Object[1];
                c(b14, (byte) (b14 | 47), (byte) (-bArr[c10]), objArr26);
                D887110 = uH18377.setPivotYN16904(i305, modifierMetaStateMask, indexOf3, 1783306880, false, (String) objArr26[0], null);
            }
            Object[] objArr27 = (Object[]) ((Field) D887110).get(null);
            objArr2 = new Object[i11];
            objArr2[0] = new int[]{r5};
            objArr2[1] = new int[]{r4};
            objArr2[2] = new int[1];
            int i306 = ((int[]) objArr27[1])[0];
            int i307 = ((int[]) objArr27[0])[0];
            objArr2[c12] = (String[]) objArr27[c12];
            int myPid = Process.myPid();
            int i308 = ~myPid;
            int i309 = (((~(myPid | (-116354703))) | (~(i308 | (-403738657))) | 36570126) * 717) + (((~(i308 | (-116354703))) | 36570126 | (~((-403738657) | myPid))) * 717) + 671409029;
            int i310 = i309 << 1;
            int i311 = -i309;
            int i312 = ((i310 | i311) << 1) - (i311 ^ i310);
            int identityHashCode5 = System.identityHashCode(c1917a3);
            int i313 = i312 * 960;
            int i314 = ((i313 ^ (-9501015)) | (i313 & (-9501015))) << 1;
            int i315 = -(((~i313) & (-9501015)) | (9501014 & i313));
            int i316 = ((i314 | i315) << 1) - (i315 ^ i314);
            int i317 = ~identityHashCode5;
            int i318 = (-174761060) & i317;
            int i319 = ~(((-174761060) ^ i317) | i318);
            int i320 = i312 & i317;
            int i321 = ((~i312) & identityHashCode5) | i320;
            int i322 = i312 & identityHashCode5;
            int i323 = ~((i321 & i322) | (i321 ^ i322));
            int i324 = ((~i323) & i319) | ((~i319) & i323);
            int i325 = i319 & i323;
            int i326 = (i316 - (~(-(-(((i325 & i324) | (i324 ^ i325)) * 959))))) - 1;
            int i327 = i326 ^ 92131996;
            int i328 = ((i326 & 92131996) | i327) << 1;
            int i329 = -i327;
            int i330 = ((i328 | i329) << 1) - (i328 ^ i329);
            int i331 = (174761059 & identityHashCode5) | i318;
            int i332 = identityHashCode5 & (-174761060);
            int i333 = (i332 & i331) | (i331 ^ i332);
            int i334 = ~i333;
            int i335 = (i333 | i334) & i334;
            int i336 = (i317 ^ i312) | i320;
            int i337 = ~i336;
            int i338 = (i336 | i337) & i337;
            int i339 = -(-(((i335 & i338) | ((~i338) & i335) | ((~i335) & i338)) * 959));
            int i340 = i330 & i339;
            int i341 = ((i339 | i330) & (~i340)) + (i340 << 1);
            int i342 = i341 << 13;
            int i343 = (~i342) & i341;
            int i344 = (~i341) & i342;
            int i345 = (i344 & i343) | (i343 ^ i344);
            int i346 = i345 >>> 17;
            int i347 = (~i346) & i345;
            int i348 = (~i345) & i346;
            int i349 = (i348 & i347) | (i347 ^ i348);
            int i350 = i349 << 5;
            ((int[]) objArr2[2])[0] = ((~i349) & i350) | ((~i350) & i349);
            int i351 = f27881d;
            int i352 = i351 & 109;
            f27882e = AbstractC1704b.d(i352, ~((i351 ^ 109) | i352), 1, 128);
            i12 = 1;
        } else {
            int i353 = -(-(SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)));
            int i354 = i353 & 7486;
            int i355 = ((i353 | 7486) & (~i354)) + (i354 << 1);
            Object[] objArr28 = new Object[1];
            d(i355, "㮘⚨ǣ氶佪ꦫ铧\uf76e퉠㲾\u1fff穢敌䞩ꋿ贡\ue87f쪿㗣ိ獁嶺룡鬵虰\ue0ba", objArr28);
            Class<?> cls7 = Class.forName((String) objArr28[0]);
            int maximumDrawingCacheSize = ViewConfiguration.getMaximumDrawingCacheSize() >> 24;
            int component93 = H3.component9();
            int i356 = maximumDrawingCacheSize * 714;
            int i357 = ((i356 | (-4725544)) << 1) - (((~i356) & (-4725544)) | (4725543 & i356));
            int i358 = ~maximumDrawingCacheSize;
            int i359 = ~component93;
            int i360 = (i358 ^ i359) | (i358 & i359);
            int i361 = ~i360;
            int i362 = (i360 | i361) & i361;
            int i363 = (i358 | maximumDrawingCacheSize) & i358;
            int i364 = (i363 & 6637) | (i363 ^ 6637);
            int i365 = ~i364;
            int i366 = (i364 | i365) & i365;
            int i367 = i362 ^ i366;
            int i368 = i362 & i366;
            int i369 = (i368 & i367) | (i367 ^ i368);
            int i370 = (-6638) ^ maximumDrawingCacheSize;
            int i371 = (-6638) & maximumDrawingCacheSize;
            int i372 = (i370 ^ i371) | (i370 & i371);
            int i373 = i372 & component93;
            int i374 = ~(((~i373) & (i372 | component93)) | i373);
            int i375 = i369 & i374;
            int i376 = (i374 | i369) & (~i375);
            int i377 = ((i376 & i375) | (i376 ^ i375)) * (-713);
            int i378 = i357 & i377;
            int i379 = i378 + ((i377 ^ i357) | i378);
            int i380 = (maximumDrawingCacheSize & 6637) | ((-6638) & i358);
            int i381 = (i380 & i371) | (i380 ^ i371);
            int i382 = i381 & component93;
            int i383 = (i381 | component93) & (~i382);
            int i384 = (i383 & i382) | (i383 ^ i382);
            int i385 = ~i384;
            int i386 = -(-(((i384 | i385) & i385) * 1426));
            int i387 = i379 & i386;
            int i388 = (i386 ^ i379) | i387;
            int i389 = (i387 & i388) + (i388 | i387);
            int i390 = (-6638) ^ i359;
            int i391 = (-6638) & i359;
            int i392 = (i390 & i391) | (i390 ^ i391);
            int i393 = ~i392;
            int i394 = ((i392 | i393) & i393) * 713;
            int i395 = i389 & i394;
            int i396 = (((i389 ^ i394) | i395) << 1) - ((i394 | i389) & (~i395));
            Object[] objArr29 = new Object[1];
            d(i396, "㮚≡ࡑ癌尨먶ꀃ軃\uf4e1틜㣗⚿ಆ檑养뽳ꕆ茪", objArr29);
            Context context = (Context) cls7.getMethod((String) objArr29[0], null).invoke(null, null);
            if (context != null) {
                int i397 = f27881d;
                int i398 = (i397 & (-84)) | ((~i397) & 83);
                int i399 = -(-((i397 & 83) << 1));
                f27882e = ((i398 ^ i399) + ((i398 & i399) << 1)) % 128;
                if (context instanceof ContextWrapper) {
                    int i400 = i397 + 93;
                    f27882e = i400 % 128;
                    if (i400 % 2 == 0) {
                        ((ContextWrapper) context).getBaseContext();
                        throw null;
                    }
                    if (((ContextWrapper) context).getBaseContext() == null) {
                        int i401 = f27882e;
                        f27881d = ((i401 & 29) + (i401 | 29)) % 128;
                        context = null;
                    }
                }
                context = context.getApplicationContext();
                System.identityHashCode(c1917a3);
                H3.component9();
            }
            int doubleTapTimeout = ViewConfiguration.getDoubleTapTimeout() >> 16;
            int component94 = H3.component9();
            int i402 = doubleTapTimeout * 677;
            int i403 = (i402 | (-23316525)) << 1;
            int i404 = -(((~i402) & (-23316525)) | (23316524 & i402));
            int i405 = (i403 & i404) + (i404 | i403);
            int i406 = doubleTapTimeout ^ component94;
            int i407 = ~component94;
            int i408 = doubleTapTimeout & component94;
            int i409 = (i406 & i408) | (i406 ^ i408);
            int i410 = i409 & (-34544);
            int i411 = -(-((((i409 | (-34544)) & (~i410)) | i410) * (-676)));
            int i412 = i405 & i411;
            int i413 = (i411 ^ i405) | i412;
            int i414 = ((i412 | i413) << 1) - (i413 ^ i412);
            int i415 = ~doubleTapTimeout;
            int i416 = (-34544) & i415;
            int i417 = 34543 & doubleTapTimeout;
            int i418 = i416 | i417;
            int i419 = (-34544) & doubleTapTimeout;
            int i420 = ~((i418 ^ i419) | (i418 & i419));
            int i421 = i407 & (i407 | component94);
            int i422 = i421 & doubleTapTimeout;
            Context context2 = context;
            int i423 = (~i422) & (i421 | doubleTapTimeout);
            int i424 = ~((i423 ^ i422) | (i423 & i422));
            int i425 = i414 - (~((((i424 & (~i420)) | ((~i424) & i420)) | (i420 & i424)) * 676));
            int i426 = (i425 ^ (-1)) + (i425 << 1);
            int i427 = (i415 | (-34544)) & (~i416);
            int i428 = (~((i427 & i416) | (i427 ^ i416))) | (~((-34544) | i407));
            int i429 = (doubleTapTimeout ^ 34543) | i417;
            int i430 = ~((i429 & component94) | (i429 ^ component94));
            int i431 = i428 ^ i430;
            int i432 = i430 & i428;
            int i433 = -(-(((i432 & i431) | (i431 ^ i432)) * 676));
            int i434 = (i426 ^ i433) + ((i426 & i433) << 1);
            Object[] objArr30 = new Object[1];
            d(i434, "㮓뵷㙑꽕\u206b餾ሂ謞೦薰综\uf7c5梾\ue1ae媎펕", objArr30);
            Class<?> cls8 = Class.forName((String) objArr30[0]);
            int i435 = -(-(ViewConfiguration.getScrollFriction() > BitmapDescriptorFactory.HUE_RED ? 1 : (ViewConfiguration.getScrollFriction() == BitmapDescriptorFactory.HUE_RED ? 0 : -1)));
            int i436 = (i435 ^ 768) + ((i435 & 768) << 1);
            Object[] objArr31 = new Object[1];
            d(i436, "㮐㢜㶞㊔㞉㒕⦋⺇⎹ₑ▀\u1a9aᾶᲛᆓᚓ", objArr31);
            int intValue2 = ((Integer) cls8.getMethod((String) objArr31[0], Object.class).invoke(null, c1917a3)).intValue();
            Object[] objArr32 = new Object[4];
            objArr32[c12] = 174761059;
            objArr32[2] = 0;
            objArr32[1] = Integer.valueOf(intValue2);
            objArr32[0] = context2;
            Object D887111 = uH18377.D8871(280321296);
            if (D887111 == null) {
                int i437 = 53 - (PointF.length(BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED) > BitmapDescriptorFactory.HUE_RED ? 1 : (PointF.length(BitmapDescriptorFactory.HUE_RED, BitmapDescriptorFactory.HUE_RED) == BitmapDescriptorFactory.HUE_RED ? 0 : -1));
                int indexOf4 = 586 - TextUtils.indexOf((CharSequence) "", '0');
                char lastIndexOf2 = (char) ((-1) - TextUtils.lastIndexOf("", '0'));
                byte b15 = (byte) (-bArr2[99]);
                Object[] objArr33 = new Object[1];
                e(b15, (byte) (b15 & 242), (short) 275, objArr33);
                String str2 = (String) objArr33[0];
                Class cls9 = Integer.TYPE;
                D887111 = uH18377.setPivotYN16904(i437, indexOf4, lastIndexOf2, -821100603, false, str2, new Class[]{Context.class, cls9, cls9, cls9});
            }
            Object[] objArr34 = (Object[]) ((Method) D887111).invoke(null, objArr32);
            Object D887112 = uH18377.D8871(-1242515371);
            if (D887112 == null) {
                int green = 51 - Color.green(0);
                int threadPriority = ((Process.getThreadPriority(0) + 20) >> 6) + 1106;
                char c18 = (char) (24632 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)));
                byte b16 = (byte) 0;
                Object[] objArr35 = new Object[1];
                c(b16, (byte) (b16 | 47), (byte) (-bArr[c10]), objArr35);
                D887112 = uH18377.setPivotYN16904(green, threadPriority, c18, 1783306880, false, (String) objArr35[0], null);
            }
            ((Field) D887112).set(null, objArr34);
            try {
                int i438 = -ExpandableListView.getPackedPositionType(0L);
                int component95 = H3.component9();
                int i439 = i438 * (-375);
                int i440 = ((i439 | (-21583875)) << 1) - (i439 ^ (-21583875));
                int i441 = ~i438;
                int i442 = ~((i441 ^ i10) | (i441 & i10));
                int i443 = component95 ^ i442;
                int i444 = i442 & component95;
                int i445 = (i444 & i443) | (i443 ^ i444);
                int i446 = i438 & 57557;
                int i447 = ~((i438 ^ 57557) | i446);
                int i448 = ((i445 & i447) | (i445 ^ i447)) * 376;
                int i449 = (i440 ^ i448) + ((i448 & i440) << 1);
                int i450 = ~component95;
                int i451 = ~((i450 ^ i438) | (i450 & i438));
                int i452 = ~((i438 & i10) | (i441 & 57557) | i446);
                int i453 = ((i452 & i451) | (i451 ^ i452)) * (-376);
                int i454 = ((~i453) & i449) | ((~i449) & i453);
                int i455 = -(-((i453 & i449) << 1));
                int i456 = ((i454 | i455) << 1) - (i455 ^ i454);
                int i457 = (i441 & i450) | ((~i441) & component95);
                int i458 = component95 & i441;
                int i459 = ~((i457 & i458) | (i457 ^ i458));
                int i460 = i459 & 57557;
                int i461 = (i459 | 57557) & (~i460);
                int i462 = i456 - (~(((i461 & i460) | (i461 ^ i460)) * 376));
                Object[] objArr36 = new Object[1];
                d((i462 ^ (-1)) + (i462 << 1), "㮘\udb42嘆駴룂徹罣Ḅ㴾\udcf7\uf385銍뉼兛瀫៧㛄햟\uf56f鑙ꬾ䫫", objArr36);
                Class<?> cls10 = Class.forName((String) objArr36[0]);
                int i463 = -(-TextUtils.indexOf((CharSequence) "", '0', 0));
                int i464 = i463 & 50148;
                int i465 = (i463 | 50148) & (~i464);
                int i466 = -(-(i464 << 1));
                int i467 = ((i465 | i466) << 1) - (i465 ^ i466);
                Object[] objArr37 = new Object[1];
                d(i467, "㮜\uf876뱞瀠㐆\ue8f3곏悞⒄\ud963鵋兌ᔴ줓跶", objArr37);
                long longValue4 = ((Long) cls10.getDeclaredMethod((String) objArr37[0], null).invoke(null, null)).longValue();
                Long valueOf3 = Long.valueOf(longValue4);
                Object D887113 = uH18377.D8871(302164976);
                if (D887113 == null) {
                    int combineMeasuredStates = 51 - View.combineMeasuredStates(0, 0);
                    int indexOf5 = 1106 - TextUtils.indexOf("", "", 0, 0);
                    char c19 = (char) (24633 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)));
                    Object[] objArr38 = new Object[1];
                    c(bArr[c14], (byte) 0, bArr[c11], objArr38);
                    D887113 = uH18377.setPivotYN16904(combineMeasuredStates, indexOf5, c19, -843511515, false, (String) objArr38[0], null);
                }
                ((Field) D887113).set(null, valueOf3);
                Long valueOf4 = Long.valueOf(longValue4 >> c11);
                Object D887114 = uH18377.D8871(-1032283660);
                if (D887114 == null) {
                    int indexOf6 = TextUtils.indexOf((CharSequence) "", '0') + 52;
                    int lastIndexOf3 = TextUtils.lastIndexOf("", '0', 0, 0) + 1107;
                    char scrollBarFadeDuration = (char) ((ViewConfiguration.getScrollBarFadeDuration() >> 16) + 24632);
                    byte b17 = (byte) (-bArr[c2]);
                    Object[] objArr39 = new Object[1];
                    c(b17, (byte) (b17 | 26), bArr[27], objArr39);
                    D887114 = uH18377.setPivotYN16904(indexOf6, lastIndexOf3, scrollBarFadeDuration, 499333921, false, (String) objArr39[0], null);
                }
                ((Field) D887114).set(null, valueOf4);
                int i468 = f27881d;
                int i469 = i468 & 125;
                int i470 = (i468 ^ 125) | i469;
                i12 = 1;
                f27882e = (((i469 | i470) << 1) - (i470 ^ i469)) % 128;
                objArr2 = objArr34;
            } catch (Exception unused2) {
                throw new RuntimeException();
            }
        }
        Object obj3 = objArr2[0];
        int i471 = ((int[]) obj3)[0];
        Object obj4 = objArr2[i12];
        if (((int[]) obj4)[0] == i471) {
            int i472 = f27881d;
            int i473 = i472 & 83;
            int i474 = ((i472 ^ 83) | i473) << i12;
            int i475 = -((i472 | 83) & (~i473));
            f27882e = ((i474 & i475) + (i475 | i474)) % 128;
            int[] iArr = new int[i12];
            int[] iArr2 = new int[i12];
            int i476 = ((int[]) objArr2[2])[0];
            int i477 = ((int[]) obj4)[0];
            int i478 = ((int[]) obj3)[0];
            String[] strArr2 = (String[]) objArr2[c12];
            iArr2[0] = i477;
            iArr[0] = i478;
            Object[] objArr40 = {iArr, iArr2, new int[i12], strArr2};
            int myTid3 = Process.myTid();
            int c20 = j0.f.c((~(myTid3 | (-474233784))) | (~(841402313 | myTid3)), -1324, (((~myTid3) | 572703816) * 1324) + 2114738203, 201789334);
            int component96 = H3.component9();
            int i479 = c20 * (-167);
            int i480 = ~c20;
            int i481 = ~i480;
            int i482 = (i481 ^ i480) | (i481 & i480);
            int i483 = ~i482;
            int i484 = (i482 | i483) & i483;
            int i485 = ~component96;
            int i486 = (i485 | component96) & i485;
            int i487 = (i481 & i486) | ((~i486) & i480);
            int i488 = i480 & i486;
            int i489 = ~((i487 & i488) | (i487 ^ i488));
            int i490 = i484 & i489;
            int i491 = (((i489 | i484) & (~i490)) | i490) * 168;
            int i492 = (i479 ^ i491) + ((i479 & i491) << 1);
            int i493 = (~(((-1) ^ component96) | component96)) * 168;
            int i494 = i492 & i493;
            int i495 = -(-((i493 ^ i492) | i494));
            int i496 = ((i494 | i495) << 1) - (i495 ^ i494);
            int i497 = ((-1) ^ i486) | i486;
            int i498 = ~i497;
            int i499 = (i497 | i498) & i498;
            int i500 = ~(((-1) ^ c20) | c20);
            int i501 = ((~i500) & i499) | ((~i499) & i500);
            int i502 = i499 & i500;
            int i503 = (i502 & i501) | (i501 ^ i502);
            int i504 = (c20 | i480) & i480;
            int i505 = ~((i504 & component96) | (i504 & i485) | ((~i504) & component96));
            int i506 = ((~i505) & i503) | ((~i503) & i505);
            int i507 = i505 & i503;
            int i508 = ((i507 & i506) | (i506 ^ i507)) * 168;
            int i509 = i496 & i508;
            int i510 = -(-((i508 ^ i496) | i509));
            int i511 = (i509 & i510) + (i510 | i509);
            int component97 = H3.component9();
            int i512 = i511 * 491;
            int i513 = i476 * (-489);
            int i514 = i512 & i513;
            int i515 = (((i512 ^ i513) | i514) << 1) - ((i512 | i513) & (~i514));
            int i516 = ~i511;
            int i517 = ~i476;
            int i518 = i516 & i517;
            int i519 = (i516 ^ i517) | i518;
            int i520 = ~component97;
            int i521 = -(~(((i519 & i520) | ((~i520) & i519) | ((~i519) & i520)) * (-490)));
            int i522 = (-2) - (((i515 ^ i521) + ((i515 & i521) << 1)) ^ (-1));
            int i523 = ((~i517) & i511) | i518;
            int i524 = i511 & i517;
            int i525 = ~((i524 & i523) | (i523 ^ i524));
            int i526 = i517 & (i476 | i517);
            int i527 = i526 & component97;
            int i528 = (component97 | i526) & (~i527);
            int i529 = ~((i528 & i527) | (i528 ^ i527));
            int i530 = i525 ^ i529;
            int i531 = i529 & i525;
            int i532 = -(-(((i531 & i530) | (i530 ^ i531)) * 490));
            int i533 = i522 ^ i532;
            int i534 = (i532 & i522) << 1;
            int i535 = (i533 & i534) + (i534 | i533);
            int i536 = -(-(i516 * 490));
            int i537 = (((~i536) & i535) | ((~i535) & i536)) + ((i536 & i535) << 1);
            int i538 = i537 << 13;
            int i539 = (i538 & (~i537)) | ((~i538) & i537);
            int i540 = i539 >>> 17;
            int i541 = i539 & i540;
            int i542 = ((i539 ^ i540) | i541) & (~i541);
            int i543 = i542 << 5;
            int i544 = (~i543) & i542;
            int i545 = (~i542) & i543;
            ((int[]) objArr40[2])[0] = (i545 & i544) | (i544 ^ i545);
            int i546 = f27881d;
            f27882e = AbstractC1704b.d((i546 | 44) << 1, i546 ^ 44, 1, 128);
        } else {
            ArrayList arrayList2 = new ArrayList();
            String[] strArr3 = (String[]) objArr2[c12];
            if (strArr3 != null) {
                int i547 = f27882e;
                int i548 = i547 | 85;
                f27881d = ((i548 << 1) - ((~(i547 & 85)) & i548)) % 128;
                f27882e = (((r9 ^ 40) + ((r9 & 40) << 1)) - 1) % 128;
                int i549 = 0;
                while (i549 < strArr3.length) {
                    int i550 = f27881d;
                    int i551 = i550 & 27;
                    f27882e = AbstractC1704b.d(((i550 ^ 27) | i551) << 1, ~(-((i550 | 27) & (~i551))), 1, 128);
                    arrayList2.add(strArr3[i549]);
                    int i552 = ((i549 & (-59)) + (i549 | (-59))) - 1;
                    int i553 = i552 & 61;
                    i549 = (i553 << 1) + ((i552 | 61) & (~i553));
                    f27882e = (f27881d + 49) % 128;
                }
            }
            Object[] objArr41 = {Long.valueOf((((~(i471 & r4)) & (i471 | r4)) & 4294967295L) ^ 7678101619036127232L), 1787697334L};
            Object[] objArr42 = new Object[1];
            e((byte) (bArr2[435] - 1), bArr2[192], (short) 334, objArr42);
            Class<?> cls11 = Class.forName((String) objArr42[0]);
            Object[] objArr43 = new Object[1];
            e((byte) (-bArr2[46]), (byte) (-bArr2[491]), (short) 116, objArr43);
            String str3 = (String) objArr43[0];
            Class cls12 = Long.TYPE;
            cls11.getMethod(str3, cls12, cls12).invoke(null, objArr41);
            int i554 = ((int[]) objArr2[2])[0];
            int i555 = ((int[]) objArr2[1])[0];
            Object[] objArr44 = {new int[]{((int[]) objArr2[0])[0]}, new int[]{i555}, new int[1], (String[]) objArr2[c12]};
            int i556 = (int) Runtime.getRuntime().totalMemory();
            int i557 = ~i556;
            int i558 = (((~(i556 | 327051247)) | (~((-58614952) | i557)) | 40117282) * 676) + (((~(308553578 | i557)) | 18497669) * 676) + (((-18497670) | i556) * (-676)) + 1821955837;
            int i559 = (i558 << 1) - i558;
            int component98 = H3.component9();
            int i560 = i559 * (-519);
            int i561 = -(-(i554 * 521));
            int i562 = (i560 ^ i561) + ((i560 & i561) << 1);
            int i563 = ~i559;
            int i564 = ~i554;
            int i565 = i563 | i564;
            int i566 = ~component98;
            int i567 = (i566 | component98) & i566;
            int i568 = i565 & i567;
            int i569 = (i565 | i567) & (~i568);
            int i570 = ~i567;
            int i571 = -(-(((~((i554 & component98) | (i554 ^ component98))) | (~((i569 & i568) | (i569 ^ i568)))) * 520));
            int i572 = ((~i571) & i562) | ((~i562) & i571);
            int i573 = -(-((i571 & i562) << 1));
            int i574 = (i572 ^ i573) + ((i573 & i572) << 1);
            int i575 = ~(i564 | i566);
            int i576 = i559 & component98;
            int i577 = ~((i559 ^ component98) | i576);
            int i578 = i575 & i577;
            int i579 = (((i575 | i577) & (~i578)) | i578) * (-1040);
            int i580 = i574 & i579;
            int i581 = i580 + ((i579 ^ i574) | i580);
            int i582 = (i563 | i559) & i563;
            int i583 = (i582 & i570) | ((~i582) & i567);
            int i584 = i582 & i567;
            int i585 = ~((i584 & i583) | (i583 ^ i584));
            int i586 = ~((i564 & i559) | (i564 ^ i559));
            int i587 = (component98 & i563) | (i559 & i566);
            int i588 = ((~((i587 & i576) | (i587 ^ i576))) | (i585 & i586) | ((~i586) & i585) | ((~i585) & i586)) * 520;
            int i589 = i581 & i588;
            int i590 = i589 + ((i588 ^ i581) | i589);
            int i591 = i590 << 13;
            int i592 = (i591 & (~i590)) | ((~i591) & i590);
            int i593 = i592 >>> 17;
            int i594 = (~i593) & i592;
            int i595 = (~i592) & i593;
            int i596 = (i595 & i594) | (i594 ^ i595);
            int i597 = i596 << 5;
            int i598 = i596 & i597;
            ((int[]) objArr44[2])[0] = ((i596 ^ i597) | i598) & (~i598);
            f27881d = ((-2) - ((f27882e + 12) ^ (-1))) % 128;
        }
        g(c1917a3, function1, null, null, null, function13, 14);
        int i599 = f27882e + 11;
        f27881d = i599 % 128;
        if (i599 % 2 != 0) {
            throw null;
        }
    }

    public static void j() {
        f27883f = new byte[]{40, 51, 123, -41, -29, -15, -20, -16, -16, -8, -26, -23, 42, -3, -32, 19, -42, -30, -10, -22, 10, -6, 12, -22, -20, -8, -21, 33, 2, -20, -21, -12, -16, -45, 7, -18, -11, -21, -29, -15, -20, -16, -16, -8, -26, -23, 46, -5, -17, -16, -11};
    }

    public static void k() {
        byte[] bArr = new byte[840];
        System.arraycopy("\u000f»\u0083ÿ\u000e\u0000Ã:\u0005\u0007û\u0000\u000f\u0000\u0004ù\u0007\bø\u000b½5\u000fø\u0010ÿüýÌ:\fü\u000bî\u0013\u0004ÿò\f\u0007\bó\u000fþõ\rÄ5\u001b¬TÐï\u0005\u0006ý\u0001\u001eê\u0003ü\u0006ö\u0002\u0001ü\u000e\u0000Ã:\u0005\u0007û\u0000\u000f\u0000\u0004ù\u0007\bø\u000b½5\u000fø\u0010ÿüýÌ:\fü\u000bî\u0013\u0004ÿÁ\u001a%\u0007û\u0000\u000f\u0000\u0004ù\u0007\bØ\u000bõ\u001d\u0004\u0013ý\u0005\tô\u0011Þ\u001b\u000fû\u0007ç÷å\u0007\u0005ù\u0006\u000e\u0000Ã:\u0005\u0007û\u0000\u000f\u0000\u0004ù\u0007\bø\u000b½5\u000fø\u0010ÿüýÌ:\fü\u000bî\u0013\u0004ÿò\f\u0007\bó\u000fþõ\rÄGô\u0011Ý!à%\u0001ûÞ+ÿü\nã\u001f\f\u0003ó\u000bù\u000fâá\b\u0002û\u0003\u000e\u0000Ã:\u0005\u0007û\u0000\u000f\u0000\u0004ù\u0007\bø\u000b½5\u000fø\u0010ÿüýÌ:\fü\u000bî\u0013\u0004ÿò\f\u0007\bó\u000fþõ\rÄ;\u0000\u0011Ï6\u0001ýù\u0005\u0005\u0002ê'ù÷ÁQô\u0011Þ\u001b\u000fû\u0007ç÷å\u0007\u0005ù\u0006Ðï\u0005\u0006ý\u0001\u001eê\u0003ü\u0006\u000e\u0000Ã:\u0005\u0007û\u0000\u000f\u0000\u0004ù\u0007\bø\u000b½5\u000fø\u0010ÿüýÌ:\fü\u000bî\u0013\u0004ÿò\f\u0007\bó\u000fþõ\rÄ!é\u0000\tÿ\u000e\u0000Ã:\u0005\u0007û\u0000\u000f\u0000\u0004ù\u0007\bø\u000b½5\u000fø\u0010ÿüýÌ:\fü\u000bî\u0013\u0004ÿò\f\u0007\bó\u000fþõ\rÄ\u001fìÿ\u0006\u0000ò\u0013\u000e\u0000Ã:\u0005\u0007û\u0000\u000f\u0000\u0004ù\u0007\bø\u000b½5\u000fø\u0010ÿüýÌ:\fü\u000bî\u0013\u0004ÿò\f\u0007\bó\u000fþõ\rÄ;\u0000\u0011à\u0019\u0000\u0003\u000eÕì\bÿ\u0006\u0003í\u0014\u000e\u0000Ã:\u0005\u0007û\u0000\u000f\u0000\u0004ù\u0007\bø\u000b½5\u000fø\u0010ÿüýÌ:\fü\u000bî\u0013\u0004ÿò\f\u0007\bó\u000fþõ\rÄGÑöü\u0007\u0002\u000e\u0000Ã:\u0005\u0007û\u0000\u000f\u0000\u0004ù\u0007\bø\u000b½5\u000fø\u0010ÿüýÌ:\fü\u000bî\u0013\u0004ÿÁ\"#\u0007Ï7í\n\u0005÷\u0003\fûô\u0014\rö\t\b\u0001ãî\u000e\u0000\u0005\u0001\u0001ù\u000b\bÃ\u000e\u0000Ã:\u0005\u0007û\u0000\u000f\u0000\u0004ù\u0007\bø\u000b½5\u000fø\u0010ÿüýÌ:\fü\u000bî\u0013\u0004ÿò\f\u0007\bó\u000fþõ\rÄ:ëå\u0007ý\b\u0001\u000e\u0000Ã:\u0005\u0007û\u0000\u000f\u0000\u0004ù\u0007\bø\u000b½5\u000fø\u0010ÿüýÌ:\fü\u000bî\u0013\u0004ÿò\f\u0007\bó\u000fþõ\rÄ6\u001a¬A\u000e\u0000\u0005\u0001\u0001ù\u000b\bÃ\u000e\u0000Ã:\u0005\u0007û\u0000\u000f\u0000\u0004ù\u0007\bø\u000b½5\u000fø\u0010ÿüýÌ:\fü\u000bî\u0013\u0004ÿò\f\u0007\bó\u000fþõ\rÄ5\u0019®\u0013\u000e\u0000\u0005\u0001\u0001ù\u000b\bÇ\u000e\u0000Ã:\u0005\u0007û\u0000\u000f\u0000\u0004ù\u0007\bø\u000b½5\u000fø\u0010ÿüýÌ:\fü\u000bî\u0013\u0004ÿò\f\u0007\bó\u000fþõ\rÄ;\u0000\u0011Ñ.\u0001\bó\u0015þÛ\u001a\u000b\tÖ'ú\u000bÔó\u0001\u0002\u0002\b\u000e\u0000Ã:\u0005\u0007û\u0000\u000f\u0000\u0004ù\u0007\bø\u000b½5\u000fø\u0010ÿüýÌ:\fü\u000bî\u0013\u0004ÿò\f\u0007\bó\u000fþõ\rÄKÍò\u0006\u0000\u0003ñ\u0010".getBytes("ISO-8859-1"), 0, bArr, 0, 840);
        f27884g = bArr;
        f27885h = 142;
    }

    public static void l() {
        f27888k = new byte[]{114, -2, -56, 47};
    }

    public static Object n(Object[] objArr, int i10, int i11, int i12, int i13, int i14, int i15) {
        int i16 = ~i14;
        int i17 = i16 | i15;
        int i18 = ~(i17 | i11);
        int i19 = (~i11) | (~((~i15) | i14));
        int i20 = (~(i11 | i15)) | (~(i16 | i11)) | (~i17);
        int i21 = 1394081792 * i12;
        int i22 = (-1703411712) * i13;
        int i23 = (1961361408 * i10) + i22 + i21 + ((-342977397) * i20) + (342977397 * i19) + (i18 * (-342977397)) + (1051104396 * i15) + (1737059190 * i14) + 1765277696;
        int j10 = Re.j.j(i10, -1992133889, ((-953487067) * i13) + i14 + i15 + i12);
        switch (Re.j.k(j10, 166854656, (i10 * 1957688713) + (2077717299 * i13) + (272662391 * i12) + (i20 * 413) + (i19 * (-413)) + (i18 * 413) + (i15 * 272662804) + ((i14 * 272661978) - 2115615402), -213778432, (907935744 * j10) + i23)) {
            case 1:
                C1917a3 c1917a3 = (C1917a3) objArr[0];
                int i24 = (-2) - ((f27882e + 18) ^ (-1));
                f27881d = i24 % 128;
                int i25 = i24 % 2;
                N14263A23323 n14263a23323 = (N14263A23323) c1917a3.f27890b.getValue();
                if (i25 != 0) {
                    throw null;
                }
                int i26 = f27882e;
                int i27 = i26 & 63;
                int i28 = (i26 ^ 63) | i27;
                f27881d = (((i27 | i28) << 1) - (i28 ^ i27)) % 128;
                return n14263a23323;
            case 2:
                h(objArr);
                return null;
            case 3:
                o(objArr);
                return null;
            case 4:
                p(objArr);
                return null;
            case 5:
                C1917a3 c1917a32 = (C1917a3) objArr[0];
                Continuation continuation = (Continuation) objArr[1];
                int i29 = f27882e;
                int i30 = i29 & 61;
                int i31 = i30 + ((i29 ^ 61) | i30);
                f27881d = i31 % 128;
                Object[] objArr2 = {c1917a32, continuation};
                if (i31 % 2 == 0) {
                    return n(objArr2, H3.component9(), H3.component9(), H3.component9(), H3.component9(), -1609676830, 1609676837);
                }
                int i32 = 29 / 0;
                return n(objArr2, H3.component9(), H3.component9(), H3.component9(), H3.component9(), -1609676830, 1609676837);
            case 6:
                try {
                    Object[] objArr3 = {new rV4669$8((C1917a3) objArr[0], AbstractC1940f1.e(), (Integer) objArr[2], (Map) objArr[3], (String) objArr[4], (Function1) objArr[1], (Function1) objArr[5])};
                    Object e10 = am.e(438988851);
                    if (e10 == null) {
                        e10 = am.c((char) (ViewConfiguration.getTapTimeout() >> 16), (ViewConfiguration.getPressedStateDuration() >> 16) + 52, ExpandableListView.getPackedPositionGroup(0L) + 584, 333035925, "component9", new Class[]{Function0.class});
                    }
                    ((Method) e10).invoke(null, objArr3);
                    int i33 = f27881d;
                    f27882e = AbstractC1704b.d(i33 ^ 67, ~(-(-((i33 & 67) << 1))), 1, 128);
                    return null;
                } catch (Throwable th2) {
                    Throwable cause = th2.getCause();
                    if (cause != null) {
                        throw cause;
                    }
                    throw th2;
                }
            case 7:
                C1917a3 c1917a33 = (C1917a3) objArr[0];
                Continuation continuation2 = (Continuation) objArr[1];
                int i34 = f27882e;
                f27881d = (((i34 | 61) << 1) - (i34 ^ 61)) % 128;
                Object m = c1917a33.m(null, kotlin.collections.t.f50853a, "", continuation2);
                int i35 = f27882e;
                int i36 = i35 & 23;
                int i37 = (i36 - (~(-(-((i35 ^ 23) | i36))))) - 1;
                f27881d = i37 % 128;
                if (i37 % 2 != 0) {
                    int i38 = 45 / 0;
                }
                return m;
            case 8:
                C1917a3 c1917a34 = (C1917a3) objArr[0];
                int intValue = ((Number) objArr[1]).intValue();
                Map map = (Map) objArr[2];
                String str = (String) objArr[3];
                Continuation continuation3 = (Continuation) objArr[4];
                int i39 = f27881d;
                int i40 = i39 & 29;
                int i41 = ((i39 ^ 29) | i40) << 1;
                int i42 = -((29 | i39) & (~i40));
                f27882e = (((i41 | i42) << 1) - (i42 ^ i41)) % 128;
                Object m6 = c1917a34.m(new Integer(intValue), map, str, continuation3);
                int i43 = f27882e;
                int i44 = (i43 ^ 15) + ((i43 & 15) << 1);
                f27881d = i44 % 128;
                if (i44 % 2 == 0) {
                    return m6;
                }
                throw null;
            case 9:
                C1917a3 c1917a35 = (C1917a3) objArr[0];
                int i45 = f27882e;
                int i46 = i45 & 125;
                int i47 = -(-((i45 ^ 125) | i46));
                int i48 = (i46 & i47) + (i47 | i46);
                f27881d = i48 % 128;
                int i49 = i48 % 2;
                Object[] objArr4 = {c1917a35};
                int component9 = H3.component9();
                int component92 = H3.component9();
                if (i49 == 0) {
                    return (N14263A23323) n(objArr4, H3.component9(), component9, component92, H3.component9(), 63630148, -63630147);
                }
                N14263A23323 n14263a233232 = (N14263A23323) n(objArr4, H3.component9(), component9, component92, H3.component9(), 63630148, -63630147);
                int i50 = 20 / 0;
                return n14263a233232;
            default:
                b(objArr);
                return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:67:0x0cd6, code lost:
    
        if (((android.content.ContextWrapper) r0).getBaseContext() != null) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0ce3, code lost:
    
        r0 = com.fingerprintjs.android.fpjs_pro_internal.C1917a3.f27882e;
        r1 = r0 & 77;
        com.fingerprintjs.android.fpjs_pro_internal.C1917a3.f27881d = (r1 + ((r0 ^ 77) | r1)) % 128;
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0ce0, code lost:
    
        if (((android.content.ContextWrapper) r0).getBaseContext() != null) goto L79;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* synthetic */ void o(java.lang.Object[] r53) {
        /*
            Method dump skipped, instructions count: 4721
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fingerprintjs.android.fpjs_pro_internal.C1917a3.o(java.lang.Object[]):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:66:0x0ceb, code lost:
    
        if (((android.content.ContextWrapper) r1).getBaseContext() != null) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0cfa, code lost:
    
        r1 = com.fingerprintjs.android.fpjs_pro_internal.C1917a3.f27882e;
        r2 = r1 & 83;
        r1 = (r1 | 83) & (~r2);
        r2 = r2 << 1;
        com.fingerprintjs.android.fpjs_pro_internal.C1917a3.f27881d = ((r1 ^ r2) + ((r1 & r2) << 1)) % 128;
        r1 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x0cf7, code lost:
    
        if (((android.content.ContextWrapper) r1).getBaseContext() != null) goto L79;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* synthetic */ void p(java.lang.Object[] r48) {
        /*
            Method dump skipped, instructions count: 4838
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fingerprintjs.android.fpjs_pro_internal.C1917a3.p(java.lang.Object[]):void");
    }

    public final void i(Map map, com.checkout.risk.k kVar, com.checkout.risk.k kVar2) {
        n(new Object[]{this, map, kVar, kVar2}, H3.component9(), H3.component9(), H3.component9(), H3.component9(), 2132779701, -2132779701);
    }

    public final Object m(Integer num, Map map, String str, Continuation continuation) {
        final C3056n c3056n = new C3056n(1, Bj.g.intercepted(continuation));
        c3056n.s();
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        c3056n.u(new Z2(atomicBoolean));
        Function1<FingerprintJSProResponse, Unit> function1 = new Function1<FingerprintJSProResponse, Unit>() { // from class: com.fingerprintjs.android.fpjs_pro_internal.rV4669$4

            /* renamed from: e, reason: collision with root package name */
            public static int f28396e = 0;

            /* renamed from: f, reason: collision with root package name */
            public static int f28397f = 1;

            /* renamed from: g, reason: collision with root package name */
            public static int f28398g;

            /* renamed from: h, reason: collision with root package name */
            public static int f28399h;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public static /* synthetic */ Unit a(Object[] objArr, int i10, int i11, int i12, int i13, int i14, int i15) {
                int i16 = (1582236324 * i11) + (766573918 * i13) + LinearLayoutManager.INVALID_OFFSET;
                int i17 = ~i13;
                int i18 = ~(i17 | i12);
                int i19 = ~(i11 | i12);
                int i20 = ~i11;
                int i21 = ~i12;
                int i22 = i18 | i19 | (~(i20 | i21 | i13));
                int i23 = (i22 * (-407831203)) + i16;
                int i24 = (~(i17 | i11)) | i18 | i19;
                int i25 = (~(i12 | i13)) | (~(i20 | i12)) | (~(i17 | i21 | i11));
                int i26 = ((-973078528) * i14) + (1711276032 * i10) + (1174405120 * i15) + ((-407831203) * i25) + (815662406 * i24) + i23;
                int j10 = Re.j.j(i14, 458392769, (1880080305 * i10) + i13 + i11 + i15);
                if (Re.j.k(j10, -1109000192, (i14 * (-1160779685)) + (i10 * (-161570901)) + (i15 * 319678491) + (i25 * 207) + (i24 * (-414)) + (i22 * 207) + (i11 * 319678284) + ((i13 * 319678698) - 2002258816), -1432485888, (68288512 * j10) + i26) != 1) {
                    rV4669$4 rv4669_4 = (rV4669$4) objArr[0];
                    Object obj = objArr[1];
                    int i27 = f28396e;
                    int i28 = i27 & 61;
                    f28397f = AbstractC1704b.d(((i27 ^ 61) | i28) << 1, ~(-((i27 | 61) & (~i28))), 1, 128);
                    a(new Object[]{rv4669_4, (FingerprintJSProResponse) obj}, D1.a(), 190867559, D1.a(), -190867558, D1.a(), D1.a());
                    Unit unit = Unit.INSTANCE;
                    int i29 = f28396e;
                    f28397f = (((i29 ^ 80) + ((i29 & 80) << 1)) - 1) % 128;
                    return unit;
                }
                rV4669$4 rv4669_42 = (rV4669$4) objArr[0];
                FingerprintJSProResponse fingerprintJSProResponse = (FingerprintJSProResponse) objArr[1];
                int i30 = f28396e + 55;
                f28397f = i30 % 128;
                if (i30 % 2 != 0 ? atomicBoolean.compareAndSet(false, true) : atomicBoolean.compareAndSet(true, false)) {
                    c3056n.resumeWith(Result.m66constructorimpl(fingerprintJSProResponse));
                    int i31 = f28396e;
                    int i32 = i31 & 37;
                    f28397f = AbstractC1704b.d(i32, ~(-(-((i31 ^ 37) | i32))), 1, 128);
                }
                int i33 = f28397f;
                int i34 = ((i33 ^ 121) | (i33 & 121)) << 1;
                int i35 = -(((~i33) & 121) | (i33 & (-122)));
                f28396e = ((i34 ^ i35) + ((i35 & i34) << 1)) % 128;
                return null;
            }

            public static int component9() {
                int i10 = f28398g;
                int i11 = i10 % 9415933;
                f28398g = i10 + 1;
                if (i11 != 0) {
                    return f28399h;
                }
                int myTid = Process.myTid();
                f28399h = myTid;
                return myTid;
            }

            @Override // kotlin.jvm.functions.Function1
            public final /* synthetic */ Unit invoke(FingerprintJSProResponse fingerprintJSProResponse) {
                return a(new Object[]{this, fingerprintJSProResponse}, D1.a(), 1608225466, D1.a(), -1608225466, D1.a(), D1.a());
            }
        };
        Y2 y22 = new Y2(atomicBoolean, c3056n);
        int i10 = f27881d;
        f27882e = ((i10 & 5) + (i10 | 5)) % 128;
        n(new Object[]{this, function1, num, map, str, y22}, H3.component9(), H3.component9(), H3.component9(), H3.component9(), -1370639029, 1370639035);
        int i11 = f27881d;
        int i12 = i11 & 101;
        f27882e = ((((i11 ^ 101) | i12) << 1) - ((i11 | 101) & (~i12))) % 128;
        Object r5 = c3056n.r();
        if (r5 == Bj.h.getCOROUTINE_SUSPENDED()) {
            int i13 = f27881d;
            int i14 = i13 & 85;
            int i15 = (i13 ^ 85) | i14;
            int i16 = (i14 ^ i15) + ((i15 & i14) << 1);
            f27882e = i16 % 128;
            if (i16 % 2 == 0) {
                A2.k.Q(continuation);
                throw null;
            }
            A2.k.Q(continuation);
            f27881d = (f27882e + 125) % 128;
        }
        int i17 = f27881d;
        int i18 = i17 & 77;
        f27882e = AbstractC1704b.d(i18, ~(-(-((i17 ^ 77) | i18))), 1, 128);
        return r5;
    }
}
