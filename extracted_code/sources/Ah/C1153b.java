package ah;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import io.flutter.embedding.engine.plugins.FlutterPlugin$FlutterPluginBinding;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugin.common.d;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lah/b;", "LOh/b;", "Lio/flutter/plugin/common/d;", "<init>", "()V", "payment_native_storage_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: ah.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C1153b implements Oh.b, d {

    /* renamed from: a, reason: collision with root package name */
    public MethodChannel f19941a;

    @Override // Oh.b
    public final void onAttachedToEngine(FlutterPlugin$FlutterPluginBinding binding) {
        Intrinsics.d(binding, "binding");
        MethodChannel methodChannel = new MethodChannel(binding.f47278c, "com.talabat.flutter/payment_native_storage");
        this.f19941a = methodChannel;
        methodChannel.b(this);
    }

    @Override // Oh.b
    public final void onDetachedFromEngine(FlutterPlugin$FlutterPluginBinding binding) {
        Intrinsics.d(binding, "binding");
        MethodChannel methodChannel = this.f19941a;
        if (methodChannel != null) {
            methodChannel.b(null);
        } else {
            Intrinsics.k("channel");
            throw null;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // io.flutter.plugin.common.d
    public final void onMethodCall(MethodCall call, MethodChannel.Result result) {
        Intrinsics.d(call, "call");
        String str = (String) call.a("instance");
        if (str == null) {
            ((io.flutter.plugin.common.a) result).error("INVALID_ARGUMENT", "Missing 'instance' argument", null);
            return;
        }
        Map map = (Map) AbstractC1152a.a().get(str);
        if (map == null) {
            ((io.flutter.plugin.common.a) result).error("INVALID_ARGUMENT", "Unknown instance: ".concat(str), null);
            return;
        }
        String str2 = call.f47337a;
        if (str2 != null) {
            switch (str2.hashCode()) {
                case -1249367445:
                    if (str2.equals("getAll")) {
                        ((io.flutter.plugin.common.a) result).success(new HashMap(map));
                        return;
                    }
                    break;
                case -934610812:
                    if (str2.equals("remove")) {
                        String str3 = (String) call.a("key");
                        if (str3 == null) {
                            ((io.flutter.plugin.common.a) result).error("INVALID_ARGUMENT", "Missing 'key'", null);
                            return;
                        } else {
                            map.remove(str3);
                            ((io.flutter.plugin.common.a) result).success(null);
                            return;
                        }
                    }
                    break;
                case 94746189:
                    if (str2.equals("clear")) {
                        map.clear();
                        ((io.flutter.plugin.common.a) result).success(null);
                        return;
                    }
                    break;
                case 1406685743:
                    if (str2.equals("setValue")) {
                        String str4 = (String) call.a("key");
                        if (str4 == null) {
                            ((io.flutter.plugin.common.a) result).error("INVALID_ARGUMENT", "Missing 'key'", null);
                            return;
                        } else {
                            map.put(str4, call.a(AppMeasurementSdk.ConditionalUserProperty.VALUE));
                            ((io.flutter.plugin.common.a) result).success(null);
                            return;
                        }
                    }
                    break;
                case 1967798203:
                    if (str2.equals("getValue")) {
                        String str5 = (String) call.a("key");
                        if (str5 == null) {
                            ((io.flutter.plugin.common.a) result).error("INVALID_ARGUMENT", "Missing 'key'", null);
                            return;
                        } else {
                            ((io.flutter.plugin.common.a) result).success(map.get(str5));
                            return;
                        }
                    }
                    break;
            }
        }
        ((io.flutter.plugin.common.a) result).notImplemented();
    }
}
