package ug;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: ug.j, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class EnumC4938j {

    /* renamed from: b, reason: collision with root package name */
    public static final tj.c f55688b;

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ EnumC4938j[] f55689c;

    /* renamed from: a, reason: collision with root package name */
    public final int f55690a;

    static {
        EnumC4938j[] enumC4938jArr = {new EnumC4938j("BALANCED", 0, 0), new EnumC4938j("HIGH_PERFORMANCE", 1, 1), new EnumC4938j("LOW_POWER", 2, 2)};
        f55689c = enumC4938jArr;
        P4.y.P(enumC4938jArr);
        f55688b = new tj.c(7);
    }

    public EnumC4938j(String str, int i10, int i11) {
        this.f55690a = i11;
    }

    public static EnumC4938j valueOf(String str) {
        return (EnumC4938j) Enum.valueOf(EnumC4938j.class, str);
    }

    public static EnumC4938j[] values() {
        return (EnumC4938j[]) f55689c.clone();
    }

    public final int a() {
        return this.f55690a;
    }
}
