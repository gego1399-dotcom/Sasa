package com.google.android.gms.internal.measurement;

import android.app.ActivityManager;
import android.util.Log;

/* loaded from: classes3.dex */
public final /* synthetic */ class U6 implements gd.s {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ U6 f30005a = new U6();

    @Override // gd.s
    public final /* synthetic */ Object get() {
        ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
        boolean z5 = false;
        try {
            ActivityManager.getMyMemoryState(runningAppProcessInfo);
            new StringBuilder(String.valueOf(runningAppProcessInfo.importance).length() + 17);
            if (runningAppProcessInfo.importance >= 400) {
                z5 = true;
            }
        } catch (RuntimeException e10) {
            Log.w("PhenotypeProcessReaper", "Failed to retrieve memory state, not killing process.", e10);
        }
        return new Boolean(z5);
    }
}
