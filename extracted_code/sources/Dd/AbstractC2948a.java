package dd;

import Re.j;
import java.util.HashMap;

/* renamed from: dd.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC2948a {

    /* renamed from: a, reason: collision with root package name */
    public static final HashMap f42318a;

    /* renamed from: b, reason: collision with root package name */
    public static final HashMap f42319b;

    static {
        HashMap hashMap = new HashMap();
        f42318a = hashMap;
        HashMap hashMap2 = new HashMap();
        f42319b = hashMap2;
        Integer m = j.m(hashMap, -1, "The Play Store app is either not installed or not the official version.", -2, "Call first requestReviewFlow to get the ReviewInfo.");
        hashMap.put(-100, "Retry with an exponential backoff. Consider filing a bug if fails consistently.");
        hashMap2.put(-1, "PLAY_STORE_NOT_FOUND");
        hashMap2.put(m, "INVALID_REQUEST");
        hashMap2.put(-100, "INTERNAL_ERROR");
    }
}
