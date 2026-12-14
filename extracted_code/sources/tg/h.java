package tg;

import android.os.Handler;
import android.os.Looper;
import io.flutter.plugin.common.MethodChannel;

/* loaded from: classes4.dex */
public final class h implements MethodChannel.Result {

    /* renamed from: a, reason: collision with root package name */
    public final io.flutter.plugin.common.a f55212a;

    /* renamed from: b, reason: collision with root package name */
    public final Handler f55213b = new Handler(Looper.getMainLooper());

    public h(io.flutter.plugin.common.a aVar) {
        this.f55212a = aVar;
    }

    @Override // io.flutter.plugin.common.MethodChannel.Result
    public final void error(String str, String str2, Object obj) {
        this.f55213b.post(new f(this, str, str2, obj));
    }

    @Override // io.flutter.plugin.common.MethodChannel.Result
    public final void notImplemented() {
        this.f55213b.post(new g(this));
    }

    @Override // io.flutter.plugin.common.MethodChannel.Result
    public final void success(Object obj) {
        this.f55213b.post(new e(this, obj));
    }
}
