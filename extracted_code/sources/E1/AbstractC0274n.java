package E1;

import android.app.Notification;
import android.app.NotificationChannelGroup;
import android.app.NotificationManager;
import android.app.Person;
import androidx.core.graphics.drawable.IconCompat;

/* renamed from: E1.n, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC0274n {
    public static void a(Notification.Builder builder, Person person) {
        builder.addPerson(person);
    }

    public static a0 b(Person person) {
        CharSequence name = person.getName();
        IconCompat b7 = person.getIcon() != null ? IconCompat.b(person.getIcon()) : null;
        String uri = person.getUri();
        String key = person.getKey();
        boolean isBot = person.isBot();
        boolean isImportant = person.isImportant();
        a0 a0Var = new a0();
        a0Var.f3669a = name;
        a0Var.f3670b = b7;
        a0Var.f3671c = uri;
        a0Var.f3672d = key;
        a0Var.f3673e = isBot;
        a0Var.f3674f = isImportant;
        return a0Var;
    }

    public static String c(NotificationChannelGroup notificationChannelGroup) {
        return notificationChannelGroup.getDescription();
    }

    public static NotificationChannelGroup d(NotificationManager notificationManager, String str) {
        return notificationManager.getNotificationChannelGroup(str);
    }

    public static void e(NotificationChannelGroup notificationChannelGroup) {
        notificationChannelGroup.isBlocked();
    }

    public static void f(NotificationChannelGroup notificationChannelGroup, String str) {
        notificationChannelGroup.setDescription(str);
    }

    public static void g(Notification.Action.Builder builder) {
        builder.setSemanticAction(0);
    }

    public static Person h(a0 a0Var) {
        Person.Builder name = new Person.Builder().setName(a0Var.f3669a);
        IconCompat iconCompat = a0Var.f3670b;
        return name.setIcon(iconCompat != null ? iconCompat.f(null) : null).setUri(a0Var.f3671c).setKey(a0Var.f3672d).setBot(a0Var.f3673e).setImportant(a0Var.f3674f).build();
    }
}
