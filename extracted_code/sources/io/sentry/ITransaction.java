package io.sentry;

import io.sentry.protocol.SentryId;

/* loaded from: classes.dex */
public interface ITransaction extends ISpan {
    void d(B1 b12, boolean z5, Hint hint);

    void e(String str, io.sentry.protocol.y yVar);

    SentryId g();

    String getName();

    ISpan o();

    void p();
}
