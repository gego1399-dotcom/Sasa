package J2;

import android.media.metrics.LogSessionId;
import android.os.Build;

/* loaded from: classes.dex */
public final class i {

    /* renamed from: c, reason: collision with root package name */
    public static final i f8195c = new i("");

    /* renamed from: d, reason: collision with root package name */
    public static final i f8196d = new i("preload");

    /* renamed from: a, reason: collision with root package name */
    public final String f8197a;

    /* renamed from: b, reason: collision with root package name */
    public final h f8198b;

    public i(String str) {
        this.f8197a = str;
        this.f8198b = Build.VERSION.SDK_INT >= 31 ? new h() : null;
    }

    public final synchronized LogSessionId a() {
        h hVar;
        hVar = this.f8198b;
        hVar.getClass();
        return hVar.f8194a;
    }
}
