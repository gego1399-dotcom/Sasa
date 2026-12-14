package ce;

import dc.C2914i0;
import java.util.Random;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;

/* loaded from: classes3.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final ScheduledExecutorService f23713a;

    /* renamed from: b, reason: collision with root package name */
    public final C2914i0 f23714b;

    /* renamed from: h, reason: collision with root package name */
    public ScheduledFuture f23720h;

    /* renamed from: i, reason: collision with root package name */
    public long f23721i;

    /* renamed from: g, reason: collision with root package name */
    public final Random f23719g = new Random();

    /* renamed from: j, reason: collision with root package name */
    public boolean f23722j = true;

    /* renamed from: c, reason: collision with root package name */
    public final long f23715c = 1000;

    /* renamed from: d, reason: collision with root package name */
    public final long f23716d = 30000;

    /* renamed from: f, reason: collision with root package name */
    public final double f23718f = 1.3d;

    /* renamed from: e, reason: collision with root package name */
    public final double f23717e = 0.7d;

    public a(ScheduledExecutorService scheduledExecutorService, C2914i0 c2914i0) {
        this.f23713a = scheduledExecutorService;
        this.f23714b = c2914i0;
    }
}
