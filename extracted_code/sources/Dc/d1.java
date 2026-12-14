package dc;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;

/* loaded from: classes3.dex */
public final class d1 {

    /* renamed from: a, reason: collision with root package name */
    public final ScheduledExecutorService f42069a;

    /* renamed from: b, reason: collision with root package name */
    public ScheduledFuture f42070b;

    public d1() {
        ScheduledExecutorService unconfigurableScheduledExecutorService = Executors.unconfigurableScheduledExecutorService(Executors.newScheduledThreadPool(1));
        this.f42070b = null;
        this.f42069a = unconfigurableScheduledExecutorService;
    }
}
