package com.google.android.gms.internal.measurement;

import java.lang.reflect.InvocationTargetException;

/* renamed from: com.google.android.gms.internal.measurement.d, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC2144d {

    /* renamed from: a, reason: collision with root package name */
    public static final AbstractC2154e f30180a;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v6, types: [com.google.android.gms.internal.measurement.e] */
    static {
        C2194i c2194i;
        try {
            c2194i = AbstractC2204j.f30261a;
        } catch (NoClassDefFoundError unused) {
            c2194i = null;
        }
        if (c2194i == null) {
            StringBuilder sb2 = new StringBuilder();
            for (int i10 = 0; i10 < 3; i10++) {
                String str = AbstractC2154e.f30188a[i10];
                try {
                    c2194i = (AbstractC2154e) Class.forName(str).getConstructor(null).newInstance(null);
                } catch (Throwable th2) {
                    th = th2;
                    sb2.append('\n');
                    sb2.append(str);
                    sb2.append(": ");
                    if (th instanceof InvocationTargetException) {
                        th = th.getCause();
                    }
                    sb2.append(th);
                }
            }
            throw new IllegalStateException(sb2.insert(0, "No logging platforms found:").toString());
        }
        f30180a = c2194i;
    }
}
