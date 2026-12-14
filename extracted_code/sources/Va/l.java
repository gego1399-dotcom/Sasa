package Va;

import Na.EnumC0611g;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.text.TextUtils;
import com.facebook.login.LoginClient;
import com.oppwa.mobile.connect.checkout.uicomponent.UiComponentContainer;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import nc.J0;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class l {

    /* renamed from: d, reason: collision with root package name */
    public static final ScheduledExecutorService f16965d = Executors.newSingleThreadScheduledExecutor();

    /* renamed from: a, reason: collision with root package name */
    public final String f16966a;

    /* renamed from: b, reason: collision with root package name */
    public final J0 f16967b;

    /* renamed from: c, reason: collision with root package name */
    public final String f16968c;

    public l(Context context, String applicationId) {
        PackageInfo packageInfo;
        Intrinsics.d(applicationId, "applicationId");
        this.f16966a = applicationId;
        this.f16967b = new J0(context, applicationId);
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null || (packageInfo = packageManager.getPackageInfo("com.facebook.katana", 0)) == null) {
                return;
            }
            this.f16968c = packageInfo.versionName;
        } catch (PackageManager.NameNotFoundException unused) {
        }
    }

    public final void a(String str, HashMap hashMap, com.facebook.login.e eVar, Map map, Exception exc, String str2) {
        Bundle b7 = o.b(str);
        if (eVar != null) {
            b7.putString("2_result", eVar.f26864a);
        }
        if ((exc == null ? null : exc.getMessage()) != null) {
            b7.putString("5_error_message", exc.getMessage());
        }
        JSONObject jSONObject = hashMap.isEmpty() ? null : new JSONObject(hashMap);
        if (map != null) {
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
            try {
                for (Map.Entry entry : map.entrySet()) {
                    String str3 = (String) entry.getKey();
                    String str4 = (String) entry.getValue();
                    if (str3 != null) {
                        jSONObject.put(str3, str4);
                    }
                }
            } catch (JSONException unused) {
            }
        }
        if (jSONObject != null) {
            b7.putString("6_extras", jSONObject.toString());
        }
        this.f16967b.n(b7, str2);
        if (eVar == com.facebook.login.e.SUCCESS) {
            f16965d.schedule(new T2.p(4, this, o.b(str)), 5L, TimeUnit.SECONDS);
        }
    }

    public final void b(LoginClient.Request request, String str) {
        Bundle b7 = o.b(request.f26826e);
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("login_behavior", request.f26822a.toString());
            jSONObject.put("request_code", EnumC0611g.Login.a());
            jSONObject.put("permissions", TextUtils.join(",", request.f26823b));
            jSONObject.put("default_audience", request.f26824c.toString());
            jSONObject.put("isReauthorize", request.f26827f);
            String str2 = this.f16968c;
            if (str2 != null) {
                jSONObject.put("facebookVersion", str2);
            }
            r rVar = request.f26833l;
            if (rVar != null) {
                jSONObject.put("target_app", rVar.f16987a);
            }
            b7.putString("6_extras", jSONObject.toString());
        } catch (JSONException unused) {
        }
        this.f16967b.n(b7, str);
    }

    public final void c(String str, String str2) {
        Bundle b7 = o.b("");
        b7.putString("2_result", UiComponentContainer.RESULT_ERROR);
        b7.putString("5_error_message", "Unexpected call to logCompleteLogin with null pendingAuthorizationRequest.");
        b7.putString("3_method", str2);
        this.f16967b.n(b7, str);
    }
}
