package E1;

import android.app.Notification;
import android.app.NotificationChannel;
import android.media.AudioAttributes;
import android.net.Uri;
import android.os.Build;
import android.provider.Settings;

/* renamed from: E1.m, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C0273m {

    /* renamed from: a, reason: collision with root package name */
    public final String f3696a;

    /* renamed from: b, reason: collision with root package name */
    public final CharSequence f3697b;

    /* renamed from: c, reason: collision with root package name */
    public final int f3698c;

    /* renamed from: d, reason: collision with root package name */
    public final String f3699d;

    /* renamed from: e, reason: collision with root package name */
    public final String f3700e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f3701f;

    /* renamed from: g, reason: collision with root package name */
    public final Uri f3702g;

    /* renamed from: h, reason: collision with root package name */
    public final AudioAttributes f3703h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f3704i;

    /* renamed from: j, reason: collision with root package name */
    public final int f3705j;

    /* renamed from: k, reason: collision with root package name */
    public final boolean f3706k;

    /* renamed from: l, reason: collision with root package name */
    public final long[] f3707l;
    public final String m;
    public final String n;

    public C0273m(NotificationChannel notificationChannel) {
        String id2 = notificationChannel.getId();
        int importance = notificationChannel.getImportance();
        this.f3701f = true;
        this.f3702g = Settings.System.DEFAULT_NOTIFICATION_URI;
        this.f3705j = 0;
        id2.getClass();
        this.f3696a = id2;
        this.f3698c = importance;
        this.f3703h = Notification.AUDIO_ATTRIBUTES_DEFAULT;
        this.f3697b = notificationChannel.getName();
        this.f3699d = notificationChannel.getDescription();
        this.f3700e = notificationChannel.getGroup();
        this.f3701f = notificationChannel.canShowBadge();
        this.f3702g = notificationChannel.getSound();
        this.f3703h = notificationChannel.getAudioAttributes();
        this.f3704i = notificationChannel.shouldShowLights();
        this.f3705j = notificationChannel.getLightColor();
        this.f3706k = notificationChannel.shouldVibrate();
        this.f3707l = notificationChannel.getVibrationPattern();
        int i10 = Build.VERSION.SDK_INT;
        if (i10 >= 30) {
            this.m = AbstractC0272l.c(notificationChannel);
            this.n = AbstractC0272l.a(notificationChannel);
        }
        notificationChannel.canBypassDnd();
        notificationChannel.getLockscreenVisibility();
        if (i10 >= 29) {
            AbstractC0266f.a(notificationChannel);
        }
        if (i10 >= 30) {
            AbstractC0272l.e(notificationChannel);
        }
    }

    public final NotificationChannel a() {
        String str;
        String str2;
        int i10 = Build.VERSION.SDK_INT;
        NotificationChannel notificationChannel = new NotificationChannel(this.f3696a, this.f3697b, this.f3698c);
        notificationChannel.setDescription(this.f3699d);
        notificationChannel.setGroup(this.f3700e);
        notificationChannel.setShowBadge(this.f3701f);
        notificationChannel.setSound(this.f3702g, this.f3703h);
        notificationChannel.enableLights(this.f3704i);
        notificationChannel.setLightColor(this.f3705j);
        notificationChannel.setVibrationPattern(this.f3707l);
        notificationChannel.enableVibration(this.f3706k);
        if (i10 >= 30 && (str = this.m) != null && (str2 = this.n) != null) {
            AbstractC0272l.f(notificationChannel, str, str2);
        }
        return notificationChannel;
    }
}
