package io.sentry.util;

import A.B;
import io.flutter.plugin.platform.y;
import io.sentry.C3850d1;
import io.sentry.C3882r0;
import io.sentry.Hint;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.TracesSamplingDecision;
import io.sentry.android.core.U;
import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public static final String[] f49592a = new String[0];

    public static void a(String str) {
        C3850d1.d().a(str);
    }

    public static TracesSamplingDecision b(TracesSamplingDecision tracesSamplingDecision) {
        if (tracesSamplingDecision.f48014c != null) {
            return tracesSamplingDecision;
        }
        return new TracesSamplingDecision(tracesSamplingDecision.f48012a, tracesSamplingDecision.f48013b, c(tracesSamplingDecision.f48012a, null, tracesSamplingDecision.f48013b), tracesSamplingDecision.f48015d, tracesSamplingDecision.f48016e);
    }

    public static Double c(Boolean bool, Double d7, Double d8) {
        if (d7 != null) {
            return d7;
        }
        double c2 = n.a().c();
        if (d8 == null || bool == null) {
            return Double.valueOf(c2);
        }
        if (bool.booleanValue()) {
            return Double.valueOf(d8.doubleValue() * c2);
        }
        return Double.valueOf(((1.0d - d8.doubleValue()) * c2) + d8.doubleValue());
    }

    public static boolean d(File file) {
        return file.isDirectory() || file.mkdirs() || file.isDirectory();
    }

    public static Hint e(Object obj) {
        Hint hint = new Hint();
        hint.set("sentry:typeCheckHint", obj);
        return hint;
    }

    public static boolean f(File file) {
        if (file == null || !file.exists()) {
            return true;
        }
        if (file.isFile()) {
            return file.delete();
        }
        File[] listFiles = file.listFiles();
        if (listFiles == null) {
            return true;
        }
        for (File file2 : listFiles) {
            if (!f(file2)) {
                return false;
            }
        }
        return file.delete();
    }

    public static boolean g(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    public static String h(SentryOptions sentryOptions) {
        String profilingTracesDirPath = sentryOptions.getProfilingTracesDirPath();
        if (profilingTracesDirPath != null) {
            return profilingTracesDirPath;
        }
        File file = new File(System.getProperty("java.io.tmpdir"), "sentry_profiling_traces");
        if (file.mkdirs() || file.exists()) {
            String absolutePath = file.getAbsolutePath();
            sentryOptions.setProfilingTracesDirPath(absolutePath);
            return absolutePath;
        }
        throw new IllegalArgumentException("Creating a fallback directory for profiling failed in " + file.getAbsolutePath());
    }

    public static boolean i(Hint hint, Class cls) {
        return cls.isInstance(hint.get("sentry:typeCheckHint"));
    }

    public static byte[] j(InputStream inputStream, long j10) {
        BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream);
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                byte[] bArr = new byte[1024];
                long j11 = 0;
                while (true) {
                    int read = bufferedInputStream.read(bArr);
                    if (read == -1) {
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        byteArrayOutputStream.close();
                        bufferedInputStream.close();
                        return byteArray;
                    }
                    j11 += read;
                    if (j11 > j10) {
                        throw new IOException(String.format("Reading input failed, because %d read bytes is bigger than the maximum allowed size of %d bytes.", Long.valueOf(j11), Long.valueOf(j10)));
                    }
                    byteArrayOutputStream.write(bArr, 0, read);
                }
            } finally {
            }
        } catch (Throwable th2) {
            try {
                bufferedInputStream.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    public static boolean k(Hint hint) {
        return Boolean.TRUE.equals(hint.getAs("sentry:isFromHybridSdk", Boolean.class));
    }

    public static boolean l(Double d7, boolean z5) {
        return d7 == null ? z5 : !d7.isNaN() && d7.doubleValue() >= 0.0d && d7.doubleValue() <= 1.0d;
    }

    public static ConcurrentHashMap m(Map map) {
        if (map == null) {
            return null;
        }
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        for (Map.Entry entry : map.entrySet()) {
            if (entry.getKey() != null && entry.getValue() != null) {
                concurrentHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return concurrentHashMap;
    }

    public static byte[] n(long j10, String str) {
        File file = new File(str);
        if (!file.exists()) {
            throw new IOException(B.m("File '", file.getName(), "' doesn't exists"));
        }
        if (!file.isFile()) {
            throw new IOException(B.m("Reading path ", str, " failed, because it's not a file."));
        }
        if (!file.canRead()) {
            throw new IOException(B.m("Reading the item ", str, " failed, because can't read the file."));
        }
        if (file.length() > j10) {
            throw new IOException(String.format("Reading file failed, because size located at '%s' with %d bytes is bigger than the maximum allowed size of %d bytes.", str, Long.valueOf(file.length()), Long.valueOf(j10)));
        }
        FileInputStream fileInputStream = new FileInputStream(str);
        try {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(fileInputStream);
            try {
                byte[] j11 = j(bufferedInputStream, j10);
                bufferedInputStream.close();
                fileInputStream.close();
                return j11;
            } finally {
            }
        } catch (Throwable th2) {
            try {
                fileInputStream.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    public static String o(File file) {
        if (!file.exists() || !file.isFile() || !file.canRead()) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        BufferedReader bufferedReader = new BufferedReader(new FileReader(file));
        try {
            String readLine = bufferedReader.readLine();
            if (readLine != null) {
                sb2.append(readLine);
            }
            while (true) {
                String readLine2 = bufferedReader.readLine();
                if (readLine2 == null) {
                    bufferedReader.close();
                    return sb2.toString();
                }
                sb2.append("\n");
                sb2.append(readLine2);
            }
        } catch (Throwable th2) {
            try {
                bufferedReader.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    public static void p(Object obj, String str) {
        if (obj == null) {
            throw new IllegalArgumentException(str);
        }
    }

    public static boolean q(Hint hint) {
        return !(io.sentry.hints.d.class.isInstance(hint.get("sentry:typeCheckHint")) || io.sentry.hints.b.class.isInstance(hint.get("sentry:typeCheckHint"))) || U.class.isInstance(hint.get("sentry:typeCheckHint"));
    }

    public static boolean r(SentryOptions sentryOptions, SentryOptions sentryOptions2, boolean z5) {
        boolean z6 = j.f49614a;
        if (!z6 && (sentryOptions2.getVersionDetector() instanceof C3882r0)) {
            sentryOptions2.setVersionDetector(new y(1, sentryOptions2));
        }
        if (!sentryOptions2.getVersionDetector().j()) {
            return !z5 || sentryOptions == null || sentryOptions2.isForceInit() || sentryOptions.getInitPriority().ordinal() <= sentryOptions2.getInitPriority().ordinal();
        }
        sentryOptions2.getLogger().n(SentryLevel.ERROR, "Not initializing Sentry because mixed SDK versions have been detected.", new Object[0]);
        throw new IllegalStateException(B.m("Sentry SDK has detected a mix of versions. This is not supported and likely leads to crashes. Please always use the same version of all SDK modules (dependencies). See ", z6 ? "https://docs.sentry.io/platforms/android/troubleshooting/mixed-versions" : "https://docs.sentry.io/platforms/java/troubleshooting/mixed-versions", " for more details."));
    }
}
