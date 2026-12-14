package Q0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: Q0.t, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class EnumC0713t {

    /* renamed from: a, reason: collision with root package name */
    public static final EnumC0713t f12676a;

    /* renamed from: b, reason: collision with root package name */
    public static final EnumC0713t f12677b;

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ EnumC0713t[] f12678c;

    static {
        EnumC0713t enumC0713t = new EnumC0713t("Width", 0);
        f12676a = enumC0713t;
        EnumC0713t enumC0713t2 = new EnumC0713t("Height", 1);
        f12677b = enumC0713t2;
        EnumC0713t[] enumC0713tArr = {enumC0713t, enumC0713t2};
        f12678c = enumC0713tArr;
        P4.y.P(enumC0713tArr);
    }

    public static EnumC0713t valueOf(String str) {
        return (EnumC0713t) Enum.valueOf(EnumC0713t.class, str);
    }

    public static EnumC0713t[] values() {
        return (EnumC0713t[]) f12678c.clone();
    }
}
