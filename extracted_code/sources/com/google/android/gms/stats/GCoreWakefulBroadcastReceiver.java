package com.google.android.gms.stats;

import android.content.Context;
import android.content.Intent;
import q2.AbstractC4637a;

/* loaded from: classes3.dex */
public abstract class GCoreWakefulBroadcastReceiver extends AbstractC4637a {
    public static boolean completeWakefulIntent(Context context, Intent intent) {
        if (intent == null) {
            return false;
        }
        return AbstractC4637a.a(intent);
    }
}
