package io.flutter.plugin.common;

import Sh.e;
import Sh.k;
import android.util.Log;
import io.flutter.plugin.common.MethodChannel;
import java.nio.ByteBuffer;

/* loaded from: classes4.dex */
public final class c implements e {

    /* renamed from: a, reason: collision with root package name */
    public final MethodChannel.Result f47347a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MethodChannel f47348b;

    public c(MethodChannel methodChannel, MethodChannel.Result result) {
        this.f47348b = methodChannel;
        this.f47347a = result;
    }

    @Override // Sh.e
    public final void a(ByteBuffer byteBuffer) {
        MethodChannel methodChannel = this.f47348b;
        MethodChannel.Result result = this.f47347a;
        try {
            if (byteBuffer == null) {
                result.notImplemented();
            } else {
                try {
                    result.success(methodChannel.f47341c.c(byteBuffer));
                } catch (k e10) {
                    result.error(e10.f15099a, e10.getMessage(), e10.f15100b);
                }
            }
        } catch (RuntimeException e11) {
            Log.e("MethodChannel#" + methodChannel.f47340b, "Failed to handle method call result", e11);
        }
    }
}
