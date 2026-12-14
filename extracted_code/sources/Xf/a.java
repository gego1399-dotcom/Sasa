package Xf;

import Of.f;
import P2.u;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import com.google.android.gms.internal.auth.AbstractC2093y;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.WeakHashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import vi.C5066c;

/* loaded from: classes4.dex */
public final class a {

    /* renamed from: g, reason: collision with root package name */
    public static final a f18328g = new a();

    /* renamed from: h, reason: collision with root package name */
    public static final Handler f18329h = new Handler(Looper.getMainLooper());

    /* renamed from: i, reason: collision with root package name */
    public static Handler f18330i = null;

    /* renamed from: j, reason: collision with root package name */
    public static final Dl.a f18331j = new Dl.a(1);

    /* renamed from: k, reason: collision with root package name */
    public static final Dl.a f18332k = new Dl.a(2);

    /* renamed from: f, reason: collision with root package name */
    public long f18338f;

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f18333a = new ArrayList();

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f18334b = new ArrayList();

    /* renamed from: d, reason: collision with root package name */
    public final c f18336d = new c();

    /* renamed from: c, reason: collision with root package name */
    public final io.sentry.internal.debugmeta.b f18335c = new io.sentry.internal.debugmeta.b(28);

    /* renamed from: e, reason: collision with root package name */
    public final Ve.a f18337e = new Ve.a(new C5066c(19));

    public static void b() {
        if (f18330i == null) {
            Handler handler = new Handler(Looper.getMainLooper());
            f18330i = handler;
            handler.post(f18331j);
            f18330i.postDelayed(f18332k, 200L);
        }
    }

    public final void a(View view, u uVar, JSONObject jSONObject, boolean z5) {
        Object obj;
        boolean z6;
        if (AbstractC2093y.g(view) == null) {
            c cVar = this.f18336d;
            char c2 = cVar.f18344d.contains(view) ? (char) 1 : cVar.f18350j ? (char) 2 : (char) 3;
            if (c2 == 3) {
                return;
            }
            JSONObject K5 = uVar.K(view);
            Wf.c.c(jSONObject, K5);
            HashMap hashMap = cVar.f18341a;
            if (hashMap.size() == 0) {
                obj = null;
            } else {
                Object obj2 = (String) hashMap.get(view);
                if (obj2 != null) {
                    hashMap.remove(view);
                }
                obj = obj2;
            }
            boolean z10 = false;
            if (obj != null) {
                try {
                    K5.put("adSessionId", obj);
                } catch (JSONException e10) {
                    com.bumptech.glide.c.f(4, e10, "Error with setting ad session id");
                }
                WeakHashMap weakHashMap = cVar.f18349i;
                if (weakHashMap.containsKey(view)) {
                    weakHashMap.put(view, Boolean.TRUE);
                } else {
                    z10 = true;
                }
                try {
                    K5.put("hasWindowFocus", Boolean.valueOf(z10));
                } catch (JSONException e11) {
                    com.bumptech.glide.c.f(4, e11, "Error with setting has window focus");
                }
                boolean contains = cVar.f18348h.contains(obj);
                Object valueOf = Boolean.valueOf(contains);
                if (contains) {
                    try {
                        K5.put("isPipActive", valueOf);
                    } catch (JSONException e12) {
                        com.bumptech.glide.c.f(4, e12, "Error with setting is picture-in-picture active");
                    }
                }
                cVar.f18350j = true;
                return;
            }
            HashMap hashMap2 = cVar.f18342b;
            b bVar = (b) hashMap2.get(view);
            if (bVar != null) {
                hashMap2.remove(view);
            }
            if (bVar != null) {
                f fVar = bVar.f18339a;
                JSONArray jSONArray = new JSONArray();
                Iterator it = bVar.f18340b.iterator();
                while (it.hasNext()) {
                    jSONArray.put((String) it.next());
                }
                try {
                    K5.put("isFriendlyObstructionFor", jSONArray);
                    K5.put("friendlyObstructionClass", fVar.f11412b);
                    K5.put("friendlyObstructionPurpose", fVar.f11413c);
                    K5.put("friendlyObstructionReason", fVar.f11414d);
                } catch (JSONException e13) {
                    com.bumptech.glide.c.f(4, e13, "Error with setting friendly obstruction");
                }
                z6 = true;
            } else {
                z6 = false;
            }
            uVar.L(view, K5, this, c2 == 1, z5 || z6);
        }
    }
}
