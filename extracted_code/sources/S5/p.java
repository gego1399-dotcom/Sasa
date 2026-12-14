package s5;

import android.net.Uri;
import com.adjust.sdk.Constants;
import com.adjust.sdk.OnDeferredDeeplinkResponseListener;
import com.adjust.sdk.flutter.AdjustSdk;
import io.flutter.plugin.common.MethodChannel;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class p implements OnDeferredDeeplinkResponseListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f54795a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AdjustSdk f54796b;

    public p(AdjustSdk adjustSdk, String str) {
        this.f54796b = adjustSdk;
        this.f54795a = str;
    }

    @Override // com.adjust.sdk.OnDeferredDeeplinkResponseListener
    public final boolean launchReceivedDeeplink(Uri uri) {
        MethodChannel methodChannel;
        boolean z5;
        MethodChannel methodChannel2;
        HashMap hashMap = new HashMap();
        hashMap.put(Constants.DEEPLINK, uri.toString());
        AdjustSdk adjustSdk = this.f54796b;
        methodChannel = adjustSdk.channel;
        if (methodChannel != null) {
            methodChannel2 = adjustSdk.channel;
            methodChannel2.a(this.f54795a, hashMap, null);
        }
        z5 = AdjustSdk.isDeferredDeeplinkOpeningEnabled;
        return z5;
    }
}
