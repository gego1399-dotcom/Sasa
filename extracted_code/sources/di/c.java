package di;

import android.content.Context;
import io.flutter.embedding.engine.plugins.FlutterPlugin$FlutterPluginBinding;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;

/* loaded from: classes.dex */
public class c implements Oh.b, Ph.a {

    /* renamed from: a, reason: collision with root package name */
    public C2997b f42667a;

    /* renamed from: b, reason: collision with root package name */
    public Sh.f f42668b;

    /* renamed from: c, reason: collision with root package name */
    public ActivityPluginBinding f42669c;

    @Override // Ph.a
    public final void onAttachedToActivity(ActivityPluginBinding activityPluginBinding) {
        this.f42669c = activityPluginBinding;
        activityPluginBinding.d(this.f42667a);
        this.f42667a.f42663b = activityPluginBinding.getActivity();
    }

    @Override // Oh.b
    public final void onAttachedToEngine(FlutterPlugin$FlutterPluginBinding flutterPlugin$FlutterPluginBinding) {
        Sh.f fVar = flutterPlugin$FlutterPluginBinding.f47278c;
        Context context = flutterPlugin$FlutterPluginBinding.f47276a;
        io.sentry.util.g gVar = new io.sentry.util.g(11);
        this.f42668b = fVar;
        C2997b c2997b = new C2997b(context, gVar);
        this.f42667a = c2997b;
        f.a(fVar, c2997b);
    }

    @Override // Ph.a
    public final void onDetachedFromActivity() {
        this.f42669c.b(this.f42667a);
        this.f42667a.f42663b = null;
        this.f42669c = null;
    }

    @Override // Ph.a
    public final void onDetachedFromActivityForConfigChanges() {
        this.f42669c.b(this.f42667a);
        this.f42667a.f42663b = null;
        this.f42669c = null;
    }

    @Override // Oh.b
    public final void onDetachedFromEngine(FlutterPlugin$FlutterPluginBinding flutterPlugin$FlutterPluginBinding) {
        this.f42667a = null;
        Sh.f fVar = this.f42668b;
        if (fVar != null) {
            f.a(fVar, null);
            this.f42668b = null;
        }
    }

    @Override // Ph.a
    public final void onReattachedToActivityForConfigChanges(ActivityPluginBinding activityPluginBinding) {
        this.f42669c = activityPluginBinding;
        activityPluginBinding.d(this.f42667a);
        this.f42667a.f42663b = activityPluginBinding.getActivity();
    }
}
