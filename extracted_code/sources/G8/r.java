package G8;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class r {

    /* renamed from: a, reason: collision with root package name */
    public static final r f5644a;

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ r[] f5645b;

    static {
        r rVar = new r("BOOK", 0);
        r rVar2 = new r("BUY", 1);
        f5644a = rVar2;
        r[] rVarArr = {rVar, rVar2, new r("CHECKOUT", 2), new r("DONATE", 3), new r("ORDER", 4), new r("PAY", 5), new r("PLAIN", 6), new r("SUBSCRIBE", 7)};
        f5645b = rVarArr;
        P4.y.P(rVarArr);
    }

    public static r valueOf(String str) {
        return (r) Enum.valueOf(r.class, str);
    }

    public static r[] values() {
        return (r[]) f5645b.clone();
    }
}
