package io.sentry.clientreport;

import io.sentry.DataCategory;
import io.sentry.SentryEnvelope;
import io.sentry.V0;

/* loaded from: classes.dex */
public interface IClientReportRecorder {
    void a(DiscardReason discardReason, DataCategory dataCategory);

    void c(DiscardReason discardReason, SentryEnvelope sentryEnvelope);

    void d(DiscardReason discardReason, DataCategory dataCategory, long j10);

    void f(DiscardReason discardReason, V0 v02);

    SentryEnvelope j(SentryEnvelope sentryEnvelope);
}
