package s5;

import com.adjust.sdk.OnIsEnabledListener;
import io.flutter.plugin.common.MethodChannel;

/* loaded from: classes3.dex */
public final class s implements OnIsEnabledListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MethodChannel.Result f54800a;

    public s(MethodChannel.Result result) {
        this.f54800a = result;
    }

    @Override // com.adjust.sdk.OnIsEnabledListener
    public final void onIsEnabledRead(boolean z5) {
        this.f54800a.success(Boolean.valueOf(z5));
    }
}
