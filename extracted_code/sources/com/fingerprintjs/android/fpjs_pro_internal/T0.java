package com.fingerprintjs.android.fpjs_pro_internal;

import android.content.Context;
import android.graphics.Color;
import android.media.AudioTrack;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.fingerprintjs.android.fpjs_pro_internal.S0;
import com.fingerprintjs.android.fpjs_pro_internal.ax$component9;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import java.lang.reflect.Method;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class T0 {

    /* renamed from: c, reason: collision with root package name */
    public static int f27788c = 0;

    /* renamed from: d, reason: collision with root package name */
    public static int f27789d = 1;

    /* renamed from: a, reason: collision with root package name */
    public final Context f27790a;

    /* renamed from: b, reason: collision with root package name */
    public final ConnectivityManager f27791b;

    public T0(Context context, ConnectivityManager connectivityManager) {
        this.f27790a = context;
        this.f27791b = connectivityManager;
    }

    public static final /* synthetic */ ConnectivityManager a(T0 t02) {
        int i10 = f27788c;
        f27789d = (i10 + 27) % 128;
        ConnectivityManager connectivityManager = t02.f27791b;
        int i11 = i10 + 73;
        f27789d = i11 % 128;
        if (i11 % 2 != 0) {
            return connectivityManager;
        }
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object c(Object[] objArr, int i10, int i11, int i12, int i13, int i14, int i15) {
        int i16 = ~i10;
        int i17 = ~i14;
        int i18 = (~((~i11) | i17)) | i16;
        int i19 = i10 | i17;
        int i20 = (~(i11 | i16 | i17)) | (~(i14 | i10));
        int i21 = ((-895483904) * i13) + ((-243269632) * i12) + ((-1205862400) * i15) + (1605645861 * i20) + (1083675574 * i19) + (i18 * 1605645861) + (2005429323 * i10) + ((1483459036 * i14) - 1284505600);
        int j10 = Re.j.j(i13, -609071723, (2049387148 * i12) + i14 + i10 + i15);
        if (Re.j.k(j10, 2020605952, (i13 * 126640917) + (i12 * (-616405876)) + (i15 * 335896449) + (i20 * 933) + (i19 * (-1866)) + (i18 * 933) + (i10 * 335898315) + ((i14 * 335895516) - 1139737737), -544210944, ((-1334837248) * j10) + i21) != 1) {
            T0 t02 = (T0) objArr[0];
            int i22 = f27788c;
            f27789d = (i22 + 29) % 128;
            Context context = t02.f27790a;
            int i23 = i22 + 123;
            f27789d = i23 % 128;
            if (i23 % 2 == 0) {
                int i24 = 77 / 0;
            }
            return context;
        }
        final T0 t03 = (T0) objArr[0];
        try {
            Object[] objArr2 = {0L, new Function0<N14263A23323<? extends Boolean, ? extends S0.a>>() { // from class: com.fingerprintjs.android.fpjs_pro_internal.ax$5

                /* renamed from: d, reason: collision with root package name */
                public static final char[] f27913d;

                /* renamed from: e, reason: collision with root package name */
                public static final char f27914e;

                /* renamed from: f, reason: collision with root package name */
                public static int f27915f;

                /* renamed from: g, reason: collision with root package name */
                public static int f27916g;

                /* renamed from: h, reason: collision with root package name */
                public static int f27917h;

                /* renamed from: i, reason: collision with root package name */
                public static int f27918i;

                /* renamed from: j, reason: collision with root package name */
                public static final byte[] f27919j = null;

                static {
                    e();
                    f27917h = 0;
                    f27918i = 1;
                    f27915f = 0;
                    f27916g = 1;
                    f27913d = new char[]{53361, 53348, 53358, 53347, 53359, 53363, 53322, 53357, 53297, 53353, 53360, 53356, 53303, 53308, 53344, 53365};
                    f27914e = (char) 58779;
                }

                {
                    super(0);
                }

                /* JADX WARN: Removed duplicated region for block: B:10:0x0028  */
                /* JADX WARN: Removed duplicated region for block: B:7:0x0022  */
                /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0028 -> B:4:0x002a). Please report as a decompilation issue!!! */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public static java.lang.String a(byte r5, int r6, short r7) {
                    /*
                        int r7 = r7 * 3
                        int r7 = 4 - r7
                        int r6 = r6 * 7
                        int r6 = r6 + 107
                        int r5 = r5 * 3
                        int r0 = r5 + 1
                        byte[] r0 = new byte[r0]
                        r1 = 0
                        byte[] r2 = com.fingerprintjs.android.fpjs_pro_internal.ax$5.f27919j
                        if (r2 != 0) goto L17
                        r3 = r5
                        r6 = r7
                        r4 = r1
                        goto L2a
                    L17:
                        r3 = r7
                        r7 = r6
                        r6 = r3
                        r3 = r1
                    L1b:
                        byte r4 = (byte) r7
                        r0[r3] = r4
                        int r4 = r3 + 1
                        if (r3 != r5) goto L28
                        java.lang.String r5 = new java.lang.String
                        r5.<init>(r0, r1)
                        return r5
                    L28:
                        r3 = r2[r6]
                    L2a:
                        int r7 = r7 + r3
                        int r6 = r6 + 1
                        r3 = r4
                        goto L1b
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.fingerprintjs.android.fpjs_pro_internal.ax$5.a(byte, int, short):java.lang.String");
                }

                public static void b(byte b7, int i25, String str, Object[] objArr3) {
                    int i26;
                    boolean z5;
                    char c2;
                    char c4;
                    char c10;
                    char c11;
                    int i27 = f27918i + 91;
                    f27917h = i27 % 128;
                    char c12 = 2;
                    if (i27 % 2 != 0) {
                        throw null;
                    }
                    char[] charArray = str.toCharArray();
                    cw cwVar = new cw();
                    Class cls = Integer.TYPE;
                    char[] cArr = f27913d;
                    if (cArr != null) {
                        int length = cArr.length;
                        char[] cArr2 = new char[length];
                        int i28 = 0;
                        while (i28 < length) {
                            int i29 = f27918i + 23;
                            char c13 = c12;
                            f27917h = i29 % 128;
                            if (i29 % 2 != 0) {
                                try {
                                    Object[] objArr4 = {Integer.valueOf(cArr[i28])};
                                    Object D8871 = uH18377.D8871(-565706497);
                                    if (D8871 == null) {
                                        D8871 = uH18377.setPivotYN16904(52 - KeyEvent.getDeadChar(0, 0), 795 - TextUtils.lastIndexOf("", '0', 0), (char) (40768 - TextUtils.indexOf((CharSequence) "", '0', 0)), 32743978, false, "n", new Class[]{cls});
                                    }
                                    cArr2[i28] = ((Character) ((Method) D8871).invoke(null, objArr4)).charValue();
                                    i28 >>>= 1;
                                } catch (Throwable th2) {
                                    Throwable cause = th2.getCause();
                                    if (cause == null) {
                                        throw th2;
                                    }
                                    throw cause;
                                }
                            } else {
                                Object[] objArr5 = {Integer.valueOf(cArr[i28])};
                                Object D88712 = uH18377.D8871(-565706497);
                                if (D88712 == null) {
                                    D88712 = uH18377.setPivotYN16904(52 - (ViewConfiguration.getEdgeSlop() >> 16), 797 - (AudioTrack.getMaxVolume() > BitmapDescriptorFactory.HUE_RED ? 1 : (AudioTrack.getMaxVolume() == BitmapDescriptorFactory.HUE_RED ? 0 : -1)), (char) ((ViewConfiguration.getScrollBarFadeDuration() >> 16) + 40769), 32743978, false, "n", new Class[]{cls});
                                }
                                cArr2[i28] = ((Character) ((Method) D88712).invoke(null, objArr5)).charValue();
                                i28++;
                            }
                            c12 = c13;
                        }
                        cArr = cArr2;
                    }
                    char c14 = c12;
                    Object[] objArr6 = {Integer.valueOf(f27914e)};
                    Object D88713 = uH18377.D8871(-565706497);
                    if (D88713 == null) {
                        D88713 = uH18377.setPivotYN16904(52 - (ViewConfiguration.getJumpTapTimeout() >> 16), 796 - KeyEvent.keyCodeFromString(""), (char) (40768 - TextUtils.lastIndexOf("", '0', 0)), 32743978, false, "n", new Class[]{cls});
                    }
                    char charValue = ((Character) ((Method) D88713).invoke(null, objArr6)).charValue();
                    char[] cArr3 = new char[i25];
                    if (i25 % 2 != 0) {
                        i26 = i25 - 1;
                        cArr3[i26] = (char) (charArray[i26] - b7);
                    } else {
                        i26 = i25;
                    }
                    boolean z6 = true;
                    if (i26 > 1) {
                        cwVar.vD14832N6715 = 0;
                        while (true) {
                            int i30 = cwVar.vD14832N6715;
                            if (i30 >= i26) {
                                break;
                            }
                            char c15 = charArray[i30];
                            cwVar.setPivotYN16904 = c15;
                            int i31 = i30 + 1;
                            char c16 = charArray[i31];
                            cwVar.component5 = c16;
                            if (c15 == c16) {
                                int i32 = f27917h + 63;
                                z5 = z6;
                                f27918i = i32 % 128;
                                if (i32 % 2 == 0) {
                                    cArr3[i30] = (char) (c15 * b7);
                                    cArr3[i30 >> 1] = (char) (c16 >>> b7);
                                } else {
                                    cArr3[i30] = (char) (c15 - b7);
                                    cArr3[i31] = (char) (c16 - b7);
                                }
                            } else {
                                z5 = z6;
                                Object[] objArr7 = new Object[13];
                                objArr7[12] = cwVar;
                                objArr7[11] = Integer.valueOf(charValue);
                                objArr7[10] = cwVar;
                                objArr7[9] = cwVar;
                                objArr7[8] = Integer.valueOf(charValue);
                                objArr7[7] = cwVar;
                                objArr7[6] = cwVar;
                                objArr7[5] = Integer.valueOf(charValue);
                                objArr7[4] = cwVar;
                                objArr7[3] = cwVar;
                                objArr7[c14] = Integer.valueOf(charValue);
                                objArr7[z5 ? 1 : 0] = cwVar;
                                objArr7[0] = cwVar;
                                Object D88714 = uH18377.D8871(-1642583897);
                                if (D88714 == null) {
                                    int argb = Color.argb(0, 0, 0, 0) + 52;
                                    int rgb = Color.rgb(0, 0, 0) + 16778527;
                                    c2 = '\n';
                                    char resolveSizeAndState = (char) (28022 - View.resolveSizeAndState(0, 0, 0));
                                    c4 = '\t';
                                    byte b8 = (byte) 0;
                                    c10 = 7;
                                    byte b10 = b8;
                                    c11 = '\b';
                                    String a2 = a(b10, b10, b8);
                                    Class cls2 = Integer.TYPE;
                                    D88714 = uH18377.setPivotYN16904(argb, rgb, resolveSizeAndState, 1101236850, false, a2, new Class[]{Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class, Object.class, cls2, Object.class});
                                } else {
                                    c2 = '\n';
                                    c4 = '\t';
                                    c10 = 7;
                                    c11 = '\b';
                                }
                                int intValue = ((Integer) ((Method) D88714).invoke(null, objArr7)).intValue();
                                int i33 = cwVar.N14263A23323;
                                if (intValue == i33) {
                                    Object[] objArr8 = new Object[11];
                                    objArr8[c2] = cwVar;
                                    objArr8[c4] = Integer.valueOf(charValue);
                                    objArr8[c11] = cwVar;
                                    objArr8[c10] = Integer.valueOf(charValue);
                                    objArr8[6] = Integer.valueOf(charValue);
                                    objArr8[5] = cwVar;
                                    objArr8[4] = cwVar;
                                    objArr8[3] = Integer.valueOf(charValue);
                                    objArr8[c14] = Integer.valueOf(charValue);
                                    objArr8[z5 ? 1 : 0] = cwVar;
                                    objArr8[0] = cwVar;
                                    Object D88715 = uH18377.D8871(1577401522);
                                    if (D88715 == null) {
                                        int modifierMetaStateMask = ((byte) KeyEvent.getModifierMetaStateMask()) + 53;
                                        int trimmedLength = TextUtils.getTrimmedLength("") + 1467;
                                        char scrollBarSize = (char) (ViewConfiguration.getScrollBarSize() >> 8);
                                        byte b11 = (byte) 0;
                                        byte b12 = b11;
                                        String a10 = a(b12, (byte) (b12 + 1), b11);
                                        Class cls3 = Integer.TYPE;
                                        D88715 = uH18377.setPivotYN16904(modifierMetaStateMask, trimmedLength, scrollBarSize, -2118214041, false, a10, new Class[]{Object.class, Object.class, cls3, cls3, Object.class, Object.class, cls3, cls3, Object.class, cls3, Object.class});
                                    }
                                    int intValue2 = ((Integer) ((Method) D88715).invoke(null, objArr8)).intValue();
                                    int i34 = (cwVar.D8871 * charValue) + cwVar.N14263A23323;
                                    int i35 = cwVar.vD14832N6715;
                                    cArr3[i35] = cArr[intValue2];
                                    cArr3[i35 + 1] = cArr[i34];
                                } else {
                                    int i36 = cwVar.component9;
                                    int i37 = cwVar.D8871;
                                    if (i36 == i37) {
                                        f27918i = (f27917h + 115) % 128;
                                        int i38 = ((cwVar.component8 + charValue) - 1) % charValue;
                                        cwVar.component8 = i38;
                                        int i39 = ((i33 + charValue) - 1) % charValue;
                                        cwVar.N14263A23323 = i39;
                                        int i40 = (i37 * charValue) + i39;
                                        int i41 = cwVar.vD14832N6715;
                                        cArr3[i41] = cArr[(i36 * charValue) + i38];
                                        cArr3[i41 + 1] = cArr[i40];
                                    } else {
                                        int i42 = (i36 * charValue) + i33;
                                        int i43 = (i37 * charValue) + cwVar.component8;
                                        int i44 = cwVar.vD14832N6715;
                                        cArr3[i44] = cArr[i42];
                                        cArr3[i44 + 1] = cArr[i43];
                                    }
                                }
                            }
                            cwVar.vD14832N6715 += 2;
                            z6 = z5;
                        }
                    }
                    int i45 = 0;
                    while (i45 < i25) {
                        int i46 = f27918i + 103;
                        f27917h = i46 % 128;
                        if (i46 % 2 != 0) {
                            cArr3[i45] = (char) (cArr3[i45] ^ 32194);
                            i45 += 50;
                        } else {
                            cArr3[i45] = (char) (cArr3[i45] ^ 13722);
                            i45++;
                        }
                    }
                    objArr3[0] = new String(cArr3);
                }

                public static void e() {
                    f27919j = new byte[]{31, 64, 108, 58};
                }

                public static void setPivotYN16904(long j11, long j12) {
                    long j13;
                    int i25 = f27916g + 17;
                    f27915f = i25 % 128;
                    if (i25 % 2 != 0) {
                        j13 = j11 | (j12 >>> 124);
                        af.class.getField("a").get(null);
                    } else {
                        j13 = j11 ^ (j12 << 32);
                        af.class.getField("a").get(null);
                    }
                    f27916g = (f27915f + 7) % 128;
                    try {
                        Object[] objArr3 = {Long.valueOf(j13)};
                        Object[] objArr4 = new Object[1];
                        b((byte) (22 - (ViewConfiguration.getKeyRepeatDelay() >> 16)), 7 - View.resolveSize(0, 0), "\t\u0005\n\u000b\u0002\n㘒", objArr4);
                        Method method = Long.class.getMethod((String) objArr4[0], Long.TYPE);
                        method.setAccessible(true);
                        Object invoke = method.invoke(null, objArr3);
                        Object obj = ae.class.getField("INSTANCE").get(null);
                        Method method2 = ae.class.getMethod("D8871", null);
                        method2.setAccessible(true);
                        Object invoke2 = method2.invoke(obj, null);
                        Object[] objArr5 = new Object[1];
                        b((byte) ((AudioTrack.getMinVolume() > BitmapDescriptorFactory.HUE_RED ? 1 : (AudioTrack.getMinVolume() == BitmapDescriptorFactory.HUE_RED ? 0 : -1)) + 36), 3 - ((Process.getThreadPriority(0) + 20) >> 6), "\u0000\f㗇", objArr5);
                        Object[] objArr6 = {(String) objArr5[0], invoke};
                        Object[] objArr7 = new Object[1];
                        b((byte) (102 - ExpandableListView.getPackedPositionGroup(0L)), 2 - TextUtils.indexOf((CharSequence) "", '0', 0, 0), "\u000e\u000b㙔", objArr7);
                        Method method3 = Map.class.getMethod((String) objArr7[0], Object.class, Object.class);
                        method3.setAccessible(true);
                        method3.invoke(invoke2, objArr6);
                        int i26 = f27915f + 125;
                        f27916g = i26 % 128;
                        if (i26 % 2 == 0) {
                            throw null;
                        }
                    } catch (Throwable th2) {
                        Throwable cause = th2.getCause();
                        if (cause == null) {
                            throw th2;
                        }
                        throw cause;
                    }
                }

                public final N14263A23323<Boolean, S0.a> d() {
                    f27916g = (f27915f + 99) % 128;
                    T0 t04 = T0.this;
                    if (F1.b.c((Context) T0.c(new Object[]{t04}, -548505908, N2.a(), N2.a(), N2.a(), 548505908, N2.a()), "android.permission.ACCESS_NETWORK_STATE") != 0) {
                        setTopP6481 settopp6481 = new setTopP6481(S0.a.f27779a);
                        f27916g = (f27915f + 21) % 128;
                        return settopp6481;
                    }
                    ConnectivityManager a2 = T0.a(t04);
                    Intrinsics.checkNotNull(a2);
                    Network activeNetwork = a2.getActiveNetwork();
                    Intrinsics.checkNotNull(activeNetwork);
                    NetworkCapabilities networkCapabilities = T0.a(t04).getNetworkCapabilities(activeNetwork);
                    Intrinsics.checkNotNull(networkCapabilities);
                    component8 component8Var = new component8(Boolean.valueOf(networkCapabilities.hasTransport(4)));
                    int i25 = f27915f + 33;
                    f27916g = i25 % 128;
                    if (i25 % 2 != 0) {
                        return component8Var;
                    }
                    throw null;
                }

                @Override // kotlin.jvm.functions.Function0
                public final /* synthetic */ N14263A23323<? extends Boolean, ? extends S0.a> invoke() {
                    f27916g = (f27915f + 7) % 128;
                    N14263A23323<Boolean, S0.a> d7 = d();
                    f27915f = (f27916g + 43) % 128;
                    return d7;
                }
            }, 1, null};
            Object e10 = am.e(853678683);
            if (e10 == null) {
                e10 = am.c((char) (View.MeasureSpec.getMode(0) + 40619), (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 52, ((byte) KeyEvent.getModifierMetaStateMask()) + 223, 991024125, "component5", new Class[]{Long.TYPE, Function0.class, Integer.TYPE, Object.class});
            }
            N14263A23323 n14263a23323 = (N14263A23323) ((Method) e10).invoke(null, objArr2);
            if (n14263a23323 instanceof component8) {
                int i25 = f27789d;
                f27788c = ((i25 ^ 109) + ((i25 & 109) << 1)) % 128;
            } else {
                if (!(n14263a23323 instanceof setTopP6481)) {
                    throw new NoWhenBranchMatchedException();
                }
                n14263a23323 = new setTopP6481(S0.b.f27780a);
            }
            N14263A23323 D8871 = bk.D8871(n14263a23323);
            f27789d = (f27788c + 1) % 128;
            return D8871;
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final N14263A23323 b() {
        try {
            Object[] objArr = {0L, new R0(this), 1, null};
            Object e10 = am.e(853678683);
            if (e10 == null) {
                e10 = am.c((char) (40620 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1))), 51 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)), (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 221, 991024125, "component5", new Class[]{Long.TYPE, Function0.class, Integer.TYPE, Object.class});
            }
            N14263A23323 n14263a23323 = (N14263A23323) ((Method) e10).invoke(null, objArr);
            if (n14263a23323 instanceof component8) {
                int i10 = f27789d + 121;
                f27788c = i10 % 128;
                if (i10 % 2 != 0) {
                    throw null;
                }
            } else {
                if (!(n14263a23323 instanceof setTopP6481)) {
                    throw new NoWhenBranchMatchedException();
                }
                n14263a23323 = new setTopP6481(ax$component9.a.f27923c);
            }
            N14263A23323 D8871 = bk.D8871(n14263a23323);
            int i11 = f27788c;
            f27789d = ((i11 ^ 113) + ((i11 & 113) << 1)) % 128;
            return D8871;
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th2;
        }
    }
}
