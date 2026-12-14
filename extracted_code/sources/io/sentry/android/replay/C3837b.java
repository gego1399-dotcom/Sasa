package io.sentry.android.replay;

import io.sentry.Breadcrumb;
import io.sentry.Hint;
import io.sentry.SentryOptions;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: io.sentry.android.replay.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3837b implements SentryOptions.BeforeBreadcrumbCallback {

    /* renamed from: a, reason: collision with root package name */
    public final SentryOptions.BeforeBreadcrumbCallback f48753a;

    public C3837b(C3840e c3840e, SentryOptions.BeforeBreadcrumbCallback beforeBreadcrumbCallback) {
        this.f48753a = beforeBreadcrumbCallback;
    }

    @Override // io.sentry.SentryOptions.BeforeBreadcrumbCallback
    public final Breadcrumb execute(Breadcrumb breadcrumb, Hint hint) {
        Intrinsics.d(breadcrumb, "breadcrumb");
        Intrinsics.d(hint, "hint");
        SentryOptions.BeforeBreadcrumbCallback beforeBreadcrumbCallback = this.f48753a;
        if (beforeBreadcrumbCallback != null) {
            breadcrumb = beforeBreadcrumbCallback.execute(breadcrumb, hint);
        }
        if (breadcrumb != null && (Intrinsics.areEqual(breadcrumb.getType(), "http") || Intrinsics.areEqual(breadcrumb.getCategory(), "http"))) {
            hint.get("sentry:replayNetworkDetails");
        }
        return breadcrumb;
    }
}
