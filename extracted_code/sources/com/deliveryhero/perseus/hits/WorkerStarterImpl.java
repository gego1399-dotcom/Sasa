package com.deliveryhero.perseus.hits;

import B5.C0197x;
import O4.A;
import O4.B;
import O4.C;
import O4.C0638e;
import O4.EnumC0645l;
import O4.EnumC0646m;
import O4.L;
import O4.y;
import O4.z;
import P4.p;
import P4.w;
import W4.o;
import X4.g;
import X4.k;
import Y4.b;
import androidx.room.I;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/deliveryhero/perseus/hits/WorkerStarterImpl;", "Lcom/deliveryhero/perseus/hits/WorkerStarter;", "LO4/L;", "workManager", "<init>", "(LO4/L;)V", "", "initialDelay", "LO4/m;", "existingWorkPolicy", "", "startWorker", "(JLO4/m;)V", "startPeriodicWorker", "()V", "LO4/L;", "perseus_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes.dex */
public final class WorkerStarterImpl implements WorkerStarter {
    private final L workManager;

    public WorkerStarterImpl(L workManager) {
        Intrinsics.d(workManager, "workManager");
        this.workManager = workManager;
    }

    @Override // com.deliveryhero.perseus.hits.WorkerStarter
    public void startPeriodicWorker() {
        TimeUnit repeatIntervalTimeUnit = TimeUnit.HOURS;
        Intrinsics.d(repeatIntervalTimeUnit, "repeatIntervalTimeUnit");
        B b7 = new B(1, PerseusWorker.class);
        o oVar = (o) b7.f11088b;
        long millis = repeatIntervalTimeUnit.toMillis(24L);
        oVar.getClass();
        String str = o.f17582z;
        if (millis < 900000) {
            y.c().e(str, "Interval duration lesser than minimum allowed value; Changed to 900000");
        }
        long j10 = millis < 900000 ? 900000L : millis;
        long j11 = millis < 900000 ? 900000L : millis;
        if (j10 < 900000) {
            y.c().e(str, "Interval duration lesser than minimum allowed value; Changed to 900000");
        }
        oVar.f17590h = j10 >= 900000 ? j10 : 900000L;
        if (j11 < 300000) {
            y.c().e(str, "Flex duration lesser than minimum allowed value; Changed to 300000");
        }
        if (j11 > oVar.f17590h) {
            y.c().e(str, "Flex duration greater than interval duration; Changed to " + j10);
        }
        oVar.f17591i = I.V(j11, 300000L, oVar.f17590h);
        z zVar = z.f11162a;
        ((o) b7.f11088b).f17592j = new C0638e(new g(null), z.f11163b, false, false, false, false, -1L, -1L, CollectionsKt.K0(new LinkedHashSet()));
        O4.I i10 = (O4.I) b7.a();
        L l10 = this.workManager;
        EnumC0645l[] enumC0645lArr = EnumC0645l.f11134a;
        w wVar = (w) l10;
        wVar.getClass();
        A a2 = wVar.f12331b.m;
        String concat = "enqueueUniquePeriodic_".concat(PerseusWorker.PERIODIC_WORKER_NAME);
        k kVar = ((b) wVar.f12333d).f18632a;
        Intrinsics.c(kVar, "getSerialTaskExecutor(...)");
        P4.y.q0(a2, concat, kVar, new C0197x(6, wVar, i10));
    }

    @Override // com.deliveryhero.perseus.hits.WorkerStarter
    public void startWorker(long initialDelay, EnumC0646m existingWorkPolicy) {
        Intrinsics.d(existingWorkPolicy, "existingWorkPolicy");
        B b7 = new B(0, PerseusWorker.class);
        TimeUnit timeUnit = TimeUnit.SECONDS;
        Intrinsics.d(timeUnit, "timeUnit");
        ((o) b7.f11088b).f17589g = timeUnit.toMillis(initialDelay);
        if (Long.MAX_VALUE - System.currentTimeMillis() <= ((o) b7.f11088b).f17589g) {
            throw new IllegalArgumentException("The given initial delay is too large and will cause an overflow!");
        }
        C c2 = (C) b7.a();
        L l10 = this.workManager;
        l10.getClass();
        List h6 = kotlin.collections.o.h(c2);
        w wVar = (w) l10;
        if (h6.isEmpty()) {
            throw new IllegalArgumentException("beginUniqueWork needs at least one OneTimeWorkRequest.");
        }
        new p(wVar, PerseusWorker.WORKER_NAME, existingWorkPolicy, h6, 0).Z();
    }
}
