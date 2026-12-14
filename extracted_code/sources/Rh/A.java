package Rh;

import android.os.Build;
import com.oppwa.mobile.connect.checkout.uicomponent.UiComponentContainer;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;

/* loaded from: classes.dex */
public final class A implements io.flutter.plugin.common.d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C3.c f14462a;

    public A(C3.c cVar) {
        this.f14462a = cVar;
    }

    @Override // io.flutter.plugin.common.d
    public final void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
        int i10;
        C3.c cVar = this.f14462a;
        if (((Wh.a) cVar.f2418a) == null) {
            return;
        }
        String str = methodCall.f47337a;
        str.getClass();
        i10 = 2;
        switch (str) {
            case "SensitiveContent.getContentSensitivity":
                try {
                    int a2 = ((Wh.a) cVar.f2418a).a();
                    if (a2 == 0) {
                        i10 = 0;
                    } else if (a2 == 1) {
                        i10 = 1;
                    } else if (a2 != 2) {
                        i10 = 3;
                    }
                    ((io.flutter.plugin.common.a) result).success(Integer.valueOf(i10));
                    return;
                } catch (IllegalArgumentException | IllegalStateException e10) {
                    ((io.flutter.plugin.common.a) result).error(UiComponentContainer.RESULT_ERROR, e10.getMessage(), null);
                    return;
                }
            case "SensitiveContent.setContentSensitivity":
                int intValue = ((Integer) methodCall.f47338b).intValue();
                try {
                    Wh.a aVar = (Wh.a) cVar.f2418a;
                    if (intValue == 0) {
                        i10 = 0;
                    } else if (intValue == 1) {
                        i10 = 1;
                    } else if (intValue != 2) {
                        throw new IllegalArgumentException(C.j(intValue, "contentSensitivityIndex ", " not known to the SensitiveContentChannel."));
                    }
                    aVar.b(i10);
                    return;
                } catch (IllegalArgumentException | IllegalStateException e11) {
                    ((io.flutter.plugin.common.a) result).error(UiComponentContainer.RESULT_ERROR, e11.getMessage(), null);
                    return;
                }
            case "SensitiveContent.isSupported":
                ((Wh.a) cVar.f2418a).getClass();
                ((io.flutter.plugin.common.a) result).success(Boolean.valueOf(Build.VERSION.SDK_INT >= 35));
                return;
            default:
                ((io.flutter.plugin.common.a) result).notImplemented();
                return;
        }
    }
}
