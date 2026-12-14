package ci;

import I2.C0484b;
import android.content.Context;
import io.flutter.embedding.engine.plugins.FlutterPlugin$FlutterPluginBinding;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;

/* renamed from: ci.o, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public class C1640o implements Oh.b, Ph.a {

    /* renamed from: a, reason: collision with root package name */
    public androidx.lifecycle.r f24000a;

    @Override // Ph.a
    public final void onAttachedToActivity(ActivityPluginBinding activityPluginBinding) {
        this.f24000a = activityPluginBinding.getLifecycle().getLifecycle();
    }

    @Override // Oh.b
    public final void onAttachedToEngine(FlutterPlugin$FlutterPluginBinding flutterPlugin$FlutterPluginBinding) {
        io.flutter.plugin.platform.j jVar = flutterPlugin$FlutterPluginBinding.f47280e;
        Sh.f fVar = flutterPlugin$FlutterPluginBinding.f47278c;
        Context context = flutterPlugin$FlutterPluginBinding.f47276a;
        ((C0484b) jVar).d("plugins.flutter.dev/google_maps_android", new C1634l(fVar, context, new B5.K(14, this)));
        Vb.c.c(context, "gmp_flutter_googlemapsflutter_android");
    }

    @Override // Ph.a
    public final void onDetachedFromActivity() {
        this.f24000a = null;
    }

    @Override // Ph.a
    public final void onDetachedFromActivityForConfigChanges() {
        this.f24000a = null;
    }

    @Override // Oh.b
    public final void onDetachedFromEngine(FlutterPlugin$FlutterPluginBinding flutterPlugin$FlutterPluginBinding) {
    }

    @Override // Ph.a
    public final void onReattachedToActivityForConfigChanges(ActivityPluginBinding activityPluginBinding) {
        onAttachedToActivity(activityPluginBinding);
    }
}
