package Q0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class P {

    /* renamed from: a, reason: collision with root package name */
    public static final P f12578a;

    /* renamed from: b, reason: collision with root package name */
    public static final P f12579b;

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ P[] f12580c;

    static {
        P p10 = new P("Min", 0);
        f12578a = p10;
        P p11 = new P("Max", 1);
        f12579b = p11;
        P[] pArr = {p10, p11};
        f12580c = pArr;
        P4.y.P(pArr);
    }

    public static P valueOf(String str) {
        return (P) Enum.valueOf(P.class, str);
    }

    public static P[] values() {
        return (P[]) f12580c.clone();
    }
}
