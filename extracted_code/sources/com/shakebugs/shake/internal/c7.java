package com.shakebugs.shake.internal;

import E1.C0279t;
import E1.C0280u;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.shakebugs.shake.R;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class c7 {

    /* renamed from: b, reason: collision with root package name */
    public static final a f40374b = new a(null);

    /* renamed from: a, reason: collision with root package name */
    private final Context f40375a;

    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public c7(Context context) {
        Intrinsics.d(context, "context");
        this.f40375a = context;
    }

    private final void b() {
        NotificationChannel notificationChannel = new NotificationChannel("screen_recording", "Screen recording", 3);
        notificationChannel.setSound(null, null);
        Object systemService = this.f40375a.getSystemService(RemoteMessageConst.NOTIFICATION);
        Intrinsics.b(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        ((NotificationManager) systemService).createNotificationChannel(notificationChannel);
    }

    public final Notification a() {
        b();
        C0279t c0279t = new C0279t();
        c0279t.f3730a = C0280u.c(this.f40375a.getString(R.string.shake_sdk_notification_screen_recording_message));
        C0280u c0280u = new C0280u(this.f40375a, "screen_recording");
        int i10 = R.drawable.shake_sdk_ic_notification_screen_recording;
        Notification notification = c0280u.f3731A;
        notification.icon = i10;
        c0280u.f3737e = C0280u.c(this.f40375a.getString(R.string.shake_sdk_notification_screen_recording_title));
        c0280u.f3747q = this.f40375a.getColor(R.color.shake_sdk_error_color);
        c0280u.q(c0279t);
        c0280u.j(0);
        notification.vibrate = new long[]{0};
        Notification b7 = c0280u.b();
        Intrinsics.c(b7, "Builder(context, NOTIFIC…0L))\n            .build()");
        return b7;
    }
}
