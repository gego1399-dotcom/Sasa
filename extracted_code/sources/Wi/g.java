package Wi;

import java.util.concurrent.TimeUnit;

/* loaded from: classes4.dex */
public abstract class g {
    static {
        Boolean.getBoolean("rx3.scheduler.use-nanotime");
        long longValue = Long.getLong("rx3.scheduler.drift-tolerance", 15L).longValue();
        String property = System.getProperty("rx3.scheduler.drift-tolerance-unit", "minutes");
        if ("seconds".equalsIgnoreCase(property)) {
            TimeUnit.SECONDS.toNanos(longValue);
        } else if ("milliseconds".equalsIgnoreCase(property)) {
            TimeUnit.MILLISECONDS.toNanos(longValue);
        } else {
            TimeUnit.MINUTES.toNanos(longValue);
        }
    }

    public abstract f a();

    public Xi.b b(Runnable runnable) {
        return c(runnable, 0L, TimeUnit.NANOSECONDS);
    }

    public Xi.b c(Runnable runnable, long j10, TimeUnit timeUnit) {
        f a2 = a();
        e eVar = new e(runnable, a2);
        a2.c(eVar, j10, timeUnit);
        return eVar;
    }
}
