package L6;

import android.os.Build;
import android.util.Log;
import com.google.firebase.messaging.ServiceStarter;
import java.io.File;
import java.util.Arrays;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes3.dex */
public final class u {

    /* renamed from: e, reason: collision with root package name */
    public static final boolean f9779e;

    /* renamed from: f, reason: collision with root package name */
    public static final boolean f9780f;

    /* renamed from: g, reason: collision with root package name */
    public static final File f9781g;

    /* renamed from: h, reason: collision with root package name */
    public static volatile u f9782h;

    /* renamed from: b, reason: collision with root package name */
    public int f9784b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f9785c = true;

    /* renamed from: d, reason: collision with root package name */
    public final AtomicBoolean f9786d = new AtomicBoolean(false);

    /* renamed from: a, reason: collision with root package name */
    public final int f9783a = 20000;

    static {
        int i10 = Build.VERSION.SDK_INT;
        f9779e = i10 < 29;
        f9780f = i10 >= 28;
        f9781g = new File("/proc/self/fd");
    }

    public static u a() {
        if (f9782h == null) {
            synchronized (u.class) {
                try {
                    if (f9782h == null) {
                        f9782h = new u();
                    }
                } finally {
                }
            }
        }
        return f9782h;
    }

    public final int b() {
        if (Build.VERSION.SDK_INT == 28) {
            Iterator it = Arrays.asList("GM1900", "GM1901", "GM1903", "GM1911", "GM1915", "ONEPLUS A3000", "ONEPLUS A3010", "ONEPLUS A5010", "ONEPLUS A5000", "ONEPLUS A3003", "ONEPLUS A6000", "ONEPLUS A6003", "ONEPLUS A6010", "ONEPLUS A6013").iterator();
            while (it.hasNext()) {
                if (Build.MODEL.startsWith((String) it.next())) {
                    return ServiceStarter.ERROR_UNKNOWN;
                }
            }
        }
        return this.f9783a;
    }

    public final boolean c(int i10, int i11, boolean z5, boolean z6) {
        boolean z10;
        if (!z5) {
            Log.isLoggable("HardwareConfig", 2);
            return false;
        }
        if (!f9780f) {
            Log.isLoggable("HardwareConfig", 2);
            return false;
        }
        if (f9779e && !this.f9786d.get()) {
            Log.isLoggable("HardwareConfig", 2);
            return false;
        }
        if (z6) {
            Log.isLoggable("HardwareConfig", 2);
            return false;
        }
        if (i10 < 0 || i11 < 0) {
            Log.isLoggable("HardwareConfig", 2);
            return false;
        }
        synchronized (this) {
            try {
                int i12 = this.f9784b + 1;
                this.f9784b = i12;
                if (i12 >= 50) {
                    this.f9784b = 0;
                    int length = f9781g.list().length;
                    long b7 = b();
                    boolean z11 = ((long) length) < b7;
                    this.f9785c = z11;
                    if (!z11 && Log.isLoggable("Downsampler", 5)) {
                        Log.w("Downsampler", "Excluding HARDWARE bitmap config because we're over the file descriptor limit, file descriptors " + length + ", limit " + b7);
                    }
                }
                z10 = this.f9785c;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (z10) {
            return true;
        }
        Log.isLoggable("HardwareConfig", 2);
        return false;
    }
}
