package Vi;

import Wi.g;
import android.os.Handler;
import android.os.Looper;

/* loaded from: classes4.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public static final e f17050a;

    static {
        Looper mainLooper = Looper.getMainLooper();
        g gVar = b.f17051a;
        f17050a = new e(new Handler(mainLooper));
    }
}
