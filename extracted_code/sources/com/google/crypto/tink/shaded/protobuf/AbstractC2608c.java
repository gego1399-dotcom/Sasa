package com.google.crypto.tink.shaded.protobuf;

/* renamed from: com.google.crypto.tink.shaded.protobuf.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC2608c {

    /* renamed from: a, reason: collision with root package name */
    public static final Class f32918a;

    /* renamed from: b, reason: collision with root package name */
    public static final boolean f32919b;

    static {
        Class<?> cls;
        Class<?> cls2 = null;
        try {
            cls = Class.forName("libcore.io.Memory");
        } catch (Throwable unused) {
            cls = null;
        }
        f32918a = cls;
        try {
            cls2 = Class.forName("org.robolectric.Robolectric");
        } catch (Throwable unused2) {
        }
        f32919b = cls2 != null;
    }

    public static boolean a() {
        return (f32918a == null || f32919b) ? false : true;
    }
}
