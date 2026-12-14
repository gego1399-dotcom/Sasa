package com.adjust.sdk;

import io.sentry.SentryBaseEvent;

/* loaded from: classes.dex */
public final class N implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24165a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AttributionHandler f24166b;

    public /* synthetic */ N(AttributionHandler attributionHandler, int i10) {
        this.f24165a = i10;
        this.f24166b = attributionHandler;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f24165a) {
            case 0:
                this.f24166b.sendAttributionRequest();
                break;
            case 1:
                AttributionHandler attributionHandler = this.f24166b;
                attributionHandler.lastInitiatedBy = SentryBaseEvent.JsonKeys.SDK;
                attributionHandler.getAttributionI(0L);
                break;
            default:
                this.f24166b.sendAttributionRequestI();
                break;
        }
    }
}
