package F;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: F.i0, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class EnumC0338i0 {

    /* renamed from: a, reason: collision with root package name */
    public static final EnumC0338i0 f4684a;

    /* renamed from: b, reason: collision with root package name */
    public static final EnumC0338i0 f4685b;

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ EnumC0338i0[] f4686c;

    static {
        EnumC0338i0 enumC0338i0 = new EnumC0338i0("Vertical", 0);
        f4684a = enumC0338i0;
        EnumC0338i0 enumC0338i02 = new EnumC0338i0("Horizontal", 1);
        f4685b = enumC0338i02;
        EnumC0338i0[] enumC0338i0Arr = {enumC0338i0, enumC0338i02};
        f4686c = enumC0338i0Arr;
        P4.y.P(enumC0338i0Arr);
    }

    public static EnumC0338i0 valueOf(String str) {
        return (EnumC0338i0) Enum.valueOf(EnumC0338i0.class, str);
    }

    public static EnumC0338i0[] values() {
        return (EnumC0338i0[]) f4686c.clone();
    }
}
