package A0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class J {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ J[] f237a;

    static {
        J[] jArr = {new J("CounterClockwise", 0), new J("Clockwise", 1)};
        f237a = jArr;
        P4.y.P(jArr);
    }

    public static J valueOf(String str) {
        return (J) Enum.valueOf(J.class, str);
    }

    public static J[] values() {
        return (J[]) f237a.clone();
    }
}
