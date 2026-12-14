package Na;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import nc.C4415t;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class z {

    /* renamed from: a, reason: collision with root package name */
    public static final z f10739a = new z();

    /* renamed from: b, reason: collision with root package name */
    public static final List f10740b = CollectionsKt.listOf("supports_implicit_sdk_logging", "gdpv4_nux_content", "gdpv4_nux_enabled", "android_dialog_configs", "android_sdk_error_categories", "app_events_session_timeout", "app_events_feature_bitmask", "auto_event_mapping_android", "seamless_login", "smart_login_bookmark_icon_url", "smart_login_menu_icon_url", "restrictive_data_filter_params", "aam_rules", "suggested_events_setting", "protected_mode_rules");

    /* renamed from: c, reason: collision with root package name */
    public static final ConcurrentHashMap f10741c = new ConcurrentHashMap();

    /* renamed from: d, reason: collision with root package name */
    public static final AtomicReference f10742d = new AtomicReference(EnumC0628y.f10734a);

    /* renamed from: e, reason: collision with root package name */
    public static final ConcurrentLinkedQueue f10743e = new ConcurrentLinkedQueue();

    /* renamed from: f, reason: collision with root package name */
    public static boolean f10744f;

    public static JSONObject a() {
        Bundle bundle = new Bundle();
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(f10740b);
        bundle.putString("fields", TextUtils.join(",", arrayList));
        String str = ya.v.f58450j;
        ya.v k10 = C4415t.k(null, "app", null);
        k10.f58461i = true;
        k10.f58456d = bundle;
        JSONObject jSONObject = k10.c().f58473d;
        return jSONObject == null ? new JSONObject() : jSONObject;
    }

    public static final C0626w b(String str) {
        return (C0626w) f10741c.get(str);
    }

    public static final void c() {
        Context a2 = ya.o.a();
        String b7 = ya.o.b();
        boolean l02 = P4.y.l0(b7);
        EnumC0628y enumC0628y = EnumC0628y.f10737d;
        z zVar = f10739a;
        AtomicReference atomicReference = f10742d;
        if (l02) {
            atomicReference.set(enumC0628y);
            zVar.e();
            return;
        }
        if (f10741c.containsKey(b7)) {
            atomicReference.set(EnumC0628y.f10736c);
            zVar.e();
            return;
        }
        while (true) {
            EnumC0628y enumC0628y2 = EnumC0628y.f10734a;
            EnumC0628y enumC0628y3 = EnumC0628y.f10735b;
            if (atomicReference.compareAndSet(enumC0628y2, enumC0628y3)) {
                break;
            }
            if (atomicReference.get() != enumC0628y2) {
                while (!atomicReference.compareAndSet(enumC0628y, enumC0628y3)) {
                    if (atomicReference.get() != enumC0628y) {
                        zVar.e();
                        return;
                    }
                }
            }
        }
        ya.o.c().execute(new RunnableC0623t(a2, String.format("com.facebook.internal.APP_SETTINGS.%s", Arrays.copyOf(new Object[]{b7}, 1)), b7));
    }

    public static C0626w d(String applicationId, JSONObject jSONObject) {
        HashMap hashMap;
        HashMap hashMap2;
        HashMap hashMap3;
        String str;
        String str2;
        String str3;
        C0617m c0617m;
        String optString;
        JSONArray optJSONArray;
        int length;
        Intrinsics.d(applicationId, "applicationId");
        JSONArray optJSONArray2 = jSONObject.optJSONArray("android_sdk_error_categories");
        if (optJSONArray2 == null) {
            c0617m = null;
        } else {
            int length2 = optJSONArray2.length();
            if (length2 > 0) {
                HashMap hashMap4 = null;
                HashMap hashMap5 = null;
                HashMap hashMap6 = null;
                String str4 = null;
                String str5 = null;
                String str6 = null;
                int i10 = 0;
                while (true) {
                    int i11 = i10 + 1;
                    JSONObject optJSONObject = optJSONArray2.optJSONObject(i10);
                    if (optJSONObject != null && (optString = optJSONObject.optString("name")) != null) {
                        if (optString.equalsIgnoreCase("other")) {
                            str4 = optJSONObject.optString("recovery_message", null);
                            hashMap4 = io.sentry.hints.j.j(optJSONObject);
                        } else if (optString.equalsIgnoreCase("transient")) {
                            str5 = optJSONObject.optString("recovery_message", null);
                            hashMap5 = io.sentry.hints.j.j(optJSONObject);
                        } else if (optString.equalsIgnoreCase("login_recoverable")) {
                            str6 = optJSONObject.optString("recovery_message", null);
                            hashMap6 = io.sentry.hints.j.j(optJSONObject);
                        }
                    }
                    if (i11 >= length2) {
                        break;
                    }
                    i10 = i11;
                }
                hashMap = hashMap4;
                hashMap2 = hashMap5;
                hashMap3 = hashMap6;
                str = str4;
                str2 = str5;
                str3 = str6;
            } else {
                hashMap = null;
                hashMap2 = null;
                hashMap3 = null;
                str = null;
                str2 = null;
                str3 = null;
            }
            c0617m = new C0617m(hashMap, hashMap2, hashMap3, str, str2, str3);
        }
        if (c0617m == null) {
            c0617m = C0617m.f10670d.e();
        }
        C0617m c0617m2 = c0617m;
        int optInt = jSONObject.optInt("app_events_feature_bitmask", 0);
        boolean z5 = (optInt & 8) != 0;
        boolean z6 = (optInt & 16) != 0;
        boolean z10 = (optInt & 32) != 0;
        JSONArray optJSONArray3 = jSONObject.optJSONArray("auto_event_mapping_android");
        if (optJSONArray3 != null && Intrinsics.areEqual(null, Boolean.TRUE)) {
            com.bumptech.glide.d.J(optJSONArray3.toString());
        }
        int i12 = 0;
        boolean optBoolean = jSONObject.optBoolean("supports_implicit_sdk_logging", false);
        String optString2 = jSONObject.optString("gdpv4_nux_content", "");
        Intrinsics.c(optString2, "settingsJSON.optString(APP_SETTING_NUX_CONTENT, \"\")");
        jSONObject.optBoolean("gdpv4_nux_enabled", false);
        int optInt2 = jSONObject.optInt("app_events_session_timeout", 60);
        EnumSet enumSet = K.f10613b;
        long optLong = jSONObject.optLong("seamless_login");
        EnumSet result = EnumSet.noneOf(K.class);
        Iterator it = K.f10613b.iterator();
        while (it.hasNext()) {
            K k10 = (K) it.next();
            if ((k10.f10617a & optLong) != 0) {
                result.add(k10);
            }
        }
        Intrinsics.c(result, "result");
        JSONObject optJSONObject2 = jSONObject.optJSONObject("android_dialog_configs");
        HashMap hashMap7 = new HashMap();
        if (optJSONObject2 != null && (optJSONArray = optJSONObject2.optJSONArray("data")) != null && (length = optJSONArray.length()) > 0) {
            while (true) {
                int i13 = i12 + 1;
                JSONObject optJSONObject3 = optJSONArray.optJSONObject(i12);
                Intrinsics.c(optJSONObject3, "dialogConfigData.optJSONObject(i)");
                C0625v e10 = AbstractC0613i.e(optJSONObject3);
                if (e10 != null) {
                    String c2 = e10.c();
                    Map map = (Map) hashMap7.get(c2);
                    if (map == null) {
                        map = new HashMap();
                        hashMap7.put(c2, map);
                    }
                    map.put(e10.d(), e10);
                }
                if (i13 >= length) {
                    break;
                }
                i12 = i13;
            }
        }
        String optString3 = jSONObject.optString("smart_login_bookmark_icon_url");
        Intrinsics.c(optString3, "settingsJSON.optString(SMART_LOGIN_BOOKMARK_ICON_URL)");
        String optString4 = jSONObject.optString("smart_login_menu_icon_url");
        Intrinsics.c(optString4, "settingsJSON.optString(SMART_LOGIN_MENU_ICON_URL)");
        String optString5 = jSONObject.optString("sdk_update_message");
        Intrinsics.c(optString5, "settingsJSON.optString(SDK_UPDATE_MESSAGE)");
        String optString6 = jSONObject.optString("aam_rules");
        String optString7 = jSONObject.optString("suggested_events_setting");
        String optString8 = jSONObject.optString("restrictive_data_filter_params");
        JSONObject optJSONObject4 = jSONObject.optJSONObject("protected_mode_rules");
        JSONArray optJSONArray4 = optJSONObject4 != null ? optJSONObject4.optJSONArray("standard_params") : null;
        JSONObject optJSONObject5 = jSONObject.optJSONObject("protected_mode_rules");
        C0626w c0626w = new C0626w(optBoolean, optString2, optInt2, result, hashMap7, z5, c0617m2, optString3, optString4, z6, z10, optJSONArray3, optString5, optString6, optString7, optString8, optJSONArray4, optJSONObject5 != null ? optJSONObject5.optJSONArray("maca_rules") : null);
        f10741c.put(applicationId, c0626w);
        return c0626w;
    }

    public static final C0626w f(String applicationId, boolean z5) {
        Intrinsics.d(applicationId, "applicationId");
        if (!z5) {
            ConcurrentHashMap concurrentHashMap = f10741c;
            if (concurrentHashMap.containsKey(applicationId)) {
                return (C0626w) concurrentHashMap.get(applicationId);
            }
        }
        C0626w d7 = d(applicationId, a());
        if (Intrinsics.areEqual(applicationId, ya.o.b())) {
            f10742d.set(EnumC0628y.f10736c);
            f10739a.e();
        }
        return d7;
    }

    public final synchronized void e() {
        EnumC0628y enumC0628y = (EnumC0628y) f10742d.get();
        if (EnumC0628y.f10734a != enumC0628y && EnumC0628y.f10735b != enumC0628y) {
            C0626w c0626w = (C0626w) f10741c.get(ya.o.b());
            Handler handler = new Handler(Looper.getMainLooper());
            if (EnumC0628y.f10737d == enumC0628y) {
                while (true) {
                    ConcurrentLinkedQueue concurrentLinkedQueue = f10743e;
                    if (concurrentLinkedQueue.isEmpty()) {
                        return;
                    } else {
                        handler.post(new RunnableC0627x((za.k) concurrentLinkedQueue.poll()));
                    }
                }
            } else {
                while (true) {
                    ConcurrentLinkedQueue concurrentLinkedQueue2 = f10743e;
                    if (concurrentLinkedQueue2.isEmpty()) {
                        return;
                    } else {
                        handler.post(new RunnableC0627x((za.k) concurrentLinkedQueue2.poll(), c0626w));
                    }
                }
            }
        }
    }
}
