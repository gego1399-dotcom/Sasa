package Rh;

import android.os.Build;
import com.oppwa.mobile.connect.checkout.uicomponent.UiComponentContainer;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;

/* loaded from: classes.dex */
public final class y implements io.flutter.plugin.common.d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ z f14551a;

    public y(z zVar) {
        this.f14551a = zVar;
    }

    @Override // io.flutter.plugin.common.d
    public final void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
        z zVar = this.f14551a;
        if (zVar.f14552a == null) {
            return;
        }
        String str = methodCall.f47337a;
        str.getClass();
        switch (str) {
            case "Scribe.isFeatureAvailable":
                try {
                    ((io.flutter.plugin.common.a) result).success(Boolean.valueOf(zVar.f14552a.a()));
                    break;
                } catch (IllegalStateException e10) {
                    ((io.flutter.plugin.common.a) result).error(UiComponentContainer.RESULT_ERROR, e10.getMessage(), null);
                    return;
                }
            case "Scribe.startStylusHandwriting":
                if (Build.VERSION.SDK_INT < 33) {
                    ((io.flutter.plugin.common.a) result).error(UiComponentContainer.RESULT_ERROR, "Requires API level 33 or higher.", null);
                    break;
                } else {
                    try {
                        zVar.f14552a.c();
                        ((io.flutter.plugin.common.a) result).success(null);
                        break;
                    } catch (IllegalStateException e11) {
                        ((io.flutter.plugin.common.a) result).error(UiComponentContainer.RESULT_ERROR, e11.getMessage(), null);
                        return;
                    }
                }
            case "Scribe.isStylusHandwritingAvailable":
                if (Build.VERSION.SDK_INT < 34) {
                    ((io.flutter.plugin.common.a) result).error(UiComponentContainer.RESULT_ERROR, "Requires API level 34 or higher.", null);
                    break;
                } else {
                    try {
                        ((io.flutter.plugin.common.a) result).success(Boolean.valueOf(zVar.f14552a.b()));
                        break;
                    } catch (IllegalStateException e12) {
                        ((io.flutter.plugin.common.a) result).error(UiComponentContainer.RESULT_ERROR, e12.getMessage(), null);
                        return;
                    }
                }
            default:
                ((io.flutter.plugin.common.a) result).notImplemented();
                break;
        }
    }
}
