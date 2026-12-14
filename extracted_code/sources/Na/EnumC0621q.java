package Na;

import android.R;
import com.google.android.material.button.MaterialButton;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.huawei.hms.android.SystemUtils;
import com.oppwa.mobile.connect.BuildConfig;
import java.util.Arrays;
import o1.C4468e;

/* renamed from: Na.q, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public enum EnumC0621q {
    Unknown(-1),
    Core(0),
    AppEvents(65536),
    CodelessEvents(65792),
    CloudBridge(67584),
    RestrictiveDataFiltering(66048),
    AAM(66304),
    PrivacyProtection(66560),
    SuggestedEvents(66561),
    IntelligentIntegrity(C4468e.f53325c),
    ModelRequest(66563),
    ProtectedMode(66564),
    MACARuleMatching(66565),
    EventDeactivation(66816),
    OnDeviceEventProcessing(67072),
    OnDevicePostInstallEventProcessing(67073),
    IapLogging(67328),
    IapLoggingLib2(67329),
    Instrument(131072),
    CrashReport(131328),
    CrashShield(131329),
    ThreadCheck(131330),
    ErrorReport(131584),
    AnrReport(131840),
    Monitoring(196608),
    ServiceUpdateCompliance(196864),
    /* JADX INFO: Fake field, exist only in values array */
    Login(262144),
    /* JADX INFO: Fake field, exist only in values array */
    Elora(327680),
    /* JADX INFO: Fake field, exist only in values array */
    Login(16777216),
    ChromeCustomTabsPrefetching(R.attr.theme),
    IgnoreAppSwitchToLoggedOut(R.id.background),
    BypassAppSwitch(R.style.Animation),
    /* JADX INFO: Fake field, exist only in values array */
    Share(33554432);


    /* renamed from: a, reason: collision with root package name */
    public final int f10704a;

    EnumC0621q(int i10) {
        this.f10704a = i10;
    }

    /* renamed from: values, reason: to resolve conflict with enum method */
    public static EnumC0621q[] valuesCustom() {
        return (EnumC0621q[]) Arrays.copyOf(values(), 33);
    }

    @Override // java.lang.Enum
    public final String toString() {
        switch (ordinal()) {
            case 1:
                return "CoreKit";
            case 2:
                return "AppEvents";
            case 3:
                return "CodelessEvents";
            case 4:
                return "AppEventsCloudbridge";
            case 5:
                return "RestrictiveDataFiltering";
            case 6:
                return "AAM";
            case 7:
                return "PrivacyProtection";
            case 8:
                return "SuggestedEvents";
            case 9:
                return "IntelligentIntegrity";
            case 10:
                return "ModelRequest";
            case 11:
                return "ProtectedMode";
            case 12:
                return "MACARuleMatching";
            case 13:
                return "EventDeactivation";
            case 14:
                return "OnDeviceEventProcessing";
            case 15:
                return "OnDevicePostInstallEventProcessing";
            case 16:
                return "IAPLogging";
            case 17:
                return "IAPLoggingLib2";
            case 18:
                return "Instrument";
            case 19:
                return "CrashReport";
            case 20:
                return "CrashShield";
            case 21:
                return "ThreadCheck";
            case 22:
                return "ErrorReport";
            case 23:
                return "AnrReport";
            case BuildConfig.MIN_SDK_VERSION /* 24 */:
                return "Monitoring";
            case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                return "ServiceUpdateCompliance";
            case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                return "Megatron";
            case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                return "Elora";
            case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                return "LoginKit";
            case AvailableCode.HMS_IS_SPOOF /* 29 */:
                return "ChromeCustomTabsPrefetching";
            case AvailableCode.USER_ALREADY_KNOWS_SERVICE_UNAVAILABLE /* 30 */:
                return "IgnoreAppSwitchToLoggedOut";
            case AvailableCode.CURRENT_SHOWING_SERVICE_UNAVAILABLE /* 31 */:
                return "BypassAppSwitch";
            case MaterialButton.ICON_GRAVITY_TEXT_TOP /* 32 */:
                return "ShareKit";
            default:
                return SystemUtils.UNKNOWN;
        }
    }
}
