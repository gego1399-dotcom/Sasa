package Rh;

import android.content.res.TypedArray;
import android.media.MediaDrm;
import android.media.MediaMetadataRetriever;
import com.deliveryhero.adtechsdk.di.ServiceLocator;
import com.google.crypto.tink.shaded.protobuf.C2618m;
import com.huawei.hms.support.log.HMSLog;
import io.sentry.ILogger;
import io.sentry.ObjectWriter;
import java.util.Iterator;
import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* loaded from: classes.dex */
public abstract /* synthetic */ class C {
    public static int A(int i10, int i11, int i12, int i13) {
        return ((i10 * i11) / i12) + i13;
    }

    public static int B(int i10, int i11, int i12, int i13) {
        return C2618m.f1(i10) + i11 + i12 + i13;
    }

    public static int a(int i10) {
        return new Random().nextInt(i10);
    }

    public static int b(int i10, int i11, int i12) {
        return C2618m.e1(i10) + i11 + i12;
    }

    public static int c(int i10, int i11, int i12, int i13) {
        return ((i10 / i11) * i12) + i13;
    }

    public static int d(int i10, int i11, int i12, int i13, int i14) {
        return Math.max(((i10 * i11) / i12) + i13, i14);
    }

    public static int e(int i10, int i11, String str) {
        return (str.hashCode() + i10) * i11;
    }

    public static int f(int i10, String str) {
        return String.valueOf(str).length() + i10;
    }

    public static Rj.l g(Class cls, String str, String str2, int i10, kotlin.jvm.internal.x xVar) {
        return xVar.f(new kotlin.jvm.internal.m(cls, str, str2, i10));
    }

    public static ClassCastException h(Iterator it) {
        it.next().getClass();
        return new ClassCastException();
    }

    public static String i(char c2, String str, String str2) {
        return str + str2 + c2;
    }

    public static String j(int i10, String str, String str2) {
        return str + i10 + str2;
    }

    public static String k(int i10, String str, StringBuilder sb2) {
        sb2.append(i10);
        sb2.append(str);
        return sb2.toString();
    }

    public static String l(long j10, String str, StringBuilder sb2) {
        sb2.append(j10);
        sb2.append(str);
        return sb2.toString();
    }

    public static String m(Object obj, String str) {
        return str + obj;
    }

    public static String n(String str, androidx.fragment.app.I i10, String str2) {
        return str + i10 + str2;
    }

    public static String o(String str, Class cls) {
        return str + cls;
    }

    public static String p(String str, String str2) {
        return str + str2;
    }

    public static String q(String str, String str2, Object obj) {
        return str + obj + str2;
    }

    public static String r(StringBuilder sb2, long j10, char c2) {
        sb2.append(j10);
        sb2.append(c2);
        return sb2.toString();
    }

    public static String s(StringBuilder sb2, String str, char c2) {
        sb2.append(str);
        sb2.append(c2);
        return sb2.toString();
    }

    public static String t(StringBuilder sb2, String str, int i10, String str2) {
        sb2.append(str);
        sb2.append(i10);
        sb2.append(str2);
        return sb2.toString();
    }

    public static String u(StringBuilder sb2, String str, String str2, String str3) {
        sb2.append(str);
        sb2.append(str2);
        sb2.append(str3);
        return sb2.toString();
    }

    public static StringBuilder v(String str, String str2, String str3) {
        StringBuilder sb2 = new StringBuilder(str);
        sb2.append(str2);
        sb2.append(str3);
        return sb2;
    }

    public static ReentrantReadWriteLock.ReadLock w(ServiceLocator serviceLocator) {
        ReentrantReadWriteLock reentrantReadWriteLock;
        reentrantReadWriteLock = serviceLocator.lock;
        ReentrantReadWriteLock.ReadLock readLock = reentrantReadWriteLock.readLock();
        readLock.lock();
        return readLock;
    }

    public static /* synthetic */ void x(AutoCloseable autoCloseable) {
        boolean isTerminated;
        if (autoCloseable instanceof AutoCloseable) {
            autoCloseable.close();
            return;
        }
        if (!(autoCloseable instanceof ExecutorService)) {
            if (autoCloseable instanceof TypedArray) {
                ((TypedArray) autoCloseable).recycle();
                return;
            } else if (autoCloseable instanceof MediaMetadataRetriever) {
                ((MediaMetadataRetriever) autoCloseable).release();
                return;
            } else {
                if (!(autoCloseable instanceof MediaDrm)) {
                    throw new IllegalArgumentException();
                }
                ((MediaDrm) autoCloseable).release();
                return;
            }
        }
        ExecutorService executorService = (ExecutorService) autoCloseable;
        if (executorService == ForkJoinPool.commonPool() || (isTerminated = executorService.isTerminated())) {
            return;
        }
        executorService.shutdown();
        boolean z5 = false;
        while (!isTerminated) {
            try {
                isTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
            } catch (InterruptedException unused) {
                if (!z5) {
                    executorService.shutdownNow();
                    z5 = true;
                }
            }
        }
        if (z5) {
            Thread.currentThread().interrupt();
        }
    }

    public static void y(Exception exc, StringBuilder sb2, String str) {
        sb2.append(exc.getMessage());
        HMSLog.e(str, sb2.toString());
    }

    public static void z(ConcurrentHashMap concurrentHashMap, String str, ObjectWriter objectWriter, String str2, ILogger iLogger) {
        Object obj = concurrentHashMap.get(str);
        objectWriter.q(str2);
        objectWriter.I(iLogger, obj);
    }
}
