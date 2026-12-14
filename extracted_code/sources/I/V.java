package I;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class V {

    /* renamed from: a, reason: collision with root package name */
    public static final V f6771a;

    /* renamed from: b, reason: collision with root package name */
    public static final V f6772b;

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ V[] f6773c;

    static {
        V v10 = new V("Min", 0);
        f6771a = v10;
        V v11 = new V("Max", 1);
        f6772b = v11;
        V[] vArr = {v10, v11};
        f6773c = vArr;
        P4.y.P(vArr);
    }

    public static V valueOf(String str) {
        return (V) Enum.valueOf(V.class, str);
    }

    public static V[] values() {
        return (V[]) f6773c.clone();
    }
}
