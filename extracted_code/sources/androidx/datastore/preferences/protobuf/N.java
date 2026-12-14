package androidx.datastore.preferences.protobuf;

/* loaded from: classes.dex */
public abstract class N {

    /* renamed from: a, reason: collision with root package name */
    public static final M f21222a;

    /* renamed from: b, reason: collision with root package name */
    public static final M f21223b;

    static {
        X x10 = X.f21243c;
        M m = null;
        try {
            m = (M) Class.forName("androidx.datastore.preferences.protobuf.MapFieldSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        f21222a = m;
        f21223b = new M();
    }
}
