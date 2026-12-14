package yb;

import com.google.android.gms.common.Feature;

/* renamed from: yb.d, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC5335d {

    /* renamed from: a, reason: collision with root package name */
    public static final Feature f58480a = new Feature("account_capability_api", 1);

    /* renamed from: b, reason: collision with root package name */
    public static final Feature f58481b;

    /* renamed from: c, reason: collision with root package name */
    public static final Feature f58482c;

    static {
        new Feature("account_data_service", 6L);
        new Feature("account_data_service_legacy", 1L);
        new Feature("account_data_service_token", 8L);
        new Feature("account_data_service_visibility", 1L);
        new Feature("config_sync", 1L);
        new Feature("device_account_api", 1L);
        new Feature("device_account_jwt_creation", 1L);
        new Feature("gaiaid_primary_email_api", 1L);
        new Feature("get_restricted_accounts_api", 1L);
        f58481b = new Feature("google_auth_service_accounts", 2L);
        f58482c = new Feature("google_auth_service_token", 3L);
        new Feature("hub_mode_api", 1L);
        new Feature("work_account_client_is_whitelisted", 1L);
        new Feature("factory_reset_protection_api", 1L);
        new Feature("google_auth_api", 1L);
    }
}
