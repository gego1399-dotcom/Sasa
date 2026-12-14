package io.sentry.android.core.performance;

import P4.RunnableC0690i;
import android.view.Window;
import io.sentry.android.core.internal.gestures.j;

/* loaded from: classes4.dex */
public final class i extends j {

    /* renamed from: b, reason: collision with root package name */
    public final RunnableC0690i f48623b;

    public i(Window.Callback callback, RunnableC0690i runnableC0690i) {
        super(callback);
        this.f48623b = runnableC0690i;
    }

    @Override // io.sentry.android.core.internal.gestures.j, android.view.Window.Callback
    public final void onContentChanged() {
        super.onContentChanged();
        this.f48623b.run();
    }
}
