package La;

import Da.g;
import P4.y;
import android.content.SharedPreferences;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import ya.o;

/* loaded from: classes3.dex */
public abstract class a {

    /* renamed from: b, reason: collision with root package name */
    public static SharedPreferences f9802b;

    /* renamed from: a, reason: collision with root package name */
    public static final LinkedHashMap f9801a = new LinkedHashMap();

    /* renamed from: c, reason: collision with root package name */
    public static final AtomicBoolean f9803c = new AtomicBoolean(false);

    public static final void a(String str, String predictedEvent) {
        Intrinsics.d(predictedEvent, "predictedEvent");
        AtomicBoolean atomicBoolean = f9803c;
        boolean z5 = atomicBoolean.get();
        LinkedHashMap linkedHashMap = f9801a;
        if (!z5 && !atomicBoolean.get()) {
            SharedPreferences sharedPreferences = o.a().getSharedPreferences("com.facebook.internal.SUGGESTED_EVENTS_HISTORY", 0);
            Intrinsics.c(sharedPreferences, "FacebookSdk.getApplicationContext()\n            .getSharedPreferences(CLICKED_PATH_STORE, Context.MODE_PRIVATE)");
            f9802b = sharedPreferences;
            String string = sharedPreferences.getString("SUGGESTED_EVENTS_HISTORY", "");
            linkedHashMap.putAll(y.p0(string != null ? string : ""));
            atomicBoolean.set(true);
        }
        linkedHashMap.put(str, predictedEvent);
        SharedPreferences sharedPreferences2 = f9802b;
        if (sharedPreferences2 != null) {
            sharedPreferences2.edit().putString("SUGGESTED_EVENTS_HISTORY", y.r0(kotlin.collections.y.y(linkedHashMap))).apply();
        } else {
            Intrinsics.k("shardPreferences");
            throw null;
        }
    }

    public static final String b(String str, View view) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("text", str);
            JSONArray jSONArray = new JSONArray();
            while (view != null) {
                jSONArray.put(view.getClass().getSimpleName());
                WeakReference weakReference = g.f3486a;
                ViewParent parent = view.getParent();
                view = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            }
            jSONObject.put("classname", jSONArray);
        } catch (JSONException unused) {
        }
        return y.H0(jSONObject.toString());
    }
}
