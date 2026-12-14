package io.sentry.transport;

import io.sentry.Hint;
import io.sentry.SentryEnvelope;
import io.sentry.cache.IEnvelopeCache;
import java.util.Collections;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class g implements IEnvelopeCache {

    /* renamed from: a, reason: collision with root package name */
    public static final g f49566a = new g();

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return Collections.emptyIterator();
    }

    @Override // io.sentry.cache.IEnvelopeCache
    public final void k(SentryEnvelope sentryEnvelope) {
    }

    @Override // io.sentry.cache.IEnvelopeCache
    public final void o0(SentryEnvelope sentryEnvelope, Hint hint) {
    }

    @Override // io.sentry.cache.IEnvelopeCache
    public final boolean t0(SentryEnvelope sentryEnvelope, Hint hint) {
        return false;
    }
}
