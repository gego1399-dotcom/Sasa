package com.google.firebase.messaging;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.common.api.Status;
import java.lang.ref.WeakReference;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes3.dex */
public final class z extends BroadcastReceiver {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33164a = 0;

    /* renamed from: b, reason: collision with root package name */
    public Object f33165b;

    /* renamed from: c, reason: collision with root package name */
    public Object f33166c;

    public z(A a2) {
        this.f33165b = a2;
    }

    public void a() {
        Log.isLoggable("FirebaseMessaging", 3);
        IntentFilter intentFilter = new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE");
        A a2 = (A) this.f33165b;
        if (a2 != null) {
            Context applicationContext = a2.f33038c.getApplicationContext();
            this.f33166c = applicationContext;
            applicationContext.registerReceiver(this, intentFilter);
        }
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        Status status;
        switch (this.f33164a) {
            case 0:
                A a2 = (A) this.f33165b;
                if (a2 != null && a2.a()) {
                    Log.isLoggable("FirebaseMessaging", 3);
                    A a10 = (A) this.f33165b;
                    a10.f33038c.enqueueTaskWithDelaySeconds(a10, 0L);
                    Context context2 = (Context) this.f33166c;
                    if (context2 != null) {
                        context2.unregisterReceiver(this);
                    }
                    this.f33165b = null;
                    break;
                }
                break;
            default:
                WeakReference weakReference = (WeakReference) this.f33165b;
                if ("com.google.android.gms.auth.api.phone.SMS_RETRIEVED".equals(intent.getAction()) && weakReference.get() != null) {
                    ((eg.g) weakReference.get()).f44090a.unregisterReceiver(this);
                    Bundle extras = intent.getExtras();
                    if (extras != null && (status = (Status) extras.get("com.google.android.gms.auth.api.phone.EXTRA_STATUS")) != null && status.f28743a == 0) {
                        String str = (String) extras.get("com.google.android.gms.auth.api.phone.EXTRA_SMS_MESSAGE");
                        Pattern compile = Pattern.compile((String) this.f33166c);
                        if (str != null) {
                            Matcher matcher = compile.matcher(str);
                            if (!matcher.find()) {
                                ((eg.g) weakReference.get()).f44092c.a("smscode", str, null);
                                break;
                            } else {
                                ((eg.g) weakReference.get()).f44092c.a("smscode", matcher.group(0), null);
                                break;
                            }
                        }
                    }
                }
                break;
        }
    }

    public z(WeakReference weakReference, String str) {
        this.f33165b = weakReference;
        this.f33166c = str;
    }
}
