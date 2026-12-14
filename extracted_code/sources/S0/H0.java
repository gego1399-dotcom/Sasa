package S0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class H0 {

    /* renamed from: a, reason: collision with root package name */
    public static final H0 f14653a;

    /* renamed from: b, reason: collision with root package name */
    public static final H0 f14654b;

    /* renamed from: c, reason: collision with root package name */
    public static final H0 f14655c;

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ H0[] f14656d;

    static {
        H0 h02 = new H0("ContinueTraversal", 0);
        f14653a = h02;
        H0 h03 = new H0("SkipSubtreeAndContinueTraversal", 1);
        f14654b = h03;
        H0 h04 = new H0("CancelTraversal", 2);
        f14655c = h04;
        H0[] h0Arr = {h02, h03, h04};
        f14656d = h0Arr;
        P4.y.P(h0Arr);
    }

    public static H0 valueOf(String str) {
        return (H0) Enum.valueOf(H0.class, str);
    }

    public static H0[] values() {
        return (H0[]) f14656d.clone();
    }
}
