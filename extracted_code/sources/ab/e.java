package ab;

import io.flutter.embedding.engine.plugins.FlutterPlugin$FlutterPluginBinding;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lab/e;", "LOh/b;", "LPh/a;", "<init>", "()V", "flutter_custom_tabs_android_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class e implements Oh.b, Ph.a {

    /* renamed from: a, reason: collision with root package name */
    public d f19901a;

    @Override // Ph.a
    public final void onAttachedToActivity(ActivityPluginBinding binding) {
        Intrinsics.d(binding, "binding");
        d dVar = this.f19901a;
        if (dVar == null) {
            return;
        }
        dVar.c(binding.getActivity());
    }

    @Override // Oh.b
    public final void onAttachedToEngine(FlutterPlugin$FlutterPluginBinding binding) {
        Intrinsics.d(binding, "binding");
        this.f19901a = new d();
        b bVar = c.f19894a;
        Sh.f fVar = binding.f47278c;
        Intrinsics.c(fVar, "getBinaryMessenger(...)");
        b.a(bVar, fVar, this.f19901a);
    }

    @Override // Ph.a
    public final void onDetachedFromActivity() {
        d dVar = this.f19901a;
        if (dVar == null) {
            return;
        }
        dVar.c(null);
    }

    @Override // Ph.a
    public final void onDetachedFromActivityForConfigChanges() {
        onDetachedFromActivity();
    }

    @Override // Oh.b
    public final void onDetachedFromEngine(FlutterPlugin$FlutterPluginBinding binding) {
        Intrinsics.d(binding, "binding");
        if (this.f19901a == null) {
            return;
        }
        b bVar = c.f19894a;
        Sh.f fVar = binding.f47278c;
        Intrinsics.c(fVar, "getBinaryMessenger(...)");
        b.a(bVar, fVar, null);
        this.f19901a = null;
    }

    @Override // Ph.a
    public final void onReattachedToActivityForConfigChanges(ActivityPluginBinding binding) {
        Intrinsics.d(binding, "binding");
        onAttachedToActivity(binding);
    }
}
