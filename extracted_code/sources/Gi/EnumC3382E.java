package gi;

import de.C2960k;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: gi.E, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC3382E {

    /* renamed from: b, reason: collision with root package name */
    public static final C2960k f45378b;

    /* renamed from: c, reason: collision with root package name */
    public static final EnumC3382E f45379c;

    /* renamed from: d, reason: collision with root package name */
    public static final EnumC3382E f45380d;

    /* renamed from: e, reason: collision with root package name */
    public static final EnumC3382E f45381e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ EnumC3382E[] f45382f;

    /* renamed from: a, reason: collision with root package name */
    public final int f45383a;

    static {
        EnumC3382E enumC3382E = new EnumC3382E("PLATFORM_ENCODED", 0, 0);
        f45379c = enumC3382E;
        EnumC3382E enumC3382E2 = new EnumC3382E("JSON_ENCODED", 1, 1);
        f45380d = enumC3382E2;
        EnumC3382E enumC3382E3 = new EnumC3382E("UNEXPECTED_STRING", 2, 2);
        f45381e = enumC3382E3;
        EnumC3382E[] enumC3382EArr = {enumC3382E, enumC3382E2, enumC3382E3};
        f45382f = enumC3382EArr;
        P4.y.P(enumC3382EArr);
        f45378b = new C2960k(21);
    }

    public EnumC3382E(String str, int i10, int i11) {
        this.f45383a = i11;
    }

    public static EnumC3382E valueOf(String str) {
        return (EnumC3382E) Enum.valueOf(EnumC3382E.class, str);
    }

    public static EnumC3382E[] values() {
        return (EnumC3382E[]) f45382f.clone();
    }
}
