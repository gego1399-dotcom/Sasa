package Ba;

import Na.D;
import Rj.J;
import android.content.SharedPreferences;
import com.facebook.FacebookRequestError;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import kotlin.collections.CollectionsKt;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import ya.A;
import ya.s;
import ya.y;

/* loaded from: classes3.dex */
public final /* synthetic */ class c implements s {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1832a;

    public /* synthetic */ c(int i10) {
        this.f1832a = i10;
    }

    @Override // ya.s
    public final void a(y yVar) {
        int i10 = this.f1832a;
        A a2 = A.f58366c;
        switch (i10) {
            case 0:
                FacebookRequestError facebookRequestError = yVar.f58472c;
                boolean z5 = false;
                Object obj = null;
                r6 = null;
                r6 = null;
                r6 = null;
                r6 = null;
                r6 = null;
                r6 = null;
                LinkedHashMap linkedHashMap = null;
                if (facebookRequestError != null) {
                    io.sentry.util.g gVar = D.f10601c;
                    io.sentry.util.g.m(a2, "Rj.J", " \n\nGraph Response Error: \n================\nResponse Error: %s\nResponse Error Exception: %s\n\n ", facebookRequestError.toString(), String.valueOf(facebookRequestError.f26770i));
                    SharedPreferences sharedPreferences = ya.o.a().getSharedPreferences("com.facebook.sdk.CloudBridgeSavedCredentials", 0);
                    if (sharedPreferences != null) {
                        String string = sharedPreferences.getString("dataset_id", null);
                        String string2 = sharedPreferences.getString("endpoint", null);
                        String string3 = sharedPreferences.getString("access_key", null);
                        if (string != null && !StringsKt.G1(string) && string2 != null && !StringsKt.G1(string2) && string3 != null && !StringsKt.G1(string3)) {
                            linkedHashMap = new LinkedHashMap();
                            linkedHashMap.put("endpoint", string2);
                            linkedHashMap.put("dataset_id", string);
                            linkedHashMap.put("access_key", string3);
                            io.sentry.util.g.m(a2, "Rj.J".toString(), " \n\nLoading Cloudbridge settings from saved Prefs: \n================\n DATASETID: %s\n URL: %s \n ACCESSKEY: %s \n\n ", string, string2, string3);
                        }
                    }
                    if (linkedHashMap != null) {
                        URL url = new URL(String.valueOf(linkedHashMap.get("endpoint")));
                        HashSet hashSet = k.f1851a;
                        k.a(String.valueOf(linkedHashMap.get("dataset_id")), url.getProtocol() + "://" + ((Object) url.getHost()), String.valueOf(linkedHashMap.get("access_key")));
                        J.f14574a = true;
                        return;
                    }
                    return;
                }
                io.sentry.util.g gVar2 = D.f10601c;
                io.sentry.util.g.m(a2, "Rj.J", " \n\nGraph Response Received: \n================\n%s\n\n ", yVar);
                JSONObject jSONObject = yVar.f58471b;
                if (jSONObject != null) {
                    try {
                        obj = jSONObject.get("data");
                    } catch (NullPointerException e10) {
                        io.sentry.util.g gVar3 = D.f10601c;
                        io.sentry.util.g.m(a2, "Rj.J", "CloudBridge Settings API response is not a valid json: \n%s ", kotlin.jvm.internal.k.X(e10));
                        return;
                    } catch (JSONException e11) {
                        io.sentry.util.g gVar4 = D.f10601c;
                        io.sentry.util.g.m(a2, "Rj.J", "CloudBridge Settings API response is not a valid json: \n%s ", kotlin.jvm.internal.k.X(e11));
                        return;
                    }
                }
                if (obj == null) {
                    throw new NullPointerException("null cannot be cast to non-null type org.json.JSONArray");
                }
                HashMap G5 = P4.y.G(new JSONObject((String) CollectionsKt.L(P4.y.F((JSONArray) obj))));
                String str = (String) G5.get("endpoint");
                String str2 = (String) G5.get("dataset_id");
                String str3 = (String) G5.get("access_key");
                if (str == null || str2 == null || str3 == null) {
                    io.sentry.util.g.n(a2, "Rj.J", "CloudBridge Settings API response doesn't have valid data");
                    return;
                }
                try {
                    k.a(str2, str, str3);
                    J.O(G5);
                    if (G5.get("is_enabled") != null) {
                        Object obj2 = G5.get("is_enabled");
                        if (obj2 == null) {
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                        }
                        z5 = ((Boolean) obj2).booleanValue();
                    }
                    J.f14574a = z5;
                    return;
                } catch (MalformedURLException e12) {
                    io.sentry.util.g gVar5 = D.f10601c;
                    io.sentry.util.g.m(a2, "Rj.J", "CloudBridge Settings API response doesn't have valid url\n %s ", kotlin.jvm.internal.k.X(e12));
                    return;
                }
            default:
                io.sentry.util.g gVar6 = D.f10601c;
                io.sentry.util.g.n(a2, Ca.k.f2679e, "App index sent to FB!");
                return;
        }
    }
}
