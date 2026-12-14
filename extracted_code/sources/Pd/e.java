package Pd;

import android.util.Log;
import androidx.room.I;
import java.util.concurrent.ExecutorService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class e {

    /* renamed from: d, reason: collision with root package name */
    public static final d f12445d = new d();

    /* renamed from: a, reason: collision with root package name */
    public final b f12446a;

    /* renamed from: b, reason: collision with root package name */
    public final b f12447b;

    /* renamed from: c, reason: collision with root package name */
    public final b f12448c;

    public e(ExecutorService backgroundExecutorService, ExecutorService blockingExecutorService) {
        Intrinsics.d(backgroundExecutorService, "backgroundExecutorService");
        Intrinsics.d(blockingExecutorService, "blockingExecutorService");
        this.f12446a = new b(backgroundExecutorService);
        this.f12447b = new b(backgroundExecutorService);
        I.Y0(null);
        this.f12448c = new b(blockingExecutorService);
    }

    public static final void a() {
        if (((Boolean) new c(0, f12445d, d.class, "isBackgroundThread", "isBackgroundThread()Z", 0, 0).invoke()).booleanValue()) {
            return;
        }
        Thread.currentThread().getName();
        Log.isLoggable("FirebaseCrashlytics", 3);
    }

    public static final void b() {
        if (((Boolean) new c(0, f12445d, d.class, "isBlockingThread", "isBlockingThread()Z", 0, 1).invoke()).booleanValue()) {
            return;
        }
        Thread.currentThread().getName();
        Log.isLoggable("FirebaseCrashlytics", 3);
    }
}
