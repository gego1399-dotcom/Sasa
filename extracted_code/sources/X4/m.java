package X4;

import O4.y;
import android.content.Context;
import android.os.PowerManager;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public abstract class m {
    static {
        Intrinsics.c(y.d("WakeLocks"), "tagWithPrefix(...)");
    }

    public static final PowerManager.WakeLock a(Context context) {
        Intrinsics.d(context, "context");
        Object systemService = context.getApplicationContext().getSystemService("power");
        Intrinsics.b(systemService, "null cannot be cast to non-null type android.os.PowerManager");
        String concat = "WorkManager: ".concat("ProcessorForegroundLck");
        PowerManager.WakeLock newWakeLock = ((PowerManager) systemService).newWakeLock(1, concat);
        synchronized (n.f18290a) {
        }
        Intrinsics.checkNotNull(newWakeLock);
        return newWakeLock;
    }
}
