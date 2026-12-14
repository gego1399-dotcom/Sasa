package E1;

import android.app.Notification;

/* loaded from: classes3.dex */
public abstract class C {
    public static Notification.MessagingStyle a(Notification.MessagingStyle messagingStyle, Notification.MessagingStyle.Message message) {
        return messagingStyle.addHistoricMessage(message);
    }
}
