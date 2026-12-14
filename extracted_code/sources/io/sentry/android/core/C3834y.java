package io.sentry.android.core;

import io.sentry.transport.ITransportGate;

/* renamed from: io.sentry.android.core.y, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3834y implements ITransportGate {

    /* renamed from: a, reason: collision with root package name */
    public final SentryAndroidOptions f48692a;

    public C3834y(SentryAndroidOptions sentryAndroidOptions) {
        this.f48692a = sentryAndroidOptions;
    }

    @Override // io.sentry.transport.ITransportGate
    public final boolean isConnected() {
        int i10 = AbstractC3833x.f48687a[this.f48692a.getConnectionStatusProvider().v0().ordinal()];
        return i10 == 1 || i10 == 2 || i10 == 3;
    }
}
