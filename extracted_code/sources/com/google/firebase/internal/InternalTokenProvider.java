package com.google.firebase.internal;

import com.google.android.gms.tasks.Task;

/* loaded from: classes.dex */
public interface InternalTokenProvider {
    Task getAccessToken(boolean z5);

    String getUid();
}
