package com.google.android.gms.internal.measurement;

import com.google.android.gms.common.Feature;

/* renamed from: com.google.android.gms.internal.measurement.d5, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC2150d5 {

    /* renamed from: a, reason: collision with root package name */
    public static final Feature f30184a;

    /* renamed from: b, reason: collision with root package name */
    public static final Feature f30185b;

    /* renamed from: c, reason: collision with root package name */
    public static final Feature f30186c;

    /* renamed from: d, reason: collision with root package name */
    public static final Feature[] f30187d;

    static {
        Feature feature = new Feature("commit_to_configuration_v2_api", 1L, true);
        f30184a = feature;
        Feature feature2 = new Feature("get_serving_version_api", 1L, true);
        Feature feature3 = new Feature("get_experiment_tokens_api", 1L, true);
        Feature feature4 = new Feature("register_flag_update_listener_api", 2L, true);
        f30185b = feature4;
        Feature feature5 = new Feature("sync_after_api", 1L, true);
        Feature feature6 = new Feature("sync_after_for_application_api", 1L, true);
        Feature feature7 = new Feature("set_app_wide_properties_api", 1L, true);
        Feature feature8 = new Feature("set_runtime_properties_api", 1L, true);
        Feature feature9 = new Feature("get_storage_info_api", 1L, true);
        f30186c = feature9;
        f30187d = new Feature[]{feature, feature2, feature3, feature4, feature5, feature6, feature7, feature8, feature9};
    }
}
