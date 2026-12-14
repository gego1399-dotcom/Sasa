package io.sentry;

import io.sentry.rrweb.RRWebEvent;

/* loaded from: classes.dex */
public interface ReplayBreadcrumbConverter {
    RRWebEvent a(Breadcrumb breadcrumb);
}
