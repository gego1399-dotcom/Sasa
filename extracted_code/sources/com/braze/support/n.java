package com.braze.support;

import B5.C0180f;
import c6.C1591d;
import com.braze.models.BrazeGeofence;
import com.braze.support.BrazeLogger;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class n {

    /* renamed from: a, reason: collision with root package name */
    public static final n f25345a = new n();

    public static final ArrayList a(JSONArray geofenceJson) {
        Intrinsics.d(geofenceJson, "geofenceJson");
        ArrayList arrayList = new ArrayList();
        int length = geofenceJson.length();
        for (int i10 = 0; i10 < length; i10++) {
            JSONObject optJSONObject = geofenceJson.optJSONObject(i10);
            if (optJSONObject == null) {
                try {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) f25345a, BrazeLogger.Priority.f25329W, (Throwable) null, false, (Function0) new C1591d(28), 6, (Object) null);
                    Unit unit = Unit.INSTANCE;
                } catch (JSONException e10) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) f25345a, BrazeLogger.Priority.f25329W, (Throwable) e10, false, (Function0) new C0180f(optJSONObject, 13), 4, (Object) null);
                    Unit unit2 = Unit.INSTANCE;
                } catch (Exception e11) {
                    BrazeLogger.brazelog$default(BrazeLogger.INSTANCE, (Object) f25345a, BrazeLogger.Priority.f25326E, (Throwable) e11, false, (Function0) new C0180f(optJSONObject, 12), 4, (Object) null);
                    Unit unit3 = Unit.INSTANCE;
                }
            } else {
                arrayList.add(new BrazeGeofence(optJSONObject));
            }
        }
        return arrayList;
    }

    public static final String b(JSONObject jSONObject) {
        return "Failed to deserialize geofence Json:" + jSONObject;
    }

    public static final String a() {
        return "Received null or blank geofence Json. Not parsing.";
    }

    public static final String a(JSONObject jSONObject) {
        return "Failed to deserialize geofence Json due to JSONException: " + jSONObject;
    }
}
