package Rh;

import R1.H0;
import R1.O;
import R1.W;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import android.view.autofill.AutofillManager;
import android.view.inputmethod.InputMethodManager;
import com.google.android.gms.internal.measurement.C2132b7;
import com.huawei.hms.flutter.map.constants.Param;
import com.oppwa.mobile.connect.checkout.uicomponent.UiComponentContainer;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import java.util.WeakHashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class F implements io.flutter.plugin.common.d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ J f14469a;

    public F(J j10) {
        this.f14469a = j10;
    }

    @Override // io.flutter.plugin.common.d
    public final void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
        Object obj;
        int i10;
        Bundle bundle;
        J j10 = this.f14469a;
        if (((io.flutter.plugin.editing.j) j10.f14493c) == null) {
            return;
        }
        String str = methodCall.f47337a;
        obj = methodCall.f47338b;
        str.getClass();
        switch (str) {
            case "TextInput.setPlatformViewClient":
                try {
                    JSONObject jSONObject = (JSONObject) obj;
                    int i11 = jSONObject.getInt("platformViewId");
                    boolean optBoolean = jSONObject.optBoolean("usesVirtualDisplay", false);
                    io.flutter.plugin.editing.k kVar = ((io.flutter.plugin.editing.j) j10.f14493c).f47389a;
                    View view = kVar.f47390a;
                    if (optBoolean) {
                        view.requestFocus();
                        kVar.f47394e = new C2132b7(3, i11);
                        kVar.f47391b.restartInput(view);
                        kVar.f47398i = false;
                    } else {
                        kVar.f47394e = new C2132b7(4, i11);
                        kVar.f47399j = null;
                    }
                    ((io.flutter.plugin.common.a) result).success(null);
                    break;
                } catch (JSONException e10) {
                    ((io.flutter.plugin.common.a) result).error(UiComponentContainer.RESULT_ERROR, e10.getMessage(), null);
                    return;
                }
            case "TextInput.setEditingState":
                try {
                    ((io.flutter.plugin.editing.j) j10.f14493c).c(I.a((JSONObject) obj));
                    ((io.flutter.plugin.common.a) result).success(null);
                    break;
                } catch (JSONException e11) {
                    ((io.flutter.plugin.common.a) result).error(UiComponentContainer.RESULT_ERROR, e11.getMessage(), null);
                    return;
                }
            case "TextInput.setClient":
                try {
                    JSONArray jSONArray = (JSONArray) obj;
                    ((io.flutter.plugin.editing.j) j10.f14493c).a(jSONArray.getInt(0), G.a(jSONArray.getJSONObject(1)));
                    ((io.flutter.plugin.common.a) result).success(null);
                    break;
                } catch (NoSuchFieldException | JSONException e12) {
                    ((io.flutter.plugin.common.a) result).error(UiComponentContainer.RESULT_ERROR, e12.getMessage(), null);
                    return;
                }
            case "TextInput.hide":
                io.flutter.plugin.editing.k kVar2 = ((io.flutter.plugin.editing.j) j10.f14493c).f47389a;
                if (kVar2.f47394e.f30155a == 4) {
                    kVar2.d();
                } else {
                    View view2 = kVar2.f47390a;
                    kVar2.d();
                    kVar2.f47391b.hideSoftInputFromWindow(view2.getApplicationWindowToken(), 0);
                }
                ((io.flutter.plugin.common.a) result).success(null);
                break;
            case "TextInput.show":
                io.flutter.plugin.editing.k kVar3 = ((io.flutter.plugin.editing.j) j10.f14493c).f47389a;
                InputMethodManager inputMethodManager = kVar3.f47391b;
                View view3 = kVar3.f47390a;
                G g8 = kVar3.f47395f;
                if (g8 == null || g8.f14476g.f14482a != 11) {
                    view3.requestFocus();
                    inputMethodManager.showSoftInput(view3, 0);
                } else {
                    kVar3.d();
                    inputMethodManager.hideSoftInputFromWindow(view3.getApplicationWindowToken(), 0);
                }
                ((io.flutter.plugin.common.a) result).success(null);
                break;
            case "TextInput.sendAppPrivateCommand":
                try {
                    JSONObject jSONObject2 = (JSONObject) obj;
                    String string = jSONObject2.getString("action");
                    String string2 = jSONObject2.getString("data");
                    if (string2 == null || string2.isEmpty()) {
                        bundle = null;
                    } else {
                        bundle = new Bundle();
                        bundle.putString("data", string2);
                    }
                    io.flutter.plugin.editing.k kVar4 = ((io.flutter.plugin.editing.j) j10.f14493c).f47389a;
                    kVar4.f47391b.sendAppPrivateCommand(kVar4.f47390a, string, bundle);
                    ((io.flutter.plugin.common.a) result).success(null);
                    break;
                } catch (JSONException e13) {
                    ((io.flutter.plugin.common.a) result).error(UiComponentContainer.RESULT_ERROR, e13.getMessage(), null);
                    return;
                }
                break;
            case "TextInput.setEditableSizeAndTransform":
                try {
                    JSONObject jSONObject3 = (JSONObject) obj;
                    double d7 = jSONObject3.getDouble(Param.WIDTH);
                    double d8 = jSONObject3.getDouble(Param.HEIGHT);
                    JSONArray jSONArray2 = jSONObject3.getJSONArray("transform");
                    double[] dArr = new double[16];
                    for (i10 = 0; i10 < 16; i10++) {
                        dArr[i10] = jSONArray2.getDouble(i10);
                    }
                    ((io.flutter.plugin.editing.j) j10.f14493c).b(d7, d8, dArr);
                    ((io.flutter.plugin.common.a) result).success(null);
                    break;
                } catch (JSONException e14) {
                    ((io.flutter.plugin.common.a) result).error(UiComponentContainer.RESULT_ERROR, e14.getMessage(), null);
                    return;
                }
            case "TextInput.finishAutofillContext":
                io.flutter.plugin.editing.j jVar = (io.flutter.plugin.editing.j) j10.f14493c;
                boolean booleanValue = ((Boolean) obj).booleanValue();
                AutofillManager autofillManager = jVar.f47389a.f47392c;
                if (autofillManager != null) {
                    if (booleanValue) {
                        autofillManager.commit();
                    } else {
                        autofillManager.cancel();
                    }
                }
                ((io.flutter.plugin.common.a) result).success(null);
                break;
            case "TextInput.clearClient":
                io.flutter.plugin.editing.k kVar5 = ((io.flutter.plugin.editing.j) j10.f14493c).f47389a;
                View view4 = kVar5.f47390a;
                if (kVar5.f47394e.f30155a != 3) {
                    kVar5.f47397h.e(kVar5);
                    kVar5.d();
                    kVar5.f47395f = null;
                    kVar5.f47396g = null;
                    kVar5.f47394e = new C2132b7(1, 0);
                    kVar5.m = null;
                    WeakHashMap weakHashMap = W.f13115a;
                    H0 a2 = O.a(view4);
                    if (a2 != null && !a2.f13098a.u(8)) {
                        kVar5.f47391b.restartInput(view4);
                    }
                }
                ((io.flutter.plugin.common.a) result).success(null);
                break;
            case "TextInput.requestAutofill":
                io.flutter.plugin.editing.k kVar6 = ((io.flutter.plugin.editing.j) j10.f14493c).f47389a;
                View view5 = kVar6.f47390a;
                AutofillManager autofillManager2 = kVar6.f47392c;
                if (autofillManager2 != null && kVar6.f47396g != null) {
                    String str2 = (String) kVar6.f47395f.f14479j.f1080e;
                    int[] iArr = new int[2];
                    view5.getLocationOnScreen(iArr);
                    Rect rect = new Rect(kVar6.m);
                    rect.offset(iArr[0], iArr[1]);
                    autofillManager2.notifyViewEntered(view5, str2.hashCode(), rect);
                }
                ((io.flutter.plugin.common.a) result).success(null);
                break;
            default:
                ((io.flutter.plugin.common.a) result).notImplemented();
                break;
        }
    }
}
