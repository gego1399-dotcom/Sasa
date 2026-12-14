package com.google.android.gms.common.stats;

import android.content.Context;
import android.content.Intent;
import java.util.List;

@Deprecated
/* loaded from: classes3.dex */
public class WakeLockTracker {

    /* renamed from: a, reason: collision with root package name */
    public static final WakeLockTracker f29236a = new WakeLockTracker();

    public static WakeLockTracker getInstance() {
        return f29236a;
    }

    public void registerAcquireEvent(Context context, Intent intent, String str, String str2, String str3, int i10, String str4) {
    }

    public void registerDeadlineEvent(Context context, String str, String str2, String str3, int i10, List<String> list, boolean z5, long j10) {
    }

    public void registerEvent(Context context, String str, int i10, String str2, String str3, String str4, int i11, List<String> list) {
    }

    public void registerReleaseEvent(Context context, Intent intent) {
    }

    public void registerEvent(Context context, String str, int i10, String str2, String str3, String str4, int i11, List<String> list, long j10) {
    }
}
