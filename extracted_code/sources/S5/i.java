package s5;

import com.adjust.sdk.OnGoogleAdIdReadListener;
import io.flutter.plugin.common.MethodChannel;

/* loaded from: classes3.dex */
public final class i implements OnGoogleAdIdReadListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MethodChannel.Result f54783a;

    public i(MethodChannel.Result result) {
        this.f54783a = result;
    }

    @Override // com.adjust.sdk.OnGoogleAdIdReadListener
    public final void onGoogleAdIdRead(String str) {
        this.f54783a.success(str);
    }
}
