package s5;

import com.adjust.sdk.OnSdkVersionReadListener;
import io.flutter.plugin.common.MethodChannel;

/* loaded from: classes3.dex */
public final class f implements OnSdkVersionReadListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MethodChannel.Result f54780a;

    public f(MethodChannel.Result result) {
        this.f54780a = result;
    }

    @Override // com.adjust.sdk.OnSdkVersionReadListener
    public final void onSdkVersionRead(String str) {
        this.f54780a.success(str);
    }
}
