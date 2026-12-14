package ci;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes4.dex */
public final class A0 {

    /* renamed from: b, reason: collision with root package name */
    public static final y0 f23739b;

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ A0[] f23740c;

    /* renamed from: a, reason: collision with root package name */
    public final int f23741a;

    static {
        A0[] a0Arr = {new A0("MARKER", 0, 0), new A0("ADVANCED_MARKER", 1, 1)};
        f23740c = a0Arr;
        P4.y.P(a0Arr);
        f23739b = new y0(1);
    }

    public A0(String str, int i10, int i11) {
        this.f23741a = i11;
    }

    public static A0 valueOf(String str) {
        return (A0) Enum.valueOf(A0.class, str);
    }

    public static A0[] values() {
        return (A0[]) f23740c.clone();
    }

    public final int a() {
        return this.f23741a;
    }
}
