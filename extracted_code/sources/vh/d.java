package vh;

import Sh.f;
import Sh.j;
import android.content.Context;
import android.net.ConnectivityManager;
import io.flutter.embedding.engine.plugins.FlutterPlugin$FlutterPluginBinding;
import io.flutter.plugin.common.MethodChannel;
import nc.J0;

/* loaded from: classes.dex */
public class d implements Oh.b {

    /* renamed from: a, reason: collision with root package name */
    public MethodChannel f56848a;

    /* renamed from: b, reason: collision with root package name */
    public j f56849b;

    /* renamed from: c, reason: collision with root package name */
    public b f56850c;

    @Override // Oh.b
    public final void onAttachedToEngine(FlutterPlugin$FlutterPluginBinding flutterPlugin$FlutterPluginBinding) {
        f fVar = flutterPlugin$FlutterPluginBinding.f47278c;
        Context context = flutterPlugin$FlutterPluginBinding.f47276a;
        this.f56848a = new MethodChannel(fVar, "dev.fluttercommunity.plus/connectivity");
        this.f56849b = new j(fVar, "dev.fluttercommunity.plus/connectivity_status");
        J0 j02 = new J0(14, (ConnectivityManager) context.getSystemService("connectivity"));
        c cVar = new c(j02);
        this.f56850c = new b(context, j02);
        this.f56848a.b(cVar);
        this.f56849b.a(this.f56850c);
    }

    @Override // Oh.b
    public final void onDetachedFromEngine(FlutterPlugin$FlutterPluginBinding flutterPlugin$FlutterPluginBinding) {
        this.f56848a.b(null);
        this.f56849b.a(null);
        this.f56850c.onCancel(null);
        this.f56848a = null;
        this.f56849b = null;
        this.f56850c = null;
    }
}
