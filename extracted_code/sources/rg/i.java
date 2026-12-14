package Rg;

import B.M;
import Rd.A0;
import al.C1208a;
import al.m;
import al.r;
import android.accessibilityservice.AccessibilityServiceInfo;
import android.content.ContentResolver;
import android.content.Context;
import android.hardware.SensorManager;
import android.os.Build;
import android.provider.Settings;
import android.view.accessibility.AccessibilityManager;
import com.huawei.hms.push.AttributionReporter;
import dl.C3049j0;
import dl.G0;
import dl.J;
import dl.W;
import il.o;
import io.flutter.embedding.engine.plugins.FlutterPlugin$FlutterPluginBinding;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import io.sentry.SentryBaseEvent;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.util.Iterator;
import java.util.List;
import kl.C4061e;
import kl.ExecutorC4060d;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.y;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.p;
import org.chromium.net.impl.JavaUploadDataSinkBase;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0005B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"LRg/i;", "LOh/b;", "Lio/flutter/plugin/common/d;", "<init>", "()V", "A5/f", "device_info_plugin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class i implements Oh.b, io.flutter.plugin.common.d {

    /* renamed from: e, reason: collision with root package name */
    public static volatile String f14456e;

    /* renamed from: f, reason: collision with root package name */
    public static volatile Boolean f14457f;

    /* renamed from: a, reason: collision with root package name */
    public MethodChannel f14458a;

    /* renamed from: b, reason: collision with root package name */
    public Context f14459b;

    /* renamed from: c, reason: collision with root package name */
    public final il.d f14460c;

    /* renamed from: d, reason: collision with root package name */
    public AccessibilityManager f14461d;

    public i() {
        G0 d7 = J.d();
        C4061e c4061e = W.f42970a;
        this.f14460c = J.b(A0.L(d7, o.f47249a));
    }

    @Override // Oh.b
    public final void onAttachedToEngine(FlutterPlugin$FlutterPluginBinding flutterPluginBinding) {
        Intrinsics.d(flutterPluginBinding, "flutterPluginBinding");
        this.f14459b = flutterPluginBinding.f47276a;
        MethodChannel methodChannel = new MethodChannel(flutterPluginBinding.f47278c, "com.talabat.flutter/device_info_plugin");
        this.f14458a = methodChannel;
        Intrinsics.checkNotNull(methodChannel);
        methodChannel.b(this);
        Context context = this.f14459b;
        Object systemService = context != null ? context.getSystemService("accessibility") : null;
        this.f14461d = systemService instanceof AccessibilityManager ? (AccessibilityManager) systemService : null;
    }

    @Override // Oh.b
    public final void onDetachedFromEngine(FlutterPlugin$FlutterPluginBinding binding) {
        Intrinsics.d(binding, "binding");
        J.h(this.f14460c, null);
        this.f14459b = null;
        MethodChannel methodChannel = this.f14458a;
        if (methodChannel != null) {
            methodChannel.b(null);
        }
        this.f14458a = null;
        this.f14461d = null;
    }

    @Override // io.flutter.plugin.common.d
    public final void onMethodCall(MethodCall call, MethodChannel.Result result) {
        Object obj;
        String str;
        Long p1;
        Context context;
        Object m66constructorimpl;
        Object m66constructorimpl2;
        Object m66constructorimpl3;
        Object m66constructorimpl4;
        Object m66constructorimpl5;
        C3049j0 c3049j0 = C3049j0.f43008a;
        Intrinsics.d(call, "call");
        String str2 = call.f47337a;
        Long l10 = null;
        l10 = null;
        l10 = null;
        l10 = null;
        if (Intrinsics.areEqual(str2, "getAdvertisingId")) {
            String str3 = f14456e;
            if (str3 != null && str3.length() > 0) {
                ((io.flutter.plugin.common.a) result).success(str3);
                return;
            }
            Context context2 = this.f14459b;
            if (context2 == null) {
                ((io.flutter.plugin.common.a) result).error("The applicationContext is null", "While calling getAdvertisingId", null);
                return;
            }
            C4061e c4061e = W.f42970a;
            J.x(c3049j0, ExecutorC4060d.f50774b, null, new c(context2, (io.flutter.plugin.common.a) result, null), 2);
            Unit unit = Unit.INSTANCE;
            return;
        }
        if (Intrinsics.areEqual(str2, "getAndroidId")) {
            Context context3 = this.f14459b;
            ContentResolver contentResolver = context3 != null ? context3.getContentResolver() : null;
            if (contentResolver == null) {
                ((io.flutter.plugin.common.a) result).error("NotInitializedYet", "DeviceInfoPlugin isn't attached to engine", null);
                return;
            }
            try {
                ((io.flutter.plugin.common.a) result).success(Settings.Secure.getString(contentResolver, "android_id"));
                return;
            } catch (Throwable th2) {
                ((io.flutter.plugin.common.a) result).error("getAndroidId", th2.getLocalizedMessage(), null);
                return;
            }
        }
        if (Intrinsics.areEqual(str2, "getHuaweiOpenId")) {
            Context context4 = this.f14459b;
            if (context4 == null) {
                ((io.flutter.plugin.common.a) result).error("The applicationContext is null", "While calling getHuaweiOpenId", null);
                return;
            }
            C4061e c4061e2 = W.f42970a;
            J.x(c3049j0, ExecutorC4060d.f50774b, null, new e(context4, (io.flutter.plugin.common.a) result, null), 2);
            Unit unit2 = Unit.INSTANCE;
            return;
        }
        if (Intrinsics.areEqual(str2, "getDeviceName")) {
            String MODEL = Build.MODEL;
            Intrinsics.c(MODEL, "MODEL");
            ((io.flutter.plugin.common.a) result).success(MODEL);
            return;
        }
        if (Intrinsics.areEqual(str2, "getAppVersion")) {
            Context context5 = this.f14459b;
            if (context5 == null) {
                ((io.flutter.plugin.common.a) result).error("NotInitializedYet", "DeviceInfoPlugin isn't attached to engine", null);
                return;
            }
            try {
                ((io.flutter.plugin.common.a) result).success(A5.f.b(context5));
                return;
            } catch (Throwable th3) {
                ((io.flutter.plugin.common.a) result).error("getAppVersion", th3.getLocalizedMessage(), null);
                return;
            }
        }
        if (Intrinsics.areEqual(str2, "getDeviceBrand")) {
            String BRAND = Build.BRAND;
            Intrinsics.c(BRAND, "BRAND");
            ((io.flutter.plugin.common.a) result).success(BRAND);
            return;
        }
        if (Intrinsics.areEqual(str2, "getDeviceManufacture")) {
            String MANUFACTURER = Build.MANUFACTURER;
            Intrinsics.c(MANUFACTURER, "MANUFACTURER");
            ((io.flutter.plugin.common.a) result).success(MANUFACTURER);
            return;
        }
        if (Intrinsics.areEqual(str2, "getOSVersion")) {
            String RELEASE = Build.VERSION.RELEASE;
            Intrinsics.c(RELEASE, "RELEASE");
            ((io.flutter.plugin.common.a) result).success(RELEASE);
            return;
        }
        if (Intrinsics.areEqual(str2, "getAndroidAPIVersion")) {
            ((io.flutter.plugin.common.a) result).success(String.valueOf(Build.VERSION.SDK_INT));
            return;
        }
        if (Intrinsics.areEqual(str2, "getAppBuildNumber")) {
            Context context6 = this.f14459b;
            if (context6 == null) {
                ((io.flutter.plugin.common.a) result).error("NotInitializedYet", "DeviceInfoPlugin isn't attached to engine", null);
                return;
            }
            try {
                ((io.flutter.plugin.common.a) result).success(A5.f.a(context6));
                return;
            } catch (Exception e10) {
                ((io.flutter.plugin.common.a) result).error("getAppBuildNumber", e10.getLocalizedMessage(), null);
                return;
            }
        }
        if (Intrinsics.areEqual(str2, "getDeviceInfoBatch")) {
            Context context7 = this.f14459b;
            if (context7 == null) {
                ((io.flutter.plugin.common.a) result).error("NotInitializedYet", "DeviceInfoPlugin isn't attached to engine", null);
                return;
            }
            try {
                try {
                    Result.Companion companion = Result.INSTANCE;
                    ContentResolver contentResolver2 = context7.getContentResolver();
                    Intrinsics.c(contentResolver2, "getContentResolver(...)");
                    m66constructorimpl3 = Result.m66constructorimpl(Settings.Secure.getString(contentResolver2, "android_id"));
                } catch (Throwable th4) {
                    ((io.flutter.plugin.common.a) result).error("getDeviceInfoBatch", th4.getLocalizedMessage(), null);
                    return;
                }
            } catch (Throwable th5) {
                Result.Companion companion2 = Result.INSTANCE;
                m66constructorimpl3 = Result.m66constructorimpl(ResultKt.createFailure(th5));
            }
            if (Result.m72isFailureimpl(m66constructorimpl3)) {
                m66constructorimpl3 = null;
            }
            Pair pair = new Pair("androidId", m66constructorimpl3);
            try {
                m66constructorimpl4 = Result.m66constructorimpl(A5.f.a(context7));
            } catch (Throwable th6) {
                Result.Companion companion3 = Result.INSTANCE;
                m66constructorimpl4 = Result.m66constructorimpl(ResultKt.createFailure(th6));
            }
            if (Result.m72isFailureimpl(m66constructorimpl4)) {
                m66constructorimpl4 = null;
            }
            Pair pair2 = new Pair("appBuildNumber", m66constructorimpl4);
            try {
                m66constructorimpl5 = Result.m66constructorimpl(A5.f.b(context7));
            } catch (Throwable th7) {
                Result.Companion companion4 = Result.INSTANCE;
                m66constructorimpl5 = Result.m66constructorimpl(ResultKt.createFailure(th7));
            }
            if (Result.m72isFailureimpl(m66constructorimpl5)) {
                m66constructorimpl5 = null;
            }
            Pair pair3 = new Pair(AttributionReporter.APP_VERSION, m66constructorimpl5);
            String BRAND2 = Build.BRAND;
            Intrinsics.c(BRAND2, "BRAND");
            Pair pair4 = new Pair("deviceBrand", BRAND2);
            String MANUFACTURER2 = Build.MANUFACTURER;
            Intrinsics.c(MANUFACTURER2, "MANUFACTURER");
            Pair pair5 = new Pair("deviceManufacture", MANUFACTURER2);
            String MODEL2 = Build.MODEL;
            Intrinsics.c(MODEL2, "MODEL");
            Pair pair6 = new Pair("deviceName", MODEL2);
            Pair pair7 = new Pair("modelIdentifier", MODEL2);
            String RELEASE2 = Build.VERSION.RELEASE;
            Intrinsics.c(RELEASE2, "RELEASE");
            ((io.flutter.plugin.common.a) result).success(y.s(pair, pair2, pair3, pair4, pair5, pair6, pair7, new Pair("osVersion", RELEASE2), new Pair("androidAPIVersion", String.valueOf(Build.VERSION.SDK_INT))));
            return;
        }
        if (Intrinsics.areEqual(str2, "getTotalMemory")) {
            ((io.flutter.plugin.common.a) result).success(Long.valueOf(Runtime.getRuntime().totalMemory()));
            return;
        }
        if (Intrinsics.areEqual(str2, "getFreeMemory")) {
            ((io.flutter.plugin.common.a) result).success(Long.valueOf(Runtime.getRuntime().freeMemory()));
            return;
        }
        if (Intrinsics.areEqual(str2, "getUsedMemory")) {
            J.x(this.f14460c, null, null, new g((io.flutter.plugin.common.a) result, null), 3);
            return;
        }
        boolean z5 = true;
        boolean z6 = false;
        if (Intrinsics.areEqual(str2, "getResidentSetMemory")) {
            try {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(new File("/proc/self/status")), kotlin.text.a.f50919a), JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE);
                try {
                    Iterator it = ((C1208a) m.b2(new r(3, bufferedReader))).iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            obj = null;
                            break;
                        } else {
                            obj = it.next();
                            if (p.m1((String) obj, "VmRSS:", false)) {
                                break;
                            }
                        }
                    }
                    String str4 = (String) obj;
                    bufferedReader.close();
                    if (str4 != null && (str = (String) CollectionsKt.P(1, new Regex("\\s+").f(0, str4))) != null && (p1 = p.p1(str)) != null) {
                        l10 = Long.valueOf(p1.longValue() * 1024);
                    }
                } finally {
                }
            } catch (Exception unused) {
            }
            ((io.flutter.plugin.common.a) result).success(Long.valueOf(l10 != null ? l10.longValue() : 0L));
            return;
        }
        if (Intrinsics.areEqual(str2, "getMaxMemory")) {
            ((io.flutter.plugin.common.a) result).success(Long.valueOf(Runtime.getRuntime().maxMemory()));
            return;
        }
        if (Intrinsics.areEqual(str2, "isScreenReaderEnabled")) {
            AccessibilityManager accessibilityManager = this.f14461d;
            if (accessibilityManager != null && accessibilityManager.isEnabled()) {
                try {
                    List<AccessibilityServiceInfo> enabledAccessibilityServiceList = accessibilityManager.getEnabledAccessibilityServiceList(1);
                    if (enabledAccessibilityServiceList != null) {
                        z6 = !enabledAccessibilityServiceList.isEmpty();
                    }
                } catch (Exception unused2) {
                }
            }
            ((io.flutter.plugin.common.a) result).success(Boolean.valueOf(z6));
            return;
        }
        if (Intrinsics.areEqual(str2, "vm_detector_environment")) {
            Boolean bool = f14457f;
            if (bool != null) {
                ((io.flutter.plugin.common.a) result).success(bool);
                return;
            }
            io.flutter.plugin.common.a aVar = (io.flutter.plugin.common.a) result;
            M m = new M(27, this, aVar);
            Context context8 = this.f14459b;
            if (context8 == null) {
                aVar.error("The applicationContext is null", "While calling ".concat("vm_detector_environment"), null);
                return;
            } else {
                m.invoke(context8);
                return;
            }
        }
        if (!Intrinsics.areEqual(str2, "isFoldable")) {
            if (Intrinsics.areEqual(str2, "getAppleWatchPairingFacts")) {
                ((io.flutter.plugin.common.a) result).success(null);
                return;
            } else {
                ((io.flutter.plugin.common.a) result).notImplemented();
                return;
            }
        }
        String HARDWARE = Build.HARDWARE;
        Intrinsics.c(HARDWARE, "HARDWARE");
        if (!StringsKt.w1(HARDWARE, "goldfish", true) && !StringsKt.w1(HARDWARE, "ranchu", true)) {
            String FINGERPRINT = Build.FINGERPRINT;
            Intrinsics.c(FINGERPRINT, "FINGERPRINT");
            if (!p.m1(FINGERPRINT, "generic", false)) {
                String PRODUCT = Build.PRODUCT;
                Intrinsics.c(PRODUCT, "PRODUCT");
                if (!StringsKt.w1(PRODUCT, SentryBaseEvent.JsonKeys.SDK, true) && !StringsKt.w1(PRODUCT, "emulator", true) && (context = this.f14459b) != null) {
                    try {
                        Result.Companion companion5 = Result.INSTANCE;
                        m66constructorimpl = Result.m66constructorimpl(Boolean.valueOf(context.getPackageManager().hasSystemFeature("android.hardware.sensor.hinge_angle")));
                    } catch (Throwable th8) {
                        Result.Companion companion6 = Result.INSTANCE;
                        m66constructorimpl = Result.m66constructorimpl(ResultKt.createFailure(th8));
                    }
                    Boolean bool2 = Boolean.FALSE;
                    if (Result.m72isFailureimpl(m66constructorimpl)) {
                        m66constructorimpl = bool2;
                    }
                    boolean booleanValue = ((Boolean) m66constructorimpl).booleanValue();
                    try {
                        Object systemService = context.getSystemService("sensor");
                        SensorManager sensorManager = systemService instanceof SensorManager ? (SensorManager) systemService : null;
                        m66constructorimpl2 = Result.m66constructorimpl(Boolean.valueOf((sensorManager != null ? sensorManager.getDefaultSensor(36) : null) != null));
                    } catch (Throwable th9) {
                        Result.Companion companion7 = Result.INSTANCE;
                        m66constructorimpl2 = Result.m66constructorimpl(ResultKt.createFailure(th9));
                    }
                    Boolean bool3 = Boolean.FALSE;
                    if (Result.m72isFailureimpl(m66constructorimpl2)) {
                        m66constructorimpl2 = bool3;
                    }
                    boolean booleanValue2 = ((Boolean) m66constructorimpl2).booleanValue();
                    if (!booleanValue && !booleanValue2) {
                        z5 = false;
                    }
                    z6 = z5;
                }
            }
        }
        ((io.flutter.plugin.common.a) result).success(Boolean.valueOf(z6));
    }
}
