package c1;

import P4.y;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: c1.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class EnumC1547a {

    /* renamed from: a, reason: collision with root package name */
    public static final EnumC1547a f23252a;

    /* renamed from: b, reason: collision with root package name */
    public static final EnumC1547a f23253b;

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ EnumC1547a[] f23254c;

    static {
        EnumC1547a enumC1547a = new EnumC1547a("On", 0);
        f23252a = enumC1547a;
        EnumC1547a enumC1547a2 = new EnumC1547a("Off", 1);
        f23253b = enumC1547a2;
        EnumC1547a[] enumC1547aArr = {enumC1547a, enumC1547a2, new EnumC1547a("Indeterminate", 2)};
        f23254c = enumC1547aArr;
        y.P(enumC1547aArr);
    }

    public static EnumC1547a valueOf(String str) {
        return (EnumC1547a) Enum.valueOf(EnumC1547a.class, str);
    }

    public static EnumC1547a[] values() {
        return (EnumC1547a[]) f23254c.clone();
    }
}
