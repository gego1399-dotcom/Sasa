package wh;

import Sh.f;
import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.PackageManager;
import io.flutter.embedding.engine.plugins.FlutterPlugin$FlutterPluginBinding;
import io.flutter.plugin.common.MethodChannel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lwh/a;", "LOh/b;", "<init>", "()V", "device_info_plus_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: wh.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5113a implements Oh.b {

    /* renamed from: a, reason: collision with root package name */
    public MethodChannel f57051a;

    @Override // Oh.b
    public final void onAttachedToEngine(FlutterPlugin$FlutterPluginBinding binding) {
        Intrinsics.d(binding, "binding");
        f fVar = binding.f47278c;
        Intrinsics.c(fVar, "getBinaryMessenger(...)");
        Context context = binding.f47276a;
        Intrinsics.c(context, "getApplicationContext(...)");
        this.f57051a = new MethodChannel(fVar, "dev.fluttercommunity.plus/device_info");
        PackageManager packageManager = context.getPackageManager();
        Intrinsics.c(packageManager, "getPackageManager(...)");
        Object systemService = context.getSystemService("activity");
        Intrinsics.b(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
        b bVar = new b(packageManager, (ActivityManager) systemService);
        MethodChannel methodChannel = this.f57051a;
        if (methodChannel != null) {
            methodChannel.b(bVar);
        } else {
            Intrinsics.k("methodChannel");
            throw null;
        }
    }

    @Override // Oh.b
    public final void onDetachedFromEngine(FlutterPlugin$FlutterPluginBinding binding) {
        Intrinsics.d(binding, "binding");
        MethodChannel methodChannel = this.f57051a;
        if (methodChannel != null) {
            methodChannel.b(null);
        } else {
            Intrinsics.k("methodChannel");
            throw null;
        }
    }
}
