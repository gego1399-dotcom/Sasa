package com.google.android.gms.internal.measurement;

import android.util.Pair;
import com.google.android.gms.common.api.GoogleApi;
import com.google.android.gms.common.api.internal.TaskApiCall;
import com.google.android.gms.tasks.Task;

/* renamed from: com.google.android.gms.internal.measurement.l5, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2230l5 extends GoogleApi {
    public static final /* synthetic */ int m = 0;

    static {
        Pair.create(new C2215k0(8), androidx.room.I.Y0(null));
    }

    public final Task c(String str) {
        return doRead(TaskApiCall.builder().run(new K6(str, 2)).build());
    }
}
