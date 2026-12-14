package ci;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes4.dex */
public final class z0 {

    /* renamed from: b, reason: collision with root package name */
    public static final y0 f24097b;

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ z0[] f24098c;

    /* renamed from: a, reason: collision with root package name */
    public final int f24099a;

    static {
        z0[] z0VarArr = {new z0("REQUIRED_DISPLAY", 0, 0), new z0("OPTIONAL_AND_HIDES_LOWER_PRIORITY", 1, 1), new z0("REQUIRED_AND_HIDES_OPTIONAL", 2, 2)};
        f24098c = z0VarArr;
        P4.y.P(z0VarArr);
        f24097b = new y0(0);
    }

    public z0(String str, int i10, int i11) {
        this.f24099a = i11;
    }

    public static z0 valueOf(String str) {
        return (z0) Enum.valueOf(z0.class, str);
    }

    public static z0[] values() {
        return (z0[]) f24098c.clone();
    }

    public final int a() {
        return this.f24099a;
    }
}
