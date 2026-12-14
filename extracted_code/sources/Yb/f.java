package Yb;

import com.google.android.gms.common.Feature;

/* loaded from: classes3.dex */
public abstract class f {

    /* renamed from: a, reason: collision with root package name */
    public static final Feature f18705a;

    /* renamed from: b, reason: collision with root package name */
    public static final Feature[] f18706b;

    static {
        Feature feature = new Feature("auth_api_credentials_begin_sign_in", 9L);
        Feature feature2 = new Feature("auth_api_credentials_sign_out", 2L);
        Feature feature3 = new Feature("auth_api_credentials_authorize", 1L);
        Feature feature4 = new Feature("auth_api_credentials_revoke_access", 1L);
        Feature feature5 = new Feature("auth_api_credentials_save_password", 4L);
        Feature feature6 = new Feature("auth_api_credentials_get_sign_in_intent", 6L);
        Feature feature7 = new Feature("auth_api_credentials_save_account_linking_token", 3L);
        Feature feature8 = new Feature("auth_api_credentials_get_phone_number_hint_intent", 3L);
        f18705a = feature8;
        f18706b = new Feature[]{feature, feature2, feature3, feature4, feature5, feature6, feature7, feature8, new Feature("auth_api_credentials_verify_with_google", 1L)};
    }
}
