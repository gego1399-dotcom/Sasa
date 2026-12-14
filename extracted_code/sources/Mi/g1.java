package mi;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes4.dex */
public final class g1 {

    /* renamed from: b, reason: collision with root package name */
    public static final ie.i f52027b;

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ g1[] f52028c;

    /* renamed from: a, reason: collision with root package name */
    public final int f52029a;

    static {
        g1[] g1VarArr = {new g1("SYSTEM_BARS", 0, 0), new g1("DISPLAY_CUTOUT", 1, 1), new g1("CAPTION_BAR", 2, 2), new g1("IME", 3, 3), new g1("MANDATORY_SYSTEM_GESTURES", 4, 4), new g1("NAVIGATION_BARS", 5, 5), new g1("STATUS_BARS", 6, 6), new g1("SYSTEM_GESTURES", 7, 7), new g1("TAPPABLE_ELEMENT", 8, 8)};
        f52028c = g1VarArr;
        P4.y.P(g1VarArr);
        f52027b = new ie.i(27);
    }

    public g1(String str, int i10, int i11) {
        this.f52029a = i11;
    }

    public static g1 valueOf(String str) {
        return (g1) Enum.valueOf(g1.class, str);
    }

    public static g1[] values() {
        return (g1[]) f52028c.clone();
    }

    public final int a() {
        return this.f52029a;
    }
}
