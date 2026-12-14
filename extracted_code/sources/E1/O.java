package E1;

import android.app.Notification;

/* loaded from: classes3.dex */
public abstract class O {
    public static void a(Notification.Action.Builder builder) {
        builder.setAuthenticationRequired(false);
    }

    public static void b(Notification.Builder builder, int i10) {
        builder.setForegroundServiceBehavior(i10);
    }
}
