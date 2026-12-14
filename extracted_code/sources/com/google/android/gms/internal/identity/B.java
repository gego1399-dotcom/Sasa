package com.google.android.gms.internal.identity;

import com.google.android.gms.common.api.internal.ListenerHolder;
import com.google.android.gms.location.s;

/* loaded from: classes3.dex */
public final class B extends s {

    /* renamed from: q, reason: collision with root package name */
    public final x f29488q;

    public B(x xVar) {
        super("com.google.android.gms.location.ILocationCallback", 3);
        this.f29488q = xVar;
    }

    public final void I0(ListenerHolder listenerHolder) {
        this.f29488q.e(listenerHolder);
    }

    public final void J0() {
        this.f29488q.b().notifyListener(new A(this));
    }

    public final void K0() {
        this.f29488q.b().clear();
    }
}
