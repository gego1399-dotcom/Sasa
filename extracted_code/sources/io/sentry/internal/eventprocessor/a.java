package io.sentry.internal.eventprocessor;

import io.sentry.EventProcessor;

/* loaded from: classes4.dex */
public final class a implements Comparable {

    /* renamed from: a, reason: collision with root package name */
    public final EventProcessor f49154a;

    /* renamed from: b, reason: collision with root package name */
    public final long f49155b;

    public a(EventProcessor eventProcessor, Long l10) {
        this.f49154a = eventProcessor;
        if (l10 == null) {
            this.f49155b = System.nanoTime();
        } else {
            this.f49155b = l10.longValue();
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Long.compare(this.f49155b, ((a) obj).f49155b);
    }
}
