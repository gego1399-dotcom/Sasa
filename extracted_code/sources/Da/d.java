package Da;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final String f3467a;

    /* renamed from: b, reason: collision with root package name */
    public final String f3468b;

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f3469c;

    /* renamed from: d, reason: collision with root package name */
    public final String f3470d;

    public d(JSONObject jSONObject) {
        int length;
        String string = jSONObject.getString("name");
        Intrinsics.c(string, "component.getString(PARAMETER_NAME_KEY)");
        this.f3467a = string;
        String optString = jSONObject.optString(AppMeasurementSdk.ConditionalUserProperty.VALUE);
        Intrinsics.c(optString, "component.optString(PARAMETER_VALUE_KEY)");
        this.f3468b = optString;
        String optString2 = jSONObject.optString("path_type", "absolute");
        Intrinsics.c(optString2, "component.optString(Constants.EVENT_MAPPING_PATH_TYPE_KEY, Constants.PATH_TYPE_ABSOLUTE)");
        this.f3470d = optString2;
        ArrayList arrayList = new ArrayList();
        JSONArray optJSONArray = jSONObject.optJSONArray("path");
        if (optJSONArray != null && (length = optJSONArray.length()) > 0) {
            int i10 = 0;
            while (true) {
                int i11 = i10 + 1;
                JSONObject jSONObject2 = optJSONArray.getJSONObject(i10);
                Intrinsics.c(jSONObject2, "jsonPathArray.getJSONObject(i)");
                arrayList.add(new f(jSONObject2));
                if (i11 >= length) {
                    break;
                } else {
                    i10 = i11;
                }
            }
        }
        this.f3469c = arrayList;
    }
}
