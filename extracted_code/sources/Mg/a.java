package Mg;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import com.talabat.R;
import com.talabat.TalabatApplication;

/* loaded from: classes.dex */
public abstract class a {
    public static void a(NotificationManager notificationManager, TalabatApplication talabatApplication, int i10, int i11, int i12, int i13) {
        int i14 = (i13 & 32) != 0 ? 3 : 4;
        boolean z5 = (i13 & 64) == 0;
        NotificationChannel notificationChannel = new NotificationChannel(talabatApplication.getString(i10), talabatApplication.getString(i11), i14);
        notificationChannel.setDescription(talabatApplication.getString(i12));
        notificationChannel.enableLights(true);
        notificationChannel.setLightColor(talabatApplication.getColor(R.color.ds_primary_100));
        notificationChannel.enableVibration(z5);
        notificationChannel.setVibrationPattern(new long[]{100, 200, 300, 400, 500, 400, 300, 200, 400});
        notificationManager.createNotificationChannel(notificationChannel);
    }
}
