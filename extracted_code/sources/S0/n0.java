package S0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class n0 {

    /* renamed from: a, reason: collision with root package name */
    public static final n0 f14864a;

    /* renamed from: b, reason: collision with root package name */
    public static final n0 f14865b;

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ n0[] f14866c;

    static {
        n0 n0Var = new n0("Width", 0);
        f14864a = n0Var;
        n0 n0Var2 = new n0("Height", 1);
        f14865b = n0Var2;
        n0[] n0VarArr = {n0Var, n0Var2};
        f14866c = n0VarArr;
        P4.y.P(n0VarArr);
    }

    public static n0 valueOf(String str) {
        return (n0) Enum.valueOf(n0.class, str);
    }

    public static n0[] values() {
        return (n0[]) f14866c.clone();
    }
}
