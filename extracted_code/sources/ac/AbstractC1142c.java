package ac;

import com.google.android.gms.common.Feature;

/* renamed from: ac.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1142c {

    /* renamed from: a, reason: collision with root package name */
    public static final Feature f19906a;

    /* renamed from: b, reason: collision with root package name */
    public static final Feature f19907b;

    /* renamed from: c, reason: collision with root package name */
    public static final Feature[] f19908c;

    static {
        Feature feature = new Feature("CLIENT_TELEMETRY", 1L, true);
        f19906a = feature;
        Feature feature2 = new Feature("CLIENT_NOTIFICATION_TELEMETRY", 1L, true);
        f19907b = feature2;
        f19908c = new Feature[]{feature, feature2};
    }
}
