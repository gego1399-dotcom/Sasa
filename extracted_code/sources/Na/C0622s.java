package Na;

import com.huawei.hms.adapter.internal.AvailableCode;
import com.oppwa.mobile.connect.BuildConfig;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: Na.s, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0622s {

    /* renamed from: a, reason: collision with root package name */
    public static final C0622s f10707a = new C0622s();

    /* renamed from: b, reason: collision with root package name */
    public static final HashMap f10708b = new HashMap();

    public static final void a(InterfaceC0620p interfaceC0620p, EnumC0621q feature) {
        Intrinsics.d(feature, "feature");
        AbstractC0624u.c(new r(interfaceC0620p, feature));
    }

    public static final boolean b(EnumC0621q feature) {
        boolean z5;
        Intrinsics.d(feature, "feature");
        boolean z6 = false;
        if (EnumC0621q.Unknown != feature) {
            if (EnumC0621q.Core != feature) {
                String string = ya.o.a().getSharedPreferences("com.facebook.internal.FEATURE_MANAGER", 0).getString(Intrinsics.j(feature, "FBSDKFeature"), null);
                if (string == null || !Intrinsics.areEqual(string, "16.2.0")) {
                    int i10 = feature.f10704a;
                    EnumC0621q S6 = (i10 & 255) > 0 ? za.f.S(i10 & (-256)) : (65280 & i10) > 0 ? za.f.S(i10 & (-65536)) : (16711680 & i10) > 0 ? za.f.S(i10 & (-16777216)) : za.f.S(0);
                    if (S6 == feature) {
                        switch (feature.ordinal()) {
                            case 4:
                            case 5:
                            case 6:
                            case 7:
                            case 8:
                            case 9:
                            case 10:
                            case 11:
                            case 12:
                            case 13:
                            case 14:
                            case 15:
                            case 16:
                            case 17:
                            case 18:
                            case 19:
                            case 20:
                            case 21:
                            case 22:
                            case 23:
                            case BuildConfig.MIN_SDK_VERSION /* 24 */:
                            case AvailableCode.HMS_IS_SPOOF /* 29 */:
                            case AvailableCode.USER_ALREADY_KNOWS_SERVICE_UNAVAILABLE /* 30 */:
                            case AvailableCode.CURRENT_SHOWING_SERVICE_UNAVAILABLE /* 31 */:
                                break;
                            case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                            case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                            case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                            case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                            default:
                                z6 = true;
                                break;
                        }
                        AtomicBoolean atomicBoolean = AbstractC0624u.f10713a;
                        return AbstractC0624u.b(Intrinsics.j(feature, "FBSDKFeature"), ya.o.b(), z6);
                    }
                    if (b(S6)) {
                        switch (feature.ordinal()) {
                            case 4:
                            case 5:
                            case 6:
                            case 7:
                            case 8:
                            case 9:
                            case 10:
                            case 11:
                            case 12:
                            case 13:
                            case 14:
                            case 15:
                            case 16:
                            case 17:
                            case 18:
                            case 19:
                            case 20:
                            case 21:
                            case 22:
                            case 23:
                            case BuildConfig.MIN_SDK_VERSION /* 24 */:
                            case AvailableCode.HMS_IS_SPOOF /* 29 */:
                            case AvailableCode.USER_ALREADY_KNOWS_SERVICE_UNAVAILABLE /* 30 */:
                            case AvailableCode.CURRENT_SHOWING_SERVICE_UNAVAILABLE /* 31 */:
                                z5 = false;
                                break;
                            case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                            case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                            case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                            case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                            default:
                                z5 = true;
                                break;
                        }
                        AtomicBoolean atomicBoolean2 = AbstractC0624u.f10713a;
                        if (AbstractC0624u.b(Intrinsics.j(feature, "FBSDKFeature"), ya.o.b(), z5)) {
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }
}
