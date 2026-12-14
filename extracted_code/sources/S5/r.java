package s5;

import com.adjust.sdk.OnDeeplinkResolvedListener;
import io.flutter.plugin.common.MethodChannel;

/* loaded from: classes3.dex */
public final class r implements OnDeeplinkResolvedListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MethodChannel.Result f54799a;

    public r(MethodChannel.Result result) {
        this.f54799a = result;
    }

    @Override // com.adjust.sdk.OnDeeplinkResolvedListener
    public final void onDeeplinkResolved(String str) {
        this.f54799a.success(str);
    }
}
