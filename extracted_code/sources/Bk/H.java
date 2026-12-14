package Bk;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes4.dex */
public abstract class H {

    /* renamed from: a, reason: collision with root package name */
    public static final G f2091a;

    /* renamed from: b, reason: collision with root package name */
    public static final F f2092b;

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ H[] f2093c;

    static {
        G g8 = new G();
        f2091a = g8;
        F f6 = new F();
        f2092b = f6;
        f2093c = new H[]{g8, f6};
    }

    public static H valueOf(String str) {
        return (H) Enum.valueOf(H.class, str);
    }

    public static H[] values() {
        return (H[]) f2093c.clone();
    }

    public abstract String a(String str);
}
