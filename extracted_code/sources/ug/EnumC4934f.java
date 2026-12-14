package ug;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: ug.f, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class EnumC4934f {

    /* renamed from: b, reason: collision with root package name */
    public static final tj.c f55649b;

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ EnumC4934f[] f55650c;

    /* renamed from: a, reason: collision with root package name */
    public final int f55651a;

    static {
        EnumC4934f[] enumC4934fArr = {new EnumC4934f("ONE", 0, 0), new EnumC4934f("FEW", 1, 1), new EnumC4934f("MAX", 2, 2)};
        f55650c = enumC4934fArr;
        P4.y.P(enumC4934fArr);
        f55649b = new tj.c(5);
    }

    public EnumC4934f(String str, int i10, int i11) {
        this.f55651a = i11;
    }

    public static EnumC4934f valueOf(String str) {
        return (EnumC4934f) Enum.valueOf(EnumC4934f.class, str);
    }

    public static EnumC4934f[] values() {
        return (EnumC4934f[]) f55650c.clone();
    }

    public final int a() {
        return this.f55651a;
    }
}
