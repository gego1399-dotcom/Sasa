package S0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class m0 {

    /* renamed from: a, reason: collision with root package name */
    public static final m0 f14861a;

    /* renamed from: b, reason: collision with root package name */
    public static final m0 f14862b;

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ m0[] f14863c;

    static {
        m0 m0Var = new m0("Min", 0);
        f14861a = m0Var;
        m0 m0Var2 = new m0("Max", 1);
        f14862b = m0Var2;
        m0[] m0VarArr = {m0Var, m0Var2};
        f14863c = m0VarArr;
        P4.y.P(m0VarArr);
    }

    public static m0 valueOf(String str) {
        return (m0) Enum.valueOf(m0.class, str);
    }

    public static m0[] values() {
        return (m0[]) f14863c.clone();
    }
}
