package dc;

import com.google.android.gms.common.GoogleApiAvailabilityLight;

/* renamed from: dc.e, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC2905e {

    /* renamed from: a, reason: collision with root package name */
    public static final String f42071a;

    /* renamed from: b, reason: collision with root package name */
    public static final String f42072b;

    static {
        String replaceAll = String.valueOf(GoogleApiAvailabilityLight.GOOGLE_PLAY_SERVICES_VERSION_CODE / 1000).replaceAll("(\\d+)(\\d)(\\d\\d)", "$1.$2.$3");
        f42071a = replaceAll;
        String valueOf = String.valueOf(replaceAll);
        f42072b = valueOf.length() != 0 ? "ma".concat(valueOf) : new String("ma");
    }
}
