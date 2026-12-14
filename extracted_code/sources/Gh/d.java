package gh;

import android.app.Activity;
import android.content.Intent;
import com.talabat.secure_payment_redirection.SecurePaymentRedirectionWebViewActivity;
import io.flutter.embedding.engine.plugins.FlutterPlugin$FlutterPluginBinding;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lgh/d;", "LOh/b;", "Lio/flutter/plugin/common/d;", "LPh/a;", "<init>", "()V", "secure_payment_redirection_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class d implements Oh.b, io.flutter.plugin.common.d, Ph.a {

    /* renamed from: a, reason: collision with root package name */
    public MethodChannel f45363a;

    /* renamed from: b, reason: collision with root package name */
    public Activity f45364b;

    @Override // Ph.a
    public final void onAttachedToActivity(ActivityPluginBinding binding) {
        Intrinsics.d(binding, "binding");
        this.f45364b = binding.getActivity();
    }

    @Override // Oh.b
    public final void onAttachedToEngine(FlutterPlugin$FlutterPluginBinding flutterPluginBinding) {
        Intrinsics.d(flutterPluginBinding, "flutterPluginBinding");
        MethodChannel methodChannel = new MethodChannel(flutterPluginBinding.f47278c, "secure_payment_redirection");
        this.f45363a = methodChannel;
        methodChannel.b(this);
    }

    @Override // Ph.a
    public final void onDetachedFromActivity() {
        this.f45364b = null;
    }

    @Override // Ph.a
    public final void onDetachedFromActivityForConfigChanges() {
        this.f45364b = null;
    }

    @Override // Oh.b
    public final void onDetachedFromEngine(FlutterPlugin$FlutterPluginBinding binding) {
        Intrinsics.d(binding, "binding");
        MethodChannel methodChannel = this.f45363a;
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
        if (!Intrinsics.areEqual(call.f47337a, "finalisePaymentRedirection")) {
            ((io.flutter.plugin.common.a) result).notImplemented();
            return;
        }
        Object obj = call.f47338b;
        Map map = obj instanceof Map ? (Map) obj : null;
        Object obj2 = map != null ? map.get("redirectUrl") : null;
        String str = obj2 instanceof String ? (String) obj2 : null;
        if (str == null) {
            ((io.flutter.plugin.common.a) result).error("invalidArgument", "Argument redirectUrl was missing or incorrect", null);
            return;
        }
        if (this.f45364b == null) {
            ((io.flutter.plugin.common.a) result).error("ACTIVITY_NULL", "Activity is null, cannot start SecurePaymentRedirectionWebViewActivity", null);
            return;
        }
        Intent intent = new Intent(this.f45364b, (Class<?>) SecurePaymentRedirectionWebViewActivity.class);
        intent.putExtra("redirectUrl", str);
        Activity activity = this.f45364b;
        if (activity != null) {
            activity.startActivity(intent);
        }
        Lazy lazy = b.f45357d;
        io.flutter.plugin.common.a aVar = (io.flutter.plugin.common.a) result;
        Zl.b.x().b(new c(aVar, 0));
        Zl.b.x().c(new c(aVar, 1));
        Zl.b.x().a(new c(aVar, 2));
    }

    @Override // Ph.a
    public final void onReattachedToActivityForConfigChanges(ActivityPluginBinding binding) {
        Intrinsics.d(binding, "binding");
        this.f45364b = binding.getActivity();
    }
}
