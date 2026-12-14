package Vf;

import Kf.k;
import Kf.l;
import Mf.d;
import Of.h;
import android.os.Build;
import io.sentry.SentryBaseEvent;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public final String f17037a;

    /* renamed from: b, reason: collision with root package name */
    public Kf.a f17038b;

    /* renamed from: c, reason: collision with root package name */
    public Lf.b f17039c;

    /* renamed from: d, reason: collision with root package name */
    public volatile Pf.a f17040d;

    /* renamed from: f, reason: collision with root package name */
    public long f17042f = System.nanoTime();

    /* renamed from: e, reason: collision with root package name */
    public int f17041e = 1;

    public a(String str) {
        this.f17037a = str;
    }

    public static JSONArray a(List list) {
        JSONArray jSONArray = new JSONArray();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((d) ((Mf.b) it.next())).getClass();
            for (String str : Collections.singletonList("1.0")) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("mechanism", "FireTVFOSDAT");
                jSONObject.put("executionEnvironment", "NATIVE");
                jSONObject.put("version", str);
                jSONArray.put(jSONObject);
            }
        }
        return jSONArray;
    }

    public void b(l lVar, Kf.d dVar) {
        c(lVar, dVar, null);
    }

    public final void c(l lVar, Kf.d dVar, JSONObject jSONObject) {
        String str;
        String str2 = lVar.f9227h;
        JSONObject jSONObject2 = new JSONObject();
        Wf.c.b(SentryBaseEvent.JsonKeys.ENVIRONMENT, "app", jSONObject2);
        Wf.c.b("adSessionType", dVar.f9191g, jSONObject2);
        JSONObject jSONObject3 = new JSONObject();
        Wf.c.b("deviceType", Build.MANUFACTURER + "; " + Build.MODEL, jSONObject3);
        Wf.c.b("osVersion", Integer.toString(Build.VERSION.SDK_INT), jSONObject3);
        Wf.c.b("os", "Android", jSONObject3);
        Wf.c.b("deviceInfo", jSONObject3, jSONObject2);
        int d7 = android.support.v4.media.session.a.d();
        if (d7 == 1) {
            str = "ctv";
        } else if (d7 == 2) {
            str = "mobile";
        } else {
            if (d7 != 3) {
                throw null;
            }
            str = "other";
        }
        Wf.c.b("deviceCategory", str, jSONObject2);
        JSONArray jSONArray = new JSONArray();
        jSONArray.put("clid");
        jSONArray.put("vlid");
        Wf.c.b("supports", jSONArray, jSONObject2);
        JSONObject jSONObject4 = new JSONObject();
        Wf.c.b("partnerName", dVar.f9185a.f9215a, jSONObject4);
        Wf.c.b("partnerVersion", dVar.f9185a.f9216b, jSONObject4);
        Wf.c.b("omidNativeInfo", jSONObject4, jSONObject2);
        JSONObject jSONObject5 = new JSONObject();
        Wf.c.b("libraryVersion", "1.6.6-deliveryhero3", jSONObject5);
        Wf.c.b("appId", h.f11417c.f11418a.getApplicationContext().getPackageName(), jSONObject5);
        Wf.c.b("app", jSONObject5, jSONObject2);
        String str3 = dVar.f9190f;
        if (str3 != null) {
            Wf.c.b("contentUrl", str3, jSONObject2);
        }
        String str4 = dVar.f9189e;
        if (str4 != null) {
            Wf.c.b("customReferenceData", str4, jSONObject2);
        }
        JSONObject jSONObject6 = new JSONObject();
        for (k kVar : Collections.unmodifiableList(dVar.f9186b)) {
            Wf.c.b(kVar.f9217a, kVar.f9219c, jSONObject6);
        }
        Ol.l.h(this.f17040d, "startSession", str2, jSONObject2, jSONObject6, jSONObject);
    }

    public final void d(String str, JSONObject jSONObject) {
        Ol.l.h(this.f17040d, "publishMediaEvent", str, jSONObject, this.f17037a);
    }

    public final void e(Date date) {
        if (date == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        Wf.c.b("timestamp", Long.valueOf(date.getTime()), jSONObject);
        Ol.l.h(this.f17040d, "setLastActivity", jSONObject);
    }

    public abstract void f();

    public void g() {
    }
}
