package io.sentry.cache;

import io.sentry.Hint;
import io.sentry.SentryEnvelope;

/* loaded from: classes.dex */
public interface IEnvelopeCache extends Iterable {
    void k(SentryEnvelope sentryEnvelope);

    void o0(SentryEnvelope sentryEnvelope, Hint hint);

    default boolean t0(SentryEnvelope sentryEnvelope, Hint hint) {
        o0(sentryEnvelope, hint);
        return true;
    }
}
