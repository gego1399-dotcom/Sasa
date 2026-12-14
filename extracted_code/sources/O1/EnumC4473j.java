package o1;

import P4.y;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: o1.j, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class EnumC4473j {

    /* renamed from: a, reason: collision with root package name */
    public static final EnumC4473j f53335a;

    /* renamed from: b, reason: collision with root package name */
    public static final EnumC4473j f53336b;

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ EnumC4473j[] f53337c;

    static {
        EnumC4473j enumC4473j = new EnumC4473j("Ltr", 0);
        f53335a = enumC4473j;
        EnumC4473j enumC4473j2 = new EnumC4473j("Rtl", 1);
        f53336b = enumC4473j2;
        EnumC4473j[] enumC4473jArr = {enumC4473j, enumC4473j2};
        f53337c = enumC4473jArr;
        y.P(enumC4473jArr);
    }

    public static EnumC4473j valueOf(String str) {
        return (EnumC4473j) Enum.valueOf(EnumC4473j.class, str);
    }

    public static EnumC4473j[] values() {
        return (EnumC4473j[]) f53337c.clone();
    }
}
