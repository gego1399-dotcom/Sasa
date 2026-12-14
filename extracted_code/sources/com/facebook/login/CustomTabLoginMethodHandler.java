package com.facebook.login;

import Na.AbstractC0613i;
import P4.y;
import Va.r;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.fragment.app.N;
import com.facebook.CustomTabMainActivity;
import com.facebook.login.LoginClient;
import com.google.android.gms.common.Scopes;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import io.sentry.SentryBaseEvent;
import java.math.BigInteger;
import java.util.HashSet;
import java.util.Random;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import v.k;
import ya.EnumC5330d;
import ya.o;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/facebook/login/CustomTabLoginMethodHandler;", "Lcom/facebook/login/WebLoginMethodHandler;", "facebook-common_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
/* loaded from: classes3.dex */
public final class CustomTabLoginMethodHandler extends WebLoginMethodHandler {
    public static final Parcelable.Creator<CustomTabLoginMethodHandler> CREATOR = new Va.b(0);

    /* renamed from: i, reason: collision with root package name */
    public static boolean f26780i;

    /* renamed from: d, reason: collision with root package name */
    public String f26781d;

    /* renamed from: e, reason: collision with root package name */
    public final String f26782e;

    /* renamed from: f, reason: collision with root package name */
    public final String f26783f;

    /* renamed from: g, reason: collision with root package name */
    public final String f26784g;

    /* renamed from: h, reason: collision with root package name */
    public final EnumC5330d f26785h;

