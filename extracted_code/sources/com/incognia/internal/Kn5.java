package com.incognia.internal;

import android.app.ActivityManager;

/* loaded from: classes.dex */
public final class Kn5 {
    public static hCR b(ActivityManager.MemoryInfo memoryInfo) {
        return new hCR(Long.valueOf(memoryInfo.totalMem), CnH.b(CnH.f35271b, 34, 0, 2) ? Long.valueOf(memoryInfo.advertisedMem) : null);
    }
}
