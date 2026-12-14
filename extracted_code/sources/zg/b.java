package Zg;

import Rh.J;
import android.content.Context;
import com.google.android.gms.common.GoogleApiAvailability;
import com.huawei.hms.api.HuaweiApiAvailability;
import io.flutter.embedding.engine.plugins.FlutterPlugin$FlutterPluginBinding;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugin.common.d;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"LZg/b;", "LOh/b;", "Lio/flutter/plugin/common/d;", "<init>", "()V", "mobile_services_type_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class b implements Oh.b, d {

    /* renamed from: a, reason: collision with root package name */
    public final a f19320a = new a(0, new J(7));

    /* renamed from: b, reason: collision with root package name */
    public MethodChannel f19321b;

    /* renamed from: c, reason: collision with root package name */
    public Context f19322c;

    @Override // Oh.b
    public final void onAttachedToEngine(FlutterPlugin$FlutterPluginBinding flutterPluginBinding) {
        Intrinsics.d(flutterPluginBinding, "flutterPluginBinding");
        Context context = flutterPluginBinding.f47276a;
        Intrinsics.c(context, "getApplicationContext(...)");
        this.f19322c = context;
        MethodChannel methodChannel = new MethodChannel(flutterPluginBinding.f47278c, "mobile_services_type");
        this.f19321b = methodChannel;
        methodChannel.b(this);
    }

    @Override // Oh.b
    public final void onDetachedFromEngine(FlutterPlugin$FlutterPluginBinding binding) {
        Intrinsics.d(binding, "binding");
        MethodChannel methodChannel = this.f19321b;
        if (methodChannel != null) {
            methodChannel.b(null);
        } else {
            Intrinsics.k("channel");
            throw null;
        }
    }

    @Override // io.flutter.plugin.common.d
    public final void onMethodCall(MethodCall call, MethodChannel.Result result) {
        Intrinsics.d(call, "call");
        String str = call.f47337a;
        boolean areEqual = Intrinsics.areEqual(str, "isGooglePlayServicesAvailable");
        a aVar = this.f19320a;
        if (areEqual) {
            Context context = this.f19322c;
            if (context == null) {
                Intrinsics.k("applicationContext");
                throw null;
            }
            aVar.getClass();
            ((io.flutter.plugin.common.a) result).success(Boolean.valueOf(((GoogleApiAvailability) ((J) aVar.f19319b).f14492b).isGooglePlayServicesAvailable(context) == 0));
            return;
        }
        if (!Intrinsics.areEqual(str, "isHuaweiMediaServicesAvailable")) {
            ((io.flutter.plugin.common.a) result).notImplemented();
            return;
        }
        Context context2 = this.f19322c;
        if (context2 == null) {
            Intrinsics.k("applicationContext");
            throw null;
        }
        aVar.getClass();
        ((io.flutter.plugin.common.a) result).success(Boolean.valueOf(((HuaweiApiAvailability) ((J) aVar.f19319b).f14493c).isHuaweiMobileServicesAvailable(context2) == 0));
    }
}
