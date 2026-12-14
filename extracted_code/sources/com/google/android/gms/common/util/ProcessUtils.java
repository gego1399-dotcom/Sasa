package com.google.android.gms.common.util;

import Rj.J;
import V2.r;
import Zl.b;
import android.app.Application;
import android.os.Build;
import android.os.Process;
import android.os.StrictMode;
import cc.n;
import com.google.android.gms.common.internal.Preconditions;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

/* loaded from: classes.dex */
public class ProcessUtils {

    /* renamed from: a, reason: collision with root package name */
    public static String f29258a;

    /* renamed from: b, reason: collision with root package name */
    public static int f29259b;

    /* renamed from: c, reason: collision with root package name */
    public static Boolean f29260c;

    private ProcessUtils() {
    }

    public static boolean a() {
        Boolean bool = f29260c;
        if (bool == null) {
            if (PlatformVersion.isAtLeastP()) {
                bool = Boolean.valueOf(Process.isIsolated());
            } else {
                try {
                    Object V10 = J.V(new r[0]);
                    Object[] objArr = new Object[0];
                    if (V10 == null) {
                        throw new n(b.K("expected a non-null reference", objArr));
                    }
                    bool = (Boolean) V10;
                } catch (ReflectiveOperationException unused) {
                    bool = Boolean.FALSE;
                }
            }
            f29260c = bool;
        }
        return bool.booleanValue();
    }

    public static String getMyProcessName() {
        BufferedReader bufferedReader;
        if (f29258a == null) {
            if (Build.VERSION.SDK_INT >= 28) {
                f29258a = Application.getProcessName();
            } else {
                int i10 = f29259b;
                if (i10 == 0) {
                    i10 = Process.myPid();
                    f29259b = i10;
                }
                String str = null;
                str = null;
                str = null;
                BufferedReader bufferedReader2 = null;
                if (i10 > 0) {
                    try {
                        StringBuilder sb2 = new StringBuilder(String.valueOf(i10).length() + 14);
                        sb2.append("/proc/");
                        sb2.append(i10);
                        sb2.append("/cmdline");
                        String sb3 = sb2.toString();
                        StrictMode.ThreadPolicy allowThreadDiskReads = StrictMode.allowThreadDiskReads();
                        try {
                            bufferedReader = new BufferedReader(new FileReader(sb3));
                        } finally {
                            StrictMode.setThreadPolicy(allowThreadDiskReads);
                        }
                    } catch (IOException unused) {
                        bufferedReader = null;
                    } catch (Throwable th2) {
                        th = th2;
                    }
                    try {
                        String readLine = bufferedReader.readLine();
                        Preconditions.checkNotNull(readLine);
                        str = readLine.trim();
                    } catch (IOException unused2) {
                    } catch (Throwable th3) {
                        th = th3;
                        bufferedReader2 = bufferedReader;
                        IOUtils.closeQuietly(bufferedReader2);
                        throw th;
                    }
                    IOUtils.closeQuietly(bufferedReader);
                }
                f29258a = str;
            }
        }
        return f29258a;
    }
}
