package s5;

import com.adjust.sdk.OnAdidReadListener;
import io.flutter.plugin.common.MethodChannel;

/* renamed from: s5.b, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4783b implements OnAdidReadListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MethodChannel.Result f54776a;

    public C4783b(MethodChannel.Result result) {
        this.f54776a = result;
    }

    @Override // com.adjust.sdk.OnAdidReadListener
    public final void onAdidRead(String str) {
        this.f54776a.success(str);
    }
}
