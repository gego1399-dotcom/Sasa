package E1;

import android.app.Notification;
import android.os.Build;

/* loaded from: classes3.dex */
public abstract /* synthetic */ class I {
    public static /* synthetic */ int a() {
        int i10 = Build.VERSION.SDK_INT;
        return i10 < 36 ? i10 * 100000 : Build.VERSION.SDK_INT_FULL;
    }

    public static /* synthetic */ Notification.ProgressStyle b() {
        return new Notification.ProgressStyle();
    }
}
