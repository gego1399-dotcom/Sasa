package androidx.datastore.preferences.protobuf;

/* renamed from: androidx.datastore.preferences.protobuf.c, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC1269c {

    /* renamed from: a, reason: collision with root package name */
    public static final Class f21257a;

    /* renamed from: b, reason: collision with root package name */
    public static final boolean f21258b;

    static {
        Class<?> cls;
        Class<?> cls2 = null;
        try {
            cls = Class.forName("libcore.io.Memory");
        } catch (Throwable unused) {
            cls = null;
        }
        f21257a = cls;
        try {
            cls2 = Class.forName("org.robolectric.Robolectric");
        } catch (Throwable unused2) {
        }
        f21258b = cls2 != null;
    }

    public static boolean a() {
        return (f21257a == null || f21258b) ? false : true;
    }
}
