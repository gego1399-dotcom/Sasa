package a0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: a0.B, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class EnumC1048B {

    /* renamed from: a, reason: collision with root package name */
    public static final EnumC1048B f19421a;

    /* renamed from: b, reason: collision with root package name */
    public static final EnumC1048B f19422b;

    /* renamed from: c, reason: collision with root package name */
    public static final EnumC1048B f19423c;

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ EnumC1048B[] f19424d;

    static {
        EnumC1048B enumC1048B = new EnumC1048B("Left", 0);
        f19421a = enumC1048B;
        EnumC1048B enumC1048B2 = new EnumC1048B("Middle", 1);
        f19422b = enumC1048B2;
        EnumC1048B enumC1048B3 = new EnumC1048B("Right", 2);
        f19423c = enumC1048B3;
        EnumC1048B[] enumC1048BArr = {enumC1048B, enumC1048B2, enumC1048B3};
        f19424d = enumC1048BArr;
        P4.y.P(enumC1048BArr);
    }

    public static EnumC1048B valueOf(String str) {
        return (EnumC1048B) Enum.valueOf(EnumC1048B.class, str);
    }

    public static EnumC1048B[] values() {
        return (EnumC1048B[]) f19424d.clone();
    }
}
