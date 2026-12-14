package S0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class U {

    /* renamed from: a, reason: collision with root package name */
    public static final U f14711a;

    /* renamed from: b, reason: collision with root package name */
    public static final U f14712b;

    /* renamed from: c, reason: collision with root package name */
    public static final U f14713c;

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ U[] f14714d;

    static {
        U u = new U("IsPlacedInLookahead", 0);
        f14711a = u;
        U u6 = new U("IsPlacedInApproach", 1);
        f14712b = u6;
        U u10 = new U("IsNotPlaced", 2);
        f14713c = u10;
        U[] uArr = {u, u6, u10};
        f14714d = uArr;
        P4.y.P(uArr);
    }

    public static U valueOf(String str) {
        return (U) Enum.valueOf(U.class, str);
    }

    public static U[] values() {
        return (U[]) f14714d.clone();
    }
}
