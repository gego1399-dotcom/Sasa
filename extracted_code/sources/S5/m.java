package s5;

import com.adjust.sdk.AdjustSessionFailure;
import com.adjust.sdk.OnSessionTrackingFailedListener;
import com.adjust.sdk.flutter.AdjustSdk;
import io.flutter.plugin.common.MethodChannel;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class m implements OnSessionTrackingFailedListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f54789a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AdjustSdk f54790b;

    public m(AdjustSdk adjustSdk, String str) {
        this.f54790b = adjustSdk;
        this.f54789a = str;
    }

    @Override // com.adjust.sdk.OnSessionTrackingFailedListener
    public final void onSessionTrackingFailed(AdjustSessionFailure adjustSessionFailure) {
        MethodChannel methodChannel;
        MethodChannel methodChannel2;
        HashMap hashMap = new HashMap();
        hashMap.put("message", adjustSessionFailure.message);
        hashMap.put("timestamp", adjustSessionFailure.timestamp);
        hashMap.put("adid", adjustSessionFailure.adid);
        hashMap.put("willRetry", Boolean.toString(adjustSessionFailure.willRetry));
        JSONObject jSONObject = adjustSessionFailure.jsonResponse;
        if (jSONObject != null) {
            hashMap.put("jsonResponse", jSONObject.toString());
        }
        AdjustSdk adjustSdk = this.f54790b;
        methodChannel = adjustSdk.channel;
        if (methodChannel != null) {
            methodChannel2 = adjustSdk.channel;
            methodChannel2.a(this.f54789a, hashMap, null);
        }
    }
}
