package Q0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class Q {

    /* renamed from: a, reason: collision with root package name */
    public static final Q f12581a;

    /* renamed from: b, reason: collision with root package name */
    public static final Q f12582b;

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ Q[] f12583c;

    static {
        Q q5 = new Q("Width", 0);
        f12581a = q5;
        Q q10 = new Q("Height", 1);
        f12582b = q10;
        Q[] qArr = {q5, q10};
        f12583c = qArr;
        P4.y.P(qArr);
    }

    public static Q valueOf(String str) {
        return (Q) Enum.valueOf(Q.class, str);
    }

    public static Q[] values() {
        return (Q[]) f12583c.clone();
    }
}
