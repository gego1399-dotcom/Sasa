package h1;

import androidx.recyclerview.widget.LinearLayoutManager;
import com.google.android.material.button.MaterialButton;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.oppwa.mobile.connect.BuildConfig;
import dl.InterfaceC3054m;
import g0.AbstractC3328c;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Result;
import kotlin.jvm.internal.Intrinsics;
import ll.C4174c;
import ll.C4176e;
import mi.C4287g;
import org.chromium.net.impl.JavaUploadDataSinkBase;
import ve.C5056a;

/* renamed from: h1.l, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract /* synthetic */ class AbstractC3533l {
    public static /* synthetic */ String A(int i10) {
        if (i10 == 1) {
            return "LEGACY";
        }
        if (i10 == 2) {
            return "LATEST";
        }
        throw null;
    }

    public static /* synthetic */ String B(int i10) {
        return i10 != 1 ? i10 != 2 ? i10 != 3 ? i10 != 4 ? i10 != 5 ? "null" : "VALUE" : "CHILD_CHANGED" : "CHILD_MOVED" : "CHILD_ADDED" : "CHILD_REMOVED";
    }

    public static /* synthetic */ String C(int i10) {
        return i10 != 1 ? i10 != 2 ? "null" : "LATEST" : "LEGACY";
    }

    public static /* synthetic */ String D(int i10) {
        return i10 != 1 ? i10 != 2 ? "null" : "V2" : "V1";
    }

    public static int[] _values() {
        return AbstractC3328c.e(2);
    }

    public static int a(int i10) {
        for (int i11 : AbstractC3328c.e(4)) {
            if (e(i11) == i10) {
                return i11;
            }
        }
        throw new IllegalArgumentException(j0.f.f(i10, "Invalid rotation degrees specified: "));
    }

    public static int b(String str) {
        String str2;
        for (int i10 : AbstractC3328c.e(3)) {
            if (i10 == 1) {
                str2 = "login";
            } else if (i10 == 2) {
                str2 = "getUserData";
            } else {
                if (i10 != 3) {
                    throw null;
                }
                str2 = "logOut";
            }
            if (str2.equalsIgnoreCase(str)) {
                return i10;
            }
        }
        return 0;
    }

    public static final int c(int i10) {
        return e(i10);
    }

    public static final String d(int i10) {
        switch (i10) {
            case 1:
                return "token";
            case 2:
                return "userId";
            case 3:
                return "expires";
            case 4:
                return "applicationId";
            case 5:
                return "lastRefresh";
            case 6:
                return "isExpired";
            case 7:
                return "grantedPermissions";
            case 8:
                return "declinedPermissions";
            case 9:
                return "dataAccessExpirationTime";
            default:
                throw null;
        }
    }

    public static /* synthetic */ int e(int i10) {
        if (i10 == 1) {
            return 0;
        }
        if (i10 == 2) {
            return 90;
        }
        if (i10 == 3) {
            return 180;
        }
        if (i10 == 4) {
            return 270;
        }
        throw null;
    }

    public static /* synthetic */ boolean f(int i10) {
        if (i10 == 1 || i10 == 2) {
            return false;
        }
        if (i10 == 3 || i10 == 4) {
            return true;
        }
        throw null;
    }

    public static /* synthetic */ boolean g(int i10) {
        if (i10 == 1 || i10 == 2) {
            return true;
        }
        if (i10 == 3 || i10 == 4) {
            return false;
        }
        throw null;
    }

    public static /* synthetic */ int h(int i10) {
        switch (i10) {
            case 1:
                return 1;
            case 2:
                return 2;
            case 3:
                return 4;
            case 4:
                return 8;
            case 5:
                return 16;
            case 6:
                return 32;
            case 7:
                return 64;
            case 8:
                return 128;
            case 9:
                return 256;
            case 10:
                return 512;
            case 11:
                return 1024;
            case 12:
                return 2048;
            case 13:
                return 4096;
            case 14:
                return JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE;
            case 15:
                return 16384;
            case 16:
                return 32768;
            case 17:
                return 65536;
            case 18:
                return 131072;
            case 19:
                return 262144;
            case 20:
                return 524288;
            case 21:
                return 1048576;
            case 22:
                return 2097152;
            case 23:
                return 4194304;
            case BuildConfig.MIN_SDK_VERSION /* 24 */:
                return 8388608;
            case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                return 16777216;
            case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                return 33554432;
            case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                return 67108864;
            case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                return 134217728;
            case AvailableCode.HMS_IS_SPOOF /* 29 */:
                return 268435456;
            case AvailableCode.USER_ALREADY_KNOWS_SERVICE_UNAVAILABLE /* 30 */:
                return 536870912;
            case AvailableCode.CURRENT_SHOWING_SERVICE_UNAVAILABLE /* 31 */:
                return 1073741824;
            case MaterialButton.ICON_GRAVITY_TEXT_TOP /* 32 */:
                return LinearLayoutManager.INVALID_OFFSET;
            default:
                throw null;
        }
    }

    public static /* synthetic */ boolean i(int i10) {
        if (i10 == 1) {
            return true;
        }
        if (i10 == 2) {
            return false;
        }
        if (i10 == 3) {
            return true;
        }
        if (i10 == 4) {
            return false;
        }
        throw null;
    }

    public static int j(int i10, int i11, Map map) {
        return (map.hashCode() + i10) * i11;
    }

    public static String k(StringBuilder sb2, List list, char c2) {
        sb2.append(list);
        sb2.append(c2);
        return sb2.toString();
    }

    public static String l(StringBuilder sb2, boolean z5, String str) {
        sb2.append(z5);
        sb2.append(str);
        return sb2.toString();
    }

    public static HashMap m(Class cls, C5056a c5056a) {
        HashMap hashMap = new HashMap();
        hashMap.put(cls, c5056a);
        return hashMap;
    }

    public static Map n(HashMap hashMap) {
        return Collections.unmodifiableMap(new HashMap(hashMap));
    }

    public static /* synthetic */ void o() {
    }

    public static /* synthetic */ void p(int i10, String str) {
        if (i10 != 0) {
            return;
        }
        NullPointerException nullPointerException = new NullPointerException(Intrinsics.g(str));
        Intrinsics.i(nullPointerException, Intrinsics.class.getName());
        throw nullPointerException;
    }

    public static /* synthetic */ void q(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, il.l lVar, il.n nVar, il.n nVar2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(lVar, nVar, nVar2) && atomicReferenceFieldUpdater.get(lVar) == nVar) {
        }
    }

    public static /* synthetic */ void r(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, il.n nVar, il.n nVar2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(nVar, null, nVar2) && atomicReferenceFieldUpdater.get(nVar) == null) {
        }
    }

    public static void s(Result result, String str, Object obj) {
        C4287g.b(str, obj, Result.m69exceptionOrNullimpl(result.getValue()));
    }

    public static /* synthetic */ boolean t(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, il.c cVar, Object obj, il.c cVar2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(cVar, obj, cVar2)) {
            if (atomicReferenceFieldUpdater.get(cVar) != obj) {
                return false;
            }
        }
        return true;
    }

    public static /* synthetic */ boolean u(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, C4176e c4176e, InterfaceC3054m interfaceC3054m, C4174c c4174c) {
        while (!atomicReferenceFieldUpdater.compareAndSet(c4176e, interfaceC3054m, c4174c)) {
            if (atomicReferenceFieldUpdater.get(c4176e) != interfaceC3054m) {
                return false;
            }
        }
        return true;
    }

    public static /* synthetic */ boolean v(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, C4176e c4176e, Object obj) {
        while (!atomicReferenceFieldUpdater.compareAndSet(c4176e, obj, ll.h.f51557c)) {
            if (atomicReferenceFieldUpdater.get(c4176e) != obj) {
                return false;
            }
        }
        return true;
    }

    public static /* synthetic */ boolean w(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, C4176e c4176e, Object obj, List list) {
        while (!atomicReferenceFieldUpdater.compareAndSet(c4176e, obj, list)) {
            if (atomicReferenceFieldUpdater.get(c4176e) != obj) {
                return false;
            }
        }
        return true;
    }

    public static /* synthetic */ boolean x(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, C4176e c4176e, List list, List list2) {
        while (!atomicReferenceFieldUpdater.compareAndSet(c4176e, list, list2)) {
            if (atomicReferenceFieldUpdater.get(c4176e) != list) {
                return false;
            }
        }
        return true;
    }

    public static /* synthetic */ void y() {
    }

    public static /* synthetic */ void z(int i10, String str) {
        if (i10 != 0) {
            return;
        }
        NullPointerException nullPointerException = new NullPointerException(j0.f.h(str, " must not be null"));
        Intrinsics.i(nullPointerException, Intrinsics.class.getName());
        throw nullPointerException;
    }
}
