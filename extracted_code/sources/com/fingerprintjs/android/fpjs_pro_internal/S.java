package com.fingerprintjs.android.fpjs_pro_internal;

import android.app.ActivityManager;
import android.content.ContentResolver;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.hardware.SensorManager;
import android.hardware.input.InputManager;
import android.os.Process;
import android.os.StatFs;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import java.lang.reflect.Method;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.functions.Function0;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\bÀ\u0002\u0018\u00002\u00020\u0001"}, d2 = {"Lcom/fingerprintjs/android/fpjs_pro_internal/S;", ""}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class S {

    /* renamed from: a, reason: collision with root package name */
    public static final S f27776a = new S();

    /* renamed from: b, reason: collision with root package name */
    public static int f27777b = 0;

    /* renamed from: c, reason: collision with root package name */
    public static int f27778c = 1;

    public static Object a(Object[] objArr, int i10, int i11, int i12, int i13, int i14, int i15) {
        char c2;
        char c4;
        char c10;
        int i16 = ~i14;
        int i17 = ~i15;
        int i18 = ~i10;
        int i19 = (~(i17 | i18)) | i16;
        int i20 = ~(i17 | i14 | i10);
        int i21 = (~(i10 | i14)) | (~(i16 | i18)) | i17;
        int j10 = Re.j.j(i12, -2108786386, ((-1422066268) * i11) + i14 + i15 + i13);
        int k10 = Re.j.k(j10, 166461440, (i12 * (-1016611666)) + (692483748 * i11) + (793896001 * i13) + (i21 * 261) + (i20 * (-261)) + (i19 * (-261)) + (i15 * 793896262) + (i14 * 793895740) + 1353643607, 1997799424, (518782976 * j10) + (1722810368 * i12) + ((-1298137088) * i11) + (1516765184 * i13) + ((-1194288187) * i21) + (1194288187 * i20) + (i19 * 1194288187) + (322476998 * i15) + ((-1583913924) * i14) + 967573504);
        try {
            if (k10 == 1) {
                Object[] objArr2 = {0L, r2, r2, new M((Context) objArr[0]), 7, null};
                Boolean bool = Boolean.FALSE;
                Object e10 = am.e(373658851);
                if (e10 == null) {
                    char alpha = (char) Color.alpha(0);
                    int doubleTapTimeout = 52 - (ViewConfiguration.getDoubleTapTimeout() >> 16);
                    int minimumFlingVelocity = (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 904;
                    Class cls = Long.TYPE;
                    Class cls2 = Boolean.TYPE;
                    e10 = am.c(alpha, doubleTapTimeout, minimumFlingVelocity, 532045125, "D8871", new Class[]{cls, cls2, cls2, Function0.class, Integer.TYPE, Object.class});
                }
                Object invoke = ((Method) e10).invoke(null, objArr2);
                return new C1970l1((InputManager) (Result.m72isFailureimpl(invoke) ? null : invoke));
            }
            if (k10 == 2) {
                Object[] objArr3 = {0L, r2, r2, new P((Context) objArr[0]), 7, null};
                Boolean bool2 = Boolean.FALSE;
                Object e11 = am.e(373658851);
                if (e11 == null) {
                    char keyRepeatTimeout = (char) (ViewConfiguration.getKeyRepeatTimeout() >> 16);
                    int tapTimeout = (ViewConfiguration.getTapTimeout() >> 16) + 52;
                    int argb = 904 - Color.argb(0, 0, 0, 0);
                    Class cls3 = Long.TYPE;
                    Class cls4 = Boolean.TYPE;
                    e11 = am.c(keyRepeatTimeout, tapTimeout, argb, 532045125, "D8871", new Class[]{cls3, cls4, cls4, Function0.class, Integer.TYPE, Object.class});
                }
                Object invoke2 = ((Method) e11).invoke(null, objArr3);
                return new D2((SensorManager) (Result.m72isFailureimpl(invoke2) ? null : invoke2));
            }
            if (k10 == 3) {
                C1987p0 c1987p0 = new C1987p0();
                int i22 = f27777b;
                f27778c = (((i22 | 81) << 1) - (i22 ^ 81)) % 128;
                return c1987p0;
            }
            if (k10 == 4) {
                Object[] objArr4 = {0L, r2, r2, new L((Context) objArr[0]), 7, null};
                Boolean bool3 = Boolean.FALSE;
                Object e12 = am.e(373658851);
                if (e12 == null) {
                    char resolveOpacity = (char) Drawable.resolveOpacity(0, 0);
                    int normalizeMetaState = 52 - KeyEvent.normalizeMetaState(0);
                    int red = Color.red(0) + 904;
                    Class cls5 = Long.TYPE;
                    Class cls6 = Boolean.TYPE;
                    e12 = am.c(resolveOpacity, normalizeMetaState, red, 532045125, "D8871", new Class[]{cls5, cls6, cls6, Function0.class, Integer.TYPE, Object.class});
                }
                Object invoke3 = ((Method) e12).invoke(null, objArr4);
                return new H1((ContentResolver) (Result.m72isFailureimpl(invoke3) ? null : invoke3));
            }
            if (k10 == 5) {
                Object[] objArr5 = {0L, r3, r3, new K((Context) objArr[0]), 7, null};
                Boolean bool4 = Boolean.FALSE;
                Object e13 = am.e(373658851);
                if (e13 == null) {
                    char threadPriority = (char) ((Process.getThreadPriority(0) + 20) >> 6);
                    int trimmedLength = TextUtils.getTrimmedLength("") + 52;
                    int i23 = 904 - (TypedValue.complexToFloat(0) > BitmapDescriptorFactory.HUE_RED ? 1 : (TypedValue.complexToFloat(0) == BitmapDescriptorFactory.HUE_RED ? 0 : -1));
                    Class cls7 = Long.TYPE;
                    Class cls8 = Boolean.TYPE;
                    e13 = am.c(threadPriority, trimmedLength, i23, 532045125, "D8871", new Class[]{cls7, cls8, cls8, Function0.class, Integer.TYPE, Object.class});
                }
                Object invoke4 = ((Method) e13).invoke(null, objArr5);
                return new L2((ContentResolver) (Result.m72isFailureimpl(invoke4) ? null : invoke4));
            }
            Context context = (Context) objArr[0];
            C1987p0 c1987p02 = (C1987p0) a(new Object[0], M.D8871(), M.D8871(), M.D8871(), M.D8871(), 1750974124, -1750974121);
            try {
                Object[] objArr6 = {0L, r5, r5, new O(context), 7, null};
                Boolean bool5 = Boolean.FALSE;
                Object e14 = am.e(373658851);
                if (e14 == null) {
                    c2 = 4;
                    char offsetBefore = (char) TextUtils.getOffsetBefore("", 0);
                    int tapTimeout2 = 52 - (ViewConfiguration.getTapTimeout() >> 16);
                    c4 = 3;
                    int pressedStateDuration = 904 - (ViewConfiguration.getPressedStateDuration() >> 16);
                    Class cls9 = Long.TYPE;
                    Class cls10 = Boolean.TYPE;
                    e14 = am.c(offsetBefore, tapTimeout2, pressedStateDuration, 532045125, "D8871", new Class[]{cls9, cls10, cls10, Function0.class, Integer.TYPE, Object.class});
                } else {
                    c2 = 4;
                    c4 = 3;
                }
                Object invoke5 = ((Method) e14).invoke(null, objArr6);
                if (Result.m72isFailureimpl(invoke5)) {
                    invoke5 = null;
                }
                ActivityManager activityManager = (ActivityManager) invoke5;
                J j11 = J.f27202c;
                Object[] objArr7 = new Object[6];
                objArr7[5] = null;
                objArr7[c2] = 7;
                objArr7[c4] = j11;
                objArr7[2] = bool5;
                objArr7[1] = bool5;
                objArr7[0] = 0L;
                Object e15 = am.e(373658851);
                if (e15 == null) {
                    char gidForName = (char) (Process.getGidForName("") + 1);
                    int fadingEdgeLength = (ViewConfiguration.getFadingEdgeLength() >> 16) + 52;
                    int doubleTapTimeout2 = (ViewConfiguration.getDoubleTapTimeout() >> 16) + 904;
                    Class cls11 = Long.TYPE;
                    Class cls12 = Boolean.TYPE;
                    e15 = am.c(gidForName, fadingEdgeLength, doubleTapTimeout2, 532045125, "D8871", new Class[]{cls11, cls12, cls12, Function0.class, Integer.TYPE, Object.class});
                }
                Object invoke6 = ((Method) e15).invoke(null, objArr7);
                if (Result.m72isFailureimpl(invoke6)) {
                    invoke6 = null;
                }
                StatFs statFs = (StatFs) invoke6;
                Q q5 = new Q(context);
                Object[] objArr8 = new Object[6];
                objArr8[5] = null;
                objArr8[c2] = 7;
                objArr8[c4] = q5;
                objArr8[2] = bool5;
                objArr8[1] = bool5;
                objArr8[0] = 0L;
                Object e16 = am.e(373658851);
                if (e16 == null) {
                    char packedPositionChild = (char) (ExpandableListView.getPackedPositionChild(0L) + 1);
                    int pressedStateDuration2 = 52 - (ViewConfiguration.getPressedStateDuration() >> 16);
                    c10 = 2;
                    int i24 = 905 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1));
                    Class cls13 = Long.TYPE;
                    Class cls14 = Boolean.TYPE;
                    e16 = am.c(packedPositionChild, pressedStateDuration2, i24, 532045125, "D8871", new Class[]{cls13, cls14, cls14, Function0.class, Integer.TYPE, Object.class});
                } else {
                    c10 = 2;
                }
                Object invoke7 = ((Method) e16).invoke(null, objArr8);
                if (Result.m72isFailureimpl(invoke7)) {
                    invoke7 = null;
                }
                T1 t12 = new T1(activityManager, statFs);
                D2 d22 = (D2) a(new Object[]{context}, M.D8871(), M.D8871(), M.D8871(), M.D8871(), -887515801, 887515803);
                C1970l1 c1970l1 = (C1970l1) a(new Object[]{context}, M.D8871(), M.D8871(), M.D8871(), M.D8871(), 1144941935, -1144941934);
                C1984o1 c1984o1 = new C1984o1(context);
                int i25 = (f27777b + 31) % 128;
                f27778c = i25;
                I i26 = new I();
                f27777b = ((i25 & 47) + (i25 | 47)) % 128;
                N n = new N(context);
                try {
                    Object[] objArr9 = new Object[6];
                    objArr9[5] = null;
                    objArr9[c2] = 7;
                    objArr9[c4] = n;
                    objArr9[c10] = bool5;
                    objArr9[1] = bool5;
                    objArr9[0] = 0L;
                    Object e17 = am.e(373658851);
                    if (e17 == null) {
                        int blue = 52 - Color.blue(0);
                        int edgeSlop = 904 - (ViewConfiguration.getEdgeSlop() >> 16);
                        Class cls15 = Long.TYPE;
                        Class cls16 = Boolean.TYPE;
                        e17 = am.c((char) ((ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) - 1), blue, edgeSlop, 532045125, "D8871", new Class[]{cls15, cls16, cls16, Function0.class, Integer.TYPE, Object.class});
                    }
                    Object invoke8 = ((Method) e17).invoke(null, objArr9);
                    W2.o oVar = new W2.o(24, (ActivityManager) (Result.m72isFailureimpl(invoke8) ? null : invoke8));
                    P1 p1 = new P1();
                    int i27 = f27778c;
                    A2 a2 = new A2(c1987p02, t12, d22, c1970l1, c1984o1, i26, oVar, p1);
                    f27777b = (i27 + 113) % 128;
                    return a2;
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
        } catch (Throwable th4) {
            Throwable cause3 = th4.getCause();
            if (cause3 != null) {
                throw cause3;
            }
            throw th4;
        }
    }
}
