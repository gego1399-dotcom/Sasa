package Ha;

import C2.C0210c;
import Na.C0622s;
import Na.EnumC0621q;
import android.app.Application;
import java.lang.ref.WeakReference;
import java.util.UUID;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public abstract class d {

    /* renamed from: a, reason: collision with root package name */
    public static final String f6290a;

    /* renamed from: b, reason: collision with root package name */
    public static final ScheduledExecutorService f6291b;

    /* renamed from: c, reason: collision with root package name */
    public static volatile ScheduledFuture f6292c;

    /* renamed from: d, reason: collision with root package name */
    public static final Object f6293d;

    /* renamed from: e, reason: collision with root package name */
    public static final AtomicInteger f6294e;

    /* renamed from: f, reason: collision with root package name */
    public static volatile C0210c f6295f;

    /* renamed from: g, reason: collision with root package name */
    public static final AtomicBoolean f6296g;

    /* renamed from: h, reason: collision with root package name */
    public static String f6297h;

    /* renamed from: i, reason: collision with root package name */
    public static long f6298i;

    /* renamed from: j, reason: collision with root package name */
    public static int f6299j;

    /* renamed from: k, reason: collision with root package name */
    public static WeakReference f6300k;

    static {
        String canonicalName = d.class.getCanonicalName();
        if (canonicalName == null) {
            canonicalName = "com.facebook.appevents.internal.ActivityLifecycleTracker";
        }
        f6290a = canonicalName;
        f6291b = Executors.newSingleThreadScheduledExecutor();
        f6293d = new Object();
        f6294e = new AtomicInteger(0);
        f6296g = new AtomicBoolean(false);
    }

    public static void a() {
        ScheduledFuture scheduledFuture;
        synchronized (f6293d) {
            try {
                if (f6292c != null && (scheduledFuture = f6292c) != null) {
                    scheduledFuture.cancel(false);
                }
                f6292c = null;
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public static final UUID b() {
        C0210c c0210c;
        if (f6295f == null || (c0210c = f6295f) == null) {
            return null;
        }
        return (UUID) c0210c.f2325d;
    }

    public static final void c(Application application, String str) {
        Intrinsics.d(application, "application");
        if (f6296g.compareAndSet(false, true)) {
            C0622s c0622s = C0622s.f10707a;
            C0622s.a(new D3.d(6), EnumC0621q.CodelessEvents);
            f6297h = str;
            application.registerActivityLifecycleCallbacks(new c());
        }
    }
}
