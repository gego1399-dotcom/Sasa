package s5;

import com.adjust.sdk.OnAdidReadListener;
import io.flutter.plugin.common.MethodChannel;

/* renamed from: s5.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C4782a implements OnAdidReadListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MethodChannel.Result f54775a;

    public C4782a(MethodChannel.Result result) {
        this.f54775a = result;
    }

    @Override // com.adjust.sdk.OnAdidReadListener
    public final void onAdidRead(String str) {
        this.f54775a.success(str);
    }
}
