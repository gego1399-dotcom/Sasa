package io.sentry;

import io.sentry.protocol.Contexts;
import io.sentry.protocol.Request;
import io.sentry.protocol.SentryId;
import io.sentry.protocol.User;
import java.util.Collection;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
public interface IScopeObserver {
    void a(Map map);

    void addBreadcrumb(Breadcrumb breadcrumb);

    void b(Collection collection);

    void c(z1 z1Var, Scope scope);

    void d(Contexts contexts);

    void e(Request request);

    void f();

    void g(Map map);

    void h(Attachment attachment);

    void removeExtra(String str);

    void removeTag(String str);

    void setExtra(String str, String str2);

    void setFingerprint(List list);

    void setLevel(SentryLevel sentryLevel);

    void setReplayId(SentryId sentryId);

    void setTag(String str, String str2);

    void setTransaction(String str);

    void setUser(User user);
}
