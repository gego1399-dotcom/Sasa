package Rh;

import android.util.Log;
import io.flutter.plugin.common.MethodChannel;

/* loaded from: classes4.dex */
public final class v implements MethodChannel.Result {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ byte[] f14542a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ x f14543b;

    public v(x xVar, byte[] bArr) {
        this.f14543b = xVar;
        this.f14542a = bArr;
    }

    @Override // io.flutter.plugin.common.MethodChannel.Result
    public final void error(String str, String str2, Object obj) {
        Log.e("RestorationChannel", "Error " + str + " while sending restoration data to framework: " + str2);
    }

    @Override // io.flutter.plugin.common.MethodChannel.Result
    public final void notImplemented() {
    }

    @Override // io.flutter.plugin.common.MethodChannel.Result
    public final void success(Object obj) {
        this.f14543b.f14546b = this.f14542a;
    }
}
