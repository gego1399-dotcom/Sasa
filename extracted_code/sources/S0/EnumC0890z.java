package S0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: S0.z, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class EnumC0890z {

    /* renamed from: a, reason: collision with root package name */
    public static final EnumC0890z f14901a;

    /* renamed from: b, reason: collision with root package name */
    public static final EnumC0890z f14902b;

    /* renamed from: c, reason: collision with root package name */
    public static final EnumC0890z f14903c;

    /* renamed from: d, reason: collision with root package name */
    public static final EnumC0890z f14904d;

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ EnumC0890z[] f14905e;

    static {
        EnumC0890z enumC0890z = new EnumC0890z("LookaheadMeasurement", 0);
        f14901a = enumC0890z;
        EnumC0890z enumC0890z2 = new EnumC0890z("LookaheadPlacement", 1);
        f14902b = enumC0890z2;
        EnumC0890z enumC0890z3 = new EnumC0890z("Measurement", 2);
        f14903c = enumC0890z3;
        EnumC0890z enumC0890z4 = new EnumC0890z("Placement", 3);
        f14904d = enumC0890z4;
        EnumC0890z[] enumC0890zArr = {enumC0890z, enumC0890z2, enumC0890z3, enumC0890z4};
        f14905e = enumC0890zArr;
        P4.y.P(enumC0890zArr);
    }

    public static EnumC0890z valueOf(String str) {
        return (EnumC0890z) Enum.valueOf(EnumC0890z.class, str);
    }

    public static EnumC0890z[] values() {
        return (EnumC0890z[]) f14905e.clone();
    }
}
