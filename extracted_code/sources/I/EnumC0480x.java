package I;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: I.x, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class EnumC0480x {

    /* renamed from: a, reason: collision with root package name */
    public static final EnumC0480x f6905a;

    /* renamed from: b, reason: collision with root package name */
    public static final EnumC0480x f6906b;

    /* renamed from: c, reason: collision with root package name */
    public static final EnumC0480x f6907c;

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ EnumC0480x[] f6908d;

    static {
        EnumC0480x enumC0480x = new EnumC0480x("Vertical", 0);
        f6905a = enumC0480x;
        EnumC0480x enumC0480x2 = new EnumC0480x("Horizontal", 1);
        f6906b = enumC0480x2;
        EnumC0480x enumC0480x3 = new EnumC0480x("Both", 2);
        f6907c = enumC0480x3;
        EnumC0480x[] enumC0480xArr = {enumC0480x, enumC0480x2, enumC0480x3};
        f6908d = enumC0480xArr;
        P4.y.P(enumC0480xArr);
    }

    public static EnumC0480x valueOf(String str) {
        return (EnumC0480x) Enum.valueOf(EnumC0480x.class, str);
    }

    public static EnumC0480x[] values() {
        return (EnumC0480x[]) f6908d.clone();
    }
}
