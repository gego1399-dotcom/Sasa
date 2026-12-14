package ug;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: ug.l, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class EnumC4940l {

    /* renamed from: b, reason: collision with root package name */
    public static final tj.c f55701b;

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ EnumC4940l[] f55702c;

    /* renamed from: a, reason: collision with root package name */
    public final int f55703a;

    static {
        EnumC4940l[] enumC4940lArr = {new EnumC4940l("DISABLED", 0, 0), new EnumC4940l("NOTIFICATION", 1, 1), new EnumC4940l("INDICATION", 2, 2)};
        f55702c = enumC4940lArr;
        P4.y.P(enumC4940lArr);
        f55701b = new tj.c(9);
    }

    public EnumC4940l(String str, int i10, int i11) {
        this.f55703a = i11;
    }

    public static EnumC4940l valueOf(String str) {
        return (EnumC4940l) Enum.valueOf(EnumC4940l.class, str);
    }

    public static EnumC4940l[] values() {
        return (EnumC4940l[]) f55702c.clone();
    }

    public final int a() {
        return this.f55703a;
    }
}
