package com.shakebugs.shake.internal;

import android.content.Context;
import java.lang.ref.WeakReference;

/* loaded from: classes4.dex */
public class u6 {

    /* renamed from: a, reason: collision with root package name */
    private final r6 f41245a;

    /* renamed from: b, reason: collision with root package name */
    private WeakReference f41246b;

    public u6(Context context) {
        this.f41245a = new r6(context);
    }

    public void a(WeakReference weakReference) {
        this.f41246b = weakReference;
    }

    public t6 a() {
        return new B2(this);
    }
}
