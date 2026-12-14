package kg;

import P4.y;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: kg.b, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class EnumC4042b {

    /* renamed from: a, reason: collision with root package name */
    public static final EnumC4042b f50674a;

    /* renamed from: b, reason: collision with root package name */
    public static final EnumC4042b f50675b;

    /* renamed from: c, reason: collision with root package name */
    public static final EnumC4042b f50676c;

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ EnumC4042b[] f50677d;

    static {
        EnumC4042b enumC4042b = new EnumC4042b("NONE", 0);
        f50674a = enumC4042b;
        EnumC4042b enumC4042b2 = new EnumC4042b("PAUSE", 1);
        f50675b = enumC4042b2;
        EnumC4042b enumC4042b3 = new EnumC4042b("PAUSE_RESUME", 2);
        f50676c = enumC4042b3;
        EnumC4042b[] enumC4042bArr = {enumC4042b, enumC4042b2, enumC4042b3};
        f50677d = enumC4042bArr;
        y.P(enumC4042bArr);
    }

    public static EnumC4042b valueOf(String str) {
        return (EnumC4042b) Enum.valueOf(EnumC4042b.class, str);
    }

    public static EnumC4042b[] values() {
        return (EnumC4042b[]) f50677d.clone();
    }
}
