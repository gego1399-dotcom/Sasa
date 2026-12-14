package io.sentry.flutter;

import android.util.Log;
import io.sentry.Sentry;
import io.sentry.android.replay.capture.i;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.s;

/* loaded from: classes4.dex */
public final /* synthetic */ class b implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f49108a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c f49109b;

    public /* synthetic */ b(c cVar, int i10) {
        this.f49108a = i10;
        this.f49109b = cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f49108a) {
            case 0:
                c cVar = this.f49109b;
                try {
                    String sentryId = cVar.f49111b.getReplayId().toString();
                    Intrinsics.c(sentryId, "toString(...)");
                    s sVar = new s();
                    Sentry.configureScope(new i(2, sVar));
                    cVar.f49110a.replayStarted(sentryId, sVar.f50898a);
                    break;
                } catch (Exception e10) {
                    Log.w("Sentry", "Failed to start replay recorder", e10);
                    return;
                }
            case 1:
                try {
                    this.f49109b.f49110a.replayPaused();
                    break;
                } catch (Exception e11) {
                    Log.w("Sentry", "Failed to pause replay recorder", e11);
                    return;
                }
            case 2:
                try {
                    this.f49109b.f49110a.replayStopped();
                    break;
                } catch (Exception e12) {
                    Log.w("Sentry", "Failed to stop replay recorder", e12);
                    return;
                }
            case 3:
                try {
                    this.f49109b.f49110a.replayResumed();
                    break;
                } catch (Exception e13) {
                    Log.w("Sentry", "Failed to resume replay recorder", e13);
                    return;
                }
            default:
                try {
                    this.f49109b.f49110a.replayReset();
                    break;
                } catch (Exception e14) {
                    Log.w("Sentry", "Failed to reset replay recorder", e14);
                }
        }
    }
}
