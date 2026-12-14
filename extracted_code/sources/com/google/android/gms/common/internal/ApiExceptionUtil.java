package com.google.android.gms.common.internal;

import com.google.android.gms.common.api.Status;

/* loaded from: classes.dex */
public class ApiExceptionUtil {
    public static Fb.c fromStatus(Status status) {
        return status.f28745c != null ? new Fb.i(status) : new Fb.c(status);
    }
}
