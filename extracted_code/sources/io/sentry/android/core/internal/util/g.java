package io.sentry.android.core.internal.util;

import io.sentry.util.AutoClosableReentrantLock;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class g {

    /* renamed from: c, reason: collision with root package name */
    public static final g f48523c = new g();

    /* renamed from: a, reason: collision with root package name */
    public final AutoClosableReentrantLock f48524a = new AutoClosableReentrantLock();

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f48525b = new ArrayList();

    public final ArrayList a() {
        ArrayList arrayList = this.f48525b;
        AutoClosableReentrantLock autoClosableReentrantLock = this.f48524a;
        autoClosableReentrantLock.a();
        try {
            if (!arrayList.isEmpty()) {
                autoClosableReentrantLock.close();
                return arrayList;
            }
            File[] listFiles = new File("/sys/devices/system/cpu").listFiles();
            if (listFiles == null) {
                ArrayList arrayList2 = new ArrayList();
                autoClosableReentrantLock.close();
                return arrayList2;
            }
            for (File file : listFiles) {
                if (file.getName().matches("cpu[0-9]+")) {
                    try {
                        String o3 = io.sentry.util.a.o(new File(file, "cpufreq/cpuinfo_max_freq"));
                        if (o3 != null) {
                            arrayList.add(Integer.valueOf((int) (Long.parseLong(o3.trim()) / 1000)));
                        }
                    } catch (IOException | NumberFormatException unused) {
                    }
                }
            }
            autoClosableReentrantLock.close();
            return arrayList;
        } catch (Throwable th2) {
            try {
                autoClosableReentrantLock.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }
}
