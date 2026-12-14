package A5;

import android.app.Activity;
import android.content.Context;
import io.flutter.embedding.engine.plugins.FlutterPlugin$FlutterPluginBinding;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.plugin.common.MethodChannel;

/* loaded from: classes.dex */
public final class c implements Oh.b, Ph.a {

    /* renamed from: a, reason: collision with root package name */
    public d f644a;

    /* renamed from: b, reason: collision with root package name */
    public MethodChannel f645b;

    /* renamed from: c, reason: collision with root package name */
    public ActivityPluginBinding f646c;

    @Override // Ph.a
    public final void onAttachedToActivity(ActivityPluginBinding activityPluginBinding) {
        Activity activity = activityPluginBinding.getActivity();
        d dVar = this.f644a;
        if (dVar != null) {
            dVar.f649c = activity;
        }
        this.f646c = activityPluginBinding;
        activityPluginBinding.d(dVar);
        this.f646c.a(this.f644a);
    }

    @Override // Oh.b
    public final void onAttachedToEngine(FlutterPlugin$FlutterPluginBinding flutterPlugin$FlutterPluginBinding) {
        Context context = flutterPlugin$FlutterPluginBinding.f47276a;
        this.f644a = new d(context);
        MethodChannel methodChannel = new MethodChannel(flutterPlugin$FlutterPluginBinding.f47278c, "flutter.baseflow.com/permissions/methods");
        this.f645b = methodChannel;
        methodChannel.b(new b(context, new W4.f(1), this.f644a, new f()));
    }

    @Override // Ph.a
    public final void onDetachedFromActivity() {
        d dVar = this.f644a;
        if (dVar != null) {
            dVar.f649c = null;
        }
        ActivityPluginBinding activityPluginBinding = this.f646c;
        if (activityPluginBinding != null) {
            activityPluginBinding.b(dVar);
            this.f646c.e(this.f644a);
        }
        this.f646c = null;
    }

    @Override // Ph.a
    public final void onDetachedFromActivityForConfigChanges() {
        onDetachedFromActivity();
    }

    @Override // Oh.b
    public final void onDetachedFromEngine(FlutterPlugin$FlutterPluginBinding flutterPlugin$FlutterPluginBinding) {
        this.f645b.b(null);
        this.f645b = null;
    }

    @Override // Ph.a
    public final void onReattachedToActivityForConfigChanges(ActivityPluginBinding activityPluginBinding) {
        onAttachedToActivity(activityPluginBinding);
    }
}
