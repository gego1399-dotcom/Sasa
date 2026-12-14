package ya;

import Na.C0607c;
import Na.C0626w;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import androidx.room.I;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.HashSet;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import nc.C4415t;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public abstract class E {

    /* renamed from: a, reason: collision with root package name */
    public static final AtomicBoolean f58379a = new AtomicBoolean(false);

    /* renamed from: b, reason: collision with root package name */
    public static final AtomicBoolean f58380b = new AtomicBoolean(false);

    /* renamed from: c, reason: collision with root package name */
    public static final D f58381c;

    /* renamed from: d, reason: collision with root package name */
    public static final D f58382d;

    /* renamed from: e, reason: collision with root package name */
    public static final D f58383e;

    /* renamed from: f, reason: collision with root package name */
    public static final D f58384f;

    /* renamed from: g, reason: collision with root package name */
    public static final D f58385g;

    /* renamed from: h, reason: collision with root package name */
    public static SharedPreferences f58386h;

    static {
        D d7 = new D();
        d7.f58375a = true;
        d7.f58376b = "com.facebook.sdk.AutoInitEnabled";
        f58381c = d7;
        D d8 = new D();
        d8.f58375a = true;
        d8.f58376b = "com.facebook.sdk.AutoLogAppEventsEnabled";
        f58382d = d8;
        D d10 = new D();
        d10.f58375a = true;
        d10.f58376b = "com.facebook.sdk.AdvertiserIDCollectionEnabled";
        f58383e = d10;
        D d11 = new D();
        d11.f58375a = false;
        d11.f58376b = "auto_event_setup_enabled";
        f58384f = d11;
        D d12 = new D();
        d12.f58375a = true;
        d12.f58376b = "com.facebook.sdk.MonitorEnabled";
        f58385g = d12;
    }

    public static final boolean a() {
        c();
        return f58382d.a();
    }

    public static void b() {
        D d7 = f58384f;
        e(d7);
        final long currentTimeMillis = System.currentTimeMillis();
        if (d7.f58377c == null || currentTimeMillis - d7.f58378d >= 604800000) {
            d7.f58377c = null;
            d7.f58378d = 0L;
            if (f58380b.compareAndSet(false, true)) {
                o.c().execute(new Runnable() { // from class: ya.C
                    @Override // java.lang.Runnable
                    public final void run() {
                        if (E.f58383e.a()) {
                            Na.z zVar = Na.z.f10739a;
                            C0626w f6 = Na.z.f(o.b(), false);
                            if (f6 != null && f6.f10726g) {
                                C0607c g12 = I.g1(o.a());
                                String a2 = (g12 == null || g12.a() == null) ? null : g12.a();
                                if (a2 != null) {
                                    Bundle bundle = new Bundle();
                                    bundle.putString("advertiser_id", a2);
                                    bundle.putString("fields", "auto_event_setup_enabled");
                                    String str = v.f58450j;
                                    v k10 = C4415t.k(null, "app", null);
                                    k10.f58456d = bundle;
                                    JSONObject jSONObject = k10.c().f58471b;
                                    if (jSONObject != null) {
                                        D d8 = E.f58384f;
                                        d8.f58377c = Boolean.valueOf(jSONObject.optBoolean("auto_event_setup_enabled", false));
                                        d8.f58378d = currentTimeMillis;
                                        E.f(d8);
                                    }
                                }
                            }
                        }
                        E.f58380b.set(false);
                    }
                });
            }
        }
    }

    public static void c() {
        if (o.n.get()) {
            AtomicBoolean atomicBoolean = f58379a;
            int i10 = 0;
            if (atomicBoolean.compareAndSet(false, true)) {
                SharedPreferences sharedPreferences = o.a().getSharedPreferences("com.facebook.sdk.USER_SETTINGS", 0);
                Intrinsics.c(sharedPreferences, "FacebookSdk.getApplicationContext()\n            .getSharedPreferences(USER_SETTINGS, Context.MODE_PRIVATE)");
                f58386h = sharedPreferences;
                D d7 = f58382d;
                D d8 = f58381c;
                D d10 = f58383e;
                D[] dArr = {d7, d10, d8};
                while (i10 < 3) {
                    D d11 = dArr[i10];
                    i10++;
                    if (d11 == f58384f) {
                        b();
                    } else {
                        Boolean bool = d11.f58377c;
                        String str = d11.f58376b;
                        if (bool == null) {
                            e(d11);
                            if (d11.f58377c != null) {
                                continue;
                            } else {
                                if (!atomicBoolean.get()) {
                                    throw new p("The UserSettingManager has not been initialized successfully");
                                }
                                try {
                                    Context a2 = o.a();
                                    ApplicationInfo applicationInfo = a2.getPackageManager().getApplicationInfo(a2.getPackageName(), 128);
                                    Intrinsics.c(applicationInfo, "ctx.packageManager.getApplicationInfo(ctx.packageName, PackageManager.GET_META_DATA)");
                                    Bundle bundle = applicationInfo.metaData;
                                    if (bundle != null && bundle.containsKey(str)) {
                                        d11.f58377c = Boolean.valueOf(applicationInfo.metaData.getBoolean(str, d11.f58375a));
                                    }
                                } catch (PackageManager.NameNotFoundException unused) {
                                    HashSet hashSet = o.f58431a;
                                }
                            }
                        } else {
                            f(d11);
                        }
                    }
                }
                b();
                try {
                    Context a10 = o.a();
                    ApplicationInfo applicationInfo2 = a10.getPackageManager().getApplicationInfo(a10.getPackageName(), 128);
                    Intrinsics.c(applicationInfo2, "ctx.packageManager.getApplicationInfo(ctx.packageName, PackageManager.GET_META_DATA)");
                    Bundle bundle2 = applicationInfo2.metaData;
                    if (bundle2 != null) {
                        if (!bundle2.containsKey("com.facebook.sdk.AutoLogAppEventsEnabled")) {
                            Log.w("ya.E", "Please set a value for AutoLogAppEventsEnabled. Set the flag to TRUE if you want to collect app install, app launch and in-app purchase events automatically. To request user consent before collecting data, set the flag value to FALSE, then change to TRUE once user consent is received. Learn more: https://developers.facebook.com/docs/app-events/getting-started-app-events-android#disable-auto-events.");
                        }
                        if (!applicationInfo2.metaData.containsKey("com.facebook.sdk.AdvertiserIDCollectionEnabled")) {
                            Log.w("ya.E", "You haven't set a value for AdvertiserIDCollectionEnabled. Set the flag to TRUE if you want to collect Advertiser ID for better advertising and analytics results. To request user consent before collecting data, set the flag value to FALSE, then change to TRUE once user consent is received. Learn more: https://developers.facebook.com/docs/app-events/getting-started-app-events-android#disable-auto-events.");
                        }
                        c();
                        if (!d10.a()) {
                            Log.w("ya.E", "The value for AdvertiserIDCollectionEnabled is currently set to FALSE so you're sending app events without collecting Advertiser ID. This can affect the quality of your advertising and analytics results.");
                        }
                    }
                } catch (PackageManager.NameNotFoundException unused2) {
                }
                d();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00cd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void d() {
        /*
            Method dump skipped, instructions count: 250
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ya.E.d():void");
    }

    public static void e(D d7) {
        String str = "";
        if (!f58379a.get()) {
            throw new p("The UserSettingManager has not been initialized successfully");
        }
        try {
            SharedPreferences sharedPreferences = f58386h;
            if (sharedPreferences == null) {
                Intrinsics.k("userSettingPref");
                throw null;
            }
            String string = sharedPreferences.getString(d7.f58376b, "");
            if (string != null) {
                str = string;
            }
            if (str.length() > 0) {
                JSONObject jSONObject = new JSONObject(str);
                d7.f58377c = Boolean.valueOf(jSONObject.getBoolean(AppMeasurementSdk.ConditionalUserProperty.VALUE));
                d7.f58378d = jSONObject.getLong("last_timestamp");
            }
        } catch (JSONException unused) {
            HashSet hashSet = o.f58431a;
        }
    }

    public static void f(D d7) {
        if (!f58379a.get()) {
            throw new p("The UserSettingManager has not been initialized successfully");
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(AppMeasurementSdk.ConditionalUserProperty.VALUE, d7.f58377c);
            jSONObject.put("last_timestamp", d7.f58378d);
            SharedPreferences sharedPreferences = f58386h;
            if (sharedPreferences == null) {
                Intrinsics.k("userSettingPref");
                throw null;
            }
            sharedPreferences.edit().putString(d7.f58376b, jSONObject.toString()).apply();
            d();
        } catch (Exception unused) {
            HashSet hashSet = o.f58431a;
        }
    }
}
