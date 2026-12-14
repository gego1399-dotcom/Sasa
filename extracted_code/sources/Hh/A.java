package Hh;

import android.view.KeyEvent;
import io.sentry.Hint;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.android.replay.ReplayCache;
import io.sentry.android.replay.ScreenshotRecorderConfig;
import java.util.Date;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes4.dex */
public final /* synthetic */ class A implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6518a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f6519b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f6520c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f6521d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f6522e;

    public /* synthetic */ A(B b7, G g8, long j10, KeyEvent keyEvent, int i10) {
        this.f6518a = i10;
        this.f6519b = b7;
        this.f6520c = g8;
        this.f6521d = j10;
        this.f6522e = keyEvent;
    }

    /* JADX WARN: Type inference failed for: r1v9, types: [kotlin.jvm.functions.Function2, kotlin.jvm.internal.Lambda] */
    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f6518a) {
            case 0:
                B b7 = (B) this.f6519b;
                G g8 = (G) this.f6520c;
                KeyEvent keyEvent = (KeyEvent) this.f6522e;
                b7.getClass();
                b7.a(false, Long.valueOf(g8.f6529b), Long.valueOf(this.f6521d), keyEvent.getEventTime());
                break;
            case 1:
                B b8 = (B) this.f6519b;
                G g9 = (G) this.f6520c;
                KeyEvent keyEvent2 = (KeyEvent) this.f6522e;
                b8.getClass();
                b8.a(false, Long.valueOf(g9.f6529b), Long.valueOf(this.f6521d), keyEvent2.getEventTime());
                break;
            default:
                io.sentry.android.replay.capture.r rVar = (io.sentry.android.replay.capture.r) this.f6519b;
                ?? r12 = (Lambda) this.f6520c;
                ScreenshotRecorderConfig screenshotRecorderConfig = (ScreenshotRecorderConfig) this.f6522e;
                ReplayCache replayCache = rVar.f48775i;
                SentryOptions sentryOptions = rVar.f48815w;
                long j10 = this.f6521d;
                if (replayCache != null) {
                    r12.invoke(replayCache, Long.valueOf(j10));
                }
                Date date = (Date) rVar.f48777k.getValue(rVar, io.sentry.android.replay.capture.d.f48766v[1]);
                if (date != null) {
                    if (!rVar.f48774h.get()) {
                        if (screenshotRecorderConfig != null) {
                            if (j10 - date.getTime() >= sentryOptions.getSessionReplay().getSessionSegmentDuration()) {
                                io.sentry.android.replay.capture.o l10 = io.sentry.android.replay.capture.d.l(rVar, sentryOptions.getSessionReplay().getSessionSegmentDuration(), date, rVar.b(), rVar.e(), screenshotRecorderConfig.getRecordingHeight(), screenshotRecorderConfig.getRecordingWidth(), screenshotRecorderConfig.getFrameRate(), screenshotRecorderConfig.getBitRate());
                                if (l10 instanceof io.sentry.android.replay.capture.m) {
                                    io.sentry.android.replay.capture.m mVar = (io.sentry.android.replay.capture.m) l10;
                                    mVar.a(rVar.f48816x, new Hint());
                                    rVar.c(rVar.e() + 1);
                                    rVar.i(mVar.f48805a.getTimestamp());
                                }
                            }
                            if (j10 - rVar.f48778l.get() >= sentryOptions.getSessionReplay().getSessionDuration()) {
                                sentryOptions.getReplayController().stop();
                                sentryOptions.getLogger().n(SentryLevel.INFO, "Session replay deadline exceeded (1h), stopping recording", new Object[0]);
                                break;
                            }
                        } else {
                            sentryOptions.getLogger().n(SentryLevel.DEBUG, "Recorder config is not set, not capturing a segment", new Object[0]);
                            break;
                        }
                    } else {
                        sentryOptions.getLogger().n(SentryLevel.DEBUG, "Not capturing segment, because the app is terminating, will be captured on next launch", new Object[0]);
                        break;
                    }
                } else {
                    sentryOptions.getLogger().n(SentryLevel.DEBUG, "Segment timestamp is not set, not recording frame", new Object[0]);
                    break;
                }
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ A(io.sentry.android.replay.capture.r rVar, Function2 function2, long j10, ScreenshotRecorderConfig screenshotRecorderConfig) {
        this.f6518a = 2;
        this.f6519b = rVar;
        this.f6520c = (Lambda) function2;
        this.f6521d = j10;
        this.f6522e = screenshotRecorderConfig;
    }
}
