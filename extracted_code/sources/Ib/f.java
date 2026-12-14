package Ib;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.GooglePlayServicesUtil;
import com.google.android.gms.common.util.DeviceProperties;
import com.google.android.gms.common.wrappers.Wrappers;
import com.talabat.R;
import java.util.Locale;
import y.U;

/* loaded from: classes3.dex */
public abstract class f {

    /* renamed from: a, reason: collision with root package name */
    public static final U f7755a = new U(0);

    /* renamed from: b, reason: collision with root package name */
    public static Locale f7756b;

    public static String a(Context context, int i10) {
        Resources resources = context.getResources();
        switch (i10) {
            case 1:
                return resources.getString(R.string.common_google_play_services_install_title);
            case 2:
                return resources.getString(R.string.common_google_play_services_update_title);
            case 3:
                return resources.getString(R.string.common_google_play_services_enable_title);
            case 4:
                Log.e("GoogleApiAvailability", "Sign-in is required to use this API.");
                return resources.getString(R.string.common_google_play_services_signin_required_title);
            case 5:
                Log.e("GoogleApiAvailability", "An invalid account was specified when connecting. Please provide a valid account.");
                return h(context, "common_google_play_services_invalid_account_title");
            case 6:
                Log.e("GoogleApiAvailability", "Google Play services requires resolution.");
                return h(context, "common_google_play_services_resolution_required_title");
            case 7:
                Log.e("GoogleApiAvailability", "Network error occurred. Please retry request later.");
                return h(context, "common_google_play_services_network_error_title");
            case 8:
                Log.e("GoogleApiAvailability", "Internal error occurred. Please see logs for detailed information");
                return null;
            case 9:
                Log.e("GoogleApiAvailability", "Google Play services is invalid. Cannot recover.");
                return resources.getString(R.string.common_google_play_services_unsupported_title);
            case 10:
                Log.e("GoogleApiAvailability", "Developer error occurred. Please see logs for detailed information");
                return null;
            case 11:
                Log.e("GoogleApiAvailability", "The application is not licensed to the user.");
                return null;
            case 12:
            case 13:
            case 14:
            case 15:
            default:
                StringBuilder sb2 = new StringBuilder(String.valueOf(i10).length() + 22);
                sb2.append("Unexpected error code ");
                sb2.append(i10);
                Log.e("GoogleApiAvailability", sb2.toString());
                return null;
            case 16:
                Log.e("GoogleApiAvailability", "One of the API components you attempted to connect to is not available.");
                return null;
            case 17:
                Log.e("GoogleApiAvailability", "The specified account could not be signed in.");
                return h(context, "common_google_play_services_sign_in_failed_title");
            case 18:
                Log.e("GoogleApiAvailability", "Google Play services is updating.");
                return resources.getString(R.string.common_google_play_services_updating_client_title);
            case 19:
                Log.e("GoogleApiAvailability", "Google Play services is missing a required permission.");
                return h(context, "common_google_play_services_resolution_required_title");
            case 20:
                Log.e("GoogleApiAvailability", "The current user profile is restricted and could not use authenticated features.");
                return h(context, "common_google_play_services_restricted_profile_title");
        }
    }

    public static String b(Context context, int i10) {
        String h6 = i10 == 6 ? h(context, "common_google_play_services_resolution_required_title") : a(context, i10);
        return h6 == null ? context.getResources().getString(R.string.common_google_play_services_try_again_title) : h6;
    }

    public static String c(Context context, int i10) {
        Resources resources = context.getResources();
        String f6 = f(context);
        if (i10 == 1) {
            return resources.getString(R.string.common_google_play_services_install_text, f6);
        }
        if (i10 == 2) {
            return DeviceProperties.isWearableWithoutPlayStore(context) ? resources.getString(R.string.common_google_play_services_wear_update_text, f6) : resources.getString(R.string.common_google_play_services_update_text, f6);
        }
        if (i10 == 3) {
            return resources.getString(R.string.common_google_play_services_enable_text, f6);
        }
        if (i10 == 4) {
            return resources.getString(R.string.common_google_play_services_signin_required_text, f6);
        }
        if (i10 == 5) {
            return g(context, "common_google_play_services_invalid_account_text", f6);
        }
        if (i10 == 7) {
            return g(context, "common_google_play_services_network_error_text", f6);
        }
        if (i10 == 9) {
            return resources.getString(R.string.common_google_play_services_unsupported_text, f6);
        }
        if (i10 == 20) {
            return g(context, "common_google_play_services_restricted_profile_text", f6);
        }
        switch (i10) {
            case 16:
                return g(context, "common_google_play_services_api_unavailable_text", f6);
            case 17:
                return g(context, "common_google_play_services_sign_in_failed_text", f6);
            case 18:
                return resources.getString(R.string.common_google_play_services_updating_text, f6);
            default:
                return resources.getString(R.string.common_google_play_services_try_again_text, f6);
        }
    }

    public static String d(Context context, int i10) {
        return (i10 == 6 || i10 == 19) ? g(context, "common_google_play_services_resolution_required_text", f(context)) : c(context, i10);
    }

    public static String e(Context context, int i10) {
        Resources resources = context.getResources();
        return i10 != 1 ? i10 != 2 ? i10 != 3 ? resources.getString(android.R.string.ok) : resources.getString(R.string.common_google_play_services_enable_button) : resources.getString(R.string.common_google_play_services_update_button) : resources.getString(R.string.common_google_play_services_install_button);
    }

    public static String f(Context context) {
        String packageName = context.getPackageName();
        try {
            return Wrappers.packageManager(context).getApplicationLabel(packageName).toString();
        } catch (PackageManager.NameNotFoundException | NullPointerException unused) {
            String str = context.getApplicationInfo().name;
            return TextUtils.isEmpty(str) ? packageName : str;
        }
    }

    public static String g(Context context, String str, String str2) {
        Resources resources = context.getResources();
        String h6 = h(context, str);
        if (h6 == null) {
            h6 = resources.getString(R.string.common_google_play_services_unknown_issue);
        }
        return String.format(resources.getConfiguration().locale, h6, str2);
    }

    public static String h(Context context, String str) {
        U u = f7755a;
        synchronized (u) {
            try {
                Locale locale = context.getResources().getConfiguration().getLocales().get(0);
                if (!locale.equals(f7756b)) {
                    u.clear();
                    f7756b = locale;
                }
                String str2 = (String) u.get(str);
                if (str2 != null) {
                    return str2;
                }
                Resources remoteResource = GooglePlayServicesUtil.getRemoteResource(context);
                if (remoteResource == null) {
                    return null;
                }
                int identifier = remoteResource.getIdentifier(str, "string", "com.google.android.gms");
                if (identifier == 0) {
                    StringBuilder sb2 = new StringBuilder(str.length() + 18);
                    sb2.append("Missing resource: ");
                    sb2.append(str);
                    Log.w("GoogleApiAvailability", sb2.toString());
                    return null;
                }
                String string = remoteResource.getString(identifier);
                if (!TextUtils.isEmpty(string)) {
                    u.put(str, string);
                    return string;
                }
                StringBuilder sb3 = new StringBuilder(str.length() + 20);
                sb3.append("Got empty resource: ");
                sb3.append(str);
                Log.w("GoogleApiAvailability", sb3.toString());
                return null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
