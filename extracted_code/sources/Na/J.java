package Na;

import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public abstract class J {

    /* renamed from: a, reason: collision with root package name */
    public static final ConcurrentHashMap f10612a = new ConcurrentHashMap();

    public static final JSONObject a(String accessToken) {
        Intrinsics.d(accessToken, "accessToken");
        return (JSONObject) f10612a.get(accessToken);
    }
}
