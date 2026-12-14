package s5;

import com.adjust.sdk.OnAmazonAdIdReadListener;
import io.flutter.plugin.common.MethodChannel;

/* loaded from: classes3.dex */
public final class j implements OnAmazonAdIdReadListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MethodChannel.Result f54784a;

    public j(MethodChannel.Result result) {
        this.f54784a = result;
    }

    @Override // com.adjust.sdk.OnAmazonAdIdReadListener
    public final void onAmazonAdIdRead(String str) {
        this.f54784a.success(str);
    }
}
