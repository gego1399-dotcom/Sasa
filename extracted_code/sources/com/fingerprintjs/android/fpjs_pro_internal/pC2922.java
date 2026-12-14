package com.fingerprintjs.android.fpjs_pro_internal;

import G0.C0398g;
import android.location.Location;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.fingerprintjs.android.fpjs_pro_internal.T2;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes3.dex */
public final class pC2922 {

    /* renamed from: c, reason: collision with root package name */
    public static int f28355c = 0;

    /* renamed from: d, reason: collision with root package name */
    public static int f28356d = 0;

    /* renamed from: e, reason: collision with root package name */
    public static int f28357e = 0;

    /* renamed from: f, reason: collision with root package name */
    public static int f28358f = 1;

    /* renamed from: a, reason: collision with root package name */
    public final getAutofillType f28359a;

    /* renamed from: b, reason: collision with root package name */
    public final A3 f28360b;

    public pC2922(getAutofillType getautofilltype, A3 a32) {
        this.f28359a = getautofilltype;
        this.f28360b = a32;
    }

    public static final /* synthetic */ Q1 a(pC2922 pc2922, Location location, String str, int i10) {
        int i11 = f28358f + 83;
        f28357e = i11 % 128;
        int i12 = i11 % 2;
        Q1 d7 = pc2922.d(location, str, i10);
        if (i12 != 0) {
            int i13 = 20 / 0;
        }
        return d7;
    }

