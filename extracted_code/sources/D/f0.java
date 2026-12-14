package D;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class f0 {

    /* renamed from: a, reason: collision with root package name */
    public static final f0 f2907a;

    /* renamed from: b, reason: collision with root package name */
    public static final f0 f2908b;

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ f0[] f2909c;

    static {
        f0 f0Var = new f0("Default", 0);
        f2907a = f0Var;
        f0 f0Var2 = new f0("UserInput", 1);
        f2908b = f0Var2;
        f0[] f0VarArr = {f0Var, f0Var2, new f0("PreventUserInput", 2)};
        f2909c = f0VarArr;
        P4.y.P(f0VarArr);
    }

    public static f0 valueOf(String str) {
        return (f0) Enum.valueOf(f0.class, str);
    }

    public static f0[] values() {
        return (f0[]) f2909c.clone();
    }
}
