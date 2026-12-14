package androidx.datastore.preferences.protobuf;

/* loaded from: classes.dex */
public abstract class U {

    /* renamed from: a, reason: collision with root package name */
    public static final T f21241a;

    /* renamed from: b, reason: collision with root package name */
    public static final T f21242b;

    static {
        X x10 = X.f21243c;
        T t9 = null;
        try {
            t9 = (T) Class.forName("androidx.datastore.preferences.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        f21241a = t9;
        f21242b = new T();
    }
}
