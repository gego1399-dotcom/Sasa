package ug;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: ug.e, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class EnumC4933e {

    /* renamed from: b, reason: collision with root package name */
    public static final tj.c f55640b;

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ EnumC4933e[] f55641c;

    /* renamed from: a, reason: collision with root package name */
    public final int f55642a;

    static {
        EnumC4933e[] enumC4933eArr = {new EnumC4933e("BALANCED", 0, 0), new EnumC4933e("LOW_LATENCY", 1, 1), new EnumC4933e("LOW_POWER", 2, 2), new EnumC4933e("OPPORTUNISTIC", 3, 3)};
        f55641c = enumC4933eArr;
        P4.y.P(enumC4933eArr);
        f55640b = new tj.c(4);
    }

    public EnumC4933e(String str, int i10, int i11) {
        this.f55642a = i11;
    }

    public static EnumC4933e valueOf(String str) {
        return (EnumC4933e) Enum.valueOf(EnumC4933e.class, str);
    }

    public static EnumC4933e[] values() {
        return (EnumC4933e[]) f55641c.clone();
    }

    public final int a() {
        return this.f55642a;
    }
}
