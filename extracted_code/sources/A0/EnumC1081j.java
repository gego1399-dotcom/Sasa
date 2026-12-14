package a0;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: a0.j, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class EnumC1081j {

    /* renamed from: a, reason: collision with root package name */
    public static final EnumC1081j f19552a;

    /* renamed from: b, reason: collision with root package name */
    public static final EnumC1081j f19553b;

    /* renamed from: c, reason: collision with root package name */
    public static final EnumC1081j f19554c;

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ EnumC1081j[] f19555d;

    static {
        EnumC1081j enumC1081j = new EnumC1081j("CROSSED", 0);
        f19552a = enumC1081j;
        EnumC1081j enumC1081j2 = new EnumC1081j("NOT_CROSSED", 1);
        f19553b = enumC1081j2;
        EnumC1081j enumC1081j3 = new EnumC1081j("COLLAPSED", 2);
        f19554c = enumC1081j3;
        EnumC1081j[] enumC1081jArr = {enumC1081j, enumC1081j2, enumC1081j3};
        f19555d = enumC1081jArr;
        P4.y.P(enumC1081jArr);
    }

    public static EnumC1081j valueOf(String str) {
        return (EnumC1081j) Enum.valueOf(EnumC1081j.class, str);
    }

    public static EnumC1081j[] values() {
        return (EnumC1081j[]) f19555d.clone();
    }
}
