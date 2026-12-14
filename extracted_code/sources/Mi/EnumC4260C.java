package mi;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: mi.C, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class EnumC4260C {

    /* renamed from: b, reason: collision with root package name */
    public static final ie.i f51918b;

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ EnumC4260C[] f51919c;

    /* renamed from: a, reason: collision with root package name */
    public final int f51920a;

    static {
        EnumC4260C[] enumC4260CArr = {new EnumC4260C("ALWAYS_ALLOW", 0, 0), new EnumC4260C("COMPATIBILITY_MODE", 1, 1), new EnumC4260C("NEVER_ALLOW", 2, 2)};
        f51919c = enumC4260CArr;
        P4.y.P(enumC4260CArr);
        f51918b = new ie.i(24);
    }

    public EnumC4260C(String str, int i10, int i11) {
        this.f51920a = i11;
    }

    public static EnumC4260C valueOf(String str) {
        return (EnumC4260C) Enum.valueOf(EnumC4260C.class, str);
    }

    public static EnumC4260C[] values() {
        return (EnumC4260C[]) f51919c.clone();
    }

    public final int a() {
        return this.f51920a;
    }
}
