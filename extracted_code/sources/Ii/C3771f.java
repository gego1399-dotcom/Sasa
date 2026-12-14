package ii;

import Bd.o;
import android.util.Log;
import io.flutter.embedding.engine.plugins.FlutterPlugin$FlutterPluginBinding;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;

/* renamed from: ii.f, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3771f implements Oh.b, Ph.a {

    /* renamed from: a, reason: collision with root package name */
    public o f47189a;

    @Override // Ph.a
    public final void onAttachedToActivity(ActivityPluginBinding activityPluginBinding) {
        o oVar = this.f47189a;
        if (oVar == null) {
            Log.wtf("UrlLauncherPlugin", "urlLauncher was never set.");
        } else {
            oVar.f1975d = activityPluginBinding.getActivity();
        }
    }

    @Override // Oh.b
    public final void onAttachedToEngine(FlutterPlugin$FlutterPluginBinding flutterPlugin$FlutterPluginBinding) {
        o oVar = new o(flutterPlugin$FlutterPluginBinding.f47276a);
        this.f47189a = oVar;
        C3769d c3769d = InterfaceC3770e.f47188C0;
        Sh.f fVar = flutterPlugin$FlutterPluginBinding.f47278c;
        c3769d.getClass();
        C3769d.a(fVar, oVar);
    }

    @Override // Ph.a
    public final void onDetachedFromActivity() {
        o oVar = this.f47189a;
        if (oVar == null) {
            Log.wtf("UrlLauncherPlugin", "urlLauncher was never set.");
        } else {
            oVar.f1975d = null;
        }
    }

    @Override // Ph.a
    public final void onDetachedFromActivityForConfigChanges() {
        onDetachedFromActivity();
    }

    @Override // Oh.b
    public final void onDetachedFromEngine(FlutterPlugin$FlutterPluginBinding flutterPlugin$FlutterPluginBinding) {
        if (this.f47189a == null) {
            Log.wtf("UrlLauncherPlugin", "Already detached from the engine.");
            return;
        }
        C3769d c3769d = InterfaceC3770e.f47188C0;
        Sh.f fVar = flutterPlugin$FlutterPluginBinding.f47278c;
        c3769d.getClass();
        C3769d.a(fVar, null);
        this.f47189a = null;
    }

    @Override // Ph.a
    public final void onReattachedToActivityForConfigChanges(ActivityPluginBinding activityPluginBinding) {
        onAttachedToActivity(activityPluginBinding);
    }
}
