package com.fingerprintjs.android.fpjs_pro_internal;

import android.graphics.Color;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import java.lang.reflect.Method;
import java.util.List;
import kotlin.Result;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes3.dex */
public final class A2 {

    /* renamed from: i, reason: collision with root package name */
    public static int f26944i = 0;

    /* renamed from: j, reason: collision with root package name */
    public static int f26945j = 1;

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC1994r0 f26946a;

    /* renamed from: b, reason: collision with root package name */
    public final T1 f26947b;

    /* renamed from: c, reason: collision with root package name */
    public final D2 f26948c;

    /* renamed from: d, reason: collision with root package name */
    public final C1970l1 f26949d;

    /* renamed from: e, reason: collision with root package name */
    public final C1984o1 f26950e;

    /* renamed from: f, reason: collision with root package name */
    public final I f26951f;

    /* renamed from: g, reason: collision with root package name */
    public final W2.o f26952g;

    /* renamed from: h, reason: collision with root package name */
    public final P1 f26953h;

    public A2(C1987p0 c1987p0, T1 t12, D2 d22, C1970l1 c1970l1, C1984o1 c1984o1, I i10, W2.o oVar, P1 p1) {
        this.f26946a = c1987p0;
        this.f26947b = t12;
        this.f26948c = d22;
        this.f26949d = c1970l1;
        this.f26950e = c1984o1;
        this.f26951f = i10;
        this.f26952g = oVar;
        this.f26953h = p1;
    }

