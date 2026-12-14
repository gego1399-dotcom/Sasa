package Od;

import Hh.H;
import Rh.C;
import android.text.TextUtils;
import android.util.Log;
import com.checkout.components.wallet.BuildConfig;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class w implements com.google.gson.internal.n {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11389a;

    /* renamed from: b, reason: collision with root package name */
    public String f11390b;

    public static void a(Bd.o oVar, Wd.f fVar) {
        String str = fVar.f17995a;
        if (str != null) {
            oVar.K("X-CRASHLYTICS-GOOGLE-APP-ID", str);
        }
        oVar.K("X-CRASHLYTICS-API-CLIENT-TYPE", BuildConfig.PLATFORM_TYPE);
        oVar.K("X-CRASHLYTICS-API-CLIENT-VERSION", "20.0.5");
        oVar.K("Accept", "application/json");
        String str2 = fVar.f17996b;
        if (str2 != null) {
            oVar.K("X-CRASHLYTICS-DEVICE-MODEL", str2);
        }
        String str3 = fVar.f17997c;
        if (str3 != null) {
            oVar.K("X-CRASHLYTICS-OS-BUILD-VERSION", str3);
        }
        String str4 = fVar.f17998d;
        if (str4 != null) {
            oVar.K("X-CRASHLYTICS-OS-DISPLAY-VERSION", str4);
        }
        String str5 = fVar.f17999e.c().f11295a;
        if (str5 != null) {
            oVar.K("X-CRASHLYTICS-INSTALLATION-ID", str5);
        }
    }

    public static HashMap b(Wd.f fVar) {
        HashMap hashMap = new HashMap();
        hashMap.put("build_version", fVar.f18002h);
        hashMap.put("display_version", fVar.f18001g);
        hashMap.put("source", Integer.toString(fVar.f18003i));
        String str = fVar.f18000f;
        if (!TextUtils.isEmpty(str)) {
            hashMap.put("instance", str);
        }
        return hashMap;
    }

    public JSONObject c(H h6) {
        String str = this.f11390b;
        int i10 = h6.f6531b;
        Log.isLoggable("FirebaseCrashlytics", 2);
        if (i10 != 200 && i10 != 201 && i10 != 202 && i10 != 203) {
            Log.e("FirebaseCrashlytics", "Settings request failed; (status: " + i10 + ") from " + str, null);
            return null;
        }
        String str2 = (String) h6.f6532c;
        try {
            return new JSONObject(str2);
        } catch (Exception e10) {
            Log.w("FirebaseCrashlytics", "Failed to parse settings JSON from " + str, e10);
            Log.w("FirebaseCrashlytics", "Settings response " + str2, null);
            return null;
        }
    }

    @Override // com.google.gson.internal.n
    public Object h() {
        throw new com.google.gson.m(this.f11390b);
    }

    public String toString() {
        switch (this.f11389a) {
            case 3:
                return C.s(new StringBuilder("<"), this.f11390b, '>');
            default:
                return super.toString();
        }
    }

    public /* synthetic */ w(String str, int i10) {
        this.f11389a = i10;
        this.f11390b = str;
    }

    public w(String str, W4.f fVar) {
        this.f11389a = 1;
        if (str != null) {
            this.f11390b = str;
            return;
        }
        throw new IllegalArgumentException("url must not be null.");
    }
}
