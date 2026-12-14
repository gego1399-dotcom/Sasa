package Na;

import B.Z0;
import Rd.A0;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.net.Uri;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: Na.i, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC0613i {

    /* renamed from: a, reason: collision with root package name */
    public static final String[] f10665a = {"com.android.chrome", "com.chrome.beta", "com.chrome.dev"};

    public static Z0 a(int i10) {
        Z0 z02 = new Z0();
        z02.f1104a = i10;
        return z02;
    }

    public static Z0 b() {
        Z0 z02 = new Z0();
        z02.f1104a = -1;
        return z02;
    }

    public static final String c() {
        Context a2 = ya.o.a();
        List<ResolveInfo> queryIntentServices = a2.getPackageManager().queryIntentServices(new Intent("android.support.customtabs.action.CustomTabsService"), 0);
        Intrinsics.c(queryIntentServices, "context.packageManager.queryIntentServices(serviceIntent, 0)");
        HashSet d02 = ArraysKt.d0(f10665a);
        Iterator<ResolveInfo> it = queryIntentServices.iterator();
        while (it.hasNext()) {
            ServiceInfo serviceInfo = it.next().serviceInfo;
            if (serviceInfo != null && d02.contains(serviceInfo.packageName)) {
                return serviceInfo.packageName;
            }
        }
        return null;
    }

    public static final String d(String developerDefinedRedirectURI) {
        Intrinsics.d(developerDefinedRedirectURI, "developerDefinedRedirectURI");
        return A0.z(ya.o.a(), developerDefinedRedirectURI) ? developerDefinedRedirectURI : A0.z(ya.o.a(), Intrinsics.j(ya.o.a().getPackageName(), "fbconnect://cct.")) ? Intrinsics.j(ya.o.a().getPackageName(), "fbconnect://cct.") : "";
    }

    public static C0625v e(JSONObject jSONObject) {
        String dialogNameWithFeature = jSONObject.optString("name");
        if (P4.y.l0(dialogNameWithFeature)) {
            return null;
        }
        Intrinsics.c(dialogNameWithFeature, "dialogNameWithFeature");
        int i10 = 0;
        List Q12 = StringsKt.Q1(dialogNameWithFeature, new String[]{HiAnalyticsConstant.REPORT_VAL_SEPARATOR}, 0, 6);
        if (Q12.size() != 2) {
            return null;
        }
        String str = (String) CollectionsKt.J(Q12);
        String str2 = (String) CollectionsKt.V(Q12);
        if (P4.y.l0(str) || P4.y.l0(str2)) {
            return null;
        }
        String optString = jSONObject.optString("url");
        if (!P4.y.l0(optString)) {
            Uri.parse(optString);
        }
        JSONArray optJSONArray = jSONObject.optJSONArray("versions");
        if (optJSONArray != null) {
            int length = optJSONArray.length();
            int[] iArr = new int[length];
            if (length > 0) {
                while (true) {
                    int i11 = i10 + 1;
                    int i12 = -1;
                    int optInt = optJSONArray.optInt(i10, -1);
                    if (optInt == -1) {
                        String versionString = optJSONArray.optString(i10);
                        if (!P4.y.l0(versionString)) {
                            try {
                                Intrinsics.c(versionString, "versionString");
                                i12 = Integer.parseInt(versionString);
                            } catch (NumberFormatException unused) {
                                HashSet hashSet = ya.o.f58431a;
                            }
                            optInt = i12;
                        }
                    }
                    iArr[i10] = optInt;
                    if (i11 >= length) {
                        break;
                    }
                    i10 = i11;
                }
            }
        }
        return new C0625v(str, str2);
    }
}
