package Ch;

import Qj.f;
import Qj.g;
import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import androidx.room.I;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.x;
import kotlin.collections.y;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public static final a f2712a = new a();

    public static JSONArray c(SharedPreferences sharedPreferences) {
        String string = sharedPreferences.getString("pending_analytics_events", null);
        if (string == null) {
            return new JSONArray();
        }
        try {
            return new JSONArray(string);
        } catch (Exception e10) {
            Log.w("CountryGeofenceAnalytics", "Corrupt pending analytics events — resetting", e10);
            return new JSONArray();
        }
    }

    public final synchronized void a(Context context, String str, String str2, String str3) {
        try {
            SharedPreferences sharedPreferences = context.getSharedPreferences("country_geofence_prefs", 0);
            Intrinsics.checkNotNull(sharedPreferences);
            JSONArray c2 = c(sharedPreferences);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", str);
            jSONObject.put("countryCode", str2);
            jSONObject.put("entryPoint", str3);
            jSONObject.put("timestamp", System.currentTimeMillis());
            c2.put(jSONObject);
            sharedPreferences.edit().putString("pending_analytics_events", c2.toString()).apply();
        } catch (Exception e10) {
            Log.e("CountryGeofenceAnalytics", "Failed to persist " + str + " event for " + str2 + ":" + str3, e10);
        }
    }

    public final synchronized ArrayList b(Context context) {
        ArrayList arrayList;
        Map map;
        Intrinsics.d(context, "context");
        SharedPreferences sharedPreferences = context.getSharedPreferences("country_geofence_prefs", 0);
        Intrinsics.checkNotNull(sharedPreferences);
        JSONArray c2 = c(sharedPreferences);
        sharedPreferences.edit().remove("pending_analytics_events").apply();
        g U12 = I.U1(0, c2.length());
        arrayList = new ArrayList();
        Iterator it = U12.iterator();
        while (((f) it).f12962c) {
            try {
                JSONObject jSONObject = c2.getJSONObject(((x) it).nextInt());
                map = y.q(new Pair("type", jSONObject.getString("type")), new Pair("countryCode", jSONObject.getString("countryCode")), new Pair("entryPoint", jSONObject.getString("entryPoint")), new Pair("timestamp", Long.valueOf(jSONObject.getLong("timestamp"))));
            } catch (Exception e10) {
                Log.w("CountryGeofenceAnalytics", "Skipping malformed pending analytics event", e10);
                map = null;
            }
            if (map != null) {
                arrayList.add(map);
            }
        }
        return arrayList;
    }
}
