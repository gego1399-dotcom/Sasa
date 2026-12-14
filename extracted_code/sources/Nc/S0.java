package nc;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.os.PersistableBundle;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.measurement.U4;

/* loaded from: classes.dex */
public final class S0 extends AbstractC4354B {

    /* renamed from: d, reason: collision with root package name */
    public JobScheduler f52435d;

    @Override // nc.AbstractC4354B
    public final boolean E() {
        return true;
    }

    public final void F(long j10) {
        C4390i0 c4390i0 = (C4390i0) this.f50144b;
        C();
        B();
        JobScheduler jobScheduler = this.f52435d;
        if (jobScheduler != null && jobScheduler.getPendingJob("measurement-client".concat(String.valueOf(c4390i0.f52668b.getPackageName())).hashCode()) != null) {
            S s6 = c4390i0.f52673g;
            C4390i0.m(s6);
            s6.f52434o.b("[sgtm] There's an existing pending job, skip this schedule.");
            return;
        }
        U4 G5 = G();
        if (G5 != U4.CLIENT_UPLOAD_ELIGIBLE) {
            S s10 = c4390i0.f52673g;
            C4390i0.m(s10);
            s10.f52434o.c(G5.name(), "[sgtm] Not eligible for Scion upload");
            return;
        }
        S s11 = c4390i0.f52673g;
        C4390i0.m(s11);
        s11.f52434o.c(Long.valueOf(j10), "[sgtm] Scheduling Scion upload, millis");
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putString("action", "com.google.android.gms.measurement.SCION_UPLOAD");
        int schedule = ((JobScheduler) Preconditions.checkNotNull(this.f52435d)).schedule(new JobInfo.Builder("measurement-client".concat(String.valueOf(c4390i0.f52668b.getPackageName())).hashCode(), new ComponentName(c4390i0.f52668b, "com.google.android.gms.measurement.AppMeasurementJobService")).setRequiredNetworkType(1).setMinimumLatency(j10).setOverrideDeadline(j10 + j10).setExtras(persistableBundle).build());
        S s12 = c4390i0.f52673g;
        C4390i0.m(s12);
        s12.f52434o.c(schedule == 1 ? "SUCCESS" : "FAILURE", "[sgtm] Scion upload job scheduled with result");
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x004d, code lost:
    
        return com.google.android.gms.internal.measurement.U4.MEASUREMENT_SERVICE_NOT_ENABLED;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x005b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.google.android.gms.internal.measurement.U4 G() {
        /*
            r7 = this;
            java.lang.Object r0 = r7.f50144b
            nc.i0 r0 = (nc.C4390i0) r0
            r7.C()
            r7.B()
            android.app.job.JobScheduler r1 = r7.f52435d
            if (r1 == 0) goto L64
            nc.f r1 = r0.f52671e
            java.lang.String r2 = "google_analytics_sgtm_upload_enabled"
            java.lang.Boolean r1 = r1.O(r2)
            r2 = 0
            if (r1 != 0) goto L1b
            r1 = r2
            goto L1f
        L1b:
            boolean r1 = r1.booleanValue()
        L1f:
            if (r1 == 0) goto L61
            nc.H r1 = r0.r()
            long r3 = r1.f52333k
            r5 = 119000(0x1d0d8, double:5.8794E-319)
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r1 < 0) goto L5e
            android.content.Context r1 = r0.f52668b
            java.lang.String r3 = "com.google.android.gms.measurement.AppMeasurementJobService"
            android.content.pm.PackageManager r4 = r1.getPackageManager()     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L49
            if (r4 != 0) goto L39
            goto L49
        L39:
            android.content.ComponentName r5 = new android.content.ComponentName     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L49
            r5.<init>(r1, r3)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L49
            android.content.pm.ServiceInfo r1 = r4.getServiceInfo(r5, r2)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L49
            if (r1 == 0) goto L49
            boolean r1 = r1.enabled     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L49
            if (r1 == 0) goto L49
            r2 = 1
        L49:
            if (r2 != 0) goto L4e
            com.google.android.gms.internal.measurement.U4 r0 = com.google.android.gms.internal.measurement.U4.MEASUREMENT_SERVICE_NOT_ENABLED
            return r0
        L4e:
            nc.j1 r0 = r0.p()
            boolean r0 = r0.I()
            if (r0 != 0) goto L5b
            com.google.android.gms.internal.measurement.U4 r0 = com.google.android.gms.internal.measurement.U4.NON_PLAY_MODE
            return r0
        L5b:
            com.google.android.gms.internal.measurement.U4 r0 = com.google.android.gms.internal.measurement.U4.CLIENT_UPLOAD_ELIGIBLE
            return r0
        L5e:
            com.google.android.gms.internal.measurement.U4 r0 = com.google.android.gms.internal.measurement.U4.SDK_TOO_OLD
            return r0
        L61:
            com.google.android.gms.internal.measurement.U4 r0 = com.google.android.gms.internal.measurement.U4.NOT_ENABLED_IN_MANIFEST
            return r0
        L64:
            com.google.android.gms.internal.measurement.U4 r0 = com.google.android.gms.internal.measurement.U4.MISSING_JOB_SCHEDULER
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: nc.S0.G():com.google.android.gms.internal.measurement.U4");
    }
}
