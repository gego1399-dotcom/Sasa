package com.fingerprintjs.android.fpjs_pro_internal;

import android.content.Context;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.huawei.hms.android.SystemUtils;
import java.lang.reflect.Method;
import kotlin.Result;
import kotlin.jvm.functions.Function0;

/* renamed from: com.fingerprintjs.android.fpjs_pro_internal.o1, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1984o1 {

    /* renamed from: b, reason: collision with root package name */
    public static int f28334b = 0;

    /* renamed from: c, reason: collision with root package name */
    public static int f28335c = 0;

    /* renamed from: d, reason: collision with root package name */
    public static int f28336d = 0;

    /* renamed from: e, reason: collision with root package name */
    public static int f28337e = 1;

    /* renamed from: a, reason: collision with root package name */
    public final Context f28338a;

    public C1984o1(Context context) {
        this.f28338a = context;
    }

    public static final /* synthetic */ String a(int i10) {
        int i11 = f28336d;
        int i12 = (i11 & 5) + (i11 | 5);
        f28337e = i12 % 128;
        int i13 = i12 % 2;
        String c2 = c(i10);
        if (i13 == 0) {
            int i14 = 79 / 0;
        }
        return c2;
    }

    public static /* synthetic */ String b(Object[] objArr, int i10, int i11, int i12, int i13, int i14, int i15) {
        int i16 = ~i14;
        int i17 = ~(i16 | i11);
        int i18 = ~(i11 | i14);
        int i19 = i16 | (~i11);
        int i20 = i18 | (~(i19 | i12));
        int i21 = (~i12) | i19;
        int i22 = (748945408 * i13) + (1924136960 * i10) + ((-1666056192) * i15) + (1283506547 * i21) + ((-1283506547) * i20) + (1727954202 * i17) + ((-382549644) * i14) + (1345404558 * i11) + 1061748736;
        int j10 = Re.j.j(i13, -1730424158, (1134938392 * i10) + i11 + i14 + i15);
        int i23 = i20 * (-471);
        int i24 = i21 * 471;
        int k10 = Re.j.k(j10, -1605042176, ((-1338016710) * i13) + ((-1451741640) * i10) + (1914918157 * i15) + i24 + i23 + (i17 * (-942)) + (i14 * 1914918628) + (i11 * 1914917686) + 639827133, -230752256, (912850944 * j10) + i22);
        Object obj = "";
        if (k10 != 1) {
            try {
                Object[] objArr2 = {0L, r2, r2, new C1975m1((C1984o1) objArr[0]), 7, null};
                Boolean bool = Boolean.FALSE;
                Object e10 = am.e(373658851);
                if (e10 == null) {
                    char touchSlop = (char) (ViewConfiguration.getTouchSlop() >> 8);
                    int indexOf = 51 - TextUtils.indexOf((CharSequence) "", '0', 0);
                    int normalizeMetaState = KeyEvent.normalizeMetaState(0) + 904;
                    Class cls = Long.TYPE;
                    Class cls2 = Boolean.TYPE;
                    e10 = am.c(touchSlop, indexOf, normalizeMetaState, 532045125, "D8871", new Class[]{cls, cls2, cls2, Function0.class, Integer.TYPE, Object.class});
                }
                Object invoke = ((Method) e10).invoke(null, objArr2);
                if (Result.m72isFailureimpl(invoke)) {
                    int i25 = (f28337e + 35) % 128;
                    f28336d = i25;
                    f28337e = (i25 + 117) % 128;
                } else {
                    int i26 = f28337e;
                    f28336d = (((i26 | 11) << 1) - (i26 ^ 11)) % 128;
                    obj = invoke;
                }
                return (String) obj;
            } catch (Throwable th2) {
                Throwable cause = th2.getCause();
                if (cause != null) {
                    throw cause;
                }
                throw th2;
            }
        }
        try {
            Object[] objArr3 = {0L, r2, r2, new C1980n1((C1984o1) objArr[0]), 7, null};
            Boolean bool2 = Boolean.FALSE;
            Object e11 = am.e(373658851);
            if (e11 == null) {
                char normalizeMetaState2 = (char) KeyEvent.normalizeMetaState(0);
                int packedPositionChild = ExpandableListView.getPackedPositionChild(0L) + 53;
                int scrollBarFadeDuration = (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 904;
                Class cls3 = Long.TYPE;
                Class cls4 = Boolean.TYPE;
                e11 = am.c(normalizeMetaState2, packedPositionChild, scrollBarFadeDuration, 532045125, "D8871", new Class[]{cls3, cls4, cls4, Function0.class, Integer.TYPE, Object.class});
            }
            Object invoke2 = ((Method) e11).invoke(null, objArr3);
            if (Result.m72isFailureimpl(invoke2)) {
                int i27 = f28337e;
                int i28 = (i27 & 59) + (i27 | 59);
                f28336d = i28 % 128;
                if (i28 % 2 != 0) {
                    throw null;
                }
            } else {
                obj = invoke2;
            }
            return (String) obj;
        } catch (Throwable th3) {
            Throwable cause2 = th3.getCause();
            if (cause2 != null) {
                throw cause2;
            }
            throw th3;
        }
    }

    public static String c(int i10) {
        int i11 = f28337e;
        int i12 = (((i11 | 99) << 1) - (i11 ^ 99)) % 128;
        f28336d = i12;
        switch (i10) {
            case 2:
                int i13 = i11 + 47;
                f28336d = i13 % 128;
                if (i13 % 2 == 0) {
                    return "good";
                }
                throw null;
            case 3:
                return "overheat";
            case 4:
                f28336d = (i11 + 85) % 128;
                return "dead";
            case 5:
                return "over voltage";
            case 6:
                int i14 = i12 + 15;
                f28337e = i14 % 128;
                if (i14 % 2 != 0) {
                    return "unspecified failure";
                }
                throw null;
            case 7:
                return "cold";
            default:
                return SystemUtils.UNKNOWN;
        }
    }

    public static final /* synthetic */ Context d(C1984o1 c1984o1) {
        int i10 = (f28336d + 71) % 128;
        f28337e = i10;
        Context context = c1984o1.f28338a;
        f28336d = (((i10 | 25) << 1) - (i10 ^ 25)) % 128;
        return context;
    }
}
