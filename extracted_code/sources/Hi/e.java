package Hi;

/* loaded from: classes4.dex */
public abstract class e {

    /* renamed from: a, reason: collision with root package name */
    public static final Ui.c f6660a;

    static {
        String property = System.getProperty("ktor.internal.cio.disable.chararray.pooling");
        f6660a = property != null ? Boolean.parseBoolean(property) : false ? new d() : new Gi.e(4096, 2);
    }
}
