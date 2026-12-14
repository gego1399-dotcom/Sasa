package O4;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: O4.m, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC0646m {

    /* renamed from: a, reason: collision with root package name */
    public static final EnumC0646m f11135a;

    /* renamed from: b, reason: collision with root package name */
    public static final EnumC0646m f11136b;

    /* renamed from: c, reason: collision with root package name */
    public static final EnumC0646m f11137c;

    /* renamed from: d, reason: collision with root package name */
    public static final EnumC0646m f11138d;

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ EnumC0646m[] f11139e;

    static {
        EnumC0646m enumC0646m = new EnumC0646m("REPLACE", 0);
        f11135a = enumC0646m;
        EnumC0646m enumC0646m2 = new EnumC0646m("KEEP", 1);
        f11136b = enumC0646m2;
        EnumC0646m enumC0646m3 = new EnumC0646m("APPEND", 2);
        f11137c = enumC0646m3;
        EnumC0646m enumC0646m4 = new EnumC0646m("APPEND_OR_REPLACE", 3);
        f11138d = enumC0646m4;
        EnumC0646m[] enumC0646mArr = {enumC0646m, enumC0646m2, enumC0646m3, enumC0646m4};
        f11139e = enumC0646mArr;
        P4.y.P(enumC0646mArr);
    }

    public static EnumC0646m valueOf(String str) {
        return (EnumC0646m) Enum.valueOf(EnumC0646m.class, str);
    }

    public static EnumC0646m[] values() {
        return (EnumC0646m[]) f11139e.clone();
    }
}
