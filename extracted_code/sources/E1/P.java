package E1;

import android.app.Notification;
import android.app.NotificationManager;

/* loaded from: classes3.dex */
public abstract class P {
    public static boolean a(NotificationManager notificationManager) {
        return notificationManager.canPostPromotedNotifications();
    }

    public static void b(Notification.Builder builder) {
        builder.setShortCriticalText(null);
    }
}
