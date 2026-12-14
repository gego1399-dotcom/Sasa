package E1;

import android.app.NotificationChannel;
import android.app.NotificationChannelGroup;
import android.os.Build;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* renamed from: E1.o, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0275o {

    /* renamed from: a, reason: collision with root package name */
    public final String f3708a;

    /* renamed from: b, reason: collision with root package name */
    public final CharSequence f3709b;

    /* renamed from: c, reason: collision with root package name */
    public final String f3710c;

    public C0275o(NotificationChannelGroup notificationChannelGroup) {
        this(notificationChannelGroup, Collections.EMPTY_LIST);
    }

    public final void a(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            NotificationChannel notificationChannel = (NotificationChannel) it.next();
            if (this.f3708a.equals(notificationChannel.getGroup())) {
                arrayList.add(new C0273m(notificationChannel));
            }
        }
    }

    public C0275o(NotificationChannelGroup notificationChannelGroup, List list) {
        String id2 = notificationChannelGroup.getId();
        List list2 = Collections.EMPTY_LIST;
        id2.getClass();
        this.f3708a = id2;
        this.f3709b = notificationChannelGroup.getName();
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 28) {
            this.f3710c = AbstractC0274n.c(notificationChannelGroup);
        }
        if (i10 < 28) {
            a(list);
        } else {
            AbstractC0274n.e(notificationChannelGroup);
            a(notificationChannelGroup.getChannels());
        }
    }
}
