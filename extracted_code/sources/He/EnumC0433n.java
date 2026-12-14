package He;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: He.n, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC0433n implements ue.f {

    /* renamed from: b, reason: collision with root package name */
    public static final EnumC0433n f6483b;

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ EnumC0433n[] f6484c;

    /* renamed from: a, reason: collision with root package name */
    public final int f6485a;

    static {
        EnumC0433n enumC0433n = new EnumC0433n("EVENT_TYPE_UNKNOWN", 0, 0);
        EnumC0433n enumC0433n2 = new EnumC0433n("SESSION_START", 1, 1);
        f6483b = enumC0433n2;
        EnumC0433n[] enumC0433nArr = {enumC0433n, enumC0433n2};
        f6484c = enumC0433nArr;
        P4.y.P(enumC0433nArr);
    }

    public EnumC0433n(String str, int i10, int i11) {
        this.f6485a = i11;
    }

    public static EnumC0433n valueOf(String str) {
        return (EnumC0433n) Enum.valueOf(EnumC0433n.class, str);
    }

    public static EnumC0433n[] values() {
        return (EnumC0433n[]) f6484c.clone();
    }

    @Override // ue.f
    public final int getNumber() {
        return this.f6485a;
    }
}
