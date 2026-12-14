package com.facebook.login;

import P4.y;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.webkit.CookieSyncManager;
import com.facebook.AccessToken;
import com.facebook.FacebookRequestError;
import com.facebook.login.LoginClient;
import com.google.android.gms.internal.auth.AbstractC2093y;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ya.EnumC5330d;
import ya.i;
import ya.k;
import ya.o;
import ya.q;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b'\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/facebook/login/WebLoginMethodHandler;", "Lcom/facebook/login/LoginMethodHandler;", "facebook-common_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
/* loaded from: classes3.dex */
public abstract class WebLoginMethodHandler extends LoginMethodHandler {

    /* renamed from: c, reason: collision with root package name */
    public String f26849c;

    /* JADX WARN: Removed duplicated region for block: B:22:0x00a5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.os.Bundle l(com.facebook.login.LoginClient.Request r8) {
        /*
            r7 = this;
            java.lang.String r0 = "request"
            kotlin.jvm.internal.Intrinsics.d(r8, r0)
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            java.util.Set r1 = r8.f26823b
            java.util.Collection r1 = (java.util.Collection) r1
            if (r1 == 0) goto L29
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L17
            goto L29
        L17:
            java.util.Set r1 = r8.f26823b
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.lang.String r2 = ","
            java.lang.String r1 = android.text.TextUtils.join(r2, r1)
            java.lang.String r2 = "scope"
            r0.putString(r2, r1)
            r7.a(r2, r1)
        L29:
            Va.d r1 = r8.f26824c
            if (r1 != 0) goto L2f
            Va.d r1 = Va.d.NONE
        L2f:
            java.lang.String r2 = "default_audience"
            java.lang.String r1 = r1.f16931a
            r0.putString(r2, r1)
            java.lang.String r8 = r8.f26826e
            java.lang.String r8 = r7.c(r8)
            java.lang.String r1 = "state"
            r0.putString(r1, r8)
            java.util.Date r8 = com.facebook.AccessToken.f26711l
            com.facebook.AccessToken r8 = Vb.c.y()
            if (r8 != 0) goto L4b
            r8 = 0
            goto L4d
        L4b:
            java.lang.String r8 = r8.f26716e
        L4d:
            java.lang.String r1 = "0"
            java.lang.String r2 = "1"
            java.lang.String r3 = "access_token"
            if (r8 == 0) goto L7f
            com.facebook.login.LoginClient r4 = r7.d()
            androidx.fragment.app.N r4 = r4.e()
            if (r4 != 0) goto L63
            android.content.Context r4 = ya.o.a()
        L63:
            java.lang.String r5 = "com.facebook.login.AuthorizationClient.WebViewAuthHandler.TOKEN_STORE_KEY"
            r6 = 0
            android.content.SharedPreferences r4 = r4.getSharedPreferences(r5, r6)
            java.lang.String r5 = "TOKEN"
            java.lang.String r6 = ""
            java.lang.String r4 = r4.getString(r5, r6)
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r4)
            if (r4 == 0) goto L7f
            r0.putString(r3, r8)
            r7.a(r3, r2)
            goto L90
        L7f:
            com.facebook.login.LoginClient r8 = r7.d()
            androidx.fragment.app.N r8 = r8.e()
            if (r8 != 0) goto L8a
            goto L8d
        L8a:
            P4.y.z(r8)
        L8d:
            r7.a(r3, r1)
        L90:
            long r3 = java.lang.System.currentTimeMillis()
            java.lang.String r8 = java.lang.String.valueOf(r3)
            java.lang.String r3 = "cbt"
            r0.putString(r3, r8)
            java.util.HashSet r8 = ya.o.f58431a
            boolean r8 = ya.E.a()
            if (r8 == 0) goto La6
            r1 = r2
        La6:
            java.lang.String r8 = "ies"
            r0.putString(r8, r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.login.WebLoginMethodHandler.l(com.facebook.login.LoginClient$Request):android.os.Bundle");
    }

    /* renamed from: m */
    public abstract EnumC5330d getF26785h();

    public final void n(LoginClient.Request request, Bundle bundle, i iVar) {
        LoginClient.Result result;
        LoginClient.Result result2;
        Intrinsics.d(request, "request");
        LoginClient d7 = d();
        String str = null;
        this.f26849c = null;
        e eVar = e.ERROR;
        if (bundle != null) {
            if (bundle.containsKey("e2e")) {
                this.f26849c = bundle.getString("e2e");
            }
            try {
                AccessToken o3 = AbstractC2093y.o(request.f26823b, bundle, getF26785h(), request.f26825d);
                result2 = new LoginClient.Result(d7.f26816g, e.SUCCESS, o3, AbstractC2093y.p(bundle, request.f26834o), null, null);
                if (d7.e() != null) {
                    try {
                        CookieSyncManager.createInstance(d7.e()).sync();
                    } catch (Exception unused) {
                    }
                    if (o3 != null) {
                        String str2 = o3.f26716e;
                        Context e10 = d().e();
                        if (e10 == null) {
                            e10 = o.a();
                        }
                        e10.getSharedPreferences("com.facebook.login.AuthorizationClient.WebViewAuthHandler.TOKEN_STORE_KEY", 0).edit().putString("TOKEN", str2).apply();
                    }
                }
            } catch (i e11) {
                LoginClient.Request request2 = d7.f26816g;
                String message = e11.getMessage();
                ArrayList arrayList = new ArrayList();
                if (message != null) {
                    arrayList.add(message);
                }
                result = new LoginClient.Result(request2, eVar, null, null, TextUtils.join(": ", arrayList), null);
            }
        } else if (iVar instanceof k) {
            result2 = new LoginClient.Result(d7.f26816g, e.CANCEL, null, null, "User canceled log in.", null);
        } else {
            this.f26849c = null;
            String message2 = iVar == null ? null : iVar.getMessage();
            if (iVar instanceof q) {
                FacebookRequestError facebookRequestError = ((q) iVar).f58447b;
                str = String.valueOf(facebookRequestError.f26763b);
                message2 = facebookRequestError.toString();
            }
            String str3 = str;
            LoginClient.Request request3 = d7.f26816g;
            ArrayList arrayList2 = new ArrayList();
            if (message2 != null) {
                arrayList2.add(message2);
            }
            result = new LoginClient.Result(request3, eVar, null, null, TextUtils.join(": ", arrayList2), str3);
            result2 = result;
        }
        if (!y.l0(this.f26849c)) {
            g(this.f26849c);
        }
        d7.d(result2);
    }
}
