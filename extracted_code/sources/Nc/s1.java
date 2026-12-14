package nc;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class s1 {

    /* renamed from: a, reason: collision with root package name */
    public static final s1 f52820a;

    /* renamed from: b, reason: collision with root package name */
    public static final s1 f52821b;

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ s1[] f52822c;

    static {
        s1 s1Var = new s1("CONSENT", 0);
        f52820a = s1Var;
        s1 s1Var2 = new s1("LEGITIMATE_INTEREST", 1);
        s1 s1Var3 = new s1("FLEXIBLE_CONSENT", 2);
        s1 s1Var4 = new s1("FLEXIBLE_LEGITIMATE_INTEREST", 3);
        f52821b = s1Var4;
        f52822c = new s1[]{s1Var, s1Var2, s1Var3, s1Var4};
    }

    public static s1[] values() {
        return (s1[]) f52822c.clone();
    }
}
