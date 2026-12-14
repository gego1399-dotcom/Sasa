package s5;

import com.adjust.sdk.AdjustSessionSuccess;
import com.adjust.sdk.OnSessionTrackingSucceededListener;
import com.adjust.sdk.flutter.AdjustSdk;
import io.flutter.plugin.common.MethodChannel;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class l implements OnSessionTrackingSucceededListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f54787a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AdjustSdk f54788b;

    public l(AdjustSdk adjustSdk, String str) {
        this.f54788b = adjustSdk;
        this.f54787a = str;
    }

    @Override // com.adjust.sdk.OnSessionTrackingSucceededListener
    public final void onSessionTrackingSucceeded(AdjustSessionSuccess adjustSessionSuccess) {
        MethodChannel methodChannel;
        MethodChannel methodChannel2;
        HashMap hashMap = new HashMap();
        hashMap.put("message", adjustSessionSuccess.message);
        hashMap.put("timestamp", adjustSessionSuccess.timestamp);
        hashMap.put("adid", adjustSessionSuccess.adid);
        JSONObject jSONObject = adjustSessionSuccess.jsonResponse;
        if (jSONObject != null) {
            hashMap.put("jsonResponse", jSONObject.toString());
        }
        AdjustSdk adjustSdk = this.f54788b;
        methodChannel = adjustSdk.channel;
        if (methodChannel != null) {
            methodChannel2 = adjustSdk.channel;
            methodChannel2.a(this.f54787a, hashMap, null);
        }
    }
}
