package O4;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: O4.l, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC0645l {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ EnumC0645l[] f11134a;

    static {
        EnumC0645l[] enumC0645lArr = {new EnumC0645l("REPLACE", 0), new EnumC0645l("KEEP", 1), new EnumC0645l("UPDATE", 2), new EnumC0645l("CANCEL_AND_REENQUEUE", 3)};
        f11134a = enumC0645lArr;
        P4.y.P(enumC0645lArr);
    }

    public static EnumC0645l valueOf(String str) {
        return (EnumC0645l) Enum.valueOf(EnumC0645l.class, str);
    }

    public static EnumC0645l[] values() {
        return (EnumC0645l[]) f11134a.clone();
    }
}
