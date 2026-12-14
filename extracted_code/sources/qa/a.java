package Qa;

import A2.k;
import android.app.ActivityManager;
import android.os.Looper;
import android.os.Process;
import com.google.android.gms.internal.measurement.AbstractC2205j0;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.p;
import org.json.JSONArray;

/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public static final int f12802a = Process.myUid();

    /* renamed from: b, reason: collision with root package name */
    public static final ScheduledExecutorService f12803b = Executors.newSingleThreadScheduledExecutor();

    /* renamed from: c, reason: collision with root package name */
    public static String f12804c = "";

    /* renamed from: d, reason: collision with root package name */
    public static final Aa.a f12805d = new Aa.a(6);

    public static final void a(ActivityManager activityManager) {
        StackTraceElement[] stackTrace;
        List<ActivityManager.ProcessErrorStateInfo> processesInErrorState = activityManager.getProcessesInErrorState();
        if (processesInErrorState == null) {
            return;
        }
        for (ActivityManager.ProcessErrorStateInfo processErrorStateInfo : processesInErrorState) {
            if (processErrorStateInfo.condition == 2 && processErrorStateInfo.uid == f12802a) {
                Thread thread = Looper.getMainLooper().getThread();
                Intrinsics.c(thread, "getMainLooper().thread");
                StackTraceElement[] stackTrace2 = thread.getStackTrace();
                JSONArray jSONArray = new JSONArray();
                Intrinsics.c(stackTrace2, "stackTrace");
                int length = stackTrace2.length;
                int i10 = 0;
                while (i10 < length) {
                    StackTraceElement stackTraceElement = stackTrace2[i10];
                    i10++;
                    jSONArray.put(stackTraceElement.toString());
                }
                String jSONArray2 = jSONArray.toString();
                if (!Intrinsics.areEqual(jSONArray2, f12804c) && (stackTrace = thread.getStackTrace()) != null) {
                    for (StackTraceElement element : stackTrace) {
                        Intrinsics.c(element, "element");
                        if (k.I(element)) {
                            String className = element.getClassName();
                            Intrinsics.c(className, "element.className");
                            if (!p.m1(className, "com.facebook.appevents.codeless", false)) {
                                String className2 = element.getClassName();
                                Intrinsics.c(className2, "element.className");
                                if (!p.m1(className2, "com.facebook.appevents.suggestedevents", false)) {
                                    f12804c = jSONArray2;
                                    AbstractC2205j0.k(processErrorStateInfo.shortMsg, jSONArray2).d();
                                    break;
                                }
                            }
                            String methodName = element.getMethodName();
                            Intrinsics.c(methodName, "element.methodName");
                            if (p.m1(methodName, "onClick", false)) {
                                continue;
                            } else {
                                String methodName2 = element.getMethodName();
                                Intrinsics.c(methodName2, "element.methodName");
                                if (!p.m1(methodName2, "onItemClick", false)) {
                                    String methodName3 = element.getMethodName();
                                    Intrinsics.c(methodName3, "element.methodName");
                                    if (!p.m1(methodName3, "onTouch", false)) {
                                        f12804c = jSONArray2;
                                        AbstractC2205j0.k(processErrorStateInfo.shortMsg, jSONArray2).d();
                                        break;
                                        break;
                                    }
                                } else {
                                    continue;
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
