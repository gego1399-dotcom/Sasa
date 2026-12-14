package He;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: He.j, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC0429j implements ue.f {

    /* renamed from: b, reason: collision with root package name */
    public static final EnumC0429j f6470b;

    /* renamed from: c, reason: collision with root package name */
    public static final EnumC0429j f6471c;

    /* renamed from: d, reason: collision with root package name */
    public static final EnumC0429j f6472d;

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ EnumC0429j[] f6473e;

    /* renamed from: a, reason: collision with root package name */
    public final int f6474a;

    static {
        EnumC0429j enumC0429j = new EnumC0429j("COLLECTION_UNKNOWN", 0, 0);
        EnumC0429j enumC0429j2 = new EnumC0429j("COLLECTION_SDK_NOT_INSTALLED", 1, 1);
        f6470b = enumC0429j2;
        EnumC0429j enumC0429j3 = new EnumC0429j("COLLECTION_ENABLED", 2, 2);
        f6471c = enumC0429j3;
        EnumC0429j enumC0429j4 = new EnumC0429j("COLLECTION_DISABLED", 3, 3);
        f6472d = enumC0429j4;
        EnumC0429j[] enumC0429jArr = {enumC0429j, enumC0429j2, enumC0429j3, enumC0429j4, new EnumC0429j("COLLECTION_DISABLED_REMOTE", 4, 4), new EnumC0429j("COLLECTION_SAMPLED", 5, 5)};
        f6473e = enumC0429jArr;
        P4.y.P(enumC0429jArr);
    }

    public EnumC0429j(String str, int i10, int i11) {
        this.f6474a = i11;
    }

    public static EnumC0429j valueOf(String str) {
        return (EnumC0429j) Enum.valueOf(EnumC0429j.class, str);
    }

    public static EnumC0429j[] values() {
        return (EnumC0429j[]) f6473e.clone();
    }

    @Override // ue.f
    public final int getNumber() {
        return this.f6474a;
    }
}
