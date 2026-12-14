package ya;

import Rd.A0;
import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import com.facebook.AccessToken;
import com.facebook.CurrentAccessTokenExpirationBroadcastReceiver;
import com.huawei.hms.push.AttributionReporter;
import dc.C2936u;
import eh.C3215c;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import nc.C4415t;
import nc.C4421w;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import y2.C5290c;

/* renamed from: ya.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5329c {

    /* renamed from: f, reason: collision with root package name */
    public static final C4421w f58398f = new C4421w(10);

    /* renamed from: g, reason: collision with root package name */
    public static C5329c f58399g;

    /* renamed from: a, reason: collision with root package name */
    public final C5290c f58400a;

    /* renamed from: b, reason: collision with root package name */
    public final C3215c f58401b;

    /* renamed from: c, reason: collision with root package name */
    public AccessToken f58402c;

    /* renamed from: d, reason: collision with root package name */
    public final AtomicBoolean f58403d = new AtomicBoolean(false);

    /* renamed from: e, reason: collision with root package name */
    public Date f58404e = new Date(0);

    public C5329c(C5290c c5290c, C3215c c3215c) {
        this.f58400a = c5290c;
        this.f58401b = c3215c;
    }

    public final void a() {
        String str;
        String str2;
        AccessToken accessToken = this.f58402c;
        if (accessToken == null) {
            return;
        }
        int i10 = 1;
        if (this.f58403d.compareAndSet(false, true)) {
            this.f58404e = new Date();
            final HashSet hashSet = new HashSet();
            final HashSet hashSet2 = new HashSet();
            final HashSet hashSet3 = new HashSet();
            final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            C2936u c2936u = new C2936u();
            s sVar = new s() { // from class: ya.a
                @Override // ya.s
                public final void a(y yVar) {
                    JSONArray optJSONArray;
                    JSONObject jSONObject = yVar.f58473d;
                    if (jSONObject == null || (optJSONArray = jSONObject.optJSONArray("data")) == null) {
                        return;
                    }
                    atomicBoolean.set(true);
                    int length = optJSONArray.length();
                    if (length <= 0) {
                        return;
                    }
                    int i11 = 0;
                    while (true) {
                        int i12 = i11 + 1;
                        JSONObject optJSONObject = optJSONArray.optJSONObject(i11);
                        if (optJSONObject != null) {
                            String optString = optJSONObject.optString(AttributionReporter.SYSTEM_PERMISSION);
                            String status = optJSONObject.optString("status");
                            if (!P4.y.l0(optString) && !P4.y.l0(status)) {
                                Intrinsics.c(status, "status");
                                Locale US = Locale.US;
                                Intrinsics.c(US, "US");
                                String lowerCase = status.toLowerCase(US);
                                Intrinsics.c(lowerCase, "(this as java.lang.String).toLowerCase(locale)");
                                int hashCode = lowerCase.hashCode();
                                if (hashCode == -1309235419) {
                                    if (lowerCase.equals("expired")) {
                                        hashSet3.add(optString);
                                    }
                                    Log.w("AccessTokenManager", Intrinsics.j(lowerCase, "Unexpected status: "));
                                } else if (hashCode != 280295099) {
                                    if (hashCode == 568196142 && lowerCase.equals("declined")) {
                                        hashSet2.add(optString);
                                    }
                                    Log.w("AccessTokenManager", Intrinsics.j(lowerCase, "Unexpected status: "));
                                } else {
                                    if (lowerCase.equals("granted")) {
                                        hashSet.add(optString);
                                    }
                                    Log.w("AccessTokenManager", Intrinsics.j(lowerCase, "Unexpected status: "));
                                }
                            }
                        }
                        if (i12 >= length) {
                            return;
                        } else {
                            i11 = i12;
                        }
                    }
                }
            };
            Bundle bundle = new Bundle();
            bundle.putString("fields", "permission,status");
            String str3 = v.f58450j;
            v k10 = C4415t.k(accessToken, "me/permissions", sVar);
            k10.f58456d = bundle;
            z zVar = z.f58474a;
            k10.f58460h = zVar;
            Ta.b bVar = new Ta.b(i10, c2936u);
            String str4 = accessToken.f26722k;
            if (str4 == null) {
                str4 = "facebook";
            }
            tj.c cVar = Intrinsics.areEqual(str4, "instagram") ? new tj.c(20) : new tj.c(19);
            Bundle bundle2 = new Bundle();
            int i11 = cVar.f55240a;
            switch (i11) {
                case 19:
                    str = "fb_extend_sso_token";
                    break;
                default:
                    str = "ig_refresh_token";
                    break;
            }
            bundle2.putString("grant_type", str);
            bundle2.putString("client_id", accessToken.f26719h);
            bundle2.putString("fields", "access_token,expires_at,expires_in,data_access_expiration_time,graph_domain");
            switch (i11) {
                case 19:
                    str2 = "oauth/access_token";
                    break;
                default:
                    str2 = "refresh_access_token";
                    break;
            }
            v k11 = C4415t.k(accessToken, str2, bVar);
            k11.f58456d = bundle2;
            k11.f58460h = zVar;
            x xVar = new x(k10, k11);
            C5328b c5328b = new C5328b(c2936u, accessToken, atomicBoolean, hashSet, hashSet2, hashSet3, this);
            ArrayList arrayList = xVar.f58468d;
            if (!arrayList.contains(c5328b)) {
                arrayList.add(c5328b);
            }
            A0.I(xVar);
            new w(xVar).executeOnExecutor(o.c(), new Void[0]);
        }
    }

    public final void b(AccessToken accessToken, AccessToken accessToken2) {
        Intent intent = new Intent(o.a(), (Class<?>) CurrentAccessTokenExpirationBroadcastReceiver.class);
        intent.setAction("com.facebook.sdk.ACTION_CURRENT_ACCESS_TOKEN_CHANGED");
        intent.putExtra("com.facebook.sdk.EXTRA_OLD_ACCESS_TOKEN", accessToken);
        intent.putExtra("com.facebook.sdk.EXTRA_NEW_ACCESS_TOKEN", accessToken2);
        this.f58400a.c(intent);
    }

    public final void c(AccessToken accessToken, boolean z5) {
        SharedPreferences sharedPreferences = this.f58401b.f44095a;
        AccessToken accessToken2 = this.f58402c;
        this.f58402c = accessToken;
        this.f58403d.set(false);
        this.f58404e = new Date(0L);
        if (z5) {
            if (accessToken != null) {
                try {
                    sharedPreferences.edit().putString("com.facebook.AccessTokenManager.CachedAccessToken", accessToken.a().toString()).apply();
                } catch (JSONException unused) {
                }
            } else {
                sharedPreferences.edit().remove("com.facebook.AccessTokenManager.CachedAccessToken").apply();
                P4.y.z(o.a());
            }
        }
        if (accessToken2 == null ? accessToken == null : Intrinsics.areEqual(accessToken2, accessToken)) {
            return;
        }
        b(accessToken2, accessToken);
        Context a2 = o.a();
        Date date = AccessToken.f26711l;
        AccessToken y6 = Vb.c.y();
        AlarmManager alarmManager = (AlarmManager) a2.getSystemService("alarm");
        if (Vb.c.J()) {
            if ((y6 == null ? null : y6.f26712a) == null || alarmManager == null) {
                return;
            }
            Intent intent = new Intent(a2, (Class<?>) CurrentAccessTokenExpirationBroadcastReceiver.class);
            intent.setAction("com.facebook.sdk.ACTION_CURRENT_ACCESS_TOKEN_CHANGED");
            try {
                alarmManager.set(1, y6.f26712a.getTime(), PendingIntent.getBroadcast(a2, 0, intent, 67108864));
            } catch (Exception unused2) {
            }
        }
    }
}
