package kl;

import P4.y;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: kl.b, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final class EnumC4058b {

    /* renamed from: a, reason: collision with root package name */
    public static final EnumC4058b f50757a;

    /* renamed from: b, reason: collision with root package name */
    public static final EnumC4058b f50758b;

    /* renamed from: c, reason: collision with root package name */
    public static final EnumC4058b f50759c;

    /* renamed from: d, reason: collision with root package name */
    public static final EnumC4058b f50760d;

    /* renamed from: e, reason: collision with root package name */
    public static final EnumC4058b f50761e;

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ EnumC4058b[] f50762f;

    static {
        EnumC4058b enumC4058b = new EnumC4058b("CPU_ACQUIRED", 0);
        f50757a = enumC4058b;
        EnumC4058b enumC4058b2 = new EnumC4058b("BLOCKING", 1);
        f50758b = enumC4058b2;
        EnumC4058b enumC4058b3 = new EnumC4058b("PARKING", 2);
        f50759c = enumC4058b3;
        EnumC4058b enumC4058b4 = new EnumC4058b("DORMANT", 3);
        f50760d = enumC4058b4;
        EnumC4058b enumC4058b5 = new EnumC4058b("TERMINATED", 4);
        f50761e = enumC4058b5;
        EnumC4058b[] enumC4058bArr = {enumC4058b, enumC4058b2, enumC4058b3, enumC4058b4, enumC4058b5};
        f50762f = enumC4058bArr;
        y.P(enumC4058bArr);
    }

    public static EnumC4058b valueOf(String str) {
        return (EnumC4058b) Enum.valueOf(EnumC4058b.class, str);
    }

    public static EnumC4058b[] values() {
        return (EnumC4058b[]) f50762f.clone();
    }
}
