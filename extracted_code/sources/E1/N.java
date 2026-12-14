package E1;

import android.app.Notification;
import android.os.Build;
import android.os.Bundle;
import android.widget.RemoteViews;

/* loaded from: classes3.dex */
public abstract class N {
    CharSequence mBigContentTitle;
    protected C0280u mBuilder;
    CharSequence mSummaryText;
    boolean mSummaryTextSet = false;

    public static N constructCompatStyleByName(String str) {
        if (str == null) {
            return null;
        }
        switch (str) {
            case "androidx.core.app.NotificationCompat$ProgressStyle":
                return new M();
            case "androidx.core.app.NotificationCompat$DecoratedCustomViewStyle":
                return new C0285z();
            case "androidx.core.app.NotificationCompat$BigPictureStyle":
                return new C0278s();
            case "androidx.core.app.NotificationCompat$CallStyle":
                return new C0283x();
            case "androidx.core.app.NotificationCompat$InboxStyle":
                return new A();
            case "androidx.core.app.NotificationCompat$BigTextStyle":
                return new C0279t();
            case "androidx.core.app.NotificationCompat$MessagingStyle":
                return new H();
            default:
                return null;
        }
    }

    public static N constructCompatStyleForBundle(Bundle bundle) {
        N constructCompatStyleByName = constructCompatStyleByName(bundle.getString("androidx.core.app.extra.COMPAT_TEMPLATE"));
        if (constructCompatStyleByName != null) {
            return constructCompatStyleByName;
        }
        if (bundle.containsKey("android.selfDisplayName") || bundle.containsKey("android.messagingStyleUser")) {
            return new H();
        }
        if (bundle.containsKey("android.picture") || bundle.containsKey("android.pictureIcon")) {
            return new C0278s();
        }
        if (bundle.containsKey("android.bigText")) {
            return new C0279t();
        }
        if (bundle.containsKey("android.textLines")) {
            return new A();
        }
        if (bundle.containsKey("android.callType")) {
            return new C0283x();
        }
        if (bundle.containsKey("android.progressSegments") || bundle.containsKey("android.progressPoints")) {
            return new M();
        }
        String string = bundle.getString("android.template");
        if (string == null) {
            return null;
        }
        if (string.equals(Notification.BigPictureStyle.class.getName())) {
            return new C0278s();
        }
        if (string.equals(Notification.BigTextStyle.class.getName())) {
            return new C0279t();
        }
        if (string.equals(Notification.InboxStyle.class.getName())) {
            return new A();
        }
        if (Build.VERSION.SDK_INT >= 36 && string.equals(Notification.ProgressStyle.class.getName())) {
            return new M();
        }
        if (string.equals(Notification.MessagingStyle.class.getName())) {
            return new H();
        }
        if (string.equals(Notification.DecoratedCustomViewStyle.class.getName())) {
            return new C0285z();
        }
        return null;
    }

    public static N constructStyleForExtras(Bundle bundle) {
        N constructCompatStyleForBundle = constructCompatStyleForBundle(bundle);
        if (constructCompatStyleForBundle == null) {
            return null;
        }
        try {
            constructCompatStyleForBundle.restoreFromCompatExtras(bundle);
            return constructCompatStyleForBundle;
        } catch (ClassCastException unused) {
            return null;
        }
    }

    public static N extractStyleFromNotification(Notification notification) {
        Bundle bundle = notification.extras;
        if (bundle == null) {
            return null;
        }
        return constructStyleForExtras(bundle);
    }

    public void addCompatExtras(Bundle bundle) {
        if (this.mSummaryTextSet) {
            bundle.putCharSequence("android.summaryText", this.mSummaryText);
        }
        CharSequence charSequence = this.mBigContentTitle;
        if (charSequence != null) {
            bundle.putCharSequence("android.title.big", charSequence);
        }
        String className = getClassName();
        if (className != null) {
            bundle.putString("androidx.core.app.extra.COMPAT_TEMPLATE", className);
        }
    }

    public void apply(InterfaceC0271k interfaceC0271k) {
    }

    public String getClassName() {
        return null;
    }

    public RemoteViews makeBigContentView(InterfaceC0271k interfaceC0271k) {
        return null;
    }

    public RemoteViews makeContentView(InterfaceC0271k interfaceC0271k) {
        return null;
    }

    public RemoteViews makeHeadsUpContentView(InterfaceC0271k interfaceC0271k) {
        return null;
    }

    public void restoreFromCompatExtras(Bundle bundle) {
        if (bundle.containsKey("android.summaryText")) {
            this.mSummaryText = bundle.getCharSequence("android.summaryText");
            this.mSummaryTextSet = true;
        }
        this.mBigContentTitle = bundle.getCharSequence("android.title.big");
    }

    public void setBuilder(C0280u c0280u) {
        if (this.mBuilder != c0280u) {
            this.mBuilder = c0280u;
            if (c0280u != null) {
                c0280u.q(this);
            }
        }
    }
}
