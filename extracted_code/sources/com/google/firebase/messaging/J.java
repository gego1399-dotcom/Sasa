package com.google.firebase.messaging;

import android.os.Binder;
import android.os.Process;
import android.util.Log;

/* loaded from: classes.dex */
public final class J extends Binder {

    /* renamed from: a, reason: collision with root package name */
    public final I f33079a;

    public J(I i10) {
        this.f33079a = i10;
    }

    public final void a(K k10) {
        if (Binder.getCallingUid() != Process.myUid()) {
            throw new SecurityException("Binding only allowed within app");
        }
        Log.isLoggable("FirebaseMessaging", 3);
        this.f33079a.handle(k10.f33080a).b(new V2.w(0), new B5.K(15, k10));
    }
}
