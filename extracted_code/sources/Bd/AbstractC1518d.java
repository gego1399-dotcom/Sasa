package bd;

import android.os.Bundle;
import android.os.Process;
import io.sentry.SentryBaseEvent;
import j0.f;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;

/* renamed from: bd.d, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC1518d {

    /* renamed from: a, reason: collision with root package name */
    public static final HashMap f22989a;

    static {
        new HashSet(Arrays.asList("native", "unity"));
        f22989a = new HashMap();
        f.e(Process.myUid(), Process.myPid(), "UID: [", "]  PID: [", "] ").concat("PlayCoreVersion");
    }

    public static Bundle a() {
        HashMap hashMap;
        Bundle bundle = new Bundle();
        synchronized (AbstractC1518d.class) {
            hashMap = f22989a;
            hashMap.put(SentryBaseEvent.DEFAULT_PLATFORM, 11004);
        }
        bundle.putInt("playcore_version_code", ((Integer) hashMap.get(SentryBaseEvent.DEFAULT_PLATFORM)).intValue());
        if (hashMap.containsKey("native")) {
            bundle.putInt("playcore_native_version", ((Integer) hashMap.get("native")).intValue());
        }
        if (hashMap.containsKey("unity")) {
            bundle.putInt("playcore_unity_version", ((Integer) hashMap.get("unity")).intValue());
        }
        return bundle;
    }
}
