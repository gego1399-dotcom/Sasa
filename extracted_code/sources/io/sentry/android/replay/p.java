package io.sentry.android.replay;

import io.sentry.IScope;
import io.sentry.ScopeCallback;
import kotlin.jvm.internal.Ref;

/* loaded from: classes4.dex */
public final /* synthetic */ class p implements ScopeCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f48858a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Ref.ObjectRef f48859b;

    public /* synthetic */ p(Ref.ObjectRef objectRef, int i10) {
        this.f48858a = i10;
        this.f48859b = objectRef;
    }

    @Override // io.sentry.ScopeCallback
    public final void run(IScope iScope) {
        switch (this.f48858a) {
            case 0:
                ReplayIntegration.onScreenshotRecorded$lambda$2(this.f48859b, iScope);
                break;
            default:
                ReplayIntegration.onScreenshotRecorded$lambda$0(this.f48859b, iScope);
                break;
        }
    }
}
