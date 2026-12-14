package com.fingerprintjs.android.fpjs_pro_internal;

import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.hardware.SensorManager;
import android.os.Process;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.fingerprintjs.android.fpjs_pro.Error;
import com.fingerprintjs.android.fpjs_pro.FingerprintJSProResponse;
import com.fingerprintjs.android.fpjs_pro.tools.threading.SafeWithTimeoutProContext;
import com.fingerprintjs.android.fpjs_pro_internal.V2;
import com.google.android.gms.location.LocationRequest;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import java.lang.reflect.Method;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u0000H\u000b¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lcom/fingerprintjs/android/fpjs_pro/tools/threading/SafeWithTimeoutProContext;", "Lcom/fingerprintjs/android/fpjs_pro_internal/N14263A23323;", "Lcom/fingerprintjs/android/fpjs_pro/FingerprintJSProResponse;", "Lcom/fingerprintjs/android/fpjs_pro/Error;", "component5", "(Lcom/fingerprintjs/android/fpjs_pro/tools/threading/SafeWithTimeoutProContext;)Lcom/fingerprintjs/android/fpjs_pro_internal/N14263A23323;"}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
final class L3 extends Lambda implements Function1<SafeWithTimeoutProContext, N14263A23323<? extends FingerprintJSProResponse, ? extends Error>> {

    /* renamed from: h, reason: collision with root package name */
    public static int f27246h = 0;

