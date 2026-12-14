package He;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: He.z, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC0444z implements ue.f {

    /* renamed from: b, reason: collision with root package name */
    public static final EnumC0444z f6504b;

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ EnumC0444z[] f6505c;

    /* renamed from: a, reason: collision with root package name */
    public final int f6506a;

    static {
        EnumC0444z enumC0444z = new EnumC0444z("LOG_ENVIRONMENT_UNKNOWN", 0, 0);
        EnumC0444z enumC0444z2 = new EnumC0444z("LOG_ENVIRONMENT_AUTOPUSH", 1, 1);
        EnumC0444z enumC0444z3 = new EnumC0444z("LOG_ENVIRONMENT_STAGING", 2, 2);
        EnumC0444z enumC0444z4 = new EnumC0444z("LOG_ENVIRONMENT_PROD", 3, 3);
        f6504b = enumC0444z4;
        EnumC0444z[] enumC0444zArr = {enumC0444z, enumC0444z2, enumC0444z3, enumC0444z4};
        f6505c = enumC0444zArr;
        P4.y.P(enumC0444zArr);
    }

    public EnumC0444z(String str, int i10, int i11) {
        this.f6506a = i11;
    }

    public static EnumC0444z valueOf(String str) {
        return (EnumC0444z) Enum.valueOf(EnumC0444z.class, str);
    }

    public static EnumC0444z[] values() {
        return (EnumC0444z[]) f6505c.clone();
    }

    @Override // ue.f
    public final int getNumber() {
        return this.f6506a;
    }
}
