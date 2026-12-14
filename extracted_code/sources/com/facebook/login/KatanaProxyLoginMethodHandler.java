package com.facebook.login;

import Na.AbstractC0613i;
import Na.EnumC0611g;
import Na.G;
import Na.H;
import Va.r;
import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import com.facebook.login.LoginClient;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import ya.o;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/facebook/login/KatanaProxyLoginMethodHandler;", "Lcom/facebook/login/NativeAppLoginMethodHandler;", "facebook-common_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
/* loaded from: classes3.dex */
public final class KatanaProxyLoginMethodHandler extends NativeAppLoginMethodHandler {
    public static final Parcelable.Creator<KatanaProxyLoginMethodHandler> CREATOR = new Va.b(4);

    /* renamed from: d, reason: collision with root package name */
    public final String f26809d;

    public KatanaProxyLoginMethodHandler(LoginClient loginClient) {
        super(loginClient);
        this.f26809d = "katana_proxy_auth";
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // com.facebook.login.LoginMethodHandler
    /* renamed from: e, reason: from getter */
    public final String getF26807d() {
        return this.f26809d;
    }

    @Override // com.facebook.login.LoginMethodHandler
    public final int k(LoginClient.Request request) {
        Intrinsics.d(request, "request");
        boolean z5 = o.f58442l && AbstractC0613i.c() != null && request.f26822a.f16956e;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("init", System.currentTimeMillis());
        } catch (JSONException unused) {
        }
        String jSONObject2 = jSONObject.toString();
        Intrinsics.c(jSONObject2, "e2e.toString()");
        ArrayList arrayList = H.f10607a;
        d().e();
        String applicationId = request.f26825d;
        Set permissions = request.f26823b;
        boolean d7 = request.d();
        Va.d dVar = request.f26824c;
        if (dVar == null) {
            dVar = Va.d.NONE;
        }
        Va.d dVar2 = dVar;
        String c2 = c(request.f26826e);
        String authType = request.f26829h;
        String str = request.f26831j;
        boolean z6 = request.f26832k;
        boolean z10 = request.m;
        boolean z11 = request.n;
        String str2 = request.f26834o;
        Va.a aVar = request.f26837r;
        if (aVar != null) {
            aVar.name();
        }
        Intrinsics.d(applicationId, "applicationId");
        Intrinsics.d(permissions, "permissions");
        Intrinsics.d(authType, "authType");
        ArrayList arrayList2 = H.f10607a;
        ArrayList arrayList3 = new ArrayList();
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            G g8 = (G) it.next();
            ArrayList arrayList4 = H.f10607a;
            boolean z12 = z10;
            String str3 = str2;
            boolean z13 = z11;
            boolean z14 = z6;
            Intent b7 = H.b(g8, applicationId, permissions, jSONObject2, d7, dVar2, c2, authType, z5, str, z14, r.FACEBOOK, z12, z13, str3);
            if (b7 != null) {
                arrayList3.add(b7);
            }
            z6 = z14;
            z10 = z12;
            z11 = z13;
            str2 = str3;
        }
        a("e2e", jSONObject2);
        Iterator it2 = arrayList3.iterator();
        int i10 = 0;
        while (it2.hasNext()) {
            i10++;
            Intent intent = (Intent) it2.next();
            EnumC0611g.Login.a();
            if (p(intent)) {
                return i10;
            }
        }
        return 0;
    }

    public KatanaProxyLoginMethodHandler(Parcel parcel) {
        super(parcel);
        this.f26809d = "katana_proxy_auth";
    }
}
