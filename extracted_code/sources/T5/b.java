package t5;

import com.adjust.sdk.AdjustFactory;
import java.lang.Thread;

/* loaded from: classes.dex */
public final class b implements Thread.UncaughtExceptionHandler {
    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th2) {
        AdjustFactory.getLogger().error("Thread [%s] with error [%s]", thread.getName(), th2.getMessage());
    }
}
