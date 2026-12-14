package io.sentry;

import io.sentry.protocol.Contexts;
import io.sentry.protocol.Request;
import io.sentry.protocol.SentryId;
import java.util.Collection;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public abstract class C0 implements IScopeObserver {
    @Override // io.sentry.IScopeObserver
    public void a(Map map) {
    }

    @Override // io.sentry.IScopeObserver
    public void b(Collection collection) {
    }

    @Override // io.sentry.IScopeObserver
    public void d(Contexts contexts) {
    }

    @Override // io.sentry.IScopeObserver
    public void e(Request request) {
    }

    @Override // io.sentry.IScopeObserver
    public void f() {
    }

    @Override // io.sentry.IScopeObserver
    public void g(Map map) {
    }

    @Override // io.sentry.IScopeObserver
    public void h(Attachment attachment) {
    }

    @Override // io.sentry.IScopeObserver
    public void removeExtra(String str) {
    }

    @Override // io.sentry.IScopeObserver
    public void removeTag(String str) {
    }

    @Override // io.sentry.IScopeObserver
    public void setExtra(String str, String str2) {
    }

    @Override // io.sentry.IScopeObserver
    public void setFingerprint(List list) {
    }

    @Override // io.sentry.IScopeObserver
    public void setLevel(SentryLevel sentryLevel) {
    }

    @Override // io.sentry.IScopeObserver
    public void setReplayId(SentryId sentryId) {
    }

    @Override // io.sentry.IScopeObserver
    public void setTag(String str, String str2) {
    }

    @Override // io.sentry.IScopeObserver
    public void setTransaction(String str) {
    }
}
