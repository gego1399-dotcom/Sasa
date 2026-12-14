package Zb;

import com.google.android.gms.common.Feature;

/* loaded from: classes3.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    public static final Feature f19232a;

    /* renamed from: b, reason: collision with root package name */
    public static final Feature[] f19233b;

    static {
        Feature feature = new Feature("sms_code_autofill", 2L);
        Feature feature2 = new Feature("sms_code_browser", 2L);
        Feature feature3 = new Feature("sms_retrieve", 1L);
        f19232a = feature3;
        f19233b = new Feature[]{feature, feature2, feature3, new Feature("user_consent", 3L)};
    }
}
