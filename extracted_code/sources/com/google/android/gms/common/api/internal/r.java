package com.google.android.gms.common.api.internal;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;

/* loaded from: classes3.dex */
public final class r extends BroadcastReceiver {

    /* renamed from: a, reason: collision with root package name */
    public Context f28911a;

    /* renamed from: b, reason: collision with root package name */
    public final AbstractC2045q f28912b;

    public r(AbstractC2045q abstractC2045q) {
        this.f28912b = abstractC2045q;
    }

    public final void a(Context context) {
        this.f28911a = context;
    }

    public final synchronized void b() {
        try {
            Context context = this.f28911a;
            if (context != null) {
                context.unregisterReceiver(this);
            }
            this.f28911a = null;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        Uri data = intent.getData();
        if ("com.google.android.gms".equals(data != null ? data.getSchemeSpecificPart() : null)) {
            this.f28912b.a();
            b();
        }
    }
}
