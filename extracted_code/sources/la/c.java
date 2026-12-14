package La;

import Ha.k;
import P4.y;
import android.app.Activity;
import android.view.View;
import android.view.ViewTreeObserver;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;
import za.i;

/* loaded from: classes.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    public static final AtomicBoolean f9805a = new AtomicBoolean(false);

    /* renamed from: b, reason: collision with root package name */
    public static final LinkedHashSet f9806b = new LinkedHashSet();

    /* renamed from: c, reason: collision with root package name */
    public static final LinkedHashSet f9807c = new LinkedHashSet();

    public static void a(String str) {
        JSONArray jSONArray;
        int length;
        JSONArray jSONArray2;
        int length2;
        try {
            JSONObject jSONObject = new JSONObject(str);
            int i10 = 0;
            if (jSONObject.has("production_events") && (length2 = (jSONArray2 = jSONObject.getJSONArray("production_events")).length()) > 0) {
                int i11 = 0;
                while (true) {
                    int i12 = i11 + 1;
                    LinkedHashSet linkedHashSet = f9806b;
                    String string = jSONArray2.getString(i11);
                    Intrinsics.c(string, "jsonArray.getString(i)");
                    linkedHashSet.add(string);
                    if (i12 >= length2) {
                        break;
                    } else {
                        i11 = i12;
                    }
                }
            }
            if (!jSONObject.has("eligible_for_prediction_events") || (length = (jSONArray = jSONObject.getJSONArray("eligible_for_prediction_events")).length()) <= 0) {
                return;
            }
            while (true) {
                int i13 = i10 + 1;
                LinkedHashSet linkedHashSet2 = f9807c;
                String string2 = jSONArray.getString(i10);
                Intrinsics.c(string2, "jsonArray.getString(i)");
                linkedHashSet2.add(string2);
                if (i13 >= length) {
                    return;
                } else {
                    i10 = i13;
                }
            }
        } catch (Exception unused) {
        }
    }

    public static final void b(Activity activity) {
        View d7;
        try {
            if (f9805a.get() && i.W() && (!f9806b.isEmpty() || !f9807c.isEmpty())) {
                HashMap hashMap = d.f9808d;
                y.I0(activity);
                return;
            }
            HashMap hashMap2 = d.f9808d;
            d dVar = (d) d.f9808d.remove(Integer.valueOf(activity.hashCode()));
            if (dVar != null && dVar.f9811c.getAndSet(false) && (d7 = k.d((Activity) dVar.f9809a.get())) != null) {
                ViewTreeObserver viewTreeObserver = d7.getViewTreeObserver();
                if (viewTreeObserver.isAlive()) {
                    viewTreeObserver.removeOnGlobalLayoutListener(dVar);
                }
            }
        } catch (Exception unused) {
        }
    }
}
