package E1;

import android.app.Notification;
import android.graphics.drawable.Icon;
import java.util.List;

/* loaded from: classes3.dex */
public abstract class J {
    public static void a(Notification.ProgressStyle progressStyle, int i10) {
        progressStyle.setProgress(i10);
    }

    public static void b(Notification.ProgressStyle progressStyle, Icon icon) {
        progressStyle.setProgressEndIcon(icon);
    }

    public static void c(Notification.ProgressStyle progressStyle, boolean z5) {
        progressStyle.setProgressIndeterminate(z5);
    }

    public static void d(Notification.ProgressStyle progressStyle, List<K> list) {
        for (K k10 : list) {
            progressStyle.addProgressPoint(new Notification.ProgressStyle.Point(k10.f3636a).setColor(k10.f3638c).setId(k10.f3637b));
        }
    }

    public static void e(Notification.ProgressStyle progressStyle, List<L> list) {
        for (L l10 : list) {
            progressStyle.addProgressSegment(new Notification.ProgressStyle.Segment(l10.f3639a).setColor(l10.f3641c).setId(l10.f3640b));
        }
    }

    public static void f(Notification.ProgressStyle progressStyle, Icon icon) {
        progressStyle.setProgressStartIcon(icon);
    }

    public static void g(Notification.ProgressStyle progressStyle, Icon icon) {
        progressStyle.setProgressTrackerIcon(icon);
    }

    public static void h(Notification.ProgressStyle progressStyle, boolean z5) {
        progressStyle.setStyledByProgress(z5);
    }
}
