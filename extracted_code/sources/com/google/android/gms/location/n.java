package com.google.android.gms.location;

import com.google.android.gms.common.Feature;

/* loaded from: classes.dex */
public abstract class n {

    /* renamed from: a, reason: collision with root package name */
    public static final Feature f30643a;

    /* renamed from: b, reason: collision with root package name */
    public static final Feature f30644b;

    /* renamed from: c, reason: collision with root package name */
    public static final Feature f30645c;

    /* renamed from: d, reason: collision with root package name */
    public static final Feature f30646d;

    /* renamed from: e, reason: collision with root package name */
    public static final Feature f30647e;

    /* renamed from: f, reason: collision with root package name */
    public static final Feature f30648f;

    /* renamed from: g, reason: collision with root package name */
    public static final Feature f30649g;

    /* renamed from: h, reason: collision with root package name */
    public static final Feature[] f30650h;

    static {
        Feature feature = new Feature("name_ulr_private", 1L);
        Feature feature2 = new Feature("name_sleep_segment_request", 1L);
        f30643a = feature2;
        Feature feature3 = new Feature("get_last_activity_feature_id", 1L);
        Feature feature4 = new Feature("support_context_feature_id", 1L);
        Feature feature5 = new Feature("get_current_location", 2L);
        f30644b = feature5;
        Feature feature6 = new Feature("get_last_location_with_request", 1L);
        f30645c = feature6;
        Feature feature7 = new Feature("set_mock_mode_with_callback", 1L);
        f30646d = feature7;
        Feature feature8 = new Feature("set_mock_location_with_callback", 1L);
        f30647e = feature8;
        Feature feature9 = new Feature("inject_location_with_callback", 1L);
        Feature feature10 = new Feature("location_updates_with_callback", 1L);
        f30648f = feature10;
        Feature feature11 = new Feature("use_safe_parcelable_in_intents", 1L);
        Feature feature12 = new Feature("flp_debug_updates", 1L);
        Feature feature13 = new Feature("google_location_accuracy_enabled", 1L);
        Feature feature14 = new Feature("geofences_with_callback", 1L);
        f30649g = feature14;
        f30650h = new Feature[]{feature, feature2, feature3, feature4, feature5, feature6, feature7, feature8, feature9, feature10, feature11, feature12, feature13, feature14, new Feature("location_enabled", 1L)};
    }
}
