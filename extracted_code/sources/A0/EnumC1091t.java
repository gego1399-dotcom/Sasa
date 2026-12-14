package a0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: a0.t, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class EnumC1091t {

    /* renamed from: a, reason: collision with root package name */
    public static final EnumC1091t f19584a;

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ EnumC1091t[] f19585b;

    static {
        EnumC1091t enumC1091t = new EnumC1091t("EditableText", 0);
        f19584a = enumC1091t;
        EnumC1091t[] enumC1091tArr = {enumC1091t, new EnumC1091t("StaticText", 1)};
        f19585b = enumC1091tArr;
        P4.y.P(enumC1091tArr);
    }

    public static EnumC1091t valueOf(String str) {
        return (EnumC1091t) Enum.valueOf(EnumC1091t.class, str);
    }

    public static EnumC1091t[] values() {
        return (EnumC1091t[]) f19585b.clone();
    }
}
