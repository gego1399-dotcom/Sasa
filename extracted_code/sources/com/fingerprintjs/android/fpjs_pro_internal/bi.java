package com.fingerprintjs.android.fpjs_pro_internal;

import java.io.InputStream;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class bi {

    /* renamed from: a, reason: collision with root package name */
    public static int f27948a;

    /* renamed from: b, reason: collision with root package name */
    public static int f27949b;

    public static int a() {
        int i10 = f27948a;
        int i11 = i10 % 7703054;
        f27948a = i10 + 1;
        if (i11 != 0) {
            return f27949b;
        }
        int a2 = Rh.C.a(1500619143);
        f27949b = a2;
        return a2;
    }

    public static final N14263A23323<String, Throwable> component5(List<String> list) {
        try {
            Runtime runtime = Runtime.getRuntime();
            Intrinsics.checkNotNull(runtime);
            boolean z5 = false;
            Process exec = runtime.exec((String[]) list.toArray(new String[0]));
            Intrinsics.checkNotNull(exec);
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            long nanoTime = System.nanoTime();
            long nanos = timeUnit.toNanos(1000L);
            while (true) {
                try {
                    exec.exitValue();
                    z5 = true;
                    break;
                } catch (IllegalThreadStateException unused) {
                    if (nanos > 0) {
                        Thread.sleep(Math.min(TimeUnit.NANOSECONDS.toMillis(nanos) + 1, 100L));
                    }
                    nanos = timeUnit.toNanos(1000L) - (System.nanoTime() - nanoTime);
                    if (nanos <= 0) {
                        break;
                    }
                }
            }
            if (!z5) {
                exec.destroy();
                throw new TimeoutException();
            }
            if (exec.exitValue() != 0) {
                throw new Exception();
            }
            InputStream inputStream = exec.getInputStream();
            Intrinsics.checkNotNull(inputStream);
            try {
                String str = new String(A2.k.R(inputStream), kotlin.text.a.f50919a);
                P4.y.A(inputStream, null);
                return new component8(str);
            } finally {
            }
        } catch (Throwable th2) {
            return new setTopP6481(th2);
        }
    }
}
