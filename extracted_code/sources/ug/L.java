package ug;

import E1.AbstractC0262b;
import android.app.Activity;
import android.os.Build;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import t6.C4860c;

/* loaded from: classes.dex */
public final class L {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ L f55553a = new L();

    /* renamed from: b, reason: collision with root package name */
    public static final Lazy f55554b = LazyKt.lazy(new C4860c(11));

    public static void a(L l10, Sh.f binaryMessenger, final v0 v0Var) {
        l10.getClass();
        Intrinsics.d(binaryMessenger, "binaryMessenger");
        String concat = "".length() > 0 ? ".".concat("") : "";
        String p10 = Rh.C.p("dev.flutter.pigeon.universal_ble.UniversalBleAndroidChannel.hasBluetoothAdvertisePermission", concat);
        Lazy lazy = f55554b;
        Object obj = null;
        Em.X x10 = new Em.X(binaryMessenger, p10, (Sh.n) lazy.getValue(), obj, 3);
        if (v0Var != null) {
            final int i10 = 0;
            x10.q(new Sh.b() { // from class: ug.K
                @Override // Sh.b
                public final void d(Object obj2, Rh.J j10) {
                    List l11;
                    int i11 = i10;
                    M m = v0Var;
                    switch (i11) {
                        case 0:
                            try {
                                F f6 = ((v0) m).f55792e;
                                if (f6 == null) {
                                    r0 = false;
                                } else if (Build.VERSION.SDK_INT >= 31) {
                                    r0 = f6.c("android.permission.BLUETOOTH_ADVERTISE");
                                }
                                l11 = kotlin.collections.o.h(Boolean.valueOf(r0));
                            } catch (Throwable th2) {
                                l11 = r0.r.l(th2);
                            }
                            j10.k(l11);
                            break;
                        default:
                            ai.i iVar = new ai.i(j10, 10);
                            v0 v0Var2 = (v0) m;
                            v0Var2.getClass();
                            F f10 = v0Var2.f55792e;
                            if (f10 != null) {
                                int i12 = Build.VERSION.SDK_INT;
                                if (i12 >= 31) {
                                    if (!(i12 >= 31 ? f10.c("android.permission.BLUETOOTH_ADVERTISE") : true)) {
                                        Activity activity = f10.f55533d;
                                        if (activity != null) {
                                            if (f10.f55535f == null) {
                                                f10.f55535f = iVar;
                                                AbstractC0262b.k(activity, new String[]{"android.permission.BLUETOOTH_ADVERTISE"}, f10.f55532c);
                                                break;
                                            } else {
                                                Result.Companion companion = Result.INSTANCE;
                                                iVar.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(S.a(Q.f55591y, "BLUETOOTH_ADVERTISE permission request already in progress", null)))));
                                                break;
                                            }
                                        } else {
                                            Result.Companion companion2 = Result.INSTANCE;
                                            iVar.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(S.a(Q.f55573d, "Activity is not available to request BLUETOOTH_ADVERTISE permission.", null)))));
                                            break;
                                        }
                                    } else {
                                        Result.Companion companion3 = Result.INSTANCE;
                                        iVar.invoke(Result.m65boximpl(Result.m66constructorimpl(Boolean.TRUE)));
                                        break;
                                    }
                                } else {
                                    Result.Companion companion4 = Result.INSTANCE;
                                    iVar.invoke(Result.m65boximpl(Result.m66constructorimpl(Boolean.TRUE)));
                                    break;
                                }
                            } else {
                                Result.Companion companion5 = Result.INSTANCE;
                                iVar.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(S.a(Q.f55573d, "PermissionHandler is not initialized", null)))));
                                break;
                            }
                    }
                }
            });
        } else {
            x10.q(null);
        }
        Em.X x11 = new Em.X(binaryMessenger, Rh.C.p("dev.flutter.pigeon.universal_ble.UniversalBleAndroidChannel.requestBluetoothAdvertisePermission", concat), (Sh.n) lazy.getValue(), obj, 3);
        if (v0Var == null) {
            x11.q(null);
        } else {
            final int i11 = 1;
            x11.q(new Sh.b() { // from class: ug.K
                @Override // Sh.b
                public final void d(Object obj2, Rh.J j10) {
                    List l11;
                    int i112 = i11;
                    M m = v0Var;
                    switch (i112) {
                        case 0:
                            try {
                                F f6 = ((v0) m).f55792e;
                                if (f6 == null) {
                                    r0 = false;
                                } else if (Build.VERSION.SDK_INT >= 31) {
                                    r0 = f6.c("android.permission.BLUETOOTH_ADVERTISE");
                                }
                                l11 = kotlin.collections.o.h(Boolean.valueOf(r0));
                            } catch (Throwable th2) {
                                l11 = r0.r.l(th2);
                            }
                            j10.k(l11);
                            break;
                        default:
                            ai.i iVar = new ai.i(j10, 10);
                            v0 v0Var2 = (v0) m;
                            v0Var2.getClass();
                            F f10 = v0Var2.f55792e;
                            if (f10 != null) {
                                int i12 = Build.VERSION.SDK_INT;
                                if (i12 >= 31) {
                                    if (!(i12 >= 31 ? f10.c("android.permission.BLUETOOTH_ADVERTISE") : true)) {
                                        Activity activity = f10.f55533d;
                                        if (activity != null) {
                                            if (f10.f55535f == null) {
                                                f10.f55535f = iVar;
                                                AbstractC0262b.k(activity, new String[]{"android.permission.BLUETOOTH_ADVERTISE"}, f10.f55532c);
                                                break;
                                            } else {
                                                Result.Companion companion = Result.INSTANCE;
                                                iVar.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(S.a(Q.f55591y, "BLUETOOTH_ADVERTISE permission request already in progress", null)))));
                                                break;
                                            }
                                        } else {
                                            Result.Companion companion2 = Result.INSTANCE;
                                            iVar.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(S.a(Q.f55573d, "Activity is not available to request BLUETOOTH_ADVERTISE permission.", null)))));
                                            break;
                                        }
                                    } else {
                                        Result.Companion companion3 = Result.INSTANCE;
                                        iVar.invoke(Result.m65boximpl(Result.m66constructorimpl(Boolean.TRUE)));
                                        break;
                                    }
                                } else {
                                    Result.Companion companion4 = Result.INSTANCE;
                                    iVar.invoke(Result.m65boximpl(Result.m66constructorimpl(Boolean.TRUE)));
                                    break;
                                }
                            } else {
                                Result.Companion companion5 = Result.INSTANCE;
                                iVar.invoke(Result.m65boximpl(Result.m66constructorimpl(ResultKt.createFailure(S.a(Q.f55573d, "PermissionHandler is not initialized", null)))));
                                break;
                            }
                    }
                }
            });
        }
    }
}
