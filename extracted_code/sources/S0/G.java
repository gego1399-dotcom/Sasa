package S0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class G {

    /* renamed from: a, reason: collision with root package name */
    public static final G f14644a;

    /* renamed from: b, reason: collision with root package name */
    public static final G f14645b;

    /* renamed from: c, reason: collision with root package name */
    public static final G f14646c;

    /* renamed from: d, reason: collision with root package name */
    public static final G f14647d;

    /* renamed from: e, reason: collision with root package name */
    public static final G f14648e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ G[] f14649f;

    static {
        G g8 = new G("Measuring", 0);
        f14644a = g8;
        G g9 = new G("LookaheadMeasuring", 1);
        f14645b = g9;
        G g10 = new G("LayingOut", 2);
        f14646c = g10;
        G g11 = new G("LookaheadLayingOut", 3);
        f14647d = g11;
        G g12 = new G("Idle", 4);
        f14648e = g12;
        G[] gArr = {g8, g9, g10, g11, g12};
        f14649f = gArr;
        P4.y.P(gArr);
    }

    public static G valueOf(String str) {
        return (G) Enum.valueOf(G.class, str);
    }

    public static G[] values() {
        return (G[]) f14649f.clone();
    }
}
