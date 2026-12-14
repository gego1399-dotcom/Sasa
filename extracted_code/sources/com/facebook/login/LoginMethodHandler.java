package com.facebook.login;

import android.content.Intent;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import com.facebook.FacebookRequestError;
import com.facebook.login.LoginClient;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.y;
import kotlin.jvm.internal.Intrinsics;
import nc.C4415t;
import org.json.JSONException;
import org.json.JSONObject;
import ya.E;
import ya.i;
import ya.o;
import ya.q;
import ya.v;
import ya.z;
import za.j;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/facebook/login/LoginMethodHandler;", "Landroid/os/Parcelable;", "com/google/android/gms/internal/auth/y", "facebook-common_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
/* loaded from: classes3.dex */
public abstract class LoginMethodHandler implements Parcelable {

    /* renamed from: a, reason: collision with root package name */
    public HashMap f26846a;

    /* renamed from: b, reason: collision with root package name */
    public LoginClient f26847b;

    public LoginMethodHandler(Parcel parcel) {
        HashMap hashMap;
        int readInt = parcel.readInt();
        if (readInt < 0) {
            hashMap = null;
        } else {
            hashMap = new HashMap();
            if (readInt > 0) {
                int i10 = 0;
                do {
                    i10++;
                    hashMap.put(parcel.readString(), parcel.readString());
                } while (i10 < readInt);
            }
        }
        this.f26846a = hashMap != null ? y.A(hashMap) : null;
    }

    public final void a(String str, String str2) {
        if (this.f26846a == null) {
            this.f26846a = new HashMap();
        }
        HashMap hashMap = this.f26846a;
        if (hashMap == null) {
            return;
        }
    }

    public void b() {
    }

    public final String c(String authId) {
        Intrinsics.d(authId, "authId");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("0_auth_logger_id", authId);
            jSONObject.put("3_method", getF26804c());
            j(jSONObject);
        } catch (JSONException e10) {
            Log.w("LoginMethodHandler", Intrinsics.j(e10.getMessage(), "Error creating client state json: "));
        }
        String jSONObject2 = jSONObject.toString();
        Intrinsics.c(jSONObject2, "param.toString()");
        return jSONObject2;
    }

    public final LoginClient d() {
        LoginClient loginClient = this.f26847b;
        if (loginClient != null) {
            return loginClient;
        }
        Intrinsics.k("loginClient");
        throw null;
    }

    /* renamed from: e */
    public abstract String getF26804c();

    public String f() {
        return "fb" + o.b() + "://authorize/";
    }

    public final void g(String str) {
        LoginClient.Request request = d().f26816g;
        String str2 = request == null ? null : request.f26825d;
        if (str2 == null) {
            str2 = o.b();
        }
        j jVar = new j(d().e(), str2);
        Bundle bundle = new Bundle();
        bundle.putString("fb_web_login_e2e", str);
        bundle.putLong("fb_web_login_switchback_time", System.currentTimeMillis());
        bundle.putString(HiAnalyticsConstant.BI_KEY_APP_ID, str2);
        HashSet hashSet = o.f58431a;
        if (E.a()) {
            jVar.a("fb_dialogs_web_login_dialog_complete", null, bundle, true, Ha.d.b());
        }
    }

    public boolean h(int i10, int i11, Intent intent) {
        return false;
    }

    public final void i(LoginClient.Request request, Bundle bundle) {
        v k10;
        String string = bundle.getString("code");
        if (P4.y.l0(string)) {
            throw new i("No code param found from the request");
        }
        if (string == null) {
            k10 = null;
        } else {
            String redirectUri = f();
            String str = request.f26835p;
            if (str == null) {
                str = "";
            }
            Intrinsics.d(redirectUri, "redirectUri");
            Bundle bundle2 = new Bundle();
            bundle2.putString("code", string);
            bundle2.putString("client_id", o.b());
            bundle2.putString("redirect_uri", redirectUri);
            bundle2.putString("code_verifier", str);
            String str2 = v.f58450j;
            k10 = C4415t.k(null, "oauth/access_token", null);
            k10.f58460h = z.f58474a;
            k10.f58456d = bundle2;
        }
        if (k10 == null) {
            throw new i("Failed to create code exchange request");
        }
        ya.y c2 = k10.c();
        FacebookRequestError facebookRequestError = c2.f58472c;
        if (facebookRequestError != null) {
            throw new q(facebookRequestError, facebookRequestError.a());
        }
        try {
            JSONObject jSONObject = c2.f58471b;
            String string2 = jSONObject != null ? jSONObject.getString("access_token") : null;
            if (jSONObject == null || P4.y.l0(string2)) {
                throw new i("No access token found from result");
            }
            bundle.putString("access_token", string2);
            if (jSONObject.has("id_token")) {
                bundle.putString("id_token", jSONObject.getString("id_token"));
            }
        } catch (JSONException e10) {
            throw new i(Intrinsics.j(e10.getMessage(), "Fail to process code exchange response: "));
        }
    }

    public void j(JSONObject jSONObject) {
    }

    public abstract int k(LoginClient.Request request);

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i10) {
        Intrinsics.d(dest, "dest");
        HashMap hashMap = this.f26846a;
        if (hashMap == null) {
            dest.writeInt(-1);
            return;
        }
        dest.writeInt(hashMap.size());
        for (Map.Entry entry : hashMap.entrySet()) {
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            dest.writeString(str);
            dest.writeString(str2);
        }
    }
}
