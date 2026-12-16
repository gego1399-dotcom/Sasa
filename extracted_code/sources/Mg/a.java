package Mg;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import com.sanad.R;
import com.sanad.SanadApplication;

/* loaded from: classes.dex */
public abstract class a {
    public static void a(NotificationManager notificationManager, SanadApplication sanadApplication, int i10, int i11, int i12, int i13) {
        int i14 = (i13 & 32) != 0 ? 3 : 4;
        boolean z5 = (i13 & 64) == 0;
        NotificationChannel notificationChannel = new NotificationChannel(sanadApplication.getString(i10), sanadApplication.getString(i11), i14);
        notificationChannel.setDescription(sanadApplication.getString(i12));
        notificationChannel.enableLights(true);
        notificationChannel.setLightColor(sanadApplication.getColor(R.color.ds_primary_100));
        notificationChannel.enableVibration(z5);
        notificationChannel.setVibrationPattern(new long[]{100, 200, 300, 400, 500, 400, 300, 200, 400});
        notificationManager.createNotificationChannel(notificationChannel);
    }
}
