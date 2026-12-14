package uh;

import Oh.b;
import Sh.f;
import Sh.g;
import Sh.h;
import Sh.i;
import Sh.j;
import android.content.Context;
import android.content.IntentFilter;
import android.os.BatteryManager;
import android.os.Build;
import android.os.PowerManager;
import android.provider.Settings;
import com.adjust.sdk.Constants;
import com.huawei.hms.android.SystemUtils;
import io.flutter.embedding.engine.plugins.FlutterPlugin$FlutterPluginBinding;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugin.common.d;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Luh/a;", "Lio/flutter/plugin/common/d;", "LSh/i;", "LOh/b;", "<init>", "()V", "battery_plus_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: uh.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4954a implements d, i, b {

    /* renamed from: a, reason: collision with root package name */
    public Context f55838a;

    /* renamed from: b, reason: collision with root package name */
    public Y2.a f55839b;

    /* renamed from: c, reason: collision with root package name */
    public MethodChannel f55840c;

    /* renamed from: d, reason: collision with root package name */
    public j f55841d;

    public static String b(int i10) {
        if (i10 == 1) {
            return SystemUtils.UNKNOWN;
        }
        if (i10 == 2) {
            return "charging";
        }
        if (i10 == 3) {
            return "discharging";
        }
        if (i10 == 4) {
            return "connected_not_charging";
        }
        if (i10 != 5) {
            return null;
        }
        return "full";
    }

    public final boolean a() {
        Context context = this.f55838a;
        Intrinsics.checkNotNull(context);
        Object systemService = context.getSystemService("power");
        Intrinsics.b(systemService, "null cannot be cast to non-null type android.os.PowerManager");
        return ((PowerManager) systemService).isPowerSaveMode();
    }

    @Override // Oh.b
    public final void onAttachedToEngine(FlutterPlugin$FlutterPluginBinding binding) {
        Intrinsics.d(binding, "binding");
        this.f55838a = binding.f47276a;
        f fVar = binding.f47278c;
        this.f55840c = new MethodChannel(fVar, "dev.fluttercommunity.plus/battery");
        j jVar = new j(fVar, "dev.fluttercommunity.plus/charging");
        this.f55841d = jVar;
        Intrinsics.checkNotNull(jVar);
        jVar.a(this);
        MethodChannel methodChannel = this.f55840c;
        Intrinsics.checkNotNull(methodChannel);
        methodChannel.b(this);
    }

    @Override // Sh.i
    public final void onCancel(Object obj) {
        Context context = this.f55838a;
        Intrinsics.checkNotNull(context);
        context.unregisterReceiver(this.f55839b);
        this.f55839b = null;
    }

    @Override // Oh.b
    public final void onDetachedFromEngine(FlutterPlugin$FlutterPluginBinding binding) {
        Intrinsics.d(binding, "binding");
        this.f55838a = null;
        MethodChannel methodChannel = this.f55840c;
        Intrinsics.checkNotNull(methodChannel);
        methodChannel.b(null);
        this.f55840c = null;
        j jVar = this.f55841d;
        Intrinsics.checkNotNull(jVar);
        jVar.a(null);
        this.f55841d = null;
    }

    @Override // Sh.i
    public final void onListen(Object obj, g gVar) {
        h hVar = (h) gVar;
        Y2.a aVar = new Y2.a(this, hVar);
        this.f55839b = aVar;
        Context context = this.f55838a;
        if (context != null) {
            F1.b.j(context, aVar, new IntentFilter("android.intent.action.BATTERY_CHANGED"), 4);
        }
        Context context2 = this.f55838a;
        Intrinsics.checkNotNull(context2);
        Object systemService = context2.getSystemService("batterymanager");
        Intrinsics.b(systemService, "null cannot be cast to non-null type android.os.BatteryManager");
        String b7 = b(((BatteryManager) systemService).getIntProperty(6));
        if (b7 != null) {
            hVar.success(b7);
        } else {
            hVar.error("UNAVAILABLE", "Charging status unavailable", null);
        }
    }

    @Override // io.flutter.plugin.common.d
    public final void onMethodCall(MethodCall call, MethodChannel.Result result) {
        Boolean valueOf;
        Intrinsics.d(call, "call");
        String str = call.f47337a;
        if (str != null) {
            int hashCode = str.hashCode();
            String str2 = null;
            if (hashCode != -82096147) {
                if (hashCode != -75204358) {
                    if (hashCode == 144057854 && str.equals("isInBatterySaveMode")) {
                        String MANUFACTURER = Build.MANUFACTURER;
                        Intrinsics.c(MANUFACTURER, "MANUFACTURER");
                        Locale locale = Locale.getDefault();
                        Intrinsics.c(locale, "getDefault(...)");
                        String lowerCase = MANUFACTURER.toLowerCase(locale);
                        Intrinsics.c(lowerCase, "this as java.lang.String).toLowerCase(locale)");
                        int hashCode2 = lowerCase.hashCode();
                        boolean z5 = false;
                        if (hashCode2 == -1206476313) {
                            if (lowerCase.equals("huawei")) {
                                Context context = this.f55838a;
                                Intrinsics.checkNotNull(context);
                                int i10 = Settings.System.getInt(context.getContentResolver(), "SmartModeStatus", -1);
                                if (i10 == -1) {
                                    z5 = a();
                                } else if (i10 == 4) {
                                    z5 = true;
                                }
                                valueOf = Boolean.valueOf(z5);
                            }
                            valueOf = Boolean.valueOf(a());
                        } else if (hashCode2 != -759499589) {
                            if (hashCode2 == 1864941562 && lowerCase.equals(Constants.REFERRER_API_SAMSUNG)) {
                                if (Build.VERSION.SDK_INT < 31) {
                                    Context context2 = this.f55838a;
                                    Intrinsics.checkNotNull(context2);
                                    str2 = Settings.System.getString(context2.getContentResolver(), "psm_switch");
                                }
                                valueOf = Boolean.valueOf(str2 == null ? a() : Intrinsics.areEqual(str2, "1"));
                            }
                            valueOf = Boolean.valueOf(a());
                        } else {
                            if (lowerCase.equals(Constants.REFERRER_API_XIAOMI)) {
                                Context context3 = this.f55838a;
                                Intrinsics.checkNotNull(context3);
                                int i11 = Settings.System.getInt(context3.getContentResolver(), "POWER_SAVE_MODE_OPEN", -1);
                                if (i11 == -1) {
                                    z5 = a();
                                } else if (i11 == 1) {
                                    z5 = true;
                                }
                                valueOf = Boolean.valueOf(z5);
                            }
                            valueOf = Boolean.valueOf(a());
                        }
                        ((io.flutter.plugin.common.a) result).success(valueOf);
                        return;
                    }
                } else if (str.equals("getBatteryState")) {
                    Context context4 = this.f55838a;
                    Intrinsics.checkNotNull(context4);
                    Object systemService = context4.getSystemService("batterymanager");
                    Intrinsics.b(systemService, "null cannot be cast to non-null type android.os.BatteryManager");
                    String b7 = b(((BatteryManager) systemService).getIntProperty(6));
                    if (b7 != null) {
                        ((io.flutter.plugin.common.a) result).success(b7);
                        return;
                    } else {
                        ((io.flutter.plugin.common.a) result).error("UNAVAILABLE", "Charging status not available.", null);
                        return;
                    }
                }
            } else if (str.equals("getBatteryLevel")) {
                Context context5 = this.f55838a;
                Intrinsics.checkNotNull(context5);
                Object systemService2 = context5.getSystemService("batterymanager");
                Intrinsics.b(systemService2, "null cannot be cast to non-null type android.os.BatteryManager");
                int intProperty = ((BatteryManager) systemService2).getIntProperty(4);
                if (intProperty != -1) {
                    ((io.flutter.plugin.common.a) result).success(Integer.valueOf(intProperty));
                    return;
                } else {
                    ((io.flutter.plugin.common.a) result).error("UNAVAILABLE", "Battery level not available.", null);
                    return;
                }
            }
        }
        ((io.flutter.plugin.common.a) result).notImplemented();
    }
}
