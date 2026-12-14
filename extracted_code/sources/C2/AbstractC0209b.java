package C2;

import android.text.TextUtils;
import android.util.Log;
import java.net.UnknownHostException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* renamed from: C2.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC0209b {

    /* renamed from: a, reason: collision with root package name */
    public static ExecutorService f2320a;

    /* renamed from: b, reason: collision with root package name */
    public static final Object f2321b = new Object();

    public static String a(String str, Throwable th2) {
        String replace;
        if (th2 != null) {
            synchronized (f2321b) {
                Throwable th3 = th2;
                while (true) {
                    if (th3 == null) {
                        replace = Log.getStackTraceString(th2).trim().replace("\t", "    ");
                        break;
                    }
                    try {
                        if (th3 instanceof UnknownHostException) {
                            replace = "UnknownHostException (no network)";
                        } else {
                            th3 = th3.getCause();
                        }
                    } finally {
                    }
                }
            }
        } else {
            replace = null;
        }
        if (TextUtils.isEmpty(replace)) {
            return str;
        }
        StringBuilder o3 = j0.f.o(str, "\n  ");
        o3.append(replace.replace("\n", "\n  "));
        o3.append('\n');
        return o3.toString();
    }

    public static void b(String str) {
        synchronized (f2321b) {
            a(str, null);
        }
    }

    public static void c(String str, String str2) {
        synchronized (f2321b) {
            Log.e(str, a(str2, null));
        }
    }

    public static void d(String str, String str2, Throwable th2) {
        synchronized (f2321b) {
            Log.e(str, a(str2, th2));
        }
    }

    public static synchronized Executor e() {
        ExecutorService executorService;
        synchronized (AbstractC0209b.class) {
            try {
                if (f2320a == null) {
                    String str = P.f2293a;
                    f2320a = Executors.newSingleThreadExecutor(new N("ExoPlayer:BackgroundExecutor", 0));
                }
                executorService = f2320a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return executorService;
    }

    public static void f(String str) {
        synchronized (f2321b) {
            a(str, null);
        }
    }

    public static void g(String str, String str2) {
        synchronized (f2321b) {
            Log.w(str, a(str2, null));
        }
    }

    public static void h(String str, String str2, Throwable th2) {
        synchronized (f2321b) {
            Log.w(str, a(str2, th2));
        }
    }
}
