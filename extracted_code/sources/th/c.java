package th;

import android.app.Activity;
import android.content.Context;
import io.flutter.embedding.engine.plugins.FlutterPlugin$FlutterPluginBinding;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugin.common.d;
import java.util.Map;
import md.Z;

/* loaded from: classes.dex */
public class c implements d, Oh.b, Ph.a {

    /* renamed from: c, reason: collision with root package name */
    public static final Z f55235c = new Z();

    /* renamed from: a, reason: collision with root package name */
    public MethodChannel f55236a;

    /* renamed from: b, reason: collision with root package name */
    public Activity f55237b;

    @Override // Ph.a
    public final void onAttachedToActivity(ActivityPluginBinding activityPluginBinding) {
        this.f55237b = activityPluginBinding.getActivity();
    }

    @Override // Oh.b
    public final void onAttachedToEngine(FlutterPlugin$FlutterPluginBinding flutterPlugin$FlutterPluginBinding) {
        Context context = flutterPlugin$FlutterPluginBinding.f47276a;
        MethodChannel methodChannel = new MethodChannel(flutterPlugin$FlutterPluginBinding.f47278c, "plugins.flutter.io/integration_test");
        this.f55236a = methodChannel;
        methodChannel.b(this);
    }

    @Override // Ph.a
    public final void onDetachedFromActivity() {
        this.f55237b = null;
    }

    @Override // Ph.a
    public final void onDetachedFromActivityForConfigChanges() {
        this.f55237b = null;
    }

    @Override // Oh.b
    public final void onDetachedFromEngine(FlutterPlugin$FlutterPluginBinding flutterPlugin$FlutterPluginBinding) {
        this.f55236a.b(null);
        this.f55236a = null;
    }

    @Override // io.flutter.plugin.common.d
    public final void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
        String str = methodCall.f47337a;
        str.getClass();
        switch (str) {
            case "captureScreenshot":
                Activity activity = this.f55237b;
                if (activity != null) {
                    b.a(activity, this.f55236a, (io.flutter.plugin.common.a) result);
                    break;
                } else {
                    ((io.flutter.plugin.common.a) result).error("Could not capture screenshot", "Activity not initialized", null);
                    break;
                }
            case "convertFlutterSurfaceToImage":
                Activity activity2 = this.f55237b;
                if (activity2 != null) {
                    b.b(activity2);
                    ((io.flutter.plugin.common.a) result).success(null);
                    break;
                } else {
                    ((io.flutter.plugin.common.a) result).error("Could not convert to image", "Activity not initialized", null);
                    break;
                }
            case "revertFlutterImage":
                Activity activity3 = this.f55237b;
                if (activity3 != null) {
                    b.c(activity3);
                    ((io.flutter.plugin.common.a) result).success(null);
                    break;
                } else {
                    ((io.flutter.plugin.common.a) result).error("Could not revert Flutter image", "Activity not initialized", null);
                    break;
                }
            case "allTestsFinished":
                f55235c.l((Map) methodCall.a("results"));
                ((io.flutter.plugin.common.a) result).success(null);
                break;
            default:
                ((io.flutter.plugin.common.a) result).notImplemented();
                break;
        }
    }

    @Override // Ph.a
    public final void onReattachedToActivityForConfigChanges(ActivityPluginBinding activityPluginBinding) {
        this.f55237b = activityPluginBinding.getActivity();
    }
}
