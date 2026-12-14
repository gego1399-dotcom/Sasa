package Kf;

import android.app.ActivityManager;
import android.provider.Settings;
import android.view.View;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class l extends b {

    /* renamed from: a, reason: collision with root package name */
    public final d f9220a;

    /* renamed from: b, reason: collision with root package name */
    public final c f9221b;

    /* renamed from: c, reason: collision with root package name */
    public final Of.g f9222c;

    /* renamed from: d, reason: collision with root package name */
    public Zf.a f9223d;

    /* renamed from: e, reason: collision with root package name */
    public Vf.a f9224e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f9225f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f9226g;

    /* renamed from: h, reason: collision with root package name */
    public final String f9227h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f9228i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f9229j;

    public l(c cVar, d dVar) {
        String uuid = UUID.randomUUID().toString();
        this.f9222c = new Of.g();
        this.f9225f = false;
        this.f9226g = false;
        this.f9221b = cVar;
        this.f9220a = dVar;
        this.f9227h = uuid;
        this.f9223d = new Zf.a(null);
        e eVar = dVar.f9191g;
        if (eVar == e.HTML || eVar == e.JAVASCRIPT) {
            Vf.b bVar = new Vf.b(uuid);
            bVar.f17040d = null;
            this.f9224e = bVar;
        } else {
            this.f9224e = new Vf.c(uuid, Collections.unmodifiableMap(dVar.f9187c), dVar.f9188d);
        }
        this.f9224e.g();
        Of.c.f11405c.f11406a.add(this);
        Vf.a aVar = this.f9224e;
        Pf.a aVar2 = aVar.f17040d;
        String str = aVar.f17037a;
        JSONObject jSONObject = new JSONObject();
        Wf.c.b("impressionOwner", cVar.f9180a, jSONObject);
        Wf.c.b("mediaEventsOwner", cVar.f9181b, jSONObject);
        Wf.c.b("creativeType", cVar.f9183d, jSONObject);
        Wf.c.b("impressionType", cVar.f9184e, jSONObject);
        Wf.c.b("isolateVerificationScripts", Boolean.valueOf(cVar.f9182c), jSONObject);
        Ol.l.h(aVar2, "init", jSONObject, str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // Kf.b
    public final void b(View view) {
        if (this.f9226g || ((View) this.f9223d.get()) == view) {
            return;
        }
        this.f9223d = new Zf.a(view);
        Vf.a aVar = this.f9224e;
        aVar.getClass();
        aVar.f17042f = System.nanoTime();
        aVar.f17041e = 1;
        Collection<l> unmodifiableCollection = Collections.unmodifiableCollection(Of.c.f11405c.f11406a);
        if (unmodifiableCollection == null || unmodifiableCollection.isEmpty()) {
            return;
        }
        for (l lVar : unmodifiableCollection) {
            if (lVar != this && ((View) lVar.f9223d.get()) == view) {
                lVar.f9223d.clear();
            }
        }
    }

    @Override // Kf.b
    public final void c() {
        if (this.f9225f || this.f9224e == null) {
            return;
        }
        this.f9225f = true;
        Of.c cVar = Of.c.f11405c;
        boolean z5 = cVar.f11407b.size() > 0;
        cVar.f11407b.add(this);
        if (!z5) {
            G6.g b7 = G6.g.b();
            b7.getClass();
            Of.b bVar = Of.b.f11404d;
            bVar.f11410c = b7;
            bVar.f11408a = true;
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
            ActivityManager.getMyMemoryState(runningAppProcessInfo);
            boolean z6 = runningAppProcessInfo.importance == 100 || bVar.b();
            bVar.f11409b = z6;
            bVar.a(z6);
            Xf.a.f18328g.getClass();
            Xf.a.b();
            Nf.b bVar2 = (Nf.b) b7.f5571c;
            bVar2.f10836h.submit(new Dc.f(5, bVar2));
            bVar2.f10830b.getContentResolver().registerContentObserver(Settings.System.CONTENT_URI, true, bVar2);
        }
        float f6 = G6.g.b().f5569a;
        Vf.a aVar = this.f9224e;
        Ol.l.h(aVar.f17040d, "setDeviceVolume", Float.valueOf(f6), aVar.f17037a);
        Vf.a aVar2 = this.f9224e;
        Date date = Of.a.f11398f.f11400b;
        aVar2.e(date != null ? (Date) date.clone() : null);
        Vf.a aVar3 = this.f9224e;
        List b8 = Mf.c.a(Of.h.f11417c.f11418a).b();
        aVar3.getClass();
        try {
            JSONArray a2 = Vf.a.a(b8);
            JSONObject jSONObject = new JSONObject();
            Wf.c.b("supportedAttestationMechanisms", a2, jSONObject);
            Ol.l.h(aVar3.f17040d, "setSupportedAttestations", jSONObject);
        } catch (JSONException e10) {
            com.bumptech.glide.c.f(4, e10, "Error creating JSON object publishSupportedAttestationMechanisms");
        }
        this.f9224e.b(this, this.f9220a);
    }
}
