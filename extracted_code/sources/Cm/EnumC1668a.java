package cm;

import P4.y;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: cm.a, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class EnumC1668a {

    /* renamed from: a, reason: collision with root package name */
    public static final EnumC1668a f24118a;

    /* renamed from: b, reason: collision with root package name */
    public static final EnumC1668a f24119b;

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ EnumC1668a[] f24120c;

    static {
        EnumC1668a enumC1668a = new EnumC1668a("Real", 0);
        f24118a = enumC1668a;
        EnumC1668a enumC1668a2 = new EnumC1668a("Virtual", 1);
        f24119b = enumC1668a2;
        EnumC1668a[] enumC1668aArr = {enumC1668a, enumC1668a2};
        f24120c = enumC1668aArr;
        y.P(enumC1668aArr);
    }

    public static EnumC1668a valueOf(String str) {
        return (EnumC1668a) Enum.valueOf(EnumC1668a.class, str);
    }

    public static EnumC1668a[] values() {
        return (EnumC1668a[]) f24120c.clone();
    }
}
