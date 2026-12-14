package nc;

import android.content.SharedPreferences;
import android.text.TextUtils;

/* loaded from: classes.dex */
public abstract class t1 {

    /* renamed from: a, reason: collision with root package name */
    public static final hd.l0 f52836a = hd.J.J("Version", "GoogleConsent", "VendorConsent", "VendorLegitimateInterest", "gdprApplies", "EnableAdvertiserConsentMode", "PolicyVersion", "PurposeConsents", "PurposeOneTreatment", "Purpose1", "Purpose3", "Purpose4", "Purpose7", "CmpSdkID", "PublisherCC", "PublisherRestrictions1", "PublisherRestrictions3", "PublisherRestrictions4", "PublisherRestrictions7", "AuthorizePurpose1", "AuthorizePurpose3", "AuthorizePurpose4", "AuthorizePurpose7", "PurposeDiagnostics");

    public static String a(SharedPreferences sharedPreferences, String str) {
        try {
            return sharedPreferences.getString(str, "");
        } catch (ClassCastException unused) {
            return "";
        }
    }

    public static final boolean b(com.google.android.gms.internal.measurement.H h6, hd.q0 q0Var, hd.q0 q0Var2, hd.A0 a02, char[] cArr, int i10, int i11, int i12, String str, String str2, String str3, boolean z5, boolean z6) {
        s1 s1Var;
        char c2;
        int c4 = c(h6);
        if (c4 > 0 && (i11 != 1 || i10 != 1)) {
            cArr[c4] = '2';
        }
        if (g(h6, q0Var2) == com.google.android.gms.internal.measurement.I.PURPOSE_RESTRICTION_NOT_ALLOWED) {
            c2 = '3';
        } else {
            if (h6 == com.google.android.gms.internal.measurement.H.IAB_TCF_PURPOSE_STORE_AND_ACCESS_INFORMATION_ON_A_DEVICE && i12 == 1 && a02.f46212d.equals(str)) {
                if (c4 > 0 && cArr[c4] != '2') {
                    cArr[c4] = '1';
                }
                return true;
            }
            if (q0Var.containsKey(h6) && (s1Var = (s1) q0Var.get(h6)) != null) {
                int ordinal = s1Var.ordinal();
                com.google.android.gms.internal.measurement.I i13 = com.google.android.gms.internal.measurement.I.PURPOSE_RESTRICTION_REQUIRE_LEGITIMATE_INTEREST;
                if (ordinal != 0) {
                    com.google.android.gms.internal.measurement.I i14 = com.google.android.gms.internal.measurement.I.PURPOSE_RESTRICTION_REQUIRE_CONSENT;
                    if (ordinal != 1) {
                        if (ordinal == 2) {
                            return g(h6, q0Var2) == i13 ? f(h6, cArr, str3, z6) : e(h6, cArr, str2, z5);
                        }
                        if (ordinal == 3) {
                            return g(h6, q0Var2) == i14 ? e(h6, cArr, str2, z5) : f(h6, cArr, str3, z6);
                        }
                    } else if (g(h6, q0Var2) != i14) {
                        return f(h6, cArr, str3, z6);
                    }
                } else if (g(h6, q0Var2) != i13) {
                    return e(h6, cArr, str2, z5);
                }
                c2 = '8';
            }
            c2 = '0';
        }
        if (c4 <= 0 || cArr[c4] == '2') {
            return false;
        }
        cArr[c4] = c2;
        return false;
    }

    public static final int c(com.google.android.gms.internal.measurement.H h6) {
        if (h6 == com.google.android.gms.internal.measurement.H.IAB_TCF_PURPOSE_STORE_AND_ACCESS_INFORMATION_ON_A_DEVICE) {
            return 1;
        }
        if (h6 == com.google.android.gms.internal.measurement.H.IAB_TCF_PURPOSE_CREATE_A_PERSONALISED_ADS_PROFILE) {
            return 2;
        }
        if (h6 == com.google.android.gms.internal.measurement.H.IAB_TCF_PURPOSE_SELECT_PERSONALISED_ADS) {
            return 3;
        }
        return h6 == com.google.android.gms.internal.measurement.H.IAB_TCF_PURPOSE_MEASURE_AD_PERFORMANCE ? 4 : -1;
    }

    public static final String d(com.google.android.gms.internal.measurement.H h6, String str, String str2) {
        String str3 = "0";
        String valueOf = (TextUtils.isEmpty(str) || str.length() < h6.b()) ? "0" : String.valueOf(str.charAt(h6.b() - 1));
        if (!TextUtils.isEmpty(str2) && str2.length() >= h6.b()) {
            str3 = String.valueOf(str2.charAt(h6.b() - 1));
        }
        return String.valueOf(valueOf).concat(String.valueOf(str3));
    }

    public static final boolean e(com.google.android.gms.internal.measurement.H h6, char[] cArr, String str, boolean z5) {
        char c2;
        int c4 = c(h6);
        if (!z5) {
            c2 = '4';
        } else {
            if (str.length() >= h6.b()) {
                char charAt = str.charAt(h6.b() - 1);
                boolean z6 = charAt == '1';
                if (c4 > 0 && cArr[c4] != '2') {
                    cArr[c4] = charAt != '1' ? '6' : '1';
                }
                return z6;
            }
            c2 = '0';
        }
        if (c4 > 0 && cArr[c4] != '2') {
            cArr[c4] = c2;
        }
        return false;
    }

    public static final boolean f(com.google.android.gms.internal.measurement.H h6, char[] cArr, String str, boolean z5) {
        char c2;
        int c4 = c(h6);
        if (!z5) {
            c2 = '5';
        } else {
            if (str.length() >= h6.b()) {
                char charAt = str.charAt(h6.b() - 1);
                boolean z6 = charAt == '1';
                if (c4 > 0 && cArr[c4] != '2') {
                    cArr[c4] = charAt != '1' ? '7' : '1';
                }
                return z6;
            }
            c2 = '0';
        }
        if (c4 > 0 && cArr[c4] != '2') {
            cArr[c4] = c2;
        }
        return false;
    }

    public static final com.google.android.gms.internal.measurement.I g(com.google.android.gms.internal.measurement.H h6, hd.q0 q0Var) {
        Object obj = q0Var.get(h6);
        if (obj == null) {
            obj = com.google.android.gms.internal.measurement.I.PURPOSE_RESTRICTION_UNDEFINED;
        }
        return (com.google.android.gms.internal.measurement.I) obj;
    }
}