    /* renamed from: i, reason: collision with root package name */
    public static int f27247i = 1;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ M3 f27248c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Map f27249d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f27250e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ bp f27251f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ N2 f27252g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public L3(M3 m32, Map map, String str, bp bpVar, N2 n22) {
        super(1);
        this.f27248c = m32;
        this.f27249d = map;
        this.f27250e = str;
        this.f27251f = bpVar;
        this.f27252g = n22;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Object a(Object[] objArr, int i10, int i11, int i12, int i13, int i14, int i15) {
        C1932d3 c1932d3;
        Integer num;
        int i16 = ~i15;
        int i17 = ~(i16 | i14);
        int i18 = ~i14;
        int i19 = i17 | (~(i18 | i10));
        int i20 = (~(i14 | i10)) | (~((~i10) | i16 | i18));
        int i21 = i16 | i10 | i18;
        int i22 = (1887436800 * i12) + (465567744 * i13) + (i11 * 465567744) + ((-1248335539) * i21) + (1248335539 * i20) + (i19 * 1248335539) + ((-782767794) * i15) + ((1713903284 * i10) - 1228931072);
        int j10 = Re.j.j(i12, -853422242, (1362283521 * i13) + i10 + i15 + i11);
        if (Re.j.k(j10, 791674880, ((-747618338) * i12) + (1172694977 * i13) + (722869185 * i11) + (i21 * 525) + (i20 * (-525)) + (i19 * (-525)) + (i15 * 722869710) + ((i10 * 722868660) - 41817558), 751828992, ((-1154482176) * j10) + i22) == 1) {
            L3 l32 = (L3) objArr[0];
            Object obj = objArr[1];
            f27247i = (f27246h + 9) % 128;
            N14263A23323 n14263a23323 = (N14263A23323) a(new Object[]{l32, (SafeWithTimeoutProContext) obj}, 1517717104, C1959j0.a(), C1959j0.a(), C1959j0.a(), C1959j0.a(), -1517717104);
            int i23 = f27246h;
            int i24 = i23 ^ 35;
            int i25 = (i23 & 35) << 1;
            f27247i = ((i24 ^ i25) + ((i25 & i24) << 1)) % 128;
            return n14263a23323;
        }
        L3 l33 = (L3) objArr[0];
        SafeWithTimeoutProContext safeWithTimeoutProContext = (SafeWithTimeoutProContext) objArr[1];
        int i26 = f27247i;
        int i27 = (i26 & (-80)) | ((~i26) & 79);
        int i28 = -(-((i26 & 79) << 1));
        f27246h = ((i27 ^ i28) + ((i28 & i27) << 1)) % 128;
        M3 m32 = l33.f27248c;
        final N2 n22 = l33.f27252g;
        final X x10 = (X) M3.a(new Object[]{m32}, J3.setPivotYN16904(), J3.setPivotYN16904(), J3.setPivotYN16904(), J3.setPivotYN16904(), -393629498, 393629503);
        C1932d3 c1932d32 = x10.f27843d;
        N14263A23323 a2 = ((az) x10.f27841b).a(x10.f27844e.vD14832N6715());
        if (a2 instanceof component8) {
            a2 = x10.f27842c.a((byte[]) ((component8) a2).component9, c1932d32);
        } else if (!(a2 instanceof setTopP6481)) {
            throw new NoWhenBranchMatchedException();
        }
        if (a2 instanceof component8) {
            a2 = new component8(((A1) ((component8) a2).component9).f26942a);
        } else if (!(a2 instanceof setTopP6481)) {
            throw new NoWhenBranchMatchedException();
        }
        if (a2 instanceof component8) {
            c1932d3 = ((component8) a2).component9;
        } else {
            c1932d3 = c1932d32;
            if (!(a2 instanceof setTopP6481)) {
                throw new NoWhenBranchMatchedException();
            }
        }
        C1932d3 c1932d33 = c1932d3;
        try {
            Object[] objArr2 = {new Function0<Unit>() { // from class: com.fingerprintjs.android.fpjs_pro_internal.K5264$5

                /* renamed from: d, reason: collision with root package name */
                public static final long f27227d;

                /* renamed from: e, reason: collision with root package name */
                public static int f27228e;

                /* renamed from: f, reason: collision with root package name */
                public static int f27229f;

                /* renamed from: g, reason: collision with root package name */
                public static int f27230g;

                /* renamed from: h, reason: collision with root package name */
                public static int f27231h;

                /* renamed from: i, reason: collision with root package name */
                public static final byte[] f27232i = null;

                static {
                    e();
                    f27230g = 0;
                    f27231h = 1;
                    f27228e = 0;
                    f27229f = 1;
                    f27227d = -3146634995635898145L;
                }

                {
                    super(0);
                }

                /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
                /* JADX WARN: Removed duplicated region for block: B:7:0x001e  */
                /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0024 -> B:4:0x002b). Please report as a decompilation issue!!! */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public static java.lang.String a(byte r6, int r7, short r8) {
                    /*
                        int r7 = r7 * 4
                        int r7 = r7 + 4
                        int r8 = 113 - r8
                        int r6 = r6 * 3
                        int r0 = r6 + 1
                        byte[] r0 = new byte[r0]
                        byte[] r1 = com.fingerprintjs.android.fpjs_pro_internal.K5264$5.f27232i
                        r2 = 0
                        if (r1 != 0) goto L15
                        r4 = r8
                        r3 = r2
                        r8 = r7
                        goto L2b
                    L15:
                        r3 = r8
                        r8 = r7
                        r7 = r3
                        r3 = r2
                    L19:
                        byte r4 = (byte) r7
                        r0[r3] = r4
                        if (r3 != r6) goto L24
                        java.lang.String r6 = new java.lang.String
                        r6.<init>(r0, r2)
                        return r6
                    L24:
                        int r3 = r3 + 1
                        r4 = r1[r8]
                        r5 = r8
                        r8 = r7
                        r7 = r5
                    L2b:
                        int r7 = r7 + 1
                        int r8 = r8 + r4
                        r5 = r8
                        r8 = r7
                        r7 = r5
                        goto L19
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.fingerprintjs.android.fpjs_pro_internal.K5264$5.a(byte, int, short):java.lang.String");
                }

                public static void b(int i29, String str, Object[] objArr3) {
                    char c2;
                    char[] charArray = str.toCharArray();
                    f27231h = (f27230g + 19) % 128;
                    char[] cArr = charArray;
                    cq cqVar = new cq();
                    long j11 = f27227d;
                    long j12 = (-3215392606673943752L) ^ j11;
                    int length = cArr.length;
                    char[] cArr2 = new char[length];
                    int i30 = 4;
                    int i31 = 0;
                    int i32 = 0;
                    while (i31 < cArr.length) {
                        long j13 = j12;
                        if (((j12 >>> i31) & 1) == i29 && i32 < 4) {
                            cArr2[i32] = cArr[i31];
                        } else if (i30 < length) {
                            cArr2[i30] = cArr[i31];
                            i30++;
                            i31++;
                            j12 = j13;
                        } else {
                            cArr2[i32] = cArr[i31];
                        }
                        i32++;
                        i31++;
                        j12 = j13;
                    }
                    int i33 = 0;
                    cqVar.D8871 = 4;
                    while (true) {
                        int i34 = cqVar.D8871;
                        if (i34 >= length) {
                            String str2 = new String(cArr2, 4, length - 4);
                            f27230g = (f27231h + 45) % 128;
                            objArr3[0] = str2;
                            return;
                        }
                        f27231h = (f27230g + 125) % 128;
                        int i35 = i34 - 4;
                        cqVar.component9 = i35;
                        long j14 = cArr2[i34] ^ cArr2[i34 % 4];
                        long j15 = i35;
                        try {
                            Object[] objArr4 = new Object[3];
                            objArr4[2] = Long.valueOf(j11);
                            objArr4[1] = Long.valueOf(j15);
                            objArr4[i33] = Long.valueOf(j14);
                            Object D8871 = uH18377.D8871(-1822649204);
                            if (D8871 == null) {
                                int i36 = i33;
                                int argb = 52 - Color.argb(i36, i36, i36, i36);
                                int alpha = 2227 - Color.alpha(i36);
                                char packedPositionChild = (char) (ExpandableListView.getPackedPositionChild(0L) + 16953);
                                byte b7 = (byte) i36;
                                byte b8 = b7;
                                c2 = 1;
                                String a10 = a(b8, b7, b8);
                                Class cls = Long.TYPE;
                                D8871 = uH18377.setPivotYN16904(argb, alpha, packedPositionChild, 1290221145, false, a10, new Class[]{cls, cls, cls});
                            } else {
                                c2 = 1;
                            }
                            cArr2[i34] = ((Character) ((Method) D8871).invoke(null, objArr4)).charValue();
                            Object[] objArr5 = new Object[2];
                            objArr5[c2] = cqVar;
                            objArr5[0] = cqVar;
                            Object D88712 = uH18377.D8871(-773060065);
                            if (D88712 == null) {
                                byte b10 = (byte) 0;
                                byte b11 = b10;
                                D88712 = uH18377.setPivotYN16904(View.combineMeasuredStates(0, 0) + 52, 2951 - (ViewConfiguration.getLongPressTimeout() >> 16), (char) View.combineMeasuredStates(0, 0), 240625866, false, a(b11, b10, (byte) (b11 + 1)), new Class[]{Object.class, Object.class});
                            }
                            ((Method) D88712).invoke(null, objArr5);
                            i33 = 0;
                        } catch (Throwable th2) {
                            Throwable cause = th2.getCause();
                            if (cause == null) {
                                throw th2;
                            }
                            throw cause;
                        }
                    }
                }

                public static void e() {
                    f27232i = new byte[]{5, 60, 31, -109};
                }

                public static void setPivotYN16904(long j11, long j12) {
                    long j13 = j11 ^ (j12 << 32);
                    af.class.getField("a").get(null);
                    int i29 = (f27229f + 69) % 128;
                    f27228e = i29;
                    f27229f = (i29 + 107) % 128;
                    try {
                        Object[] objArr3 = {Long.valueOf(j13)};
                        Object[] objArr4 = new Object[1];
                        b((ViewConfiguration.getScrollFriction() > BitmapDescriptorFactory.HUE_RED ? 1 : (ViewConfiguration.getScrollFriction() == BitmapDescriptorFactory.HUE_RED ? 0 : -1)), "ྤ괷䙋࿒횱橜뇩ᦜ\ue05d웻ꅇ", objArr4);
                        Method method = Long.class.getMethod((String) objArr4[0], Long.TYPE);
                        method.setAccessible(true);
                        Object invoke = method.invoke(null, objArr3);
                        Object obj2 = ae.class.getField("INSTANCE").get(null);
                        Method method2 = ae.class.getMethod("D8871", null);
                        method2.setAccessible(true);
                        Object invoke2 = method2.invoke(obj2, null);
                        Object[] objArr5 = new Object[1];
                        b(View.MeasureSpec.makeMeasureSpec(0, 0) + 1, "ꞟ᭧\ue986Ɪ悴䥍Ṽ", objArr5);
                        Object[] objArr6 = {(String) objArr5[0], invoke};
                        Object[] objArr7 = new Object[1];
                        b(1 - (ViewConfiguration.getLongPressTimeout() >> 16), "\u0cd7\ufae4벨ಧ腶ᢂ䬒", objArr7);
                        Method method3 = Map.class.getMethod((String) objArr7[0], Object.class, Object.class);
                        method3.setAccessible(true);
                        method3.invoke(invoke2, objArr6);
                    } catch (Throwable th2) {
                        Throwable cause = th2.getCause();
                        if (cause == null) {
                            throw th2;
                        }
                        throw cause;
                    }
                }

                /* JADX WARN: Multi-variable type inference failed */
                public final void d() {
                    f27228e = (f27229f + 63) % 128;
                    X x11 = X.this;
                    Object obj2 = x11.f27840a;
                    try {
                        Object D8871 = uH18377.D8871(-1887110506);
                        if (D8871 == null) {
                            D8871 = uH18377.setPivotYN16904(65 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), (-1) - Process.getGidForName(""), (char) ExpandableListView.getPackedPositionGroup(0L), 1346328643, false, "D8871", new Class[0]);
                        }
                        Object invoke = ((Method) D8871).invoke(obj2, null);
                        if (invoke instanceof component8) {
                            byte[] bArr = (byte[]) ((component8) invoke).component9;
                            N14263A23323 a10 = x11.f27842c.a(bArr, x11.f27843d);
                            if (a10 instanceof component8) {
                                invoke = new component8(new Pair((A1) ((component8) a10).component9, bArr));
                            } else {
                                if (!(a10 instanceof setTopP6481)) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                f27228e = (f27229f + 65) % 128;
                                invoke = a10;
                            }
                        } else {
                            if (!(invoke instanceof setTopP6481)) {
                                throw new NoWhenBranchMatchedException();
                            }
                            f27228e = (f27229f + 37) % 128;
                        }
                        if (invoke instanceof component8) {
                            int i29 = f27229f + 83;
                            f27228e = i29 % 128;
                            if (i29 % 2 != 0) {
                                V2 v22 = ((A1) ((Pair) ((component8) invoke).component9).getFirst()).f26943b;
                                throw null;
                            }
                            component8 component8Var = (component8) invoke;
                            if (!(((A1) ((Pair) component8Var.component9).getFirst()).f26943b instanceof V2.a)) {
                                int i30 = getContextMenuInfoA21117.f28117d;
                                int i31 = i30 + 51;
                                getContextMenuInfoA21117.f28116c = i31 % 128;
                                if (i31 % 2 != 0) {
                                    throw null;
                                }
                                getContextMenuInfoA21117.f28116c = (i30 + 21) % 128;
                                setTopP6481 settopp6481 = new setTopP6481(new Exception(""));
                                f27228e = (f27229f + LocationRequest.PRIORITY_NO_POWER) % 128;
                                invoke = settopp6481;
                            }
                        } else {
                            if (!(invoke instanceof setTopP6481)) {
                                throw new NoWhenBranchMatchedException();
                            }
                            f27228e = (f27229f + 37) % 128;
                        }
                        if (invoke instanceof component8) {
                            Pair pair = (Pair) ((component8) invoke).component9;
                            Z0 z02 = x11.f27841b;
                            az azVar = (az) z02;
                            azVar.b(x11.f27844e.vD14832N6715(), (byte[]) pair.getSecond());
                        }
                    } catch (Throwable th2) {
                        Throwable cause = th2.getCause();
                        if (cause == null) {
                            throw th2;
                        }
                        throw cause;
                    }
                }

                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ Unit invoke() {
                    int i29 = f27228e + 115;
                    f27229f = i29 % 128;
                    int i30 = i29 % 2;
                    d();
                    if (i30 != 0) {
                        return Unit.INSTANCE;
                    }
                    Unit unit = Unit.INSTANCE;
                    throw null;
                }
            }};
            Object e10 = am.e(438988851);
            if (e10 == null) {
                e10 = am.c((char) (ViewConfiguration.getTouchSlop() >> 8), 52 - (ViewConfiguration.getEdgeSlop() >> 16), Drawable.resolveOpacity(0, 0) + 584, 333035925, "component9", new Class[]{Function0.class});
            }
            ((Method) e10).invoke(null, objArr2);
            Object a10 = M3.a(new Object[]{m32}, J3.setPivotYN16904(), J3.setPivotYN16904(), J3.setPivotYN16904(), J3.setPivotYN16904(), -2066565752, 2066565756);
            E e11 = (E) M3.a(new Object[]{m32}, J3.setPivotYN16904(), J3.setPivotYN16904(), J3.setPivotYN16904(), J3.setPivotYN16904(), -1047382510, 1047382512);
            e11.getClass();
            C1932d3 c1932d34 = e11.f27070k;
            W2.o oVar = e11.f27060a;
            Ve.a aVar = e11.f27061b;
            C1932d3 c1932d35 = c1932d33 == null ? c1932d34 : c1932d33;
            SensorManager sensorManager = (SensorManager) aVar.f17033b;
            if (c1932d35 == null) {
                c1932d35 = (C1932d3) aVar.f17034c;
            }
            F f6 = new F(oVar, new H2(sensorManager, c1932d35), e11.f27062c, e11.f27063d, e11.f27064e, e11.f27065f, c1932d33 == null ? c1932d34 : c1932d33, e11.f27066g, e11.f27067h, e11.f27068i, e11.f27069j, e11.f27071l, e11.m, e11.n, e11.f27072o, e11.f27073p, e11.f27074q, e11.f27075r, e11.f27076s, e11.f27077t, e11.u, e11.f27078v, e11.f27079w, e11.f27080x, e11.f27081y, e11.f27082z, e11.f27057A, e11.f27058B, e11.f27059C, null);
            Map map = l33.f27249d;
            String str = l33.f27250e;
            Long pivotYN16904 = l33.f27251f.setPivotYN16904();
            if (pivotYN16904 != null) {
                int i29 = f27247i;
                f27246h = (((i29 & 10) + (i29 | 10)) - 1) % 128;
                num = bl.component5(pivotYN16904.longValue());
                int i30 = f27246h;
                f27247i = (((i30 | 117) << 1) - (i30 ^ 117)) % 128;
            } else {
                int i31 = f27247i;
                int i32 = i31 & 91;
                int i33 = (i31 | 91) & (~i32);
                int i34 = -(-(i32 << 1));
                f27246h = (((i33 | i34) << 1) - (i33 ^ i34)) % 128;
                num = null;
            }
            try {
                Object[] objArr3 = {f6, map, str, num, new I3(n22), new J3(n22), new Function1<Integer, Unit>() { // from class: com.fingerprintjs.android.fpjs_pro_internal.zI26963$5$2

                    /* renamed from: d, reason: collision with root package name */
                    public static int f28564d;

                    /* renamed from: e, reason: collision with root package name */
                    public static int f28565e;

                    {
                        super(1);
                    }

                    public static /* synthetic */ Object a(Object[] objArr4, int i35, int i36, int i37, int i38, int i39, int i40) {
                        int i41 = ~i36;
                        int i42 = ~(i41 | i40);
                        int i43 = ~i38;
                        int i44 = ~(i43 | i40);
                        int i45 = i42 | i44;
                        int i46 = ~i40;
                        int i47 = ~(i46 | i36);
                        int i48 = (~(i38 | i41)) | i47 | i44;
                        int i49 = (~(i46 | i43)) | i47 | (~(i43 | i36));
                        int i50 = (-1647181824) * i35;
                        int i51 = (606601216 * i39) + (1313472512 * i37) + i50 + (768614067 * i49) + (i48 * 768614067) + ((-1537228134) * i45) + ((-878567756) * i36) + ((1110557339 * i40) - 760807424);
                        int j11 = Re.j.j(i39, 2055044340, ((-954185507) * i37) + i40 + i36 + i35);
                        if (Re.j.k(j11, 572063744, (i39 * 1594648204) + (i37 * 826674179) + (i35 * 1290136159) + (i49 * 621) + (i48 * 621) + (i45 * (-1242)) + (i36 * 1290136780) + (i40 * 1290134917) + 267690129, 607715328, ((-1232666624) * j11) + i51) != 1) {
                            a(new Object[]{(zI26963$5$2) objArr4[0], Integer.valueOf(((Number) objArr4[1]).intValue())}, Ve.a.c(), 1163797619, Ve.a.c(), Ve.a.c(), Ve.a.c(), -1163797618);
                            return Unit.INSTANCE;
                        }
                        zI26963$5$2 zi26963_5_2 = (zI26963$5$2) objArr4[0];
                        N2.this.f27296d = ((Number) objArr4[1]).intValue();
                        N2.this.f27300h = AbstractC1940f1.e();
                        return null;
                    }

                    public static int vD14832N6715() {
                        int i35 = f28564d;
                        int i36 = i35 % 8850048;
                        f28564d = i35 + 1;
                        if (i36 != 0) {
                            return f28565e;
                        }
                        int elapsedCpuTime = (int) Process.getElapsedCpuTime();
                        f28565e = elapsedCpuTime;
                        return elapsedCpuTime;
                    }

                    /* JADX WARN: Type inference failed for: r8v1, types: [java.lang.Object, kotlin.Unit] */
                    @Override // kotlin.jvm.functions.Function1
                    public final /* synthetic */ Unit invoke(Integer num2) {
                        return a(new Object[]{this, num2}, Ve.a.c(), 597668437, Ve.a.c(), Ve.a.c(), Ve.a.c(), -597668437);
                    }
                }, new K3(n22)};
                Object D8871 = uH18377.D8871(-496432458);
                if (D8871 == null) {
                    D8871 = uH18377.setPivotYN16904((ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 62, (Process.myPid() >> 22) + 139, (char) (TextUtils.indexOf("", "", 0) + 5333), 1037215843, false, "component9", new Class[]{getEntries.class, Map.class, String.class, Integer.class, Function0.class, Function0.class, Function1.class, Function1.class});
                }
                Object invoke = ((Method) D8871).invoke(a10, objArr3);
                if (invoke instanceof setTopP6481) {
                    int i35 = f27247i;
                    int i36 = ((i35 ^ 119) | (i35 & 119)) << 1;
                    int i37 = -(((~i35) & 119) | (i35 & (-120)));
                    int i38 = ((i36 | i37) << 1) - (i37 ^ i36);
                    f27246h = i38 % 128;
                    if (i38 % 2 != 0) {
                        Error error = (Error) ((setTopP6481) invoke).vD14832N6715;
                        ((F1) ((InterfaceC2017x) M3.a(new Object[]{m32}, J3.setPivotYN16904(), J3.setPivotYN16904(), J3.setPivotYN16904(), J3.setPivotYN16904(), 686520712, -686520712))).a(safeWithTimeoutProContext, A.B.B("Error: ", error.f26870b, " Request ID: ", error.f26869a));
                        throw null;
                    }
                    Error error2 = (Error) ((setTopP6481) invoke).vD14832N6715;
                    ((F1) ((InterfaceC2017x) M3.a(new Object[]{m32}, J3.setPivotYN16904(), J3.setPivotYN16904(), J3.setPivotYN16904(), J3.setPivotYN16904(), 686520712, -686520712))).a(safeWithTimeoutProContext, A.B.B("Error: ", error2.f26870b, " Request ID: ", error2.f26869a));
                    int i39 = f27246h;
                    int i40 = i39 & 23;
                    int i41 = -(-((i39 ^ 23) | i40));
                    f27247i = ((i40 & i41) + (i41 | i40)) % 128;
                }
                int i42 = f27246h;
                f27247i = (((i42 | 65) << 1) - (i42 ^ 65)) % 128;
                return invoke;
            } catch (Throwable th2) {
                Throwable cause = th2.getCause();
                if (cause != null) {
                    throw cause;
                }
                throw th2;
            }
        } catch (Throwable th3) {
            Throwable cause2 = th3.getCause();
            if (cause2 != null) {
                throw cause2;
            }
            throw th3;
        }
    }

    /* JADX WARN: Type inference failed for: r8v1, types: [com.fingerprintjs.android.fpjs_pro_internal.N14263A23323<? extends com.fingerprintjs.android.fpjs_pro.FingerprintJSProResponse, ? extends com.fingerprintjs.android.fpjs_pro.Error>, java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ N14263A23323<? extends FingerprintJSProResponse, ? extends Error> invoke(SafeWithTimeoutProContext safeWithTimeoutProContext) {
        int a2 = C1959j0.a();
        return a(new Object[]{this, safeWithTimeoutProContext}, -1696111129, C1959j0.a(), C1959j0.a(), C1959j0.a(), a2, 1696111130);
    }
}
