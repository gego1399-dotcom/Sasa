package io.sentry.hints;

import Bd.m;
import Hh.C;
import Id.v;
import Na.C0617m;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.util.Log;
import com.google.android.gms.internal.measurement.C2226l1;
import com.google.android.gms.internal.measurement.C2246n1;
import com.google.android.gms.internal.measurement.C2315u1;
import com.google.android.gms.internal.measurement.C2355y1;
import com.google.android.gms.internal.measurement.X1;
import com.google.android.gms.internal.measurement.Z1;
import com.google.firebase.analytics.connector.AnalyticsConnector;
import com.google.firebase.analytics.connector.internal.AnalyticsConnectorRegistrar;
import com.google.gson.internal.LinkedTreeMap;
import com.google.gson.internal.n;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.oppwa.mobile.connect.BuildConfig;
import f4.InterfaceC3273c;
import java.security.Provider;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import javax.crypto.Cipher;
import kotlin.Pair;
import kotlin.collections.y;
import nc.AbstractC4427z;
import nc.InterfaceC4410q;
import org.json.JSONArray;
import org.json.JSONObject;
import t2.InterfaceC4844b;

/* loaded from: classes.dex */
public class j implements m, Id.e, Wd.e, InterfaceC4844b, n, InterfaceC3273c, InterfaceC4410q {

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ j f49124b = new j(2);

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ j f49125c = new j(15);

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ j f49126d = new j(16);

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ j f49127e = new j(17);

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ j f49128f = new j(18);

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ j f49129g = new j(19);

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ j f49130h = new j(20);

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ j f49131i = new j(21);

    /* renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ j f49132j = new j(22);

    /* renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ j f49133k = new j(23);

    /* renamed from: l, reason: collision with root package name */
    public static final /* synthetic */ j f49134l = new j(24);
    public static final /* synthetic */ j m = new j(25);
    public static final /* synthetic */ j n = new j(26);

    /* renamed from: o, reason: collision with root package name */
    public static final /* synthetic */ j f49135o = new j(27);

    /* renamed from: p, reason: collision with root package name */
    public static final /* synthetic */ j f49136p = new j(28);

    /* renamed from: q, reason: collision with root package name */
    public static final /* synthetic */ j f49137q = new j(29);

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f49138a;

    public /* synthetic */ j(int i10) {
        this.f49138a = i10;
    }

    public static C0617m f() {
        return new C0617m(null, y.p(new Pair(2, null), new Pair(4, null), new Pair(9, null), new Pair(17, null), new Pair(341, null)), y.p(new Pair(102, null), new Pair(190, null), new Pair(412, null)), null, null, null);
    }

    public static HashMap j(JSONObject jSONObject) {
        int optInt;
        HashSet hashSet;
        JSONArray optJSONArray = jSONObject.optJSONArray("items");
        if (optJSONArray == null || optJSONArray.length() == 0) {
            return null;
        }
        HashMap hashMap = new HashMap();
        int length = optJSONArray.length();
        if (length > 0) {
            int i10 = 0;
            while (true) {
                int i11 = i10 + 1;
                JSONObject optJSONObject = optJSONArray.optJSONObject(i10);
                if (optJSONObject != null && (optInt = optJSONObject.optInt("code")) != 0) {
                    JSONArray optJSONArray2 = optJSONObject.optJSONArray("subcodes");
                    if (optJSONArray2 == null || optJSONArray2.length() <= 0) {
                        hashSet = null;
                    } else {
                        hashSet = new HashSet();
                        int length2 = optJSONArray2.length();
                        if (length2 > 0) {
                            int i12 = 0;
                            while (true) {
                                int i13 = i12 + 1;
                                int optInt2 = optJSONArray2.optInt(i12);
                                if (optInt2 != 0) {
                                    hashSet.add(Integer.valueOf(optInt2));
                                }
                                if (i13 >= length2) {
                                    break;
                                }
                                i12 = i13;
                            }
                        }
                    }
                    hashMap.put(Integer.valueOf(optInt), hashSet);
                }
                if (i11 >= length) {
                    break;
                }
                i10 = i11;
            }
        }
        return hashMap;
    }

    @Override // Wd.e
    public Wd.c a(x5.f fVar, JSONObject jSONObject) {
        jSONObject.optInt("settings_version", 0);
        int optInt = jSONObject.optInt("cache_duration", 3600);
        double optDouble = jSONObject.optDouble("on_demand_upload_rate_per_minute", 10.0d);
        double optDouble2 = jSONObject.optDouble("on_demand_backoff_base", 1.2d);
        int optInt2 = jSONObject.optInt("on_demand_backoff_step_duration_seconds", 60);
        C c2 = jSONObject.has("session") ? new C(jSONObject.getJSONObject("session").optInt("max_custom_exception_events", 8)) : new C(new JSONObject().optInt("max_custom_exception_events", 8));
        JSONObject jSONObject2 = jSONObject.getJSONObject("features");
        return new Wd.c(jSONObject.has("expires_at") ? jSONObject.optLong("expires_at") : (optInt * 1000) + System.currentTimeMillis(), c2, new Wd.b(jSONObject2.optBoolean("collect_reports", true), jSONObject2.optBoolean("collect_anrs", false), jSONObject2.optBoolean("collect_build_ids", false)), optDouble, optDouble2, optInt2);
    }

