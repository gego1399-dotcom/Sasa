package R4;

import O4.y;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.Context;
import android.os.Build;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    public static final String f13745a;

    static {
        String d7 = y.d("SystemJobScheduler");
        Intrinsics.c(d7, "tagWithPrefix(...)");
        f13745a = d7;
    }

    public static final List a(JobScheduler jobScheduler) {
        Intrinsics.d(jobScheduler, "<this>");
        try {
            List<JobInfo> allPendingJobs = jobScheduler.getAllPendingJobs();
            Intrinsics.c(allPendingJobs, "getAllPendingJobs(...)");
            return allPendingJobs;
        } catch (Throwable th2) {
            y.c().b(f13745a, "getAllPendingJobs() is not reliable on this device.", th2);
            return null;
        }
    }

    public static final JobScheduler b(Context context) {
        Intrinsics.d(context, "<this>");
        Object systemService = context.getSystemService("jobscheduler");
        Intrinsics.b(systemService, "null cannot be cast to non-null type android.app.job.JobScheduler");
        JobScheduler jobScheduler = (JobScheduler) systemService;
        return Build.VERSION.SDK_INT >= 34 ? a.a(jobScheduler) : jobScheduler;
    }
}
