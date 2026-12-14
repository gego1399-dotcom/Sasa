package Od;

import Na.M;
import android.util.Log;
import java.io.IOException;

/* loaded from: classes.dex */
public final class h {

    /* renamed from: d, reason: collision with root package name */
    public static final M f11308d = new M(1);

    /* renamed from: e, reason: collision with root package name */
    public static final O1.b f11309e = new O1.b(1);

    /* renamed from: a, reason: collision with root package name */
    public final Ud.c f11310a;

    /* renamed from: b, reason: collision with root package name */
    public String f11311b = null;

    /* renamed from: c, reason: collision with root package name */
    public String f11312c = null;

    public h(Ud.c cVar) {
        this.f11310a = cVar;
    }

    public static void a(Ud.c cVar, String str, String str2) {
        if (str == null || str2 == null) {
            return;
        }
        try {
            cVar.n(str, "aqs.".concat(str2)).createNewFile();
        } catch (IOException e10) {
            Log.w("FirebaseCrashlytics", "Failed to persist App Quality Sessions session id.", e10);
        }
    }
}
