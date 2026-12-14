package com.fingerprintjs.android.fpjs_pro_internal;

import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.text.TextUtils;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.fingerprintjs.android.fpjs_pro.raw_signal_providers.file_timestamps.FileTimestamps;
import com.fingerprintjs.android.fpjs_pro_internal.P28427;
import com.fingerprintjs.android.fpjs_pro_internal.component2;
import com.fingerprintjs.android.fpjs_pro_internal.getRightG17489;
import com.google.android.gms.location.LocationRequest;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001:\u0001\u0002"}, d2 = {"Lcom/fingerprintjs/android/fpjs_pro_internal/F;", "Lcom/fingerprintjs/android/fpjs_pro_internal/getEntries;", "com/fingerprintjs/android/fpjs_pro_internal/E"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class F implements getEntries {

    /* renamed from: E, reason: collision with root package name */
    public static int f27115E = 0;

    /* renamed from: F, reason: collision with root package name */
    public static int f27116F = 1;

    /* renamed from: A, reason: collision with root package name */
    public final M4296 f27117A;

    /* renamed from: B, reason: collision with root package name */
    public final C1962j3 f27118B;

    /* renamed from: C, reason: collision with root package name */
    public final Lazy f27119C = LazyKt.lazy(new D(this));

    /* renamed from: D, reason: collision with root package name */
    public final Lazy f27120D = LazyKt.lazy(new C(this));

    /* renamed from: a, reason: collision with root package name */
    public final InterfaceC2026z0 f27121a;

    /* renamed from: b, reason: collision with root package name */
    public final InterfaceC1934e0 f27122b;

    /* renamed from: c, reason: collision with root package name */
    public final K0 f27123c;

    /* renamed from: d, reason: collision with root package name */
    public final String f27124d;

    /* renamed from: e, reason: collision with root package name */
    public final A2 f27125e;

    /* renamed from: f, reason: collision with root package name */
    public final M2 f27126f;

    /* renamed from: g, reason: collision with root package name */
    public final C1932d3 f27127g;

    /* renamed from: h, reason: collision with root package name */
    public final D1 f27128h;

    /* renamed from: i, reason: collision with root package name */
    public final V0 f27129i;

    /* renamed from: j, reason: collision with root package name */
    public final InterfaceC1944g0 f27130j;

    /* renamed from: k, reason: collision with root package name */
    public final T0 f27131k;

    /* renamed from: l, reason: collision with root package name */
    public final x3 f27132l;
    public final Object m;
    public final C1996r2 n;

    /* renamed from: o, reason: collision with root package name */
    public final A3 f27133o;

    /* renamed from: p, reason: collision with root package name */
    public final pC2922 f27134p;

    /* renamed from: q, reason: collision with root package name */
    public final P0 f27135q;

    /* renamed from: r, reason: collision with root package name */
    public final I1 f27136r;

    /* renamed from: s, reason: collision with root package name */
    public final Object f27137s;

    /* renamed from: t, reason: collision with root package name */
    public final Object f27138t;
    public final D0 u;

    /* renamed from: v, reason: collision with root package name */
    public final B0 f27139v;

    /* renamed from: w, reason: collision with root package name */
    public final C2004t2 f27140w;

    /* renamed from: x, reason: collision with root package name */
    public final D3 f27141x;

    /* renamed from: y, reason: collision with root package name */
    public final C2022y0 f27142y;

    /* renamed from: z, reason: collision with root package name */
    public final Z f27143z;

    public F(InterfaceC2026z0 interfaceC2026z0, InterfaceC1934e0 interfaceC1934e0, K0 k02, String str, A2 a2, M2 m22, C1932d3 c1932d3, D1 d12, V0 v02, W w6, InterfaceC1944g0 interfaceC1944g0, T0 t02, x3 x3Var, Object obj, C1996r2 c1996r2, A3 a32, pC2922 pc2922, P0 p02, I1 i12, Object obj2, Object obj3, D0 d02, B0 b0, C2004t2 c2004t2, D3 d32, C2022y0 c2022y0, Z z5, M4296 m4296, C1962j3 c1962j3, DefaultConstructorMarker defaultConstructorMarker) {
        this.f27121a = interfaceC2026z0;
        this.f27122b = interfaceC1934e0;
        this.f27123c = k02;
        this.f27124d = str;
        this.f27125e = a2;
        this.f27126f = m22;
        this.f27127g = c1932d3;
        this.f27128h = d12;
        this.f27129i = v02;
        this.f27130j = interfaceC1944g0;
        this.f27131k = t02;
        this.f27132l = x3Var;
        this.m = obj;
        this.n = c1996r2;
        this.f27133o = a32;
        this.f27134p = pc2922;
        this.f27135q = p02;
        this.f27136r = i12;
        this.f27137s = obj2;
        this.f27138t = obj3;
        this.u = d02;
        this.f27139v = b0;
        this.f27140w = c2004t2;
        this.f27141x = d32;
        this.f27142y = c2022y0;
        this.f27143z = z5;
        this.f27117A = m4296;
        this.f27118B = c1962j3;
    }

    public static /* synthetic */ C2013w b(Object[] objArr) {
        F f6 = (F) objArr[0];
        int i10 = f27115E;
        int i11 = (i10 & 13) + (i10 | 13);
        f27116F = i11 % 128;
        int i12 = i11 % 2;
        A2 a2 = f6.f27125e;
        if (i12 == 0) {
            a2.c();
            throw null;
        }
        C2013w c2 = a2.c();
        f27115E = (f27116F + 71) % 128;
        return c2;
    }

    public static C2009v c(Object[] objArr) {
        F f6 = (F) objArr[0];
        int i10 = f27115E;
        f27116F = (((i10 | 9) << 1) - (i10 ^ 9)) % 128;
        C1970l1 c1970l1 = f6.f27125e.f26949d;
        c1970l1.getClass();
        try {
            Object[] objArr2 = {0L, r3, r3, new C1965k1(c1970l1), 7, null};
            Boolean bool = Boolean.FALSE;
            Object e10 = am.e(373658851);
            if (e10 == null) {
                char jumpTapTimeout = (char) (ViewConfiguration.getJumpTapTimeout() >> 16);
                int scrollBarSize = 52 - (ViewConfiguration.getScrollBarSize() >> 8);
                int windowTouchSlop = 904 - (ViewConfiguration.getWindowTouchSlop() >> 8);
                Class cls = Long.TYPE;
                Class cls2 = Boolean.TYPE;
                e10 = am.c(jumpTapTimeout, scrollBarSize, windowTouchSlop, 532045125, "D8871", new Class[]{cls, cls2, cls2, Function0.class, Integer.TYPE, Object.class});
            }
            Object invoke = ((Method) e10).invoke(null, objArr2);
            List emptyList = CollectionsKt.emptyList();
            if (Result.m72isFailureimpl(invoke)) {
                int i11 = C1970l1.f28273c;
                int i12 = (i11 ^ 125) + ((i11 & 125) << 1);
                C1970l1.f28272b = i12 % 128;
                if (i12 % 2 != 0) {
                    int i13 = 12 / 0;
                }
                invoke = emptyList;
            } else {
                int i14 = C1970l1.f28272b;
                C1970l1.f28273c = ((i14 ^ 97) + ((i14 & 97) << 1)) % 128;
            }
            C1970l1.f28272b = (C1970l1.f28273c + 17) % 128;
            C2009v c2009v = new C2009v((List) invoke);
            int i15 = A2.f26944i;
            A2.f26945j = (((i15 | 83) << 1) - (i15 ^ 83)) % 128;
            int i16 = f27116F;
            int i17 = ((i16 | 89) << 1) - (i16 ^ 89);
            f27115E = i17 % 128;
            if (i17 % 2 == 0) {
                return c2009v;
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

    public static /* synthetic */ gF31878 d(Object[] objArr) {
        F f6 = (F) objArr[0];
        int i10 = f27115E + 91;
        f27116F = i10 % 128;
        try {
            if (i10 % 2 != 0) {
                C2008u2 c2008u2 = C2008u2.f28457a;
                Object obj = f6.m;
                Object e10 = am.e(-1555850540);
                if (e10 == null) {
                    e10 = am.c((char) (ViewConfiguration.getJumpTapTimeout() >> 16), ExpandableListView.getPackedPositionType(0L) + 52, 110 - ExpandableListView.getPackedPositionType(0L), -1431284878, "component5", new Class[0]);
                }
                return C2008u2.a((N14263A23323) ((Method) e10).invoke(obj, null));
            }
            C2008u2 c2008u22 = C2008u2.f28457a;
            Object obj2 = f6.m;
            Object e11 = am.e(-1555850540);
            if (e11 == null) {
                e11 = am.c((char) (AudioTrack.getMinVolume() > BitmapDescriptorFactory.HUE_RED ? 1 : (AudioTrack.getMinVolume() == BitmapDescriptorFactory.HUE_RED ? 0 : -1)), TextUtils.getOffsetBefore("", 0) + 52, 110 - TextUtils.getOffsetBefore("", 0), -1431284878, "component5", new Class[0]);
            }
            C2008u2.a((N14263A23323) ((Method) e11).invoke(obj2, null));
            throw null;
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th2;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x01ee, code lost:
    
        if ((r0 instanceof com.fingerprintjs.android.fpjs_pro_internal.component8) != false) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x03a0, code lost:
    
        if ((r0 instanceof com.fingerprintjs.android.fpjs_pro_internal.setTopP6481) == false) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x03a2, code lost:
    
        r0 = (com.fingerprintjs.android.fpjs_pro_internal.copy$D8871) ((com.fingerprintjs.android.fpjs_pro_internal.setTopP6481) r0).vD14832N6715;
        r0 = new com.fingerprintjs.android.fpjs_pro_internal.U1(com.fingerprintjs.android.fpjs_pro_internal.u3.f28462b, null, com.fingerprintjs.android.fpjs_pro_internal.component2.b.a.f27999f);
        r1 = com.fingerprintjs.android.fpjs_pro_internal.u3.f28463c;
        com.fingerprintjs.android.fpjs_pro_internal.u3.f28464d = (((r1 | 109) << 1) - (r1 ^ 109)) % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x03d1, code lost:
    
        throw new kotlin.NoWhenBranchMatchedException();
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x01fd, code lost:
    
        r0 = (java.util.List) ((com.fingerprintjs.android.fpjs_pro_internal.component8) r0).component9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0207, code lost:
    
        if (r0.isEmpty() == false) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0209, code lost:
    
        r0 = new com.fingerprintjs.android.fpjs_pro_internal.U1(com.fingerprintjs.android.fpjs_pro_internal.u3.f28462b, null, com.fingerprintjs.android.fpjs_pro_internal.component2.b.C0001b.f28002f);
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0216, code lost:
    
        r1 = com.fingerprintjs.android.fpjs_pro_internal.u3.f28462b;
        r4 = new kotlin.Pair(com.fingerprintjs.android.fpjs_pro_internal.P28427.C1884w0.f27717e.vD14832N6715(), java.lang.Long.valueOf(((java.lang.Long) com.fingerprintjs.android.fpjs_pro_internal.AbstractC1940f1.i(new java.lang.Object[]{r0}, 2010443767, com.fingerprintjs.android.fpjs_pro_internal.C10192.a(), com.fingerprintjs.android.fpjs_pro_internal.C10192.a(), com.fingerprintjs.android.fpjs_pro_internal.C10192.a(), -2010443766, com.fingerprintjs.android.fpjs_pro_internal.C10192.a())).longValue()));
        r5 = new kotlin.Pair(com.fingerprintjs.android.fpjs_pro_internal.P28427.B0.f27343e.vD14832N6715(), java.lang.Integer.valueOf(((java.lang.Integer) com.fingerprintjs.android.fpjs_pro_internal.AbstractC1940f1.i(new java.lang.Object[]{r0}, -791351315, com.fingerprintjs.android.fpjs_pro_internal.C10192.a(), com.fingerprintjs.android.fpjs_pro_internal.C10192.a(), com.fingerprintjs.android.fpjs_pro_internal.C10192.a(), 791351315, com.fingerprintjs.android.fpjs_pro_internal.C10192.a())).intValue()));
        r0 = r0;
        r3 = kotlin.collections.CollectionsKt__IterablesKt.collectionSizeOrDefault(r0, 10);
        r2 = new java.util.ArrayList(r3);
        r0 = r0.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x02ad, code lost:
    
        if (r0.hasNext() == false) goto L277;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x02af, code lost:
    
        r3 = com.fingerprintjs.android.fpjs_pro_internal.u3.f28464d;
        com.fingerprintjs.android.fpjs_pro_internal.u3.f28463c = (((r3 | 59) << r11) - (r3 ^ 59)) % 128;
        r3 = (com.fingerprintjs.android.fpjs_pro_internal.N2) r0.next();
        r2.add(kotlin.collections.y.q(new kotlin.Pair(com.fingerprintjs.android.fpjs_pro_internal.P28427.C1734d2.f27567e.vD14832N6715(), r3.f27293a), new kotlin.Pair(com.fingerprintjs.android.fpjs_pro_internal.P28427.C1852s0.f27685e.vD14832N6715(), r3.f27294b), new kotlin.Pair(com.fingerprintjs.android.fpjs_pro_internal.P28427.C1750f2.f27583e.vD14832N6715(), java.lang.Integer.valueOf(r3.f27296d)), new kotlin.Pair(com.fingerprintjs.android.fpjs_pro_internal.P28427.C1865t5.f27698e.vD14832N6715(), r3.f27295c), new kotlin.Pair(com.fingerprintjs.android.fpjs_pro_internal.P28427.C1886w2.f27719e.vD14832N6715(), r3.f27297e), new kotlin.Pair(com.fingerprintjs.android.fpjs_pro_internal.P28427.C1814n2.f27647e.vD14832N6715(), r3.f27298f), new kotlin.Pair(com.fingerprintjs.android.fpjs_pro_internal.P28427.C1758g2.f27591e.vD14832N6715(), r3.f27299g), new kotlin.Pair(com.fingerprintjs.android.fpjs_pro_internal.P28427.S1.f27480e.vD14832N6715(), r3.f27300h), new kotlin.Pair(com.fingerprintjs.android.fpjs_pro_internal.P28427.O1.f27448e.vD14832N6715(), r3.f27301i), new kotlin.Pair(com.fingerprintjs.android.fpjs_pro_internal.P28427.C1900y0.f27733e.vD14832N6715(), r3.f27302j)));
        r0 = r0;
        r10 = r10;
        r11 = r11;
        r9 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0372, code lost:
    
        r28 = r9;
        r2 = new com.fingerprintjs.android.fpjs_pro_internal.V1(kotlin.collections.y.q(r4, r5, new kotlin.Pair("el", r2)), r1);
        r0 = com.fingerprintjs.android.fpjs_pro_internal.u3.f28463c;
        r1 = (r0 & 87) + (r0 | 87);
        com.fingerprintjs.android.fpjs_pro_internal.u3.f28464d = r1 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0399, code lost:
    
        if ((r1 % 2) == 0) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x039b, code lost:
    
        r0 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x039d, code lost:
    
        throw r28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x01fb, code lost:
    
        if ((r0 instanceof com.fingerprintjs.android.fpjs_pro_internal.component8) != false) goto L44;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object e(java.lang.Object[] r24, int r25, int r26, int r27, int r28, int r29, int r30) {
        /*
            Method dump skipped, instructions count: 2958
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fingerprintjs.android.fpjs_pro_internal.F.e(java.lang.Object[], int, int, int, int, int, int):java.lang.Object");
    }

    public static /* synthetic */ gF31878 f(Object[] objArr) {
        F f6 = (F) objArr[0];
        int i10 = ~System.identityHashCode(f6);
        int i11 = (757529893 & i10) | (i10 ^ 757529893);
        int i12 = ~((i11 & 1161239878) | (i11 ^ 1161239878));
        int i13 = -(-(((i12 & 86383876) | (86383876 ^ i12)) * (-828)));
        int i14 = (1522240639 & i13) + (i13 | 1522240639);
        int i15 = -(-(((i10 & 1832385895) | (1832385895 ^ i10)) * (-828)));
        int i16 = (((i14 | i15) << 1) - (i15 ^ i14)) - 1092066400;
        int identityHashCode = System.identityHashCode(f6);
        int i17 = ~identityHashCode;
        int i18 = ~(((-698515201) ^ i17) | ((-698515201) & i17));
        int i19 = ~(((-1423159599) ^ identityHashCode) | ((-1423159599) & identityHashCode));
        int i20 = -(-(((i18 & i19) | (i18 ^ i19)) * 217));
        int i21 = (25801264 ^ i20) + ((i20 & 25801264) << 1);
        int i22 = ~(identityHashCode | (-698515201));
        int i23 = ((i22 & 8532224) | (8532224 ^ i22)) * 217;
        int i24 = ((i21 | i23) << 1) - (i23 ^ i21);
        int i25 = ~(((-1423159599) ^ i17) | (i17 & (-1423159599)));
        int i26 = (i24 - (~(((i25 & 698515200) | (698515200 ^ i25)) * 217))) - 1;
        C1976m2 c1976m2 = C1976m2.f28288a;
        N14263A23323 b7 = f6.f27134p.b(f6.f27127g);
        if (i16 <= i26) {
            return C1976m2.a(b7);
        }
        C1976m2.a(b7);
        throw null;
    }

    public static /* synthetic */ ac g(Object[] objArr) {
        F f6 = (F) objArr[0];
        int i10 = f27116F + 3;
        f27115E = i10 % 128;
        int i11 = i10 % 2;
        A2 a2 = f6.f27125e;
        if (i11 != 0) {
            throw null;
        }
        ac acVar = (ac) A2.e(new Object[]{a2}, C1946g2.b(), C1946g2.b(), C1946g2.b(), 815115359, -815115354, C1946g2.b());
        int i12 = f27116F;
        f27115E = ((i12 ^ 77) + ((i12 & 77) << 1)) % 128;
        return acVar;
    }

    public static /* synthetic */ gF31878 h(Object[] objArr) {
        gF31878 a2;
        F f6 = (F) objArr[0];
        int i10 = f27116F + 99;
        f27115E = i10 % 128;
        if (i10 % 2 != 0) {
            C1 c12 = C1.f27003a;
            a2 = C1.a(f6.f27131k.b());
            int i11 = 41 / 0;
        } else {
            C1 c13 = C1.f27003a;
            a2 = C1.a(f6.f27131k.b());
        }
        f27115E = (f27116F + 113) % 128;
        return a2;
    }

    @Override // com.fingerprintjs.android.fpjs_pro_internal.getEntries
    public final gF31878 A22588() {
        return (gF31878) e(new Object[]{this}, D3.a(), D3.a(), D3.a(), -523100007, 523100033, D3.a());
    }

    @Override // com.fingerprintjs.android.fpjs_pro_internal.getEntries
    public final gF31878 A29214() {
        return (gF31878) e(new Object[]{this}, D3.a(), D3.a(), D3.a(), -2095080691, 2095080700, D3.a());
    }

    @Override // com.fingerprintjs.android.fpjs_pro_internal.getEntries
    public final gF31878 C20232() {
        return (gF31878) e(new Object[]{this}, D3.a(), D3.a(), D3.a(), 1694791337, -1694791319, D3.a());
    }

    @Override // com.fingerprintjs.android.fpjs_pro_internal.getEntries
    public final String D8871() {
        return (String) e(new Object[]{this}, D3.a(), D3.a(), D3.a(), -1772631696, 1772631719, D3.a());
    }

    @Override // com.fingerprintjs.android.fpjs_pro_internal.getEntries
    public final gF31878 E17257D21259() {
        gF31878 gf31878;
        f27116F = (f27115E + 87) % 128;
        T t9 = T.f27784a;
        C2012v2 i10 = i();
        String str = T.f27785b;
        int i11 = T.f27786c + 109;
        T.f27787d = i11 % 128;
        if (i11 % 2 == 0) {
            i10.a().isEmpty();
            throw null;
        }
        if (i10.a().isEmpty()) {
            gf31878 = new U1(str, null, component2.b.a.f27999f);
            int i12 = T.f27787d;
            T.f27786c = ((i12 ^ LocationRequest.PRIORITY_NO_POWER) + ((i12 & LocationRequest.PRIORITY_NO_POWER) << 1)) % 128;
        } else {
            V1 v12 = new V1(i10.a(), str);
            int i13 = T.f27786c + 51;
            T.f27787d = i13 % 128;
            if (i13 % 2 == 0) {
                throw null;
            }
            gf31878 = v12;
        }
        int i14 = f27115E + 45;
        f27116F = i14 % 128;
        if (i14 % 2 != 0) {
            return gf31878;
        }
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x001b, code lost:
    
        r0 = (W2.o) r21.f27121a;
        r0.getClass();
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0028, code lost:
    
        r0 = new java.lang.Object[]{0L, r2, r2, new com.fingerprintjs.android.fpjs_pro_internal.A0(r0, r5), 7, null};
        r2 = java.lang.Boolean.FALSE;
        r2 = com.fingerprintjs.android.fpjs_pro_internal.am.e(-1815327613);
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x004d, code lost:
    
        if (r2 != null) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x004f, code lost:
    
        r10 = (char) (40619 - (android.view.ViewConfiguration.getMinimumFlingVelocity() >> 16));
        r11 = 53 - (android.os.SystemClock.elapsedRealtime() > 0 ? 1 : (android.os.SystemClock.elapsedRealtime() == 0 ? 0 : -1));
        r12 = 222 - android.view.KeyEvent.getDeadChar(0, 0);
        r15 = java.lang.Long.TYPE;
        r16 = java.lang.Boolean.TYPE;
        r2 = com.fingerprintjs.android.fpjs_pro_internal.am.c(r10, r11, r12, -1707113179, "setPivotYN16904", new java.lang.Class[]{r15, r16, r16, kotlin.jvm.functions.Function1.class, java.lang.Integer.TYPE, java.lang.Object.class});
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x008c, code lost:
    
        r0 = (com.fingerprintjs.android.fpjs_pro_internal.C2014w0) com.fingerprintjs.android.fpjs_pro_internal.component13.vD14832N6715((com.fingerprintjs.android.fpjs_pro_internal.N14263A23323) ((java.lang.reflect.Method) r2).invoke(null, r0), new com.fingerprintjs.android.fpjs_pro_internal.C2014w0(null));
        r2 = com.fingerprintjs.android.fpjs_pro_internal.F.f27116F;
        com.fingerprintjs.android.fpjs_pro_internal.F.f27115E = ((r2 ^ 69) + ((r2 & 69) << 1)) % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0082, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00a4, code lost:
    
        r2 = r0.getCause();
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00a8, code lost:
    
        if (r2 != null) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00aa, code lost:
    
        throw r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00ab, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0019, code lost:
    
        if (r5 != null) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:4:0x0016, code lost:
    
        if (r5 != null) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x00ac, code lost:
    
        com.fingerprintjs.android.fpjs_pro_internal.F.f27115E = ((r0 ^ 107) + ((r0 & 107) << 1)) % 128;
        r0 = null;
     */
    @Override // com.fingerprintjs.android.fpjs_pro_internal.getEntries
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.fingerprintjs.android.fpjs_pro_internal.gF31878 ENTRIES() {
        /*
            Method dump skipped, instructions count: 269
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fingerprintjs.android.fpjs_pro_internal.F.ENTRIES():com.fingerprintjs.android.fpjs_pro_internal.gF31878");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.fingerprintjs.android.fpjs_pro_internal.getEntries
    public final gF31878 F2572() {
        gF31878 u12;
        int collectionSizeOrDefault;
        int i10 = f27115E;
        f27116F = (((i10 | 79) << 1) - (i10 ^ 79)) % 128;
        r3 r3Var = r3.f28386a;
        this.u.getClass();
        N14263A23323<String, Throwable> component5 = bi.component5(kotlin.collections.o.h(P28427.G0.f27383e.vD14832N6715()));
        if (component5 instanceof component8) {
            if ((D0.f27040a + 115) % 2 == 0) {
                H0.a((String) ((component8) component5).component9);
                throw null;
            }
            component5 = H0.a((String) ((component8) component5).component9);
        } else {
            if (!(component5 instanceof setTopP6481)) {
                throw new NoWhenBranchMatchedException();
            }
            int i11 = (D0.f27040a + 51) % 128;
            D0.f27040a = ((i11 ^ LocationRequest.PRIORITY_NO_POWER) + ((i11 & LocationRequest.PRIORITY_NO_POWER) << 1)) % 128;
        }
        String str = r3.f28387b;
        int i12 = r3.f28389d + 17;
        r3.f28388c = i12 % 128;
        if (i12 % 2 != 0) {
            throw null;
        }
        if (component5 instanceof component8) {
            List list = (List) ((component8) component5).component9;
            collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10);
            int l10 = kotlin.collections.z.l(collectionSizeOrDefault);
            if (l10 < 16) {
                l10 = 16;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(l10);
            Iterator it = list.iterator();
            int i13 = r3.f28389d;
            r3.f28388c = ((i13 & 49) + (i13 | 49)) % 128;
            while (it.hasNext()) {
                int i14 = r3.f28389d;
                int i15 = (i14 & 123) + (i14 | 123);
                r3.f28388c = i15 % 128;
                if (i15 % 2 != 0) {
                    I0 i02 = (I0) it.next();
                    String a2 = i02.a();
                    int i16 = I0.f27189d;
                    String str2 = i02.f27191b;
                    I0.f27188c = ((i16 ^ 95) + ((i16 & 95) << 1)) % 128;
                    Pair pair = new Pair(a2, str2);
                    linkedHashMap.put(pair.getFirst(), pair.getSecond());
                    throw null;
                }
                I0 i03 = (I0) it.next();
                String a10 = i03.a();
                int i17 = I0.f27189d;
                String str3 = i03.f27191b;
                I0.f27188c = ((i17 ^ 95) + ((i17 & 95) << 1)) % 128;
                Pair pair2 = new Pair(a10, str3);
                linkedHashMap.put(pair2.getFirst(), pair2.getSecond());
            }
            u12 = new V1(linkedHashMap, str);
            int i18 = r3.f28388c;
            int i19 = (i18 ^ 89) + ((i18 & 89) << 1);
            r3.f28389d = i19 % 128;
            if (i19 % 2 == 0) {
                throw null;
            }
        } else {
            if (!(component5 instanceof setTopP6481)) {
                throw new NoWhenBranchMatchedException();
            }
            u12 = new U1(str, null, component2.b.a.f27999f);
            int i20 = r3.f28389d;
            r3.f28388c = ((i20 & 19) + (i20 | 19)) % 128;
        }
        int i21 = f27115E;
        int i22 = (i21 ^ 97) + ((i21 & 97) << 1);
        f27116F = i22 % 128;
        if (i22 % 2 != 0) {
            return u12;
        }
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x00a4, code lost:
    
        if (r3 == null) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x00b9, code lost:
    
        r5 = new com.fingerprintjs.android.fpjs_pro_internal.V1(r3.toString(), r4);
        r3 = com.fingerprintjs.android.fpjs_pro_internal.G.f27151c;
        com.fingerprintjs.android.fpjs_pro_internal.G.f27152d = ((r3 & 25) + (r3 | 25)) % 128;
        r3 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00a9, code lost:
    
        r3 = new com.fingerprintjs.android.fpjs_pro_internal.U1(r4, null, com.fingerprintjs.android.fpjs_pro_internal.component2.b.a.f27999f);
        com.fingerprintjs.android.fpjs_pro_internal.G.f27151c = (com.fingerprintjs.android.fpjs_pro_internal.G.f27152d + 35) % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00a7, code lost:
    
        if (r3 == null) goto L17;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.fingerprintjs.android.fpjs_pro_internal.getEntries
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final kotlin.Triple INSTANCE() {
        /*
            Method dump skipped, instructions count: 284
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fingerprintjs.android.fpjs_pro_internal.F.INSTANCE():kotlin.Triple");
    }

    @Override // com.fingerprintjs.android.fpjs_pro_internal.getEntries
    public final gF31878 K15285() {
        return (gF31878) e(new Object[]{this}, D3.a(), D3.a(), D3.a(), 1327105109, -1327105096, D3.a());
    }

    @Override // com.fingerprintjs.android.fpjs_pro_internal.getEntries
    public final gF31878 N11182() {
        f27115E = (f27116F + 33) % 128;
        C2019x1 c2019x1 = C2019x1.f28527a;
        Q0 a2 = a();
        int i10 = Q0.f27751d;
        Boolean bool = a2.f27754c;
        if (((i10 & 101) + (i10 | 101)) % 2 != 0) {
            int i11 = 19 / 0;
        }
        String str = C2019x1.f28528b;
        gF31878 u12 = bool == null ? new U1(str, null, component2.b.a.f27999f) : new V1(bool, str);
        int i12 = f27115E;
        f27116F = (((i12 | 33) << 1) - (i12 ^ 33)) % 128;
        return u12;
    }

    @Override // com.fingerprintjs.android.fpjs_pro_internal.getEntries
    public final ac N14263A23323() {
        return (ac) e(new Object[]{this}, D3.a(), D3.a(), D3.a(), -245304333, 245304335, D3.a());
    }

    @Override // com.fingerprintjs.android.fpjs_pro_internal.getEntries
    public final Triple W15084() {
        return (Triple) e(new Object[]{this}, D3.a(), D3.a(), D3.a(), -561683638, 561683644, D3.a());
    }

    @Override // com.fingerprintjs.android.fpjs_pro_internal.getEntries
    public final C2005u Y16199() {
        C2005u c2005u;
        int i10 = f27115E;
        int i11 = (i10 & 83) + (i10 | 83);
        f27116F = i11 % 128;
        int i12 = i11 % 2;
        Object[] objArr = {this.f27125e};
        int b7 = C1946g2.b();
        int b8 = C1946g2.b();
        int b10 = C1946g2.b();
        int b11 = C1946g2.b();
        if (i12 == 0) {
            c2005u = (C2005u) A2.e(objArr, b7, b10, b11, 559708980, -559708978, b8);
            int i13 = 48 / 0;
        } else {
            c2005u = (C2005u) A2.e(objArr, b7, b10, b11, 559708980, -559708978, b8);
        }
        int i14 = f27116F + 101;
        f27115E = i14 % 128;
        if (i14 % 2 == 0) {
            return c2005u;
        }
        throw null;
    }

    public final Q0 a() {
        int i10 = f27115E;
        f27116F = (((i10 | 91) << 1) - (i10 ^ 91)) % 128;
        Q0 q02 = (Q0) this.f27120D.getValue();
        int i11 = f27115E + 81;
        f27116F = i11 % 128;
        if (i11 % 2 == 0) {
            int i12 = 65 / 0;
        }
        return q02;
    }

    @Override // com.fingerprintjs.android.fpjs_pro_internal.getEntries
    public final C1982o cW27173() {
        return (C1982o) e(new Object[]{this}, D3.a(), D3.a(), D3.a(), 381707053, -381707026, D3.a());
    }

    @Override // com.fingerprintjs.android.fpjs_pro_internal.getEntries
    public final r component10() {
        return (r) e(new Object[]{this}, D3.a(), D3.a(), D3.a(), -196505334, 196505351, D3.a());
    }

    @Override // com.fingerprintjs.android.fpjs_pro_internal.getEntries
    public final gF31878 component10Y10845() {
        return (gF31878) e(new Object[]{this}, D3.a(), D3.a(), D3.a(), 972892246, -972892235, D3.a());
    }

    @Override // com.fingerprintjs.android.fpjs_pro_internal.getEntries
    public final gF31878 component11() {
        return (gF31878) e(new Object[]{this}, D3.a(), D3.a(), D3.a(), 67622982, -67622974, D3.a());
    }

    @Override // com.fingerprintjs.android.fpjs_pro_internal.getEntries
    public final gF31878 component12() {
        return (gF31878) e(new Object[]{this}, D3.a(), D3.a(), D3.a(), 1781649425, -1781649422, D3.a());
    }

    @Override // com.fingerprintjs.android.fpjs_pro_internal.getEntries
    public final aa component13() {
        return (aa) e(new Object[]{this}, D3.a(), D3.a(), D3.a(), -908327487, 908327487, D3.a());
    }

    @Override // com.fingerprintjs.android.fpjs_pro_internal.getEntries
    public final gF31878 component3H22396() {
        return (gF31878) e(new Object[]{this}, D3.a(), D3.a(), D3.a(), -835405115, 835405135, D3.a());
    }

    @Override // com.fingerprintjs.android.fpjs_pro_internal.getEntries
    public final gF31878 component4S4936() {
        Object m66constructorimpl;
        int collectionSizeOrDefault;
        int i10 = f27116F;
        f27115E = (((i10 | LocationRequest.PRIORITY_NO_POWER) << 1) - (i10 ^ LocationRequest.PRIORITY_NO_POWER)) % 128;
        U u = U.f27800a;
        C1932d3 c1932d3 = this.f27127g;
        C1996r2 c1996r2 = this.n;
        c1996r2.getClass();
        int i11 = C1996r2.f28383e;
        C1996r2.f28382d = (((i11 | 33) << 1) - (i11 ^ 33)) % 128;
        try {
            Result.Companion companion = Result.INSTANCE;
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            m66constructorimpl = Result.m66constructorimpl(ResultKt.createFailure(th2));
        }
        if (!c1932d3.f28033i) {
            throw new Exception();
        }
        ArrayList h02 = CollectionsKt.h0((List) C1996r2.b(new Object[]{c1996r2}, C1935e1.vD14832N6715(), C1935e1.vD14832N6715(), 983517213, C1935e1.vD14832N6715(), C1935e1.vD14832N6715(), -983517212), CollectionsKt.X(c1996r2.a()));
        ArrayList arrayList = new ArrayList();
        Iterator it = h02.iterator();
        while (it.hasNext()) {
            int i12 = C1996r2.f28383e;
            C1996r2.f28382d = ((i12 ^ 117) + ((i12 & 117) << 1)) % 128;
            Object next = it.next();
            int i13 = C1959j0.f28228d;
            long j10 = ((C1959j0) next).f28232b;
            C1959j0.f28227c = (((i13 | 119) << 1) - (i13 ^ 119)) % 128;
            if (j10 < 5000) {
                int i14 = C1996r2.f28383e;
                int i15 = ((i14 | 67) << 1) - (i14 ^ 67);
                int i16 = i15 % 128;
                C1996r2.f28382d = i16;
                if (i15 % 2 == 0) {
                    C1996r2.f28383e = (((i16 | 115) << 1) - (i16 ^ 115)) % 128;
                    arrayList.add(next);
                }
            }
        }
        m66constructorimpl = Result.m66constructorimpl(arrayList);
        int i17 = C1996r2.f28383e;
        C1996r2.f28382d = ((i17 & 91) + (i17 | 91)) % 128;
        List list = (List) component13.vD14832N6715(bk.component5(m66constructorimpl), CollectionsKt.emptyList());
        String str = U.f27801b;
        List<C1959j0> list2 = list;
        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10);
        ArrayList arrayList2 = new ArrayList(collectionSizeOrDefault);
        for (C1959j0 c1959j0 : list2) {
            getRightG17489.e.component9();
            getRightG17489.e.component9();
            String vD14832N6715 = P28427.Z1.f27535e.vD14832N6715();
            c1959j0.getClass();
            int i18 = C1959j0.f28227c;
            int i19 = ((i18 | 77) << 1) - (i18 ^ 77);
            C1959j0.f28228d = i19 % 128;
            if (i19 % 2 == 0) {
                throw null;
            }
            Pair pair = new Pair(vD14832N6715, c1959j0.f28231a);
            String vD14832N67152 = P28427.C1881v5.f27714e.vD14832N6715();
            int i20 = C1959j0.f28228d;
            long j11 = c1959j0.f28232b;
            C1959j0.f28227c = (((i20 | 119) << 1) - (i20 ^ 119)) % 128;
            arrayList2.add(kotlin.collections.y.q(pair, new Pair(vD14832N67152, Long.valueOf(j11))));
        }
        V1 v12 = new V1(arrayList2, str);
        int i21 = f27115E;
        int i22 = (i21 & 19) + (i21 | 19);
        f27116F = i22 % 128;
        if (i22 % 2 != 0) {
            return v12;
        }
        throw null;
    }

    @Override // com.fingerprintjs.android.fpjs_pro_internal.getEntries
    public final String component5() {
        int i10 = f27116F;
        f27115E = ((i10 & 19) + (i10 | 19)) % 128;
        L2 l22 = this.f27126f.f27263a;
        int i11 = M2.f27261d + 83;
        M2.f27262e = i11 % 128;
        if (i11 % 2 == 0) {
            l22.a();
            throw null;
        }
        String a2 = l22.a();
        if (a2 == null) {
            a2 = "";
        }
        int i12 = M2.f27262e + 39;
        M2.f27261d = i12 % 128;
        if (i12 % 2 != 0) {
            int i13 = 21 / 0;
        }
        f27116F = (f27115E + 99) % 128;
        return a2;
    }

    @Override // com.fingerprintjs.android.fpjs_pro_internal.getEntries
    public final C2021y component8() {
        int i10 = f27115E;
        int i11 = ((i10 | 83) << 1) - (i10 ^ 83);
        f27116F = i11 % 128;
        int i12 = i11 % 2;
        A2 a2 = this.f27125e;
        if (i12 == 0) {
            a2.g();
            throw null;
        }
        C2021y g8 = a2.g();
        int i13 = f27116F;
        f27115E = ((i13 & LocationRequest.PRIORITY_NO_POWER) + (i13 | LocationRequest.PRIORITY_NO_POWER)) % 128;
        return g8;
    }

    @Override // com.fingerprintjs.android.fpjs_pro_internal.getEntries
    public final gF31878 component9(ca caVar) {
        return (gF31878) e(new Object[]{this, caVar}, D3.a(), D3.a(), D3.a(), 1607140226, -1607140216, D3.a());
    }

    @Override // com.fingerprintjs.android.fpjs_pro_internal.getEntries
    public final gF31878 getContentSensitivity() {
        return (gF31878) e(new Object[]{this}, D3.a(), D3.a(), D3.a(), -2789603, 2789627, D3.a());
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0098, code lost:
    
        if (r6 == 0) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x009e, code lost:
    
        r3 = com.fingerprintjs.android.fpjs_pro_internal.C2023y1.f28540c;
        com.fingerprintjs.android.fpjs_pro_internal.C2023y1.f28541d = (((r3 | 5) << 1) - (r3 ^ 5)) % 128;
        r2 = new com.fingerprintjs.android.fpjs_pro_internal.V1(r0, r1);
        com.fingerprintjs.android.fpjs_pro_internal.C2023y1.f28541d = (com.fingerprintjs.android.fpjs_pro_internal.C2023y1.f28540c + 17) % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x009b, code lost:
    
        if (r6 == 0) goto L19;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x00de  */
    @Override // com.fingerprintjs.android.fpjs_pro_internal.getEntries
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.fingerprintjs.android.fpjs_pro_internal.gF31878 getExplicitStyle() {
        /*
            Method dump skipped, instructions count: 234
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fingerprintjs.android.fpjs_pro_internal.F.getExplicitStyle():com.fingerprintjs.android.fpjs_pro_internal.gF31878");
    }

    @Override // com.fingerprintjs.android.fpjs_pro_internal.getEntries
    public final gF31878 getKeepScreenOn() {
        int i10 = f27115E;
        int i11 = (i10 ^ 125) + ((i10 & 125) << 1);
        f27116F = i11 % 128;
        int i12 = i11 % 2;
        B0 b0 = this.f27139v;
        if (i12 != 0) {
            C1924c0 c1924c0 = C1924c0.f27971a;
            return C1924c0.a(b0.e());
        }
        C1924c0 c1924c02 = C1924c0.f27971a;
        int i13 = 13 / 0;
        return C1924c0.a(b0.e());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.fingerprintjs.android.fpjs_pro_internal.getEntries
    public final gF31878 getPivotYV11332() {
        gF31878 u12;
        f27115E = (f27116F + 57) % 128;
        C1971l2 c1971l2 = C1971l2.f28275a;
        C2004t2 c2004t2 = this.f27140w;
        c2004t2.getClass();
        try {
            Object[] objArr = {0L, new C2000s2(c2004t2), 1, null};
            Object e10 = am.e(853678683);
            if (e10 == null) {
                e10 = am.c((char) (40619 - Color.argb(0, 0, 0, 0)), 52 - (ViewConfiguration.getScrollBarFadeDuration() >> 16), 223 - (ViewConfiguration.getScrollFriction() > BitmapDescriptorFactory.HUE_RED ? 1 : (ViewConfiguration.getScrollFriction() == BitmapDescriptorFactory.HUE_RED ? 0 : -1)), 991024125, "component5", new Class[]{Long.TYPE, Function0.class, Integer.TYPE, Object.class});
            }
            N14263A23323 n14263a23323 = (N14263A23323) ((Method) e10).invoke(null, objArr);
            String str = C1971l2.f28276b;
            if (n14263a23323 instanceof component8) {
                u12 = new V1((Map) ((component8) n14263a23323).component9, str);
            } else {
                if (!(n14263a23323 instanceof setTopP6481)) {
                    throw new NoWhenBranchMatchedException();
                }
                Throwable th2 = (Throwable) ((setTopP6481) n14263a23323).vD14832N6715;
                u12 = new U1(str, null, ((th2 instanceof C1920b1) || (th2.getCause() instanceof C1920b1)) ? component2.b.C0001b.f28002f : component2.b.a.f27999f);
            }
            f27116F = (f27115E + 45) % 128;
            return u12;
        } catch (Throwable th3) {
            Throwable cause = th3.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th3;
        }
    }

    @Override // com.fingerprintjs.android.fpjs_pro_internal.getEntries
    public final gF31878 hY16199() {
        return (gF31878) e(new Object[]{this}, D3.a(), D3.a(), D3.a(), 2049128453, -2049128452, D3.a());
    }

    public final C2012v2 i() {
        int i10 = f27115E;
        int i11 = (i10 & 107) + (i10 | 107);
        f27116F = i11 % 128;
        int i12 = i11 % 2;
        Lazy lazy = this.f27119C;
        if (i12 == 0) {
            throw null;
        }
        C2012v2 c2012v2 = (C2012v2) lazy.getValue();
        int i13 = f27115E + 81;
        f27116F = i13 % 128;
        if (i13 % 2 != 0) {
            return c2012v2;
        }
        throw null;
    }

    @Override // com.fingerprintjs.android.fpjs_pro_internal.getEntries
    public final C1986p iA15411() {
        return (C1986p) e(new Object[]{this}, D3.a(), D3.a(), D3.a(), -741013399, 741013418, D3.a());
    }

    @Override // com.fingerprintjs.android.fpjs_pro_internal.getEntries
    public final gF31878 jC6958() {
        return (gF31878) e(new Object[]{this}, D3.a(), D3.a(), D3.a(), 969100476, -969100454, D3.a());
    }

    @Override // com.fingerprintjs.android.fpjs_pro_internal.getEntries
    public final C1997s kC4266() {
        return (C1997s) e(new Object[]{this}, D3.a(), D3.a(), D3.a(), -793045763, 793045784, D3.a());
    }

    @Override // com.fingerprintjs.android.fpjs_pro_internal.getEntries
    public final gF31878 kP9958() {
        int i10 = f27115E;
        int i11 = (i10 ^ 69) + ((i10 & 69) << 1);
        f27116F = i11 % 128;
        if (i11 % 2 == 0) {
            p3 p3Var = p3.f28353a;
            new V1(ae.INSTANCE.D8871(), p3.f28354b);
            throw null;
        }
        p3 p3Var2 = p3.f28353a;
        V1 v12 = new V1(ae.INSTANCE.D8871(), p3.f28354b);
        int i12 = f27116F + 1;
        f27115E = i12 % 128;
        if (i12 % 2 == 0) {
            return v12;
        }
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.fingerprintjs.android.fpjs_pro_internal.getEntries
    public final Pair lN31375() {
        Object obj;
        N14263A23323 b7 = this.f27128h.b(P28427.C1765h1.f27598e.vD14832N6715());
        if (b7 instanceof component8) {
            FileTimestamps fileTimestamps = (FileTimestamps) ((component8) b7).component9;
            b7 = new component8(new Pair(Long.valueOf(((Long) FileTimestamps.b(new Object[]{fileTimestamps}, G2.a(), G2.a(), 1844385793, G2.a(), G2.a(), -1844385793)).longValue()), Long.valueOf(((Long) FileTimestamps.b(new Object[]{fileTimestamps}, G2.a(), G2.a(), -1003895096, G2.a(), G2.a(), 1003895097)).longValue())));
        } else if (!(b7 instanceof setTopP6481)) {
            throw new NoWhenBranchMatchedException();
        }
        Pair pair = (Pair) component13.a(b7);
        C1972l3 c1972l3 = C1972l3.f28277a;
        Long l10 = pair != null ? (Long) pair.getFirst() : null;
        String str = C1972l3.f28278b;
        Object u12 = l10 == null ? new U1(str, null, component2.b.a.f27999f) : new V1(l10.toString(), str);
        C2015w1 c2015w1 = C2015w1.f28494a;
        Long l11 = pair != null ? (Long) pair.getSecond() : null;
        String str2 = C2015w1.f28495b;
        int i10 = C2015w1.f28496c;
        C2015w1.f28497d = ((i10 ^ 95) + ((i10 & 95) << 1)) % 128;
        if (l11 == null) {
            obj = new U1(str2, null, component2.b.a.f27999f);
        } else {
            V1 v12 = new V1(l11.toString(), str2);
            int i11 = C2015w1.f28497d;
            C2015w1.f28496c = ((i11 ^ 99) + ((i11 & 99) << 1)) % 128;
            obj = v12;
        }
        return new Pair(u12, obj);
    }

    @Override // com.fingerprintjs.android.fpjs_pro_internal.getEntries
    public final gF31878 mG25782() {
        return (gF31878) e(new Object[]{this}, D3.a(), D3.a(), D3.a(), 2048018515, -2048018499, D3.a());
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x009e, code lost:
    
        if (r0 != null) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x00d4, code lost:
    
        com.fingerprintjs.android.fpjs_pro_internal.B3.f26994c = (com.fingerprintjs.android.fpjs_pro_internal.B3.f26995d + 69) % 128;
        r3 = new com.fingerprintjs.android.fpjs_pro_internal.U1(r1, null, com.fingerprintjs.android.fpjs_pro_internal.component2.b.a.f27999f);
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x00e3, code lost:
    
        r0 = com.fingerprintjs.android.fpjs_pro_internal.F.f27115E;
        com.fingerprintjs.android.fpjs_pro_internal.F.f27116F = ((r0 ^ 27) + ((r0 & 27) << 1)) % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x00ef, code lost:
    
        return r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x00a3, code lost:
    
        r7 = r7 + 3;
        com.fingerprintjs.android.fpjs_pro_internal.B3.f26995d = r7 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x00a9, code lost:
    
        if ((r7 % 2) == 0) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x00af, code lost:
    
        if (r0.length() != 0) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x00b2, code lost:
    
        r3 = com.fingerprintjs.android.fpjs_pro_internal.B3.f26994c;
        com.fingerprintjs.android.fpjs_pro_internal.B3.f26995d = (((r3 | 45) << 1) - (r3 ^ 45)) % 128;
        r3 = new com.fingerprintjs.android.fpjs_pro_internal.V1(r0, r1);
        r0 = com.fingerprintjs.android.fpjs_pro_internal.B3.f26995d + 65;
        com.fingerprintjs.android.fpjs_pro_internal.B3.f26994c = r0 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x00cc, code lost:
    
        if ((r0 % 2) != 0) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x00cf, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00d0, code lost:
    
        r0.getClass();
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00d3, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00a1, code lost:
    
        if (r0 != null) goto L17;
     */
    @Override // com.fingerprintjs.android.fpjs_pro_internal.getEntries
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.fingerprintjs.android.fpjs_pro_internal.gF31878 oD4563() {
        /*
            Method dump skipped, instructions count: 249
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fingerprintjs.android.fpjs_pro_internal.F.oD4563():com.fingerprintjs.android.fpjs_pro_internal.gF31878");
    }

    @Override // com.fingerprintjs.android.fpjs_pro_internal.getEntries
    public final gF31878 openContextMenu() {
        int i10 = f27115E;
        int i11 = (i10 ^ 111) + ((i10 & 111) << 1);
        f27116F = i11 % 128;
        int i12 = i11 % 2;
        Z z5 = this.f27143z;
        if (i12 != 0) {
            C1929d0 c1929d0 = C1929d0.f28017a;
            return C1929d0.a(z5.a());
        }
        C1929d0 c1929d02 = C1929d0.f28017a;
        C1929d0.a(z5.a());
        throw null;
    }

    @Override // com.fingerprintjs.android.fpjs_pro_internal.getEntries
    public final C1990q rP23717() {
        return (C1990q) e(new Object[]{this}, D3.a(), D3.a(), D3.a(), -1715720553, 1715720558, D3.a());
    }

    @Override // com.fingerprintjs.android.fpjs_pro_internal.getEntries
    public final C2009v sG29839() {
        return (C2009v) e(new Object[]{this}, D3.a(), D3.a(), D3.a(), 816854120, -816854108, D3.a());
    }

    @Override // com.fingerprintjs.android.fpjs_pro_internal.getEntries
    public final gF31878 setContentDescriptionR23122() {
        int i10 = f27116F + 35;
        f27115E = i10 % 128;
        int i11 = i10 % 2;
        A3 a32 = this.f27133o;
        if (i11 != 0) {
            P2 p22 = P2.f27326a;
            P2.a(a32.c());
            throw null;
        }
        P2 p23 = P2.f27326a;
        V1 a2 = P2.a(a32.c());
        int i12 = f27115E;
        f27116F = ((i12 & 31) + (i12 | 31)) % 128;
        return a2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.fingerprintjs.android.fpjs_pro_internal.getEntries
    public final gF31878 setContentSensitivity() {
        gF31878 gf31878;
        f27115E = (f27116F + 101) % 128;
        B b7 = B.f26959a;
        P0 p02 = this.f27135q;
        p02.getClass();
        try {
            Object[] objArr = {0L, new M0(p02), 1, null};
            Object e10 = am.e(853678683);
            if (e10 == null) {
                e10 = am.c((char) (40619 - Drawable.resolveOpacity(0, 0)), 52 - (ViewConfiguration.getScrollDefaultDelay() >> 16), 222 - ExpandableListView.getPackedPositionGroup(0L), 991024125, "component5", new Class[]{Long.TYPE, Function0.class, Integer.TYPE, Object.class});
            }
            N14263A23323 n14263a23323 = (N14263A23323) ((Method) e10).invoke(null, objArr);
            int i10 = P0.f27319b;
            P0.f27320c = ((i10 & 29) + (i10 | 29)) % 128;
            String str = B.f26960b;
            int i11 = B.f26961c;
            B.f26962d = ((i11 & 35) + (i11 | 35)) % 128;
            if (n14263a23323 instanceof component8) {
                gf31878 = new V1((String) ((component8) n14263a23323).component9, str);
            } else {
                if (!(n14263a23323 instanceof setTopP6481)) {
                    throw new NoWhenBranchMatchedException();
                }
                U1 u12 = new U1(str, null, component2.b.a.f27999f);
                int i12 = B.f26962d;
                int i13 = (i12 ^ 13) + ((i12 & 13) << 1);
                B.f26961c = i13 % 128;
                if (i13 % 2 != 0) {
                    int i14 = 28 / 0;
                }
                gf31878 = u12;
            }
            int i15 = f27116F;
            f27115E = (((i15 | 121) << 1) - (i15 ^ 121)) % 128;
            return gf31878;
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th2;
        }
    }

    @Override // com.fingerprintjs.android.fpjs_pro_internal.getEntries
    public final gF31878 setOnKeyListenerQ12088() {
        int i10 = f27116F;
        int i11 = (i10 ^ 15) + ((i10 & 15) << 1);
        f27115E = i11 % 128;
        int i12 = i11 % 2;
        C1962j3 c1962j3 = this.f27118B;
        if (i12 == 0) {
            o3 o3Var = o3.f28342a;
            return o3.a(c1962j3.c());
        }
        o3 o3Var2 = o3.f28342a;
        o3.a(c1962j3.c());
        throw null;
    }

    @Override // com.fingerprintjs.android.fpjs_pro_internal.getEntries
    public final gF31878 setOnLongClickListener() {
        return (gF31878) e(new Object[]{this}, D3.a(), D3.a(), D3.a(), -1243521419, 1243521433, D3.a());
    }

    @Override // com.fingerprintjs.android.fpjs_pro_internal.getEntries
    public final C2001t setPivotYN16904() {
        int i10 = f27116F;
        int i11 = (i10 & 17) + (i10 | 17);
        f27115E = i11 % 128;
        int i12 = i11 % 2;
        A2 a2 = this.f27125e;
        if (i12 == 0) {
            return (C2001t) A2.e(new Object[]{a2}, C1946g2.b(), C1946g2.b(), C1946g2.b(), 146726287, -146726283, C1946g2.b());
        }
        throw null;
    }

    @Override // com.fingerprintjs.android.fpjs_pro_internal.getEntries
    public final gF31878 setScrollXT29053() {
        int i10 = f27115E;
        int i11 = (i10 & 5) + (i10 | 5);
        f27116F = i11 % 128;
        int i12 = i11 % 2;
        x3 x3Var = this.f27132l;
        if (i12 != 0) {
            C1939f0 c1939f0 = C1939f0.f28052a;
            return C1939f0.a(x3Var.a());
        }
        C1939f0 c1939f02 = C1939f0.f28052a;
        C1939f0.a(x3Var.a());
        throw null;
    }

    @Override // com.fingerprintjs.android.fpjs_pro_internal.getEntries
    public final C2025z setTopP6481() {
        C2025z a2;
        int i10 = f27116F + 31;
        f27115E = i10 % 128;
        int i11 = i10 % 2;
        A2 a22 = this.f27125e;
        if (i11 != 0) {
            a2 = a22.a();
            int i12 = 25 / 0;
        } else {
            a2 = a22.a();
        }
        int i13 = f27116F + 125;
        f27115E = i13 % 128;
        if (i13 % 2 != 0) {
            int i14 = 56 / 0;
        }
        return a2;
    }

    @Override // com.fingerprintjs.android.fpjs_pro_internal.getEntries
    public final gF31878 setTopP6481U32634() {
        f27115E = (f27116F + 83) % 128;
        E1 e12 = E1.f27090a;
        C2012v2 i10 = i();
        String str = E1.f27091b;
        gF31878 u12 = i10.b().isEmpty() ? new U1(str, null, component2.b.a.f27999f) : new V1(i10.b(), str);
        f27115E = (f27116F + 59) % 128;
        return u12;
    }

    @Override // com.fingerprintjs.android.fpjs_pro_internal.getEntries
    public final gF31878 setYL16781T19680() {
        return (gF31878) e(new Object[]{this}, D3.a(), D3.a(), D3.a(), -126306188, 126306203, D3.a());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.fingerprintjs.android.fpjs_pro_internal.getEntries
    public final gF31878 tR25644() {
        gF31878 u12;
        int i10 = f27115E;
        f27116F = ((i10 ^ 29) + ((i10 & 29) << 1)) % 128;
        C1967k3 c1967k3 = C1967k3.f28257a;
        P0 p02 = this.f27135q;
        p02.getClass();
        try {
            Object[] objArr = {0L, new N0(p02), 1, null};
            Object e10 = am.e(853678683);
            if (e10 == null) {
                e10 = am.c((char) (40619 - (ViewConfiguration.getKeyRepeatTimeout() >> 16)), 51 - TextUtils.lastIndexOf("", '0', 0, 0), (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 222, 991024125, "component5", new Class[]{Long.TYPE, Function0.class, Integer.TYPE, Object.class});
            }
            N14263A23323 n14263a23323 = (N14263A23323) ((Method) e10).invoke(null, objArr);
            P0.f27320c = (P0.f27319b + 99) % 128;
            String str = C1967k3.f28258b;
            int i11 = C1967k3.f28259c;
            C1967k3.f28260d = ((i11 & 83) + (i11 | 83)) % 128;
            if (n14263a23323 instanceof component8) {
                u12 = new V1((String) ((component8) n14263a23323).component9, str);
                int i12 = C1967k3.f28260d;
                int i13 = ((i12 | 39) << 1) - (i12 ^ 39);
                C1967k3.f28259c = i13 % 128;
                if (i13 % 2 != 0) {
                    throw null;
                }
            } else {
                if (!(n14263a23323 instanceof setTopP6481)) {
                    throw new NoWhenBranchMatchedException();
                }
                u12 = new U1(str, null, component2.b.a.f27999f);
            }
            f27115E = (f27116F + 75) % 128;
            return u12;
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th2;
        }
    }

    @Override // com.fingerprintjs.android.fpjs_pro_internal.getEntries
    public final String vD14832N6715() {
        int i10 = f27115E;
        int i11 = (i10 ^ 119) + ((i10 & 119) << 1);
        f27116F = i11 % 128;
        int i12 = i11 % 2;
        M2 m22 = this.f27126f;
        if (i12 == 0) {
            m22.a();
            throw null;
        }
        String a2 = m22.a();
        int i13 = f27116F;
        int i14 = (i13 & 39) + (i13 | 39);
        f27115E = i14 % 128;
        if (i14 % 2 != 0) {
            int i15 = 23 / 0;
        }
        return a2;
    }

    @Override // com.fingerprintjs.android.fpjs_pro_internal.getEntries
    public final gF31878 xQ31420() {
        return (gF31878) e(new Object[]{this}, D3.a(), D3.a(), D3.a(), 730784270, -730784263, D3.a());
    }

    @Override // com.fingerprintjs.android.fpjs_pro_internal.getEntries
    public final gF31878 yY18494() {
        return (gF31878) e(new Object[]{this}, D3.a(), D3.a(), D3.a(), -21615416, 21615441, D3.a());
    }

    @Override // com.fingerprintjs.android.fpjs_pro_internal.getEntries
    public final C2013w component9() {
        return (C2013w) e(new Object[]{this}, D3.a(), D3.a(), D3.a(), 1311183466, -1311183462, D3.a());
    }
}
