package Jd;

import Fi.N;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* loaded from: classes3.dex */
public final /* synthetic */ class d implements h {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8456a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g f8457b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Runnable f8458c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f8459d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f8460e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ TimeUnit f8461f;

    public /* synthetic */ d(g gVar, Runnable runnable, long j10, long j11, TimeUnit timeUnit, int i10) {
        this.f8456a = i10;
        this.f8457b = gVar;
        this.f8458c = runnable;
        this.f8459d = j10;
        this.f8460e = j11;
        this.f8461f = timeUnit;
    }

    @Override // Jd.h
    public final ScheduledFuture a(N n) {
        switch (this.f8456a) {
            case 0:
                g gVar = this.f8457b;
                return gVar.f8470b.scheduleAtFixedRate(new e(gVar, this.f8458c, n, 0), this.f8459d, this.f8460e, this.f8461f);
            default:
                g gVar2 = this.f8457b;
                return gVar2.f8470b.scheduleWithFixedDelay(new e(gVar2, this.f8458c, n, 2), this.f8459d, this.f8460e, this.f8461f);
        }
    }
}
