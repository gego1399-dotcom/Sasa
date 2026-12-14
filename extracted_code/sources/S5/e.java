package s5;

import android.net.Uri;
import com.adjust.sdk.OnLastDeeplinkReadListener;
import io.flutter.plugin.common.MethodChannel;

/* loaded from: classes3.dex */
public final class e implements OnLastDeeplinkReadListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MethodChannel.Result f54779a;

    public e(MethodChannel.Result result) {
        this.f54779a = result;
    }

    @Override // com.adjust.sdk.OnLastDeeplinkReadListener
    public final void onLastDeeplinkRead(Uri uri) {
        MethodChannel.Result result = this.f54779a;
        if (uri != null) {
            result.success(uri.toString());
        } else {
            result.success("");
        }
    }
}
