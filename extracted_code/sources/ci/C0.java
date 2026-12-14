package ci;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes4.dex */
public final class C0 {

    /* renamed from: b, reason: collision with root package name */
    public static final y0 f23747b;

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ C0[] f23748c;

    /* renamed from: a, reason: collision with root package name */
    public final int f23749a;

    static {
        C0[] c0Arr = {new C0("DOT", 0, 0), new C0("DASH", 1, 1), new C0("GAP", 2, 2)};
        f23748c = c0Arr;
        P4.y.P(c0Arr);
        f23747b = new y0(2);
    }

    public C0(String str, int i10, int i11) {
        this.f23749a = i11;
    }

    public static C0 valueOf(String str) {
        return (C0) Enum.valueOf(C0.class, str);
    }

    public static C0[] values() {
        return (C0[]) f23748c.clone();
    }

    public final int a() {
        return this.f23749a;
    }
}
