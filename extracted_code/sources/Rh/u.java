package Rh;

import com.oppwa.mobile.connect.checkout.uicomponent.UiComponentContainer;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class u implements io.flutter.plugin.common.d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Ae.d f14541a;

    public u(Ae.d dVar) {
        this.f14541a = dVar;
    }

    @Override // io.flutter.plugin.common.d
    public final void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
        Ae.d dVar = this.f14541a;
        if (((Vh.a) dVar.f804b) == null) {
            return;
        }
        String str = methodCall.f47337a;
        Object obj = methodCall.f47338b;
        str.getClass();
        if (str.equals("ProcessText.processTextAction")) {
            try {
                ArrayList arrayList = (ArrayList) obj;
                ((Vh.a) dVar.f804b).a((String) arrayList.get(0), (String) arrayList.get(1), ((Boolean) arrayList.get(2)).booleanValue(), (io.flutter.plugin.common.a) result);
                return;
            } catch (IllegalStateException e10) {
                ((io.flutter.plugin.common.a) result).error(UiComponentContainer.RESULT_ERROR, e10.getMessage(), null);
                return;
            }
        }
        if (!str.equals("ProcessText.queryTextActions")) {
            ((io.flutter.plugin.common.a) result).notImplemented();
            return;
        }
        try {
            ((io.flutter.plugin.common.a) result).success(((Vh.a) dVar.f804b).b());
        } catch (IllegalStateException e11) {
            ((io.flutter.plugin.common.a) result).error(UiComponentContainer.RESULT_ERROR, e11.getMessage(), null);
        }
    }
}
