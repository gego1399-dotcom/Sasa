package dc;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;

/* loaded from: classes3.dex */
public final class r extends AbstractC2903d {

    /* renamed from: c, reason: collision with root package name */
    public boolean f42218c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f42219d;

    /* renamed from: e, reason: collision with root package name */
    public final AlarmManager f42220e;

    /* renamed from: f, reason: collision with root package name */
    public Integer f42221f;

    public r(C2907f c2907f) {
        super(c2907f);
        this.f42220e = (AlarmManager) ((Context) ((C2907f) this.f1059a).f42076a).getSystemService("alarm");
    }

    @Override // dc.AbstractC2903d
    public final void c3() {
        try {
            e3();
            if (((Long) AbstractC2932s.f42239f.f17009a).longValue() > 0) {
                Context context = (Context) ((C2907f) this.f1059a).f42076a;
                ActivityInfo receiverInfo = context.getPackageManager().getReceiverInfo(new ComponentName(context, "com.google.android.gms.analytics.AnalyticsReceiver"), 0);
                if (receiverInfo == null || !receiverInfo.enabled) {
                    return;
                }
                Y2("Receiver registered for local dispatch.");
                this.f42218c = true;
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
    }

    public final void e3() {
        this.f42219d = false;
        C2907f c2907f = (C2907f) this.f1059a;
        Context context = (Context) c2907f.f42076a;
        this.f42220e.cancel(PendingIntent.getBroadcast(context, 0, new Intent("com.google.android.gms.analytics.ANALYTICS_DISPATCH").setComponent(new ComponentName(context, "com.google.android.gms.analytics.AnalyticsReceiver")), 0));
        JobScheduler jobScheduler = (JobScheduler) ((Context) c2907f.f42076a).getSystemService("jobscheduler");
        int f32 = f3();
        N2(Integer.valueOf(f32), "Cancelling job. JobID");
        jobScheduler.cancel(f32);
    }

    public final int f3() {
        if (this.f42221f == null) {
            String valueOf = String.valueOf(((Context) ((C2907f) this.f1059a).f42076a).getPackageName());
            this.f42221f = Integer.valueOf((valueOf.length() != 0 ? "analytics".concat(valueOf) : new String("analytics")).hashCode());
        }
        return this.f42221f.intValue();
    }
}
