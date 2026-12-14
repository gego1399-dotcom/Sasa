package Rh;

import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;

/* loaded from: classes.dex */
public final class w implements io.flutter.plugin.common.d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ x f14544a;

    public w(x xVar) {
        this.f14544a = xVar;
    }

    @Override // io.flutter.plugin.common.d
    public final void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
        String str = methodCall.f47337a;
        Object obj = methodCall.f47338b;
        str.getClass();
        boolean equals = str.equals("get");
        x xVar = this.f14544a;
        if (!equals) {
            if (!str.equals("put")) {
                ((io.flutter.plugin.common.a) result).notImplemented();
                return;
            } else {
                xVar.f14546b = (byte[]) obj;
                ((io.flutter.plugin.common.a) result).success(null);
                return;
            }
        }
        xVar.f14550f = true;
        if (!xVar.f14549e && xVar.f14545a) {
            xVar.f14548d = (io.flutter.plugin.common.a) result;
        } else {
            ((io.flutter.plugin.common.a) result).success(x.a(xVar.f14546b));
        }
    }
}
