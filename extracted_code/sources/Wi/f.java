package Wi;

import dj.h;
import java.util.concurrent.TimeUnit;

/* loaded from: classes4.dex */
public abstract class f implements Xi.b {
    public abstract Xi.b c(Runnable runnable, long j10, TimeUnit timeUnit);

    public void d(h hVar) {
        c(hVar, 0L, TimeUnit.NANOSECONDS);
    }
}
