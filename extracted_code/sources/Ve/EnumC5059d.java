package ve;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: ve.d, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class EnumC5059d {

    /* renamed from: a, reason: collision with root package name */
    public static final EnumC5059d f56823a;

    /* renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ EnumC5059d[] f56824b;

    static {
        EnumC5059d enumC5059d = new EnumC5059d("DEFAULT", 0);
        f56823a = enumC5059d;
        f56824b = new EnumC5059d[]{enumC5059d, new EnumC5059d("SIGNED", 1), new EnumC5059d("FIXED", 2)};
    }

    public static EnumC5059d valueOf(String str) {
        return (EnumC5059d) Enum.valueOf(EnumC5059d.class, str);
    }

    public static EnumC5059d[] values() {
        return (EnumC5059d[]) f56824b.clone();
    }
}
