package e0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class u1 {

    /* renamed from: a, reason: collision with root package name */
    public static final u1 f43764a;

    /* renamed from: b, reason: collision with root package name */
    public static final u1 f43765b;

    /* renamed from: c, reason: collision with root package name */
    public static final u1 f43766c;

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ u1[] f43767d;

    static {
        u1 u1Var = new u1("Hidden", 0);
        f43764a = u1Var;
        u1 u1Var2 = new u1("Expanded", 1);
        f43765b = u1Var2;
        u1 u1Var3 = new u1("PartiallyExpanded", 2);
        f43766c = u1Var3;
        f43767d = new u1[]{u1Var, u1Var2, u1Var3};
    }

    public static u1 valueOf(String str) {
        return (u1) Enum.valueOf(u1.class, str);
    }

    public static u1[] values() {
        return (u1[]) f43767d.clone();
    }
}
