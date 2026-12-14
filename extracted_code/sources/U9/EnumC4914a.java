package u9;

import P4.y;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: u9.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class EnumC4914a {

    /* renamed from: a, reason: collision with root package name */
    public static final tj.c f55425a;

    /* renamed from: b, reason: collision with root package name */
    public static final EnumC4914a f55426b;

    /* renamed from: c, reason: collision with root package name */
    public static final EnumC4914a f55427c;

    /* renamed from: d, reason: collision with root package name */
    public static final EnumC4914a f55428d;

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ EnumC4914a[] f55429e;

    static {
        EnumC4914a enumC4914a = new EnumC4914a("RECREATION", 0);
        f55426b = enumC4914a;
        EnumC4914a enumC4914a2 = new EnumC4914a("FINISH", 1);
        f55427c = enumC4914a2;
        EnumC4914a enumC4914a3 = new EnumC4914a("OTHER", 2);
        f55428d = enumC4914a3;
        EnumC4914a[] enumC4914aArr = {enumC4914a, enumC4914a2, enumC4914a3};
        f55429e = enumC4914aArr;
        y.P(enumC4914aArr);
        f55425a = new tj.c(1);
    }

    public static EnumC4914a valueOf(String str) {
        return (EnumC4914a) Enum.valueOf(EnumC4914a.class, str);
    }

    public static EnumC4914a[] values() {
        return (EnumC4914a[]) f55429e.clone();
    }
}
