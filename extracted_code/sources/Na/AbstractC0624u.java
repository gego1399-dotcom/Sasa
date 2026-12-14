package Na;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import com.checkout.components.wallet.BuildConfig;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.huawei.hms.framework.common.hianalytics.HianalyticsBaseData;
import io.sentry.SentryBaseEvent;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import nc.C4415t;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: Na.u, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0624u {

    /* renamed from: a, reason: collision with root package name */
    public static final AtomicBoolean f10713a;

    /* renamed from: b, reason: collision with root package name */
    public static final ConcurrentLinkedQueue f10714b;

    /* renamed from: c, reason: collision with root package name */
    public static final ConcurrentHashMap f10715c;

    /* renamed from: d, reason: collision with root package name */
    public static Long f10716d;

    /* renamed from: e, reason: collision with root package name */
    public static Oa.b f10717e;

    static {
        kotlin.jvm.internal.w.f50902a.b(AbstractC0624u.class).v();
        f10713a = new AtomicBoolean(false);
        f10714b = new ConcurrentLinkedQueue();
        f10715c = new ConcurrentHashMap();
    }

    public static JSONObject a() {
        Bundle bundle = new Bundle();
        bundle.putString(SentryBaseEvent.JsonKeys.PLATFORM, BuildConfig.PLATFORM_TYPE);
        HashSet hashSet = ya.o.f58431a;
        bundle.putString(HianalyticsBaseData.SDK_VERSION, "16.2.0");
        bundle.putString("fields", "gatekeepers");
        String str = ya.v.f58450j;
        ya.v k10 = C4415t.k(null, String.format("app/%s", Arrays.copyOf(new Object[]{"mobile_sdk_gk"}, 1)), null);
        k10.f58456d = bundle;
        JSONObject jSONObject = k10.c().f58473d;
        return jSONObject == null ? new JSONObject() : jSONObject;
    }

    public static final boolean b(String name, String str, boolean z5) {
        HashMap hashMap;
        ConcurrentHashMap concurrentHashMap;
        Boolean bool;
        Intrinsics.d(name, "name");
        ArrayList<Oa.a> arrayList = null;
        c(null);
        ConcurrentHashMap concurrentHashMap2 = f10715c;
        if (concurrentHashMap2.containsKey(str)) {
            Oa.b bVar = f10717e;
            if (bVar != null && (concurrentHashMap = (ConcurrentHashMap) bVar.f11264a.get(str)) != null) {
                arrayList = new ArrayList(concurrentHashMap.size());
                Iterator it = concurrentHashMap.entrySet().iterator();
                while (it.hasNext()) {
                    arrayList.add((Oa.a) ((Map.Entry) it.next()).getValue());
                }
            }
            if (arrayList != null) {
                hashMap = new HashMap();
                for (Oa.a aVar : arrayList) {
                    hashMap.put(aVar.f11262a, Boolean.valueOf(aVar.f11263b));
                }
            } else {
                HashMap hashMap2 = new HashMap();
                JSONObject jSONObject = (JSONObject) concurrentHashMap2.get(str);
                if (jSONObject == null) {
                    jSONObject = new JSONObject();
                }
                Iterator<String> keys = jSONObject.keys();
                while (keys.hasNext()) {
                    String key = keys.next();
                    Intrinsics.c(key, "key");
                    hashMap2.put(key, Boolean.valueOf(jSONObject.optBoolean(key)));
                }
                Oa.b bVar2 = f10717e;
                if (bVar2 == null) {
                    bVar2 = new Oa.b(0);
                }
                ArrayList arrayList2 = new ArrayList(hashMap2.size());
                for (Map.Entry entry : hashMap2.entrySet()) {
                    arrayList2.add(new Oa.a((String) entry.getKey(), ((Boolean) entry.getValue()).booleanValue()));
                }
                ConcurrentHashMap concurrentHashMap3 = new ConcurrentHashMap();
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    Oa.a aVar2 = (Oa.a) it2.next();
                    concurrentHashMap3.put(aVar2.f11262a, aVar2);
                }
                bVar2.f11264a.put(str, concurrentHashMap3);
                f10717e = bVar2;
                hashMap = hashMap2;
            }
        } else {
            hashMap = new HashMap();
        }
        return (hashMap.containsKey(name) && (bool = (Boolean) hashMap.get(name)) != null) ? bool.booleanValue() : z5;
    }

    public static final synchronized void c(r rVar) {
        synchronized (AbstractC0624u.class) {
            if (rVar != null) {
                try {
                    f10714b.add(rVar);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            String b7 = ya.o.b();
            Long l10 = f10716d;
            if (l10 != null && System.currentTimeMillis() - l10.longValue() < 3600000 && f10715c.containsKey(b7)) {
                e();
                return;
            }
            Context a2 = ya.o.a();
            String format = String.format("com.facebook.internal.APP_GATEKEEPERS.%s", Arrays.copyOf(new Object[]{b7}, 1));
            JSONObject jSONObject = null;
            String string = a2.getSharedPreferences("com.facebook.internal.preferences.APP_GATEKEEPERS", 0).getString(format, null);
            if (!P4.y.l0(string)) {
                try {
                    jSONObject = new JSONObject(string);
                } catch (JSONException unused) {
                    HashSet hashSet = ya.o.f58431a;
                }
                if (jSONObject != null) {
                    d(b7, jSONObject);
                }
            }
            Executor c2 = ya.o.c();
            if (f10713a.compareAndSet(false, true)) {
                c2.execute(new RunnableC0623t(b7, a2, format));
            }
        }
    }

    public static final synchronized JSONObject d(String str, JSONObject jSONObject) {
        JSONObject jSONObject2;
        synchronized (AbstractC0624u.class) {
            try {
                jSONObject2 = (JSONObject) f10715c.get(str);
                if (jSONObject2 == null) {
                    jSONObject2 = new JSONObject();
                }
                JSONArray optJSONArray = jSONObject.optJSONArray("data");
                int i10 = 0;
                JSONObject optJSONObject = optJSONArray == null ? null : optJSONArray.optJSONObject(0);
                if (optJSONObject == null) {
                    optJSONObject = new JSONObject();
                }
                JSONArray optJSONArray2 = optJSONObject.optJSONArray("gatekeepers");
                if (optJSONArray2 == null) {
                    optJSONArray2 = new JSONArray();
                }
                int length = optJSONArray2.length();
                if (length > 0) {
                    while (true) {
                        int i11 = i10 + 1;
                        try {
                            JSONObject jSONObject3 = optJSONArray2.getJSONObject(i10);
                            jSONObject2.put(jSONObject3.getString("key"), jSONObject3.getBoolean(AppMeasurementSdk.ConditionalUserProperty.VALUE));
                        } catch (JSONException unused) {
                            HashSet hashSet = ya.o.f58431a;
                        }
                        if (i11 >= length) {
                            break;
                        }
                        i10 = i11;
                    }
                }
                f10715c.put(str, jSONObject2);
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return jSONObject2;
    }

    public static void e() {
        Handler handler = new Handler(Looper.getMainLooper());
        while (true) {
            ConcurrentLinkedQueue concurrentLinkedQueue = f10714b;
            if (concurrentLinkedQueue.isEmpty()) {
                return;
            }
            r rVar = (r) concurrentLinkedQueue.poll();
            if (rVar != null) {
                handler.post(new A2.a(5, rVar));
            }
        }
    }
}
