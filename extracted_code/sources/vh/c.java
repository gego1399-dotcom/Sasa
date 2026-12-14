package vh;

import android.net.ConnectivityManager;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import nc.J0;

/* loaded from: classes.dex */
public final class c implements io.flutter.plugin.common.d {

    /* renamed from: a, reason: collision with root package name */
    public final J0 f56847a;

    public c(J0 j02) {
        this.f56847a = j02;
    }

    @Override // io.flutter.plugin.common.d
    public final void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
        if (!"check".equals(methodCall.f47337a)) {
            ((io.flutter.plugin.common.a) result).notImplemented();
            return;
        }
        ConnectivityManager connectivityManager = (ConnectivityManager) this.f56847a.f52359b;
        ((io.flutter.plugin.common.a) result).success(J0.k(connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork())));
    }
}
