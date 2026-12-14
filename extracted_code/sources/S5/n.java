package s5;

import com.adjust.sdk.AdjustEventSuccess;
import com.adjust.sdk.OnEventTrackingSucceededListener;
import com.adjust.sdk.flutter.AdjustSdk;
import io.flutter.plugin.common.MethodChannel;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class n implements OnEventTrackingSucceededListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f54791a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AdjustSdk f54792b;

    public n(AdjustSdk adjustSdk, String str) {
        this.f54792b = adjustSdk;
        this.f54791a = str;
    }

    @Override // com.adjust.sdk.OnEventTrackingSucceededListener
    public final void onEventTrackingSucceeded(AdjustEventSuccess adjustEventSuccess) {
        MethodChannel methodChannel;
        MethodChannel methodChannel2;
        HashMap hashMap = new HashMap();
        hashMap.put("message", adjustEventSuccess.message);
        hashMap.put("timestamp", adjustEventSuccess.timestamp);
        hashMap.put("adid", adjustEventSuccess.adid);
        hashMap.put("eventToken", adjustEventSuccess.eventToken);
        hashMap.put("callbackId", adjustEventSuccess.callbackId);
        JSONObject jSONObject = adjustEventSuccess.jsonResponse;
        if (jSONObject != null) {
            hashMap.put("jsonResponse", jSONObject.toString());
        }
        AdjustSdk adjustSdk = this.f54792b;
        methodChannel = adjustSdk.channel;
        if (methodChannel != null) {
            methodChannel2 = adjustSdk.channel;
            methodChannel2.a(this.f54791a, hashMap, null);
        }
    }
}
