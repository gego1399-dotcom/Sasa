package com.google.android.gms.measurement;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.PowerManager;
import android.util.SparseArray;
import io.flutter.plugin.platform.y;
import nc.C4390i0;
import nc.S;
import q2.AbstractC4637a;

/* loaded from: classes3.dex */
public final class AppMeasurementReceiver extends AbstractC4637a {

    /* renamed from: c, reason: collision with root package name */
    public y f30800c;

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (this.f30800c == null) {
            this.f30800c = new y(this);
        }
        y yVar = this.f30800c;
        yVar.getClass();
        S s6 = C4390i0.s(context, null, null, null).f52673g;
        C4390i0.m(s6);
        if (intent == null) {
            s6.f52431j.b("Receiver called with null intent");
            return;
        }
        String action = intent.getAction();
        s6.f52434o.c(action, "Local receiver got");
        if (!"com.google.android.gms.measurement.UPLOAD".equals(action)) {
            if ("com.android.vending.INSTALL_REFERRER".equals(action)) {
                s6.f52431j.b("Install Referrer Broadcasts are deprecated");
                return;
            }
            return;
        }
        Intent className = new Intent().setClassName(context, "com.google.android.gms.measurement.AppMeasurementService");
        className.setAction("com.google.android.gms.measurement.UPLOAD");
        s6.f52434o.b("Starting wakeful intent.");
        ((AppMeasurementReceiver) yVar.f47495b).getClass();
        SparseArray sparseArray = AbstractC4637a.f54268a;
        synchronized (sparseArray) {
            try {
                int i10 = AbstractC4637a.f54269b;
                int i11 = i10 + 1;
                AbstractC4637a.f54269b = i11;
                if (i11 <= 0) {
                    AbstractC4637a.f54269b = 1;
                }
                className.putExtra("androidx.contentpager.content.wakelockid", i10);
                ComponentName startService = context.startService(className);
                if (startService == null) {
                    return;
                }
                PowerManager.WakeLock newWakeLock = ((PowerManager) context.getSystemService("power")).newWakeLock(1, "androidx.core:wake:" + startService.flattenToShortString());
                newWakeLock.setReferenceCounted(false);
                newWakeLock.acquire(60000L);
                sparseArray.put(i10, newWakeLock);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
