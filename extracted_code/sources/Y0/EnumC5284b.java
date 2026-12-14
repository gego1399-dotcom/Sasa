package y0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: y0.b, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class EnumC5284b {

    /* renamed from: a, reason: collision with root package name */
    public static final EnumC5284b f57977a;

    /* renamed from: b, reason: collision with root package name */
    public static final EnumC5284b f57978b;

    /* renamed from: c, reason: collision with root package name */
    public static final EnumC5284b f57979c;

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ EnumC5284b[] f57980d;

    static {
        EnumC5284b enumC5284b = new EnumC5284b("None", 0);
        f57977a = enumC5284b;
        EnumC5284b enumC5284b2 = new EnumC5284b("Cancelled", 1);
        f57978b = enumC5284b2;
        EnumC5284b enumC5284b3 = new EnumC5284b("Redirected", 2);
        f57979c = enumC5284b3;
        EnumC5284b[] enumC5284bArr = {enumC5284b, enumC5284b2, enumC5284b3, new EnumC5284b("RedirectCancelled", 3)};
        f57980d = enumC5284bArr;
        P4.y.P(enumC5284bArr);
    }

    public static EnumC5284b valueOf(String str) {
        return (EnumC5284b) Enum.valueOf(EnumC5284b.class, str);
    }

    public static EnumC5284b[] values() {
        return (EnumC5284b[]) f57980d.clone();
    }
}
