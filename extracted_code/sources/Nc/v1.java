package nc;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.app.job.JobScheduler;
import android.content.Context;
import android.content.Intent;
import com.google.android.gms.internal.measurement.Y2;

/* loaded from: classes3.dex */
public final class v1 extends y1 {

    /* renamed from: e, reason: collision with root package name */
    public final AlarmManager f52871e;

    /* renamed from: f, reason: collision with root package name */
    public u1 f52872f;

    /* renamed from: g, reason: collision with root package name */
    public Integer f52873g;

    public v1(E1 e12) {
        super(e12);
        this.f52871e = (AlarmManager) ((C4390i0) this.f50144b).f52668b.getSystemService("alarm");
    }

    @Override // nc.y1
    public final void E() {
        AlarmManager alarmManager = this.f52871e;
        if (alarmManager != null) {
            Context context = ((C4390i0) this.f50144b).f52668b;
            alarmManager.cancel(PendingIntent.getBroadcast(context, 0, new Intent().setClassName(context, "com.google.android.gms.measurement.AppMeasurementReceiver").setAction("com.google.android.gms.measurement.UPLOAD"), Y2.f30086a));
        }
        H();
    }

    public final AbstractC4398l F() {
        if (this.f52872f == null) {
            this.f52872f = new u1(this, this.f52883c.m, 0);
        }
        return this.f52872f;
    }

    public final void G() {
        C();
        C4390i0 c4390i0 = (C4390i0) this.f50144b;
        S s6 = c4390i0.f52673g;
        C4390i0.m(s6);
        s6.f52434o.b("Unscheduling upload");
        AlarmManager alarmManager = this.f52871e;
        if (alarmManager != null) {
            Context context = c4390i0.f52668b;
            alarmManager.cancel(PendingIntent.getBroadcast(context, 0, new Intent().setClassName(context, "com.google.android.gms.measurement.AppMeasurementReceiver").setAction("com.google.android.gms.measurement.UPLOAD"), Y2.f30086a));
        }
        F().c();
        H();
    }

    public final void H() {
        JobScheduler jobScheduler = (JobScheduler) ((C4390i0) this.f50144b).f52668b.getSystemService("jobscheduler");
        if (jobScheduler != null) {
            jobScheduler.cancel(I());
        }
    }

    public final int I() {
        if (this.f52873g == null) {
            this.f52873g = Integer.valueOf("measurement".concat(String.valueOf(((C4390i0) this.f50144b).f52668b.getPackageName())).hashCode());
        }
        return this.f52873g.intValue();
    }
}
