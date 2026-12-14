package io.sentry.android.replay.capture;

import android.view.MotionEvent;
import io.sentry.SentryReplayEvent;
import io.sentry.android.replay.ScreenshotRecorderConfig;
import io.sentry.protocol.SentryId;
import java.io.File;
import java.util.Date;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: classes.dex */
public interface CaptureStrategy {
    void a(Function1 function1);

    SentryId b();

    void c(int i10);

    void d(Function1 function1, boolean z5);

    int e();

    void f();

    CaptureStrategy g();

    void h(int i10, SentryId sentryId, SentryReplayEvent.ReplayType replayType);

    void i(Date date);

    File j();

    void k(Function2 function2);

    void onConfigurationChanged(ScreenshotRecorderConfig screenshotRecorderConfig);

    void onTouchEvent(MotionEvent motionEvent);

    void pause();

    void registerSegmentName(String str);

    void registerTraceId(SentryId sentryId);

    void resume();

    void stop();
}
