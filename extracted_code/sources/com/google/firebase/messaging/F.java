package com.google.firebase.messaging;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Log;
import java.util.concurrent.TimeUnit;

/* loaded from: classes3.dex */
public final class F extends BroadcastReceiver {

    /* renamed from: a, reason: collision with root package name */
    public G f33063a;

    @Override // android.content.BroadcastReceiver
    public final synchronized void onReceive(Context context, Intent intent) {
        G g8 = this.f33063a;
        if (g8 == null) {
            return;
        }
        if (g8.c()) {
            Log.isLoggable("FirebaseMessaging", 3);
            G g9 = this.f33063a;
            g9.f33074d.f33059f.schedule(g9, 0L, TimeUnit.SECONDS);
            context.unregisterReceiver(this);
            this.f33063a = null;
        }
    }
}
