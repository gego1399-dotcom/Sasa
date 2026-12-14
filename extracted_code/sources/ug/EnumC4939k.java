package ug;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: ug.k, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class EnumC4939k {

    /* renamed from: b, reason: collision with root package name */
    public static final tj.c f55693b;

    /* renamed from: c, reason: collision with root package name */
    public static final EnumC4939k f55694c;

    /* renamed from: d, reason: collision with root package name */
    public static final EnumC4939k f55695d;

    /* renamed from: e, reason: collision with root package name */
    public static final EnumC4939k f55696e;

    /* renamed from: f, reason: collision with root package name */
    public static final EnumC4939k f55697f;

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ EnumC4939k[] f55698g;

    /* renamed from: a, reason: collision with root package name */
    public final int f55699a;

    static {
        EnumC4939k enumC4939k = new EnumC4939k("CONNECTED", 0, 0);
        f55694c = enumC4939k;
        EnumC4939k enumC4939k2 = new EnumC4939k("DISCONNECTED", 1, 1);
        f55695d = enumC4939k2;
        EnumC4939k enumC4939k3 = new EnumC4939k("CONNECTING", 2, 2);
        f55696e = enumC4939k3;
        EnumC4939k enumC4939k4 = new EnumC4939k("DISCONNECTING", 3, 3);
        f55697f = enumC4939k4;
        EnumC4939k[] enumC4939kArr = {enumC4939k, enumC4939k2, enumC4939k3, enumC4939k4};
        f55698g = enumC4939kArr;
        P4.y.P(enumC4939kArr);
        f55693b = new tj.c(8);
    }

    public EnumC4939k(String str, int i10, int i11) {
        this.f55699a = i11;
    }

    public static EnumC4939k valueOf(String str) {
        return (EnumC4939k) Enum.valueOf(EnumC4939k.class, str);
    }

    public static EnumC4939k[] values() {
        return (EnumC4939k[]) f55698g.clone();
    }

    public final int a() {
        return this.f55699a;
    }
}
