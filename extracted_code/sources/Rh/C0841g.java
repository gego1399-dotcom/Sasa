package Rh;

import com.oppwa.mobile.connect.checkout.uicomponent.UiComponentContainer;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: Rh.g, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C0841g implements io.flutter.plugin.common.d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Ae.d f14501a;

    public C0841g(Ae.d dVar) {
        this.f14501a = dVar;
    }

    @Override // io.flutter.plugin.common.d
    public final void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
        Ae.d dVar = this.f14501a;
        if (((C3.c) dVar.f804b) == null) {
            return;
        }
        String str = methodCall.f47337a;
        str.getClass();
        if (!str.equals("Localization.getStringResource")) {
            ((io.flutter.plugin.common.a) result).notImplemented();
            return;
        }
        JSONObject jSONObject = (JSONObject) methodCall.f47338b;
        try {
            ((io.flutter.plugin.common.a) result).success(((C3.c) dVar.f804b).l(jSONObject.getString("key"), jSONObject.has("locale") ? jSONObject.getString("locale") : null));
        } catch (JSONException e10) {
            ((io.flutter.plugin.common.a) result).error(UiComponentContainer.RESULT_ERROR, e10.getMessage(), null);
        }
    }
}
