package com.incognia.internal;

import android.content.Context;

/* loaded from: classes.dex */
public final class KDK {

    /* renamed from: b, reason: collision with root package name */
    public final Context f35787b;

    public KDK(Context context) {
        this.f35787b = context;
    }

    public final boolean b(String str) {
        return this.f35787b.checkCallingOrSelfPermission(str) == 0;
    }
}
