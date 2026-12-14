package com.oppwa.mobile.connect.utils;

import A.B;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.text.TextUtils;
import android.util.Log;
import com.oppwa.mobile.connect.exception.PaymentError;
import com.oppwa.mobile.connect.provider.Connect;
import com.oppwa.mobile.connect.utils.LogSender;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.lang.ref.SoftReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.TimeUnit;
import java.util.function.Consumer;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public class Logger {

    /* renamed from: a, reason: collision with root package name */
    static final String f39939a = "com.oppwa.mobile.connect.utils.Logger";

    /* renamed from: c, reason: collision with root package name */
    protected static String f39941c;

    /* renamed from: d, reason: collision with root package name */
    private static Context f39942d;

    /* renamed from: e, reason: collision with root package name */
    private static String f39943e;

    /* renamed from: f, reason: collision with root package name */
    private static Connect.ProviderMode f39944f;

    /* renamed from: g, reason: collision with root package name */
    private static SoftReference<Pattern> f39945g;

    /* renamed from: h, reason: collision with root package name */
    private static File f39946h;

    /* renamed from: b, reason: collision with root package name */
    private static final Integer f39940b = 4;

    /* renamed from: i, reason: collision with root package name */
    private static LogLevel f39947i = LogLevel.INFO;

    /* renamed from: j, reason: collision with root package name */
    private static LogSender f39948j = new LogSender();

    public enum LogLevel {
        OFF(0),
        ERROR(100),
        WARN(200),
        INFO(300),
        DEBUG(Integer.MAX_VALUE);

        public final int value;

        LogLevel(int i10) {
            this.value = i10;
        }

        public int getValue() {
            return this.value;
        }
    }

    private static String a(String str, String str2) {
        return (String) Optional.ofNullable(str).map(new com.oppwa.mobile.connect.payment.b(str2, 2)).orElse(str2);
    }

    public static void checkOutdatedFiles(Context context) {
        File[] listFiles;
        File c2 = c(context);
        if (c2 == null || (listFiles = c2.listFiles()) == null) {
            return;
        }
        for (File file : listFiles) {
            String replace = file.getName().replace(".txt", "");
            if (c(replace)) {
                if (d(replace)) {
                    a(context, replace);
                } else {
                    a(context, replace, (LogSender.CompleteListener) null);
                }
            }
        }
    }

    private static boolean d(String str) {
        return System.currentTimeMillis() - b(str).longValue() > TimeUnit.SECONDS.toMillis(1800L);
    }

    public static void debug(String str) {
        debug(null, str);
    }

    public static void error(String str) {
        error((String) null, str);
    }

    public static LogLevel getLogLevel() {
        return f39947i;
    }

    public static void info(String str) {
        info(null, str);
    }

    public static void init(Context context) {
        f39942d = context;
    }

    public static boolean isReady() {
        return (f39944f == null || f39943e == null) ? false : true;
    }

    public static void sendLogs() {
        String str = f39941c;
        if (str != null) {
            a(f39942d, str, (LogSender.CompleteListener) null);
        }
    }

    public static void setCurrentCheckoutId(String str) {
        if (TextUtils.equals(f39943e, str)) {
            return;
        }
        f39943e = str;
        info(LibraryHelper.getLibrariesInfo());
    }

    public static void setLogLevel(LogLevel logLevel) {
        f39947i = logLevel;
    }

    public static void setProviderMode(Connect.ProviderMode providerMode) {
        f39944f = providerMode;
    }

    public static void warning(String str) {
        warning(null, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String b(String str, String str2) {
        return j0.f.i(str2, ": ", str);
    }

    public static File c(Context context) {
        if (f39946h == null) {
            f39946h = b(context);
        }
        return f39946h;
    }

    public static void debug(String str, String str2) {
        a(LogLevel.DEBUG, str, a(str, str2));
    }

    public static void error(String str, String str2) {
        String a2 = a(str, str2);
        LogLevel logLevel = LogLevel.ERROR;
        a(logLevel, str, a2);
        if (f39944f == Connect.ProviderMode.TEST) {
            Log.e(f39939a, logLevel + ": " + a2);
        }
    }

    public static void info(String str, String str2) {
        a(LogLevel.INFO, str, a(str, str2));
    }

    public static void warning(String str, String str2) {
        String a2 = a(str, str2);
        LogLevel logLevel = LogLevel.WARN;
        a(logLevel, str, a2);
        if (f39944f == Connect.ProviderMode.TEST) {
            Log.w(f39939a, logLevel + ": " + a2);
        }
    }

    public static void sendLogs(LogSender.CompleteListener completeListener) {
        String str = f39941c;
        if (str != null) {
            a(f39942d, str, completeListener);
        }
    }

    private static String a(StackTraceElement[] stackTraceElementArr) {
        StringBuilder sb2 = new StringBuilder();
        for (StackTraceElement stackTraceElement : stackTraceElementArr) {
            sb2.append('\n');
            sb2.append(stackTraceElement.toString());
        }
        return sb2.toString();
    }

    public static File c(Context context, String str) {
        if (c(context) == null) {
            return null;
        }
        return new File(c(context).getPath() + "/" + str + ".txt");
    }

    public static void error(String str, PaymentError paymentError) {
        error(str, paymentError.getErrorCode() + " - " + paymentError.getErrorMessage());
    }

    private static boolean c(String str) {
        return a().matcher(str).matches();
    }

    public static void error(Throwable th2) {
        String th3 = th2.toString();
        String a2 = a(th2.getStackTrace());
        a(LogLevel.ERROR, (String) null, th3 + a2);
    }

    public static void a(LogLevel logLevel, String str, String str2) {
        if (f39943e == null || f39944f == null || logLevel.getValue() > f39947i.getValue()) {
            return;
        }
        if (f39941c == null) {
            f39941c = a(f39944f, Long.valueOf(System.currentTimeMillis()));
        }
        a(c(f39942d, f39941c), a(new c(f39943e, logLevel.name(), String.valueOf(System.currentTimeMillis()), a(str, str2))));
    }

    public static List<c> b(Context context, String str) {
        StringBuilder sb2 = new StringBuilder();
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader(c(context.getApplicationContext(), str)));
            while (true) {
                try {
                    String readLine = bufferedReader.readLine();
                    if (readLine == null) {
                        break;
                    }
                    sb2.append(readLine);
                    sb2.append("\n");
                } finally {
                }
            }
            bufferedReader.close();
        } catch (Exception e10) {
            try {
                a(e10);
            } catch (Exception e11) {
                a(e11);
            }
        }
        return a(sb2.toString().split("\n"));
    }

    public static void error(String str, String str2, Throwable th2) {
        a(LogLevel.ERROR, str, B.r(new StringBuilder(), a(str, str2), "\n", th2.toString(), a(th2.getStackTrace())));
    }

    private static void a(File file, String str) {
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                try {
                    fileOutputStream = new FileOutputStream(file, true);
                } catch (IOException e10) {
                    a(e10);
                    return;
                }
            } catch (Exception e11) {
                e = e11;
            }
        } catch (Throwable th2) {
            th = th2;
            fileOutputStream = fileOutputStream2;
        }
        try {
            fileOutputStream.write(str.getBytes());
            fileOutputStream.close();
        } catch (Exception e12) {
            e = e12;
            fileOutputStream2 = fileOutputStream;
            a(e);
            if (fileOutputStream2 != null) {
                fileOutputStream2.close();
            }
        } catch (Throwable th3) {
            th = th3;
            if (fileOutputStream != null) {
                try {
                    fileOutputStream.close();
                } catch (IOException e13) {
                    a(e13);
                }
            }
            throw th;
        }
    }

    private static File b(Context context) {
        File file = new File(context.getFilesDir().getPath() + "/logs");
        if (file.exists() || file.mkdirs()) {
            return file;
        }
        return null;
    }

    private static void b(Context context, List<c> list, String str, LogSender.CompleteListener completeListener) {
        a(context, str);
        Connect.ProviderMode a2 = a(str);
        long longValue = b(str).longValue();
        for (Map.Entry<String, List<c>> entry : a(list).entrySet()) {
            String a10 = a(a2, Long.valueOf(longValue));
            List<c> value = entry.getValue();
            Iterator<c> it = value.iterator();
            while (it.hasNext()) {
                a(c(context, a10), a(it.next()));
            }
            a(context, value, a10, completeListener);
            longValue++;
        }
    }

    private static String a(c cVar) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(cVar.a());
        sb2.append("\n");
        sb2.append(cVar.b());
        sb2.append("\n");
        sb2.append(cVar.d());
        sb2.append("\n");
        return B.q(sb2, cVar.c(), "\n*****\n");
    }

    private static Long b(String str) {
        return Long.valueOf(Long.parseLong(str.substring(f39940b.intValue())));
    }

    private static void a(Context context, String str, LogSender.CompleteListener completeListener) {
        List<c> b7 = b(context, str);
        if (b7.isEmpty()) {
            return;
        }
        String a2 = b7.get(0).a();
        Iterator<c> it = b7.iterator();
        while (it.hasNext()) {
            if (!a2.equals(it.next().a())) {
                b(context, b7, str, completeListener);
                return;
            }
        }
        a(context, b7, str, completeListener);
    }

    private static void a(Context context, final List<c> list, String str, final LogSender.CompleteListener completeListener) {
        if (!a(context) || list.isEmpty()) {
            return;
        }
        if (str.equals(f39941c)) {
            f39941c = null;
        }
        final Connect.ProviderMode a2 = a(str);
        Optional.ofNullable(c(context, str)).ifPresent(new Consumer() { // from class: com.oppwa.mobile.connect.utils.e
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                Logger.a(LogSender.CompleteListener.this, list, a2, (File) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(LogSender.CompleteListener completeListener, List list, Connect.ProviderMode providerMode, File file) {
        f39948j.a(completeListener);
        f39948j.b(list, providerMode, file);
    }

    private static List<c> a(String[] strArr) {
        ArrayList arrayList = new ArrayList();
        StringBuilder sb2 = new StringBuilder();
        String str = "";
        String str2 = "";
        String str3 = str2;
        int i10 = 0;
        for (String str4 : strArr) {
            if (str4.equals("*****")) {
                arrayList.add(new c(str, str2, str3, sb2.toString()));
                sb2 = new StringBuilder();
                i10 = 0;
            } else {
                if (i10 == 0) {
                    str = str4;
                } else if (i10 == 1) {
                    str2 = str4;
                } else if (i10 != 2) {
                    if (sb2.length() > 0) {
                        sb2.append("\n");
                    }
                    sb2.append(str4);
                } else {
                    str3 = str4;
                }
                i10++;
            }
        }
        return arrayList;
    }

    private static boolean a(Context context) {
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
        return activeNetworkInfo != null && activeNetworkInfo.isConnectedOrConnecting();
    }

    private static void a(Exception exc) {
        Log.e(f39939a, "Error: ", exc);
    }

    private static Pattern a() {
        SoftReference<Pattern> softReference = f39945g;
        if (softReference == null || softReference.get() == null) {
            f39945g = new SoftReference<>(Pattern.compile("[a-zA-Z]{4}[0-9]{10,}$"));
        }
        return f39945g.get();
    }

    private static String a(Connect.ProviderMode providerMode) {
        if (providerMode == Connect.ProviderMode.LIVE) {
            return "logL";
        }
        return "logT";
    }

    public static Connect.ProviderMode a(String str) {
        if (str.substring(0, Math.min(str.length(), f39940b.intValue())).equals("logL")) {
            return Connect.ProviderMode.LIVE;
        }
        return Connect.ProviderMode.TEST;
    }

    private static String a(Connect.ProviderMode providerMode, Long l10) {
        return a(providerMode) + l10;
    }

    private static void a(Context context, String str) {
        File c2 = c(context, str);
        if (c2 == null || c2.delete()) {
            return;
        }
        Log.e(f39939a, "Cannot delete the log file: " + c2);
    }

    public static HashMap<String, List<c>> a(List<c> list) {
        HashMap<String, List<c>> hashMap = new HashMap<>();
        for (c cVar : list) {
            String a2 = cVar.a();
            if (hashMap.containsKey(a2)) {
                List<c> list2 = hashMap.get(a2);
                if (list2 != null) {
                    list2.add(cVar);
                }
            } else {
                ArrayList arrayList = new ArrayList();
                arrayList.add(cVar);
                hashMap.put(a2, arrayList);
            }
        }
        return hashMap;
    }
}
