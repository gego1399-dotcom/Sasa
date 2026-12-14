package io.sentry.android.core;

import android.os.SystemClock;
import com.huawei.hms.maps.model.BitmapDescriptorFactory;

/* loaded from: classes4.dex */
public final class r implements io.sentry.android.core.internal.util.r {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f48624a;

    /* renamed from: b, reason: collision with root package name */
    public float f48625b = BitmapDescriptorFactory.HUE_RED;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f48626c;

    public /* synthetic */ r(int i10, Object obj) {
        this.f48624a = i10;
        this.f48626c = obj;
    }

    @Override // io.sentry.android.core.internal.util.r
    public final void c(long j10, long j11, long j12, long j13, boolean z5, boolean z6, float f6) {
        switch (this.f48624a) {
            case 0:
                long currentTimeMillis = System.currentTimeMillis();
                System.nanoTime();
                long j14 = currentTimeMillis * 1000000;
                long elapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos() + (j11 - System.nanoTime());
                C3829t c3829t = (C3829t) this.f48626c;
                long j15 = elapsedRealtimeNanos - c3829t.f48637a;
                if (j15 >= 0) {
                    if (z6) {
                        c3829t.f48646j.addLast(new io.sentry.profilemeasurements.b(Long.valueOf(j15), Long.valueOf(j12), j14));
                    } else if (z5) {
                        c3829t.f48645i.addLast(new io.sentry.profilemeasurements.b(Long.valueOf(j15), Long.valueOf(j12), j14));
                    }
                    if (f6 != this.f48625b) {
                        this.f48625b = f6;
                        c3829t.f48644h.addLast(new io.sentry.profilemeasurements.b(Long.valueOf(j15), Float.valueOf(f6), j14));
                        break;
                    }
                }
                break;
            default:
                long currentTimeMillis2 = System.currentTimeMillis();
                System.nanoTime();
                long j16 = currentTimeMillis2 * 1000000;
                long elapsedRealtimeNanos2 = SystemClock.elapsedRealtimeNanos() + (j11 - System.nanoTime());
                C3818h0 c3818h0 = (C3818h0) this.f48626c;
                long j17 = elapsedRealtimeNanos2 - c3818h0.f48396h;
                if (j17 >= 0) {
                    if (z6) {
                        c3818h0.f48394f.addLast(new io.sentry.profilemeasurements.b(Long.valueOf(j17), Long.valueOf(j12), j16));
                    } else if (z5) {
                        c3818h0.f48393e.addLast(new io.sentry.profilemeasurements.b(Long.valueOf(j17), Long.valueOf(j12), j16));
                    }
                    if (f6 != this.f48625b) {
                        this.f48625b = f6;
                        c3818h0.f48395g.addLast(new io.sentry.profilemeasurements.b(Long.valueOf(j17), Float.valueOf(f6), j16));
                        break;
                    }
                }
                break;
        }
    }
}