    public CustomTabLoginMethodHandler(Parcel parcel) {
        super(parcel);
        this.f26784g = "custom_tab";
        this.f26785h = EnumC5330d.CHROME_CUSTOM_TAB;
        this.f26782e = parcel.readString();
        this.f26783f = AbstractC0613i.d(super.getF26783f());
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // com.facebook.login.LoginMethodHandler
    /* renamed from: e, reason: from getter */
    public final String getF26806d() {
        return this.f26784g;
    }

    @Override // com.facebook.login.LoginMethodHandler
    /* renamed from: f, reason: from getter */
    public final String getF26783f() {
        return this.f26783f;
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00fe  */
    @Override // com.facebook.login.LoginMethodHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean h(int r7, int r8, android.content.Intent r9) {
        /*
            Method dump skipped, instructions count: 277
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.login.CustomTabLoginMethodHandler.h(int, int, android.content.Intent):boolean");
    }

    @Override // com.facebook.login.LoginMethodHandler
    public final void j(JSONObject jSONObject) {
        jSONObject.put("7_challenge", this.f26782e);
    }

    @Override // com.facebook.login.LoginMethodHandler
    public final int k(LoginClient.Request request) {
        k kVar;
        Uri b7;
        k kVar2;
        Intrinsics.d(request, "request");
        r rVar = request.f26833l;
        LoginClient d7 = d();
        String str = this.f26783f;
        if (str.length() == 0) {
            return 0;
        }
        Bundle l10 = l(request);
        String str2 = request.f26825d;
        l10.putString("redirect_uri", str);
        r rVar2 = r.INSTAGRAM;
        if (rVar == rVar2) {
            l10.putString(HiAnalyticsConstant.BI_KEY_APP_ID, str2);
        } else {
            l10.putString("client_id", str2);
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("init", System.currentTimeMillis());
        } catch (JSONException unused) {
        }
        String jSONObject2 = jSONObject.toString();
        Intrinsics.c(jSONObject2, "e2e.toString()");
        l10.putString("e2e", jSONObject2);
        if (rVar == rVar2) {
            l10.putString("response_type", "token,signed_request,graph_domain,granted_scopes");
        } else {
            if (request.f26823b.contains(Scopes.OPEN_ID)) {
                l10.putString("nonce", request.f26834o);
            }
            l10.putString("response_type", "id_token,token,signed_request,graph_domain");
        }
        l10.putString("code_challenge", request.f26836q);
        Va.a aVar = request.f26837r;
        l10.putString("code_challenge_method", aVar == null ? null : aVar.name());
        l10.putString("return_scopes", "true");
        l10.putString("auth_type", request.f26829h);
        l10.putString("login_behavior", request.f26822a.name());
        HashSet hashSet = o.f58431a;
        l10.putString(SentryBaseEvent.JsonKeys.SDK, Intrinsics.j("16.2.0", "android-"));
        l10.putString("sso", "chrome_custom_tab");
        l10.putString("cct_prefetching", o.f58441k ? "1" : "0");
        if (request.m) {
            l10.putString("fx_app", rVar.f16987a);
        }
        if (request.n) {
            l10.putString("skip_dedupe", "true");
        }
        String str3 = request.f26831j;
        if (str3 != null) {
            l10.putString("messenger_page_id", str3);
            l10.putString("reset_messenger_state", request.f26832k ? "1" : "0");
        }
        if (f26780i) {
            l10.putString("cct_over_app_switch", "1");
        }
        if (o.f58441k) {
            if (rVar == rVar2) {
                k kVar3 = Va.c.f16925a;
                if (Intrinsics.areEqual("oauth", "oauth")) {
                    b7 = y.b(A2.k.y(), "oauth/authorize", l10);
                } else {
                    b7 = y.b(A2.k.y(), o.d() + "/dialog/oauth", l10);
                }
                ReentrantLock reentrantLock = Va.c.f16927c;
                reentrantLock.lock();
                if (Va.c.f16926b == null && (kVar2 = Va.c.f16925a) != null) {
                    Va.c.f16926b = kVar2.f(null);
                }
                reentrantLock.unlock();
                reentrantLock.lock();
                v.o oVar = Va.c.f16926b;
                if (oVar != null) {
                    oVar.c(b7, null, null);
                }
                reentrantLock.unlock();
            } else {
                k kVar4 = Va.c.f16925a;
                Uri b8 = y.b(A2.k.w(), o.d() + "/dialog/oauth", l10);
                ReentrantLock reentrantLock2 = Va.c.f16927c;
                reentrantLock2.lock();
                if (Va.c.f16926b == null && (kVar = Va.c.f16925a) != null) {
                    Va.c.f16926b = kVar.f(null);
                }
                reentrantLock2.unlock();
                reentrantLock2.lock();
                v.o oVar2 = Va.c.f16926b;
                if (oVar2 != null) {
                    oVar2.c(b8, null, null);
                }
                reentrantLock2.unlock();
            }
        }
        N e10 = d7.e();
        if (e10 == null) {
            return 0;
        }
        Intent intent = new Intent(e10, (Class<?>) CustomTabMainActivity.class);
        intent.putExtra(CustomTabMainActivity.f26752c, "oauth");
        intent.putExtra(CustomTabMainActivity.f26753d, l10);
        String str4 = CustomTabMainActivity.f26754e;
        String str5 = this.f26781d;
        if (str5 == null) {
            str5 = AbstractC0613i.c();
            this.f26781d = str5;
        }
        intent.putExtra(str4, str5);
        intent.putExtra(CustomTabMainActivity.f26756g, rVar.f16987a);
        Va.k kVar5 = d7.f26812c;
        if (kVar5 != null) {
            kVar5.startActivityForResult(intent, 1);
        }
        return 1;
    }

    @Override // com.facebook.login.WebLoginMethodHandler
    /* renamed from: m, reason: from getter */
    public final EnumC5330d getF26785h() {
        return this.f26785h;
    }

    @Override // com.facebook.login.LoginMethodHandler, android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i10) {
        Intrinsics.d(dest, "dest");
        super.writeToParcel(dest, i10);
        dest.writeString(this.f26782e);
    }

    public CustomTabLoginMethodHandler(LoginClient loginClient) {
        this.f26847b = loginClient;
        this.f26784g = "custom_tab";
        this.f26785h = EnumC5330d.CHROME_CUSTOM_TAB;
        String bigInteger = new BigInteger(100, new Random()).toString(32);
        Intrinsics.c(bigInteger, "BigInteger(length * 5, r).toString(32)");
        this.f26782e = bigInteger;
        f26780i = false;
        this.f26783f = AbstractC0613i.d(super.getF26783f());
    }
}
