package rk;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: rk.e, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class EnumC4733e {

    /* renamed from: a, reason: collision with root package name */
    public static final EnumC4733e f54650a;

    /* renamed from: b, reason: collision with root package name */
    public static final EnumC4733e f54651b;

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ EnumC4733e[] f54652c;

    static {
        EnumC4733e enumC4733e = new EnumC4733e("READ_ONLY", 0);
        f54650a = enumC4733e;
        EnumC4733e enumC4733e2 = new EnumC4733e("MUTABLE", 1);
        f54651b = enumC4733e2;
        f54652c = new EnumC4733e[]{enumC4733e, enumC4733e2};
    }

    public static EnumC4733e valueOf(String str) {
        return (EnumC4733e) Enum.valueOf(EnumC4733e.class, str);
    }

    public static EnumC4733e[] values() {
        return (EnumC4733e[]) f54652c.clone();
    }
}
