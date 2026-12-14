package com.google.protobuf;

/* renamed from: com.google.protobuf.e, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC2651e {

    /* renamed from: a, reason: collision with root package name */
    public static final Class f33446a;

    /* renamed from: b, reason: collision with root package name */
    public static final boolean f33447b;

    static {
        Class<?> cls;
        Class<?> cls2 = null;
        try {
            cls = Class.forName("libcore.io.Memory");
        } catch (Throwable unused) {
            cls = null;
        }
        f33446a = cls;
        try {
            cls2 = Class.forName("org.robolectric.Robolectric");
        } catch (Throwable unused2) {
        }
        f33447b = cls2 != null;
    }

    public static boolean a() {
        return (f33446a == null || f33447b) ? false : true;
    }
}
