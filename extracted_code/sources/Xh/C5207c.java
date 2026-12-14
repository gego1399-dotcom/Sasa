package xh;

import Sh.f;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.wifi.WifiManager;
import android.os.Build;
import io.flutter.embedding.engine.plugins.FlutterPlugin$FlutterPluginBinding;
import io.flutter.plugin.common.MethodChannel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lxh/c;", "LOh/b;", "<init>", "()V", "network_info_plus_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* renamed from: xh.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5207c implements Oh.b {

    /* renamed from: a, reason: collision with root package name */
    public MethodChannel f57543a;

    @Override // Oh.b
    public final void onAttachedToEngine(FlutterPlugin$FlutterPluginBinding binding) {
        ConnectivityManager connectivityManager;
        Intrinsics.d(binding, "binding");
        f fVar = binding.f47278c;
        Intrinsics.c(fVar, "getBinaryMessenger(...)");
        Context context = binding.f47276a;
        Intrinsics.c(context, "getApplicationContext(...)");
        this.f57543a = new MethodChannel(fVar, "dev.fluttercommunity.plus/network_info");
        Object systemService = context.getApplicationContext().getSystemService("wifi");
        Intrinsics.b(systemService, "null cannot be cast to non-null type android.net.wifi.WifiManager");
        WifiManager wifiManager = (WifiManager) systemService;
        if (Build.VERSION.SDK_INT >= 31) {
            Object systemService2 = context.getApplicationContext().getSystemService("connectivity");
            Intrinsics.b(systemService2, "null cannot be cast to non-null type android.net.ConnectivityManager");
            connectivityManager = (ConnectivityManager) systemService2;
        } else {
            connectivityManager = null;
        }
        C5206b c5206b = new C5206b(new C5205a(wifiManager, connectivityManager));
        MethodChannel methodChannel = this.f57543a;
        if (methodChannel != null) {
            methodChannel.b(c5206b);
        } else {
            Intrinsics.k("methodChannel");
            throw null;
        }
    }

    @Override // Oh.b
    public final void onDetachedFromEngine(FlutterPlugin$FlutterPluginBinding binding) {
        Intrinsics.d(binding, "binding");
        MethodChannel methodChannel = this.f57543a;
        if (methodChannel != null) {
            methodChannel.b(null);
        } else {
            Intrinsics.k("methodChannel");
            throw null;
        }
    }
}
