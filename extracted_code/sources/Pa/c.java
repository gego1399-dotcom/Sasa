package Pa;

import A2.k;
import android.os.Build;
import com.huawei.hms.flutter.map.constants.Param;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public String f12429a;

    /* renamed from: b, reason: collision with root package name */
    public a f12430b;

    /* renamed from: c, reason: collision with root package name */
    public JSONArray f12431c;

    /* renamed from: d, reason: collision with root package name */
    public String f12432d;

    /* renamed from: e, reason: collision with root package name */
    public String f12433e;

    /* renamed from: f, reason: collision with root package name */
    public String f12434f;

    /* renamed from: g, reason: collision with root package name */
    public Long f12435g;

    public final void a() {
        k.m(this.f12429a);
    }

    public final int b(c data) {
        Intrinsics.d(data, "data");
        Long l10 = this.f12435g;
        if (l10 == null) {
            return -1;
        }
        long longValue = l10.longValue();
        Long l11 = data.f12435g;
        if (l11 == null) {
            return 1;
        }
        return Intrinsics.f(l11.longValue(), longValue);
    }

    public final boolean c() {
        String str = this.f12434f;
        Long l10 = this.f12435g;
        a aVar = this.f12430b;
        int i10 = aVar == null ? -1 : b.f12428a[aVar.ordinal()];
        return i10 != 1 ? i10 != 2 ? ((i10 != 3 && i10 != 4 && i10 != 5) || str == null || l10 == null) ? false : true : (str == null || this.f12433e == null || l10 == null) ? false : true : (this.f12431c == null || l10 == null) ? false : true;
    }

    public final void d() {
        if (c()) {
            k.e0(this.f12429a, toString());
        }
    }

    public final String toString() {
        Long l10 = this.f12435g;
        a aVar = this.f12430b;
        int i10 = aVar == null ? -1 : b.f12428a[aVar.ordinal()];
        JSONObject jSONObject = null;
        try {
            if (i10 == 1) {
                JSONObject jSONObject2 = new JSONObject();
                JSONArray jSONArray = this.f12431c;
                if (jSONArray != null) {
                    jSONObject2.put("feature_names", jSONArray);
                }
                if (l10 != null) {
                    jSONObject2.put("timestamp", l10);
                }
                jSONObject = jSONObject2;
            } else if (i10 == 2 || i10 == 3 || i10 == 4 || i10 == 5) {
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("device_os_version", Build.VERSION.RELEASE);
                jSONObject3.put("device_model", Build.MODEL);
                String str = this.f12432d;
                if (str != null) {
                    jSONObject3.put("app_version", str);
                }
                if (l10 != null) {
                    jSONObject3.put("timestamp", l10);
                }
                String str2 = this.f12433e;
                if (str2 != null) {
                    jSONObject3.put(Param.REASON, str2);
                }
                String str3 = this.f12434f;
                if (str3 != null) {
                    jSONObject3.put("callstack", str3);
                }
                if (aVar != null) {
                    jSONObject3.put("type", aVar);
                }
                jSONObject = jSONObject3;
            }
        } catch (JSONException unused) {
        }
        if (jSONObject == null) {
            String jSONObject4 = new JSONObject().toString();
            Intrinsics.c(jSONObject4, "JSONObject().toString()");
            return jSONObject4;
        }
        String jSONObject5 = jSONObject.toString();
        Intrinsics.c(jSONObject5, "params.toString()");
        return jSONObject5;
    }
}
