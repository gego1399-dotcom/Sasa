package com.google.android.gms.common.api.internal;

/* renamed from: com.google.android.gms.common.api.internal.j, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class RunnableC2038j implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C2039k f28886a;

    public RunnableC2038j(C2039k c2039k) {
        this.f28886a = c2039k;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C2040l c2040l = this.f28886a.f28887a;
        c2040l.f28890b.disconnect(c2040l.f28890b.getClass().getName().concat(" disconnecting because it was signed out."));
    }
}
