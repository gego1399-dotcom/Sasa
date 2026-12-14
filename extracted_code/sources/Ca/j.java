package Ca;

import L.E;
import android.app.Activity;
import android.util.Log;
import android.view.View;
import com.google.android.gms.internal.measurement.T6;
import com.google.android.recaptcha.internal.E3;
import dl.J;
import g3.n;
import io.sentry.C;
import io.sentry.C3869l;
import java.util.Iterator;
import java.util.TimerTask;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import uj.C4979a;
import ya.o;

/* loaded from: classes3.dex */
public final class j extends TimerTask {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2677a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2678b;

    public /* synthetic */ j(int i10, Object obj) {
        this.f2677a = i10;
        this.f2678b = obj;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        switch (this.f2677a) {
            case 0:
                k kVar = (k) this.f2678b;
                try {
                    Activity activity = (Activity) kVar.f2681b.get();
                    View d7 = Ha.k.d(activity);
                    if (activity != null && d7 != null) {
                        String simpleName = activity.getClass().getSimpleName();
                        if (!e.f2657f.get()) {
                            break;
                        } else {
                            String str = "";
                            if (!Intrinsics.areEqual(null, Boolean.TRUE)) {
                                FutureTask futureTask = new FutureTask(new A6.a(d7));
                                kVar.f2680a.post(futureTask);
                                try {
                                    str = (String) futureTask.get(1L, TimeUnit.SECONDS);
                                } catch (Exception e10) {
                                    Log.e(k.f2679e, "Failed to take screenshot.", e10);
                                }
                                JSONObject jSONObject = new JSONObject();
                                try {
                                    jSONObject.put("screenname", simpleName);
                                    jSONObject.put("screenshot", str);
                                    JSONArray jSONArray = new JSONArray();
                                    jSONArray.put(Da.g.d(d7));
                                    jSONObject.put("view", jSONArray);
                                } catch (JSONException unused) {
                                    Log.e(k.f2679e, "Failed to create JSONObject");
                                }
                                String jSONObject2 = jSONObject.toString();
                                Intrinsics.c(jSONObject2, "viewTree.toString()");
                                o.c().execute(new Aa.c(7, jSONObject2, kVar));
                                break;
                            } else {
                                com.bumptech.glide.d.K("CaptureViewHierarchy", "");
                                break;
                            }
                        }
                    }
                } catch (Exception e11) {
                    Log.e(k.f2679e, "UI Component tree indexing failure!", e11);
                    return;
                }
                break;
            case 1:
                try {
                    com.google.android.gms.auth.api.signin.internal.i iVar = (com.google.android.gms.auth.api.signin.internal.i) this.f2678b;
                    J.x(((E3) iVar.f28679d).f31635e, null, null, new E(iVar, 0, null, 1), 3);
                    break;
                } catch (Exception unused2) {
                    return;
                }
            case 2:
                Iterator it = ((C3869l) this.f2678b).f49185d.iterator();
                while (it.hasNext()) {
                    ((C) it.next()).a();
                }
                break;
            case 3:
                C4979a.a((T6) this.f2678b);
                break;
            default:
                C4979a.a(new n(15, this));
                break;
        }
    }
}
