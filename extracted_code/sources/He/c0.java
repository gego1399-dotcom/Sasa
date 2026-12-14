package He;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class c0 {

    /* renamed from: a, reason: collision with root package name */
    public static final c0 f6404a;

    /* renamed from: b, reason: collision with root package name */
    public static final c0 f6405b;

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ c0[] f6406c;

    static {
        c0 c0Var = new c0("GENERAL", 0);
        f6404a = c0Var;
        c0 c0Var2 = new c0("FALLBACK", 1);
        f6405b = c0Var2;
        c0[] c0VarArr = {c0Var, c0Var2};
        f6406c = c0VarArr;
        P4.y.P(c0VarArr);
    }

    public static c0 valueOf(String str) {
        return (c0) Enum.valueOf(c0.class, str);
    }

    public static c0[] values() {
        return (c0[]) f6406c.clone();
    }
}
