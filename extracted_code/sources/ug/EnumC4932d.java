package ug;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: ug.d, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class EnumC4932d {

    /* renamed from: b, reason: collision with root package name */
    public static final tj.c f55633b;

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ EnumC4932d[] f55634c;

    /* renamed from: a, reason: collision with root package name */
    public final int f55635a;

    static {
        EnumC4932d[] enumC4932dArr = {new EnumC4932d("AGGRESSIVE", 0, 0), new EnumC4932d("STICKY", 1, 1)};
        f55634c = enumC4932dArr;
        P4.y.P(enumC4932dArr);
        f55633b = new tj.c(3);
    }

    public EnumC4932d(String str, int i10, int i11) {
        this.f55635a = i11;
    }

    public static EnumC4932d valueOf(String str) {
        return (EnumC4932d) Enum.valueOf(EnumC4932d.class, str);
    }

    public static EnumC4932d[] values() {
        return (EnumC4932d[]) f55634c.clone();
    }

    public final int a() {
        return this.f55635a;
    }
}
