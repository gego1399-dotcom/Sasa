package fl;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: fl.a, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC3320a {

    /* renamed from: a, reason: collision with root package name */
    public static final EnumC3320a f44789a;

    /* renamed from: b, reason: collision with root package name */
    public static final EnumC3320a f44790b;

    /* renamed from: c, reason: collision with root package name */
    public static final EnumC3320a f44791c;

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ EnumC3320a[] f44792d;

    static {
        EnumC3320a enumC3320a = new EnumC3320a("SUSPEND", 0);
        f44789a = enumC3320a;
        EnumC3320a enumC3320a2 = new EnumC3320a("DROP_OLDEST", 1);
        f44790b = enumC3320a2;
        EnumC3320a enumC3320a3 = new EnumC3320a("DROP_LATEST", 2);
        f44791c = enumC3320a3;
        EnumC3320a[] enumC3320aArr = {enumC3320a, enumC3320a2, enumC3320a3};
        f44792d = enumC3320aArr;
        P4.y.P(enumC3320aArr);
    }

    public static EnumC3320a valueOf(String str) {
        return (EnumC3320a) Enum.valueOf(EnumC3320a.class, str);
    }

    public static EnumC3320a[] values() {
        return (EnumC3320a[]) f44792d.clone();
    }
}
