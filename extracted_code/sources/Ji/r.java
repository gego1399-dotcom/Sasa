package ji;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes4.dex */
public final class r {

    /* renamed from: b, reason: collision with root package name */
    public static final ie.i f50134b;

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ r[] f50135c;

    /* renamed from: a, reason: collision with root package name */
    public final int f50136a;

    static {
        r[] rVarArr = {new r("DASH", 0, 0), new r("HLS", 1, 1), new r("SS", 2, 2)};
        f50135c = rVarArr;
        P4.y.P(rVarArr);
        f50134b = new ie.i(9);
    }

    public r(String str, int i10, int i11) {
        this.f50136a = i11;
    }

    public static r valueOf(String str) {
        return (r) Enum.valueOf(r.class, str);
    }

    public static r[] values() {
        return (r[]) f50135c.clone();
    }

    public final int a() {
        return this.f50136a;
    }
}
