package com.google.android.gms.internal.measurement;

import android.os.StrictMode;
import java.util.Arrays;
import java.util.Iterator;
import java.util.ServiceConfigurationError;

/* renamed from: com.google.android.gms.internal.measurement.l7, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC2232l7 {

    /* renamed from: a, reason: collision with root package name */
    public static final C2222k7 f30303a;

    static {
        C2222k7 c2222k7;
        StrictMode.ThreadPolicy allowThreadDiskReads = StrictMode.allowThreadDiskReads();
        try {
            try {
                Iterator it = Arrays.asList(new C2222k7[0]).iterator();
                if (it.hasNext()) {
                    c2222k7 = (C2222k7) it.next();
                    P4.y.w("Expected at most one FlagsService", !it.hasNext());
                } else {
                    StrictMode.setThreadPolicy(allowThreadDiskReads);
                    c2222k7 = new C2222k7();
                }
                f30303a = c2222k7;
            } catch (Throwable th2) {
                throw new ServiceConfigurationError(th2.getMessage(), th2);
            }
        } finally {
            StrictMode.setThreadPolicy(allowThreadDiskReads);
        }
    }
}
