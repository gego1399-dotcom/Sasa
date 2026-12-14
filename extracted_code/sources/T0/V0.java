package T0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class V0 {

    /* renamed from: a, reason: collision with root package name */
    public static final V0 f15322a;

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ V0[] f15323b;

    static {
        V0 v02 = new V0("Shown", 0);
        V0 v03 = new V0("Hidden", 1);
        f15322a = v03;
        V0[] v0Arr = {v02, v03};
        f15323b = v0Arr;
        P4.y.P(v0Arr);
    }

    public static V0 valueOf(String str) {
        return (V0) Enum.valueOf(V0.class, str);
    }

    public static V0[] values() {
        return (V0[]) f15323b.clone();
    }
}
