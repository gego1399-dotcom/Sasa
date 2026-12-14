package com.google.android.gms.common.config;

import Gb.a;
import android.os.Binder;
import android.os.StrictMode;
import android.util.Log;

/* loaded from: classes3.dex */
public abstract class GservicesValue<T> {

    /* renamed from: c, reason: collision with root package name */
    public static final Object f28932c = new Object();

    /* renamed from: a, reason: collision with root package name */
    public final Object f28933a;

    /* renamed from: b, reason: collision with root package name */
    public Object f28934b = null;

    public GservicesValue(Object obj, String str) {
        this.f28933a = obj;
    }

    public static boolean isInitialized() {
        synchronized (f28932c) {
        }
        return false;
    }

    public static GservicesValue<Float> value(String str, Float f6) {
        return new a(3, str, f6);
    }

    public abstract Object a();

    public final T get() {
        T t9 = (T) this.f28934b;
        if (t9 != null) {
            return t9;
        }
        StrictMode.ThreadPolicy allowThreadDiskReads = StrictMode.allowThreadDiskReads();
        Object obj = f28932c;
        synchronized (obj) {
        }
        synchronized (obj) {
        }
        try {
            try {
                a();
                throw null;
            } catch (SecurityException unused) {
                long clearCallingIdentity = Binder.clearCallingIdentity();
                try {
                    a();
                    throw null;
                } catch (Throwable th2) {
                    Binder.restoreCallingIdentity(clearCallingIdentity);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            StrictMode.setThreadPolicy(allowThreadDiskReads);
            throw th3;
        }
    }

    @Deprecated
    public final T getBinderSafe() {
        return get();
    }

    public void override(T t9) {
        Log.w("GservicesValue", "GservicesValue.override(): test should probably call initForTests() first");
        this.f28934b = t9;
        Object obj = f28932c;
        synchronized (obj) {
            synchronized (obj) {
            }
        }
    }

    public void resetOverride() {
        this.f28934b = null;
    }

    public static GservicesValue<Integer> value(String str, Integer num) {
        return new a(2, str, num);
    }

    public static GservicesValue<Long> value(String str, Long l10) {
        return new a(1, str, l10);
    }

    public static GservicesValue<String> value(String str, String str2) {
        return new a(4, str, str2);
    }

    public static GservicesValue<Boolean> value(String str, boolean z5) {
        return new a(0, str, Boolean.valueOf(z5));
    }
}
