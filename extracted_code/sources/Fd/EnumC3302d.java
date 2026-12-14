package fd;

import P4.y;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* renamed from: fd.d, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class EnumC3302d {

    /* renamed from: c, reason: collision with root package name */
    public static final EnumC3302d f44663c;

    /* renamed from: d, reason: collision with root package name */
    public static final EnumC3302d f44664d;

    /* renamed from: e, reason: collision with root package name */
    public static final EnumC3302d f44665e;

    /* renamed from: f, reason: collision with root package name */
    public static final EnumC3302d f44666f;

    /* renamed from: g, reason: collision with root package name */
    public static final EnumC3302d f44667g;

    /* renamed from: h, reason: collision with root package name */
    public static final EnumC3302d f44668h;

    /* renamed from: i, reason: collision with root package name */
    public static final EnumC3302d f44669i;

    /* renamed from: j, reason: collision with root package name */
    public static final EnumC3302d f44670j;

    /* renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ EnumC3302d[] f44671k;

    /* renamed from: a, reason: collision with root package name */
    public final int f44672a;

    /* renamed from: b, reason: collision with root package name */
    public final String f44673b;

    static {
        EnumC3302d enumC3302d = new EnumC3302d(0, "UNKNOWN_ERROR", 0, "Unknown Error");
        EnumC3302d enumC3302d2 = new EnumC3302d(1, "NETWORK_ERROR", 1, "Network Error");
        f44663c = enumC3302d2;
        EnumC3302d enumC3302d3 = new EnumC3302d(2, "INVALID_SITEKEY", 2, "Site key invalid");
        f44664d = enumC3302d3;
        EnumC3302d enumC3302d4 = new EnumC3302d(3, "INVALID_KEYTYPE", 3, "Key type invalid");
        f44665e = enumC3302d4;
        EnumC3302d enumC3302d5 = new EnumC3302d(4, "INVALID_PACKAGE_NAME", 4, "Package name not allowed");
        f44666f = enumC3302d5;
        EnumC3302d enumC3302d6 = new EnumC3302d(5, "INVALID_ACTION", 5, "Invalid action name, may only include alphanumeric characters like [A-Z], [a-z], [0-9], / and _. Do not include user-specific information");
        f44667g = enumC3302d6;
        EnumC3302d enumC3302d7 = new EnumC3302d(6, "INVALID_TIMEOUT", 6, "Invalid timeout, minimum value is 5_000L milliseconds");
        f44668h = enumC3302d7;
        EnumC3302d enumC3302d8 = new EnumC3302d(7, "NO_NETWORK_FOUND", 7, "No network found on device");
        f44669i = enumC3302d8;
        EnumC3302d enumC3302d9 = new EnumC3302d(8, "INTERNAL_ERROR", 100, "Internal Error");
        f44670j = enumC3302d9;
        EnumC3302d[] enumC3302dArr = {enumC3302d, enumC3302d2, enumC3302d3, enumC3302d4, enumC3302d5, enumC3302d6, enumC3302d7, enumC3302d8, enumC3302d9};
        f44671k = enumC3302dArr;
        y.P(enumC3302dArr);
    }

    public EnumC3302d(int i10, String str, int i11, String str2) {
        this.f44672a = i11;
        this.f44673b = str2;
    }

    public static EnumC3302d valueOf(String str) {
        return (EnumC3302d) Enum.valueOf(EnumC3302d.class, str);
    }

    public static EnumC3302d[] values() {
        return (EnumC3302d[]) f44671k.clone();
    }
}
