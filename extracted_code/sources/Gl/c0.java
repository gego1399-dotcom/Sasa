package gl;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes4.dex */
public final class c0 {

    /* renamed from: a, reason: collision with root package name */
    public static final c0 f45596a;

    /* renamed from: b, reason: collision with root package name */
    public static final c0 f45597b;

    /* renamed from: c, reason: collision with root package name */
    public static final c0 f45598c;

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ c0[] f45599d;

    static {
        c0 c0Var = new c0("START", 0);
        f45596a = c0Var;
        c0 c0Var2 = new c0("STOP", 1);
        f45597b = c0Var2;
        c0 c0Var3 = new c0("STOP_AND_RESET_REPLAY_CACHE", 2);
        f45598c = c0Var3;
        c0[] c0VarArr = {c0Var, c0Var2, c0Var3};
        f45599d = c0VarArr;
        P4.y.P(c0VarArr);
    }

    public static c0 valueOf(String str) {
        return (c0) Enum.valueOf(c0.class, str);
    }

    public static c0[] values() {
        return (c0[]) f45599d.clone();
    }
}
