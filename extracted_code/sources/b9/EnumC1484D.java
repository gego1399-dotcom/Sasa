package b9;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: b9.D, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class EnumC1484D {

    /* renamed from: a, reason: collision with root package name */
    public static final EnumC1484D f22887a;

    /* renamed from: b, reason: collision with root package name */
    public static final EnumC1484D f22888b;

    /* renamed from: c, reason: collision with root package name */
    public static final EnumC1484D f22889c;

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ EnumC1484D[] f22890d;

    static {
        EnumC1484D enumC1484D = new EnumC1484D("EMAIL", 0);
        f22887a = enumC1484D;
        EnumC1484D enumC1484D2 = new EnumC1484D("PHONE", 1);
        f22888b = enumC1484D2;
        EnumC1484D enumC1484D3 = new EnumC1484D("WHATSAPP", 2);
        f22889c = enumC1484D3;
        EnumC1484D[] enumC1484DArr = {enumC1484D, enumC1484D2, enumC1484D3};
        f22890d = enumC1484DArr;
        P4.y.P(enumC1484DArr);
    }

    public static EnumC1484D valueOf(String str) {
        return (EnumC1484D) Enum.valueOf(EnumC1484D.class, str);
    }

    public static EnumC1484D[] values() {
        return (EnumC1484D[]) f22890d.clone();
    }
}
