package rk;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: rk.g, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class EnumC4735g {

    /* renamed from: a, reason: collision with root package name */
    public static final EnumC4735g f54654a;

    /* renamed from: b, reason: collision with root package name */
    public static final EnumC4735g f54655b;

    /* renamed from: c, reason: collision with root package name */
    public static final EnumC4735g f54656c;

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ EnumC4735g[] f54657d;

    static {
        EnumC4735g enumC4735g = new EnumC4735g("FORCE_FLEXIBILITY", 0);
        f54654a = enumC4735g;
        EnumC4735g enumC4735g2 = new EnumC4735g("NULLABLE", 1);
        f54655b = enumC4735g2;
        EnumC4735g enumC4735g3 = new EnumC4735g("NOT_NULL", 2);
        f54656c = enumC4735g3;
        f54657d = new EnumC4735g[]{enumC4735g, enumC4735g2, enumC4735g3};
    }

    public static EnumC4735g valueOf(String str) {
        return (EnumC4735g) Enum.valueOf(EnumC4735g.class, str);
    }

    public static EnumC4735g[] values() {
        return (EnumC4735g[]) f54657d.clone();
    }
}
