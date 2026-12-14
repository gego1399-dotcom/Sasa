package bk;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: bk.m, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class EnumC1541m {

    /* renamed from: a, reason: collision with root package name */
    public static final EnumC1541m f23188a;

    /* renamed from: b, reason: collision with root package name */
    public static final EnumC1541m f23189b;

    /* renamed from: c, reason: collision with root package name */
    public static final EnumC1541m f23190c;

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ EnumC1541m[] f23191d;

    static {
        EnumC1541m enumC1541m = new EnumC1541m("RUNTIME", 0);
        f23188a = enumC1541m;
        EnumC1541m enumC1541m2 = new EnumC1541m("BINARY", 1);
        f23189b = enumC1541m2;
        EnumC1541m enumC1541m3 = new EnumC1541m("SOURCE", 2);
        f23190c = enumC1541m3;
        f23191d = new EnumC1541m[]{enumC1541m, enumC1541m2, enumC1541m3};
    }

    public static EnumC1541m valueOf(String str) {
        return (EnumC1541m) Enum.valueOf(EnumC1541m.class, str);
    }

    public static EnumC1541m[] values() {
        return (EnumC1541m[]) f23191d.clone();
    }
}