    public static /* synthetic */ Object c(Object[] objArr, int i10, int i11, int i12, int i13, int i14, int i15) {
        Object m66constructorimpl;
        int i16 = ~i14;
        int i17 = ~i12;
        int i18 = ~(i16 | i17);
        int i19 = (~((~i10) | i16)) | i18;
        int i20 = (~(i10 | i16)) | i18;
        int i21 = ~(i17 | i14);
        int i22 = ((-1146093568) * i13) + ((-1784676352) * i11) + ((-370147328) * i15) + (23337000 * i21) + (i20 * 23337000) + (i19 * 23337000) + ((-393484327) * i12) + ((i14 * (-393484327)) - 513802240);
        int j10 = Re.j.j(i13, -1414784667, (104229478 * i11) + i14 + i12 + i15);
        int i23 = i21 * 872;
        int k10 = Re.j.k(j10, 964034560, ((-87465523) * i13) + ((-1692676330) * i11) + (256726089 * i15) + i23 + (i20 * 872) + (i19 * 872) + (i12 * 256725217) + ((i14 * 256725217) - 1927268364), -1055260672, ((-1043988480) * j10) + i22);
        if (k10 == 1) {
            pC2922 pc2922 = (pC2922) objArr[0];
            long longValue = ((Number) objArr[1]).longValue();
            int intValue = ((Number) objArr[2]).intValue();
            ArrayList arrayList = new ArrayList();
            try {
                Object[] objArr2 = {Long.valueOf(longValue), r3, r3, new Q2(pc2922, intValue, arrayList), 6, null};
                Boolean bool = Boolean.FALSE;
                Object e10 = am.e(-1815327613);
                if (e10 == null) {
                    char keyRepeatTimeout = (char) (40619 - (ViewConfiguration.getKeyRepeatTimeout() >> 16));
                    int packedPositionGroup = 52 - ExpandableListView.getPackedPositionGroup(0L);
                    int mode = 222 - View.MeasureSpec.getMode(0);
                    Class cls = Long.TYPE;
                    Class cls2 = Boolean.TYPE;
                    e10 = am.c(keyRepeatTimeout, packedPositionGroup, mode, -1707113179, "setPivotYN16904", new Class[]{cls, cls2, cls2, Function1.class, Integer.TYPE, Object.class});
                }
                ((Method) e10).invoke(null, objArr2);
                f28357e = (f28358f + 67) % 128;
                return arrayList;
            } catch (Throwable th2) {
                Throwable cause = th2.getCause();
                if (cause != null) {
                    throw cause;
                }
                throw th2;
            }
        }
        if (k10 == 2) {
            try {
                Object[] objArr3 = {Long.valueOf(((Number) objArr[1]).longValue()), r1, r1, new R2((pC2922) objArr[0], ((Number) objArr[2]).intValue()), 6, null};
                Boolean bool2 = Boolean.FALSE;
                Object e11 = am.e(-1815327613);
                if (e11 == null) {
                    char doubleTapTimeout = (char) ((ViewConfiguration.getDoubleTapTimeout() >> 16) + 40619);
                    int lastIndexOf = 51 - TextUtils.lastIndexOf("", '0', 0, 0);
                    int i24 = 223 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1));
                    Class cls3 = Long.TYPE;
                    Class cls4 = Boolean.TYPE;
                    e11 = am.c(doubleTapTimeout, lastIndexOf, i24, -1707113179, "setPivotYN16904", new Class[]{cls3, cls4, cls4, Function1.class, Integer.TYPE, Object.class});
                }
                Q1 q12 = (Q1) component13.vD14832N6715((N14263A23323) ((Method) e11).invoke(null, objArr3), null);
                int i25 = f28358f;
                int i26 = (i25 & 119) + (i25 | 119);
                f28357e = i26 % 128;
                if (i26 % 2 != 0) {
                    int i27 = 80 / 0;
                }
                return q12;
            } catch (Throwable th3) {
                Throwable cause2 = th3.getCause();
                if (cause2 != null) {
                    throw cause2;
                }
                throw th3;
            }
        }
        if (k10 != 3) {
            pC2922 pc29222 = (pC2922) objArr[0];
            int i28 = f28358f;
            int i29 = ((i28 | 1) << 1) - (i28 ^ 1);
            f28357e = i29 % 128;
            int i30 = i29 % 2;
            getAutofillType getautofilltype = pc29222.f28359a;
            if (i30 != 0) {
                int i31 = 60 / 0;
            }
            return getautofilltype;
        }
        pC2922 pc29223 = (pC2922) objArr[0];
        Location location = (Location) objArr[1];
        int intValue2 = ((Number) objArr[2]).intValue();
        int i32 = f28358f + 41;
        f28357e = i32 % 128;
        try {
        } catch (Throwable th4) {
            Result.Companion companion = Result.INSTANCE;
            m66constructorimpl = Result.m66constructorimpl(ResultKt.createFailure(th4));
        }
        if (i32 % 2 != 0) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m66constructorimpl((List) getAutofillType.d(new Object[]{pc29223.f28359a, Double.valueOf(location.getLatitude()), Double.valueOf(location.getLongitude()), Integer.valueOf(intValue2)}, H.b(), -293866505, H.b(), 293866505, H.b(), H.b()));
            throw null;
        }
        Result.Companion companion3 = Result.INSTANCE;
        m66constructorimpl = Result.m66constructorimpl((List) getAutofillType.d(new Object[]{pc29223.f28359a, Double.valueOf(location.getLatitude()), Double.valueOf(location.getLongitude()), Integer.valueOf(intValue2)}, H.b(), -293866505, H.b(), 293866505, H.b(), H.b()));
        try {
            Object[] objArr4 = {bk.component5(m66constructorimpl)};
            Object e12 = am.e(-74278770);
            if (e12 == null) {
                e12 = am.c((char) (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), (ViewConfiguration.getTapTimeout() >> 16) + 52, View.MeasureSpec.getMode(0) + 584, -228503256, "setPivotYN16904", new Class[]{N14263A23323.class});
            }
            List list = (List) component13.vD14832N6715((N14263A23323) ((Method) e12).invoke(null, objArr4), CollectionsKt.emptyList());
            int i33 = f28357e;
            f28358f = ((i33 & 21) + (i33 | 21)) % 128;
            return list;
        } catch (Throwable th5) {
            Throwable cause3 = th5.getCause();
            if (cause3 != null) {
                throw cause3;
            }
            throw th5;
        }
    }

    public static int vD14832N6715() {
        int i10 = f28355c;
        int i11 = i10 % 9877657;
        f28355c = i10 + 1;
        if (i11 != 0) {
            return f28356d;
        }
        int myTid = Process.myTid();
        f28356d = myTid;
        return myTid;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final N14263A23323 b(C1932d3 c1932d3) {
        Object m66constructorimpl;
        List emptyList;
        Object component8Var;
        try {
            Result.Companion companion = Result.INSTANCE;
            if (this.f28360b.c().isEmpty()) {
                component8Var = new setTopP6481(T2.b.f27797a);
                int i10 = f28358f;
                f28357e = ((i10 ^ 25) + ((i10 & 25) << 1)) % 128;
            } else {
                int b7 = H.b();
                if (((Boolean) getAutofillType.d(new Object[0], H.b(), 492386782, H.b(), -492386778, b7, H.b())).booleanValue()) {
                    boolean z5 = c1932d3.f28034j;
                    long j10 = c1932d3.f28035k;
                    int i11 = c1932d3.f28036l;
                    if (z5) {
                        long currentTimeMillis = System.currentTimeMillis();
                        Q1 q12 = (Q1) c(new Object[]{this, Long.valueOf(j10), Integer.valueOf(i11)}, C1959j0.a(), C1959j0.a(), -499256143, C1959j0.a(), 499256145, C1959j0.a());
                        long currentTimeMillis2 = (currentTimeMillis + j10) - System.currentTimeMillis();
                        if (currentTimeMillis2 > 0) {
                            int i12 = f28358f;
                            int i13 = (i12 ^ 43) + ((i12 & 43) << 1);
                            f28357e = i13 % 128;
                            if (i13 % 2 != 0) {
                                throw null;
                            }
                            emptyList = (List) c(new Object[]{this, Long.valueOf(currentTimeMillis2), Integer.valueOf(i11)}, C1959j0.a(), C1959j0.a(), 1825656507, C1959j0.a(), -1825656506, C1959j0.a());
                        } else {
                            emptyList = CollectionsKt.emptyList();
                            f28358f = (f28357e + 81) % 128;
                        }
                        C0398g c0398g = new C0398g(2);
                        ArrayList arrayList = c0398g.f5385b;
                        c0398g.i(q12);
                        c0398g.j(emptyList.toArray(new Q1[0]));
                        component8Var = new component8(CollectionsKt.Y(arrayList.toArray(new Q1[arrayList.size()])));
                    } else {
                        component8Var = new setTopP6481(T2.c.f27798a);
                        int i14 = f28357e;
                        f28358f = ((i14 & 27) + (i14 | 27)) % 128;
                    }
                } else {
                    component8Var = new setTopP6481(T2.a.f27796a);
                    f28358f = (f28357e + 15) % 128;
                }
            }
            m66constructorimpl = Result.m66constructorimpl(component8Var);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            m66constructorimpl = Result.m66constructorimpl(ResultKt.createFailure(th2));
        }
        N14263A23323 component5 = bk.component5(m66constructorimpl);
        if (component5 instanceof component8) {
            int i15 = f28357e + 53;
            f28358f = i15 % 128;
            if (i15 % 2 == 0) {
                throw null;
            }
        } else {
            if (!(component5 instanceof setTopP6481)) {
                throw new NoWhenBranchMatchedException();
            }
            component5 = new setTopP6481(T2.d.f27799a);
        }
        N14263A23323 D8871 = bk.D8871(component5);
        int i16 = f28358f;
        f28357e = ((i16 & 7) + (i16 | 7)) % 128;
        return D8871;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0074, code lost:
    
        r0 = r19.isFromMockProvider();
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0078, code lost:
    
        r7 = com.fingerprintjs.android.fpjs_pro_internal.pC2922.f28358f;
        com.fingerprintjs.android.fpjs_pro_internal.pC2922.f28357e = (((r7 | 123) << 1) - (r7 ^ 123)) % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x008a, code lost:
    
        r0 = kotlin.Result.m66constructorimpl(java.lang.Boolean.valueOf(r0));
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0092, code lost:
    
        r7 = com.fingerprintjs.android.fpjs_pro_internal.pC2922.f28358f;
        com.fingerprintjs.android.fpjs_pro_internal.pC2922.f28357e = (((r7 | 67) << 1) - (r7 ^ 67)) % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:4:0x0018, code lost:
    
        if (r19 == null) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0086, code lost:
    
        r0 = r19.isMock();
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x006c, code lost:
    
        r0 = kotlin.Result.INSTANCE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x002c, code lost:
    
        r6 = (java.util.List) c(new java.lang.Object[]{r18, r19, java.lang.Integer.valueOf(r21)}, com.fingerprintjs.android.fpjs_pro_internal.C1959j0.a(), com.fingerprintjs.android.fpjs_pro_internal.C1959j0.a(), -308427295, com.fingerprintjs.android.fpjs_pro_internal.C1959j0.a(), 308427298, com.fingerprintjs.android.fpjs_pro_internal.C1959j0.a());
        r0 = com.fingerprintjs.android.fpjs_pro_internal.pC2922.f28357e + 67;
        com.fingerprintjs.android.fpjs_pro_internal.pC2922.f28358f = r0 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0072, code lost:
    
        if (android.os.Build.VERSION.SDK_INT >= 31) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x006a, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00a0, code lost:
    
        r7 = kotlin.Result.INSTANCE;
        r0 = kotlin.Result.m66constructorimpl(kotlin.ResultKt.createFailure(r0));
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x001d, code lost:
    
        r1 = (r0 & 93) + (r0 | 93);
        com.fingerprintjs.android.fpjs_pro_internal.pC2922.f28357e = r1 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0028, code lost:
    
        if ((r1 % 2) != 0) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x002a, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x002b, code lost:
    
        throw null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x001b, code lost:
    
        if (r19 == null) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x005f, code lost:
    
        if ((r0 % 2) != 0) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0061, code lost:
    
        r0 = kotlin.Result.INSTANCE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0067, code lost:
    
        if (android.os.Build.VERSION.SDK_INT >= 48) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0144 A[Catch: all -> 0x016b, TryCatch #2 {all -> 0x016b, blocks: (B:28:0x013a, B:30:0x0144, B:31:0x016d), top: B:27:0x013a }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x01ad A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x01ae  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.fingerprintjs.android.fpjs_pro_internal.Q1 d(android.location.Location r19, java.lang.String r20, int r21) {
        /*
            Method dump skipped, instructions count: 447
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fingerprintjs.android.fpjs_pro_internal.pC2922.d(android.location.Location, java.lang.String, int):com.fingerprintjs.android.fpjs_pro_internal.Q1");
    }
}
