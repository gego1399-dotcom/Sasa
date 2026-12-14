package J2;

import P4.y;
import android.media.metrics.LogSessionId;

/* loaded from: classes.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public LogSessionId f8194a;

    public h() {
        LogSessionId logSessionId;
        logSessionId = LogSessionId.LOG_SESSION_ID_NONE;
        this.f8194a = logSessionId;
    }

    public final void a(LogSessionId logSessionId) {
        LogSessionId logSessionId2;
        LogSessionId logSessionId3 = this.f8194a;
        logSessionId2 = LogSessionId.LOG_SESSION_ID_NONE;
        y.x(logSessionId3.equals(logSessionId2));
        this.f8194a = logSessionId;
    }
}
