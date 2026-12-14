package Eh;

import Sh.f;
import android.content.Context;
import android.os.Vibrator;
import io.flutter.embedding.engine.plugins.FlutterPlugin$FlutterPluginBinding;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;

/* loaded from: classes.dex */
public class d implements Oh.b, Ph.a {

    /* renamed from: a, reason: collision with root package name */
    public c f4290a;

    @Override // Ph.a
    public final void onAttachedToActivity(ActivityPluginBinding activityPluginBinding) {
        this.f4290a.f4289d = activityPluginBinding.getActivity();
    }

    @Override // Oh.b
    public final void onAttachedToEngine(FlutterPlugin$FlutterPluginBinding flutterPlugin$FlutterPluginBinding) {
        Context context = flutterPlugin$FlutterPluginBinding.f47276a;
        f fVar = flutterPlugin$FlutterPluginBinding.f47278c;
        c cVar = new c((Vibrator) context.getSystemService("vibrator"));
        this.f4290a = cVar;
        c.d(fVar, cVar);
    }

    @Override // Ph.a
    public final void onDetachedFromActivity() {
        this.f4290a.f4289d = null;
    }

    @Override // Ph.a
    public final void onDetachedFromActivityForConfigChanges() {
        this.f4290a.f4289d = null;
    }

    @Override // Oh.b
    public final void onDetachedFromEngine(FlutterPlugin$FlutterPluginBinding flutterPlugin$FlutterPluginBinding) {
        c.d(flutterPlugin$FlutterPluginBinding.f47278c, null);
        this.f4290a = null;
    }

    @Override // Ph.a
    public final void onReattachedToActivityForConfigChanges(ActivityPluginBinding activityPluginBinding) {
        this.f4290a.f4289d = activityPluginBinding.getActivity();
    }
}
