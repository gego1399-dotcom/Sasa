package io.sentry.android.replay.capture;

import io.sentry.android.replay.ReplayCache;
import io.sentry.android.replay.ScreenshotRecorderConfig;
import java.util.Date;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes4.dex */
public final class a extends Lambda implements Function0 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f48754c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f48755d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f48756e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ d f48757f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a(Object obj, Object obj2, d dVar, int i10) {
        super(0);
        this.f48754c = i10;
        this.f48755d = obj;
        this.f48756e = obj2;
        this.f48757f = dVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.f48754c) {
            case 0:
                ReplayCache replayCache = this.f48757f.f48775i;
                if (replayCache != null) {
                    replayCache.d("replay.id", String.valueOf(this.f48756e));
                }
                break;
            case 1:
                ScreenshotRecorderConfig screenshotRecorderConfig = (ScreenshotRecorderConfig) this.f48756e;
                if (screenshotRecorderConfig != null) {
                    d dVar = this.f48757f;
                    ReplayCache replayCache2 = dVar.f48775i;
                    if (replayCache2 != null) {
                        replayCache2.d("config.height", String.valueOf(screenshotRecorderConfig.getRecordingHeight()));
                    }
                    ReplayCache replayCache3 = dVar.f48775i;
                    if (replayCache3 != null) {
                        replayCache3.d("config.width", String.valueOf(screenshotRecorderConfig.getRecordingWidth()));
                    }
                    ReplayCache replayCache4 = dVar.f48775i;
                    if (replayCache4 != null) {
                        replayCache4.d("config.frame-rate", String.valueOf(screenshotRecorderConfig.getFrameRate()));
                    }
                    ReplayCache replayCache5 = dVar.f48775i;
                    if (replayCache5 != null) {
                        replayCache5.d("config.bit-rate", String.valueOf(screenshotRecorderConfig.getBitRate()));
                    }
                }
                break;
            case 2:
                Date date = (Date) this.f48756e;
                ReplayCache replayCache6 = this.f48757f.f48775i;
                if (replayCache6 != null) {
                    replayCache6.d("segment.timestamp", date == null ? null : Vb.c.F(date.getTime()));
                }
                break;
            default:
                ReplayCache replayCache7 = this.f48757f.f48775i;
                if (replayCache7 != null) {
                    replayCache7.d("replay.screen-at-start", String.valueOf(this.f48756e));
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
