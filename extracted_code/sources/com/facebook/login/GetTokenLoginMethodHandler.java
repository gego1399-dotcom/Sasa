package com.facebook.login;

import Na.H;
import P2.u;
import Va.h;
import Va.k;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.View;
import com.facebook.AccessToken;
import com.facebook.AuthenticationToken;
import com.facebook.login.LoginClient;
import com.google.android.gms.internal.auth.AbstractC2093y;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ya.i;
import ya.o;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/facebook/login/GetTokenLoginMethodHandler;", "Lcom/facebook/login/LoginMethodHandler;", "facebook-common_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
/* loaded from: classes3.dex */
public final class GetTokenLoginMethodHandler extends LoginMethodHandler {
    public static final Parcelable.Creator<GetTokenLoginMethodHandler> CREATOR = new Va.b(2);

    /* renamed from: c, reason: collision with root package name */
    public h f26805c;

    /* renamed from: d, reason: collision with root package name */
    public final String f26806d;

    public GetTokenLoginMethodHandler(LoginClient loginClient) {
        this.f26847b = loginClient;
        this.f26806d = "get_token";
    }

    @Override // com.facebook.login.LoginMethodHandler
    public final void b() {
        h hVar = this.f26805c;
        if (hVar == null) {
            return;
        }
        hVar.f16943d = false;
        hVar.f16942c = null;
        this.f26805c = null;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // com.facebook.login.LoginMethodHandler
    /* renamed from: e, reason: from getter */
    public final String getF26809d() {
        return this.f26806d;
    }

    @Override // com.facebook.login.LoginMethodHandler
    public final int k(LoginClient.Request request) {
        boolean z5;
        Intrinsics.d(request, "request");
        Context e10 = d().e();
        if (e10 == null) {
            e10 = o.a();
        }
        h hVar = new h(e10, request);
        this.f26805c = hVar;
        synchronized (hVar) {
            if (!hVar.f16943d) {
                ArrayList arrayList = H.f10607a;
                if (H.e(hVar.f16948i) != -1) {
                    Intent c2 = H.c(hVar.f16940a);
                    if (c2 == null) {
                        z5 = false;
                    } else {
                        hVar.f16943d = true;
                        hVar.f16940a.bindService(c2, hVar, 1);
                        z5 = true;
                    }
                }
            }
            z5 = false;
        }
        if (Intrinsics.areEqual(Boolean.valueOf(z5), Boolean.FALSE)) {
            return 0;
        }
        u uVar = d().f26814e;
        if (uVar != null) {
            View view = ((k) uVar.f12196b).f16964H;
            if (view == null) {
                Intrinsics.k("progressBar");
                throw null;
            }
            view.setVisibility(0);
        }
        Ag.b bVar = new Ag.b(6, this, request);
        h hVar2 = this.f26805c;
        if (hVar2 == null) {
            return 1;
        }
        hVar2.f16942c = bVar;
        return 1;
    }

    public final void l(LoginClient.Request request, Bundle result) {
        LoginClient.Result result2;
        AccessToken n;
        String str;
        String string;
        AuthenticationToken authenticationToken;
        Intrinsics.d(request, "request");
        Intrinsics.d(result, "result");
        try {
            n = AbstractC2093y.n(result, request.f26825d);
            str = request.f26834o;
            string = result.getString("com.facebook.platform.extra.ID_TOKEN");
        } catch (i e10) {
            LoginClient.Request request2 = d().f26816g;
            String message = e10.getMessage();
            ArrayList arrayList = new ArrayList();
            if (message != null) {
                arrayList.add(message);
            }
            result2 = new LoginClient.Result(request2, e.ERROR, null, null, TextUtils.join(": ", arrayList), null);
        }
        if (string != null && string.length() != 0 && str != null && str.length() != 0) {
            try {
                authenticationToken = new AuthenticationToken(string, str);
                result2 = new LoginClient.Result(request, e.SUCCESS, n, authenticationToken, null, null);
                d().d(result2);
            } catch (Exception e11) {
                throw new i(e11.getMessage());
            }
        }
        authenticationToken = null;
        result2 = new LoginClient.Result(request, e.SUCCESS, n, authenticationToken, null, null);
        d().d(result2);
    }

    public GetTokenLoginMethodHandler(Parcel parcel) {
        super(parcel);
        this.f26806d = "get_token";
    }
}
