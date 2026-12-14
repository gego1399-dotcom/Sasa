package Ah;

import android.app.Activity;
import defpackage.e;
import defpackage.f;
import io.flutter.embedding.engine.plugins.FlutterPlugin$FlutterPluginBinding;
import io.flutter.embedding.engine.plugins.activity.ActivityPluginBinding;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"LAh/c;", "LOh/b;", "Lf;", "LPh/a;", "<init>", "()V", "wakelock_plus_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class c implements Oh.b, f, Ph.a {

    /* renamed from: a, reason: collision with root package name */
    public b f830a;

    public final void a(defpackage.b bVar) {
        b bVar2 = this.f830a;
        Intrinsics.checkNotNull(bVar2);
        bVar2.getClass();
        Activity activity = bVar2.f829a;
        if (activity == null) {
            throw new a();
        }
        Intrinsics.checkNotNull(activity);
        Activity activity2 = bVar2.f829a;
        Intrinsics.checkNotNull(activity2);
        boolean z5 = (activity2.getWindow().getAttributes().flags & 128) != 0;
        Boolean a2 = bVar.a();
        Intrinsics.checkNotNull(a2);
        if (a2.booleanValue()) {
            if (z5) {
                return;
            }
            activity.getWindow().addFlags(128);
        } else if (z5) {
            activity.getWindow().clearFlags(128);
        }
    }

    @Override // Ph.a
    public final void onAttachedToActivity(ActivityPluginBinding binding) {
        Intrinsics.d(binding, "binding");
        b bVar = this.f830a;
        if (bVar != null) {
            bVar.f829a = binding.getActivity();
        }
    }

    @Override // Oh.b
    public final void onAttachedToEngine(FlutterPlugin$FlutterPluginBinding flutterPluginBinding) {
        Intrinsics.d(flutterPluginBinding, "flutterPluginBinding");
        Sh.f fVar = flutterPluginBinding.f47278c;
        Intrinsics.c(fVar, "getBinaryMessenger(...)");
        e.a(f.f44249f0, fVar, this);
        this.f830a = new b();
    }

    @Override // Ph.a
    public final void onDetachedFromActivity() {
        b bVar = this.f830a;
        if (bVar != null) {
            bVar.f829a = null;
        }
    }

    @Override // Ph.a
    public final void onDetachedFromActivityForConfigChanges() {
        onDetachedFromActivity();
    }

    @Override // Oh.b
    public final void onDetachedFromEngine(FlutterPlugin$FlutterPluginBinding binding) {
        Intrinsics.d(binding, "binding");
        Sh.f fVar = binding.f47278c;
        Intrinsics.c(fVar, "getBinaryMessenger(...)");
        e.a(f.f44249f0, fVar, null);
        this.f830a = null;
    }

    @Override // Ph.a
    public final void onReattachedToActivityForConfigChanges(ActivityPluginBinding binding) {
        Intrinsics.d(binding, "binding");
        onAttachedToActivity(binding);
    }
}
