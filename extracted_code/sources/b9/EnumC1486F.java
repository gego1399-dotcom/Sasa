package b9;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: b9.F, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class EnumC1486F {

    /* renamed from: a, reason: collision with root package name */
    public static final EnumC1486F f22900a;

    /* renamed from: b, reason: collision with root package name */
    public static final EnumC1486F f22901b;

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ EnumC1486F[] f22902c;

    static {
        EnumC1486F enumC1486F = new EnumC1486F("SANDBOX", 0);
        f22900a = enumC1486F;
        EnumC1486F enumC1486F2 = new EnumC1486F("PROD", 1);
        f22901b = enumC1486F2;
        EnumC1486F[] enumC1486FArr = {enumC1486F, enumC1486F2};
        f22902c = enumC1486FArr;
        P4.y.P(enumC1486FArr);
    }

    public static EnumC1486F valueOf(String str) {
        return (EnumC1486F) Enum.valueOf(EnumC1486F.class, str);
    }

    public static EnumC1486F[] values() {
        return (EnumC1486F[]) f22902c.clone();
    }
}
