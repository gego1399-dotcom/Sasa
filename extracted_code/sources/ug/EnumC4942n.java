package ug;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: ug.n, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class EnumC4942n {

    /* renamed from: b, reason: collision with root package name */
    public static final tj.c f55718b;

    /* renamed from: c, reason: collision with root package name */
    public static final EnumC4942n f55719c;

    /* renamed from: d, reason: collision with root package name */
    public static final EnumC4942n f55720d;

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ EnumC4942n[] f55721e;

    /* renamed from: a, reason: collision with root package name */
    public final int f55722a;

    static {
        EnumC4942n enumC4942n = new EnumC4942n("WITH_RESPONSE", 0, 0);
        f55719c = enumC4942n;
        EnumC4942n enumC4942n2 = new EnumC4942n("WITHOUT_RESPONSE", 1, 1);
        f55720d = enumC4942n2;
        EnumC4942n[] enumC4942nArr = {enumC4942n, enumC4942n2};
        f55721e = enumC4942nArr;
        P4.y.P(enumC4942nArr);
        f55718b = new tj.c(11);
    }

    public EnumC4942n(String str, int i10, int i11) {
        this.f55722a = i11;
    }

    public static EnumC4942n valueOf(String str) {
        return (EnumC4942n) Enum.valueOf(EnumC4942n.class, str);
    }

    public static EnumC4942n[] values() {
        return (EnumC4942n[]) f55721e.clone();
    }

    public final int a() {
        return this.f55722a;
    }
}
