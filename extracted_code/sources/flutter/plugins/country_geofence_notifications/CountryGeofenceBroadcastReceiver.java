package flutter.plugins.country_geofence_notifications;

import Ch.a;
import Ch.b;
import E1.C0280u;
import android.R;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.util.Log;
import androidx.core.app.NotificationManagerCompat;
import com.adjust.sdk.network.ErrorCodes;
import com.google.android.gms.common.api.CommonStatusCodes;
import com.google.android.gms.location.Geofence;
import com.google.android.gms.location.GeofencingEvent;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lflutter/plugins/country_geofence_notifications/CountryGeofenceBroadcastReceiver;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "country_geofence_notifications_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class CountryGeofenceBroadcastReceiver extends BroadcastReceiver {

    /* renamed from: a, reason: collision with root package name */
    public static final ExecutorService f44849a = Executors.newSingleThreadExecutor();

    public static void a(Context context, GeofencingEvent geofencingEvent) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("country_geofence_prefs", 0);
        List<Geofence> triggeringGeofences = geofencingEvent.getTriggeringGeofences();
        if (triggeringGeofences != null) {
            Iterator<T> it = triggeringGeofences.iterator();
            while (it.hasNext()) {
                String requestId = ((Geofence) it.next()).getRequestId();
                Intrinsics.c(requestId, "getRequestId(...)");
                String N12 = StringsKt.N1(requestId, "country_geofence_notification_identifier_");
                String a2 = StringsKt.a2(N12, ":");
                String X12 = StringsKt.X1(N12, ":", N12);
                a aVar = a.f2712a;
                aVar.a(context, "entered", a2, X12);
                String concat = "geofence_".concat(X12);
                String string = sharedPreferences.getString(concat + "_title", null);
                if (string != null) {
                    String string2 = sharedPreferences.getString(concat + "_body", null);
                    if (string2 != null) {
                        String string3 = sharedPreferences.getString(concat + "_deeplink", "");
                        String str = string3 != null ? string3 : "";
                        int i10 = context.getApplicationInfo().flags;
                        NotificationChannel notificationChannel = new NotificationChannel("country_geofence_channel", "Country Geofence Notifications", 3);
                        Object systemService = context.getSystemService(RemoteMessageConst.NOTIFICATION);
                        Intrinsics.b(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
                        ((NotificationManager) systemService).createNotificationChannel(notificationChannel);
                        Intent intent = str.length() > 0 ? new Intent("android.intent.action.VIEW", Uri.parse(str)) : context.getPackageManager().getLaunchIntentForPackage(context.getPackageName());
                        if (intent == null) {
                            intent = new Intent();
                        }
                        intent.setFlags(335544320);
                        PendingIntent activity = PendingIntent.getActivity(context, requestId.hashCode(), intent, 201326592);
                        C0280u c0280u = new C0280u(context, "country_geofence_channel");
                        c0280u.f3731A.icon = R.drawable.ic_dialog_info;
                        c0280u.f3737e = C0280u.c(string);
                        c0280u.f3738f = C0280u.c(string2);
                        c0280u.f3742j = 0;
                        c0280u.k(16, true);
                        c0280u.f3739g = activity;
                        Notification b7 = c0280u.b();
                        Intrinsics.c(b7, "build(...)");
                        try {
                            NotificationManagerCompat.from(context).notify(requestId, requestId.hashCode(), b7);
                            aVar.a(context, "shown", a2, X12);
                            int i11 = context.getApplicationInfo().flags;
                        } catch (SecurityException e10) {
                            Log.e("CountryGeofenceReceiver", "POST_NOTIFICATIONS permission not granted: " + e10.getMessage());
                        }
                    }
                }
            }
        }
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        String str;
        Intrinsics.d(context, "context");
        Intrinsics.d(intent, "intent");
        GeofencingEvent fromIntent = GeofencingEvent.fromIntent(intent);
        if (fromIntent == null) {
            return;
        }
        if (!fromIntent.hasError()) {
            if (fromIntent.getGeofenceTransition() != 1) {
                return;
            }
            f44849a.execute(new b(this, context, fromIntent, goAsync()));
            return;
        }
        int errorCode = fromIntent.getErrorCode();
        switch (errorCode) {
            case 1000:
                str = "GEOFENCE_NOT_AVAILABLE";
                break;
            case 1001:
                str = "GEOFENCE_TOO_MANY_GEOFENCES";
                break;
            case 1002:
                str = "GEOFENCE_TOO_MANY_PENDING_INTENTS";
                break;
            case 1003:
            default:
                str = CommonStatusCodes.a(errorCode);
                break;
            case ErrorCodes.PROTOCOL_EXCEPTION /* 1004 */:
                str = "GEOFENCE_INSUFFICIENT_LOCATION_PERMISSION";
                break;
        }
        Intrinsics.c(str, "getStatusCodeString(...)");
        Log.e("CountryGeofenceReceiver", "Geofencing error: ".concat(str));
    }
}
