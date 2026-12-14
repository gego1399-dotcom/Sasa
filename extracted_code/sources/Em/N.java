package Em;

/* loaded from: classes.dex */
public abstract class N {

    /* renamed from: a, reason: collision with root package name */
    public static final ExecutorC0296a f4358a;

    /* renamed from: b, reason: collision with root package name */
    public static final C0298c f4359b;

    /* renamed from: c, reason: collision with root package name */
    public static final C0298c f4360c;

    static {
        String property = System.getProperty("java.vm.name");
        property.getClass();
        if (property.equals("RoboVM")) {
            f4358a = null;
            f4359b = new C0298c(3);
            f4360c = new C0298c(2);
        } else if (property.equals("Dalvik")) {
            f4358a = new ExecutorC0296a(0);
            f4359b = new O(3);
            f4360c = new C0300e(2);
        } else {
            f4358a = null;
            f4359b = new P();
            f4360c = new C0300e(2);
        }
    }
}
