package Q0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: Q0.s, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class EnumC0712s {

    /* renamed from: a, reason: collision with root package name */
    public static final EnumC0712s f12663a;

    /* renamed from: b, reason: collision with root package name */
    public static final EnumC0712s f12664b;

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ EnumC0712s[] f12665c;

    static {
        EnumC0712s enumC0712s = new EnumC0712s("Min", 0);
        f12663a = enumC0712s;
        EnumC0712s enumC0712s2 = new EnumC0712s("Max", 1);
        f12664b = enumC0712s2;
        EnumC0712s[] enumC0712sArr = {enumC0712s, enumC0712s2};
        f12665c = enumC0712sArr;
        P4.y.P(enumC0712sArr);
    }

    public static EnumC0712s valueOf(String str) {
        return (EnumC0712s) Enum.valueOf(EnumC0712s.class, str);
    }

    public static EnumC0712s[] values() {
        return (EnumC0712s[]) f12665c.clone();
    }
}
