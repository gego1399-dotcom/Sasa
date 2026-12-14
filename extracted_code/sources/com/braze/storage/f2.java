package com.braze.storage;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class f2 {

    /* renamed from: a, reason: collision with root package name */
    public final h2 f25179a;

    public f2(Context context, String userId, String apiKey) {
        Intrinsics.d(context, "context");
        Intrinsics.d(userId, "userId");
        Intrinsics.d(apiKey, "apiKey");
        this.f25179a = new h2(context, userId, apiKey);
    }
}
