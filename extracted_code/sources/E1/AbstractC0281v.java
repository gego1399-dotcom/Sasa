package E1;

import android.app.Notification;
import android.app.Person;
import android.os.Parcelable;

/* renamed from: E1.v, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC0281v {
    public static Notification.Builder a(Notification.Builder builder, Person person) {
        return builder.addPerson(person);
    }

    public static Parcelable b(Person person) {
        return person;
    }
}
