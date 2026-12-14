package com.google.android.gms.internal.measurement;

import java.util.Collections;
import java.util.Map;

/* renamed from: com.google.android.gms.internal.measurement.e0, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class C2155e0 {

    /* renamed from: a, reason: collision with root package name */
    public static volatile C2155e0 f30189a;

    /* renamed from: b, reason: collision with root package name */
    public static final C2155e0 f30190b;

    static {
        C2155e0 c2155e0 = new C2155e0();
        Map map = Collections.EMPTY_MAP;
        f30190b = c2155e0;
    }

    public static C2155e0 a() {
        C2155e0 c2155e0 = f30189a;
        if (c2155e0 != null) {
            return c2155e0;
        }
        synchronized (C2155e0.class) {
            try {
                C2155e0 c2155e02 = f30189a;
                if (c2155e02 != null) {
                    return c2155e02;
                }
                int i10 = O.f29847a;
                C2155e0 K5 = AbstractC2205j0.K();
                f30189a = K5;
                return K5;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
