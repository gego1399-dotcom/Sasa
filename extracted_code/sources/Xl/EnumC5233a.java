package xl;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: xl.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC5233a {

    /* renamed from: a, reason: collision with root package name */
    public static final EnumC5233a f57779a;

    /* renamed from: b, reason: collision with root package name */
    public static final EnumC5233a f57780b;

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ EnumC5233a[] f57781c;

    static {
        EnumC5233a enumC5233a = new EnumC5233a("NONE", 0);
        f57779a = enumC5233a;
        EnumC5233a enumC5233a2 = new EnumC5233a("ALL_JSON_OBJECTS", 1);
        EnumC5233a enumC5233a3 = new EnumC5233a("POLYMORPHIC", 2);
        f57780b = enumC5233a3;
        EnumC5233a[] enumC5233aArr = {enumC5233a, enumC5233a2, enumC5233a3};
        f57781c = enumC5233aArr;
        P4.y.P(enumC5233aArr);
    }

    public static EnumC5233a valueOf(String str) {
        return (EnumC5233a) Enum.valueOf(EnumC5233a.class, str);
    }

    public static EnumC5233a[] values() {
        return (EnumC5233a[]) f57781c.clone();
    }
}