    @Override // nc.InterfaceC4410q
    public Object b() {
        switch (this.f49138a) {
            case 15:
                return new Boolean(((Boolean) C2315u1.f30442a.get()).booleanValue());
            case 16:
                List list = AbstractC4427z.f52944a;
                C2226l1.f30300b.get();
                return (Long) C2246n1.f30329a.l0(1, 3600000L, "measurement.app_uninstalled_additional_ad_id_cache_time").get();
            case 17:
                List list2 = AbstractC4427z.f52944a;
                return C2355y1.c();
            case 18:
                List list3 = AbstractC4427z.f52944a;
                C2226l1.f30300b.get();
                return Integer.valueOf((int) ((Long) C2246n1.f30329a.l0(20, 100000L, "measurement.store.max_stored_events_per_app").get()).longValue());
            case 19:
                List list4 = AbstractC4427z.f52944a;
                C2226l1.f30300b.get();
                return (Long) C2246n1.f30329a.l0(51, 600000L, "measurement.sgtm.upload.retry_interval").get();
            case 20:
                List list5 = AbstractC4427z.f52944a;
                C2226l1.f30300b.get();
                return Integer.valueOf((int) ((Long) C2246n1.f30329a.l0(42, 10L, "measurement.sgtm.batch.retry_max_count").get()).longValue());
            case 21:
                List list6 = AbstractC4427z.f52944a;
                C2226l1.f30300b.get();
                return (Long) C2246n1.f30329a.l0(48, 600000L, "measurement.sgtm.upload.min_delay_after_background").get();
            case 22:
                List list7 = AbstractC4427z.f52944a;
                C2226l1.f30300b.get();
                return (Long) C2246n1.f30329a.l0(65, 3600000L, "measurement.upload.interval").get();
            case 23:
                List list8 = AbstractC4427z.f52944a;
                C2226l1.f30300b.get();
                return (Long) C2246n1.f30329a.l0(53, 86400000L, "measurement.upload.stale_data_deletion_interval").get();
            case BuildConfig.MIN_SDK_VERSION /* 24 */:
                List list9 = AbstractC4427z.f52944a;
                C2226l1.f30300b.get();
                return Integer.valueOf((int) ((Long) C2246n1.f30329a.l0(76, 6L, "measurement.upload.retry_count").get()).longValue());
            case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                List list10 = AbstractC4427z.f52944a;
                C2226l1.f30300b.get();
                return (Long) C2246n1.f30329a.l0(36, 5000L, "measurement.service_client.idle_disconnect_millis").get();
            case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                List list11 = AbstractC4427z.f52944a;
                X1.f30074b.get();
                return (Long) Z1.f30114a.l0(4, -1L, "measurement.test.long_flag").get();
            case AvailableCode.USER_IGNORE_PREVIOUS_POPUP /* 27 */:
                List list12 = AbstractC4427z.f52944a;
                C2226l1.f30300b.get();
                return Integer.valueOf((int) ((Long) C2246n1.f30329a.l0(23, 27L, "measurement.upload.max_item_scoped_custom_parameters").get()).longValue());
            case AvailableCode.APP_IS_BACKGROUND_OR_LOCKED /* 28 */:
                List list13 = AbstractC4427z.f52944a;
                C2226l1.f30300b.get();
                return Integer.valueOf((int) ((Long) C2246n1.f30329a.l0(67, 100L, "measurement.upload.max_bundles").get()).longValue());
            default:
                List list14 = AbstractC4427z.f52944a;
                C2226l1.f30300b.get();
                return (String) C2246n1.f30329a.m0(58, "measurement.rb.attribution.uri_path", "privacy-sandbox/register-app-conversion").get();
        }
    }

    @Override // Bd.m
    public Object c(String str, Provider provider) {
        return provider == null ? Cipher.getInstance(str) : Cipher.getInstance(str, provider);
    }

    @Override // f4.InterfaceC3273c
    public void d(int i10, Object obj) {
        String str;
        switch (i10) {
            case 1:
                str = "RESULT_INSTALL_SUCCESS";
                break;
            case 2:
                str = "RESULT_ALREADY_INSTALLED";
                break;
            case 3:
                str = "RESULT_UNSUPPORTED_ART_VERSION";
                break;
            case 4:
                str = "RESULT_NOT_WRITABLE";
                break;
            case 5:
                str = "RESULT_DESIRED_FORMAT_UNSUPPORTED";
                break;
            case 6:
                str = "RESULT_BASELINE_PROFILE_NOT_FOUND";
                break;
            case 7:
                str = "RESULT_IO_EXCEPTION";
                break;
            case 8:
                str = "RESULT_PARSE_EXCEPTION";
                break;
            case 9:
            default:
                str = "";
                break;
            case 10:
                str = "RESULT_INSTALL_SKIP_FILE_SUCCESS";
                break;
            case 11:
                str = "RESULT_DELETE_SKIP_FILE_SUCCESS";
                break;
        }
        if (i10 == 6 || i10 == 7 || i10 == 8) {
            Log.e("ProfileInstaller", str, (Throwable) obj);
        }
    }

    public synchronized C0617m e() {
        C0617m c0617m;
        try {
            if (C0617m.f10671e == null) {
                C0617m.f10671e = f();
            }
            c0617m = C0617m.f10671e;
            if (c0617m == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.facebook.internal.FacebookRequestErrorClassification");
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return c0617m;
    }

    @Override // Id.e
    public /* synthetic */ Object g(v vVar) {
        AnalyticsConnector lambda$getComponents$0;
        lambda$getComponents$0 = AnalyticsConnectorRegistrar.lambda$getComponents$0(vVar);
        return lambda$getComponents$0;
    }

    @Override // com.google.gson.internal.n
    public Object h() {
        return new LinkedTreeMap();
    }

    public Signature[] i(PackageManager packageManager, String str) {
        return packageManager.getPackageInfo(str, 64).signatures;
    }
}
