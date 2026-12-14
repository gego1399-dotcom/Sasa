package xi;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: xi.e, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class EnumC5214e {

    /* renamed from: d, reason: collision with root package name */
    public static final EnumC5214e f57575d;

    /* renamed from: e, reason: collision with root package name */
    public static final EnumC5214e f57576e;

    /* renamed from: f, reason: collision with root package name */
    public static final EnumC5214e f57577f;

    /* renamed from: g, reason: collision with root package name */
    public static final EnumC5214e f57578g;

    /* renamed from: h, reason: collision with root package name */
    public static final EnumC5214e f57579h;

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ EnumC5214e[] f57580i;

    /* renamed from: a, reason: collision with root package name */
    public final boolean f57581a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f57582b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f57583c;

    static {
        EnumC5214e enumC5214e = new EnumC5214e("ALL", true, true, true, 0);
        f57575d = enumC5214e;
        EnumC5214e enumC5214e2 = new EnumC5214e("HEADERS", true, true, false, 1);
        f57576e = enumC5214e2;
        EnumC5214e enumC5214e3 = new EnumC5214e("BODY", true, false, true, 2);
        f57577f = enumC5214e3;
        EnumC5214e enumC5214e4 = new EnumC5214e("INFO", true, false, false, 3);
        f57578g = enumC5214e4;
        EnumC5214e enumC5214e5 = new EnumC5214e("NONE", false, false, false, 4);
        f57579h = enumC5214e5;
        EnumC5214e[] enumC5214eArr = {enumC5214e, enumC5214e2, enumC5214e3, enumC5214e4, enumC5214e5};
        f57580i = enumC5214eArr;
        P4.y.P(enumC5214eArr);
    }

    public EnumC5214e(String str, boolean z5, boolean z6, boolean z10, int i10) {
        this.f57581a = z5;
        this.f57582b = z6;
        this.f57583c = z10;
    }

    public static EnumC5214e valueOf(String str) {
        return (EnumC5214e) Enum.valueOf(EnumC5214e.class, str);
    }

    public static EnumC5214e[] values() {
        return (EnumC5214e[]) f57580i.clone();
    }
}
