package m9;

import P4.y;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: m9.b, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class EnumC4216b {

    /* renamed from: a, reason: collision with root package name */
    public static final EnumC4216b f51704a;

    /* renamed from: b, reason: collision with root package name */
    public static final EnumC4216b f51705b;

    /* renamed from: c, reason: collision with root package name */
    public static final EnumC4216b f51706c;

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ EnumC4216b[] f51707d;

    static {
        EnumC4216b enumC4216b = new EnumC4216b("AVAILABLE", 0);
        f51704a = enumC4216b;
        EnumC4216b enumC4216b2 = new EnumC4216b("UNAVAILABLE", 1);
        f51705b = enumC4216b2;
        EnumC4216b enumC4216b3 = new EnumC4216b("EXPIRED", 2);
        f51706c = enumC4216b3;
        EnumC4216b[] enumC4216bArr = {enumC4216b, enumC4216b2, enumC4216b3};
        f51707d = enumC4216bArr;
        y.P(enumC4216bArr);
    }

    public static EnumC4216b valueOf(String str) {
        return (EnumC4216b) Enum.valueOf(EnumC4216b.class, str);
    }

    public static EnumC4216b[] values() {
        return (EnumC4216b[]) f51707d.clone();
    }
}
