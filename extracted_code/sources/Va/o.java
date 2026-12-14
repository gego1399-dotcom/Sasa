package Va;

import android.content.Context;
import android.os.Bundle;
import com.huawei.hms.push.AttributionReporter;
import java.util.ArrayList;
import java.util.concurrent.ScheduledExecutorService;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class o {

    /* renamed from: a, reason: collision with root package name */
    public static final o f16972a = new o();

    /* renamed from: b, reason: collision with root package name */
    public static l f16973b;

    public static final com.google.android.gms.auth.api.signin.internal.i a(JSONObject jSONObject) {
        String optString;
        JSONArray jSONArray = jSONObject.getJSONObject("permissions").getJSONArray("data");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        int length = jSONArray.length();
        if (length > 0) {
            int i10 = 0;
            while (true) {
                int i11 = i10 + 1;
                JSONObject optJSONObject = jSONArray.optJSONObject(i10);
                String permission = optJSONObject.optString(AttributionReporter.SYSTEM_PERMISSION);
                Intrinsics.c(permission, "permission");
                if (permission.length() != 0 && !Intrinsics.areEqual(permission, "installed") && (optString = optJSONObject.optString("status")) != null) {
                    int hashCode = optString.hashCode();
                    if (hashCode != -1309235419) {
                        if (hashCode != 280295099) {
                            if (hashCode == 568196142 && optString.equals("declined")) {
                                arrayList2.add(permission);
                            }
                        } else if (optString.equals("granted")) {
                            arrayList.add(permission);
                        }
                    } else if (optString.equals("expired")) {
                        arrayList3.add(permission);
                    }
                }
                if (i11 >= length) {
                    break;
                }
                i10 = i11;
            }
        }
        com.google.android.gms.auth.api.signin.internal.i iVar = new com.google.android.gms.auth.api.signin.internal.i(16);
        iVar.f28677b = arrayList;
        iVar.f28678c = arrayList2;
        iVar.f28679d = arrayList3;
        return iVar;
    }

    public static final Bundle b(String str) {
        ScheduledExecutorService scheduledExecutorService = l.f16965d;
        Bundle bundle = new Bundle();
        bundle.putLong("1_timestamp_ms", System.currentTimeMillis());
        bundle.putString("0_auth_logger_id", str);
        bundle.putString("3_method", "");
        bundle.putString("2_result", "");
        bundle.putString("5_error_message", "");
        bundle.putString("4_error_code", "");
        bundle.putString("6_extras", "");
        return bundle;
    }

    public synchronized l c(Context context) {
        if (context == null) {
            try {
                context = ya.o.a();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (f16973b == null) {
            f16973b = new l(context, ya.o.b());
        }
        return f16973b;
    }
}
