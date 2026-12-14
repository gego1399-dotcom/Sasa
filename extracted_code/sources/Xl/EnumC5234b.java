package xl;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: xl.b, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class EnumC5234b {

    /* renamed from: a, reason: collision with root package name */
    public static final EnumC5234b f57782a;

    /* renamed from: b, reason: collision with root package name */
    public static final EnumC5234b f57783b;

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ EnumC5234b[] f57784c;

    static {
        EnumC5234b enumC5234b = new EnumC5234b("WHITESPACE_SEPARATED", 0);
        f57782a = enumC5234b;
        EnumC5234b enumC5234b2 = new EnumC5234b("ARRAY_WRAPPED", 1);
        f57783b = enumC5234b2;
        EnumC5234b[] enumC5234bArr = {enumC5234b, enumC5234b2, new EnumC5234b("AUTO_DETECT", 2)};
        f57784c = enumC5234bArr;
        P4.y.P(enumC5234bArr);
    }

    public static EnumC5234b valueOf(String str) {
        return (EnumC5234b) Enum.valueOf(EnumC5234b.class, str);
    }

    public static EnumC5234b[] values() {
        return (EnumC5234b[]) f57784c.clone();
    }
}
