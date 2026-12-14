package io.sentry.android.core;

import io.sentry.CompositePerformanceCollector;
import io.sentry.android.core.internal.util.SentryFrameMetricsCollector;
import java.util.concurrent.ConcurrentLinkedDeque;

/* renamed from: io.sentry.android.core.h0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3818h0 {

    /* renamed from: a, reason: collision with root package name */
    public final SentryFrameMetricsCollector f48389a;

    /* renamed from: b, reason: collision with root package name */
    public String f48390b = null;

    /* renamed from: c, reason: collision with root package name */
    public CompositePerformanceCollector f48391c = null;

    /* renamed from: d, reason: collision with root package name */
    public String f48392d = null;

    /* renamed from: e, reason: collision with root package name */
    public final ConcurrentLinkedDeque f48393e = new ConcurrentLinkedDeque();

    /* renamed from: f, reason: collision with root package name */
    public final ConcurrentLinkedDeque f48394f = new ConcurrentLinkedDeque();

    /* renamed from: g, reason: collision with root package name */
    public final ConcurrentLinkedDeque f48395g = new ConcurrentLinkedDeque();

    /* renamed from: h, reason: collision with root package name */
    public long f48396h = 0;

    public C3818h0(SentryFrameMetricsCollector sentryFrameMetricsCollector) {
        this.f48389a = sentryFrameMetricsCollector;
    }
}
