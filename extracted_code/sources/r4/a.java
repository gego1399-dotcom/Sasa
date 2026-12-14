package R4;

import android.app.job.JobScheduler;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public abstract class a {
    public static JobScheduler a(JobScheduler jobScheduler) {
        JobScheduler forNamespace = jobScheduler.forNamespace("androidx.work.systemjobscheduler");
        Intrinsics.c(forNamespace, "forNamespace(...)");
        return forNamespace;
    }
}