    public static F3 e(Object[] objArr, int i10, int i11, int i12, int i13, int i14, int i15) {
        Object obj = 0L;
        int i16 = i13 | i14;
        int i17 = ~i14;
        int i18 = ~i10;
        int i19 = ~(i17 | i18);
        int i20 = ~i13;
        int i21 = i19 | (~(i20 | i10));
        int i22 = ~(i18 | i13);
        int i23 = i21 | i22;
        int i24 = (~(i10 | i20 | i14)) | i22;
        int i25 = ((-182452224) * i12) + (1612709888 * i11) + (1696595968 * i15) + (674303503 * i24) + ((-674303503) * i23) + (i16 * (-674303503)) + ((-1924067824) * i14) + ((i13 * (-1924067824)) - 304087040);
        int j10 = Re.j.j(i12, -1035018111, (1881146393 * i11) + i13 + i14 + i15);
        int i26 = i24 * 189;
        int i27 = i12 * 1329932787;
        int k10 = Re.j.k(j10, 1550319616, i27 + ((-1331189957) * i11) + ((-928100237) * i15) + i26 + (i23 * (-189)) + (i16 * (-189)) + (i14 * (-928100048)) + (i13 * (-928100048)) + 945860906, 1690828800, ((-1611137024) * j10) + i25);
        if (k10 == 1) {
            C1997s c1997s = new C1997s(C1984o1.b(new Object[]{((A2) objArr[0]).f26950e}, P.component9(), -1603067081, P.component9(), P.component9(), 1603067082, P.component9()));
            f26945j = (f26944i + 119) % 128;
            return c1997s;
        }
        Object obj2 = "";
        if (k10 == 2) {
            try {
                Object[] objArr2 = {obj, r3, r3, new n3(((A2) objArr[0]).f26952g), 7, null};
                Boolean bool = Boolean.FALSE;
                Object e10 = am.e(373658851);
                if (e10 == null) {
                    char resolveSize = (char) View.resolveSize(0, 0);
                    int i28 = (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 51;
                    int i29 = (AudioTrack.getMinVolume() > BitmapDescriptorFactory.HUE_RED ? 1 : (AudioTrack.getMinVolume() == BitmapDescriptorFactory.HUE_RED ? 0 : -1)) + 904;
                    Class cls = Long.TYPE;
                    Class cls2 = Boolean.TYPE;
                    e10 = am.c(resolveSize, i28, i29, 532045125, "D8871", new Class[]{cls, cls2, cls2, Function0.class, Integer.TYPE, Object.class});
                }
                Object invoke = ((Method) e10).invoke(null, objArr2);
                if (Result.m72isFailureimpl(invoke)) {
                    int i30 = W2.o.f17405i;
                    int i31 = (i30 ^ 61) + ((i30 & 61) << 1);
                    W2.o.f17404h = i31 % 128;
                    if (i31 % 2 != 0) {
                        throw null;
                    }
                } else {
                    obj2 = invoke;
                }
                String str = (String) obj2;
                int i32 = W2.o.f17404h + 71;
                W2.o.f17405i = i32 % 128;
                if (i32 % 2 == 0) {
                    throw null;
                }
                C2005u c2005u = new C2005u(str);
                int i33 = f26945j + 77;
                f26944i = i33 % 128;
                if (i33 % 2 != 0) {
                    int i34 = 74 / 0;
                }
                return c2005u;
            } catch (Throwable th2) {
                Throwable cause = th2.getCause();
                if (cause != null) {
                    throw cause;
                }
                throw th2;
            }
        }
        if (k10 == 3) {
            aa aaVar = new aa(((Long) T1.a(new Object[]{((A2) objArr[0]).f26947b}, n3.D8871(), -1952650591, n3.D8871(), n3.D8871(), 1952650592, n3.D8871())).longValue());
            int i35 = f26944i;
            f26945j = (((i35 | 83) << 1) - (i35 ^ 83)) % 128;
            return aaVar;
        }
        if (k10 == 4) {
            P1 p1 = ((A2) objArr[0]).f26953h;
            P1.f27322a = (P1.f27323b + 33) % 128;
            try {
                Object[] objArr3 = {obj, r0, r0, N1.f27289c, 7, null};
                Boolean bool2 = Boolean.FALSE;
                Object e11 = am.e(373658851);
                if (e11 == null) {
                    char deadChar = (char) KeyEvent.getDeadChar(0, 0);
                    int i36 = 53 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1));
                    int packedPositionGroup = 904 - ExpandableListView.getPackedPositionGroup(0L);
                    Class cls3 = Long.TYPE;
                    Class cls4 = Boolean.TYPE;
                    e11 = am.c(deadChar, i36, packedPositionGroup, 532045125, "D8871", new Class[]{cls3, cls4, cls4, Function0.class, Integer.TYPE, Object.class});
                }
                Object invoke2 = ((Method) e11).invoke(null, objArr3);
                if (Result.m72isFailureimpl(invoke2)) {
                    int i37 = P1.f27323b;
                    int i38 = ((i37 | 1) << 1) - (i37 ^ 1);
                    P1.f27322a = i38 % 128;
                    if (i38 % 2 != 0) {
                        throw null;
                    }
                } else {
                    obj2 = invoke2;
                }
                String str2 = (String) obj2;
                int i39 = P1.f27323b + 19;
                P1.f27322a = i39 % 128;
                if (i39 % 2 != 0) {
                    throw null;
                }
                C2001t c2001t = new C2001t(str2);
                int i40 = f26945j + 37;
                f26944i = i40 % 128;
                if (i40 % 2 == 0) {
                    return c2001t;
                }
                throw null;
            } catch (Throwable th3) {
                Throwable cause2 = th3.getCause();
                if (cause2 != null) {
                    throw cause2;
                }
                throw th3;
            }
        }
        if (k10 != 5) {
            r rVar = new r((List) I.a(new Object[]{((A2) objArr[0]).f26951f}, 250460246, C1932d3.a(), -250460246, C1932d3.a(), C1932d3.a(), C1932d3.a()));
            int i41 = f26945j;
            int i42 = (i41 & 59) + (i41 | 59);
            f26944i = i42 % 128;
            if (i42 % 2 != 0) {
                int i43 = 50 / 0;
            }
            return rVar;
        }
        try {
            Object[] objArr4 = {obj, r4, r4, new S1(((A2) objArr[0]).f26947b), 7, null};
            Boolean bool3 = Boolean.FALSE;
            Object e12 = am.e(373658851);
            if (e12 == null) {
                char c2 = (char) (TypedValue.complexToFloat(0) > BitmapDescriptorFactory.HUE_RED ? 1 : (TypedValue.complexToFloat(0) == BitmapDescriptorFactory.HUE_RED ? 0 : -1));
                int normalizeMetaState = KeyEvent.normalizeMetaState(0) + 52;
                int capsMode = TextUtils.getCapsMode("", 0, 0) + 904;
                Class cls5 = Long.TYPE;
                Class cls6 = Boolean.TYPE;
                e12 = am.c(c2, normalizeMetaState, capsMode, 532045125, "D8871", new Class[]{cls5, cls6, cls6, Function0.class, Integer.TYPE, Object.class});
            }
            Object invoke3 = ((Method) e12).invoke(null, objArr4);
            if (Result.m72isFailureimpl(invoke3)) {
                int i44 = T1.f27793d + 1;
                T1.f27792c = i44 % 128;
                if (i44 % 2 != 0) {
                    throw null;
                }
            } else {
                obj = invoke3;
            }
            long longValue = ((Number) obj).longValue();
            int i45 = T1.f27793d;
            T1.f27792c = ((i45 ^ 101) + ((i45 & 101) << 1)) % 128;
            ac acVar = new ac(longValue);
            int i46 = f26945j;
            f26944i = ((i46 & 17) + (i46 | 17)) % 128;
            return acVar;
        } catch (Throwable th4) {
            Throwable cause3 = th4.getCause();
            if (cause3 != null) {
                throw cause3;
            }
            throw th4;
        }
    }

    public final C2025z a() {
        C1987p0 c1987p0 = (C1987p0) this.f26946a;
        c1987p0.getClass();
        C2025z c2025z = new C2025z((B1) C1987p0.a(new Object[]{c1987p0}, W2.o.l(), 524793485, -524793485, W2.o.l(), W2.o.l(), W2.o.l()));
        int i10 = f26945j;
        int i11 = (i10 ^ 115) + ((i10 & 115) << 1);
        f26944i = i11 % 128;
        if (i11 % 2 == 0) {
            return c2025z;
        }
        throw null;
    }

    public final C1982o b() {
        ((C1987p0) this.f26946a).getClass();
        C1987p0.f28348b = (C1987p0.f28347a + 89) % 128;
        try {
            Object[] objArr = {0L, r2, r2, C1964k0.f28249c, 7, null};
            Boolean bool = Boolean.FALSE;
            Object e10 = am.e(373658851);
            if (e10 == null) {
                int i10 = 53 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1));
                int i11 = 904 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1));
                Class cls = Long.TYPE;
                Class cls2 = Boolean.TYPE;
                e10 = am.c((char) ((SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) - 1), i10, i11, 532045125, "D8871", new Class[]{cls, cls2, cls2, Function0.class, Integer.TYPE, Object.class});
            }
            Object invoke = ((Method) e10).invoke(null, objArr);
            if (Result.m72isFailureimpl(invoke)) {
                int i12 = C1987p0.f28347a + 35;
                C1987p0.f28348b = i12 % 128;
                if (i12 % 2 == 0) {
                    throw null;
                }
                invoke = "";
            }
            String str = (String) invoke;
            int i13 = C1987p0.f28347a;
            int i14 = (i13 ^ 79) + ((i13 & 79) << 1);
            C1987p0.f28348b = i14 % 128;
            if (i14 % 2 == 0) {
                int i15 = 51 / 0;
            }
            C1982o c1982o = new C1982o(str);
            int i16 = f26944i;
            f26945j = (((i16 | 3) << 1) - (i16 ^ 3)) % 128;
            return c1982o;
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th2;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0079, code lost:
    
        if (kotlin.Result.m72isFailureimpl(r1) != false) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x00e3, code lost:
    
        com.fingerprintjs.android.fpjs_pro_internal.P1.f27322a = (com.fingerprintjs.android.fpjs_pro_internal.P1.f27323b + 31) % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x00d4, code lost:
    
        r1 = com.fingerprintjs.android.fpjs_pro_internal.P1.f27322a;
        com.fingerprintjs.android.fpjs_pro_internal.P1.f27323b = ((r1 ^ 113) + ((r1 & 113) << 1)) % 128;
        r1 = "";
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x00d2, code lost:
    
        if (kotlin.Result.m72isFailureimpl(r1) != false) goto L21;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.fingerprintjs.android.fpjs_pro_internal.C2013w c() {
        /*
            Method dump skipped, instructions count: 257
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fingerprintjs.android.fpjs_pro_internal.A2.c():com.fingerprintjs.android.fpjs_pro_internal.w");
    }

    public final C1990q d() {
        C1990q c1990q = new C1990q(C1984o1.b(new Object[]{this.f26950e}, P.component9(), 1814587224, P.component9(), P.component9(), -1814587224, P.component9()));
        int i10 = f26945j;
        int i11 = (i10 & 79) + (i10 | 79);
        f26944i = i11 % 128;
        if (i11 % 2 == 0) {
            return c1990q;
        }
        throw null;
    }

    public final C1986p f() {
        ((C1987p0) this.f26946a).getClass();
        int i10 = C1987p0.f28347a;
        C1987p0.f28348b = ((i10 ^ 13) + ((i10 & 13) << 1)) % 128;
        try {
            Object[] objArr = {0L, r2, r2, C1979n0.f28307c, 7, null};
            Boolean bool = Boolean.FALSE;
            Object e10 = am.e(373658851);
            if (e10 == null) {
                char c2 = (char) (1 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)));
                int i11 = (ViewConfiguration.getScrollFriction() > BitmapDescriptorFactory.HUE_RED ? 1 : (ViewConfiguration.getScrollFriction() == BitmapDescriptorFactory.HUE_RED ? 0 : -1)) + 51;
                int threadPriority = ((Process.getThreadPriority(0) + 20) >> 6) + 904;
                Class cls = Long.TYPE;
                Class cls2 = Boolean.TYPE;
                e10 = am.c(c2, i11, threadPriority, 532045125, "D8871", new Class[]{cls, cls2, cls2, Function0.class, Integer.TYPE, Object.class});
            }
            Object invoke = ((Method) e10).invoke(null, objArr);
            if (Result.m72isFailureimpl(invoke)) {
                C1987p0.f28348b = (C1987p0.f28347a + 11) % 128;
                invoke = 0;
            } else {
                int i12 = C1987p0.f28348b;
                C1987p0.f28347a = ((i12 & 25) + (i12 | 25)) % 128;
            }
            int intValue = ((Number) invoke).intValue();
            C1987p0.f28348b = (C1987p0.f28347a + 27) % 128;
            C1986p c1986p = new C1986p(intValue);
            int i13 = f26945j;
            int i14 = (i13 & 95) + (i13 | 95);
            f26944i = i14 % 128;
            if (i14 % 2 == 0) {
                return c1986p;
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

    public final C2021y g() {
        D2 d22 = this.f26948c;
        d22.getClass();
        try {
            Object[] objArr = {0L, r3, r3, new C2(d22), 7, null};
            Boolean bool = Boolean.FALSE;
            Object e10 = am.e(373658851);
            if (e10 == null) {
                int alpha = Color.alpha(0) + 52;
                int normalizeMetaState = 904 - KeyEvent.normalizeMetaState(0);
                Class cls = Long.TYPE;
                Class cls2 = Boolean.TYPE;
                e10 = am.c((char) ((SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) - 1), alpha, normalizeMetaState, 532045125, "D8871", new Class[]{cls, cls2, cls2, Function0.class, Integer.TYPE, Object.class});
            }
            Object invoke = ((Method) e10).invoke(null, objArr);
            List emptyList = CollectionsKt.emptyList();
            if (Result.m72isFailureimpl(invoke)) {
                int i10 = (D2.f27046b + 45) % 128;
                D2.f27047c = i10;
                D2.f27046b = (i10 + 33) % 128;
                invoke = emptyList;
            }
            C2021y c2021y = new C2021y((List) invoke);
            int i11 = f26944i;
            int i12 = ((i11 | 69) << 1) - (i11 ^ 69);
            f26945j = i12 % 128;
            if (i12 % 2 != 0) {
                return c2021y;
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
