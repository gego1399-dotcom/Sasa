package io.sentry.android.replay;

import io.sentry.IScope;
import io.sentry.ScopeCallback;
import io.sentry.android.replay.ReplayIntegration;
import io.sentry.protocol.SentryId;

/* loaded from: classes4.dex */
public final /* synthetic */ class o implements ScopeCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f48856a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f48857b;

    public /* synthetic */ o(int i10, Object obj) {
        this.f48856a = i10;
        this.f48857b = obj;
    }

    @Override // io.sentry.ScopeCallback
    public final void run(IScope iScope) {
        switch (this.f48856a) {
            case 0:
                ReplayIntegration.captureReplay$lambda$0((ReplayIntegration.ReplayState) this.f48857b, iScope);
                break;
            default:
                ReplayIntegration.captureCurrentReplay$lambda$0((SentryId) this.f48857b, iScope);
                break;
        }
    }
}
