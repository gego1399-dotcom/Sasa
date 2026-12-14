package yb;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: yb.g, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class EnumC5338g {

    /* renamed from: a, reason: collision with root package name */
    public static final EnumC5338g f58485a;

    /* renamed from: b, reason: collision with root package name */
    public static final EnumC5338g f58486b;

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ EnumC5338g[] f58487c;

    static {
        EnumC5338g enumC5338g = new EnumC5338g("LEGACY", 0);
        f58485a = enumC5338g;
        EnumC5338g enumC5338g2 = new EnumC5338g("AUTH_INSTANTIATION", 1);
        f58486b = enumC5338g2;
        f58487c = new EnumC5338g[]{enumC5338g, enumC5338g2, new EnumC5338g("CALLER_INSTANTIATION", 2)};
    }

    public static EnumC5338g[] values() {
        return (EnumC5338g[]) f58487c.clone();
    }
}
