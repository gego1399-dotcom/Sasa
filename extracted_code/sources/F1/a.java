package F1;

import android.app.Application;
import android.app.job.JobParameters;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.net.Network;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public abstract class a {
    public static Handler a(Looper looper) {
        return Handler.createAsync(looper);
    }

    public static Handler b(Looper looper) {
        return Handler.createAsync(looper);
    }

    public static Handler c(Looper looper) {
        return Build.VERSION.SDK_INT >= 28 ? Handler.createAsync(looper) : new Handler(looper);
    }

    public static long d(PackageInfo packageInfo) {
        return packageInfo.getLongVersionCode();
    }

    public static Executor e(Context context) {
        return context.getMainExecutor();
    }

    public static Network f(JobParameters jobParameters) {
        return jobParameters.getNetwork();
    }

    public static String g() {
        String processName = Application.getProcessName();
        Intrinsics.c(processName, "getProcessName(...)");
        return processName;
    }
}
