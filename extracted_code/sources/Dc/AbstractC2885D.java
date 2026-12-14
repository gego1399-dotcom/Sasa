package dc;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.os.UserHandle;
import android.util.Log;
import java.lang.reflect.Method;

/* renamed from: dc.D, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC2885D {

    /* renamed from: a, reason: collision with root package name */
    public static final Method f41902a;

    /* renamed from: b, reason: collision with root package name */
    public static volatile C2886E f41903b;

    static {
        Method method;
        try {
            method = JobScheduler.class.getDeclaredMethod("scheduleAsPackage", JobInfo.class, String.class, Integer.TYPE, String.class);
        } catch (NoSuchMethodException unused) {
            if (Log.isLoggable("JobSchedulerCompat", 6)) {
                Log.e("JobSchedulerCompat", "No scheduleAsPackage method available, falling back to schedule");
            }
            method = null;
        }
        f41902a = method;
        try {
            UserHandle.class.getDeclaredMethod("myUserId", null);
        } catch (NoSuchMethodException unused2) {
            if (Log.isLoggable("JobSchedulerCompat", 6)) {
                Log.e("JobSchedulerCompat", "No myUserId method available");
            }
        }
        f41903b = C2886E.f41906b;
    }
}
