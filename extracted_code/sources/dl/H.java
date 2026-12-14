package dl;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class H {

    /* renamed from: a, reason: collision with root package name */
    public static final H f42932a;

    /* renamed from: b, reason: collision with root package name */
    public static final H f42933b;

    /* renamed from: c, reason: collision with root package name */
    public static final H f42934c;

    /* renamed from: d, reason: collision with root package name */
    public static final H f42935d;

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ H[] f42936e;

    static {
        H h6 = new H("DEFAULT", 0);
        f42932a = h6;
        H h10 = new H("LAZY", 1);
        f42933b = h10;
        H h11 = new H("ATOMIC", 2);
        f42934c = h11;
        H h12 = new H("UNDISPATCHED", 3);
        f42935d = h12;
        H[] hArr = {h6, h10, h11, h12};
        f42936e = hArr;
        P4.y.P(hArr);
    }

    public static H valueOf(String str) {
        return (H) Enum.valueOf(H.class, str);
    }

    public static H[] values() {
        return (H[]) f42936e.clone();
    }
}
