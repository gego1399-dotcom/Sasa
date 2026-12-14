package Rh;

import com.oppwa.mobile.connect.checkout.uicomponent.UiComponentContainer;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.util.HashMap;

/* renamed from: Rh.h, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0842h implements io.flutter.plugin.common.d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C0843i f14502a;

    public C0842h(C0843i c0843i) {
        this.f14502a = c0843i;
    }

    @Override // io.flutter.plugin.common.d
    public final void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
        C0843i c0843i = this.f14502a;
        if (c0843i.f14503a == null) {
            return;
        }
        String str = methodCall.f47337a;
        try {
            if (str.hashCode() == -1307105544 && str.equals("activateSystemCursor")) {
                try {
                    c0843i.f14503a.j((String) ((HashMap) methodCall.f47338b).get("kind"));
                    ((io.flutter.plugin.common.a) result).success(Boolean.TRUE);
                } catch (Exception e10) {
                    ((io.flutter.plugin.common.a) result).error(UiComponentContainer.RESULT_ERROR, "Error when setting cursors: " + e10.getMessage(), null);
                }
            }
        } catch (Exception e11) {
            ((io.flutter.plugin.common.a) result).error(UiComponentContainer.RESULT_ERROR, "Unhandled error: " + e11.getMessage(), null);
        }
    }
}
