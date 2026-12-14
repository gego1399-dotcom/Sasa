package B;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class Y {

    /* renamed from: a, reason: collision with root package name */
    public static final Y f1088a;

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ Y[] f1089b;

    static {
        Y y6 = new Y("Restart", 0);
        f1088a = y6;
        Y[] yArr = {y6, new Y("Reverse", 1)};
        f1089b = yArr;
        P4.y.P(yArr);
    }

    public static Y valueOf(String str) {
        return (Y) Enum.valueOf(Y.class, str);
    }

    public static Y[] values() {
        return (Y[]) f1089b.clone();
    }
}
