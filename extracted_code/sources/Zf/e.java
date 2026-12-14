package zf;

import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes3.dex */
public final class e {

    /* renamed from: c, reason: collision with root package name */
    public static final e f59182c = new e();

    /* renamed from: a, reason: collision with root package name */
    public final ThreadPoolExecutor f59183a;

    /* renamed from: b, reason: collision with root package name */
    public final Af.a f59184b;

    public e() {
        Af.b bVar = Af.b.f810b;
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(Af.b.f811c, Af.b.f812d, 1L, TimeUnit.SECONDS, new LinkedBlockingQueue());
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        this.f59183a = threadPoolExecutor;
        this.f59184b = Af.b.f810b.f813a;
    }
}
