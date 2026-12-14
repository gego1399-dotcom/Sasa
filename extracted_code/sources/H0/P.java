package h0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class P {

    /* renamed from: a, reason: collision with root package name */
    public static final P f45755a;

    /* renamed from: b, reason: collision with root package name */
    public static final P f45756b;

    /* renamed from: c, reason: collision with root package name */
    public static final P f45757c;

    /* renamed from: d, reason: collision with root package name */
    public static final P f45758d;

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ P[] f45759e;

    static {
        P p10 = new P("IGNORED", 0);
        f45755a = p10;
        P p11 = new P("SCHEDULED", 1);
        f45756b = p11;
        P p12 = new P("DEFERRED", 2);
        f45757c = p12;
        P p13 = new P("IMMINENT", 3);
        f45758d = p13;
        P[] pArr = {p10, p11, p12, p13};
        f45759e = pArr;
        P4.y.P(pArr);
    }

    public static P valueOf(String str) {
        return (P) Enum.valueOf(P.class, str);
    }

    public static P[] values() {
        return (P[]) f45759e.clone();
    }
}
