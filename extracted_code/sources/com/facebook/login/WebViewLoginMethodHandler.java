package com.facebook.login;

import Na.C0615k;
import Na.Y;
import P4.y;
import Rd.A0;
import Va.i;
import Va.r;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.fragment.app.N;
import com.facebook.login.LoginClient;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import ya.EnumC5330d;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0017\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/facebook/login/WebViewLoginMethodHandler;", "Lcom/facebook/login/WebLoginMethodHandler;", "facebook-common_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
/* loaded from: classes3.dex */
public class WebViewLoginMethodHandler extends WebLoginMethodHandler {
    public static final Parcelable.Creator<WebViewLoginMethodHandler> CREATOR = new Va.b(6);

    /* renamed from: d, reason: collision with root package name */
    public Y f26850d;

    /* renamed from: e, reason: collision with root package name */
    public String f26851e;

    /* renamed from: f, reason: collision with root package name */
    public final String f26852f;

    /* renamed from: g, reason: collision with root package name */
    public final EnumC5330d f26853g;

    public WebViewLoginMethodHandler(Parcel parcel) {
        super(parcel);
        this.f26852f = "web_view";
        this.f26853g = EnumC5330d.WEB_VIEW;
        this.f26851e = parcel.readString();
    }

    @Override // com.facebook.login.LoginMethodHandler
    public final void b() {
        Y y6 = this.f26850d;
        if (y6 != null) {
            if (y6 != null) {
                y6.cancel();
            }
            this.f26850d = null;
        }
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // com.facebook.login.LoginMethodHandler
    /* renamed from: e, reason: from getter */
    public final String getF26806d() {
        return this.f26852f;
    }

    @Override // com.facebook.login.LoginMethodHandler
    public final int k(LoginClient.Request request) {
        Intrinsics.d(request, "request");
        Bundle l10 = l(request);
        io.sentry.internal.debugmeta.b bVar = new io.sentry.internal.debugmeta.b(29, this, request);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("init", System.currentTimeMillis());
        } catch (JSONException unused) {
        }
        String jSONObject2 = jSONObject.toString();
        Intrinsics.c(jSONObject2, "e2e.toString()");
        this.f26851e = jSONObject2;
        a("e2e", jSONObject2);
        N e10 = d().e();
        if (e10 == null) {
            return 0;
        }
        boolean i02 = y.i0(e10);
        String applicationId = request.f26825d;
        Intrinsics.d(applicationId, "applicationId");
        A0.J(applicationId, "applicationId");
        String str = this.f26851e;
        if (str == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
        }
        String str2 = i02 ? "fbconnect://chrome_os_success" : "fbconnect://success";
        String authType = request.f26829h;
        Intrinsics.d(authType, "authType");
        i loginBehavior = request.f26822a;
        Intrinsics.d(loginBehavior, "loginBehavior");
        r targetApp = request.f26833l;
        Intrinsics.d(targetApp, "targetApp");
        boolean z5 = request.m;
        boolean z6 = request.n;
        l10.putString("redirect_uri", str2);
        l10.putString("client_id", applicationId);
        l10.putString("e2e", str);
        l10.putString("response_type", targetApp == r.INSTAGRAM ? "token,signed_request,graph_domain,granted_scopes" : "token,signed_request,graph_domain");
        l10.putString("return_scopes", "true");
        l10.putString("auth_type", authType);
        l10.putString("login_behavior", loginBehavior.name());
        if (z5) {
            l10.putString("fx_app", targetApp.f16987a);
        }
        if (z6) {
            l10.putString("skip_dedupe", "true");
        }
        int i10 = Y.m;
        Y.b(e10);
        this.f26850d = new Y(e10, "oauth", l10, targetApp, bVar);
        C0615k c0615k = new C0615k();
        c0615k.setRetainInstance(true);
        c0615k.f10668D = this.f26850d;
        c0615k.show(e10.getSupportFragmentManager(), "FacebookDialogFragment");
        return 1;
    }

    @Override // com.facebook.login.WebLoginMethodHandler
    /* renamed from: m, reason: from getter */
    public final EnumC5330d getF26785h() {
        return this.f26853g;
    }

    @Override // com.facebook.login.LoginMethodHandler, android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i10) {
        Intrinsics.d(dest, "dest");
        super.writeToParcel(dest, i10);
        dest.writeString(this.f26851e);
    }

    public WebViewLoginMethodHandler(LoginClient loginClient) {
        this.f26847b = loginClient;
        this.f26852f = "web_view";
        this.f26853g = EnumC5330d.WEB_VIEW;
    }
}
