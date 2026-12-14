package com.google.android.gms.internal.identity;

import com.google.android.gms.location.v;

/* loaded from: classes3.dex */
public final class E extends v {

    /* renamed from: q, reason: collision with root package name */
    public final x f29490q;

    public E(x xVar) {
        super("com.google.android.gms.location.ILocationListener", 3);
        this.f29490q = xVar;
    }

    public final void a() {
        this.f29490q.b().notifyListener(new D(this));
    }
}
