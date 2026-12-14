package G8;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class q {

    /* renamed from: a, reason: collision with root package name */
    public static final q f5642a;

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ q[] f5643b;

    static {
        q qVar = new q("DARK", 0);
        f5642a = qVar;
        q[] qVarArr = {qVar, new q("LIGHT", 1)};
        f5643b = qVarArr;
        P4.y.P(qVarArr);
    }

    public static q valueOf(String str) {
        return (q) Enum.valueOf(q.class, str);
    }

    public static q[] values() {
        return (q[]) f5643b.clone();
    }
}
