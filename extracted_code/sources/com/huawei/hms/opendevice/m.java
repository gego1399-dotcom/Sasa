package com.huawei.hms.opendevice;

import android.content.Context;
import android.text.TextUtils;
import com.checkout.components.wallet.BuildConfig;
import com.huawei.hms.android.HwBuildEx;
import com.huawei.hms.android.SystemUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.utils.PackageManagerHelper;
import com.huawei.hms.utils.Util;
import io.sentry.protocol.User;
import java.util.Map;
import java.util.TimeZone;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;
import vf.AbstractC5060a;
import wf.C5111c;

/* loaded from: classes4.dex */
public class m {

    public class a extends Thread {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f34798a;

        /* renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f34799b;

        public a(Context context, String str) {
            this.f34798a = context;
            this.f34799b = str;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            if (!d.b()) {
                HMSLog.d("ReportAaidToken", "Not HW Phone.");
                return;
            }
            if (m.b(this.f34798a)) {
                return;
            }
            String a2 = com.huawei.hms.opendevice.b.a(this.f34798a);
            if (TextUtils.isEmpty(a2)) {
                HMSLog.w("ReportAaidToken", "AAID is empty.");
                return;
            }
            if (!m.d(this.f34798a, a2, this.f34799b)) {
                HMSLog.d("ReportAaidToken", "This time need not report.");
                return;
            }
            String string = ((C5111c) AbstractC5060a.c(this.f34798a)).getString("region", null);
            if (TextUtils.isEmpty(string)) {
                HMSLog.i("ReportAaidToken", "The data storage region is empty.");
                return;
            }
            String a10 = k.a(this.f34798a, "com.huawei.hms.opendevicesdk", "ROOT", null, string);
            if (TextUtils.isEmpty(a10)) {
                return;
            }
            String c2 = m.c(this.f34798a, a2, this.f34799b);
            m.b(this.f34798a, g.a(this.f34798a, a10 + "/rest/appdata/v1/aaid/report", c2, (Map<String, String>) null), a2, this.f34799b);
        }
    }

    public enum b {
        MOBILE("1"),
        PC("2"),
        TABLET("3"),
        TV("4"),
        SOUNDBOX("5"),
        GLASS("6"),
        WATCH("7"),
        VEHICLE("8"),
        OFFICE_DEVICE("9"),
        IOT_DEVICES("10"),
        HEALTHY("11"),
        ENTERTAINMENT("12"),
        TRANSPORT_DEVICES("13");


        /* renamed from: a, reason: collision with root package name */
        private String f34812a;

        b(String str) {
            this.f34812a = str;
        }

        public String a() {
            return this.f34812a;
        }
    }

    public enum c {
        IOS("ios"),
        ANDROID(BuildConfig.PLATFORM_TYPE),
        HARMONY("harmony"),
        WINDOWS("windows"),
        EMBED("embed"),
        OTHERS("others");


        /* renamed from: a, reason: collision with root package name */
        private String f34820a;

        c(String str) {
            this.f34820a = str;
        }

        public String a() {
            return this.f34820a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String c(Context context, String str, String str2) {
        try {
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("timezone", TimeZone.getDefault().getID());
            jSONObject2.put("country", SystemUtils.getLocalCountry());
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("agent_version", new PackageManagerHelper(context).getPackageVersionName("com.huawei.android.pushagent"));
            jSONObject3.put("hms_version", String.valueOf(Util.getHmsVersion(context)));
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put("dev_type", b.MOBILE.a());
            jSONObject4.put("dev_sub_type", "phone");
            jSONObject4.put("os_type", c.ANDROID.a());
            jSONObject4.put("os_version", String.valueOf(HwBuildEx.VERSION.EMUI_SDK_INT));
            jSONObject.put(User.JsonKeys.ID, UUID.randomUUID().toString());
            jSONObject.put("global", jSONObject2);
            jSONObject.put("push_agent", jSONObject3);
            jSONObject.put("hardware", jSONObject4);
            jSONObject.put("aaid", str);
            jSONObject.put("token", str2);
            jSONObject.put(HiAnalyticsConstant.BI_KEY_APP_ID, ((C5111c) AbstractC5060a.c(context)).getString("client/app_id", null));
            jSONObject.put("region", ((C5111c) AbstractC5060a.c(context)).getString("region", null));
            return jSONObject.toString();
        } catch (JSONException unused) {
            HMSLog.e("ReportAaidToken", "Catch JSONException.");
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean d(Context context, String str, String str2) {
        i a2 = i.a(context);
        if (!a2.containsKey("reportAaidAndToken")) {
            HMSLog.d("ReportAaidToken", "It hasn't been reported, this time needs report.");
            return true;
        }
        if (TextUtils.isEmpty(a2.getString("reportAaidAndToken"))) {
            HMSLog.e("ReportAaidToken", "It has been reported, but sp file is empty, this time needs report.");
            return true;
        }
        return !r4.equals(n.a(str2 + str, "SHA-256"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean b(Context context) {
        int packageVersionCode = new PackageManagerHelper(context).getPackageVersionCode("com.huawei.android.pushagent");
        HMSLog.d("ReportAaidToken", "NC version code: " + packageVersionCode);
        return (90101400 <= packageVersionCode && packageVersionCode < 100000000) || packageVersionCode >= 100001301;
    }

    public static void a(Context context, String str) {
        new a(context, str).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(Context context, String str, String str2, String str3) {
        if (TextUtils.isEmpty(str)) {
            HMSLog.e("ReportAaidToken", "Https response is empty.");
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            int optInt = jSONObject.optInt("ret", 256);
            if (optInt == 0) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(str3);
                sb2.append(str2);
                HMSLog.d("ReportAaidToken", "Report success ".concat(i.a(context).saveString("reportAaidAndToken", n.a(sb2.toString(), "SHA-256")) ? "and save success." : "but save failure."));
                return;
            }
            HMSLog.e("ReportAaidToken", "Https response body's ret code: " + optInt + ", error message: " + jSONObject.optString(RemoteMessageConst.MessageBody.MSG));
        } catch (JSONException unused) {
            HMSLog.e("ReportAaidToken", "Has JSONException.");
        } catch (Exception unused2) {
            HMSLog.e("ReportAaidToken", "Exception occur.");
        }
    }
}
