package Yg;

import a.AbstractC1046a;
import al.C1208a;
import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import androidx.room.I;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.x;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public static final g f18862a = new g();

    public static ArrayList a(JSONArray jSONArray) {
        int collectionSizeOrDefault;
        Qj.g U12 = I.U1(0, jSONArray.length());
        collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(U12, 10);
        ArrayList arrayList = new ArrayList(collectionSizeOrDefault);
        Iterator it = U12.iterator();
        while (((Qj.f) it).f12962c) {
            Object obj = jSONArray.get(((x) it).nextInt());
            if (obj instanceof JSONObject) {
                obj = b((JSONObject) obj);
            } else if (obj instanceof JSONArray) {
                obj = a((JSONArray) obj);
            }
            arrayList.add(obj);
        }
        return arrayList;
    }

    public static LinkedHashMap b(JSONObject jSONObject) {
        Iterator<String> keys = jSONObject.keys();
        Intrinsics.c(keys, "keys(...)");
        al.k a2 = al.m.a2(keys);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = ((C1208a) a2).iterator();
        while (it.hasNext()) {
            Object next = it.next();
            Object obj = jSONObject.get((String) next);
            if (obj instanceof JSONObject) {
                obj = b((JSONObject) obj);
            } else if (obj instanceof JSONArray) {
                obj = a((JSONArray) obj);
            }
            linkedHashMap.put(next, obj);
        }
        return linkedHashMap;
    }

    public static JSONObject d(SharedPreferences sharedPreferences) {
        String string = sharedPreferences.getString("active_orders", null);
        if (string == null) {
            return new JSONObject();
        }
        try {
            return new JSONObject(string);
        } catch (Exception e10) {
            Log.w("LiveNotifStateRepo", "Corrupt persisted state — resetting", e10);
            return new JSONObject();
        }
    }

    public static JSONObject g(d dVar) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", "live_activity_update");
        jSONObject.put("order_id", dVar.f18851a);
        Integer num = dVar.f18853c;
        if (num != null) {
            jSONObject.put("dismissal_time_in_seconds", String.valueOf(num.intValue()));
        }
        if (!dVar.f18855e) {
            jSONObject.put("is_rtl", String.valueOf(dVar.f18854d));
        }
        b bVar = dVar.f18852b;
        if (bVar != null) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("title", bVar.f18838a);
            Object obj = bVar.f18839b;
            if (obj != null) {
                jSONObject2.put("collapsedTitle", obj);
            }
            Object obj2 = bVar.f18840c;
            if (obj2 != null) {
                jSONObject2.put("subtitle", obj2);
            }
            Object obj3 = bVar.f18841d;
            if (obj3 != null) {
                jSONObject2.put("collapsedSubtitle", obj3);
            }
            Object obj4 = bVar.f18842e;
            if (obj4 != null) {
                jSONObject2.put("collapsedSubtitleColor", obj4);
            }
            n nVar = bVar.f18843f;
            if (nVar != null) {
                JSONObject jSONObject3 = new JSONObject();
                Object obj5 = nVar.f18890a;
                if (obj5 != null) {
                    jSONObject3.put("lightColor", obj5);
                }
                Object obj6 = nVar.f18891b;
                if (obj6 != null) {
                    jSONObject3.put("darkColor", obj6);
                }
                Object obj7 = nVar.f18892c;
                if (obj7 != null) {
                    jSONObject3.put("inactiveLightColor", obj7);
                }
                Object obj8 = nVar.f18893d;
                if (obj8 != null) {
                    jSONObject3.put("inactiveDarkColor", obj8);
                }
                a aVar = nVar.f18894e;
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put("name", aVar.f18837a);
                jSONObject3.put("lastIcon", jSONObject4);
                JSONArray jSONArray = new JSONArray();
                for (o oVar : nVar.f18895f) {
                    JSONObject jSONObject5 = new JSONObject();
                    a aVar2 = oVar.f18896a;
                    JSONObject jSONObject6 = new JSONObject();
                    jSONObject6.put("name", aVar2.f18837a);
                    jSONObject5.put("icon", jSONObject6);
                    Integer num2 = oVar.f18899d;
                    if (num2 != null) {
                        jSONObject5.put("flex", num2.intValue());
                    }
                    Boolean bool = oVar.f18900e;
                    if (bool != null) {
                        jSONObject5.put("isCompleted", bool.booleanValue());
                    }
                    Double d7 = oVar.f18897b;
                    if (d7 != null) {
                        jSONObject5.put("startTimestamp", d7.doubleValue());
                    }
                    Double d8 = oVar.f18898c;
                    if (d8 != null) {
                        jSONObject5.put("endTimestamp", d8.doubleValue());
                    }
                    jSONArray.put(jSONObject5);
                }
                jSONObject3.put("segments", jSONArray);
                jSONObject2.put("progressBar", jSONObject3);
            }
            p pVar = bVar.f18844g;
            if (pVar != null) {
                JSONObject jSONObject7 = new JSONObject();
                jSONObject7.put("text", pVar.f18901a);
                a aVar3 = pVar.f18902b;
                if (aVar3 != null) {
                    JSONObject jSONObject8 = new JSONObject();
                    jSONObject8.put("name", aVar3.f18837a);
                    jSONObject7.put("icon", jSONObject8);
                }
                jSONObject2.put("statusBanner", jSONObject7);
            }
            Object obj9 = bVar.f18845h;
            if (obj9 != null) {
                jSONObject2.put("vendorLogoUrl", obj9);
            }
            jSONObject.put("live_activity_content", jSONObject2);
        }
        return jSONObject;
    }

    public final synchronized List c(Context context) {
        List emptyList;
        try {
            try {
                SharedPreferences sharedPreferences = context.getSharedPreferences("live_notification_state", 0);
                Intrinsics.c(sharedPreferences, "getSharedPreferences(...)");
                final JSONObject d7 = d(sharedPreferences);
                final long currentTimeMillis = System.currentTimeMillis();
                final ArrayList arrayList = new ArrayList();
                Iterator<String> keys = d7.keys();
                Intrinsics.c(keys, "keys(...)");
                emptyList = al.m.p2(al.m.o2(al.m.a2(keys), new Function1() { // from class: Yg.f
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        JSONObject jSONObject = d7;
                        ArrayList arrayList2 = arrayList;
                        String str = (String) obj;
                        try {
                            JSONObject jSONObject2 = jSONObject.getJSONObject(str);
                            long optLong = jSONObject2.optLong("_firstShownAtMs", 0L);
                            if (optLong > 0) {
                                long j10 = currentTimeMillis - optLong;
                                if (j10 >= 7200000) {
                                    long j11 = j10 / 60000;
                                    Intrinsics.checkNotNull(str);
                                    arrayList2.add(str);
                                    return null;
                                }
                            }
                            jSONObject2.remove("_firstShownAtMs");
                            Intrinsics.checkNotNull(jSONObject2);
                            Iterator<String> keys2 = jSONObject2.keys();
                            Intrinsics.c(keys2, "keys(...)");
                            al.k a2 = al.m.a2(keys2);
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            Iterator it = ((C1208a) a2).iterator();
                            while (it.hasNext()) {
                                Object next = it.next();
                                Object obj2 = jSONObject2.get((String) next);
                                if (obj2 instanceof JSONObject) {
                                    obj2 = g.b((JSONObject) obj2);
                                } else if (obj2 instanceof JSONArray) {
                                    obj2 = g.a((JSONArray) obj2);
                                }
                                linkedHashMap.put(next, obj2);
                            }
                            return AbstractC1046a.C(linkedHashMap);
                        } catch (Exception e10) {
                            Log.w("LiveNotifStateRepo", "Skipping malformed entry for orderId=" + str, e10);
                            return null;
                        }
                    }
                }));
                if (!arrayList.isEmpty()) {
                    JSONObject d8 = d(sharedPreferences);
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        d8.remove((String) it.next());
                    }
                    sharedPreferences.edit().putString("active_orders", d8.toString()).apply();
                }
            } catch (Exception e10) {
                Log.e("LiveNotifStateRepo", "Failed to load persisted state", e10);
                emptyList = CollectionsKt.emptyList();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return emptyList;
    }

    public final synchronized void e(Context context, String orderId) {
        Intrinsics.d(orderId, "orderId");
        try {
            SharedPreferences sharedPreferences = context.getSharedPreferences("live_notification_state", 0);
            Intrinsics.c(sharedPreferences, "getSharedPreferences(...)");
            JSONObject d7 = d(sharedPreferences);
            d7.remove(orderId);
            sharedPreferences.edit().putString("active_orders", d7.toString()).apply();
        } catch (Exception e10) {
            Log.e("LiveNotifStateRepo", "Failed to remove state for orderId=".concat(orderId), e10);
        }
    }

    public final synchronized void f(Context context, d dVar, long j10) {
        try {
            SharedPreferences sharedPreferences = context.getSharedPreferences("live_notification_state", 0);
            Intrinsics.c(sharedPreferences, "getSharedPreferences(...)");
            JSONObject d7 = d(sharedPreferences);
            String str = dVar.f18851a;
            JSONObject g8 = g(dVar);
            g8.put("_firstShownAtMs", j10);
            Unit unit = Unit.INSTANCE;
            d7.put(str, g8);
            sharedPreferences.edit().putString("active_orders", d7.toString()).apply();
        } catch (Exception e10) {
            Log.e("LiveNotifStateRepo", "Failed to save state for orderId=".concat(dVar.f18851a), e10);
        }
    }
}
