package io.sentry.android.replay.capture;

import io.sentry.Hint;
import io.sentry.IScopes;
import io.sentry.ReplayRecording;
import io.sentry.SentryReplayEvent;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class m extends o {

    /* renamed from: a, reason: collision with root package name */
    public final SentryReplayEvent f48805a;

    /* renamed from: b, reason: collision with root package name */
    public final ReplayRecording f48806b;

    public m(SentryReplayEvent sentryReplayEvent, ReplayRecording replayRecording) {
        this.f48805a = sentryReplayEvent;
        this.f48806b = replayRecording;
    }

    public final void a(IScopes iScopes, Hint hint) {
        if (iScopes != null) {
            hint.setReplayRecording(this.f48806b);
            Unit unit = Unit.INSTANCE;
            iScopes.captureReplay(this.f48805a, hint);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return Intrinsics.areEqual(this.f48805a, mVar.f48805a) && Intrinsics.areEqual(this.f48806b, mVar.f48806b);
    }

    public final int hashCode() {
        return this.f48806b.hashCode() + (this.f48805a.hashCode() * 31);
    }

    public final String toString() {
        return "Created(replay=" + this.f48805a + ", recording=" + this.f48806b + ')';
    }
}
