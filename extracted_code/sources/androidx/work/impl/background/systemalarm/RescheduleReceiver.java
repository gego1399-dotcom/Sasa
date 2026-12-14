package androidx.work.impl.background.systemalarm;

import O4.y;
import P4.w;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import java.util.Objects;

/* loaded from: classes.dex */
public class RescheduleReceiver extends BroadcastReceiver {

    /* renamed from: a, reason: collision with root package name */
    public static final String f22601a = y.d("RescheduleReceiver");

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        y c2 = y.c();
        Objects.toString(intent);
        c2.getClass();
        try {
            w a2 = w.a(context);
            BroadcastReceiver.PendingResult goAsync = goAsync();
            synchronized (w.m) {
                try {
                    BroadcastReceiver.PendingResult pendingResult = a2.f12338i;
                    if (pendingResult != null) {
                        pendingResult.finish();
                    }
                    a2.f12338i = goAsync;
                    if (a2.f12337h) {
                        goAsync.finish();
                        a2.f12338i = null;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } catch (IllegalStateException e10) {
            y.c().b(f22601a, "Cannot reschedule jobs. WorkManager needs to be initialized via a ContentProvider#onCreate() or an Application#onCreate().", e10);
        }
    }
}
