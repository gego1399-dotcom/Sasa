package E1;

import android.app.Notification;
import android.app.Person;

/* loaded from: classes3.dex */
public abstract class D {
    public static Notification.MessagingStyle a(Person person) {
        return new Notification.MessagingStyle(person);
    }

    public static Notification.MessagingStyle b(Notification.MessagingStyle messagingStyle, boolean z5) {
        return messagingStyle.setGroupConversation(z5);
    }
}
