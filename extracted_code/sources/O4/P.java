package O4;

import android.content.Context;
import androidx.work.WorkerParameters;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public abstract class P {
    public final x a(Context appContext, String workerClassName, WorkerParameters workerParameters) {
        String str;
        String str2;
        Intrinsics.d(appContext, "appContext");
        Intrinsics.d(workerClassName, "workerClassName");
        Intrinsics.d(workerParameters, "workerParameters");
        try {
            Class<? extends U> asSubclass = Class.forName(workerClassName).asSubclass(x.class);
            Intrinsics.checkNotNull(asSubclass);
            try {
                Object newInstance = asSubclass.getDeclaredConstructor(Context.class, WorkerParameters.class).newInstance(appContext, workerParameters);
                Intrinsics.checkNotNull(newInstance);
                x xVar = (x) newInstance;
                if (!xVar.isUsed()) {
                    return xVar;
                }
                throw new IllegalStateException("WorkerFactory (" + getClass().getName() + ") returned an instance of a ListenableWorker (" + workerClassName + ") which has already been invoked. createWorker() must always return a new instance of a ListenableWorker.");
            } catch (Throwable th2) {
                y c2 = y.c();
                str2 = Q.f11095a;
                c2.b(str2, "Could not instantiate ".concat(workerClassName), th2);
                throw th2;
            }
        } catch (Throwable th3) {
            y c4 = y.c();
            str = Q.f11095a;
            c4.b(str, "Invalid class: ".concat(workerClassName), th3);
            throw th3;
        }
    }
}
