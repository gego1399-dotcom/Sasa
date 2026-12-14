package s5;

import com.adjust.sdk.AdjustRemoteTrigger;
import com.adjust.sdk.OnRemoteTriggerListener;
import com.adjust.sdk.flutter.AdjustSdk;
import io.flutter.plugin.common.MethodChannel;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class q implements OnRemoteTriggerListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f54797a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AdjustSdk f54798b;

    public q(AdjustSdk adjustSdk, String str) {
        this.f54798b = adjustSdk;
        this.f54797a = str;
    }

    @Override // com.adjust.sdk.OnRemoteTriggerListener
    public final void onRemoteTrigger(AdjustRemoteTrigger adjustRemoteTrigger) {
        MethodChannel methodChannel;
        MethodChannel methodChannel2;
        HashMap remoteTriggerMap;
        AdjustSdk adjustSdk = this.f54798b;
        methodChannel = adjustSdk.channel;
        if (methodChannel != null) {
            methodChannel2 = adjustSdk.channel;
            remoteTriggerMap = adjustSdk.getRemoteTriggerMap(adjustRemoteTrigger);
            methodChannel2.a(this.f54797a, remoteTriggerMap, null);
        }
    }
}
