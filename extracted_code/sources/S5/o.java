package s5;

import com.adjust.sdk.AdjustEventFailure;
import com.adjust.sdk.OnEventTrackingFailedListener;
import com.adjust.sdk.flutter.AdjustSdk;
import io.flutter.plugin.common.MethodChannel;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class o implements OnEventTrackingFailedListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f54793a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AdjustSdk f54794b;

    public o(AdjustSdk adjustSdk, String str) {
        this.f54794b = adjustSdk;
        this.f54793a = str;
    }

    @Override // com.adjust.sdk.OnEventTrackingFailedListener
    public final void onEventTrackingFailed(AdjustEventFailure adjustEventFailure) {
        MethodChannel methodChannel;
        MethodChannel methodChannel2;
        HashMap hashMap = new HashMap();
        hashMap.put("message", adjustEventFailure.message);
        hashMap.put("timestamp", adjustEventFailure.timestamp);
        hashMap.put("adid", adjustEventFailure.adid);
        hashMap.put("eventToken", adjustEventFailure.eventToken);
        hashMap.put("callbackId", adjustEventFailure.callbackId);
        hashMap.put("willRetry", Boolean.toString(adjustEventFailure.willRetry));
        JSONObject jSONObject = adjustEventFailure.jsonResponse;
        if (jSONObject != null) {
            hashMap.put("jsonResponse", jSONObject.toString());
        }
        AdjustSdk adjustSdk = this.f54794b;
        methodChannel = adjustSdk.channel;
        if (methodChannel != null) {
            methodChannel2 = adjustSdk.channel;
            methodChannel2.a(this.f54793a, hashMap, null);
        }
    }
}
