package Ga;

import P4.y;
import android.os.Build;
import android.os.Bundle;
import io.sentry.protocol.User;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;
import ya.o;

/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public static boolean f5712a;

    /* renamed from: b, reason: collision with root package name */
    public static JSONArray f5713b;

    /* renamed from: c, reason: collision with root package name */
    public static final String[] f5714c = {"event", "_locale", "_appVersion", "_deviceOS", "_platform", "_deviceModel", "_nativeAppID", "_nativeAppShortVersion", "_timezone", "_carrier", "_deviceOSTypeName", "_deviceOSVersion", "_remainingDiskGB"};

    public static final void a(Bundle params, String event) {
        String language;
        String country;
        Intrinsics.d(params, "params");
        Intrinsics.d(event, "event");
        params.putString("event", event);
        StringBuilder sb2 = new StringBuilder();
        Locale locale = y.f12349j;
        if (locale == null || (language = locale.getLanguage()) == null) {
            language = "";
        }
        sb2.append(language);
        sb2.append('_');
        Locale locale2 = y.f12349j;
        if (locale2 == null || (country = locale2.getCountry()) == null) {
            country = "";
        }
        sb2.append(country);
        params.putString("_locale", sb2.toString());
        String str = y.f12348i;
        if (str == null) {
            str = "";
        }
        params.putString("_appVersion", str);
        params.putString("_deviceOS", "ANDROID");
        params.putString("_platform", "mobile");
        String str2 = Build.MODEL;
        if (str2 == null) {
            str2 = "";
        }
        params.putString("_deviceModel", str2);
        params.putString("_nativeAppID", o.b());
        String str3 = y.f12348i;
        params.putString("_nativeAppShortVersion", str3 != null ? str3 : "");
        params.putString("_timezone", y.f12346g);
        params.putString("_carrier", y.f12347h);
        params.putString("_deviceOSTypeName", "ANDROID");
        params.putString("_deviceOSVersion", Build.VERSION.RELEASE);
        params.putLong("_remainingDiskGB", y.f12344e);
    }

    public static final String b(Bundle bundle) {
        String optString;
        JSONArray jSONArray = f5713b;
        if (jSONArray == null) {
            return "[]";
        }
        Integer valueOf = jSONArray == null ? null : Integer.valueOf(jSONArray.length());
        if (valueOf != null && valueOf.intValue() == 0) {
            return "[]";
        }
        JSONArray jSONArray2 = f5713b;
        if (jSONArray2 == null) {
            throw new NullPointerException("null cannot be cast to non-null type org.json.JSONArray");
        }
        ArrayList arrayList = new ArrayList();
        int length = jSONArray2.length();
        if (length > 0) {
            int i10 = 0;
            while (true) {
                int i11 = i10 + 1;
                String optString2 = jSONArray2.optString(i10);
                if (optString2 != null) {
                    JSONObject jSONObject = new JSONObject(optString2);
                    long optLong = jSONObject.optLong(User.JsonKeys.ID);
                    if (optLong != 0 && (optString = jSONObject.optString("rule")) != null && c(bundle, optString)) {
                        arrayList.add(Long.valueOf(optLong));
                    }
                }
                if (i11 >= length) {
                    break;
                }
                i10 = i11;
            }
        }
        String jSONArray3 = new JSONArray((Collection) arrayList).toString();
        Intrinsics.c(jSONArray3, "JSONArray(res).toString()");
        return jSONArray3;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:100:0x0336, code lost:
    
        if (r3.isEmpty() == false) goto L221;
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x033a, code lost:
    
        r9 = r3.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x0342, code lost:
    
        if (r9.hasNext() == false) goto L314;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x0344, code lost:
    
        r1 = (java.lang.String) r9.next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x034a, code lost:
    
        if (r1 == null) goto L317;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x034c, code lost:
    
        r2 = java.util.Locale.ROOT;
        r1 = r1.toLowerCase(r2);
        kotlin.jvm.internal.Intrinsics.c(r1, "(this as java.lang.Strin….toLowerCase(Locale.ROOT)");
        r3 = r6.toString();
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x0359, code lost:
    
        if (r3 == null) goto L316;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x035b, code lost:
    
        r2 = r3.toLowerCase(r2);
        kotlin.jvm.internal.Intrinsics.c(r2, "(this as java.lang.Strin….toLowerCase(Locale.ROOT)");
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x0366, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r1, r2) == false) goto L318;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x036f, code lost:
    
        throw new java.lang.NullPointerException("null cannot be cast to non-null type java.lang.String");
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x0375, code lost:
    
        throw new java.lang.NullPointerException("null cannot be cast to non-null type java.lang.String");
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x01d1, code lost:
    
        if (r2.equals("neq") == false) goto L307;
     */
    /* JADX WARN: Code restructure failed: missing block: B:134:0x0283, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r6.toString(), r4) != false) goto L307;
     */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x01db, code lost:
    
        if (r2.equals("lte") == false) goto L307;
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x026d, code lost:
    
        if (java.lang.Double.parseDouble(r6.toString()) > java.lang.Double.parseDouble(r4)) goto L307;
     */
    /* JADX WARN: Code restructure failed: missing block: B:140:0x01e5, code lost:
    
        if (r2.equals("gte") == false) goto L307;
     */
    /* JADX WARN: Code restructure failed: missing block: B:142:0x0247, code lost:
    
        if (java.lang.Double.parseDouble(r6.toString()) < java.lang.Double.parseDouble(r4)) goto L307;
     */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x01ef, code lost:
    
        if (r2.equals("ne") == false) goto L307;
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x01f9, code lost:
    
        if (r2.equals("lt") == false) goto L307;
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x02ce, code lost:
    
        if (java.lang.Double.parseDouble(r6.toString()) >= java.lang.Double.parseDouble(r4)) goto L307;
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x0203, code lost:
    
        if (r2.equals("le") == false) goto L307;
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x020d, code lost:
    
        if (r2.equals("in") == false) goto L307;
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x0412, code lost:
    
        if (r3 != null) goto L279;
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x041d, code lost:
    
        return r3.contains(r6.toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x0217, code lost:
    
        if (r2.equals("gt") == false) goto L307;
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x029f, code lost:
    
        if (java.lang.Double.parseDouble(r6.toString()) <= java.lang.Double.parseDouble(r4)) goto L307;
     */
    /* JADX WARN: Code restructure failed: missing block: B:161:0x0221, code lost:
    
        if (r2.equals("ge") == false) goto L307;
     */
    /* JADX WARN: Code restructure failed: missing block: B:163:0x022b, code lost:
    
        if (r2.equals("eq") == false) goto L307;
     */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x02b5, code lost:
    
        return kotlin.jvm.internal.Intrinsics.areEqual(r6.toString(), r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:167:0x0235, code lost:
    
        if (r2.equals(">=") == false) goto L307;
     */
    /* JADX WARN: Code restructure failed: missing block: B:169:0x0251, code lost:
    
        if (r2.equals("==") == false) goto L307;
     */
    /* JADX WARN: Code restructure failed: missing block: B:171:0x025b, code lost:
    
        if (r2.equals("<=") == false) goto L307;
     */
    /* JADX WARN: Code restructure failed: missing block: B:173:0x0277, code lost:
    
        if (r2.equals("!=") == false) goto L307;
     */
    /* JADX WARN: Code restructure failed: missing block: B:175:0x028d, code lost:
    
        if (r2.equals(">") == false) goto L307;
     */
    /* JADX WARN: Code restructure failed: missing block: B:177:0x02a9, code lost:
    
        if (r2.equals(com.huawei.hms.framework.common.ContainerUtils.KEY_VALUE_DELIMITER) == false) goto L307;
     */
    /* JADX WARN: Code restructure failed: missing block: B:179:0x02bc, code lost:
    
        if (r2.equals("<") == false) goto L307;
     */
    /* JADX WARN: Code restructure failed: missing block: B:181:0x02d8, code lost:
    
        if (r2.equals("i_str_not_in") == false) goto L307;
     */
    /* JADX WARN: Code restructure failed: missing block: B:183:0x032a, code lost:
    
        if (r2.equals("i_is_any") == false) goto L307;
     */
    /* JADX WARN: Code restructure failed: missing block: B:201:0x03c3, code lost:
    
        if (r2.equals("is_not_any") == false) goto L307;
     */
    /* JADX WARN: Code restructure failed: missing block: B:202:0x03fc, code lost:
    
        if (r3 != null) goto L272;
     */
    /* JADX WARN: Code restructure failed: missing block: B:204:0x0408, code lost:
    
        return r3.contains(r6.toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:214:0x03f8, code lost:
    
        if (r2.equals("not_in") == false) goto L307;
     */
    /* JADX WARN: Code restructure failed: missing block: B:216:0x040f, code lost:
    
        if (r2.equals("is_any") == false) goto L307;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x015b, code lost:
    
        if (r2.equals("i_is_not_any") == false) goto L307;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x02dc, code lost:
    
        if (r3 != null) goto L196;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x02e4, code lost:
    
        if (r3.isEmpty() == false) goto L199;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x02e8, code lost:
    
        r9 = r3.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x02f0, code lost:
    
        if (r9.hasNext() == false) goto L309;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x02f2, code lost:
    
        r1 = (java.lang.String) r9.next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x02f8, code lost:
    
        if (r1 == null) goto L312;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x02fa, code lost:
    
        r2 = java.util.Locale.ROOT;
        r1 = r1.toLowerCase(r2);
        kotlin.jvm.internal.Intrinsics.c(r1, "(this as java.lang.Strin….toLowerCase(Locale.ROOT)");
        r3 = r6.toString();
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0307, code lost:
    
        if (r3 == null) goto L311;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0309, code lost:
    
        r2 = r3.toLowerCase(r2);
        kotlin.jvm.internal.Intrinsics.c(r2, "(this as java.lang.Strin….toLowerCase(Locale.ROOT)");
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0314, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r1, r2) == false) goto L313;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x031d, code lost:
    
        throw new java.lang.NullPointerException("null cannot be cast to non-null type java.lang.String");
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0323, code lost:
    
        throw new java.lang.NullPointerException("null cannot be cast to non-null type java.lang.String");
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x0196, code lost:
    
        if (r2.equals("i_str_in") == false) goto L307;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x032e, code lost:
    
        if (r3 != null) goto L218;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:21:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x046c A[EDGE_INSN: B:241:0x046c->B:60:0x046c BREAK  A[LOOP:3: B:237:0x0064->B:240:0x007a], RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean c(android.os.Bundle r9, java.lang.String r10) {
        /*
            Method dump skipped, instructions count: 1274
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Ga.a.c(android.os.Bundle, java.lang.String):boolean");
    }

    public static final void d(Bundle bundle, String event) {
        Intrinsics.d(event, "event");
        if (!f5712a || bundle == null) {
            return;
        }
        try {
            a(bundle, event);
            bundle.putString("_audiencePropertyIds", b(bundle));
            bundle.putString("cs_maca", "1");
            String[] strArr = f5714c;
            int i10 = 0;
            while (i10 < 13) {
                String str = strArr[i10];
                i10++;
                bundle.remove(str);
            }
        } catch (Exception unused) {
        }
    }
}
