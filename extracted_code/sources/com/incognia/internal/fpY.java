package com.incognia.internal;

import android.content.Context;

/* loaded from: classes.dex */
public final class fpY {

    /* renamed from: b, reason: collision with root package name */
    public final Context f37233b;

    public fpY(Context context) {
        this.f37233b = context;
    }

    public final boolean b() {
        return (this.f37233b.getApplicationInfo().flags & 2) != 0;
    }
}
