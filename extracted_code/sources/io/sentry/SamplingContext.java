package io.sentry;

import java.util.Collections;
import java.util.Map;

/* loaded from: classes4.dex */
public final class SamplingContext {

    /* renamed from: a, reason: collision with root package name */
    public final TransactionContext f47933a;

    /* renamed from: b, reason: collision with root package name */
    public final Double f47934b;

    public SamplingContext(TransactionContext transactionContext, Double d7) {
        io.sentry.util.a.p(transactionContext, "transactionContexts is required");
        this.f47933a = transactionContext;
        this.f47934b = d7;
        Map map = Collections.EMPTY_MAP;
    }
}
