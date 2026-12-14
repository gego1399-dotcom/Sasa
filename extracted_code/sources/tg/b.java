package Tg;

import I2.C0484b;
import Sh.f;
import io.flutter.embedding.engine.plugins.FlutterPlugin$FlutterPluginBinding;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import io.flutter.plugin.platform.j;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"LTg/b;", "LOh/b;", "LPh/a;", "<init>", "()V", "google_pay_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class b implements Oh.b, Ph.a {

    /* renamed from: a, reason: collision with root package name */
    public FlutterPlugin$FlutterPluginBinding f15820a;

    /* renamed from: b, reason: collision with root package name */
    public c f15821b;

    @Override // Ph.a
    public final void onAttachedToActivity(ActivityPluginBinding activityPluginBinding) {
        Intrinsics.d(activityPluginBinding, "activityPluginBinding");
        FlutterPlugin$FlutterPluginBinding flutterPlugin$FlutterPluginBinding = this.f15820a;
        if (flutterPlugin$FlutterPluginBinding != null) {
            this.f15821b = new c(flutterPlugin$FlutterPluginBinding, activityPluginBinding);
        } else {
            Intrinsics.k("flutterPluginBinding");
            throw null;
        }
    }

    @Override // Oh.b
    public final void onAttachedToEngine(FlutterPlugin$FlutterPluginBinding flutterPluginBinding) {
        Intrinsics.d(flutterPluginBinding, "flutterPluginBinding");
        this.f15820a = flutterPluginBinding;
        j jVar = flutterPluginBinding.f47280e;
        f fVar = flutterPluginBinding.f47278c;
        Intrinsics.c(fVar, "getBinaryMessenger(...)");
        ((C0484b) jVar).d("plugins.flutter.io/pay/google_pay_button", new Qg.c(fVar));
    }

    @Override // Ph.a
    public final void onDetachedFromActivity() {
        c cVar = this.f15821b;
        if (cVar == null) {
            Intrinsics.k("methodCallHandler");
            throw null;
        }
        cVar.f15823b.b(null);
        ActivityPluginBinding activityPluginBinding = cVar.f15822a;
        if (activityPluginBinding != null) {
            activityPluginBinding.b(cVar.f15824c);
        }
    }

    @Override // Ph.a
    public final void onDetachedFromActivityForConfigChanges() {
        onDetachedFromActivity();
    }

    @Override // Oh.b
    public final void onDetachedFromEngine(FlutterPlugin$FlutterPluginBinding binding) {
        Intrinsics.d(binding, "binding");
    }

    @Override // Ph.a
    public final void onReattachedToActivityForConfigChanges(ActivityPluginBinding activityPluginBinding) {
        Intrinsics.d(activityPluginBinding, "activityPluginBinding");
        onAttachedToActivity(activityPluginBinding);
    }
}
