package com.google.firebase.messaging;

import android.content.Context;
import android.content.Intent;
import android.util.Base64;
import android.util.Log;
import androidx.appcompat.widget.C1243n0;
import com.google.android.gms.common.util.PlatformVersion;
import com.google.android.gms.tasks.Task;
import tc.C4881q;
import tc.InterfaceC4867c;

/* loaded from: classes.dex */
public class FcmBroadcastProcessor {

    /* renamed from: c, reason: collision with root package name */
    public static final Object f33064c = new Object();

    /* renamed from: d, reason: collision with root package name */
    public static L f33065d;

    /* renamed from: a, reason: collision with root package name */
    public final Context f33066a;

    /* renamed from: b, reason: collision with root package name */
    public final V2.w f33067b = new V2.w(0);

    public FcmBroadcastProcessor(Context context) {
        this.f33066a = context;
    }

    public static C4881q a(Context context, Intent intent, boolean z5) {
        L l10;
        Log.isLoggable("FirebaseMessaging", 3);
        synchronized (f33064c) {
            try {
                if (f33065d == null) {
                    f33065d = new L(context);
                }
                l10 = f33065d;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (!z5) {
            return l10.b(intent).g(new V2.w(0), new C1243n0(8));
        }
        if (ServiceStarter.a().c(context)) {
            H.b(context, l10, intent);
        } else {
            l10.b(intent);
        }
        return androidx.room.I.Y0(-1);
    }

    public Task process(final Intent intent) {
        String stringExtra = intent.getStringExtra("gcm.rawData64");
        if (stringExtra != null) {
            intent.putExtra("rawData", Base64.decode(stringExtra, 0));
            intent.removeExtra("gcm.rawData64");
        }
        boolean isAtLeastO = PlatformVersion.isAtLeastO();
        final Context context = this.f33066a;
        boolean z5 = isAtLeastO && context.getApplicationInfo().targetSdkVersion >= 26;
        final boolean z6 = (intent.getFlags() & 268435456) != 0;
        if (z5 && !z6) {
            return a(context, intent, z6);
        }
        Na.C c2 = new Na.C(2, context, intent);
        V2.w wVar = this.f33067b;
        return androidx.room.I.O(wVar, c2).h(wVar, new InterfaceC4867c() { // from class: com.google.firebase.messaging.i
            @Override // tc.InterfaceC4867c
            public final Object e(Task task) {
                return (PlatformVersion.isAtLeastO() && ((Integer) task.j()).intValue() == 402) ? FcmBroadcastProcessor.a(context, intent, z6).g(new ExecutorC2638h(0), new Sd.a(15)) : task;
            }
        });
    }
}
