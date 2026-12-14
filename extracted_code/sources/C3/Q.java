package c3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class Q {

    /* renamed from: a, reason: collision with root package name */
    public static final Q f23299a;

    /* renamed from: b, reason: collision with root package name */
    public static final Q f23300b;

    /* renamed from: c, reason: collision with root package name */
    public static final Q f23301c;

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ Q[] f23302d;

    static {
        Q q5 = new Q("PASS_THROUGH", 0);
        f23299a = q5;
        Q q10 = new Q("DISCARD_AFTER_NEXT_SAMPLE_METADATA", 1);
        f23300b = q10;
        Q q11 = new Q("DISCARDING", 2);
        f23301c = q11;
        f23302d = new Q[]{q5, q10, q11};
    }

    public static Q valueOf(String str) {
        return (Q) Enum.valueOf(Q.class, str);
    }

    public static Q[] values() {
        return (Q[]) f23302d.clone();
    }
}
